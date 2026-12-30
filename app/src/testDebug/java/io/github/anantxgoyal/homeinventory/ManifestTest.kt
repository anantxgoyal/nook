package io.github.anantxgoyal.homeinventory

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.w3c.dom.Element
import java.io.File
import java.util.Properties
import javax.xml.parsers.DocumentBuilderFactory

/** Check the merged debug manifest so library changes are covered too. */
class ManifestTest {
    private val appId = "io.github.anantxgoyal.homeinventory.debug"
    private val android = "http://schemas.android.com/apk/res/android"
    private val manifest by lazy {
        val config = Properties()
        val path = "/com/android/tools/test_config.properties"
        checkNotNull(javaClass.getResourceAsStream(path)).use { config.load(it) }
        val file = File(checkNotNull(config.getProperty("android_merged_manifest")))
        val factory = DocumentBuilderFactory.newNSInstance()
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true)
        factory.newDocumentBuilder().parse(file).documentElement
    }

    @Test
    fun debugInstallHasItsOwnIdentityAndExpectedSdkRange() {
        assertEquals(appId, manifest.getAttribute("package"))
        val sdk = manifest.getElementsByTagName("uses-sdk").item(0) as Element
        assertEquals("26", sdk.getAttributeNS(android, "minSdkVersion"))
        assertEquals("37", sdk.getAttributeNS(android, "targetSdkVersion"))
    }

    @Test
    fun noPlatformPermissionsAreRequested() {
        val receiverPermission = "$appId.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION"
        val elements = manifest.getElementsByTagName("*")
        for (index in 0 until elements.length) {
            val element = elements.item(index) as Element
            if (element.tagName.startsWith("uses-permission")) {
                // AndroidX Core can declare a signature-only permission for its own receivers.
                assertEquals(receiverPermission, element.getAttributeNS(android, "name"))
                val declarations = manifest.getElementsByTagName("permission")
                assertEquals(1, declarations.length)
                val permission = declarations.item(0) as Element
                assertEquals(receiverPermission, permission.getAttributeNS(android, "name"))
                assertEquals("signature", permission.getAttributeNS(android, "protectionLevel"))
            }
        }
    }

    @Test
    fun automaticBackupIsDisabled() {
        val app = manifest.getElementsByTagName("application").item(0) as Element
        assertEquals("false", app.getAttributeNS(android, "allowBackup"))
        assertEquals("false", app.getAttributeNS(android, "fullBackupContent"))
        assertTrue(app.hasAttributeNS(android, "dataExtractionRules"))
    }
}
