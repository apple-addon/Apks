package R3;

import C3.C0996n;
import C3.C1005x;
import C3.d0;
import I3.A0;
import I3.C1281b0;
import J3.L0;
import J4.RunnableC1430m0;
import J4.X0;
import Z3.C2802j;
import Z3.C2804l;
import Z3.InterfaceC2806n;
import Z3.InterfaceC2808p;
import android.net.Uri;
import android.os.Handler;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import p509z3.InterfaceC7050m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F implements InterfaceC1870u, InterfaceC2808p, V3.j.a<b>, V3.j.e, I.c {

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final Map<String, String> f16506u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final p509z3.r f16507v0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final C1853c f16508H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final C0996n f16509L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final C f16510M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final D f16511Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final Handler f16512T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public InterfaceC1870u.a f16513U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public p255m4.b f16514V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public a[] f16515W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public I[] f16516X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public d[] f16517Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f16518Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f16519a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f16520a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F3.f f16521b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f16522b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.k f16523c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f16524c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V3.i f16525d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public e f16526d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z.a f16527e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Z3.F f16528e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.j.a f16529f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f16530f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final G f16531g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f16532g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final V3.b f16533h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f16534h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final long f16535i0 = Long.MIN_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f16536j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f16537j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f16538k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f16539k0;
    public final p509z3.r l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f16540l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f16541m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f16542n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public long f16543o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f16544p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public boolean f16545q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f16546r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f16547s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f16548t0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final long f16549x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final V3.j f16550y;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Z3.x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final I f16551b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C2804l f16552c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicReference<EnumC0184a> f16553d;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: R3.F$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class EnumC0184a {
            private static final /* synthetic */ EnumC0184a[] $VALUES;
            public static final EnumC0184a DISCARDING;
            public static final EnumC0184a DISCARD_AFTER_NEXT_SAMPLE_METADATA;
            public static final EnumC0184a PASS_THROUGH;

            static {
                EnumC0184a enumC0184a = new EnumC0184a("PASS_THROUGH", 0);
                PASS_THROUGH = enumC0184a;
                EnumC0184a enumC0184a2 = new EnumC0184a("DISCARD_AFTER_NEXT_SAMPLE_METADATA", 1);
                DISCARD_AFTER_NEXT_SAMPLE_METADATA = enumC0184a2;
                EnumC0184a enumC0184a3 = new EnumC0184a("DISCARDING", 2);
                DISCARDING = enumC0184a3;
                $VALUES = new EnumC0184a[]{enumC0184a, enumC0184a2, enumC0184a3};
            }

            public EnumC0184a() {
                throw null;
            }

            public static EnumC0184a valueOf(String str) {
                return (EnumC0184a) Enum.valueOf(EnumC0184a.class, str);
            }

            public static EnumC0184a[] values() {
                return (EnumC0184a[]) $VALUES.clone();
            }
        }

        public a(I i10) {
            super(i10);
            this.f16551b = i10;
            this.f16552c = new C2804l();
            this.f16553d = new AtomicReference<>(EnumC0184a.PASS_THROUGH);
        }

        @Override // Z3.M
        public final int a(InterfaceC7050m interfaceC7050m, int i10, boolean z10) throws IOException {
            return h().a(interfaceC7050m, i10, z10);
        }

        @Override // Z3.M
        public final void b(int i10, C3.K k10) {
            h().b(i10, k10);
        }

        @Override // Z3.M
        public final int c(InterfaceC7050m interfaceC7050m, int i10, boolean z10) throws IOException {
            return h().c(interfaceC7050m, i10, z10);
        }

        @Override // Z3.M
        public final void d(C3.K k10, int i10, int i11) {
            h().d(k10, i10, i11);
        }

        @Override // Z3.M
        public final void e(long j10, int i10, int i11, int i12, Z3.M.a aVar) {
            h().e(j10, i10, i11, i12, aVar);
            AtomicReference<EnumC0184a> atomicReference = this.f16553d;
            if (atomicReference.get() == EnumC0184a.DISCARD_AFTER_NEXT_SAMPLE_METADATA) {
                this.f16551b.y(false);
                atomicReference.set(EnumC0184a.DISCARDING);
            }
        }

        public final Z3.M h() {
            return this.f16553d.get() == EnumC0184a.DISCARDING ? this.f16552c : this.f16551b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements V3.j.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f16554a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final F3.A f16555b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C1853c f16556c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final F f16557d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final C0996n f16558e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f16560g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f16562i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public F3.n f16563j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Z3.M f16564k;
        public boolean l;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Z3.E f16559f = new Z3.E();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f16561h = true;

        public b(Uri uri, F3.f fVar, C1853c c1853c, F f10, C0996n c0996n) {
            this.f16554a = uri;
            this.f16555b = new F3.A(fVar);
            this.f16556c = c1853c;
            this.f16557d = f10;
            this.f16558e = c0996n;
            C1867q.f16792g.getAndIncrement();
            this.f16563j = a(0L, null);
        }

        public final F3.n a(long j10, String str) {
            Map mapB = F.f16506u0;
            if (str != null && !str.startsWith("W/")) {
                mapB = Uf.G.a().f(mapB).d("If-Range", str).b();
            }
            Map map = Collections.EMPTY_MAP;
            String str2 = F.this.f16536j;
            Uri uri = this.f16554a;
            F3.m.u(uri, "The uri must be set.");
            return new F3.n(uri, 1, null, 0L, j10, -1L, str2, 6, mapB);
        }

        @Override // V3.j.d
        public final void cancelLoad() {
            this.f16560g = true;
        }

        @Override // V3.j.d
        public final void load() throws IOException {
            F3.f c1866p;
            InterfaceC2806n interfaceC2806n;
            int i10;
            int iC = 0;
            String str = null;
            while (iC == 0 && !this.f16560g) {
                try {
                    long j10 = this.f16559f.f27974a;
                    F3.n nVarA = a(j10, str);
                    this.f16563j = nVarA;
                    long jB = this.f16555b.b(nVarA);
                    if (this.f16560g) {
                        if (iC != 1 && this.f16556c.a() != -1) {
                            this.f16559f.f27974a = this.f16556c.a();
                        }
                        F3.m.z(this.f16555b);
                        return;
                    }
                    List<String> list = this.f16555b.f3704a.getResponseHeaders().get("ETag");
                    str = (list == null || list.isEmpty()) ? null : list.get(0);
                    if (jB != -1) {
                        jB += j10;
                        F f10 = F.this;
                        f10.f16512T.post(new RunnableC1430m0(f10, 1));
                    }
                    long j11 = jB;
                    F.this.f16514V = p255m4.b.b(this.f16555b.f3704a.getResponseHeaders());
                    F3.A a10 = this.f16555b;
                    p255m4.b bVar = F.this.f16514V;
                    if (bVar == null || (i10 = bVar.f65092f) == -1) {
                        c1866p = a10;
                    } else {
                        c1866p = new C1866p(a10, i10, this);
                        F f11 = F.this;
                        f11.getClass();
                        Z3.M mS = f11.s(new d(0, true));
                        this.f16564k = mS;
                        mS.f(F.f16507v0);
                    }
                    this.f16556c.b(c1866p, this.f16554a, this.f16555b.f3704a.getResponseHeaders(), j10, j11, this.f16557d);
                    if (F.this.f16514V != null && (interfaceC2806n = this.f16556c.f16709b) != null) {
                        InterfaceC2806n interfaceC2806nD = interfaceC2806n.d();
                        if (interfaceC2806nD instanceof p375s4.d) {
                            ((p375s4.d) interfaceC2806nD).f75206s = true;
                        }
                    }
                    if (this.f16561h) {
                        C1853c c1853c = this.f16556c;
                        long j12 = this.f16562i;
                        InterfaceC2806n interfaceC2806n2 = c1853c.f16709b;
                        interfaceC2806n2.getClass();
                        interfaceC2806n2.seek(j10, j12);
                        this.f16561h = false;
                    }
                    while (iC == 0 && !this.f16560g) {
                        try {
                            this.f16558e.a();
                            C1853c c1853c2 = this.f16556c;
                            Z3.E e10 = this.f16559f;
                            InterfaceC2806n interfaceC2806n3 = c1853c2.f16709b;
                            interfaceC2806n3.getClass();
                            C2802j c2802j = c1853c2.f16710c;
                            c2802j.getClass();
                            iC = interfaceC2806n3.c(c2802j, e10);
                            long jA = this.f16556c.a();
                            if (jA > F.this.f16538k + j10) {
                                C0996n c0996n = this.f16558e;
                                synchronized (c0996n) {
                                    c0996n.f1790b = false;
                                }
                                F f12 = F.this;
                                f12.f16512T.post(f12.f16511Q);
                                j10 = jA;
                            }
                        } catch (InterruptedException unused) {
                            throw new InterruptedIOException();
                        }
                    }
                    if (iC == 1) {
                        iC = 0;
                    } else if (this.f16556c.a() != -1) {
                        this.f16559f.f27974a = this.f16556c.a();
                    }
                    F3.m.z(this.f16555b);
                } catch (Throwable th2) {
                    if (iC != 1 && this.f16556c.a() != -1) {
                        this.f16559f.f27974a = this.f16556c.a();
                    }
                    F3.m.z(this.f16555b);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c implements J {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f16566a;

        public c(int i10) {
            this.f16566a = i10;
        }

        @Override // R3.J
        public final int a(C1281b0 c1281b0, H3.f fVar, int i10) {
            F f10 = F.this;
            if (f10.v()) {
                return -3;
            }
            int i11 = this.f16566a;
            f10.q(i11);
            int iX = f10.f16516X[i11].x(c1281b0, fVar, i10, f10.f16547s0);
            if (iX == -3) {
                f10.r(i11);
            }
            return iX;
        }

        @Override // R3.J
        public final boolean isReady() {
            F f10 = F.this;
            return !f10.v() && f10.f16516X[this.f16566a].t(f10.f16547s0);
        }

        @Override // R3.J
        public final void maybeThrowError() throws IOException {
            F f10 = F.this;
            I i10 = f10.f16516X[this.f16566a];
            androidx.media3.exoplayer.drm.f fVar = i10.f16618h;
            if (fVar != null && fVar.getState() == 1) {
                androidx.media3.exoplayer.drm.f.a error = i10.f16618h.getError();
                error.getClass();
                throw error;
            }
            int minimumLoadableRetryCount = f10.f16525d.getMinimumLoadableRetryCount(f10.f16534h0);
            V3.j jVar = f10.f16550y;
            IOException iOException = jVar.f23422c;
            if (iOException != null) {
                throw iOException;
            }
            V3.j.c<? extends V3.j.d> cVar = jVar.f23421b;
            if (cVar != null) {
                if (minimumLoadableRetryCount == Integer.MIN_VALUE) {
                    minimumLoadableRetryCount = cVar.f23425a;
                }
                IOException iOException2 = cVar.f23429e;
                if (iOException2 != null && cVar.f23430f > minimumLoadableRetryCount) {
                    throw iOException2;
                }
            }
        }

        @Override // R3.J
        public final int skipData(long j10) throws Throwable {
            F f10 = F.this;
            if (f10.v()) {
                return 0;
            }
            int i10 = this.f16566a;
            f10.q(i10);
            I i11 = f10.f16516X[i10];
            int iR = i11.r(j10, f10.f16547s0);
            i11.C(iR);
            if (iR == 0) {
                f10.r(i10);
            }
            return iR;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f16568a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f16569b;

        public d(int i10, boolean z10) {
            this.f16568a = i10;
            this.f16569b = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f16568a == dVar.f16568a && this.f16569b == dVar.f16569b;
        }

        public final int hashCode() {
            return (this.f16568a * 31) + (this.f16569b ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f16570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f16571b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean[] f16572c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean[] f16573d;

        public e(T t9, boolean[] zArr) {
            this.f16570a = t9;
            this.f16571b = zArr;
            int i10 = t9.f16696a;
            this.f16572c = new boolean[i10];
            this.f16573d = new boolean[i10];
        }
    }

    static {
        HashMap map = new HashMap();
        map.put(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_NAME, "1");
        f16506u0 = Collections.unmodifiableMap(map);
        z3.r.a aVar = new z3.r.a();
        aVar.f86947a = "icy";
        aVar.f86959n = p509z3.A.n(MimeTypes.APPLICATION_ICY);
        f16507v0 = new p509z3.r(aVar);
    }

    public F(Uri uri, F3.f fVar, C1853c c1853c, androidx.media3.exoplayer.drm.k kVar, androidx.media3.exoplayer.drm.j.a aVar, V3.i iVar, z.a aVar2, G g10, V3.b bVar, String str, int i10, p509z3.r rVar, long j10, W3.a aVar3) {
        this.f16519a = uri;
        this.f16521b = fVar;
        this.f16523c = kVar;
        this.f16529f = aVar;
        this.f16525d = iVar;
        this.f16527e = aVar2;
        this.f16531g = g10;
        this.f16533h = bVar;
        this.f16536j = str;
        this.f16538k = i10;
        this.l = rVar;
        this.f16550y = aVar3 != null ? new V3.j(aVar3) : new V3.j("ProgressiveMediaPeriod");
        this.f16508H = c1853c;
        this.f16549x = j10;
        this.f16509L = new C0996n();
        this.f16510M = new C(this, 0);
        this.f16511Q = new D(this, 0);
        this.f16512T = d0.p(null);
        this.f16517Y = new d[0];
        this.f16516X = new I[0];
        this.f16515W = new a[0];
        this.f16544p0 = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f16534h0 = 1;
    }

    @Override // R3.K
    public final boolean a(androidx.media3.exoplayer.f fVar) {
        if (this.f16547s0) {
            return false;
        }
        V3.j jVar = this.f16550y;
        if (jVar.f23422c != null || this.f16545q0) {
            return false;
        }
        if ((this.f16520a0 || this.l != null) && this.f16541m0 == 0) {
            return false;
        }
        boolean zD = this.f16509L.d();
        if (jVar.b()) {
            return zD;
        }
        u();
        return true;
    }

    @Override // Z3.InterfaceC2808p
    public final void b(Z3.F f10) {
        this.f16512T.post(new L0(this, 1, f10));
    }

    @Override // V3.j.a
    public final void c(V3.j.d dVar, long j10, long j11, boolean z10) {
        b bVar = (b) dVar;
        F3.A a10 = bVar.f16555b;
        C1867q c1867q = new C1867q(bVar.f16563j, a10.f3706c, a10.f3707d, j10, j11, a10.f3705b);
        this.f16525d.getClass();
        this.f16527e.b(c1867q, 1, -1, null, 0, null, bVar.f16562i, this.f16530f0);
        if (z10) {
            return;
        }
        for (I i10 : this.f16516X) {
            i10.y(false);
        }
        if (this.f16541m0 > 0) {
            InterfaceC1870u.a aVar = this.f16513U;
            aVar.getClass();
            aVar.c(this);
        }
    }

    @Override // R3.InterfaceC1870u
    public final void d(InterfaceC1870u.a aVar, long j10) {
        this.f16513U = aVar;
        p509z3.r rVar = this.l;
        if (rVar == null) {
            this.f16509L.d();
            u();
        } else {
            track(0, 3).f(rVar);
            t(new Z3.C(com.google.android.exoplayer2.C.TIME_UNSET, new long[]{0}, new long[]{0}));
            endTracks();
            this.f16544p0 = j10;
        }
    }

    @Override // R3.InterfaceC1870u
    public final void discardBuffer(long j10, boolean z10) throws Throwable {
        if (this.f16524c0) {
            return;
        }
        l();
        if (o()) {
            return;
        }
        boolean[] zArr = this.f16526d0.f16572c;
        int length = this.f16516X.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f16516X[i10].i(j10, z10, zArr[i10]);
        }
    }

    @Override // V3.j.a
    public final void e(V3.j.d dVar, long j10, long j11, int i10) {
        b bVar = (b) dVar;
        F3.A a10 = bVar.f16555b;
        this.f16527e.e(i10 == 0 ? new C1867q(bVar.f16563j, j10) : new C1867q(bVar.f16563j, a10.f3706c, a10.f3707d, j10, j11, a10.f3705b), 1, -1, null, 0, null, bVar.f16562i, this.f16530f0, i10);
    }

    @Override // Z3.InterfaceC2808p
    public final void endTracks() {
        this.f16518Z = true;
        this.f16512T.post(this.f16510M);
    }

    @Override // V3.j.a
    public final void f(V3.j.d dVar, long j10, long j11) {
        b bVar = (b) dVar;
        if (this.f16530f0 == com.google.android.exoplayer2.C.TIME_UNSET && this.f16528e0 != null) {
            long jN = n(true);
            long j12 = jN == Long.MIN_VALUE ? 0L : jN + 10000;
            this.f16530f0 = j12;
            this.f16531g.v(j12, this.f16528e0, this.f16532g0);
        }
        F3.A a10 = bVar.f16555b;
        C1867q c1867q = new C1867q(bVar.f16563j, a10.f3706c, a10.f3707d, j10, j11, a10.f3705b);
        this.f16525d.getClass();
        this.f16527e.c(c1867q, 1, -1, null, 0, null, bVar.f16562i, this.f16530f0);
        this.f16547s0 = true;
        InterfaceC1870u.a aVar = this.f16513U;
        aVar.getClass();
        aVar.c(this);
    }

    @Override // R3.InterfaceC1870u
    public final long g(U3.q[] qVarArr, boolean[] zArr, J[] jArr, boolean[] zArr2, long j10) {
        U3.q qVar;
        l();
        e eVar = this.f16526d0;
        T t9 = eVar.f16570a;
        boolean[] zArr3 = eVar.f16572c;
        int i10 = this.f16541m0;
        int i11 = 0;
        for (int i12 = 0; i12 < qVarArr.length; i12++) {
            J j11 = jArr[i12];
            if (j11 != null && (qVarArr[i12] == null || !zArr[i12])) {
                int i13 = ((c) j11).f16566a;
                F3.m.y(zArr3[i13]);
                this.f16541m0--;
                zArr3[i13] = false;
                jArr[i12] = null;
            }
        }
        boolean z10 = !this.f16537j0 ? j10 == 0 || this.f16524c0 : i10 != 0;
        for (int i14 = 0; i14 < qVarArr.length; i14++) {
            if (jArr[i14] == null && (qVar = qVarArr[i14]) != null) {
                F3.m.y(qVar.length() == 1);
                F3.m.y(qVar.getIndexInTrackGroup(0) == 0);
                int iB = t9.b(qVar.getTrackGroup());
                F3.m.y(!zArr3[iB]);
                this.f16541m0++;
                zArr3[iB] = true;
                this.f16540l0 = qVar.getSelectedFormat().f86921u | this.f16540l0;
                jArr[i14] = new c(iB);
                zArr2[i14] = true;
                if (!z10) {
                    I i15 = this.f16516X[iB];
                    z10 = (i15.p() == 0 || i15.A(j10, true)) ? false : true;
                }
            }
        }
        if (this.f16541m0 == 0) {
            this.f16545q0 = false;
            this.f16539k0 = false;
            this.f16540l0 = false;
            V3.j jVar = this.f16550y;
            if (jVar.b()) {
                I[] iArr = this.f16516X;
                int length = iArr.length;
                while (i11 < length) {
                    iArr[i11].j();
                    i11++;
                }
                jVar.a();
            } else {
                this.f16547s0 = false;
                for (I i16 : this.f16516X) {
                    i16.y(false);
                }
            }
        } else if (z10) {
            j10 = seekToUs(j10);
            while (i11 < jArr.length) {
                if (jArr[i11] != null) {
                    zArr2[i11] = true;
                }
                i11++;
            }
        }
        this.f16537j0 = true;
        return j10;
    }

    @Override // R3.K
    public final long getBufferedPositionUs() {
        long jN;
        boolean z10;
        long j10;
        l();
        if (this.f16547s0 || this.f16541m0 == 0) {
            return Long.MIN_VALUE;
        }
        if (o()) {
            return this.f16544p0;
        }
        if (this.f16522b0) {
            int length = this.f16516X.length;
            jN = Long.MAX_VALUE;
            for (int i10 = 0; i10 < length; i10++) {
                e eVar = this.f16526d0;
                if (eVar.f16571b[i10] && eVar.f16572c[i10]) {
                    I i11 = this.f16516X[i10];
                    synchronized (i11) {
                        z10 = i11.f16633y;
                    }
                    if (z10) {
                        continue;
                    } else {
                        I i12 = this.f16516X[i10];
                        synchronized (i12) {
                            j10 = i12.w;
                        }
                        jN = Math.min(jN, j10);
                    }
                }
            }
        } else {
            jN = Long.MAX_VALUE;
        }
        if (jN == Long.MAX_VALUE) {
            jN = n(false);
        }
        return jN == Long.MIN_VALUE ? this.f16543o0 : jN;
    }

    @Override // R3.K
    public final long getNextLoadPositionUs() {
        return getBufferedPositionUs();
    }

    @Override // R3.InterfaceC1870u
    public final T getTrackGroups() {
        l();
        return this.f16526d0.f16570a;
    }

    @Override // R3.InterfaceC1870u
    public final long i(long j10, A0 a10) {
        l();
        if (!this.f16528e0.isSeekable()) {
            return 0L;
        }
        Z3.F.a seekPoints = this.f16528e0.getSeekPoints(j10);
        return a10.a(j10, seekPoints.f27975a.f27980a, seekPoints.f27976b.f27980a);
    }

    @Override // R3.K
    public final boolean isLoading() {
        boolean z10;
        if (this.f16547s0 || !this.f16550y.b()) {
            return false;
        }
        C0996n c0996n = this.f16509L;
        synchronized (c0996n) {
            z10 = c0996n.f1790b;
        }
        return z10;
    }

    @Override // V3.j.a
    public final V3.j.b j(V3.j.d dVar, long j10, long j11, IOException iOException, int i10) {
        V3.j.b bVar;
        Z3.F f10;
        b bVar2 = (b) dVar;
        F3.A a10 = bVar2.f16555b;
        C1867q c1867q = new C1867q(bVar2.f16563j, a10.f3706c, a10.f3707d, j10, j11, a10.f3705b);
        d0.e0(bVar2.f16562i);
        d0.e0(this.f16530f0);
        long jA = this.f16525d.a(new V3.i.c(i10, iOException));
        if (jA == com.google.android.exoplayer2.C.TIME_UNSET) {
            bVar = V3.j.f23419f;
        } else {
            int iM = m();
            int i11 = iM > this.f16546r0 ? 1 : 0;
            if (this.f16542n0 || !((f10 = this.f16528e0) == null || f10.getDurationUs() == com.google.android.exoplayer2.C.TIME_UNSET)) {
                this.f16546r0 = iM;
            } else if (!this.f16520a0 || v()) {
                this.f16539k0 = this.f16520a0;
                this.f16543o0 = 0L;
                this.f16546r0 = 0;
                for (I i12 : this.f16516X) {
                    i12.y(false);
                }
                bVar2.f16559f.f27974a = 0L;
                bVar2.f16562i = 0L;
                bVar2.f16561h = true;
                bVar2.l = false;
            } else {
                this.f16545q0 = true;
                bVar = V3.j.f23418e;
            }
            bVar = new V3.j.b(i11, jA);
        }
        int i13 = bVar.f23423a;
        this.f16527e.d(c1867q, 1, -1, null, 0, null, bVar2.f16562i, this.f16530f0, iOException, !(i13 == 0 || i13 == 1));
        return bVar;
    }

    @Override // R3.I.c
    public final void k() {
        this.f16512T.post(this.f16510M);
    }

    public final void l() {
        F3.m.y(this.f16520a0);
        this.f16526d0.getClass();
        this.f16528e0.getClass();
    }

    public final int m() {
        int i10 = 0;
        for (I i11 : this.f16516X) {
            i10 += i11.f16626q + i11.f16625p;
        }
        return i10;
    }

    @Override // R3.InterfaceC1870u
    public final void maybeThrowPrepareError() throws IOException {
        int minimumLoadableRetryCount = this.f16525d.getMinimumLoadableRetryCount(this.f16534h0);
        V3.j jVar = this.f16550y;
        IOException iOException = jVar.f23422c;
        if (iOException != null) {
            throw iOException;
        }
        V3.j.c<? extends V3.j.d> cVar = jVar.f23421b;
        if (cVar != null) {
            if (minimumLoadableRetryCount == Integer.MIN_VALUE) {
                minimumLoadableRetryCount = cVar.f23425a;
            }
            IOException iOException2 = cVar.f23429e;
            if (iOException2 != null && cVar.f23430f > minimumLoadableRetryCount) {
                throw iOException2;
            }
        }
        if (this.f16547s0 && !this.f16520a0) {
            throw p509z3.B.a(null, "Loading finished before preparation is complete.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x001a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    public final long n(boolean z10) {
        I i10;
        long jMax = Long.MIN_VALUE;
        for (int i11 = 0; i11 < this.f16516X.length; i11++) {
            if (z10) {
                i10 = this.f16516X[i11];
                synchronized (i10) {
                    jMax = Math.max(jMax, i10.w);
                }
            } else {
                e eVar = this.f16526d0;
                eVar.getClass();
                if (eVar.f16572c[i11]) {
                    i10 = this.f16516X[i11];
                    synchronized (i10) {
                    }
                    jMax = Math.max(jMax, i10.w);
                } else {
                    continue;
                }
            }
        }
        return jMax;
    }

    public final boolean o() {
        return this.f16544p0 != com.google.android.exoplayer2.C.TIME_UNSET;
    }

    @Override // V3.j.e
    public final void onLoaderReleased() {
        for (I i10 : this.f16516X) {
            i10.y(true);
            androidx.media3.exoplayer.drm.f fVar = i10.f16618h;
            if (fVar != null) {
                fVar.d(i10.f16615e);
                i10.f16618h = null;
                i10.f16617g = null;
            }
        }
        C1853c c1853c = this.f16508H;
        InterfaceC2806n interfaceC2806n = c1853c.f16709b;
        if (interfaceC2806n != null) {
            interfaceC2806n.release();
            c1853c.f16709b = null;
        }
        c1853c.f16710c = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p() {
        long j10;
        p509z3.z zVarA;
        int i10;
        char c10;
        char c11 = 0;
        if (this.f16548t0 || this.f16520a0 || !this.f16518Z || this.f16528e0 == null) {
            return;
        }
        for (I i11 : this.f16516X) {
            if (i11.s() == null) {
                return;
            }
        }
        C0996n c0996n = this.f16509L;
        synchronized (c0996n) {
            c0996n.f1790b = false;
        }
        int length = this.f16516X.length;
        int i12 = 0;
        int i13 = -1;
        for (int i14 = 0; i14 < length; i14++) {
            p509z3.r rVarS = this.f16516X[i14].s();
            rVarS.getClass();
            int iH = p509z3.A.h(rVarS.f86915o);
            char c12 = 2;
            if (iH == 1) {
                c10 = 3;
            } else if (iH == 2) {
                c10 = 4;
            } else if (iH != 3) {
                c10 = iH != 4 ? (char) 0 : (char) 2;
            } else {
                c10 = 1;
            }
            if (i13 == 1) {
                c12 = 3;
            } else if (i13 == 2) {
                c12 = 4;
            } else if (i13 == 3) {
                c12 = 1;
            } else if (i13 != 4) {
                c12 = 0;
            }
            if (c10 > c12) {
                i12 = i14;
                i13 = iH;
            }
        }
        p509z3.N[] nArr = new p509z3.N[length];
        boolean[] zArr = new boolean[length];
        int i15 = 0;
        while (true) {
            j10 = this.f16549x;
            if (i15 >= length) {
                break;
            }
            p509z3.r rVarS2 = this.f16516X[i15].s();
            rVarS2.getClass();
            String str = rVarS2.f86915o;
            boolean zI = p509z3.A.i(str);
            boolean z10 = (zI || p509z3.A.m(str)) ? true : c11;
            zArr[i15] = z10;
            char c13 = c11;
            this.f16522b0 = (this.f16522b0 ? 1 : 0) | (z10 ? 1 : 0);
            this.f16524c0 = (j10 != com.google.android.exoplayer2.C.TIME_UNSET && length == 1 && p509z3.A.k(str)) ? 1 : c13;
            p255m4.b bVar = this.f16514V;
            if (bVar != null) {
                if (zI || this.f16517Y[i15].f16569b) {
                    p509z3.z zVar = rVarS2.l;
                    if (zVar == null) {
                        z3.z.a[] aVarArr = new z3.z.a[1];
                        aVarArr[c13] = bVar;
                        zVarA = new p509z3.z(aVarArr);
                    } else {
                        z3.z.a[] aVarArr2 = new z3.z.a[1];
                        aVarArr2[c13] = bVar;
                        zVarA = zVar.a(aVarArr2);
                    }
                    z3.r.a aVarA = rVarS2.a();
                    aVarA.f86957k = zVarA;
                    rVarS2 = new p509z3.r(aVarA);
                }
                if (zI && rVarS2.f86909h == -1 && rVarS2.f86910i == -1 && (i10 = bVar.f65087a) != -1) {
                    z3.r.a aVarA2 = rVarS2.a();
                    aVarA2.f86954h = i10;
                    rVarS2 = new p509z3.r(aVarA2);
                }
            }
            int iA = this.f16523c.a(rVarS2);
            z3.r.a aVarA3 = rVarS2.a();
            aVarA3.f86940O = iA;
            p509z3.r rVar = new p509z3.r(aVarA3);
            if (i15 != i12) {
                z3.r.a aVarA4 = rVar.a();
                aVarA4.l = Integer.toString(i12);
                rVar = new p509z3.r(aVarA4);
            }
            nArr[i15] = new p509z3.N(Integer.toString(i15), rVar);
            this.f16540l0 = rVar.f86921u | this.f16540l0;
            this.f16516X[i15].B(this.f16535i0);
            i15++;
            c11 = c13;
        }
        this.f16526d0 = new e(new T(nArr), zArr);
        if (this.f16524c0 && this.f16530f0 == com.google.android.exoplayer2.C.TIME_UNSET) {
            this.f16530f0 = j10;
            this.f16528e0 = new E(this, this.f16528e0);
        }
        this.f16531g.v(this.f16530f0, this.f16528e0, this.f16532g0);
        this.f16520a0 = true;
        InterfaceC1870u.a aVar = this.f16513U;
        aVar.getClass();
        aVar.b(this);
    }

    public final void q(int i10) {
        l();
        e eVar = this.f16526d0;
        boolean[] zArr = eVar.f16573d;
        if (zArr[i10]) {
            return;
        }
        p509z3.r rVar = eVar.f16570a.a(i10).f86553d[0];
        int iH = p509z3.A.h(rVar.f86915o);
        long j10 = this.f16543o0;
        z.a aVar = this.f16527e;
        aVar.a(new X0(aVar, 1, new C1869t(1, iH, rVar, 0, null, d0.e0(j10), com.google.android.exoplayer2.C.TIME_UNSET)));
        zArr[i10] = true;
    }

    public final void r(int i10) {
        l();
        if (this.f16545q0) {
            if ((!this.f16522b0 || this.f16526d0.f16571b[i10]) && !this.f16516X[i10].t(false)) {
                this.f16544p0 = 0L;
                this.f16545q0 = false;
                this.f16539k0 = true;
                this.f16543o0 = 0L;
                this.f16546r0 = 0;
                for (I i11 : this.f16516X) {
                    i11.y(false);
                }
                InterfaceC1870u.a aVar = this.f16513U;
                aVar.getClass();
                aVar.c(this);
            }
        }
    }

    @Override // R3.InterfaceC1870u
    public final long readDiscontinuity() {
        if (this.f16540l0) {
            this.f16540l0 = false;
            return this.f16543o0;
        }
        if (!this.f16539k0) {
            return com.google.android.exoplayer2.C.TIME_UNSET;
        }
        if (!this.f16547s0 && m() <= this.f16546r0) {
            return com.google.android.exoplayer2.C.TIME_UNSET;
        }
        this.f16539k0 = false;
        return this.f16543o0;
    }

    @Override // R3.K
    public final void reevaluateBuffer(long j10) {
        boolean z10;
        if (this.f16541m0 <= 0 || o()) {
            return;
        }
        boolean z11 = false;
        if (this.f16535i0 != Long.MIN_VALUE) {
            l();
            int i10 = 0;
            boolean z12 = true;
            while (true) {
                I[] iArr = this.f16516X;
                if (i10 >= iArr.length) {
                    break;
                }
                e eVar = this.f16526d0;
                if (eVar.f16572c[i10] && (eVar.f16571b[i10] || !this.f16522b0)) {
                    I i11 = iArr[i10];
                    synchronized (i11) {
                        z10 = i11.f16632x != -1;
                    }
                    z12 &= z10;
                }
                i10++;
            }
            z11 = z12;
        }
        if (z11) {
            this.f16547s0 = true;
        }
    }

    public final Z3.M s(d dVar) {
        int length = this.f16516X.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (dVar.equals(this.f16517Y[i10])) {
                return this.f16516X[i10];
            }
        }
        if (this.f16518Z) {
            C1005x.g("Extractor added new track (id=" + dVar.f16568a + ") after finishing tracks.");
            return new C2804l();
        }
        androidx.media3.exoplayer.drm.k kVar = this.f16523c;
        kVar.getClass();
        I i11 = new I(this.f16533h, kVar, this.f16529f);
        a aVar = new a(i11);
        i11.f16616f = this;
        int i12 = length + 1;
        d[] dVarArr = (d[]) Arrays.copyOf(this.f16517Y, i12);
        dVarArr[length] = dVar;
        this.f16517Y = dVarArr;
        I[] iArr = (I[]) Arrays.copyOf(this.f16516X, i12);
        iArr[length] = i11;
        this.f16516X = iArr;
        a[] aVarArr = (a[]) Arrays.copyOf(this.f16515W, i12);
        aVarArr[length] = aVar;
        this.f16515W = aVarArr;
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Code duplicated, block: B:43:0x008d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0092 A[LOOP:1: B:44:0x0090->B:45:0x0092, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x009e  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a7 A[LOOP:2: B:49:0x00a5->B:50:0x00a7, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x008d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x009e, please report this as an issue */
    @Override // R3.InterfaceC1870u
    public final long seekToUs(long j10) {
        int i10;
        l();
        boolean[] zArr = this.f16526d0.f16571b;
        if (!this.f16528e0.isSeekable()) {
            j10 = 0;
        }
        this.f16539k0 = false;
        boolean z10 = true;
        boolean z11 = this.f16543o0 == j10;
        this.f16543o0 = j10;
        if (o()) {
            this.f16544p0 = j10;
            return j10;
        }
        int i11 = this.f16534h0;
        V3.j jVar = this.f16550y;
        if (i11 == 7 || !(this.f16547s0 || jVar.b())) {
            this.f16545q0 = false;
            this.f16544p0 = j10;
            this.f16547s0 = false;
            this.f16540l0 = false;
            if (jVar.b()) {
                for (I i12 : this.f16516X) {
                    i12.j();
                }
                jVar.a();
                return j10;
            }
            jVar.f23422c = null;
            for (I i13 : this.f16516X) {
                i13.y(false);
            }
        } else {
            int length = this.f16516X.length;
            for (int i14 = 0; i14 < length; i14++) {
                I i15 = this.f16516X[i14];
                if (this.f16515W[i14].f16553d.get() == a.EnumC0184a.PASS_THROUGH && (i15.p() != 0 || !z11)) {
                    if (!(this.f16524c0 ? i15.z(i15.f16626q) : i15.A(j10, this.f16547s0)) && (zArr[i14] || !this.f16522b0)) {
                        z10 = false;
                        break;
                    }
                }
            }
            if (!z10) {
                this.f16545q0 = false;
                this.f16544p0 = j10;
                this.f16547s0 = false;
                this.f16540l0 = false;
                if (jVar.b()) {
                    while (i < r0) {
                        i12.j();
                    }
                    jVar.a();
                    return j10;
                }
                jVar.f23422c = null;
                while (i10 < r0) {
                    i13.y(false);
                }
            }
        }
        return j10;
    }

    public final void t(Z3.F f10) {
        this.f16528e0 = this.f16514V == null ? f10 : new Z3.F.b(com.google.android.exoplayer2.C.TIME_UNSET);
        this.f16530f0 = f10.getDurationUs();
        boolean z10 = !this.f16542n0 && f10.getDurationUs() == com.google.android.exoplayer2.C.TIME_UNSET;
        this.f16532g0 = z10;
        this.f16534h0 = z10 ? 7 : 1;
        if (this.f16520a0) {
            this.f16531g.v(this.f16530f0, f10, z10);
        } else {
            p();
        }
    }

    @Override // Z3.InterfaceC2808p
    public final Z3.M track(int i10, int i11) {
        return s(new d(i10, false));
    }

    public final void u() {
        b bVar = new b(this.f16519a, this.f16521b, this.f16508H, this, this.f16509L);
        if (this.f16520a0) {
            F3.m.y(o());
            long j10 = this.f16535i0;
            if (j10 == Long.MIN_VALUE) {
                j10 = this.f16530f0;
            }
            if (j10 != com.google.android.exoplayer2.C.TIME_UNSET && this.f16544p0 > j10) {
                this.f16547s0 = true;
                this.f16544p0 = com.google.android.exoplayer2.C.TIME_UNSET;
                return;
            }
            Z3.F f10 = this.f16528e0;
            f10.getClass();
            long j11 = f10.getSeekPoints(this.f16544p0).f27975a.f27981b;
            long j12 = this.f16544p0;
            bVar.f16559f.f27974a = j11;
            bVar.f16562i = j12;
            bVar.f16561h = true;
            bVar.l = false;
            for (I i10 : this.f16516X) {
                i10.f16629t = this.f16544p0;
            }
            this.f16544p0 = com.google.android.exoplayer2.C.TIME_UNSET;
        }
        this.f16546r0 = m();
        this.f16550y.d(bVar, this, this.f16525d.getMinimumLoadableRetryCount(this.f16534h0));
    }

    public final boolean v() {
        return this.f16539k0 || o();
    }
}
