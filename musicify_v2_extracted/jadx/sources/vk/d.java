package vk;

import Gj.A;
import Gj.w;
import J3.C1334e;
import J3.C1358q;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import kotlin.jvm.internal.l;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements HostnameVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f77934a = new d();

    public static List a(X509Certificate x509Certificate, int i10) {
        Object obj;
        x xVar = x.f36258a;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames != null) {
                ArrayList arrayList = new ArrayList();
                for (List<?> list : subjectAlternativeNames) {
                    if (list != null && list.size() >= 2 && l.c(list.get(0), Integer.valueOf(i10)) && (obj = list.get(1)) != null) {
                        arrayList.add((String) obj);
                    }
                }
                return arrayList;
            }
        } catch (CertificateParsingException unused) {
        }
        return xVar;
    }

    public static boolean b(String str) {
        int i10;
        int length = str.length();
        int length2 = str.length();
        if (length2 < 0) {
            throw new IllegalArgumentException(C1358q.d(length2, "endIndex < beginIndex: ", " < 0").toString());
        }
        if (length2 > str.length()) {
            StringBuilder sbC = C1334e.c(length2, "endIndex > string.length: ", " > ");
            sbC.append(str.length());
            throw new IllegalArgumentException(sbC.toString().toString());
        }
        long j10 = 0;
        int i11 = 0;
        while (i11 < length2) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < 128) {
                j10++;
            } else {
                if (cCharAt < 2048) {
                    i10 = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    i10 = 3;
                } else {
                    int i12 = i11 + 1;
                    char cCharAt2 = i12 < length2 ? str.charAt(i12) : (char) 0;
                    if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                        j10++;
                        i11 = i12;
                    } else {
                        j10 += (long) 4;
                        i11 += 2;
                    }
                }
                j10 += (long) i10;
            }
            i11++;
        }
        return length == ((int) j10);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0105  */
    public static boolean c(String host, X509Certificate x509Certificate) {
        boolean zC;
        int length;
        l.g(host, "host");
        byte[] bArr = kk.b.f62957a;
        if (kk.b.f62962f.e(host)) {
            String strK = Bh.b.k(host);
            List listA = a(x509Certificate, 7);
            if (!(listA instanceof Collection) || !listA.isEmpty()) {
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    if (l.c(strK, Bh.b.k((String) it.next()))) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (b(host)) {
            Locale US = Locale.US;
            l.f(US, "US");
            host = host.toLowerCase(US);
            l.f(host, "this as java.lang.String).toLowerCase(locale)");
        }
        List<String> listA2 = a(x509Certificate, 2);
        if (!(listA2 instanceof Collection) || !listA2.isEmpty()) {
            for (String lowerCase : listA2) {
                if (host.length() == 0 || w.E(host, ".", false) || w.x(host, "..", false) || lowerCase == null || lowerCase.length() == 0 || w.E(lowerCase, ".", false) || w.x(lowerCase, "..", false)) {
                    zC = false;
                } else {
                    String strConcat = !w.x(host, ".", false) ? host.concat(".") : host;
                    if (!w.x(lowerCase, ".", false)) {
                        lowerCase = lowerCase.concat(".");
                    }
                    if (b(lowerCase)) {
                        Locale US2 = Locale.US;
                        l.f(US2, "US");
                        lowerCase = lowerCase.toLowerCase(US2);
                        l.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    }
                    if (!A.F(lowerCase, "*", false)) {
                        zC = l.c(strConcat, lowerCase);
                    } else if (!w.E(lowerCase, "*.", false) || A.N(lowerCase, '*', 1, 4) != -1 || strConcat.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                        zC = false;
                    } else {
                        String strSubstring = lowerCase.substring(1);
                        l.f(strSubstring, "this as java.lang.String).substring(startIndex)");
                        if (w.x(strConcat, strSubstring, false) && ((length = strConcat.length() - strSubstring.length()) <= 0 || A.R(strConcat, '.', length - 1, 4) == -1)) {
                            zC = true;
                        } else {
                            zC = false;
                        }
                    }
                }
                if (zC) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String host, SSLSession session) {
        l.g(host, "host");
        l.g(session, "session");
        if (b(host)) {
            try {
                Certificate certificate = session.getPeerCertificates()[0];
                l.e(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                return c(host, (X509Certificate) certificate);
            } catch (SSLException unused) {
            }
        }
        return false;
    }
}
