package jk;

import Gj.C1149a;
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
import wk.C6716f;
import wk.C6716f.a;
import wk.C6719i;
import wk.I;
import wk.InterfaceC6718h;

/* JADX INFO: renamed from: jk.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5164c implements Closeable, Flushable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final lk.d f61335a;

    /* JADX INFO: renamed from: jk.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final lk.d.c f61336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f61337b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f61338c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final wk.C f61339d;

        /* JADX INFO: renamed from: jk.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0731a extends wk.n {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ a f61340b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0731a(I i10, a aVar) {
                super(i10);
                this.f61340b = aVar;
            }

            @Override // wk.n, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                this.f61340b.f61336a.close();
                super.close();
            }
        }

        public a(lk.d.c cVar, String str, String str2) {
            this.f61336a = cVar;
            this.f61337b = str;
            this.f61338c = str2;
            this.f61339d = wk.v.b(new C0731a((I) cVar.f64598c.get(1), this));
        }

        @Override // jk.F
        public final long b() {
            String str = this.f61338c;
            if (str == null) {
                return -1L;
            }
            byte[] bArr = kk.b.f62957a;
            try {
                return Long.parseLong(str);
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // jk.F
        public final w c() {
            String str = this.f61337b;
            if (str == null) {
                return null;
            }
            Pattern pattern = w.f61470e;
            return w.a.b(str);
        }

        @Override // jk.F
        public final InterfaceC6718h h() {
            return this.f61339d;
        }
    }

    /* JADX INFO: renamed from: jk.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static String a(u url) {
            kotlin.jvm.internal.l.g(url, "url");
            C6719i c6719i = C6719i.f82416d;
            return C6719i.a.c(url.f61460i).g("MD5").o();
        }

        public static int b(wk.C c10) throws IOException {
            C6716f c6716f;
            try {
                c10.p(1L);
                long j10 = 0;
                while (true) {
                    long j11 = j10 + 1;
                    boolean zS = c10.s(j11);
                    c6716f = c10.f82377b;
                    if (!zS) {
                        break;
                    }
                    byte bI = c6716f.i(j10);
                    if ((bI >= 48 && bI <= 57) || (j10 == 0 && bI == 45)) {
                        j10 = j11;
                    }
                    if (j10 != 0) {
                        break;
                    }
                    C1149a.h(16);
                    String string = Integer.toString(bI, 16);
                    kotlin.jvm.internal.l.f(string, "toString(...)");
                    throw new NumberFormatException("Expected a digit or '-' but was 0x".concat(string));
                }
                long jP = c6716f.p();
                String strO = c10.o(Long.MAX_VALUE);
                if (jP >= 0 && jP <= 2147483647L && strO.length() <= 0) {
                    return (int) jP;
                }
                throw new IOException("expected an int but was \"" + jP + strO + '\"');
            } catch (NumberFormatException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        public static Set c(t tVar) {
            int size = tVar.size();
            TreeSet treeSet = null;
            for (int i10 = 0; i10 < size; i10++) {
                if ("Vary".equalsIgnoreCase(tVar.e(i10))) {
                    String strQ = tVar.q(i10);
                    if (treeSet == null) {
                        Comparator CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
                        kotlin.jvm.internal.l.f(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
                        treeSet = new TreeSet(CASE_INSENSITIVE_ORDER);
                    }
                    Iterator it = Gj.A.b0(strQ, new char[]{','}).iterator();
                    while (it.hasNext()) {
                        treeSet.add(Gj.A.k0((String) it.next()).toString());
                    }
                }
            }
            return treeSet == null ? p042bi.z.f36260a : treeSet;
        }
    }

    /* JADX INFO: renamed from: jk.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final lk.d.a f61352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final wk.G f61353b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f61354c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f61355d;

        /* JADX INFO: renamed from: jk.c$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends wk.m {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C5164c f61357b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ d f61358c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C5164c c5164c, d dVar, wk.G g10) {
                super(g10);
                this.f61357b = c5164c;
                this.f61358c = dVar;
            }

            @Override // wk.m, wk.G, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                C5164c c5164c = this.f61357b;
                d dVar = this.f61358c;
                synchronized (c5164c) {
                    if (dVar.f61355d) {
                        return;
                    }
                    dVar.f61355d = true;
                    super.close();
                    this.f61358c.f61352a.b();
                }
            }
        }

        public d(lk.d.a aVar) {
            this.f61352a = aVar;
            wk.G gD = aVar.d(1);
            this.f61353b = gD;
            this.f61354c = new a(C5164c.this, this, gD);
        }

        public final void a() {
            synchronized (C5164c.this) {
                if (this.f61355d) {
                    return;
                }
                this.f61355d = true;
                kk.b.d(this.f61353b);
                try {
                    this.f61352a.a();
                } catch (IOException unused) {
                }
            }
        }
    }

    public C5164c(File file, long j10) {
        this.f61335a = new lk.d(file, j10, mk.d.f65635h);
    }

    public final void a(A request) throws IOException {
        kotlin.jvm.internal.l.g(request, "request");
        lk.d dVar = this.f61335a;
        String key = b.a(request.f61278a);
        synchronized (dVar) {
            kotlin.jvm.internal.l.g(key, "key");
            dVar.i();
            dVar.a();
            lk.d.r(key);
            lk.d.b bVar = dVar.f64575h.get(key);
            if (bVar == null) {
                return;
            }
            dVar.o(bVar);
            if (dVar.f64573f <= dVar.f64569b) {
                dVar.f64563H = false;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f61335a.close();
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        this.f61335a.flush();
    }

    /* JADX INFO: renamed from: jk.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0732c {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final String f61341k;
        public static final String l;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u f61342a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final t f61343b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f61344c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final z f61345d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f61346e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f61347f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final t f61348g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final s f61349h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f61350i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f61351j;

        static {
            sk.h hVar = sk.h.f75819a;
            sk.h.f75819a.getClass();
            f61341k = "OkHttp-Sent-Millis";
            sk.h.f75819a.getClass();
            l = "OkHttp-Received-Millis";
        }

        public C0732c(I rawSource) throws IOException {
            u uVarB;
            H tlsVersion;
            kotlin.jvm.internal.l.g(rawSource, "rawSource");
            try {
                wk.C cB = wk.v.b(rawSource);
                String strO = cB.o(Long.MAX_VALUE);
                try {
                    u.a aVar = new u.a();
                    aVar.d(null, strO);
                    uVarB = aVar.b();
                } catch (IllegalArgumentException unused) {
                    uVarB = null;
                }
                if (uVarB == null) {
                    IOException iOException = new IOException("Cache corruption for ".concat(strO));
                    sk.h hVar = sk.h.f75819a;
                    sk.h.f75819a.getClass();
                    sk.h.g(5, "cache corruption", iOException);
                    throw iOException;
                }
                this.f61342a = uVarB;
                this.f61344c = cB.o(Long.MAX_VALUE);
                t.a aVar2 = new t.a();
                int iB = b.b(cB);
                for (int i10 = 0; i10 < iB; i10++) {
                    aVar2.b(cB.o(Long.MAX_VALUE));
                }
                this.f61343b = aVar2.e();
                ok.i iVarA = ok.i.a.a(cB.o(Long.MAX_VALUE));
                this.f61345d = iVarA.f67447a;
                this.f61346e = iVarA.f67448b;
                this.f61347f = iVarA.f67449c;
                t.a aVar3 = new t.a();
                int iB2 = b.b(cB);
                for (int i11 = 0; i11 < iB2; i11++) {
                    aVar3.b(cB.o(Long.MAX_VALUE));
                }
                String str = f61341k;
                String strF = aVar3.f(str);
                String str2 = l;
                String strF2 = aVar3.f(str2);
                aVar3.g(str);
                aVar3.g(str2);
                this.f61350i = strF != null ? Long.parseLong(strF) : 0L;
                this.f61351j = strF2 != null ? Long.parseLong(strF2) : 0L;
                this.f61348g = aVar3.e();
                if (kotlin.jvm.internal.l.c(this.f61342a.f61452a, "https")) {
                    String strO2 = cB.o(Long.MAX_VALUE);
                    if (strO2.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strO2 + '\"');
                    }
                    i iVarB = i.f61383b.b(cB.o(Long.MAX_VALUE));
                    List listA = a(cB);
                    List listA2 = a(cB);
                    if (cB.a()) {
                        tlsVersion = H.SSL_3_0;
                    } else {
                        H.a aVar4 = H.Companion;
                        String strO3 = cB.o(Long.MAX_VALUE);
                        aVar4.getClass();
                        tlsVersion = H.a.a(strO3);
                    }
                    kotlin.jvm.internal.l.g(tlsVersion, "tlsVersion");
                    this.f61349h = new s(tlsVersion, iVarB, kk.b.x(listA2), new r(kk.b.x(listA)));
                } else {
                    this.f61349h = null;
                }
                Unit unit = Unit.f62964a;
                rawSource.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    Bd.c.g(rawSource, th2);
                    throw th3;
                }
            }
        }

        public static List a(wk.C c10) throws IOException {
            int iB = b.b(c10);
            if (iB == -1) {
                return p042bi.x.f36258a;
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(iB);
                for (int i10 = 0; i10 < iB; i10++) {
                    String strO = c10.o(Long.MAX_VALUE);
                    C6716f c6716f = new C6716f();
                    C6719i c6719i = C6719i.f82416d;
                    C6719i c6719iA = C6719i.a.a(strO);
                    if (c6719iA == null) {
                        throw new IOException("Corrupt certificate in cache entry");
                    }
                    c6716f.e0(c6719iA);
                    arrayList.add(certificateFactory.generateCertificate(c6716f.new a()));
                }
                return arrayList;
            } catch (CertificateException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        public static void b(wk.B b10, List list) throws IOException {
            try {
                b10.Z(list.size());
                b10.k0(10);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    byte[] bytes = ((Certificate) it.next()).getEncoded();
                    C6719i c6719i = C6719i.f82416d;
                    kotlin.jvm.internal.l.f(bytes, "bytes");
                    b10.P(C6719i.a.d(bytes).a());
                    b10.k0(10);
                }
            } catch (CertificateEncodingException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        public final void c(lk.d.a aVar) throws Throwable {
            u uVar = this.f61342a;
            s sVar = this.f61349h;
            t tVar = this.f61348g;
            t tVar2 = this.f61343b;
            wk.B bA = wk.v.a(aVar.d(0));
            try {
                bA.P(uVar.f61460i);
                bA.k0(10);
                bA.P(this.f61344c);
                bA.k0(10);
                bA.Z(tVar2.size());
                bA.k0(10);
                int size = tVar2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    bA.P(tVar2.e(i10));
                    bA.P(": ");
                    bA.P(tVar2.q(i10));
                    bA.k0(10);
                }
                z protocol = this.f61345d;
                int i11 = this.f61346e;
                String message = this.f61347f;
                kotlin.jvm.internal.l.g(protocol, "protocol");
                kotlin.jvm.internal.l.g(message, "message");
                StringBuilder sb2 = new StringBuilder();
                if (protocol == z.HTTP_1_0) {
                    sb2.append("HTTP/1.0");
                } else {
                    sb2.append("HTTP/1.1");
                }
                sb2.append(' ');
                sb2.append(i11);
                sb2.append(' ');
                sb2.append(message);
                String string = sb2.toString();
                kotlin.jvm.internal.l.f(string, "StringBuilder().apply(builderAction).toString()");
                bA.P(string);
                bA.k0(10);
                bA.Z(tVar.size() + 2);
                bA.k0(10);
                int size2 = tVar.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    bA.P(tVar.e(i12));
                    bA.P(": ");
                    bA.P(tVar.q(i12));
                    bA.k0(10);
                }
                bA.P(f61341k);
                bA.P(": ");
                bA.Z(this.f61350i);
                bA.k0(10);
                bA.P(l);
                bA.P(": ");
                bA.Z(this.f61351j);
                bA.k0(10);
                if (kotlin.jvm.internal.l.c(uVar.f61452a, "https")) {
                    bA.k0(10);
                    kotlin.jvm.internal.l.d(sVar);
                    bA.P(sVar.f61444b.f61401a);
                    bA.k0(10);
                    b(bA, sVar.a());
                    b(bA, sVar.f61445c);
                    bA.P(sVar.f61443a.a());
                    bA.k0(10);
                }
                Unit unit = Unit.f62964a;
                bA.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    Bd.c.g(bA, th2);
                    throw th3;
                }
            }
        }

        public C0732c(D d10) {
            t tVarE;
            A a10 = d10.f61293a;
            this.f61342a = a10.f61278a;
            D d11 = d10.f61300h;
            kotlin.jvm.internal.l.d(d11);
            t tVar = d11.f61293a.f61280c;
            t tVar2 = d10.f61298f;
            Set setC = b.c(tVar2);
            if (setC.isEmpty()) {
                tVarE = kk.b.f62958b;
            } else {
                t.a aVar = new t.a();
                int size = tVar.size();
                for (int i10 = 0; i10 < size; i10++) {
                    String strE = tVar.e(i10);
                    if (setC.contains(strE)) {
                        aVar.a(strE, tVar.q(i10));
                    }
                }
                tVarE = aVar.e();
            }
            this.f61343b = tVarE;
            this.f61344c = a10.f61279b;
            this.f61345d = d10.f61294b;
            this.f61346e = d10.f61296d;
            this.f61347f = d10.f61295c;
            this.f61348g = tVar2;
            this.f61349h = d10.f61297e;
            this.f61350i = d10.l;
            this.f61351j = d10.f61303x;
        }
    }
}
