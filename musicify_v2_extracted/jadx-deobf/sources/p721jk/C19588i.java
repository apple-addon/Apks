package p721jk;

import java.util.Comparator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;

/* JADX INFO: renamed from: jk.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19588i {

    /* JADX INFO: renamed from: b */
    public static final b f62976b;

    /* JADX INFO: renamed from: c */
    public static final a f62977c;

    /* JADX INFO: renamed from: d */
    public static final LinkedHashMap f62978d;

    /* JADX INFO: renamed from: e */
    public static final C19588i f62979e;

    /* JADX INFO: renamed from: f */
    public static final C19588i f62980f;

    /* JADX INFO: renamed from: g */
    public static final C19588i f62981g;

    /* JADX INFO: renamed from: h */
    public static final C19588i f62982h;

    /* JADX INFO: renamed from: i */
    public static final C19588i f62983i;

    /* JADX INFO: renamed from: j */
    public static final C19588i f62984j;

    /* JADX INFO: renamed from: k */
    public static final C19588i f62985k;

    /* JADX INFO: renamed from: l */
    public static final C19588i f62986l;

    /* JADX INFO: renamed from: m */
    public static final C19588i f62987m;

    /* JADX INFO: renamed from: n */
    public static final C19588i f62988n;

    /* JADX INFO: renamed from: o */
    public static final C19588i f62989o;

    /* JADX INFO: renamed from: p */
    public static final C19588i f62990p;

    /* JADX INFO: renamed from: q */
    public static final C19588i f62991q;

    /* JADX INFO: renamed from: r */
    public static final C19588i f62992r;

    /* JADX INFO: renamed from: s */
    public static final C19588i f62993s;

    /* JADX INFO: renamed from: t */
    public static final C19588i f62994t;

    /* JADX INFO: renamed from: a */
    public final String f62995a;

    /* JADX INFO: renamed from: jk.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Comparator<String> {
        @Override // java.util.Comparator
        public final int compare(String str, String str2) {
            String a10 = str;
            String b10 = str2;
            C19981l.m26525g(a10, "a");
            C19981l.m26525g(b10, "b");
            int iMin = Math.min(a10.length(), b10.length());
            for (int i10 = 4; i10 < iMin; i10++) {
                char cCharAt = a10.charAt(i10);
                char cCharAt2 = b10.charAt(i10);
                if (cCharAt != cCharAt2) {
                    return C19981l.m26526h(cCharAt, cCharAt2) < 0 ? -1 : 1;
                }
            }
            int length = a10.length();
            int length2 = b10.length();
            if (length != length2) {
                return length < length2 ? -1 : 1;
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: jk.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static final C19588i m26000a(b bVar, String str) {
            C19588i c19588i = new C19588i(str);
            C19588i.f62978d.put(str, c19588i);
            return c19588i;
        }

        /* JADX INFO: renamed from: b */
        public final synchronized C19588i m26001b(String javaName) {
            C19588i c19588i;
            String strConcat;
            try {
                C19981l.m26525g(javaName, "javaName");
                LinkedHashMap linkedHashMap = C19588i.f62978d;
                c19588i = (C19588i) linkedHashMap.get(javaName);
                if (c19588i == null) {
                    if (C1732w.m2973E(javaName, "TLS_", false)) {
                        String strSubstring = javaName.substring(4);
                        C19981l.m26524f(strSubstring, "this as java.lang.String).substring(startIndex)");
                        strConcat = "SSL_".concat(strSubstring);
                    } else if (C1732w.m2973E(javaName, "SSL_", false)) {
                        String strSubstring2 = javaName.substring(4);
                        C19981l.m26524f(strSubstring2, "this as java.lang.String).substring(startIndex)");
                        strConcat = "TLS_".concat(strSubstring2);
                    } else {
                        strConcat = javaName;
                    }
                    c19588i = (C19588i) linkedHashMap.get(strConcat);
                    if (c19588i == null) {
                        c19588i = new C19588i(javaName);
                    }
                    linkedHashMap.put(javaName, c19588i);
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return c19588i;
        }
    }

    static {
        b bVar = new b();
        f62976b = bVar;
        f62977c = new a();
        f62978d = new LinkedHashMap();
        b.m26000a(bVar, "SSL_RSA_WITH_NULL_MD5");
        b.m26000a(bVar, "SSL_RSA_WITH_NULL_SHA");
        b.m26000a(bVar, "SSL_RSA_EXPORT_WITH_RC4_40_MD5");
        b.m26000a(bVar, "SSL_RSA_WITH_RC4_128_MD5");
        b.m26000a(bVar, "SSL_RSA_WITH_RC4_128_SHA");
        b.m26000a(bVar, "SSL_RSA_EXPORT_WITH_DES40_CBC_SHA");
        b.m26000a(bVar, "SSL_RSA_WITH_DES_CBC_SHA");
        f62979e = b.m26000a(bVar, "SSL_RSA_WITH_3DES_EDE_CBC_SHA");
        b.m26000a(bVar, "SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA");
        b.m26000a(bVar, "SSL_DHE_DSS_WITH_DES_CBC_SHA");
        b.m26000a(bVar, "SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA");
        b.m26000a(bVar, "SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA");
        b.m26000a(bVar, "SSL_DHE_RSA_WITH_DES_CBC_SHA");
        b.m26000a(bVar, "SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA");
        b.m26000a(bVar, "SSL_DH_anon_EXPORT_WITH_RC4_40_MD5");
        b.m26000a(bVar, "SSL_DH_anon_WITH_RC4_128_MD5");
        b.m26000a(bVar, "SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA");
        b.m26000a(bVar, "SSL_DH_anon_WITH_DES_CBC_SHA");
        b.m26000a(bVar, "SSL_DH_anon_WITH_3DES_EDE_CBC_SHA");
        b.m26000a(bVar, "TLS_KRB5_WITH_DES_CBC_SHA");
        b.m26000a(bVar, "TLS_KRB5_WITH_3DES_EDE_CBC_SHA");
        b.m26000a(bVar, "TLS_KRB5_WITH_RC4_128_SHA");
        b.m26000a(bVar, "TLS_KRB5_WITH_DES_CBC_MD5");
        b.m26000a(bVar, "TLS_KRB5_WITH_3DES_EDE_CBC_MD5");
        b.m26000a(bVar, "TLS_KRB5_WITH_RC4_128_MD5");
        b.m26000a(bVar, "TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA");
        b.m26000a(bVar, "TLS_KRB5_EXPORT_WITH_RC4_40_SHA");
        b.m26000a(bVar, "TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5");
        b.m26000a(bVar, "TLS_KRB5_EXPORT_WITH_RC4_40_MD5");
        f62980f = b.m26000a(bVar, "TLS_RSA_WITH_AES_128_CBC_SHA");
        b.m26000a(bVar, "TLS_DHE_DSS_WITH_AES_128_CBC_SHA");
        b.m26000a(bVar, "TLS_DHE_RSA_WITH_AES_128_CBC_SHA");
        b.m26000a(bVar, "TLS_DH_anon_WITH_AES_128_CBC_SHA");
        f62981g = b.m26000a(bVar, "TLS_RSA_WITH_AES_256_CBC_SHA");
        b.m26000a(bVar, "TLS_DHE_DSS_WITH_AES_256_CBC_SHA");
        b.m26000a(bVar, "TLS_DHE_RSA_WITH_AES_256_CBC_SHA");
        b.m26000a(bVar, "TLS_DH_anon_WITH_AES_256_CBC_SHA");
        b.m26000a(bVar, "TLS_RSA_WITH_NULL_SHA256");
        b.m26000a(bVar, "TLS_RSA_WITH_AES_128_CBC_SHA256");
        b.m26000a(bVar, "TLS_RSA_WITH_AES_256_CBC_SHA256");
        b.m26000a(bVar, "TLS_DHE_DSS_WITH_AES_128_CBC_SHA256");
        b.m26000a(bVar, "TLS_RSA_WITH_CAMELLIA_128_CBC_SHA");
        b.m26000a(bVar, "TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA");
        b.m26000a(bVar, "TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA");
        b.m26000a(bVar, "TLS_DHE_RSA_WITH_AES_128_CBC_SHA256");
        b.m26000a(bVar, "TLS_DHE_DSS_WITH_AES_256_CBC_SHA256");
        b.m26000a(bVar, "TLS_DHE_RSA_WITH_AES_256_CBC_SHA256");
        b.m26000a(bVar, "TLS_DH_anon_WITH_AES_128_CBC_SHA256");
        b.m26000a(bVar, "TLS_DH_anon_WITH_AES_256_CBC_SHA256");
        b.m26000a(bVar, "TLS_RSA_WITH_CAMELLIA_256_CBC_SHA");
        b.m26000a(bVar, "TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA");
        b.m26000a(bVar, "TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA");
        b.m26000a(bVar, "TLS_PSK_WITH_RC4_128_SHA");
        b.m26000a(bVar, "TLS_PSK_WITH_3DES_EDE_CBC_SHA");
        b.m26000a(bVar, "TLS_PSK_WITH_AES_128_CBC_SHA");
        b.m26000a(bVar, "TLS_PSK_WITH_AES_256_CBC_SHA");
        b.m26000a(bVar, "TLS_RSA_WITH_SEED_CBC_SHA");
        f62982h = b.m26000a(bVar, "TLS_RSA_WITH_AES_128_GCM_SHA256");
        f62983i = b.m26000a(bVar, "TLS_RSA_WITH_AES_256_GCM_SHA384");
        b.m26000a(bVar, "TLS_DHE_RSA_WITH_AES_128_GCM_SHA256");
        b.m26000a(bVar, "TLS_DHE_RSA_WITH_AES_256_GCM_SHA384");
        b.m26000a(bVar, "TLS_DHE_DSS_WITH_AES_128_GCM_SHA256");
        b.m26000a(bVar, "TLS_DHE_DSS_WITH_AES_256_GCM_SHA384");
        b.m26000a(bVar, "TLS_DH_anon_WITH_AES_128_GCM_SHA256");
        b.m26000a(bVar, "TLS_DH_anon_WITH_AES_256_GCM_SHA384");
        b.m26000a(bVar, "TLS_EMPTY_RENEGOTIATION_INFO_SCSV");
        b.m26000a(bVar, "TLS_FALLBACK_SCSV");
        b.m26000a(bVar, "TLS_ECDH_ECDSA_WITH_NULL_SHA");
        b.m26000a(bVar, "TLS_ECDH_ECDSA_WITH_RC4_128_SHA");
        b.m26000a(bVar, "TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA");
        b.m26000a(bVar, "TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA");
        b.m26000a(bVar, "TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA");
        b.m26000a(bVar, "TLS_ECDHE_ECDSA_WITH_NULL_SHA");
        b.m26000a(bVar, "TLS_ECDHE_ECDSA_WITH_RC4_128_SHA");
        b.m26000a(bVar, "TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA");
        b.m26000a(bVar, "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA");
        b.m26000a(bVar, "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA");
        b.m26000a(bVar, "TLS_ECDH_RSA_WITH_NULL_SHA");
        b.m26000a(bVar, "TLS_ECDH_RSA_WITH_RC4_128_SHA");
        b.m26000a(bVar, "TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA");
        b.m26000a(bVar, "TLS_ECDH_RSA_WITH_AES_128_CBC_SHA");
        b.m26000a(bVar, "TLS_ECDH_RSA_WITH_AES_256_CBC_SHA");
        b.m26000a(bVar, "TLS_ECDHE_RSA_WITH_NULL_SHA");
        b.m26000a(bVar, "TLS_ECDHE_RSA_WITH_RC4_128_SHA");
        b.m26000a(bVar, "TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA");
        f62984j = b.m26000a(bVar, "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA");
        f62985k = b.m26000a(bVar, "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA");
        b.m26000a(bVar, "TLS_ECDH_anon_WITH_NULL_SHA");
        b.m26000a(bVar, "TLS_ECDH_anon_WITH_RC4_128_SHA");
        b.m26000a(bVar, "TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA");
        b.m26000a(bVar, "TLS_ECDH_anon_WITH_AES_128_CBC_SHA");
        b.m26000a(bVar, "TLS_ECDH_anon_WITH_AES_256_CBC_SHA");
        b.m26000a(bVar, "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256");
        b.m26000a(bVar, "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384");
        b.m26000a(bVar, "TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256");
        b.m26000a(bVar, "TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384");
        b.m26000a(bVar, "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256");
        b.m26000a(bVar, "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384");
        b.m26000a(bVar, "TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256");
        b.m26000a(bVar, "TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384");
        f62986l = b.m26000a(bVar, "TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256");
        f62987m = b.m26000a(bVar, "TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384");
        b.m26000a(bVar, "TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256");
        b.m26000a(bVar, "TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384");
        f62988n = b.m26000a(bVar, "TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256");
        f62989o = b.m26000a(bVar, "TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384");
        b.m26000a(bVar, "TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256");
        b.m26000a(bVar, "TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384");
        b.m26000a(bVar, "TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA");
        b.m26000a(bVar, "TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA");
        f62990p = b.m26000a(bVar, "TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256");
        f62991q = b.m26000a(bVar, "TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256");
        b.m26000a(bVar, "TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256");
        b.m26000a(bVar, "TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256");
        f62992r = b.m26000a(bVar, "TLS_AES_128_GCM_SHA256");
        f62993s = b.m26000a(bVar, "TLS_AES_256_GCM_SHA384");
        f62994t = b.m26000a(bVar, "TLS_CHACHA20_POLY1305_SHA256");
        b.m26000a(bVar, "TLS_AES_128_CCM_SHA256");
        b.m26000a(bVar, "TLS_AES_128_CCM_8_SHA256");
    }

    public C19588i(String str) {
        this.f62995a = str;
    }

    public final String toString() {
        return this.f62995a;
    }
}
