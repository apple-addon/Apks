package p919vk;

import bi.C10085x;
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
import kotlin.jvm.internal.C19981l;
import p039Bh.C0404b;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p195J3.C2495e;
import p195J3.C2519q;
import p739kk.C19958b;

/* JADX INFO: renamed from: vk.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23863d implements HostnameVerifier {

    /* JADX INFO: renamed from: a */
    public static final C23863d f79699a = new C23863d();

    /* JADX INFO: renamed from: a */
    public static List m30256a(X509Certificate x509Certificate, int i10) {
        Object obj;
        C10085x c10085x = C10085x.f36819a;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames != null) {
                ArrayList arrayList = new ArrayList();
                for (List<?> list : subjectAlternativeNames) {
                    if (list != null && list.size() >= 2 && C19981l.m26521c(list.get(0), Integer.valueOf(i10)) && (obj = list.get(1)) != null) {
                        arrayList.add((String) obj);
                    }
                }
                return arrayList;
            }
        } catch (CertificateParsingException unused) {
        }
        return c10085x;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m30257b(String str) {
        int i10;
        int length = str.length();
        int length2 = str.length();
        if (length2 < 0) {
            throw new IllegalArgumentException(C2519q.m4021d(length2, "endIndex < beginIndex: ", " < 0").toString());
        }
        if (length2 > str.length()) {
            StringBuilder sbM3981c = C2495e.m3981c(length2, "endIndex > string.length: ", " > ");
            sbM3981c.append(str.length());
            throw new IllegalArgumentException(sbM3981c.toString().toString());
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
    /* JADX INFO: renamed from: c */
    public static boolean m30258c(String host, X509Certificate x509Certificate) {
        boolean zM26521c;
        int length;
        C19981l.m26525g(host, "host");
        byte[] bArr = C19958b.f64575a;
        if (C19958b.f64580f.m2938e(host)) {
            String strM730k = C0404b.m730k(host);
            List listM30256a = m30256a(x509Certificate, 7);
            if (!(listM30256a instanceof Collection) || !listM30256a.isEmpty()) {
                Iterator it = listM30256a.iterator();
                while (it.hasNext()) {
                    if (C19981l.m26521c(strM730k, C0404b.m730k((String) it.next()))) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (m30257b(host)) {
            Locale US = Locale.US;
            C19981l.m26524f(US, "US");
            host = host.toLowerCase(US);
            C19981l.m26524f(host, "this as java.lang.String).toLowerCase(locale)");
        }
        List<String> listM30256a2 = m30256a(x509Certificate, 2);
        if (!(listM30256a2 instanceof Collection) || !listM30256a2.isEmpty()) {
            for (String lowerCase : listM30256a2) {
                if (host.length() == 0 || C1732w.m2973E(host, ".", false) || C1732w.m2979x(host, "..", false) || lowerCase == null || lowerCase.length() == 0 || C1732w.m2973E(lowerCase, ".", false) || C1732w.m2979x(lowerCase, "..", false)) {
                    zM26521c = false;
                } else {
                    String strConcat = !C1732w.m2979x(host, ".", false) ? host.concat(".") : host;
                    if (!C1732w.m2979x(lowerCase, ".", false)) {
                        lowerCase = lowerCase.concat(".");
                    }
                    if (m30257b(lowerCase)) {
                        Locale US2 = Locale.US;
                        C19981l.m26524f(US2, "US");
                        lowerCase = lowerCase.toLowerCase(US2);
                        C19981l.m26524f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    }
                    if (!C1708A.m2849F(lowerCase, "*", false)) {
                        zM26521c = C19981l.m26521c(strConcat, lowerCase);
                    } else if (!C1732w.m2973E(lowerCase, "*.", false) || C1708A.m2857N(lowerCase, '*', 1, 4) != -1 || strConcat.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                        zM26521c = false;
                    } else {
                        String strSubstring = lowerCase.substring(1);
                        C19981l.m26524f(strSubstring, "this as java.lang.String).substring(startIndex)");
                        if (C1732w.m2979x(strConcat, strSubstring, false) && ((length = strConcat.length() - strSubstring.length()) <= 0 || C1708A.m2861R(strConcat, '.', length - 1, 4) == -1)) {
                            zM26521c = true;
                        } else {
                            zM26521c = false;
                        }
                    }
                }
                if (zM26521c) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String host, SSLSession session) {
        C19981l.m26525g(host, "host");
        C19981l.m26525g(session, "session");
        if (m30257b(host)) {
            try {
                Certificate certificate = session.getPeerCertificates()[0];
                C19981l.m26523e(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                return m30258c(host, (X509Certificate) certificate);
            } catch (SSLException unused) {
            }
        }
        return false;
    }
}
