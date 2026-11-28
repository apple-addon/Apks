package com.apple.mediaservices.amskit.network;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m26487d2 = {"CHECK_INTERMEDIATE_MARKER_OID", "", "CHECK_LEAF_MARKER_OID", "checkCertificateHasOid", "", "certificate", "Ljava/security/cert/Certificate;", "oid", "customHostnameVerifier", "Ljavax/net/ssl/HostnameVerifier;", "getCustomHostnameVerifier", "()Ljavax/net/ssl/HostnameVerifier;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AMSOKHTTPNetworkProviderKt {
    private static final String CHECK_INTERMEDIATE_MARKER_OID = "1.2.840.113635.100.6.2.12";
    private static final String CHECK_LEAF_MARKER_OID = "1.2.840.113635.100.6.27.2";
    private static final HostnameVerifier customHostnameVerifier = new C15888c();

    private static final boolean checkCertificateHasOid(Certificate certificate, String str) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getNonCriticalExtensionOIDs().contains(str);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean customHostnameVerifier$lambda$0(String str, SSLSession sSLSession) {
        if (!HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession)) {
            return false;
        }
        if (!C19981l.m26521c(str, "gsd.apple.com")) {
            return true;
        }
        try {
            Certificate[] peerCertificates = sSLSession.getPeerCertificates();
            if (peerCertificates.length != 3) {
                return false;
            }
            Certificate certificate = peerCertificates[0];
            C19981l.m26524f(certificate, "get(...)");
            if (!checkCertificateHasOid(certificate, CHECK_LEAF_MARKER_OID)) {
                return false;
            }
            Certificate certificate2 = peerCertificates[1];
            C19981l.m26524f(certificate2, "get(...)");
            return checkCertificateHasOid(certificate2, CHECK_INTERMEDIATE_MARKER_OID);
        } catch (Exception unused) {
            return false;
        }
    }

    public static final HostnameVerifier getCustomHostnameVerifier() {
        return customHostnameVerifier;
    }
}
