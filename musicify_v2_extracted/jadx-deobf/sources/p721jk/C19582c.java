package p721jk;

import bi.C10085x;
import bi.C10087z;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import lk.C20414d;
import mk.C20711d;
import p035Bd.C0354c;
import p149Gj.C1708A;
import p149Gj.C1710a;
import p739kk.C19958b;
import p805ok.C21262i;
import p939wk.AbstractC24749m;
import p939wk.AbstractC24750n;
import p939wk.C24727B;
import p939wk.C24728C;
import p939wk.C24742f;
import p939wk.C24742f.a;
import p939wk.C24745i;
import p939wk.C24758v;
import p939wk.InterfaceC24732G;
import p939wk.InterfaceC24734I;
import p939wk.InterfaceC24744h;
import sk.C23242h;

/* JADX INFO: renamed from: jk.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19582c implements Closeable, Flushable {

    /* JADX INFO: renamed from: a */
    public final C20414d f62926a;

    /* JADX INFO: renamed from: jk.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19577F {

        /* JADX INFO: renamed from: a */
        public final C20414d.c f62927a;

        /* JADX INFO: renamed from: b */
        public final String f62928b;

        /* JADX INFO: renamed from: c */
        public final String f62929c;

        /* JADX INFO: renamed from: d */
        public final C24728C f62930d;

        /* JADX INFO: renamed from: jk.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26234a extends AbstractC24750n {

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ a f62931b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26234a(InterfaceC24734I interfaceC24734I, a aVar) {
                super(interfaceC24734I);
                this.f62931b = aVar;
            }

            @Override // p939wk.AbstractC24750n, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                this.f62931b.f62927a.close();
                super.close();
            }
        }

        public a(C20414d.c cVar, String str, String str2) {
            this.f62927a = cVar;
            this.f62928b = str;
            this.f62929c = str2;
            this.f62930d = C24758v.m30835b(new C26234a((InterfaceC24734I) cVar.f66245c.get(1), this));
        }

        @Override // p721jk.AbstractC19577F
        /* JADX INFO: renamed from: b */
        public final long mo392b() {
            String str = this.f62929c;
            if (str == null) {
                return -1L;
            }
            byte[] bArr = C19958b.f64575a;
            try {
                return Long.parseLong(str);
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // p721jk.AbstractC19577F
        /* JADX INFO: renamed from: c */
        public final C19602w mo393c() {
            String str = this.f62928b;
            if (str == null) {
                return null;
            }
            Pattern pattern = C19602w.f63065e;
            return C19602w.a.m26063b(str);
        }

        @Override // p721jk.AbstractC19577F
        /* JADX INFO: renamed from: h */
        public final InterfaceC24744h mo394h() {
            return this.f62930d;
        }
    }

    /* JADX INFO: renamed from: jk.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static String m25986a(C19600u url) {
            C19981l.m26525g(url, "url");
            C24745i c24745i = C24745i.f84261d;
            return C24745i.a.m30820c(url.f63055i).mo30759g("MD5").mo30761o();
        }

        /* JADX INFO: renamed from: b */
        public static int m25987b(C24728C c24728c) throws IOException {
            C24742f c24742f;
            try {
                c24728c.m30744p(1L);
                long j10 = 0;
                while (true) {
                    long j11 = j10 + 1;
                    boolean zMo30746s = c24728c.mo30746s(j11);
                    c24742f = c24728c.f84221b;
                    if (!zMo30746s) {
                        break;
                    }
                    byte bM30797i = c24742f.m30797i(j10);
                    if ((bM30797i >= 48 && bM30797i <= 57) || (j10 == 0 && bM30797i == 45)) {
                        j10 = j11;
                    }
                    if (j10 != 0) {
                        break;
                    }
                    C1710a.m2894h(16);
                    String string = Integer.toString(bM30797i, 16);
                    C19981l.m26524f(string, "toString(...)");
                    throw new NumberFormatException("Expected a digit or '-' but was 0x".concat(string));
                }
                long jM30805p = c24742f.m30805p();
                String strM30743o = c24728c.m30743o(Long.MAX_VALUE);
                if (jM30805p >= 0 && jM30805p <= 2147483647L && strM30743o.length() <= 0) {
                    return (int) jM30805p;
                }
                throw new IOException("expected an int but was \"" + jM30805p + strM30743o + '\"');
            } catch (NumberFormatException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        /* JADX INFO: renamed from: c */
        public static Set m25988c(C19599t c19599t) {
            int size = c19599t.size();
            TreeSet treeSet = null;
            for (int i10 = 0; i10 < size; i10++) {
                if ("Vary".equalsIgnoreCase(c19599t.m26023e(i10))) {
                    String strM26026q = c19599t.m26026q(i10);
                    if (treeSet == null) {
                        Comparator CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
                        C19981l.m26524f(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
                        treeSet = new TreeSet(CASE_INSENSITIVE_ORDER);
                    }
                    Iterator it = C1708A.m2871b0(strM26026q, new char[]{','}).iterator();
                    while (it.hasNext()) {
                        treeSet.add(C1708A.m2880k0((String) it.next()).toString());
                    }
                }
            }
            return treeSet == null ? C10087z.f36821a : treeSet;
        }
    }

    /* JADX INFO: renamed from: jk.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public final class d {

        /* JADX INFO: renamed from: a */
        public final C20414d.a f62944a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC24732G f62945b;

        /* JADX INFO: renamed from: c */
        public final a f62946c;

        /* JADX INFO: renamed from: d */
        public boolean f62947d;

        /* JADX INFO: renamed from: jk.c$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC24749m {

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C19582c f62949b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ d f62950c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C19582c c19582c, d dVar, InterfaceC24732G interfaceC24732G) {
                super(interfaceC24732G);
                this.f62949b = c19582c;
                this.f62950c = dVar;
            }

            @Override // p939wk.AbstractC24749m, p939wk.InterfaceC24732G, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                C19582c c19582c = this.f62949b;
                d dVar = this.f62950c;
                synchronized (c19582c) {
                    if (dVar.f62947d) {
                        return;
                    }
                    dVar.f62947d = true;
                    super.close();
                    this.f62950c.f62944a.m26926b();
                }
            }
        }

        public d(C20414d.a aVar) {
            this.f62944a = aVar;
            InterfaceC24732G interfaceC24732GM26928d = aVar.m26928d(1);
            this.f62945b = interfaceC24732GM26928d;
            this.f62946c = new a(C19582c.this, this, interfaceC24732GM26928d);
        }

        /* JADX INFO: renamed from: a */
        public final void m25992a() {
            synchronized (C19582c.this) {
                if (this.f62947d) {
                    return;
                }
                this.f62947d = true;
                C19958b.m26462d(this.f62945b);
                try {
                    this.f62944a.m26925a();
                } catch (IOException unused) {
                }
            }
        }
    }

    public C19582c(File file, long j10) {
        this.f62926a = new C20414d(file, j10, C20711d.f67291h);
    }

    /* JADX INFO: renamed from: a */
    public final void m25985a(C19572A request) throws IOException {
        C19981l.m26525g(request, "request");
        C20414d c20414d = this.f62926a;
        String key = b.m25986a(request.f62867a);
        synchronized (c20414d) {
            C19981l.m26525g(key, "key");
            c20414d.m26917i();
            c20414d.m26913a();
            C20414d.m26912r(key);
            C20414d.b bVar = c20414d.f66221h.get(key);
            if (bVar == null) {
                return;
            }
            c20414d.m26923o(bVar);
            if (c20414d.f66219f <= c20414d.f66215b) {
                c20414d.f66209H = false;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f62926a.close();
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        this.f62926a.flush();
    }

    /* JADX INFO: renamed from: jk.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: k */
        public static final String f62932k;

        /* JADX INFO: renamed from: l */
        public static final String f62933l;

        /* JADX INFO: renamed from: a */
        public final C19600u f62934a;

        /* JADX INFO: renamed from: b */
        public final C19599t f62935b;

        /* JADX INFO: renamed from: c */
        public final String f62936c;

        /* JADX INFO: renamed from: d */
        public final EnumC19605z f62937d;

        /* JADX INFO: renamed from: e */
        public final int f62938e;

        /* JADX INFO: renamed from: f */
        public final String f62939f;

        /* JADX INFO: renamed from: g */
        public final C19599t f62940g;

        /* JADX INFO: renamed from: h */
        public final C19598s f62941h;

        /* JADX INFO: renamed from: i */
        public final long f62942i;

        /* JADX INFO: renamed from: j */
        public final long f62943j;

        static {
            C23242h c23242h = C23242h.f77556a;
            C23242h.f77556a.getClass();
            f62932k = "OkHttp-Sent-Millis";
            C23242h.f77556a.getClass();
            f62933l = "OkHttp-Received-Millis";
        }

        public c(InterfaceC24734I rawSource) throws IOException {
            C19600u c19600uM26048b;
            EnumC19579H tlsVersion;
            C19981l.m26525g(rawSource, "rawSource");
            try {
                C24728C c24728cM30835b = C24758v.m30835b(rawSource);
                String strM30743o = c24728cM30835b.m30743o(Long.MAX_VALUE);
                try {
                    C19600u.a aVar = new C19600u.a();
                    aVar.m26050d(null, strM30743o);
                    c19600uM26048b = aVar.m26048b();
                } catch (IllegalArgumentException unused) {
                    c19600uM26048b = null;
                }
                if (c19600uM26048b == null) {
                    IOException iOException = new IOException("Cache corruption for ".concat(strM30743o));
                    C23242h c23242h = C23242h.f77556a;
                    C23242h.f77556a.getClass();
                    C23242h.m29543g(5, "cache corruption", iOException);
                    throw iOException;
                }
                this.f62934a = c19600uM26048b;
                this.f62936c = c24728cM30835b.m30743o(Long.MAX_VALUE);
                C19599t.a aVar2 = new C19599t.a();
                int iM25987b = b.m25987b(c24728cM30835b);
                for (int i10 = 0; i10 < iM25987b; i10++) {
                    aVar2.m26029b(c24728cM30835b.m30743o(Long.MAX_VALUE));
                }
                this.f62935b = aVar2.m26032e();
                C21262i c21262iM28040a = C21262i.a.m28040a(c24728cM30835b.m30743o(Long.MAX_VALUE));
                this.f62937d = c21262iM28040a.f69125a;
                this.f62938e = c21262iM28040a.f69126b;
                this.f62939f = c21262iM28040a.f69127c;
                C19599t.a aVar3 = new C19599t.a();
                int iM25987b2 = b.m25987b(c24728cM30835b);
                for (int i11 = 0; i11 < iM25987b2; i11++) {
                    aVar3.m26029b(c24728cM30835b.m30743o(Long.MAX_VALUE));
                }
                String str = f62932k;
                String strM26033f = aVar3.m26033f(str);
                String str2 = f62933l;
                String strM26033f2 = aVar3.m26033f(str2);
                aVar3.m26034g(str);
                aVar3.m26034g(str2);
                this.f62942i = strM26033f != null ? Long.parseLong(strM26033f) : 0L;
                this.f62943j = strM26033f2 != null ? Long.parseLong(strM26033f2) : 0L;
                this.f62940g = aVar3.m26032e();
                if (C19981l.m26521c(this.f62934a.f63047a, "https")) {
                    String strM30743o2 = c24728cM30835b.m30743o(Long.MAX_VALUE);
                    if (strM30743o2.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strM30743o2 + '\"');
                    }
                    C19588i c19588iM26001b = C19588i.f62976b.m26001b(c24728cM30835b.m30743o(Long.MAX_VALUE));
                    List listM25989a = m25989a(c24728cM30835b);
                    List listM25989a2 = m25989a(c24728cM30835b);
                    if (c24728cM30835b.m30731a()) {
                        tlsVersion = EnumC19579H.SSL_3_0;
                    } else {
                        EnumC19579H.a aVar4 = EnumC19579H.Companion;
                        String strM30743o3 = c24728cM30835b.m30743o(Long.MAX_VALUE);
                        aVar4.getClass();
                        tlsVersion = EnumC19579H.a.m25983a(strM30743o3);
                    }
                    C19981l.m26525g(tlsVersion, "tlsVersion");
                    this.f62941h = new C19598s(tlsVersion, c19588iM26001b, C19958b.m26482x(listM25989a2), new C19597r(C19958b.m26482x(listM25989a)));
                } else {
                    this.f62941h = null;
                }
                Unit unit = Unit.f64582a;
                rawSource.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C0354c.m563g(rawSource, th2);
                    throw th3;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public static List m25989a(C24728C c24728c) throws IOException {
            int iM25987b = b.m25987b(c24728c);
            if (iM25987b == -1) {
                return C10085x.f36819a;
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(iM25987b);
                for (int i10 = 0; i10 < iM25987b; i10++) {
                    String strM30743o = c24728c.m30743o(Long.MAX_VALUE);
                    C24742f c24742f = new C24742f();
                    C24745i c24745i = C24745i.f84261d;
                    C24745i c24745iM30818a = C24745i.a.m30818a(strM30743o);
                    if (c24745iM30818a == null) {
                        throw new IOException("Corrupt certificate in cache entry");
                    }
                    c24742f.m30794e0(c24745iM30818a);
                    arrayList.add(certificateFactory.generateCertificate(c24742f.new a()));
                }
                return arrayList;
            } catch (CertificateException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        /* JADX INFO: renamed from: b */
        public static void m25990b(C24727B c24727b, List list) throws IOException {
            try {
                c24727b.mo30723Z(list.size());
                c24727b.mo30727k0(10);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    byte[] bytes = ((Certificate) it.next()).getEncoded();
                    C24745i c24745i = C24745i.f84261d;
                    C19981l.m26524f(bytes, "bytes");
                    c24727b.mo30720P(C24745i.a.m30821d(bytes).mo30758a());
                    c24727b.mo30727k0(10);
                }
            } catch (CertificateEncodingException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m25991c(C20414d.a aVar) throws Throwable {
            C19600u c19600u = this.f62934a;
            C19598s c19598s = this.f62941h;
            C19599t c19599t = this.f62940g;
            C19599t c19599t2 = this.f62935b;
            C24727B c24727bM30834a = C24758v.m30834a(aVar.m26928d(0));
            try {
                c24727bM30834a.mo30720P(c19600u.f63055i);
                c24727bM30834a.mo30727k0(10);
                c24727bM30834a.mo30720P(this.f62936c);
                c24727bM30834a.mo30727k0(10);
                c24727bM30834a.mo30723Z(c19599t2.size());
                c24727bM30834a.mo30727k0(10);
                int size = c19599t2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    c24727bM30834a.mo30720P(c19599t2.m26023e(i10));
                    c24727bM30834a.mo30720P(": ");
                    c24727bM30834a.mo30720P(c19599t2.m26026q(i10));
                    c24727bM30834a.mo30727k0(10);
                }
                EnumC19605z protocol = this.f62937d;
                int i11 = this.f62938e;
                String message = this.f62939f;
                C19981l.m26525g(protocol, "protocol");
                C19981l.m26525g(message, "message");
                StringBuilder sb2 = new StringBuilder();
                if (protocol == EnumC19605z.HTTP_1_0) {
                    sb2.append("HTTP/1.0");
                } else {
                    sb2.append("HTTP/1.1");
                }
                sb2.append(' ');
                sb2.append(i11);
                sb2.append(' ');
                sb2.append(message);
                String string = sb2.toString();
                C19981l.m26524f(string, "StringBuilder().apply(builderAction).toString()");
                c24727bM30834a.mo30720P(string);
                c24727bM30834a.mo30727k0(10);
                c24727bM30834a.mo30723Z(c19599t.size() + 2);
                c24727bM30834a.mo30727k0(10);
                int size2 = c19599t.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    c24727bM30834a.mo30720P(c19599t.m26023e(i12));
                    c24727bM30834a.mo30720P(": ");
                    c24727bM30834a.mo30720P(c19599t.m26026q(i12));
                    c24727bM30834a.mo30727k0(10);
                }
                c24727bM30834a.mo30720P(f62932k);
                c24727bM30834a.mo30720P(": ");
                c24727bM30834a.mo30723Z(this.f62942i);
                c24727bM30834a.mo30727k0(10);
                c24727bM30834a.mo30720P(f62933l);
                c24727bM30834a.mo30720P(": ");
                c24727bM30834a.mo30723Z(this.f62943j);
                c24727bM30834a.mo30727k0(10);
                if (C19981l.m26521c(c19600u.f63047a, "https")) {
                    c24727bM30834a.mo30727k0(10);
                    C19981l.m26522d(c19598s);
                    c24727bM30834a.mo30720P(c19598s.f63039b.f62995a);
                    c24727bM30834a.mo30727k0(10);
                    m25990b(c24727bM30834a, c19598s.m26020a());
                    m25990b(c24727bM30834a, c19598s.f63040c);
                    c24727bM30834a.mo30720P(c19598s.f63038a.m25982a());
                    c24727bM30834a.mo30727k0(10);
                }
                Unit unit = Unit.f64582a;
                c24727bM30834a.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C0354c.m563g(c24727bM30834a, th2);
                    throw th3;
                }
            }
        }

        public c(C19575D c19575d) {
            C19599t c19599tM26032e;
            C19572A c19572a = c19575d.f62882a;
            this.f62934a = c19572a.f62867a;
            C19575D c19575d2 = c19575d.f62889h;
            C19981l.m26522d(c19575d2);
            C19599t c19599t = c19575d2.f62882a.f62869c;
            C19599t c19599t2 = c19575d.f62887f;
            Set setM25988c = b.m25988c(c19599t2);
            if (setM25988c.isEmpty()) {
                c19599tM26032e = C19958b.f64576b;
            } else {
                C19599t.a aVar = new C19599t.a();
                int size = c19599t.size();
                for (int i10 = 0; i10 < size; i10++) {
                    String strM26023e = c19599t.m26023e(i10);
                    if (setM25988c.contains(strM26023e)) {
                        aVar.m26028a(strM26023e, c19599t.m26026q(i10));
                    }
                }
                c19599tM26032e = aVar.m26032e();
            }
            this.f62935b = c19599tM26032e;
            this.f62936c = c19572a.f62868b;
            this.f62937d = c19575d.f62883b;
            this.f62938e = c19575d.f62885d;
            this.f62939f = c19575d.f62884c;
            this.f62940g = c19599t2;
            this.f62941h = c19575d.f62886e;
            this.f62942i = c19575d.f62892l;
            this.f62943j = c19575d.f62893x;
        }
    }
}
