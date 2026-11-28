package androidx.media3.exoplayer;

import C3.C0996n;
import C3.C1005x;
import C3.InterfaceC1001t;
import C3.P;
import C3.Q;
import C3.S;
import C3.d0;
import F3.m;
import I3.A;
import I3.A0;
import I3.B0;
import I3.C1286g;
import I3.C1287h;
import I3.C1290k;
import I3.C1300v;
import I3.W;
import I3.Z;
import I3.c0;
import I3.e0;
import I3.s0;
import I3.t0;
import I3.u0;
import I3.v0;
import I3.w0;
import I3.x0;
import I3.z0;
import J3.InterfaceC1326a;
import J3.R0;
import R3.C1852b;
import R3.InterfaceC1870u;
import R3.InterfaceC1871v;
import R3.J;
import R3.K;
import R3.L;
import R3.T;
import U3.q;
import U3.v;
import U3.w;
import Uf.l0;
import X3.n;
import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import p509z3.B;
import p509z3.C7038a;
import p509z3.C7043f;
import p509z3.C7059w;
import p509z3.E;
import p509z3.M;
import p509z3.r;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Handler.Callback, InterfaceC1870u.a, i.a, n {

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public static final long f31763J0 = d0.e0(10000);

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public long f31764A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public int f31765B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public boolean f31766C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public C1290k f31767D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public long f31768E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public ExoPlayer.c f31769F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public long f31770G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final boolean f31771H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public boolean f31772H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public float f31773I0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final C1287h f31774L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final ArrayList<C0373d> f31775M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final Q f31776Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final C1300v f31777T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final androidx.media3.exoplayer.g f31778U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final h f31779V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final C1286g f31780W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final long f31781X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final R0 f31782Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final InterfaceC1326a f31783Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x0[] f31784a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final InterfaceC1001t f31785a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k[] f31786b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final boolean f31787b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean[] f31788c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final A3.g f31789c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v f31790d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final boolean f31791d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f31792e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public A0 f31793e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.media3.exoplayer.e f31794f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public z0 f31795f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final V3.d f31796g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f31797g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final InterfaceC1001t f31798h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f31799h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public g f31800i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t0 f31801j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f31802j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Looper f31803k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public s0 f31804k0;
    public final M.d l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public e f31805l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f31806m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f31807n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f31808o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f31809p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public long f31810q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f31811r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f31812s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f31813t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f31814u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f31815v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f31816w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final M.b f31817x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f31818x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final long f31819y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public g f31820y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public long f31821z0;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements j.a {
        public a() {
        }

        @Override // androidx.media3.exoplayer.j.a
        public final void a() {
            d.this.f31815v0 = true;
        }

        @Override // androidx.media3.exoplayer.j.a
        public final void b() {
            d dVar = d.this;
            if (dVar.f31797g0) {
                dVar.f31795f0.getClass();
            } else if (!dVar.f31816w0) {
                return;
            }
            dVar.f31798h.sendEmptyMessage(2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f31823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final L f31824b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f31825c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f31826d;

        public b() {
            throw null;
        }

        public b(ArrayList arrayList, L l, int i10, long j10) {
            this.f31823a = arrayList;
            this.f31824b = l;
            this.f31825c = i10;
            this.f31826d = j10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f31827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f31828b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f31829c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final L f31830d;

        public c(int i10, int i11, int i12, L l) {
            this.f31827a = i10;
            this.f31828b = i11;
            this.f31829c = i12;
            this.f31830d = l;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0373d implements Comparable<C0373d> {
        @Override // java.lang.Comparable
        public final int compareTo(C0373d c0373d) {
            c0373d.getClass();
            return 0;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f31831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public s0 f31832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f31833c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f31834d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f31835e;

        public e(s0 s0Var) {
            this.f31832b = s0Var;
        }

        public final void a(int i10) {
            this.f31831a |= i10 > 0;
            this.f31833c += i10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC1871v.b f31836a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f31837b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f31838c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f31839d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f31840e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f31841f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f31842g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f31843h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f31844i;

        public f(InterfaceC1871v.b bVar, long j10, long j11, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10) {
            this.f31836a = bVar;
            this.f31837b = j10;
            this.f31838c = j11;
            this.f31839d = z10;
            this.f31840e = z11;
            this.f31841f = z12;
            this.f31842g = z13;
            this.f31843h = z14;
            this.f31844i = i10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final M f31845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f31846b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f31847c;

        public g(M m10, int i10, long j10) {
            this.f31845a = m10;
            this.f31846b = i10;
            this.f31847c = j10;
        }
    }

    public d(Context context, j[] jVarArr, j[] jVarArr2, v vVar, w wVar, androidx.media3.exoplayer.e eVar, V3.d dVar, int i10, boolean z10, InterfaceC1326a interfaceC1326a, A0 a10, C1286g c1286g, long j10, Looper looper, Q q2, C1300v c1300v, R0 r10, final n nVar, boolean z11) {
        Looper looper2;
        ExoPlayer.c cVar = ExoPlayer.c.f31642a;
        this.f31770G0 = C.TIME_UNSET;
        this.f31777T = c1300v;
        this.f31790d = vVar;
        this.f31792e = wVar;
        this.f31794f = eVar;
        this.f31796g = dVar;
        this.f31812s0 = i10;
        this.f31813t0 = z10;
        this.f31793e0 = a10;
        this.f31780W = c1286g;
        this.f31781X = j10;
        boolean z12 = false;
        this.f31807n0 = false;
        this.f31776Q = q2;
        this.f31782Y = r10;
        this.f31769F0 = cVar;
        this.f31783Z = interfaceC1326a;
        this.f31773I0 = 1.0f;
        this.f31795f0 = z0.f7190b;
        this.f31791d0 = z11;
        this.f31768E0 = C.TIME_UNSET;
        this.f31810q0 = C.TIME_UNSET;
        this.f31819y = eVar.getBackBufferDurationUs();
        this.f31771H = eVar.retainBackBufferFromKeyframe();
        M.a aVar = M.f86495a;
        s0 s0VarK = s0.k(wVar);
        this.f31804k0 = s0VarK;
        this.f31805l0 = new e(s0VarK);
        this.f31786b = new k[jVarArr.length];
        this.f31788c = new boolean[jVarArr.length];
        k.a aVarB = vVar.b();
        this.f31784a = new x0[jVarArr.length];
        boolean z13 = false;
        for (int i11 = 0; i11 < jVarArr.length; i11++) {
            jVarArr[i11].m(i11, r10, q2);
            this.f31786b[i11] = jVarArr[i11].getCapabilities();
            if (aVarB != null) {
                androidx.media3.exoplayer.a aVar2 = (androidx.media3.exoplayer.a) this.f31786b[i11];
                synchronized (aVar2.f31648a) {
                    aVar2.f31647T = aVarB;
                }
            }
            j jVar = jVarArr2[i11];
            if (jVar != null) {
                jVar.m(i11, r10, q2);
                z13 = true;
            }
            this.f31784a[i11] = new x0(jVarArr[i11], jVarArr2[i11], i11);
        }
        this.f31787b0 = z13;
        this.f31774L = new C1287h(this, q2);
        this.f31775M = new ArrayList<>();
        this.l = new M.d();
        this.f31817x = new M.b();
        m.y(vVar.f22049a == null);
        vVar.f22049a = this;
        vVar.f22050b = dVar;
        this.f31766C0 = true;
        S sCreateHandler = q2.createHandler(looper, null);
        this.f31785a0 = sCreateHandler;
        this.f31778U = new androidx.media3.exoplayer.g(interfaceC1326a, sCreateHandler, new W(this, 0));
        this.f31779V = new h(this, interfaceC1326a, sCreateHandler, r10);
        t0 t0Var = new t0();
        this.f31801j = t0Var;
        synchronized (t0Var.f7160a) {
            try {
                if (t0Var.f7161b == null) {
                    if (t0Var.f7163d == 0 && t0Var.f7162c == null) {
                        z12 = true;
                    }
                    m.y(z12);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                    t0Var.f7162c = handlerThread;
                    handlerThread.start();
                    t0Var.f7161b = t0Var.f7162c.getLooper();
                }
                t0Var.f7163d++;
                looper2 = t0Var.f7161b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f31803k = looper2;
        S sCreateHandler2 = q2.createHandler(looper2, this);
        this.f31798h = sCreateHandler2;
        this.f31789c0 = new A3.g(context, looper2, this);
        sCreateHandler2.obtainMessage(35, new n() { // from class: I3.X
            @Override // X3.n
            public final void a(long j11, long j12, p509z3.r rVar, MediaFormat mediaFormat) {
                androidx.media3.exoplayer.d dVar2 = this.f7006a;
                dVar2.getClass();
                nVar.a(j11, j12, rVar, mediaFormat);
                dVar2.a(j11, j12, rVar, mediaFormat);
            }
        }).b();
        sCreateHandler2.obtainMessage(39, new N3.d() { // from class: I3.Y
            @Override // N3.d
            public final void a() {
                androidx.media3.exoplayer.d dVar2 = this.f7008a;
                if (dVar2.f31799h0) {
                    dVar2.f31798h.obtainMessage(37).b();
                }
            }
        }).b();
    }

    public static Pair<Object, Long> S(M m10, g gVar, boolean z10, int i10, boolean z11, M.d dVar, M.b bVar) {
        int iT;
        M m11 = gVar.f31845a;
        if (m10.p()) {
            return null;
        }
        M m12 = m11.p() ? m10 : m11;
        try {
            Pair<Object, Long> pairI = m12.i(dVar, bVar, gVar.f31846b, gVar.f31847c);
            if (!m10.equals(m12)) {
                if (m10.b(pairI.first) == -1) {
                    if (!z10 || (iT = T(dVar, bVar, i10, z11, pairI.first, m12, m10)) == -1) {
                        return null;
                    }
                    return m10.i(dVar, bVar, iT, C.TIME_UNSET);
                }
                if (m12.g(pairI.first, bVar).f86509f && m12.m(bVar.f86506c, dVar, 0L).f86545o == m12.b(pairI.first)) {
                    return m10.i(dVar, bVar, m10.g(pairI.first, bVar).f86506c, gVar.f31847c);
                }
            }
            return pairI;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(M.d dVar, M.b bVar, int i10, boolean z10, Object obj, M m10, M m11) {
        M m12 = m10;
        Object obj2 = m12.m(m12.g(obj, bVar).f86506c, dVar, 0L).f86532a;
        for (int i11 = 0; i11 < m11.o(); i11++) {
            if (m11.m(i11, dVar, 0L).f86532a.equals(obj2)) {
                return i11;
            }
        }
        int iB = m12.b(obj);
        int iH = m12.h();
        int iB2 = -1;
        int i12 = 0;
        while (i12 < iH && iB2 == -1) {
            M m13 = m12;
            int iD = m13.d(iB, bVar, dVar, i10, z10);
            if (iD == -1) {
                break;
            }
            iB2 = m11.b(m13.l(iD));
            i12++;
            m12 = m13;
            iB = iD;
        }
        if (iB2 == -1) {
            return -1;
        }
        return m11.f(iB2, bVar, false).f86506c;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [R3.K, R3.u, java.lang.Object] */
    public static boolean z(I3.d0 d0Var) {
        if (d0Var != null) {
            try {
                ?? r10 = d0Var.f7019a;
                if (d0Var.f7023e) {
                    for (J j10 : d0Var.f7021c) {
                        if (j10 != null) {
                            j10.maybeThrowError();
                        }
                    }
                } else {
                    r10.maybeThrowPrepareError();
                }
                if ((!d0Var.f7023e ? 0L : r10.getNextLoadPositionUs()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i10, InterfaceC1871v.b bVar) {
        androidx.media3.exoplayer.g gVar = this.f31778U;
        I3.d0 d0Var = gVar.l;
        if (d0Var != null && d0Var.f7025g.f7045a.equals(bVar)) {
            x0 x0Var = this.f31784a[i10];
            I3.d0 d0Var2 = gVar.l;
            int i11 = x0Var.f7184d;
            boolean z10 = (i11 == 2 || i11 == 4) && x0Var.c(d0Var2) == x0Var.f7181a;
            boolean z11 = x0Var.f7184d == 3 && x0Var.c(d0Var2) == x0Var.f7183c;
            if (z10 || z11) {
                return true;
            }
        }
        return false;
    }

    public final void A0(int i10, int i11, int i12, boolean z10) throws C1290k {
        boolean z11 = z10 && i10 != -1;
        if (i10 == -1) {
            i12 = 2;
        } else if (i12 == 2) {
            i12 = 1;
        }
        boolean z12 = this.f31797g0;
        if (i10 == 0) {
            i11 = 1;
        } else if (i11 == 1) {
            i11 = z12 ? 4 : 0;
        }
        s0 s0Var = this.f31804k0;
        if (s0Var.l == z11 && s0Var.f7152n == i11 && s0Var.f7151m == i12) {
            return;
        }
        this.f31804k0 = s0Var.e(i12, i11, z11);
        D0(false, false);
        androidx.media3.exoplayer.g gVar = this.f31778U;
        for (I3.d0 d0Var = gVar.f32000j; d0Var != null; d0Var = d0Var.f7030m) {
            for (q qVar : d0Var.f7032o.f22053c) {
                if (qVar != null) {
                    qVar.e(z11);
                }
            }
        }
        if (!r0()) {
            v0();
            B0();
            s0 s0Var2 = this.f31804k0;
            if (s0Var2.f7154p) {
                this.f31804k0 = s0Var2.i(false);
            }
            gVar.n(this.f31821z0);
            return;
        }
        int i13 = this.f31804k0.f7144e;
        InterfaceC1001t interfaceC1001t = this.f31798h;
        if (i13 != 3) {
            if (i13 == 2) {
                interfaceC1001t.sendEmptyMessage(2);
                return;
            }
            return;
        }
        C1287h c1287h = this.f31774L;
        c1287h.f7082f = true;
        B0 b10 = c1287h.f7077a;
        if (!b10.f6971b) {
            b10.f6970a.getClass();
            b10.f6973d = SystemClock.elapsedRealtime();
            b10.f6971b = true;
        }
        t0();
        interfaceC1001t.sendEmptyMessage(2);
    }

    public final boolean B() {
        I3.d0 d0Var = this.f31778U.f32000j;
        long j10 = d0Var.f7025g.f7050f;
        if (d0Var.f7023e) {
            return j10 == C.TIME_UNSET || this.f31804k0.f7157s < j10 || !r0();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00e1  */
    /* JADX WARN: Type inference failed for: r2v21, types: [R3.u, java.lang.Object] */
    public final void B0() throws C1290k {
        int i10;
        long j10;
        E playbackParameters;
        long j11;
        float f10;
        I3.d0 d0Var = this.f31778U.f32000j;
        if (d0Var == null) {
            return;
        }
        long discontinuity = d0Var.f7023e ? d0Var.f7019a.readDiscontinuity() : -9223372036854775807L;
        if (discontinuity != C.TIME_UNSET) {
            if (!d0Var.g()) {
                this.f31778U.p(d0Var);
                u(false);
                C();
            }
            Q(discontinuity, true);
            if (discontinuity != this.f31804k0.f7157s) {
                s0 s0Var = this.f31804k0;
                i10 = 16;
                j10 = 0;
                this.f31804k0 = y(s0Var.f7141b, discontinuity, s0Var.f7142c, discontinuity, true, 5);
            } else {
                i10 = 16;
                j10 = 0;
            }
        } else {
            i10 = 16;
            j10 = 0;
            C1287h c1287h = this.f31774L;
            boolean z10 = d0Var != this.f31778U.f32001k;
            j jVar = c1287h.f7079c;
            B0 b10 = c1287h.f7077a;
            if (jVar == null || jVar.isEnded() || ((z10 && c1287h.f7079c.getState() != 2) || (!c1287h.f7079c.isReady() && (z10 || c1287h.f7079c.hasReadStreamToEnd())))) {
                c1287h.f7081e = true;
                if (c1287h.f7082f && !b10.f6971b) {
                    b10.f6970a.getClass();
                    b10.f6973d = SystemClock.elapsedRealtime();
                    b10.f6971b = true;
                }
            } else {
                c0 c0Var = c1287h.f7080d;
                c0Var.getClass();
                long positionUs = c0Var.getPositionUs();
                if (!c1287h.f7081e) {
                    b10.a(positionUs);
                    playbackParameters = c0Var.getPlaybackParameters();
                    if (!playbackParameters.equals(b10.f6974e)) {
                        b10.b(playbackParameters);
                        c1287h.f7078b.f31798h.obtainMessage(16, playbackParameters).b();
                    }
                } else if (positionUs >= b10.getPositionUs()) {
                    c1287h.f7081e = false;
                    if (c1287h.f7082f && !b10.f6971b) {
                        b10.f6970a.getClass();
                        b10.f6973d = SystemClock.elapsedRealtime();
                        b10.f6971b = true;
                    }
                    b10.a(positionUs);
                    playbackParameters = c0Var.getPlaybackParameters();
                    if (!playbackParameters.equals(b10.f6974e)) {
                        b10.b(playbackParameters);
                        c1287h.f7078b.f31798h.obtainMessage(16, playbackParameters).b();
                    }
                } else if (b10.f6971b) {
                    b10.a(b10.getPositionUs());
                    b10.f6971b = false;
                }
            }
            long positionUs2 = c1287h.getPositionUs();
            this.f31821z0 = positionUs2;
            long j12 = positionUs2 - d0Var.f7033p;
            long j13 = this.f31804k0.f7157s;
            if (!this.f31775M.isEmpty() && !this.f31804k0.f7141b.b()) {
                if (this.f31766C0) {
                    j13--;
                    this.f31766C0 = false;
                }
                s0 s0Var2 = this.f31804k0;
                int iB = s0Var2.f7140a.b(s0Var2.f7141b.f16825a);
                int iMin = Math.min(this.f31765B0, this.f31775M.size());
                C0373d c0373d = iMin > 0 ? this.f31775M.get(iMin - 1) : null;
                while (c0373d != null && (iB < 0 || (iB == 0 && 0 > j13))) {
                    int i11 = iMin - 1;
                    c0373d = i11 > 0 ? this.f31775M.get(iMin - 2) : null;
                    iMin = i11;
                }
                if (iMin < this.f31775M.size()) {
                    this.f31775M.get(iMin);
                }
                this.f31765B0 = iMin;
            }
            if (this.f31774L.g()) {
                boolean z11 = !this.f31805l0.f31834d;
                s0 s0Var3 = this.f31804k0;
                this.f31804k0 = y(s0Var3.f7141b, j12, s0Var3.f7142c, j12, z11, 6);
            } else {
                s0 s0Var4 = this.f31804k0;
                s0Var4.f7157s = j12;
                s0Var4.f7158t = SystemClock.elapsedRealtime();
            }
        }
        this.f31804k0.f7155q = this.f31778U.f32002m.d();
        s0 s0Var5 = this.f31804k0;
        s0Var5.f7156r = p(s0Var5.f7155q);
        s0 s0Var6 = this.f31804k0;
        if (s0Var6.l && s0Var6.f7144e == 3 && s0(s0Var6.f7140a, s0Var6.f7141b)) {
            s0 s0Var7 = this.f31804k0;
            float f11 = 1.0f;
            if (s0Var7.f7153o.f86454a == 1.0f) {
                C1286g c1286g = this.f31780W;
                long jM = m(s0Var7.f7140a, s0Var7.f7141b.f16825a, s0Var7.f7157s);
                long j14 = this.f31804k0.f7156r;
                if (c1286g.f7066c != C.TIME_UNSET) {
                    long j15 = jM - j14;
                    long j16 = c1286g.f7075m;
                    if (j16 == C.TIME_UNSET) {
                        c1286g.f7075m = j15;
                        c1286g.f7076n = j10;
                    } else {
                        long jMax = Math.max(j15, (long) ((j15 * 9.999871E-4f) + (j16 * 0.999f)));
                        c1286g.f7075m = jMax;
                        c1286g.f7076n = (long) ((9.999871E-4f * Math.abs(j15 - jMax)) + (c1286g.f7076n * 0.999f));
                    }
                    if (c1286g.l != C.TIME_UNSET) {
                        j11 = 1000;
                        if (SystemClock.elapsedRealtime() - c1286g.l < 1000) {
                            f11 = c1286g.f7074k;
                        }
                    } else {
                        j11 = 1000;
                    }
                    c1286g.l = SystemClock.elapsedRealtime();
                    long j17 = (c1286g.f7076n * 3) + c1286g.f7075m;
                    if (c1286g.f7071h > j17) {
                        float fN = d0.N(j11);
                        f10 = 1.0E-7f;
                        long[] jArr = {j17, c1286g.f7068e, c1286g.f7071h - (((long) ((c1286g.f7074k - 1.0f) * fN)) + ((long) ((c1286g.f7072i - 1.0f) * fN)))};
                        long j18 = jArr[0];
                        for (int i12 = 1; i12 < 3; i12++) {
                            long j19 = jArr[i12];
                            if (j19 > j18) {
                                j18 = j19;
                            }
                        }
                        c1286g.f7071h = j18;
                    } else {
                        f10 = 1.0E-7f;
                        long jK = d0.k(jM - ((long) (Math.max(0.0f, c1286g.f7074k - 1.0f) / 1.0E-7f)), c1286g.f7071h, j17);
                        c1286g.f7071h = jK;
                        long j20 = c1286g.f7070g;
                        if (j20 != C.TIME_UNSET && jK > j20) {
                            c1286g.f7071h = j20;
                        }
                    }
                    long j21 = jM - c1286g.f7071h;
                    if (Math.abs(j21) < c1286g.f7064a) {
                        c1286g.f7074k = 1.0f;
                    } else {
                        c1286g.f7074k = d0.i((f10 * j21) + 1.0f, c1286g.f7073j, c1286g.f7072i);
                    }
                    f11 = c1286g.f7074k;
                }
                if (this.f31774L.getPlaybackParameters().f86454a != f11) {
                    E e10 = new E(f11, this.f31804k0.f7153o.f86455b);
                    this.f31798h.removeMessages(i10);
                    this.f31774L.b(e10);
                    x(this.f31804k0.f7153o, this.f31774L.getPlaybackParameters().f86454a, false, false);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [R3.u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v17, types: [R3.K, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [R3.K, java.lang.Object] */
    public final void C() {
        long j10;
        long j11;
        boolean zE;
        if (z(this.f31778U.f32002m)) {
            I3.d0 d0Var = this.f31778U.f32002m;
            long jP = p(!d0Var.f7023e ? 0L : d0Var.f7019a.getNextLoadPositionUs());
            if (d0Var == this.f31778U.f32000j) {
                j10 = this.f31821z0;
                j11 = d0Var.f7033p;
            } else {
                j10 = this.f31821z0 - d0Var.f7033p;
                j11 = d0Var.f7025g.f7046b;
            }
            long j12 = j10 - j11;
            long j13 = s0(this.f31804k0.f7140a, d0Var.f7025g.f7045a) ? this.f31780W.f7071h : -9223372036854775807L;
            R0 r10 = this.f31782Y;
            M m10 = this.f31804k0.f7140a;
            InterfaceC1871v.b bVar = d0Var.f7025g.f7045a;
            float f10 = this.f31774L.getPlaybackParameters().f86454a;
            boolean z10 = this.f31804k0.l;
            androidx.media3.exoplayer.e.a aVar = new androidx.media3.exoplayer.e.a(r10, m10, bVar, j12, jP, f10, this.f31809p0, j13);
            zE = this.f31794f.e(aVar);
            I3.d0 d0Var2 = this.f31778U.f32000j;
            if (!zE && d0Var2.f7023e && jP < 500000 && (this.f31819y > 0 || this.f31771H)) {
                d0Var2.f7019a.discardBuffer(this.f31804k0.f7157s, false);
                zE = this.f31794f.e(aVar);
            }
        } else {
            zE = false;
        }
        this.f31811r0 = zE;
        if (zE) {
            I3.d0 d0Var3 = this.f31778U.f32002m;
            d0Var3.getClass();
            androidx.media3.exoplayer.f.a aVar2 = new androidx.media3.exoplayer.f.a();
            aVar2.f31988a = this.f31821z0 - d0Var3.f7033p;
            float f11 = this.f31774L.getPlaybackParameters().f86454a;
            m.n(f11 > 0.0f || f11 == -3.4028235E38f);
            aVar2.f31989b = f11;
            long j14 = this.f31810q0;
            m.n(j14 >= 0 || j14 == C.TIME_UNSET);
            aVar2.f31990c = j14;
            androidx.media3.exoplayer.f fVar = new androidx.media3.exoplayer.f(aVar2);
            m.y(d0Var3.f7030m == null);
            d0Var3.f7019a.a(fVar);
        }
        w0();
    }

    public final void C0(M m10, InterfaceC1871v.b bVar, M m11, InterfaceC1871v.b bVar2, long j10, boolean z10) throws C1290k {
        if (!s0(m10, bVar)) {
            E e10 = bVar.b() ? E.f86451d : this.f31804k0.f7153o;
            C1287h c1287h = this.f31774L;
            if (c1287h.getPlaybackParameters().equals(e10)) {
                return;
            }
            this.f31798h.removeMessages(16);
            c1287h.b(e10);
            x(this.f31804k0.f7153o, e10.f86454a, false, false);
            return;
        }
        Object obj = bVar.f16825a;
        M.b bVar3 = this.f31817x;
        int i10 = m10.g(obj, bVar3).f86506c;
        M.d dVar = this.l;
        m10.n(i10, dVar);
        C7059w.f fVar = dVar.f86542k;
        C1286g c1286g = this.f31780W;
        c1286g.getClass();
        c1286g.f7066c = d0.N(fVar.f87065a);
        c1286g.f7069f = d0.N(fVar.f87066b);
        c1286g.f7070g = d0.N(fVar.f87067c);
        float f10 = fVar.f87068d;
        if (f10 == -3.4028235E38f) {
            f10 = 0.97f;
        }
        c1286g.f7073j = f10;
        float f11 = fVar.f87069e;
        if (f11 == -3.4028235E38f) {
            f11 = 1.03f;
        }
        c1286g.f7072i = f11;
        if (f10 == 1.0f && f11 == 1.0f) {
            c1286g.f7066c = C.TIME_UNSET;
        }
        c1286g.a();
        if (j10 != C.TIME_UNSET) {
            c1286g.f7067d = m(m10, obj, j10);
            c1286g.a();
            return;
        }
        if (!Objects.equals(!m11.p() ? m11.m(m11.g(bVar2.f16825a, bVar3).f86506c, dVar, 0L).f86532a : null, dVar.f86532a) || z10) {
            c1286g.f7067d = C.TIME_UNSET;
            c1286g.a();
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [R3.K, R3.u, java.lang.Object] */
    public final void D() {
        androidx.media3.exoplayer.g gVar = this.f31778U;
        gVar.l();
        I3.d0 d0Var = gVar.f32003n;
        if (d0Var != null) {
            if (!d0Var.f7022d || d0Var.f7023e) {
                ?? r10 = d0Var.f7019a;
                if (r10.isLoading()) {
                    return;
                }
                M m10 = this.f31804k0.f7140a;
                if (d0Var.f7023e) {
                    r10.getBufferedPositionUs();
                }
                if (this.f31794f.g()) {
                    if (!d0Var.f7022d) {
                        e0 e0Var = d0Var.f7025g;
                        d0Var.f7022d = true;
                        r10.d(this, e0Var.f7046b);
                        return;
                    }
                    androidx.media3.exoplayer.f.a aVar = new androidx.media3.exoplayer.f.a();
                    aVar.f31988a = this.f31821z0 - d0Var.f7033p;
                    float f10 = this.f31774L.getPlaybackParameters().f86454a;
                    m.n(f10 > 0.0f || f10 == -3.4028235E38f);
                    aVar.f31989b = f10;
                    long j10 = this.f31810q0;
                    m.n(j10 >= 0 || j10 == C.TIME_UNSET);
                    aVar.f31990c = j10;
                    androidx.media3.exoplayer.f fVar = new androidx.media3.exoplayer.f(aVar);
                    m.y(d0Var.f7030m == null);
                    r10.a(fVar);
                }
            }
        }
    }

    public final void D0(boolean z10, boolean z11) {
        long jElapsedRealtime;
        this.f31809p0 = z10;
        if (!z10 || z11) {
            jElapsedRealtime = C.TIME_UNSET;
        } else {
            this.f31776Q.getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.f31810q0 = jElapsedRealtime;
    }

    public final void E() {
        e eVar = this.f31805l0;
        s0 s0Var = this.f31804k0;
        boolean z10 = eVar.f31831a | (eVar.f31832b != s0Var);
        eVar.f31831a = z10;
        eVar.f31832b = s0Var;
        if (z10) {
            androidx.media3.exoplayer.c cVar = (androidx.media3.exoplayer.c) this.f31777T.f7167b;
            cVar.getClass();
            cVar.f31727j.post(new A(cVar, 0, eVar));
            this.f31805l0 = new e(this.f31804k0);
        }
    }

    public final void F(int i10) throws C1290k, IOException {
        x0 x0Var = this.f31784a[i10];
        try {
            I3.d0 d0Var = this.f31778U.f32000j;
            d0Var.getClass();
            j jVarC = x0Var.c(d0Var);
            jVarC.getClass();
            jVarC.maybeThrowStreamError();
        } catch (IOException | RuntimeException e10) {
            int trackType = x0Var.f7181a.getTrackType();
            if (trackType != 3 && trackType != 5) {
                throw e10;
            }
            w wVar = this.f31778U.f32000j.f7032o;
            C1005x.e("Disabling track due to error: " + r.c(wVar.f22053c[i10].getSelectedFormat()), e10);
            w wVar2 = new w((w0[]) wVar.f22052b.clone(), (q[]) wVar.f22053c.clone(), wVar.f22054d, wVar.f22055e);
            wVar2.f22052b[i10] = null;
            wVar2.f22053c[i10] = null;
            i(i10);
            I3.d0 d0Var2 = this.f31778U.f32000j;
            d0Var2.a(wVar2, this.f31804k0.f7157s, false, new boolean[d0Var2.f7028j.length]);
        }
    }

    public final void G(final int i10, final boolean z10) {
        boolean[] zArr = this.f31788c;
        if (zArr[i10] != z10) {
            zArr[i10] = z10;
            this.f31785a0.post(new Runnable() { // from class: I3.V
                @Override // java.lang.Runnable
                public final void run() {
                    androidx.media3.exoplayer.d dVar = this.f7001a;
                    x0[] x0VarArr = dVar.f31784a;
                    int i11 = i10;
                    dVar.f31783Z.A(i11, x0VarArr[i11].f7181a.getTrackType(), z10);
                }
            });
        }
    }

    public final void H() throws Throwable {
        v(this.f31779V.b(), true);
    }

    public final void I(c cVar) throws Throwable {
        M mB;
        this.f31805l0.a(1);
        int i10 = cVar.f31827a;
        h hVar = this.f31779V;
        hVar.getClass();
        ArrayList arrayList = hVar.f32009b;
        int i11 = cVar.f31828b;
        int i12 = cVar.f31829c;
        m.n(i10 >= 0 && i10 <= i11 && i11 <= arrayList.size() && i12 >= 0);
        hVar.f32017j = cVar.f31830d;
        if (i10 == i11 || i10 == i12) {
            mB = hVar.b();
        } else {
            int iMin = Math.min(i10, i12);
            int iMax = Math.max(((i11 - i10) + i12) - 1, i11 - 1);
            int iO = ((h.c) arrayList.get(iMin)).f32027d;
            d0.M(i10, i11, i12, arrayList);
            while (iMin <= iMax) {
                h.c cVar2 = (h.c) arrayList.get(iMin);
                cVar2.f32027d = iO;
                iO += cVar2.f32024a.f16809o.f16786e.o();
                iMin++;
            }
            mB = hVar.b();
        }
        v(mB, false);
    }

    public final void J() throws C1290k {
        this.f31805l0.a(1);
        int i10 = 0;
        O(false, false, false, true);
        this.f31794f.b(this.f31782Y);
        n0(this.f31804k0.f7140a.p() ? 4 : 2);
        s0 s0Var = this.f31804k0;
        boolean z10 = s0Var.l;
        A0(this.f31789c0.d(s0Var.f7144e, z10), s0Var.f7152n, s0Var.f7151m, z10);
        V3.g transferListener = this.f31796g.getTransferListener();
        h hVar = this.f31779V;
        m.y(!hVar.f32018k);
        hVar.l = transferListener;
        while (true) {
            ArrayList arrayList = hVar.f32009b;
            if (i10 >= arrayList.size()) {
                hVar.f32018k = true;
                this.f31798h.sendEmptyMessage(2);
                return;
            } else {
                h.c cVar = (h.c) arrayList.get(i10);
                hVar.e(cVar);
                hVar.f32014g.add(cVar);
                i10++;
            }
        }
    }

    public final void K(C0996n c0996n) {
        t0 t0Var = this.f31801j;
        InterfaceC1001t interfaceC1001t = this.f31798h;
        try {
            O(true, false, true, false);
            L();
            this.f31794f.d(this.f31782Y);
            A3.g gVar = this.f31789c0;
            gVar.f177c = null;
            gVar.a();
            gVar.c(0);
            this.f31790d.d();
            n0(1);
        } finally {
            interfaceC1001t.b();
            t0Var.a();
            c0996n.d();
        }
    }

    public final void L() {
        for (int i10 = 0; i10 < this.f31784a.length; i10++) {
            androidx.media3.exoplayer.a aVar = (androidx.media3.exoplayer.a) this.f31786b[i10];
            synchronized (aVar.f31648a) {
                aVar.f31647T = null;
            }
            x0 x0Var = this.f31784a[i10];
            x0Var.f7181a.release();
            x0Var.f7185e = false;
            j jVar = x0Var.f7183c;
            if (jVar != null) {
                jVar.release();
                x0Var.f7186f = false;
            }
        }
    }

    public final void M(int i10, int i11, L l) throws Throwable {
        this.f31805l0.a(1);
        h hVar = this.f31779V;
        hVar.getClass();
        m.n(i10 >= 0 && i10 <= i11 && i11 <= hVar.f32009b.size());
        hVar.f32017j = l;
        hVar.g(i10, i11);
        v(hVar.b(), false);
    }

    /* JADX WARN: Code duplicated, block: B:78:0x016b  */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    public final void N() throws C1290k {
        int i10;
        int i11;
        float f10 = this.f31774L.getPlaybackParameters().f86454a;
        androidx.media3.exoplayer.g gVar = this.f31778U;
        I3.d0 d0Var = gVar.f32000j;
        I3.d0 d0Var2 = gVar.f32001k;
        w wVar = null;
        I3.d0 d0Var3 = d0Var;
        boolean z10 = true;
        while (d0Var3 != null && d0Var3.f7023e) {
            s0 s0Var = this.f31804k0;
            w wVarJ = d0Var3.j(f10, s0Var.f7140a, s0Var.l);
            w wVar2 = d0Var3 == this.f31778U.f32000j ? wVarJ : wVar;
            w wVar3 = d0Var3.f7032o;
            if (wVar3 != null) {
                int length = wVar3.f22053c.length;
                q[] qVarArr = wVarJ.f22053c;
                if (length == qVarArr.length) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= qVarArr.length) {
                            if (d0Var3 == d0Var2) {
                                z10 = false;
                            }
                            d0Var3 = d0Var3.f7030m;
                            wVar = wVar2;
                        } else if (wVarJ.a(wVar3, i12)) {
                            i12++;
                        }
                    }
                }
            }
            if (!z10) {
                i10 = 4;
                this.f31778U.p(d0Var3);
                if (d0Var3.f7023e) {
                    long jMax = Math.max(d0Var3.f7025g.f7046b, this.f31821z0 - d0Var3.f7033p);
                    if (this.f31787b0 && f() && this.f31778U.l == d0Var3) {
                        h();
                    }
                    i11 = 4;
                    d0Var3.a(wVarJ, jMax, false, new boolean[d0Var3.f7028j.length]);
                }
                u(true);
                if (this.f31804k0.f7144e != i11) {
                    C();
                    B0();
                    this.f31798h.sendEmptyMessage(2);
                    return;
                }
                return;
            }
            androidx.media3.exoplayer.g gVar2 = this.f31778U;
            I3.d0 d0Var4 = gVar2.f32000j;
            boolean z11 = (gVar2.p(d0Var4) & 1) != 0;
            boolean[] zArr = new boolean[this.f31784a.length];
            wVar2.getClass();
            long jA = d0Var4.a(wVar2, this.f31804k0.f7157s, z11, zArr);
            s0 s0Var2 = this.f31804k0;
            boolean z12 = (s0Var2.f7144e == 4 || jA == s0Var2.f7157s) ? false : true;
            s0 s0Var3 = this.f31804k0;
            i10 = 4;
            this.f31804k0 = y(s0Var3.f7141b, jA, s0Var3.f7142c, s0Var3.f7143d, z12, 5);
            if (z12) {
                Q(jA, true);
            }
            h();
            boolean[] zArr2 = new boolean[this.f31784a.length];
            int i13 = 0;
            while (true) {
                x0[] x0VarArr = this.f31784a;
                if (i13 >= x0VarArr.length) {
                    break;
                }
                int iB = x0VarArr[i13].b();
                zArr2[i13] = this.f31784a[i13].f();
                x0 x0Var = this.f31784a[i13];
                J j10 = d0Var4.f7021c[i13];
                C1287h c1287h = this.f31774L;
                long j11 = this.f31821z0;
                boolean z13 = zArr[i13];
                j jVar = x0Var.f7181a;
                if (x0.g(jVar)) {
                    if (j10 != jVar.getStream()) {
                        x0Var.a(jVar, c1287h);
                    } else if (z13) {
                        jVar.k(j11, true);
                    }
                }
                j jVar2 = x0Var.f7183c;
                if (jVar2 != null && x0.g(jVar2)) {
                    if (j10 != jVar2.getStream()) {
                        x0Var.a(jVar2, c1287h);
                    } else if (z13) {
                        jVar2.k(j11, true);
                    }
                }
                if (iB - this.f31784a[i13].b() > 0) {
                    G(i13, false);
                }
                this.f31818x0 -= iB - this.f31784a[i13].b();
                i13++;
            }
            l(zArr2, this.f31821z0);
            d0Var4.f7026h = true;
            i11 = i10;
            u(true);
            if (this.f31804k0.f7144e != i11) {
                C();
                B0();
                this.f31798h.sendEmptyMessage(2);
                return;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:61:0x0130  */
    /* JADX WARN: Code duplicated, block: B:63:0x0135  */
    /* JADX WARN: Code duplicated, block: B:65:0x013a  */
    /* JADX WARN: Code duplicated, block: B:67:0x013f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0144  */
    /* JADX WARN: Code duplicated, block: B:71:0x0149  */
    /* JADX WARN: Code duplicated, block: B:73:0x0150  */
    /* JADX WARN: Code duplicated, block: B:76:0x017a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0184  */
    /* JADX WARN: Code duplicated, block: B:82:0x019e  */
    public final void O(boolean z10, boolean z11, boolean z12, boolean z13) {
        long j10;
        boolean z14;
        long j11;
        long j12;
        M m10;
        InterfaceC1871v.b bVar;
        s0 s0Var;
        T t9;
        w wVar;
        List list;
        androidx.media3.exoplayer.g gVar;
        this.f31798h.removeMessages(2);
        this.f31799h0 = false;
        if (this.f31800i0 != null) {
            this.f31805l0.a(1);
            this.f31800i0 = null;
        }
        this.f31767D0 = null;
        D0(false, true);
        C1287h c1287h = this.f31774L;
        c1287h.f7082f = false;
        B0 b10 = c1287h.f7077a;
        if (b10.f6971b) {
            b10.a(b10.getPositionUs());
            b10.f6971b = false;
        }
        this.f31821z0 = 1000000000000L;
        for (int i10 = 0; i10 < this.f31784a.length; i10++) {
            try {
                i(i10);
            } catch (C1290k | RuntimeException e10) {
                C1005x.e("Disable failed.", e10);
            }
        }
        this.f31770G0 = C.TIME_UNSET;
        if (z10) {
            for (x0 x0Var : this.f31784a) {
                try {
                    x0Var.j();
                } catch (RuntimeException e11) {
                    C1005x.e("Reset failed.", e11);
                }
            }
        }
        this.f31818x0 = 0;
        s0 s0Var2 = this.f31804k0;
        InterfaceC1871v.b bVar2 = s0Var2.f7141b;
        long j13 = s0Var2.f7157s;
        if (this.f31804k0.f7141b.b()) {
            j10 = this.f31804k0.f7142c;
        } else {
            s0 s0Var3 = this.f31804k0;
            M.b bVar3 = this.f31817x;
            InterfaceC1871v.b bVar4 = s0Var3.f7141b;
            M m11 = s0Var3.f7140a;
            if (m11.p() || m11.g(bVar4.f16825a, bVar3).f86509f) {
                j10 = this.f31804k0.f7142c;
            } else {
                j10 = this.f31804k0.f7157s;
            }
        }
        if (z11) {
            this.f31820y0 = null;
            Pair<InterfaceC1871v.b, Long> pairO = o(this.f31804k0.f7140a);
            bVar2 = (InterfaceC1871v.b) pairO.first;
            long jLongValue = ((Long) pairO.second).longValue();
            z14 = !bVar2.equals(this.f31804k0.f7141b);
            j12 = -9223372036854775807L;
            j11 = jLongValue;
        } else {
            z14 = false;
            j11 = j13;
            j12 = j10;
        }
        this.f31778U.b();
        this.f31811r0 = false;
        M m12 = this.f31804k0.f7140a;
        if (z12 && (m12 instanceof v0)) {
            v0 v0Var = (v0) m12;
            L l = this.f31779V.f32017j;
            M[] mArr = v0Var.l;
            M[] mArr2 = new M[mArr.length];
            for (int i11 = 0; i11 < mArr.length; i11++) {
                mArr2[i11] = new u0(mArr[i11]);
            }
            v0 v0Var2 = new v0(mArr2, v0Var.f7172m, l);
            if (bVar2.f16826b != -1) {
                v0Var2.g(bVar2.f16825a, this.f31817x);
                int i12 = this.f31817x.f86506c;
                M.d dVar = this.l;
                v0Var2.m(i12, dVar, 0L);
                if (dVar.a()) {
                    m10 = v0Var2;
                    bVar = new InterfaceC1871v.b(bVar2.f16825a, bVar2.f16828d);
                }
                s0Var = this.f31804k0;
                int i13 = s0Var.f7144e;
                C1290k c1290k = z13 ? null : s0Var.f7145f;
                if (z14) {
                    t9 = T.f16694d;
                } else {
                    t9 = s0Var.f7147h;
                }
                T t10 = t9;
                if (z14) {
                    wVar = this.f31792e;
                } else {
                    wVar = s0Var.f7148i;
                }
                w wVar2 = wVar;
                if (z14) {
                    Uf.E.b bVar5 = Uf.E.f22670b;
                    list = l0.f22820e;
                } else {
                    list = s0Var.f7149j;
                }
                this.f31804k0 = new s0(m10, bVar, j12, j11, i13, c1290k, false, t10, wVar2, list, bVar, s0Var.l, s0Var.f7151m, s0Var.f7152n, s0Var.f7153o, j11, 0L, j11, 0L, false);
                if (z12) {
                    gVar = this.f31778U;
                    if (!gVar.f32007r.isEmpty()) {
                        gVar.o(new ArrayList());
                    }
                    h hVar = this.f31779V;
                    HashMap<h.c, h.b> map = hVar.f32013f;
                    for (h.b bVar6 : map.values()) {
                        try {
                            bVar6.f32021a.d(bVar6.f32022b);
                        } catch (RuntimeException e12) {
                            C1005x.e("Failed to release child source.", e12);
                        }
                        InterfaceC1871v interfaceC1871v = bVar6.f32021a;
                        h.a aVar = bVar6.f32023c;
                        interfaceC1871v.n(aVar);
                        bVar6.f32021a.f(aVar);
                    }
                    map.clear();
                    hVar.f32014g.clear();
                    hVar.f32018k = false;
                }
            }
            m10 = v0Var2;
        } else {
            m10 = m12;
        }
        bVar = bVar2;
        s0Var = this.f31804k0;
        int i14 = s0Var.f7144e;
        C1290k c1290k2 = z13 ? null : s0Var.f7145f;
        if (z14) {
            t9 = T.f16694d;
        } else {
            t9 = s0Var.f7147h;
        }
        T t11 = t9;
        if (z14) {
            wVar = this.f31792e;
        } else {
            wVar = s0Var.f7148i;
        }
        w wVar3 = wVar;
        if (z14) {
            Uf.E.b bVar7 = Uf.E.f22670b;
            list = l0.f22820e;
        } else {
            list = s0Var.f7149j;
        }
        this.f31804k0 = new s0(m10, bVar, j12, j11, i14, c1290k2, false, t11, wVar3, list, bVar, s0Var.l, s0Var.f7151m, s0Var.f7152n, s0Var.f7153o, j11, 0L, j11, 0L, false);
        if (z12) {
            gVar = this.f31778U;
            if (!gVar.f32007r.isEmpty()) {
                gVar.o(new ArrayList());
            }
            h hVar2 = this.f31779V;
            HashMap<h.c, h.b> map2 = hVar2.f32013f;
            while (r4.hasNext()) {
                bVar6.f32021a.d(bVar6.f32022b);
                InterfaceC1871v interfaceC1871v2 = bVar6.f32021a;
                h.a aVar2 = bVar6.f32023c;
                interfaceC1871v2.n(aVar2);
                bVar6.f32021a.f(aVar2);
            }
            map2.clear();
            hVar2.f32014g.clear();
            hVar2.f32018k = false;
        }
    }

    public final void P() {
        I3.d0 d0Var = this.f31778U.f32000j;
        this.f31808o0 = d0Var != null && d0Var.f7025g.f7054j && this.f31807n0;
    }

    public final void Q(long j10, boolean z10) throws C1290k {
        I3.d0 d0Var = this.f31778U.f32000j;
        long j11 = j10 + (d0Var == null ? 1000000000000L : d0Var.f7033p);
        this.f31821z0 = j11;
        this.f31774L.f7077a.a(j11);
        for (x0 x0Var : this.f31784a) {
            long j12 = this.f31821z0;
            j jVarC = x0Var.c(d0Var);
            if (jVarC != null) {
                jVarC.k(j12, z10);
            }
        }
        for (I3.d0 d0Var2 = r0.f32000j; d0Var2 != null; d0Var2 = d0Var2.f7030m) {
            for (q qVar : d0Var2.f7032o.f22053c) {
                if (qVar != null) {
                    qVar.onDiscontinuity();
                }
            }
        }
    }

    public final void R(M m10, M m11) {
        if (m10.p() && m11.p()) {
            return;
        }
        ArrayList<C0373d> arrayList = this.f31775M;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            arrayList.get(size).getClass();
            throw null;
        }
    }

    public final void U(long j10) {
        boolean z10;
        if (this.f31797g0) {
            this.f31795f0.getClass();
            z10 = true;
        } else {
            z10 = false;
        }
        long jMin = 1000;
        long j11 = f31763J0;
        if (z10) {
            jMin = this.f31804k0.f7144e != 3 ? j11 : 1000L;
            for (x0 x0Var : this.f31784a) {
                long j12 = this.f31821z0;
                long j13 = this.f31764A0;
                j jVar = x0Var.f7181a;
                long j14 = x0.g(jVar) ? jVar.j(j12, j13) : Long.MAX_VALUE;
                j jVar2 = x0Var.f7183c;
                if (jVar2 != null && jVar2.getState() != 0) {
                    j14 = Math.min(j14, jVar2.j(j12, j13));
                }
                jMin = Math.min(jMin, d0.e0(j14));
            }
            if (this.f31804k0.m()) {
                I3.d0 d0Var = this.f31778U.f32000j;
                I3.d0 d0Var2 = d0Var != null ? d0Var.f7030m : null;
                if (d0Var2 != null) {
                    if ((d0.N(jMin) * this.f31804k0.f7153o.f86454a) + this.f31821z0 >= d0Var2.e()) {
                        jMin = Math.min(jMin, j11);
                    }
                }
            }
        } else if (this.f31804k0.f7144e != 3 || r0()) {
            jMin = j11;
        }
        this.f31798h.f(j10 + jMin);
    }

    public final void V(boolean z10) throws C1290k {
        InterfaceC1871v.b bVar = this.f31778U.f32000j.f7025g.f7045a;
        long jX = X(bVar, this.f31804k0.f7157s, true, false);
        if (jX != this.f31804k0.f7157s) {
            s0 s0Var = this.f31804k0;
            this.f31804k0 = y(bVar, jX, s0Var.f7142c, s0Var.f7143d, z10, 5);
        }
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [R3.u, java.lang.Object] */
    public final void W(g gVar) throws Throwable {
        long jLongValue;
        long jMax;
        InterfaceC1871v.b bVarR;
        long j10;
        long j11;
        boolean z10;
        long j12;
        boolean z11;
        long j13;
        long jI;
        s0 s0Var;
        int i10;
        long j14;
        int i11;
        long j15;
        InterfaceC1871v.b bVar;
        long j16;
        d dVar = this;
        if (dVar.f31799h0) {
            if (dVar.f31800i0 != null) {
                dVar.f31802j0++;
                dVar.f31805l0.a(1);
            }
            dVar.f31800i0 = gVar;
            return;
        }
        dVar.f31805l0.a(1);
        Pair<Object, Long> pairS = S(dVar.f31804k0.f7140a, gVar, true, dVar.f31812s0, dVar.f31813t0, dVar.l, dVar.f31817x);
        if (pairS == null) {
            Pair<InterfaceC1871v.b, Long> pairO = dVar.o(dVar.f31804k0.f7140a);
            bVarR = (InterfaceC1871v.b) pairO.first;
            jLongValue = ((Long) pairO.second).longValue();
            z10 = !dVar.f31804k0.f7140a.p();
            jMax = -9223372036854775807L;
            j10 = -9223372036854775807L;
            j11 = 0;
        } else {
            Object obj = pairS.first;
            jLongValue = ((Long) pairS.second).longValue();
            jMax = gVar.f31847c == C.TIME_UNSET ? -9223372036854775807L : jLongValue;
            bVarR = dVar.f31778U.r(dVar.f31804k0.f7140a, obj, jLongValue);
            if (bVarR.b()) {
                dVar.f31804k0.f7140a.g(bVarR.f16825a, dVar.f31817x);
                jLongValue = dVar.f31817x.f(bVarR.f16826b) == bVarR.f16827c ? dVar.f31817x.f86510g.f86702b : 0L;
                C7038a.C0917a c0917aA = dVar.f31817x.f86510g.a(bVarR.f16826b);
                j11 = 0;
                j10 = -9223372036854775807L;
                jMax = Math.max(jMax, c0917aA.f86718a + c0917aA.f86727j);
            } else {
                j10 = -9223372036854775807L;
                j11 = 0;
                if (gVar.f31847c != C.TIME_UNSET) {
                    z10 = false;
                }
            }
            z10 = true;
        }
        try {
            try {
                if (!dVar.f31804k0.f7140a.p()) {
                    if (pairS == null) {
                        if (dVar.f31804k0.f7144e != 1) {
                            dVar.n0(4);
                        }
                        dVar.O(false, true, false, true);
                    } else {
                        if (bVarR.equals(dVar.f31804k0.f7141b)) {
                            try {
                                I3.d0 d0Var = dVar.f31778U.f32000j;
                                if (d0Var == null || !d0Var.f7023e || jLongValue == j11) {
                                    jI = jLongValue;
                                } else {
                                    ?? r10 = d0Var.f7019a;
                                    long j17 = dVar.l.f86544n;
                                    if (dVar.f31797g0 && j17 != j10) {
                                        dVar.f31795f0.getClass();
                                    }
                                    jI = r10.i(jLongValue, dVar.f31793e0);
                                }
                                if (d0.e0(jI) == d0.e0(dVar.f31804k0.f7157s) && ((i10 = (s0Var = dVar.f31804k0).f7144e) == 2 || i10 == 3)) {
                                    j14 = s0Var.f7157s;
                                    i11 = 2;
                                    j15 = j14;
                                    z11 = z10;
                                    bVar = bVarR;
                                    j16 = jMax;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                z11 = z10;
                                j13 = jLongValue;
                                j12 = jMax;
                                dVar.f31804k0 = dVar.y(bVarR, j13, j12, j13, z11, 2);
                                throw th;
                            }
                        } else {
                            jI = jLongValue;
                        }
                        try {
                            boolean z12 = dVar.f31804k0.f7144e == 4;
                            try {
                                androidx.media3.exoplayer.g gVar2 = dVar.f31778U;
                                long jX = dVar.X(bVarR, jI, gVar2.f32000j != gVar2.f32001k, z12);
                                z11 = (jLongValue != jX) | z10;
                                try {
                                    s0 s0Var2 = dVar.f31804k0;
                                    InterfaceC1871v.b bVar2 = bVarR;
                                    try {
                                        M m10 = s0Var2.f7140a;
                                        long j18 = jMax;
                                        try {
                                            dVar.C0(m10, bVar2, m10, s0Var2.f7141b, j18, true);
                                            bVar = bVar2;
                                            j16 = j18;
                                            j14 = jX;
                                            i11 = 2;
                                            j15 = j14;
                                            dVar = this;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            bVarR = bVar2;
                                            j12 = j18;
                                            j13 = jX;
                                            dVar.f31804k0 = dVar.y(bVarR, j13, j12, j13, z11, 2);
                                            throw th;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        bVarR = bVar2;
                                        j12 = jMax;
                                        j13 = jX;
                                        dVar.f31804k0 = dVar.y(bVarR, j13, j12, j13, z11, 2);
                                        throw th;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                j12 = jMax;
                                z11 = z10;
                                j13 = jLongValue;
                                dVar.f31804k0 = dVar.y(bVarR, j13, j12, j13, z11, 2);
                                throw th;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                        }
                    }
                    dVar.f31804k0 = dVar.y(bVar, j14, j16, j15, z11, i11);
                }
                dVar.f31820y0 = gVar;
                z11 = z10;
                bVar = bVarR;
                j14 = jLongValue;
                j16 = jMax;
                i11 = 2;
                j15 = j14;
                dVar = this;
                dVar.f31804k0 = dVar.y(bVar, j14, j16, j15, z11, i11);
            } catch (Throwable th8) {
                th = th8;
                z11 = z10;
            }
        } catch (Throwable th9) {
            th = th9;
            z10 = z10;
            bVarR = bVarR;
        }
    }

    /* JADX WARN: Code duplicated, block: B:71:0x011b  */
    /* JADX WARN: Type inference failed for: r10v14, types: [R3.u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v15, types: [R3.u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v24, types: [R3.u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v25, types: [R3.u, java.lang.Object] */
    public final long X(InterfaceC1871v.b bVar, long j10, boolean z10, boolean z11) throws C1290k {
        androidx.media3.exoplayer.g gVar;
        v0();
        boolean z12 = true;
        D0(false, true);
        if (z11 || this.f31804k0.f7144e == 3) {
            n0(2);
        }
        I3.d0 d0Var = this.f31778U.f32000j;
        I3.d0 d0Var2 = d0Var;
        while (d0Var2 != null && !bVar.equals(d0Var2.f7025g.f7045a)) {
            d0Var2 = d0Var2.f7030m;
        }
        if (z10 || d0Var != d0Var2 || (d0Var2 != null && d0Var2.f7033p + j10 < 0)) {
            for (int i10 = 0; i10 < this.f31784a.length; i10++) {
                i(i10);
            }
            this.f31770G0 = C.TIME_UNSET;
            if (d0Var2 != null) {
                while (true) {
                    gVar = this.f31778U;
                    if (gVar.f32000j == d0Var2) {
                        break;
                    }
                    gVar.a();
                }
                gVar.p(d0Var2);
                d0Var2.f7033p = 1000000000000L;
                l(new boolean[this.f31784a.length], this.f31778U.f32001k.e());
                d0Var2.f7026h = true;
            }
        }
        h();
        if (this.f31797g0) {
            for (x0 x0Var : this.f31784a) {
                if (x0Var.f() && (x0Var.f7181a.getTrackType() == 2 || x0Var.f7181a.getTrackType() == 4)) {
                    this.f31799h0 = true;
                    break;
                }
            }
        }
        if (d0Var2 != null) {
            this.f31778U.p(d0Var2);
            if (!d0Var2.f7023e) {
                d0Var2.f7025g = d0Var2.f7025g.b(j10, C.TIME_UNSET);
            } else if (d0Var2.f7024f) {
                if (this.f31797g0) {
                    this.f31795f0.getClass();
                    if (this.f31804k0.f7140a.p() || !d0Var2.f7025g.f7045a.equals(this.f31804k0.f7141b)) {
                        j10 = d0Var2.f7019a.seekToUs(j10);
                        d0Var2.f7019a.discardBuffer(j10 - this.f31819y, this.f31771H);
                    } else {
                        long j11 = d0Var2.f7033p + j10;
                        boolean z13 = true;
                        for (x0 x0Var2 : this.f31784a) {
                            if (x0Var2.f()) {
                                j jVarC = x0Var2.c(d0Var2);
                                z13 &= jVarC != null && jVarC.i(j11);
                            }
                        }
                        if (z13) {
                            ?? r10 = d0Var2.f7019a;
                            long j12 = this.f31804k0.f7157s;
                            A0 a10 = A0.f6965c;
                            if (r10.i(j12, a10) == d0Var2.f7019a.i(j10, a10)) {
                                z12 = false;
                            } else {
                                j10 = d0Var2.f7019a.seekToUs(j10);
                                d0Var2.f7019a.discardBuffer(j10 - this.f31819y, this.f31771H);
                            }
                        } else {
                            j10 = d0Var2.f7019a.seekToUs(j10);
                            d0Var2.f7019a.discardBuffer(j10 - this.f31819y, this.f31771H);
                        }
                    }
                } else {
                    j10 = d0Var2.f7019a.seekToUs(j10);
                    d0Var2.f7019a.discardBuffer(j10 - this.f31819y, this.f31771H);
                }
            }
            Q(j10, z12);
            C();
            C1005x.f("Seek done");
        } else {
            this.f31778U.b();
            Q(j10, true);
        }
        u(false);
        this.f31798h.sendEmptyMessage(2);
        return j10;
    }

    public final void Y(i iVar) throws C1290k {
        iVar.getClass();
        Looper looper = iVar.f32059e;
        Looper looper2 = this.f31803k;
        InterfaceC1001t interfaceC1001t = this.f31798h;
        if (looper != looper2) {
            interfaceC1001t.obtainMessage(15, iVar).b();
            return;
        }
        synchronized (iVar) {
        }
        try {
            iVar.f32055a.handleMessage(iVar.f32057c, iVar.f32058d);
            iVar.a(true);
            int i10 = this.f31804k0.f7144e;
            if (i10 == 3 || i10 == 2) {
                interfaceC1001t.sendEmptyMessage(2);
            }
        } catch (Throwable th2) {
            iVar.a(true);
            throw th2;
        }
    }

    public final void Z(i iVar) {
        Looper looper = iVar.f32059e;
        if (looper.getThread().isAlive()) {
            this.f31776Q.createHandler(looper, null).post(new Z(this, 0, iVar));
        } else {
            C1005x.g("Trying to send message on a dead thread.");
            iVar.a(false);
        }
    }

    @Override // X3.n
    public final void a(long j10, long j11, r rVar, MediaFormat mediaFormat) {
        if (this.f31799h0) {
            this.f31798h.obtainMessage(37).b();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x0019  */
    /* JADX WARN: Code duplicated, block: B:17:0x002e  */
    public final void a0(C7043f c7043f, boolean z10) throws C1290k {
        int i10;
        this.f31790d.f(c7043f);
        if (!z10) {
            c7043f = null;
        }
        A3.g gVar = this.f31789c0;
        if (!Objects.equals(gVar.f178d, c7043f)) {
            gVar.f178d = c7043f;
            if (c7043f != null) {
                i10 = 3;
                int i11 = c7043f.f86745c;
                switch (i11) {
                    case 0:
                        C1005x.g("Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                        i10 = 1;
                        break;
                    case 1:
                    case 14:
                        i10 = 1;
                        break;
                    case 2:
                    case 4:
                        i10 = 2;
                        break;
                    case 3:
                        i10 = 0;
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 13:
                        break;
                    case 11:
                        if (c7043f.f86743a == 1) {
                            i10 = 2;
                        }
                        break;
                    case 15:
                    default:
                        A3.f.f(i11, "Unidentified audio usage: ");
                        i10 = 0;
                        break;
                    case 16:
                        i10 = 4;
                        break;
                }
            } else {
                i10 = 0;
            }
            gVar.f180f = i10;
            m.m("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", i10 == 1 || i10 == 0);
        }
        s0 s0Var = this.f31804k0;
        boolean z11 = s0Var.l;
        A0(gVar.d(s0Var.f7144e, z11), s0Var.f7152n, s0Var.f7151m, z11);
    }

    @Override // R3.InterfaceC1870u.a
    public final void b(InterfaceC1870u interfaceC1870u) {
        this.f31798h.obtainMessage(8, interfaceC1870u).b();
    }

    public final void b0(boolean z10, C0996n c0996n) {
        if (this.f31814u0 != z10) {
            this.f31814u0 = z10;
            if (!z10) {
                for (x0 x0Var : this.f31784a) {
                    x0Var.j();
                }
            }
        }
        if (c0996n != null) {
            c0996n.d();
        }
    }

    @Override // R3.K.a
    public final void c(K k10) {
        this.f31798h.obtainMessage(9, (InterfaceC1870u) k10).b();
    }

    public final void c0(N3.d dVar) throws C1290k {
        for (x0 x0Var : this.f31784a) {
            j jVar = x0Var.f7181a;
            if (jVar.getTrackType() == 4) {
                jVar.handleMessage(23, dVar);
                j jVar2 = x0Var.f7183c;
                if (jVar2 != null) {
                    jVar2.handleMessage(23, dVar);
                }
            }
        }
    }

    public final void d(b bVar, int i10) throws Throwable {
        this.f31805l0.a(1);
        h hVar = this.f31779V;
        if (i10 == -1) {
            i10 = hVar.f32009b.size();
        }
        v(hVar.a(i10, bVar.f31823a, bVar.f31824b), false);
    }

    public final void d0(b bVar) throws Throwable {
        this.f31805l0.a(1);
        int i10 = bVar.f31825c;
        ArrayList arrayList = bVar.f31823a;
        L l = bVar.f31824b;
        if (i10 != -1) {
            this.f31820y0 = new g(new v0(arrayList, l), bVar.f31825c, bVar.f31826d);
        }
        h hVar = this.f31779V;
        ArrayList arrayList2 = hVar.f32009b;
        hVar.g(0, arrayList2.size());
        v(hVar.a(arrayList2.size(), arrayList, l), false);
    }

    public final void e() throws C1290k {
        for (x0 x0Var : this.f31784a) {
            z0 z0Var = this.f31797g0 ? this.f31795f0 : null;
            x0Var.f7181a.handleMessage(18, z0Var);
            j jVar = x0Var.f7183c;
            if (jVar != null) {
                jVar.handleMessage(18, z0Var);
            }
        }
    }

    public final void e0(boolean z10) throws C1290k {
        this.f31807n0 = z10;
        P();
        if (this.f31808o0) {
            androidx.media3.exoplayer.g gVar = this.f31778U;
            if (gVar.f32001k != gVar.f32000j) {
                V(true);
                u(false);
            }
        }
    }

    public final boolean f() {
        if (!this.f31787b0) {
            return false;
        }
        for (x0 x0Var : this.f31784a) {
            if (x0Var.e()) {
                return true;
            }
        }
        return false;
    }

    public final void f0(E e10) throws C1290k {
        this.f31798h.removeMessages(16);
        C1287h c1287h = this.f31774L;
        c1287h.b(e10);
        E playbackParameters = c1287h.getPlaybackParameters();
        x(playbackParameters, playbackParameters.f86454a, true, true);
    }

    public final void g() throws C1290k {
        N();
        V(true);
    }

    public final void g0(ExoPlayer.c cVar) {
        this.f31769F0 = cVar;
        M m10 = this.f31804k0.f7140a;
        androidx.media3.exoplayer.g gVar = this.f31778U;
        gVar.f31999i = cVar;
        gVar.f31999i.getClass();
        if (gVar.f32007r.isEmpty()) {
            return;
        }
        gVar.o(new ArrayList());
    }

    public final void h() {
        j jVar;
        if (this.f31787b0 && f()) {
            for (x0 x0Var : this.f31784a) {
                int iB = x0Var.b();
                C1287h c1287h = this.f31774L;
                if (x0Var.e()) {
                    int i10 = x0Var.f7184d;
                    boolean z10 = i10 == 4 || i10 == 2;
                    int i11 = i10 != 4 ? 0 : 1;
                    if (z10) {
                        try {
                            jVar = x0Var.f7181a;
                        } catch (RuntimeException e10) {
                            C1005x.e("Disable prewarming failed.", e10);
                        }
                    } else {
                        jVar = x0Var.f7183c;
                        jVar.getClass();
                    }
                    x0Var.a(jVar, c1287h);
                    try {
                        x0Var.h(z10);
                    } catch (RuntimeException e11) {
                        C1005x.e("Reset prewarming failed.", e11);
                    }
                    x0Var.f7184d = i11;
                }
                this.f31818x0 -= iB - x0Var.b();
            }
            this.f31770G0 = C.TIME_UNSET;
        }
    }

    public final void h0(int i10) throws C1290k {
        this.f31812s0 = i10;
        M m10 = this.f31804k0.f7140a;
        androidx.media3.exoplayer.g gVar = this.f31778U;
        gVar.f31997g = i10;
        int iT = gVar.t(m10);
        if ((iT & 1) != 0) {
            V(true);
        } else if ((iT & 2) != 0) {
            h();
        }
        u(false);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        int i10;
        int i11;
        I3.d0 d0Var;
        InterfaceC1871v.b bVar;
        I3.d0 d0Var2;
        int i12 = ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
        try {
            switch (message.what) {
                case 1:
                    boolean z10 = message.arg1 != 0;
                    int i13 = message.arg2;
                    this.f31805l0.a(1);
                    A0(this.f31789c0.d(this.f31804k0.f7144e, z10), i13 >> 4, i13 & 15, z10);
                    break;
                case 2:
                    j();
                    break;
                case 3:
                    W((g) message.obj);
                    break;
                case 4:
                    f0((E) message.obj);
                    break;
                case 5:
                    k0((A0) message.obj);
                    break;
                case 6:
                    u0(false, true);
                    break;
                case 7:
                    K((C0996n) message.obj);
                    return true;
                case 8:
                    w((InterfaceC1870u) message.obj);
                    break;
                case 9:
                    s((InterfaceC1870u) message.obj);
                    break;
                case 10:
                    N();
                    break;
                case 11:
                    h0(message.arg1);
                    break;
                case 12:
                    l0(message.arg1 != 0);
                    break;
                case 13:
                    b0(message.arg1 != 0, (C0996n) message.obj);
                    break;
                case 14:
                    Y((i) message.obj);
                    break;
                case 15:
                    Z((i) message.obj);
                    break;
                case 16:
                    E e10 = (E) message.obj;
                    x(e10, e10.f86454a, true, false);
                    break;
                case 17:
                    d0((b) message.obj);
                    break;
                case 18:
                    d((b) message.obj, message.arg1);
                    break;
                case 19:
                    I((c) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (L) message.obj);
                    break;
                case 21:
                    m0((L) message.obj);
                    break;
                case 22:
                    H();
                    break;
                case 23:
                    e0(message.arg1 != 0);
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    g();
                    break;
                case 26:
                    N();
                    V(true);
                    break;
                case 27:
                    y0(message.arg1, message.arg2, (List) message.obj);
                    break;
                case 28:
                    g0((ExoPlayer.c) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    p0(pair.first, (C0996n) pair.second);
                    break;
                case 31:
                    a0((C7043f) message.obj, message.arg1 != 0);
                    break;
                case 32:
                    q0(((Float) message.obj).floatValue());
                    break;
                case 33:
                    q(message.arg1);
                    break;
                case 34:
                    r();
                    break;
                case 35:
                    o0((n) message.obj);
                    break;
                case 36:
                    i0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.f31799h0 = false;
                    g gVar = this.f31800i0;
                    if (gVar != null) {
                        W(gVar);
                        this.f31800i0 = null;
                    }
                    break;
                case 38:
                    j0((z0) message.obj);
                    break;
                case 39:
                    c0((N3.d) message.obj);
                    break;
            }
        } catch (F3.k e11) {
            t(e11.f3751a, e11);
        } catch (C1290k e12) {
            e = e12;
            int i14 = e.f7095k;
            androidx.media3.exoplayer.g gVar2 = this.f31778U;
            if (i14 == 1 && (d0Var2 = gVar2.f32001k) != null && e.f7093L == null) {
                e = e.b(d0Var2.f7025g.f7045a);
            }
            int i15 = e.f7095k;
            InterfaceC1001t interfaceC1001t = this.f31798h;
            if (i15 == 1 && (bVar = e.f7093L) != null && A(e.f7096x, bVar)) {
                this.f31772H0 = true;
                h();
                I3.d0 d0VarH = gVar2.h();
                I3.d0 d0Var3 = gVar2.f32000j;
                if (d0Var3 != d0VarH) {
                    while (d0Var3 != null) {
                        I3.d0 d0Var4 = d0Var3.f7030m;
                        if (d0Var4 == d0VarH) {
                            break;
                        }
                        d0Var3 = d0Var4;
                    }
                }
                gVar2.p(d0Var3);
                if (this.f31804k0.f7144e != 4) {
                    C();
                    interfaceC1001t.sendEmptyMessage(2);
                }
            } else {
                C1290k c1290k = this.f31767D0;
                if (c1290k != null) {
                    c1290k.addSuppressed(e);
                    e = this.f31767D0;
                }
                if (e.f7095k == 1 && gVar2.f32000j != gVar2.f32001k) {
                    while (true) {
                        d0Var = gVar2.f32000j;
                        if (d0Var == gVar2.f32001k) {
                            break;
                        }
                        gVar2.a();
                    }
                    m.t(d0Var);
                    E();
                    e0 e0Var = d0Var.f7025g;
                    InterfaceC1871v.b bVar2 = e0Var.f7045a;
                    long j10 = e0Var.f7046b;
                    this.f31804k0 = y(bVar2, j10, e0Var.f7048d, j10, true, 0);
                }
                if (e.f7094M && (this.f31767D0 == null || (i11 = e.f86448a) == 5004 || i11 == 5003)) {
                    C1005x.h("Recoverable renderer error", e);
                    if (this.f31767D0 == null) {
                        this.f31767D0 = e;
                    }
                    interfaceC1001t.d(interfaceC1001t.obtainMessage(25, e));
                } else {
                    C1005x.e("Playback error", e);
                    u0(true, false);
                    this.f31804k0 = this.f31804k0.f(e);
                }
            }
        } catch (C1852b e13) {
            t(1002, e13);
        } catch (androidx.media3.exoplayer.drm.f.a e14) {
            t(e14.f31931a, e14);
        } catch (B e15) {
            boolean z11 = e15.f86438a;
            int i16 = e15.f86439b;
            if (i16 == 1) {
                i10 = z11 ? 3001 : 3003;
            } else {
                if (i16 == 4) {
                    i10 = z11 ? 3002 : 3004;
                }
                t(i12, e15);
            }
            i12 = i10;
            t(i12, e15);
        } catch (IOException e16) {
            t(2000, e16);
        } catch (RuntimeException e17) {
            if ((e17 instanceof IllegalStateException) || (e17 instanceof IllegalArgumentException)) {
                i12 = 1004;
            }
            C1290k c1290k2 = new C1290k(2, e17, i12);
            C1005x.e("Playback error", c1290k2);
            u0(true, false);
            this.f31804k0 = this.f31804k0.f(c1290k2);
        }
        E();
        return true;
    }

    public final void i(int i10) throws C1290k {
        x0[] x0VarArr = this.f31784a;
        int iB = x0VarArr[i10].b();
        x0 x0Var = x0VarArr[i10];
        j jVar = x0Var.f7181a;
        C1287h c1287h = this.f31774L;
        x0Var.a(jVar, c1287h);
        j jVar2 = x0Var.f7183c;
        if (jVar2 != null) {
            boolean z10 = (jVar2.getState() != 0) && x0Var.f7184d != 3;
            x0Var.a(jVar2, c1287h);
            x0Var.h(false);
            if (z10) {
                jVar2.getClass();
                jVar2.handleMessage(17, x0Var.f7181a);
            }
        }
        x0Var.f7184d = 0;
        G(i10, false);
        this.f31818x0 -= iB;
    }

    public final void i0(boolean z10) throws Throwable {
        if (!z10) {
            g gVar = this.f31800i0;
            InterfaceC1001t interfaceC1001t = this.f31798h;
            if (gVar != null && this.f31799h0 && !interfaceC1001t.c(37)) {
                this.f31802j0++;
            }
            final int i10 = this.f31802j0;
            if (i10 > 0) {
                this.f31785a0.post(new Runnable() { // from class: I3.U
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6999a.f31783Z.t(i10);
                    }
                });
            }
            this.f31802j0 = 0;
            this.f31799h0 = false;
            interfaceC1001t.removeMessages(37);
            g gVar2 = this.f31800i0;
            if (gVar2 != null) {
                W(gVar2);
                this.f31800i0 = null;
                this.f31799h0 = false;
            }
        }
        this.f31797g0 = z10;
        e();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x016d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0174  */
    /* JADX WARN: Code duplicated, block: B:105:0x017e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0186  */
    /* JADX WARN: Code duplicated, block: B:111:0x0191  */
    /* JADX WARN: Code duplicated, block: B:114:0x0197  */
    /* JADX WARN: Code duplicated, block: B:116:0x019a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:122:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:126:0x0207  */
    /* JADX WARN: Code duplicated, block: B:128:0x020e  */
    /* JADX WARN: Code duplicated, block: B:136:0x0229  */
    /* JADX WARN: Code duplicated, block: B:138:0x022f  */
    /* JADX WARN: Code duplicated, block: B:140:0x0237  */
    /* JADX WARN: Code duplicated, block: B:142:0x023b  */
    /* JADX WARN: Code duplicated, block: B:148:0x024d  */
    /* JADX WARN: Code duplicated, block: B:150:0x0258  */
    /* JADX WARN: Code duplicated, block: B:157:0x026b  */
    /* JADX WARN: Code duplicated, block: B:160:0x0271  */
    /* JADX WARN: Code duplicated, block: B:162:0x0279  */
    /* JADX WARN: Code duplicated, block: B:163:0x027b  */
    /* JADX WARN: Code duplicated, block: B:165:0x027e  */
    /* JADX WARN: Code duplicated, block: B:169:0x028a  */
    /* JADX WARN: Code duplicated, block: B:176:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:178:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:179:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:181:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:182:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:186:0x02df  */
    /* JADX WARN: Code duplicated, block: B:189:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:192:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:196:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:199:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:202:0x0305  */
    /* JADX WARN: Code duplicated, block: B:213:0x031d  */
    /* JADX WARN: Code duplicated, block: B:220:0x0284 A[EDGE_INSN: B:220:0x0284->B:167:0x0284 BREAK  A[LOOP:1: B:158:0x026c->B:166:0x0281], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x0281 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x023e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:80:0x0112  */
    /* JADX WARN: Code duplicated, block: B:85:0x0132  */
    /* JADX WARN: Code duplicated, block: B:88:0x013e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0141  */
    /* JADX WARN: Code duplicated, block: B:91:0x0147  */
    /* JADX WARN: Code duplicated, block: B:93:0x014b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0153  */
    /* JADX WARN: Code duplicated, block: B:96:0x0156  */
    /* JADX WARN: Code duplicated, block: B:98:0x015a  */
    /* JADX WARN: Code duplicated, block: B:99:0x015d  */
    /* JADX WARN: Instruction removed from duplicated block: B:138:0x022f, please report this as an issue */
    /* JADX WARN: Type inference failed for: r5v1, types: [R3.u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7, types: [R3.u, java.lang.Object] */
    public final void j() throws C1290k, IOException {
        boolean z10;
        boolean z11;
        long j10;
        boolean z12;
        s0 s0Var;
        boolean z13;
        I3.d0 d0Var;
        C1286g c1286g;
        long j11;
        long j12;
        int i10;
        I3.d0 d0Var2;
        long j13;
        I3.d0 d0Var3;
        boolean z14;
        boolean z15;
        boolean zA;
        B0 b10;
        boolean z16;
        boolean z17;
        boolean z18;
        s0 s0Var2;
        int i11;
        int i12;
        x0[] x0VarArr;
        s0 s0Var3;
        boolean z19;
        this.f31776Q.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.f31798h.removeMessages(2);
        if (!this.f31791d0) {
            z0();
        }
        int i13 = this.f31804k0.f7144e;
        if (i13 == 1 || i13 == 4) {
            return;
        }
        if (this.f31791d0) {
            z0();
        }
        I3.d0 d0Var4 = this.f31778U.f32000j;
        if (d0Var4 == null) {
            U(jUptimeMillis);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (d0Var4.f7023e) {
            this.f31776Q.getClass();
            this.f31764A0 = d0.N(SystemClock.elapsedRealtime());
            d0Var4.f7019a.discardBuffer(this.f31804k0.f7157s - this.f31819y, this.f31771H);
            z10 = true;
            z11 = true;
            int i14 = 0;
            while (true) {
                x0[] x0VarArr2 = this.f31784a;
                if (i14 >= x0VarArr2.length) {
                    break;
                }
                x0 x0Var = x0VarArr2[i14];
                if (x0Var.b() == 0) {
                    G(i14, false);
                } else {
                    long j14 = this.f31821z0;
                    long j15 = this.f31764A0;
                    j jVar = x0Var.f7181a;
                    if (x0.g(jVar)) {
                        jVar.render(j14, j15);
                    }
                    j jVar2 = x0Var.f7183c;
                    if (jVar2 != null && jVar2.getState() != 0) {
                        jVar2.render(j14, j15);
                    }
                    if (z10) {
                        j jVar3 = x0Var.f7181a;
                        boolean zIsEnded = x0.g(jVar3) ? jVar3.isEnded() : true;
                        j jVar4 = x0Var.f7183c;
                        if (jVar4 != null && jVar4.getState() != 0) {
                            zIsEnded &= jVar4.isEnded();
                        }
                        if (zIsEnded) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    j jVarC = x0Var.c(d0Var4);
                    boolean z20 = jVarC == null || jVarC.hasReadStreamToEnd() || jVarC.isReady() || jVarC.isEnded();
                    G(i14, z20);
                    z11 = z11 && z20;
                    if (!z20) {
                        F(i14);
                    }
                }
                i14++;
            }
        } else {
            d0Var4.f7019a.maybeThrowPrepareError();
            z10 = true;
            z11 = true;
        }
        long j16 = d0Var4.f7025g.f7050f;
        if (z10 && d0Var4.f7023e) {
            if (j16 != C.TIME_UNSET) {
                j10 = -9223372036854775807L;
                if (j16 <= this.f31804k0.f7157s) {
                }
                if (z12 && this.f31808o0) {
                    this.f31808o0 = false;
                    int i15 = this.f31804k0.f7152n;
                    this.f31805l0.a(0);
                    A0(this.f31789c0.d(this.f31804k0.f7144e, false), i15, 5, false);
                }
                if (z12 || !d0Var4.f7025g.f7055k) {
                    s0Var = this.f31804k0;
                    if (s0Var.f7144e != 2) {
                        z13 = true;
                        if (this.f31804k0.f7144e == 3 && (this.f31818x0 != 0 ? !z11 : !B())) {
                            D0(r0(), false);
                            n0(2);
                            if (this.f31809p0) {
                                for (d0Var = this.f31778U.f32000j; d0Var != null; d0Var = d0Var.f7030m) {
                                    for (q qVar : d0Var.f7032o.f22053c) {
                                        if (qVar != null) {
                                            qVar.f();
                                        }
                                    }
                                }
                                c1286g = this.f31780W;
                                j11 = c1286g.f7071h;
                                if (j11 != j10) {
                                    long j17 = j11 + c1286g.f7065b;
                                    c1286g.f7071h = j17;
                                    j12 = c1286g.f7070g;
                                    if (j12 != j10 && j17 > j12) {
                                        c1286g.f7071h = j12;
                                    }
                                    c1286g.l = j10;
                                }
                            }
                            v0();
                        }
                    } else {
                        if (this.f31818x0 == 0) {
                            zA = B();
                        } else if (!z11) {
                            zA = false;
                        } else if (s0Var.f7146g) {
                            androidx.media3.exoplayer.g gVar = this.f31778U;
                            d0Var2 = gVar.f32000j;
                            if (s0(s0Var.f7140a, d0Var2.f7025g.f7045a)) {
                                j13 = this.f31780W.f7071h;
                            } else {
                                j13 = j10;
                            }
                            d0Var3 = gVar.f32002m;
                            if (d0Var3.g() || !d0Var3.f7025g.f7055k) {
                                z14 = false;
                            } else {
                                z14 = true;
                            }
                            if (d0Var3.f7025g.f7045a.b() || d0Var3.f7023e) {
                                z15 = false;
                            } else {
                                z15 = true;
                            }
                            if (!z14 || z15) {
                                zA = true;
                            } else {
                                long jP = p(d0Var3.d());
                                M m10 = this.f31804k0.f7140a;
                                InterfaceC1871v.b bVar = d0Var2.f7025g.f7045a;
                                long j18 = this.f31821z0 - d0Var2.f7033p;
                                float f10 = this.f31774L.getPlaybackParameters().f86454a;
                                boolean z21 = this.f31804k0.l;
                                zA = this.f31794f.a(new androidx.media3.exoplayer.e.a(this.f31782Y, m10, bVar, j18, jP, f10, this.f31809p0, j13));
                            }
                        } else {
                            zA = true;
                        }
                        if (zA) {
                            n0(3);
                            this.f31767D0 = null;
                            if (r0()) {
                                D0(false, false);
                                C1287h c1287h = this.f31774L;
                                z13 = true;
                                c1287h.f7082f = true;
                                b10 = c1287h.f7077a;
                                if (!b10.f6971b) {
                                    b10.f6970a.getClass();
                                    b10.f6973d = SystemClock.elapsedRealtime();
                                    b10.f6971b = true;
                                }
                                t0();
                            }
                        } else {
                            z13 = true;
                            if (this.f31804k0.f7144e == 3) {
                                D0(r0(), false);
                                n0(2);
                                if (this.f31809p0) {
                                    while (d0Var != null) {
                                        while (i10 < r11) {
                                            if (qVar != null) {
                                                qVar.f();
                                            }
                                        }
                                    }
                                    c1286g = this.f31780W;
                                    j11 = c1286g.f7071h;
                                    if (j11 != j10) {
                                        long j19 = j11 + c1286g.f7065b;
                                        c1286g.f7071h = j19;
                                        j12 = c1286g.f7070g;
                                        if (j12 != j10) {
                                            c1286g.f7071h = j12;
                                        }
                                        c1286g.l = j10;
                                    }
                                }
                                v0();
                            }
                        }
                    }
                    if (this.f31804k0.f7144e == 2) {
                        i12 = 0;
                        while (true) {
                            x0VarArr = this.f31784a;
                            if (i12 < x0VarArr.length) {
                                break;
                            }
                            if (x0VarArr[i12].c(d0Var4) != null) {
                                z19 = z13;
                            } else {
                                z19 = false;
                            }
                            if (z19) {
                                F(i12);
                            }
                            i12++;
                        }
                        s0Var3 = this.f31804k0;
                        if (s0Var3.f7146g && s0Var3.f7156r < 500000 && z(this.f31778U.f32002m) && r0()) {
                            z16 = z13;
                        } else {
                            z16 = false;
                        }
                    } else {
                        z16 = false;
                    }
                    if (!z16) {
                        this.f31768E0 = C.TIME_UNSET;
                    } else if (this.f31768E0 == C.TIME_UNSET) {
                        this.f31776Q.getClass();
                        this.f31768E0 = SystemClock.elapsedRealtime();
                    } else {
                        this.f31776Q.getClass();
                        if (SystemClock.elapsedRealtime() - this.f31768E0 >= 4000) {
                            throw new P(0, 4000);
                        }
                    }
                    if (r0() || this.f31804k0.f7144e != 3) {
                        z17 = false;
                    } else {
                        z17 = z13;
                    }
                    if (!this.f31816w0 && this.f31815v0 && z17) {
                        z18 = z13;
                    } else {
                        z18 = false;
                    }
                    s0Var2 = this.f31804k0;
                    if (s0Var2.f7154p != z18) {
                        this.f31804k0 = s0Var2.i(z18);
                    }
                    this.f31815v0 = false;
                    if (!z18 && (i11 = this.f31804k0.f7144e) != 4 && (z17 || i11 == 2 || (i11 == 3 && this.f31818x0 != 0))) {
                        U(jUptimeMillis);
                    }
                    Trace.endSection();
                }
                n0(4);
                v0();
                z13 = true;
                if (this.f31804k0.f7144e == 2) {
                    i12 = 0;
                    while (true) {
                        x0VarArr = this.f31784a;
                        if (i12 < x0VarArr.length) {
                            break;
                            break;
                        }
                        if (x0VarArr[i12].c(d0Var4) != null) {
                            z19 = z13;
                        } else {
                            z19 = false;
                        }
                        if (z19) {
                            F(i12);
                        }
                        i12++;
                    }
                    s0Var3 = this.f31804k0;
                    if (s0Var3.f7146g) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                } else {
                    z16 = false;
                }
                if (!z16) {
                    this.f31768E0 = C.TIME_UNSET;
                } else if (this.f31768E0 == C.TIME_UNSET) {
                    this.f31776Q.getClass();
                    this.f31768E0 = SystemClock.elapsedRealtime();
                } else {
                    this.f31776Q.getClass();
                    if (SystemClock.elapsedRealtime() - this.f31768E0 >= 4000) {
                        throw new P(0, 4000);
                    }
                }
                if (r0()) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (!this.f31816w0) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                s0Var2 = this.f31804k0;
                if (s0Var2.f7154p != z18) {
                    this.f31804k0 = s0Var2.i(z18);
                }
                this.f31815v0 = false;
                if (!z18) {
                    U(jUptimeMillis);
                }
                Trace.endSection();
            }
            j10 = -9223372036854775807L;
            z12 = true;
            if (z12) {
                this.f31808o0 = false;
                int i16 = this.f31804k0.f7152n;
                this.f31805l0.a(0);
                A0(this.f31789c0.d(this.f31804k0.f7144e, false), i16, 5, false);
            }
            if (z12) {
                s0Var = this.f31804k0;
                if (s0Var.f7144e != 2) {
                    z13 = true;
                    if (this.f31804k0.f7144e == 3) {
                        D0(r0(), false);
                        n0(2);
                        if (this.f31809p0) {
                            while (d0Var != null) {
                                while (i10 < r11) {
                                    if (qVar != null) {
                                        qVar.f();
                                    }
                                }
                            }
                            c1286g = this.f31780W;
                            j11 = c1286g.f7071h;
                            if (j11 != j10) {
                                long j110 = j11 + c1286g.f7065b;
                                c1286g.f7071h = j110;
                                j12 = c1286g.f7070g;
                                if (j12 != j10) {
                                    c1286g.f7071h = j12;
                                }
                                c1286g.l = j10;
                            }
                        }
                        v0();
                    }
                } else {
                    if (this.f31818x0 == 0) {
                        zA = B();
                    } else if (!z11) {
                        zA = false;
                    } else if (s0Var.f7146g) {
                        zA = true;
                    } else {
                        androidx.media3.exoplayer.g gVar2 = this.f31778U;
                        d0Var2 = gVar2.f32000j;
                        if (s0(s0Var.f7140a, d0Var2.f7025g.f7045a)) {
                            j13 = this.f31780W.f7071h;
                        } else {
                            j13 = j10;
                        }
                        d0Var3 = gVar2.f32002m;
                        if (d0Var3.g()) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        if (d0Var3.f7025g.f7045a.b()) {
                            z15 = false;
                        } else {
                            z15 = false;
                        }
                        if (z14) {
                            zA = true;
                        } else {
                            zA = true;
                        }
                    }
                    if (zA) {
                        n0(3);
                        this.f31767D0 = null;
                        if (r0()) {
                            D0(false, false);
                            C1287h c1287h2 = this.f31774L;
                            z13 = true;
                            c1287h2.f7082f = true;
                            b10 = c1287h2.f7077a;
                            if (!b10.f6971b) {
                                b10.f6970a.getClass();
                                b10.f6973d = SystemClock.elapsedRealtime();
                                b10.f6971b = true;
                            }
                            t0();
                        } else {
                            z13 = true;
                        }
                    } else {
                        z13 = true;
                        if (this.f31804k0.f7144e == 3) {
                            D0(r0(), false);
                            n0(2);
                            if (this.f31809p0) {
                                while (d0Var != null) {
                                    while (i10 < r11) {
                                        if (qVar != null) {
                                            qVar.f();
                                        }
                                    }
                                }
                                c1286g = this.f31780W;
                                j11 = c1286g.f7071h;
                                if (j11 != j10) {
                                    long j111 = j11 + c1286g.f7065b;
                                    c1286g.f7071h = j111;
                                    j12 = c1286g.f7070g;
                                    if (j12 != j10) {
                                        c1286g.f7071h = j12;
                                    }
                                    c1286g.l = j10;
                                }
                            }
                            v0();
                        }
                    }
                }
            } else {
                s0Var = this.f31804k0;
                if (s0Var.f7144e != 2) {
                    z13 = true;
                    if (this.f31804k0.f7144e == 3) {
                        D0(r0(), false);
                        n0(2);
                        if (this.f31809p0) {
                            while (d0Var != null) {
                                while (i10 < r11) {
                                    if (qVar != null) {
                                        qVar.f();
                                    }
                                }
                            }
                            c1286g = this.f31780W;
                            j11 = c1286g.f7071h;
                            if (j11 != j10) {
                                long j112 = j11 + c1286g.f7065b;
                                c1286g.f7071h = j112;
                                j12 = c1286g.f7070g;
                                if (j12 != j10) {
                                    c1286g.f7071h = j12;
                                }
                                c1286g.l = j10;
                            }
                        }
                        v0();
                    }
                } else {
                    if (this.f31818x0 == 0) {
                        zA = B();
                    } else if (!z11) {
                        zA = false;
                    } else if (s0Var.f7146g) {
                        zA = true;
                    } else {
                        androidx.media3.exoplayer.g gVar3 = this.f31778U;
                        d0Var2 = gVar3.f32000j;
                        if (s0(s0Var.f7140a, d0Var2.f7025g.f7045a)) {
                            j13 = this.f31780W.f7071h;
                        } else {
                            j13 = j10;
                        }
                        d0Var3 = gVar3.f32002m;
                        if (d0Var3.g()) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        if (d0Var3.f7025g.f7045a.b()) {
                            z15 = false;
                        } else {
                            z15 = false;
                        }
                        if (z14) {
                            zA = true;
                        } else {
                            zA = true;
                        }
                    }
                    if (zA) {
                        n0(3);
                        this.f31767D0 = null;
                        if (r0()) {
                            D0(false, false);
                            C1287h c1287h3 = this.f31774L;
                            z13 = true;
                            c1287h3.f7082f = true;
                            b10 = c1287h3.f7077a;
                            if (!b10.f6971b) {
                                b10.f6970a.getClass();
                                b10.f6973d = SystemClock.elapsedRealtime();
                                b10.f6971b = true;
                            }
                            t0();
                        } else {
                            z13 = true;
                        }
                    } else {
                        z13 = true;
                        if (this.f31804k0.f7144e == 3) {
                            D0(r0(), false);
                            n0(2);
                            if (this.f31809p0) {
                                while (d0Var != null) {
                                    while (i10 < r11) {
                                        if (qVar != null) {
                                            qVar.f();
                                        }
                                    }
                                }
                                c1286g = this.f31780W;
                                j11 = c1286g.f7071h;
                                if (j11 != j10) {
                                    long j113 = j11 + c1286g.f7065b;
                                    c1286g.f7071h = j113;
                                    j12 = c1286g.f7070g;
                                    if (j12 != j10) {
                                        c1286g.f7071h = j12;
                                    }
                                    c1286g.l = j10;
                                }
                            }
                            v0();
                        }
                    }
                }
            }
            if (this.f31804k0.f7144e == 2) {
                i12 = 0;
                while (true) {
                    x0VarArr = this.f31784a;
                    if (i12 < x0VarArr.length) {
                        break;
                        break;
                    }
                    if (x0VarArr[i12].c(d0Var4) != null) {
                        z19 = z13;
                    } else {
                        z19 = false;
                    }
                    if (z19) {
                        F(i12);
                    }
                    i12++;
                }
                s0Var3 = this.f31804k0;
                if (s0Var3.f7146g) {
                    z16 = false;
                } else {
                    z16 = false;
                }
            } else {
                z16 = false;
            }
            if (!z16) {
                this.f31768E0 = C.TIME_UNSET;
            } else if (this.f31768E0 == C.TIME_UNSET) {
                this.f31776Q.getClass();
                this.f31768E0 = SystemClock.elapsedRealtime();
            } else {
                this.f31776Q.getClass();
                if (SystemClock.elapsedRealtime() - this.f31768E0 >= 4000) {
                    throw new P(0, 4000);
                }
            }
            if (r0()) {
                z17 = false;
            } else {
                z17 = false;
            }
            if (!this.f31816w0) {
                z18 = false;
            } else {
                z18 = false;
            }
            s0Var2 = this.f31804k0;
            if (s0Var2.f7154p != z18) {
                this.f31804k0 = s0Var2.i(z18);
            }
            this.f31815v0 = false;
            if (!z18) {
                U(jUptimeMillis);
            }
            Trace.endSection();
        }
        j10 = -9223372036854775807L;
        z12 = false;
        if (z12) {
            this.f31808o0 = false;
            int i17 = this.f31804k0.f7152n;
            this.f31805l0.a(0);
            A0(this.f31789c0.d(this.f31804k0.f7144e, false), i17, 5, false);
        }
        if (z12) {
            s0Var = this.f31804k0;
            if (s0Var.f7144e != 2) {
                z13 = true;
                if (this.f31804k0.f7144e == 3) {
                    D0(r0(), false);
                    n0(2);
                    if (this.f31809p0) {
                        while (d0Var != null) {
                            while (i10 < r11) {
                                if (qVar != null) {
                                    qVar.f();
                                }
                            }
                        }
                        c1286g = this.f31780W;
                        j11 = c1286g.f7071h;
                        if (j11 != j10) {
                            long j114 = j11 + c1286g.f7065b;
                            c1286g.f7071h = j114;
                            j12 = c1286g.f7070g;
                            if (j12 != j10) {
                                c1286g.f7071h = j12;
                            }
                            c1286g.l = j10;
                        }
                    }
                    v0();
                }
            } else {
                if (this.f31818x0 == 0) {
                    zA = B();
                } else if (!z11) {
                    zA = false;
                } else if (s0Var.f7146g) {
                    zA = true;
                } else {
                    androidx.media3.exoplayer.g gVar4 = this.f31778U;
                    d0Var2 = gVar4.f32000j;
                    if (s0(s0Var.f7140a, d0Var2.f7025g.f7045a)) {
                        j13 = this.f31780W.f7071h;
                    } else {
                        j13 = j10;
                    }
                    d0Var3 = gVar4.f32002m;
                    if (d0Var3.g()) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    if (d0Var3.f7025g.f7045a.b()) {
                        z15 = false;
                    } else {
                        z15 = false;
                    }
                    if (z14) {
                        zA = true;
                    } else {
                        zA = true;
                    }
                }
                if (zA) {
                    n0(3);
                    this.f31767D0 = null;
                    if (r0()) {
                        D0(false, false);
                        C1287h c1287h4 = this.f31774L;
                        z13 = true;
                        c1287h4.f7082f = true;
                        b10 = c1287h4.f7077a;
                        if (!b10.f6971b) {
                            b10.f6970a.getClass();
                            b10.f6973d = SystemClock.elapsedRealtime();
                            b10.f6971b = true;
                        }
                        t0();
                    } else {
                        z13 = true;
                    }
                } else {
                    z13 = true;
                    if (this.f31804k0.f7144e == 3) {
                        D0(r0(), false);
                        n0(2);
                        if (this.f31809p0) {
                            while (d0Var != null) {
                                while (i10 < r11) {
                                    if (qVar != null) {
                                        qVar.f();
                                    }
                                }
                            }
                            c1286g = this.f31780W;
                            j11 = c1286g.f7071h;
                            if (j11 != j10) {
                                long j115 = j11 + c1286g.f7065b;
                                c1286g.f7071h = j115;
                                j12 = c1286g.f7070g;
                                if (j12 != j10) {
                                    c1286g.f7071h = j12;
                                }
                                c1286g.l = j10;
                            }
                        }
                        v0();
                    }
                }
            }
        } else {
            s0Var = this.f31804k0;
            if (s0Var.f7144e != 2) {
                z13 = true;
                if (this.f31804k0.f7144e == 3) {
                    D0(r0(), false);
                    n0(2);
                    if (this.f31809p0) {
                        while (d0Var != null) {
                            while (i10 < r11) {
                                if (qVar != null) {
                                    qVar.f();
                                }
                            }
                        }
                        c1286g = this.f31780W;
                        j11 = c1286g.f7071h;
                        if (j11 != j10) {
                            long j116 = j11 + c1286g.f7065b;
                            c1286g.f7071h = j116;
                            j12 = c1286g.f7070g;
                            if (j12 != j10) {
                                c1286g.f7071h = j12;
                            }
                            c1286g.l = j10;
                        }
                    }
                    v0();
                }
            } else {
                if (this.f31818x0 == 0) {
                    zA = B();
                } else if (!z11) {
                    zA = false;
                } else if (s0Var.f7146g) {
                    zA = true;
                } else {
                    androidx.media3.exoplayer.g gVar5 = this.f31778U;
                    d0Var2 = gVar5.f32000j;
                    if (s0(s0Var.f7140a, d0Var2.f7025g.f7045a)) {
                        j13 = this.f31780W.f7071h;
                    } else {
                        j13 = j10;
                    }
                    d0Var3 = gVar5.f32002m;
                    if (d0Var3.g()) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    if (d0Var3.f7025g.f7045a.b()) {
                        z15 = false;
                    } else {
                        z15 = false;
                    }
                    if (z14) {
                        zA = true;
                    } else {
                        zA = true;
                    }
                }
                if (zA) {
                    n0(3);
                    this.f31767D0 = null;
                    if (r0()) {
                        D0(false, false);
                        C1287h c1287h5 = this.f31774L;
                        z13 = true;
                        c1287h5.f7082f = true;
                        b10 = c1287h5.f7077a;
                        if (!b10.f6971b) {
                            b10.f6970a.getClass();
                            b10.f6973d = SystemClock.elapsedRealtime();
                            b10.f6971b = true;
                        }
                        t0();
                    } else {
                        z13 = true;
                    }
                } else {
                    z13 = true;
                    if (this.f31804k0.f7144e == 3) {
                        D0(r0(), false);
                        n0(2);
                        if (this.f31809p0) {
                            while (d0Var != null) {
                                while (i10 < r11) {
                                    if (qVar != null) {
                                        qVar.f();
                                    }
                                }
                            }
                            c1286g = this.f31780W;
                            j11 = c1286g.f7071h;
                            if (j11 != j10) {
                                long j117 = j11 + c1286g.f7065b;
                                c1286g.f7071h = j117;
                                j12 = c1286g.f7070g;
                                if (j12 != j10) {
                                    c1286g.f7071h = j12;
                                }
                                c1286g.l = j10;
                            }
                        }
                        v0();
                    }
                }
            }
        }
        if (this.f31804k0.f7144e == 2) {
            i12 = 0;
            while (true) {
                x0VarArr = this.f31784a;
                if (i12 < x0VarArr.length) {
                    break;
                    break;
                }
                if (x0VarArr[i12].c(d0Var4) != null) {
                    z19 = z13;
                } else {
                    z19 = false;
                }
                if (z19) {
                    F(i12);
                }
                i12++;
            }
            s0Var3 = this.f31804k0;
            if (s0Var3.f7146g) {
                z16 = false;
            } else {
                z16 = false;
            }
        } else {
            z16 = false;
        }
        if (!z16) {
            this.f31768E0 = C.TIME_UNSET;
        } else if (this.f31768E0 == C.TIME_UNSET) {
            this.f31776Q.getClass();
            this.f31768E0 = SystemClock.elapsedRealtime();
        } else {
            this.f31776Q.getClass();
            if (SystemClock.elapsedRealtime() - this.f31768E0 >= 4000) {
                throw new P(0, 4000);
            }
        }
        if (r0()) {
            z17 = false;
        } else {
            z17 = false;
        }
        if (!this.f31816w0) {
            z18 = false;
        } else {
            z18 = false;
        }
        s0Var2 = this.f31804k0;
        if (s0Var2.f7154p != z18) {
            this.f31804k0 = s0Var2.i(z18);
        }
        this.f31815v0 = false;
        if (!z18) {
            U(jUptimeMillis);
        }
        Trace.endSection();
    }

    public final void j0(z0 z0Var) throws C1290k {
        this.f31795f0 = z0Var;
        e();
    }

    public final void k(I3.d0 d0Var, int i10, boolean z10, long j10) throws C1290k {
        x0 x0Var = this.f31784a[i10];
        if (x0Var.f()) {
            return;
        }
        boolean z11 = d0Var == this.f31778U.f32000j;
        w wVar = d0Var.f7032o;
        w0 w0Var = wVar.f22052b[i10];
        q qVar = wVar.f22053c[i10];
        boolean z12 = r0() && this.f31804k0.f7144e == 3;
        boolean z13 = !z10 && z12;
        this.f31818x0++;
        J j11 = d0Var.f7021c[i10];
        long j12 = d0Var.f7033p;
        e0 e0Var = d0Var.f7025g;
        int length = qVar != null ? qVar.length() : 0;
        r[] rVarArr = new r[length];
        for (int i11 = 0; i11 < length; i11++) {
            qVar.getClass();
            rVarArr[i11] = qVar.getFormat(i11);
        }
        int i12 = x0Var.f7184d;
        InterfaceC1871v.b bVar = e0Var.f7045a;
        C1287h c1287h = this.f31774L;
        if (i12 == 0 || i12 == 2 || i12 == 4) {
            x0Var.f7185e = true;
            x0Var.f7181a.h(w0Var, rVarArr, j11, z13, z11, j10, j12, bVar);
            c1287h.a(x0Var.f7181a);
        } else {
            x0Var.f7186f = true;
            j jVar = x0Var.f7183c;
            jVar.getClass();
            jVar.h(w0Var, rVarArr, j11, z13, z11, j10, j12, bVar);
            c1287h.a(jVar);
        }
        a aVar = new a();
        j jVarC = x0Var.c(d0Var);
        jVarC.getClass();
        jVarC.handleMessage(11, aVar);
        if (z12 && z11) {
            x0Var.l();
        }
    }

    public final void k0(A0 a10) {
        this.f31793e0 = a10;
    }

    public final void l(boolean[] zArr, long j10) throws C1290k {
        x0[] x0VarArr;
        d dVar;
        long j11;
        I3.d0 d0Var = this.f31778U.f32001k;
        w wVar = d0Var.f7032o;
        int i10 = 0;
        while (true) {
            x0VarArr = this.f31784a;
            if (i10 >= x0VarArr.length) {
                break;
            }
            if (!wVar.b(i10)) {
                x0VarArr[i10].j();
            }
            i10++;
        }
        int i11 = 0;
        while (i11 < x0VarArr.length) {
            if (wVar.b(i11) && x0VarArr[i11].c(d0Var) == null) {
                dVar = this;
                j11 = j10;
                dVar.k(d0Var, i11, zArr[i11], j11);
            } else {
                dVar = this;
                j11 = j10;
            }
            i11++;
            this = dVar;
            j10 = j11;
        }
    }

    public final void l0(boolean z10) throws C1290k {
        this.f31813t0 = z10;
        M m10 = this.f31804k0.f7140a;
        androidx.media3.exoplayer.g gVar = this.f31778U;
        gVar.f31998h = z10;
        int iT = gVar.t(m10);
        if ((iT & 1) != 0) {
            V(true);
        } else if ((iT & 2) != 0) {
            h();
        }
        u(false);
    }

    public final long m(M m10, Object obj, long j10) {
        M.b bVar = this.f31817x;
        int i10 = m10.g(obj, bVar).f86506c;
        M.d dVar = this.l;
        m10.n(i10, dVar);
        return (dVar.f86538g != C.TIME_UNSET && dVar.a() && dVar.f86541j) ? d0.N(d0.z(dVar.f86539h) - dVar.f86538g) - (j10 + bVar.f86508e) : C.TIME_UNSET;
    }

    public final void m0(L l) throws Throwable {
        this.f31805l0.a(1);
        h hVar = this.f31779V;
        int size = hVar.f32009b.size();
        if (l.getLength() != size) {
            l = l.cloneAndClear().cloneAndInsert(0, size);
        }
        hVar.f32017j = l;
        v(hVar.b(), false);
    }

    public final long n(I3.d0 d0Var) {
        if (d0Var == null) {
            return 0L;
        }
        long jMax = d0Var.f7033p;
        if (!d0Var.f7023e) {
            return jMax;
        }
        int i10 = 0;
        while (true) {
            x0[] x0VarArr = this.f31784a;
            if (i10 >= x0VarArr.length) {
                return jMax;
            }
            if (x0VarArr[i10].c(d0Var) != null) {
                j jVarC = x0VarArr[i10].c(d0Var);
                Objects.requireNonNull(jVarC);
                long readingPositionUs = jVarC.getReadingPositionUs();
                if (readingPositionUs == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jMax = Math.max(readingPositionUs, jMax);
            }
            i10++;
        }
    }

    public final void n0(int i10) {
        s0 s0Var = this.f31804k0;
        if (s0Var.f7144e != i10) {
            if (i10 != 2) {
                this.f31768E0 = C.TIME_UNSET;
            }
            if (i10 != 3 && s0Var.f7154p) {
                this.f31804k0 = s0Var.i(false);
            }
            this.f31804k0 = this.f31804k0.h(i10);
        }
    }

    public final Pair<InterfaceC1871v.b, Long> o(M m10) {
        if (m10.p()) {
            return Pair.create(s0.f7139u, 0L);
        }
        Pair<Object, Long> pairI = m10.i(this.l, this.f31817x, m10.a(this.f31813t0), C.TIME_UNSET);
        InterfaceC1871v.b bVarR = this.f31778U.r(m10, pairI.first, 0L);
        long jLongValue = ((Long) pairI.second).longValue();
        if (bVarR.b()) {
            Object obj = bVarR.f16825a;
            M.b bVar = this.f31817x;
            m10.g(obj, bVar);
            jLongValue = bVarR.f16827c == bVar.f(bVarR.f16826b) ? bVar.f86510g.f86702b : 0L;
        }
        return Pair.create(bVarR, Long.valueOf(jLongValue));
    }

    public final void o0(n nVar) throws C1290k {
        for (x0 x0Var : this.f31784a) {
            j jVar = x0Var.f7181a;
            if (jVar.getTrackType() == 2) {
                jVar.handleMessage(7, nVar);
                j jVar2 = x0Var.f7183c;
                if (jVar2 != null) {
                    jVar2.handleMessage(7, nVar);
                }
            }
        }
    }

    public final long p(long j10) {
        I3.d0 d0Var = this.f31778U.f32002m;
        if (d0Var == null) {
            return 0L;
        }
        return Math.max(0L, j10 - (this.f31821z0 - d0Var.f7033p));
    }

    public final void p0(Object obj, C0996n c0996n) throws C1290k {
        for (x0 x0Var : this.f31784a) {
            j jVar = x0Var.f7181a;
            if (jVar.getTrackType() == 2) {
                int i10 = x0Var.f7184d;
                if (i10 == 4 || i10 == 1) {
                    j jVar2 = x0Var.f7183c;
                    jVar2.getClass();
                    jVar2.handleMessage(1, obj);
                } else {
                    jVar.handleMessage(1, obj);
                }
            }
        }
        int i11 = this.f31804k0.f7144e;
        if (i11 == 3 || i11 == 2) {
            this.f31798h.sendEmptyMessage(2);
        }
        if (c0996n != null) {
            c0996n.d();
        }
    }

    public final void q(int i10) throws C1290k {
        s0 s0Var = this.f31804k0;
        A0(i10, s0Var.f7152n, s0Var.f7151m, s0Var.l);
    }

    public final void q0(float f10) throws C1290k {
        this.f31773I0 = f10;
        float f11 = f10 * this.f31789c0.f181g;
        for (x0 x0Var : this.f31784a) {
            j jVar = x0Var.f7181a;
            if (jVar.getTrackType() == 1) {
                jVar.handleMessage(2, Float.valueOf(f11));
                j jVar2 = x0Var.f7183c;
                if (jVar2 != null) {
                    jVar2.handleMessage(2, Float.valueOf(f11));
                }
            }
        }
    }

    public final void r() throws C1290k {
        q0(this.f31773I0);
    }

    public final boolean r0() {
        s0 s0Var = this.f31804k0;
        return s0Var.l && s0Var.f7152n == 0;
    }

    public final void s(InterfaceC1870u interfaceC1870u) {
        androidx.media3.exoplayer.g gVar = this.f31778U;
        I3.d0 d0Var = gVar.f32002m;
        if (d0Var != null && d0Var.f7019a == interfaceC1870u) {
            gVar.n(this.f31821z0);
            C();
            return;
        }
        I3.d0 d0Var2 = gVar.f32003n;
        if (d0Var2 == null || d0Var2.f7019a != interfaceC1870u) {
            return;
        }
        D();
    }

    public final boolean s0(M m10, InterfaceC1871v.b bVar) {
        if (bVar.b() || m10.p()) {
            return false;
        }
        int i10 = m10.g(bVar.f16825a, this.f31817x).f86506c;
        M.d dVar = this.l;
        m10.n(i10, dVar);
        return dVar.a() && dVar.f86541j && dVar.f86538g != C.TIME_UNSET;
    }

    public final void t(int i10, IOException iOException) {
        C1290k c1290k = new C1290k(0, iOException, i10);
        I3.d0 d0Var = this.f31778U.f32000j;
        if (d0Var != null) {
            c1290k = c1290k.b(d0Var.f7025g.f7045a);
        }
        C1005x.e("Playback error", c1290k);
        u0(false, false);
        this.f31804k0 = this.f31804k0.f(c1290k);
    }

    public final void t0() throws C1290k {
        I3.d0 d0Var = this.f31778U.f32000j;
        if (d0Var == null) {
            return;
        }
        w wVar = d0Var.f7032o;
        int i10 = 0;
        while (true) {
            x0[] x0VarArr = this.f31784a;
            if (i10 >= x0VarArr.length) {
                return;
            }
            if (wVar.b(i10)) {
                x0VarArr[i10].l();
            }
            i10++;
        }
    }

    public final void u(boolean z10) {
        I3.d0 d0Var = this.f31778U.f32002m;
        InterfaceC1871v.b bVar = d0Var == null ? this.f31804k0.f7141b : d0Var.f7025g.f7045a;
        boolean zEquals = this.f31804k0.f7150k.equals(bVar);
        if (!zEquals) {
            this.f31804k0 = this.f31804k0.c(bVar);
        }
        s0 s0Var = this.f31804k0;
        s0Var.f7155q = d0Var == null ? s0Var.f7157s : d0Var.d();
        s0 s0Var2 = this.f31804k0;
        s0Var2.f7156r = p(s0Var2.f7155q);
        if ((!zEquals || z10) && d0Var != null && d0Var.f7023e) {
            x0(d0Var.f7025g.f7045a, d0Var.f7031n, d0Var.f7032o);
        }
    }

    public final void u0(boolean z10, boolean z11) {
        O(z10 || !this.f31814u0, false, true, false);
        this.f31805l0.a(z11 ? 1 : 0);
        this.f31794f.c(this.f31782Y);
        this.f31789c0.d(1, this.f31804k0.l);
        n0(1);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0242 A[PHI: r22
      0x0242: PHI (r22v6 long) = (r22v5 long), (r22v7 long) binds: [B:116:0x0256, B:109:0x0240] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:113:0x0247  */
    /* JADX WARN: Code duplicated, block: B:119:0x025b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x025d  */
    /* JADX WARN: Code duplicated, block: B:123:0x0264  */
    /* JADX WARN: Code duplicated, block: B:125:0x026a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0272  */
    /* JADX WARN: Code duplicated, block: B:129:0x0281  */
    /* JADX WARN: Code duplicated, block: B:130:0x0287  */
    /* JADX WARN: Code duplicated, block: B:131:0x028a  */
    /* JADX WARN: Code duplicated, block: B:132:0x028c  */
    /* JADX WARN: Code duplicated, block: B:141:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:152:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:156:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:159:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:160:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:163:0x030c  */
    /* JADX WARN: Code duplicated, block: B:170:0x032d  */
    /* JADX WARN: Code duplicated, block: B:172:0x0331 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:178:0x034c  */
    /* JADX WARN: Code duplicated, block: B:254:0x0431  */
    /* JADX WARN: Code duplicated, block: B:255:0x0433  */
    /* JADX WARN: Code duplicated, block: B:260:0x044c  */
    /* JADX WARN: Code duplicated, block: B:262:0x0452  */
    /* JADX WARN: Code duplicated, block: B:263:0x0454  */
    /* JADX WARN: Code duplicated, block: B:267:0x047a  */
    /* JADX WARN: Code duplicated, block: B:272:0x0491  */
    /* JADX WARN: Code duplicated, block: B:273:0x0493  */
    /* JADX WARN: Code duplicated, block: B:276:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:278:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:280:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:281:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:285:0x04d8  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void v(M m10, boolean z10) throws Throwable {
        long j10;
        InterfaceC1871v.b bVar;
        int i10;
        long j11;
        M.d dVar;
        int iA;
        long jK;
        boolean z11;
        boolean z12;
        boolean z13;
        M.b bVar2;
        int iA2;
        boolean z14;
        M m11;
        M.b bVar3;
        M m12;
        long j12;
        long j13;
        boolean z15;
        int i11;
        int i12;
        long jMin;
        long j14;
        boolean z16;
        int i13;
        int i14;
        boolean z17;
        f fVar;
        int i15;
        long jLongValue;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        M m13;
        M m14;
        M m15;
        InterfaceC1871v.b bVar4;
        long j15;
        InterfaceC1871v.b bVar5;
        boolean z22;
        long j16;
        boolean z23;
        M m16;
        I3.d0 d0Var;
        long j17;
        InterfaceC1871v.b bVar6;
        boolean z24;
        long j18;
        s0 s0Var = this.f31804k0;
        g gVar = this.f31820y0;
        androidx.media3.exoplayer.g gVar2 = this.f31778U;
        int i16 = this.f31812s0;
        boolean z25 = this.f31813t0;
        M.d dVar2 = this.l;
        M.b bVar7 = this.f31817x;
        if (m10.p()) {
            InterfaceC1871v.b bVar8 = s0.f7139u;
            boolean z26 = (bVar8.equals(s0Var.f7141b) && s0Var.f7157s == 0) ? false : true;
            f fVar2 = new f(bVar8, 0L, C.TIME_UNSET, false, true, false, z26, z26 && z10 && !s0Var.f7140a.p() && !s0Var.f7140a.g(s0Var.f7141b.f16825a, bVar7).f86509f, 4);
            m14 = m10;
            fVar = fVar2;
            j10 = -9223372036854775807L;
            m13 = bVar7;
        } else {
            InterfaceC1871v.b bVar9 = s0Var.f7141b;
            j10 = -9223372036854775807L;
            Object obj = bVar9.f16825a;
            M m17 = s0Var.f7140a;
            boolean z27 = m17.p() || m17.g(bVar9.f16825a, bVar7).f86509f;
            long jLongValue2 = (s0Var.f7141b.b() || z27) ? s0Var.f7142c : s0Var.f7157s;
            if (gVar != null) {
                i10 = -1;
                bVar = bVar9;
                j11 = 1;
                M m18 = m10;
                Pair<Object, Long> pairS = S(m18, gVar, true, i16, z25, dVar2, bVar7);
                if (pairS == null) {
                    iA = m18.a(z25);
                    jLongValue = jLongValue2;
                    z21 = true;
                    z19 = false;
                    z20 = false;
                } else {
                    if (gVar.f31847c == C.TIME_UNSET) {
                        iA = m18.g(pairS.first, bVar7).f86506c;
                        jLongValue = jLongValue2;
                        z18 = false;
                    } else {
                        obj = pairS.first;
                        jLongValue = ((Long) pairS.second).longValue();
                        iA = -1;
                        z18 = true;
                    }
                    z19 = s0Var.f7144e == 4;
                    z20 = z18;
                    z21 = false;
                }
                z12 = z21;
                z11 = z19;
                z13 = z20;
                long j19 = jLongValue;
                dVar = dVar2;
                jLongValue2 = j19;
                m12 = m18;
                bVar3 = bVar7;
            } else {
                bVar = bVar9;
                i10 = -1;
                j11 = 1;
                M m19 = m10;
                if (s0Var.f7140a.p()) {
                    iA = m19.a(z25);
                    dVar = dVar2;
                } else if (m19.b(obj) == -1) {
                    int iT = T(dVar2, bVar7, i16, z25, obj, s0Var.f7140a, m19);
                    dVar = dVar2;
                    M m20 = m19;
                    bVar2 = bVar7;
                    if (iT == -1) {
                        iA2 = m20.a(z25);
                        z14 = true;
                    } else {
                        iA2 = iT;
                        z14 = false;
                    }
                    z12 = z14;
                    obj = obj;
                    iA = iA2;
                    jLongValue2 = jLongValue2;
                    z11 = false;
                    m11 = m20;
                    z13 = false;
                    m12 = m11;
                    bVar3 = bVar2;
                } else {
                    dVar = dVar2;
                    if (jLongValue2 == C.TIME_UNSET) {
                        int i17 = m19.g(obj, bVar7).f86506c;
                        obj = obj;
                        iA = i17;
                    } else if (z27 != 0) {
                        s0Var.f7140a.g(bVar.f16825a, bVar7);
                        if (s0Var.f7140a.m(bVar7.f86506c, dVar, 0L).f86545o == s0Var.f7140a.b(bVar.f16825a)) {
                            Pair<Object, Long> pairI = m19.i(dVar, bVar7, m19.g(obj, bVar7).f86506c, jLongValue2 + bVar7.f86508e);
                            obj = pairI.first;
                            jK = ((Long) pairI.second).longValue();
                        } else if (m19.g(obj, bVar7).f86507d != C.TIME_UNSET) {
                            jK = d0.k(jLongValue2, 0L, bVar7.f86507d - 1);
                            obj = obj;
                        } else {
                            obj = obj;
                            jK = jLongValue2;
                        }
                        jLongValue2 = jK;
                        iA = -1;
                        z11 = false;
                        z12 = false;
                        z13 = true;
                        m12 = m19;
                        bVar3 = bVar7;
                    } else {
                        obj = obj;
                        iA = -1;
                        z11 = false;
                        z12 = false;
                        m11 = m19;
                        bVar2 = bVar7;
                        z13 = false;
                        m12 = m11;
                        bVar3 = bVar2;
                    }
                }
                z11 = false;
                z12 = false;
                m11 = m19;
                bVar2 = bVar7;
                z13 = false;
                m12 = m11;
                bVar3 = bVar2;
            }
            if (iA != i10) {
                Pair<Object, Long> pairI2 = m12.i(dVar, bVar3, iA, C.TIME_UNSET);
                obj = pairI2.first;
                jLongValue2 = ((Long) pairI2.second).longValue();
                j12 = -9223372036854775807L;
            } else {
                j12 = jLongValue2;
            }
            InterfaceC1871v.b bVarR = gVar2.r(m12, obj, jLongValue2);
            int i18 = bVarR.f16829e;
            boolean z28 = i18 == i10 || ((i15 = bVar.f16829e) != i10 && i18 >= i15);
            boolean zEquals = bVar.f16825a.equals(obj);
            boolean z29 = zEquals && !bVar.b() && !bVarR.b() && z28;
            M.b bVarG = m12.g(obj, bVar3);
            if (z27 || jLongValue2 != j12 || !bVar.f16825a.equals(bVarR.f16825a)) {
                j13 = j12;
            } else if (bVar.b()) {
                int i19 = bVar.f16826b;
                if (bVarG.h(i19)) {
                    int i20 = bVar.f16827c;
                    j13 = j12;
                    if (bVarG.e(i19, i20) != 4) {
                        z15 = bVarG.e(i19, i20) != 2;
                    }
                } else {
                    j13 = j12;
                    if (bVarR.b() || !bVarG.h(bVarR.f16826b)) {
                    }
                }
                if (z29 || z15) {
                    bVarR = bVar;
                }
                if (!bVarR.b()) {
                    if (!zEquals && bVar.b()) {
                        C7038a.C0917a c0917aA = m12.g(obj, bVar3).f86510g.a(bVar.f16826b);
                        long j20 = c0917aA.f86727j;
                        long j21 = s0Var.f7142c;
                        if (j21 != C.TIME_UNSET) {
                            long j22 = c0917aA.f86718a;
                            if (j22 == Long.MIN_VALUE || j22 + j20 > j21) {
                                i11 = c0917aA.f86719b;
                                i12 = bVar.f16827c;
                                if (i11 <= i12 && c0917aA.f86723f[i12] == 2) {
                                    long j23 = m12.g(obj, bVar3).f86507d;
                                    jMin = j23 != C.TIME_UNSET ? Math.min(j23 - j11, jLongValue2 + j20) : jLongValue2 + j20;
                                    j14 = jMin;
                                }
                            }
                        } else {
                            i11 = c0917aA.f86719b;
                            i12 = bVar.f16827c;
                            if (i11 <= i12) {
                            }
                        }
                    }
                    if (bVarR.equals(s0Var.f7141b) || jMin != s0Var.f7157s) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    if (m12.b(s0Var.f7141b.f16825a) == -1) {
                        i13 = 4;
                    } else {
                        i13 = 3;
                    }
                    if (bVarR.f16825a.equals(s0Var.f7141b.f16825a) || bVarR.f16826b == -1) {
                        i14 = i13;
                    } else {
                        C7038a.C0917a c0917aA2 = m12.g(bVarR.f16825a, bVar3).f86510g.a(bVarR.f16826b);
                        int i21 = bVarR.f16827c;
                        int[] iArr = c0917aA2.f86723f;
                        if (i21 >= iArr.length || iArr[i21] != 2) {
                            i14 = 0;
                        } else {
                            i14 = i13;
                        }
                    }
                    if (z16 || !z10 || s0Var.f7140a.p() || s0Var.f7140a.g(s0Var.f7141b.f16825a, bVar3).f86509f) {
                        z17 = false;
                    } else {
                        z17 = true;
                    }
                    fVar = new f(bVarR, jMin, j14, z11, z12, z13, z16, z17, i14);
                    m14 = m12;
                    m13 = bVar3;
                } else if (bVarR.equals(bVar)) {
                    jLongValue2 = s0Var.f7157s;
                } else {
                    m12.g(bVarR.f16825a, bVar3);
                    if (bVarR.f16827c == bVar3.f(bVarR.f16826b)) {
                        jLongValue2 = bVar3.f86510g.f86702b;
                    } else {
                        jLongValue2 = 0;
                    }
                }
                jMin = jLongValue2;
                j14 = j13;
                if (bVarR.equals(s0Var.f7141b)) {
                    z16 = true;
                } else {
                    z16 = true;
                }
                if (m12.b(s0Var.f7141b.f16825a) == -1) {
                    i13 = 4;
                } else {
                    i13 = 3;
                }
                if (bVarR.f16825a.equals(s0Var.f7141b.f16825a)) {
                    i14 = i13;
                } else {
                    i14 = i13;
                }
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                fVar = new f(bVarR, jMin, j14, z11, z12, z13, z16, z17, i14);
                m14 = m12;
                m13 = bVar3;
            } else {
                j13 = j12;
                if (bVarR.b()) {
                }
                if (z29) {
                    bVarR = bVar;
                } else {
                    bVarR = bVar;
                }
                if (!bVarR.b()) {
                    if (!zEquals) {
                    }
                    if (bVarR.equals(s0Var.f7141b)) {
                        z16 = true;
                    } else {
                        z16 = true;
                    }
                    if (m12.b(s0Var.f7141b.f16825a) == -1) {
                        i13 = 4;
                    } else {
                        i13 = 3;
                    }
                    if (bVarR.f16825a.equals(s0Var.f7141b.f16825a)) {
                        i14 = i13;
                    } else {
                        i14 = i13;
                    }
                    if (z16) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    fVar = new f(bVarR, jMin, j14, z11, z12, z13, z16, z17, i14);
                    m14 = m12;
                    m13 = bVar3;
                } else if (bVarR.equals(bVar)) {
                    jLongValue2 = s0Var.f7157s;
                } else {
                    m12.g(bVarR.f16825a, bVar3);
                    if (bVarR.f16827c == bVar3.f(bVarR.f16826b)) {
                        jLongValue2 = bVar3.f86510g.f86702b;
                    } else {
                        jLongValue2 = 0;
                    }
                }
                jMin = jLongValue2;
                j14 = j13;
                if (bVarR.equals(s0Var.f7141b)) {
                    z16 = true;
                } else {
                    z16 = true;
                }
                if (m12.b(s0Var.f7141b.f16825a) == -1) {
                    i13 = 4;
                } else {
                    i13 = 3;
                }
                if (bVarR.f16825a.equals(s0Var.f7141b.f16825a)) {
                    i14 = i13;
                } else {
                    i14 = i13;
                }
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                fVar = new f(bVarR, jMin, j14, z11, z12, z13, z16, z17, i14);
                m14 = m12;
                m13 = bVar3;
            }
            if (z29) {
                bVarR = bVar;
            } else {
                bVarR = bVar;
            }
            if (!bVarR.b()) {
                if (!zEquals) {
                }
                if (bVarR.equals(s0Var.f7141b)) {
                    z16 = true;
                } else {
                    z16 = true;
                }
                if (m12.b(s0Var.f7141b.f16825a) == -1) {
                    i13 = 4;
                } else {
                    i13 = 3;
                }
                if (bVarR.f16825a.equals(s0Var.f7141b.f16825a)) {
                    i14 = i13;
                } else {
                    i14 = i13;
                }
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                fVar = new f(bVarR, jMin, j14, z11, z12, z13, z16, z17, i14);
                m14 = m12;
                m13 = bVar3;
            } else if (bVarR.equals(bVar)) {
                jLongValue2 = s0Var.f7157s;
            } else {
                m12.g(bVarR.f16825a, bVar3);
                if (bVarR.f16827c == bVar3.f(bVarR.f16826b)) {
                    jLongValue2 = bVar3.f86510g.f86702b;
                } else {
                    jLongValue2 = 0;
                }
            }
            jMin = jLongValue2;
            j14 = j13;
            if (bVarR.equals(s0Var.f7141b)) {
                z16 = true;
            } else {
                z16 = true;
            }
            if (m12.b(s0Var.f7141b.f16825a) == -1) {
                i13 = 4;
            } else {
                i13 = 3;
            }
            if (bVarR.f16825a.equals(s0Var.f7141b.f16825a)) {
                i14 = i13;
            } else {
                i14 = i13;
            }
            if (z16) {
                z17 = false;
            } else {
                z17 = false;
            }
            fVar = new f(bVarR, jMin, j14, z11, z12, z13, z16, z17, i14);
            m14 = m12;
            m13 = bVar3;
        }
        InterfaceC1871v.b bVar10 = fVar.f31836a;
        long jX = fVar.f31837b;
        try {
            if (fVar.f31840e) {
                z23 = true;
                if (this.f31804k0.f7144e != 1) {
                    n0(4);
                }
                O(false, false, false, true);
            } else {
                z23 = true;
            }
            for (x0 x0Var : this.f31784a) {
                x0Var.f7181a.n(m14);
                j jVar = x0Var.f7183c;
                if (jVar != null) {
                    jVar.n(m14);
                }
            }
            try {
                if (fVar.f31842g) {
                    m13 = m14;
                    if (m13.p()) {
                        bVar4 = bVar10;
                    } else {
                        try {
                            for (I3.d0 d0Var2 = this.f31778U.f32000j; d0Var2 != null; d0Var2 = d0Var2.f7030m) {
                                if (d0Var2.f7025g.f7045a.equals(bVar10)) {
                                    d0Var2.f7025g = this.f31778U.i(m13, d0Var2.f7025g);
                                    d0Var2.k();
                                }
                            }
                            boolean z30 = fVar.f31839d;
                            androidx.media3.exoplayer.g gVar3 = this.f31778U;
                            bVar4 = bVar10;
                            try {
                                jX = X(bVar4, jX, gVar3.f32000j != gVar3.f32001k ? z23 : false, z30);
                            } catch (Throwable th2) {
                                th = th2;
                                jX = jX;
                                m16 = m13;
                                m15 = m16;
                                s0 s0Var2 = this.f31804k0;
                                M m21 = s0Var2.f7140a;
                                InterfaceC1871v.b bVar11 = s0Var2.f7141b;
                                if (fVar.f31841f) {
                                    j15 = jX;
                                } else {
                                    j15 = j10;
                                }
                                bVar5 = bVar4;
                                C0(m15, bVar5, m21, bVar11, j15, false);
                                if (fVar.f31842g) {
                                    long j24 = fVar.f31838c;
                                    z22 = fVar.f31843h;
                                    if (z22) {
                                        j16 = jX;
                                    } else {
                                        j16 = this.f31804k0.f7143d;
                                    }
                                    this.f31804k0 = y(bVar5, jX, j24, j16, z22, fVar.f31844i);
                                } else {
                                    long j25 = fVar.f31838c;
                                    z22 = fVar.f31843h;
                                    if (z22) {
                                        j16 = jX;
                                    } else {
                                        j16 = this.f31804k0.f7143d;
                                    }
                                    this.f31804k0 = y(bVar5, jX, j25, j16, z22, fVar.f31844i);
                                }
                                P();
                                R(m15, this.f31804k0.f7140a);
                                this.f31804k0 = this.f31804k0.j(m15);
                                if (!m15.p()) {
                                    this.f31820y0 = null;
                                }
                                u(false);
                                this.f31798h.sendEmptyMessage(2);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            bVar4 = bVar10;
                            m16 = m13;
                            m15 = m16;
                            s0 s0Var3 = this.f31804k0;
                            M m22 = s0Var3.f7140a;
                            InterfaceC1871v.b bVar12 = s0Var3.f7141b;
                            if (fVar.f31841f) {
                                j15 = jX;
                            } else {
                                j15 = j10;
                            }
                            bVar5 = bVar4;
                            C0(m15, bVar5, m22, bVar12, j15, false);
                            if (fVar.f31842g) {
                                long j26 = fVar.f31838c;
                                z22 = fVar.f31843h;
                                if (z22) {
                                    j16 = jX;
                                } else {
                                    j16 = this.f31804k0.f7143d;
                                }
                                this.f31804k0 = y(bVar5, jX, j26, j16, z22, fVar.f31844i);
                            } else {
                                long j27 = fVar.f31838c;
                                z22 = fVar.f31843h;
                                if (z22) {
                                    j16 = jX;
                                } else {
                                    j16 = this.f31804k0.f7143d;
                                }
                                this.f31804k0 = y(bVar5, jX, j27, j16, z22, fVar.f31844i);
                            }
                            P();
                            R(m15, this.f31804k0.f7140a);
                            this.f31804k0 = this.f31804k0.j(m15);
                            if (!m15.p()) {
                                this.f31820y0 = null;
                            }
                            u(false);
                            this.f31798h.sendEmptyMessage(2);
                            throw th;
                        }
                    }
                    s0 s0Var4 = this.f31804k0;
                    M m23 = s0Var4.f7140a;
                    InterfaceC1871v.b bVar13 = s0Var4.f7141b;
                    if (fVar.f31841f) {
                        j17 = jX;
                    } else {
                        j17 = j10;
                    }
                    bVar6 = bVar4;
                    C0(m10, bVar6, m23, bVar13, j17, false);
                    if (fVar.f31842g) {
                        long j28 = fVar.f31838c;
                        z24 = fVar.f31843h;
                        if (z24) {
                            j18 = jX;
                        } else {
                            j18 = this.f31804k0.f7143d;
                        }
                        this.f31804k0 = y(bVar6, jX, j28, j18, z24, fVar.f31844i);
                    } else {
                        long j29 = fVar.f31838c;
                        z24 = fVar.f31843h;
                        if (z24) {
                            j18 = jX;
                        } else {
                            j18 = this.f31804k0.f7143d;
                        }
                        this.f31804k0 = y(bVar6, jX, j29, j18, z24, fVar.f31844i);
                    }
                    P();
                    R(m10, this.f31804k0.f7140a);
                    this.f31804k0 = this.f31804k0.j(m10);
                    if (!m10.p()) {
                        this.f31820y0 = null;
                    }
                    u(false);
                    this.f31798h.sendEmptyMessage(2);
                    return;
                }
                try {
                    I3.d0 d0Var3 = this.f31778U.f32001k;
                    try {
                        try {
                            int iU = this.f31778U.u(m10, this.f31821z0, d0Var3 == null ? 0L : n(d0Var3), (!f() || (d0Var = this.f31778U.l) == null) ? 0L : n(d0Var));
                            if ((iU & 1) != 0) {
                                V(false);
                            } else if ((iU & 2) != 0) {
                                h();
                            }
                            bVar4 = bVar10;
                            s0 s0Var5 = this.f31804k0;
                            M m24 = s0Var5.f7140a;
                            InterfaceC1871v.b bVar14 = s0Var5.f7141b;
                            if (fVar.f31841f) {
                                j17 = jX;
                            } else {
                                j17 = j10;
                            }
                            bVar6 = bVar4;
                            C0(m10, bVar6, m24, bVar14, j17, false);
                            if (fVar.f31842g || fVar.f31838c != this.f31804k0.f7142c) {
                                long j210 = fVar.f31838c;
                                z24 = fVar.f31843h;
                                if (z24) {
                                    j18 = jX;
                                } else {
                                    j18 = this.f31804k0.f7143d;
                                }
                                this.f31804k0 = y(bVar6, jX, j210, j18, z24, fVar.f31844i);
                            }
                            P();
                            R(m10, this.f31804k0.f7140a);
                            this.f31804k0 = this.f31804k0.j(m10);
                            if (!m10.p()) {
                                this.f31820y0 = null;
                            }
                            u(false);
                            this.f31798h.sendEmptyMessage(2);
                            return;
                        } catch (Throwable th4) {
                            th = th4;
                            m13 = m10;
                            bVar4 = bVar10;
                            m16 = m13;
                            m15 = m16;
                            s0 s0Var6 = this.f31804k0;
                            M m25 = s0Var6.f7140a;
                            InterfaceC1871v.b bVar15 = s0Var6.f7141b;
                            if (fVar.f31841f) {
                                j15 = jX;
                            } else {
                                j15 = j10;
                            }
                            bVar5 = bVar4;
                            C0(m15, bVar5, m25, bVar15, j15, false);
                            if (fVar.f31842g) {
                                long j211 = fVar.f31838c;
                                z22 = fVar.f31843h;
                                if (z22) {
                                    j16 = jX;
                                } else {
                                    j16 = this.f31804k0.f7143d;
                                }
                                this.f31804k0 = y(bVar5, jX, j211, j16, z22, fVar.f31844i);
                            } else {
                                long j212 = fVar.f31838c;
                                z22 = fVar.f31843h;
                                if (z22) {
                                    j16 = jX;
                                } else {
                                    j16 = this.f31804k0.f7143d;
                                }
                                this.f31804k0 = y(bVar5, jX, j212, j16, z22, fVar.f31844i);
                            }
                            P();
                            R(m15, this.f31804k0.f7140a);
                            this.f31804k0 = this.f31804k0.j(m15);
                            if (!m15.p()) {
                                this.f31820y0 = null;
                            }
                            u(false);
                            this.f31798h.sendEmptyMessage(2);
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        m13 = m10;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    m13 = m14;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            th = th8;
            m15 = m14;
            bVar4 = bVar10;
        }
        s0 s0Var7 = this.f31804k0;
        M m26 = s0Var7.f7140a;
        InterfaceC1871v.b bVar16 = s0Var7.f7141b;
        if (fVar.f31841f) {
            j15 = jX;
        } else {
            j15 = j10;
        }
        bVar5 = bVar4;
        C0(m15, bVar5, m26, bVar16, j15, false);
        if (fVar.f31842g || fVar.f31838c != this.f31804k0.f7142c) {
            long j213 = fVar.f31838c;
            z22 = fVar.f31843h;
            if (z22) {
                j16 = jX;
            } else {
                j16 = this.f31804k0.f7143d;
            }
            this.f31804k0 = y(bVar5, jX, j213, j16, z22, fVar.f31844i);
        }
        P();
        R(m15, this.f31804k0.f7140a);
        this.f31804k0 = this.f31804k0.j(m15);
        if (!m15.p()) {
            this.f31820y0 = null;
        }
        u(false);
        this.f31798h.sendEmptyMessage(2);
        throw th;
    }

    public final void v0() throws C1290k {
        C1287h c1287h = this.f31774L;
        c1287h.f7082f = false;
        B0 b10 = c1287h.f7077a;
        if (b10.f6971b) {
            b10.a(b10.getPositionUs());
            b10.f6971b = false;
        }
        for (x0 x0Var : this.f31784a) {
            j jVar = x0Var.f7181a;
            if (x0.g(jVar) && jVar.getState() == 2) {
                jVar.stop();
            }
            j jVar2 = x0Var.f7183c;
            if (jVar2 != null && jVar2.getState() != 0 && jVar2.getState() == 2) {
                jVar2.stop();
            }
        }
    }

    public final void w(InterfaceC1870u interfaceC1870u) throws C1290k {
        I3.d0 d0Var;
        d dVar;
        androidx.media3.exoplayer.g gVar = this.f31778U;
        I3.d0 d0Var2 = gVar.f32002m;
        int i10 = 0;
        boolean z10 = d0Var2 != null && d0Var2.f7019a == interfaceC1870u;
        C1287h c1287h = this.f31774L;
        if (!z10) {
            while (true) {
                if (i10 >= gVar.f32007r.size()) {
                    d0Var = null;
                    break;
                }
                d0Var = (I3.d0) gVar.f32007r.get(i10);
                if (d0Var.f7019a == interfaceC1870u) {
                    break;
                } else {
                    i10++;
                }
            }
            if (d0Var != null) {
                m.y(!d0Var.f7023e);
                float f10 = c1287h.getPlaybackParameters().f86454a;
                s0 s0Var = this.f31804k0;
                d0Var.f(f10, s0Var.f7140a, s0Var.l);
                I3.d0 d0Var3 = gVar.f32003n;
                if (d0Var3 == null || d0Var3.f7019a != interfaceC1870u) {
                    return;
                }
                D();
                return;
            }
            return;
        }
        d0Var2.getClass();
        if (!d0Var2.f7023e) {
            float f11 = c1287h.getPlaybackParameters().f86454a;
            s0 s0Var2 = this.f31804k0;
            d0Var2.f(f11, s0Var2.f7140a, s0Var2.l);
        }
        x0(d0Var2.f7025g.f7045a, d0Var2.f7031n, d0Var2.f7032o);
        if (d0Var2 == gVar.f32000j) {
            Q(d0Var2.f7025g.f7046b, true);
            l(new boolean[this.f31784a.length], gVar.f32001k.e());
            d0Var2.f7026h = true;
            s0 s0Var3 = this.f31804k0;
            InterfaceC1871v.b bVar = s0Var3.f7141b;
            e0 e0Var = d0Var2.f7025g;
            long j10 = s0Var3.f7142c;
            long j11 = e0Var.f7046b;
            dVar = this;
            dVar.f31804k0 = y(bVar, j11, j10, j11, false, 5);
        } else {
            dVar = this;
        }
        dVar.C();
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [R3.K, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [R3.u, java.lang.Object] */
    public final void w0() {
        I3.d0 d0Var = this.f31778U.f32002m;
        boolean z10 = this.f31811r0 || (d0Var != null && d0Var.f7019a.isLoading());
        s0 s0Var = this.f31804k0;
        if (z10 != s0Var.f7146g) {
            this.f31804k0 = s0Var.b(z10);
            if (z10 || d0Var == null) {
                return;
            }
            d0Var.f7019a.h();
        }
    }

    public final void x(E e10, float f10, boolean z10, boolean z11) throws C1290k {
        int i10;
        if (z10) {
            if (z11) {
                this.f31805l0.a(1);
            }
            this.f31804k0 = this.f31804k0.g(e10);
        }
        float f11 = e10.f86454a;
        I3.d0 d0Var = this.f31778U.f32000j;
        while (true) {
            i10 = 0;
            if (d0Var == null) {
                break;
            }
            q[] qVarArr = d0Var.f7032o.f22053c;
            int length = qVarArr.length;
            while (i10 < length) {
                q qVar = qVarArr[i10];
                if (qVar != null) {
                    qVar.onPlaybackSpeed(f11);
                }
                i10++;
            }
            d0Var = d0Var.f7030m;
        }
        x0[] x0VarArr = this.f31784a;
        int length2 = x0VarArr.length;
        while (i10 < length2) {
            x0 x0Var = x0VarArr[i10];
            j jVar = x0Var.f7181a;
            float f12 = e10.f86454a;
            jVar.l(f10, f12);
            j jVar2 = x0Var.f7183c;
            if (jVar2 != null) {
                jVar2.l(f10, f12);
            }
            i10++;
        }
    }

    public final void x0(InterfaceC1871v.b bVar, T t9, w wVar) {
        long j10;
        long j11;
        androidx.media3.exoplayer.g gVar = this.f31778U;
        I3.d0 d0Var = gVar.f32002m;
        d0Var.getClass();
        if (d0Var == gVar.f32000j) {
            j10 = this.f31821z0;
            j11 = d0Var.f7033p;
        } else {
            j10 = this.f31821z0 - d0Var.f7033p;
            j11 = d0Var.f7025g.f7046b;
        }
        long j12 = j10 - j11;
        long jP = p(d0Var.d());
        long j13 = s0(this.f31804k0.f7140a, d0Var.f7025g.f7045a) ? this.f31780W.f7071h : C.TIME_UNSET;
        M m10 = this.f31804k0.f7140a;
        float f10 = this.f31774L.getPlaybackParameters().f86454a;
        boolean z10 = this.f31804k0.l;
        this.f31794f.h(new androidx.media3.exoplayer.e.a(this.f31782Y, m10, bVar, j12, jP, f10, this.f31809p0, j13), wVar.f22053c);
    }

    public final s0 y(InterfaceC1871v.b bVar, long j10, long j11, long j12, boolean z10, int i10) {
        l0 l0VarG;
        boolean z11;
        int i11;
        this.f31766C0 = (!this.f31766C0 && j10 == this.f31804k0.f7157s && bVar.equals(this.f31804k0.f7141b)) ? false : true;
        P();
        s0 s0Var = this.f31804k0;
        T t9 = s0Var.f7147h;
        w wVar = s0Var.f7148i;
        List<z> list = s0Var.f7149j;
        if (this.f31779V.f32018k) {
            I3.d0 d0Var = this.f31778U.f32000j;
            t9 = d0Var == null ? T.f16694d : d0Var.f7031n;
            wVar = d0Var == null ? this.f31792e : d0Var.f7032o;
            q[] qVarArr = wVar.f22053c;
            Uf.E.a aVar = new Uf.E.a();
            boolean z12 = false;
            for (q qVar : qVarArr) {
                if (qVar != null) {
                    z zVar = qVar.getFormat(0).l;
                    if (zVar == null) {
                        aVar.c(new z(new z.a[0]));
                    } else {
                        aVar.c(zVar);
                        z12 = true;
                    }
                }
            }
            int i12 = 1;
            if (z12) {
                l0VarG = aVar.g();
            } else {
                Uf.E.b bVar2 = Uf.E.f22670b;
                l0VarG = l0.f22820e;
            }
            list = l0VarG;
            if (d0Var != null) {
                e0 e0Var = d0Var.f7025g;
                if (e0Var.f7048d != j11) {
                    d0Var.f7025g = e0Var.a(j11);
                }
            }
            androidx.media3.exoplayer.g gVar = this.f31778U;
            I3.d0 d0Var2 = gVar.f32000j;
            if (d0Var2 == gVar.f32001k && d0Var2 != null) {
                w wVar2 = d0Var2.f7032o;
                int i13 = 0;
                int i14 = 0;
                while (true) {
                    x0[] x0VarArr = this.f31784a;
                    if (i13 >= x0VarArr.length) {
                        z11 = true;
                        break;
                    }
                    if (wVar2.b(i13)) {
                        i11 = i12;
                        if (x0VarArr[i13].f7181a.getTrackType() != i11) {
                            z11 = false;
                            break;
                        }
                        if (wVar2.f22052b[i13].f7177a != 0) {
                            i14 = i11;
                        }
                    } else {
                        i11 = i12;
                    }
                    i13 += i11;
                    i12 = i11;
                }
                boolean z13 = i14 != 0 && z11;
                if (z13 != this.f31816w0) {
                    this.f31816w0 = z13;
                    if (!z13 && this.f31804k0.f7154p) {
                        this.f31798h.sendEmptyMessage(2);
                    }
                }
            }
        } else if (!bVar.equals(s0Var.f7141b)) {
            t9 = T.f16694d;
            wVar = this.f31792e;
            list = l0.f22820e;
        }
        w wVar3 = wVar;
        List<z> list2 = list;
        T t10 = t9;
        if (z10) {
            e eVar = this.f31805l0;
            if (!eVar.f31834d || eVar.f31835e == 5) {
                eVar.f31831a = true;
                eVar.f31834d = true;
                eVar.f31835e = i10;
            } else {
                m.n(i10 == 5);
            }
        }
        s0 s0Var2 = this.f31804k0;
        return s0Var2.d(bVar, j10, j11, j12, p(s0Var2.f7155q), t10, wVar3, list2);
    }

    public final void y0(int i10, int i11, List<C7059w> list) throws Throwable {
        this.f31805l0.a(1);
        h hVar = this.f31779V;
        hVar.getClass();
        ArrayList arrayList = hVar.f32009b;
        m.n(i10 >= 0 && i10 <= i11 && i11 <= arrayList.size());
        m.n(list.size() == i11 - i10);
        for (int i12 = i10; i12 < i11; i12++) {
            ((h.c) arrayList.get(i12)).f32024a.i(list.get(i12 - i10));
        }
        v(hVar.b(), false);
    }

    /* JADX WARN: Code duplicated, block: B:150:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:152:0x02af  */
    /* JADX WARN: Code duplicated, block: B:205:0x039b  */
    /* JADX WARN: Code duplicated, block: B:207:0x039f  */
    /* JADX WARN: Code duplicated, block: B:209:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:211:0x03be A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:215:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:218:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:232:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:325:0x053d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0175  */
    /* JADX WARN: Type inference failed for: r2v65, types: [R3.u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9, types: [R3.u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v53, types: [R3.u, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void z0() throws C1290k {
        I3.d0 d0Var;
        long j10;
        androidx.media3.exoplayer.g gVar;
        I3.d0 d0Var2;
        I3.d0 d0Var3;
        boolean z10;
        x0[] x0VarArr;
        boolean z11;
        I3.d0 d0Var4;
        I3.d0 d0Var5;
        I3.d0 d0Var6;
        w wVar;
        w wVar2;
        int length;
        int i10;
        x0 x0Var;
        boolean zB;
        j jVar;
        int i11;
        int i12;
        boolean z12;
        int i13;
        androidx.media3.exoplayer.g gVar2;
        I3.d0 d0Var7;
        I3.d0 d0Var8;
        boolean z13;
        long j11;
        w wVar3;
        int i14;
        int i15;
        if (this.f31804k0.f7140a.p() || !this.f31779V.f32018k) {
            return;
        }
        this.f31778U.n(this.f31821z0);
        androidx.media3.exoplayer.g gVar3 = this.f31778U;
        I3.d0 d0Var9 = gVar3.f32002m;
        if (d0Var9 == null || (!d0Var9.f7025g.f7055k && d0Var9.g() && gVar3.f32002m.f7025g.f7050f != C.TIME_UNSET && gVar3.f32004o < 100)) {
            androidx.media3.exoplayer.g gVar4 = this.f31778U;
            long j12 = this.f31821z0;
            s0 s0Var = this.f31804k0;
            I3.d0 d0Var10 = gVar4.f32002m;
            e0 e0VarE = d0Var10 == null ? gVar4.e(s0Var.f7140a, s0Var.f7141b, s0Var.f7142c, s0Var.f7157s, C.TIME_UNSET) : gVar4.d(s0Var.f7140a, d0Var10, j12);
            if (e0VarE != null) {
                androidx.media3.exoplayer.g gVar5 = this.f31778U;
                I3.d0 d0Var11 = gVar5.f32002m;
                long j13 = d0Var11 == null ? 1000000000000L : (d0Var11.f7033p + d0Var11.f7025g.f7050f) - e0VarE.f7046b;
                int i16 = 0;
                while (true) {
                    if (i16 >= gVar5.f32007r.size()) {
                        d0Var = null;
                        break;
                    }
                    e0 e0Var = ((I3.d0) gVar5.f32007r.get(i16)).f7025g;
                    long j14 = e0Var.f7050f;
                    if ((j14 == C.TIME_UNSET || j14 == e0VarE.f7050f) && e0Var.f7046b == e0VarE.f7046b && e0Var.f7045a.equals(e0VarE.f7045a)) {
                        d0Var = (I3.d0) gVar5.f32007r.remove(i16);
                        break;
                    }
                    i16++;
                }
                if (d0Var == null) {
                    d dVar = (d) gVar5.f31995e.f7005b;
                    androidx.media3.exoplayer.b.a aVarF = dVar.f31794f.f(dVar.f31782Y);
                    dVar.f31769F0.getClass();
                    d0Var = new I3.d0(dVar.f31786b, j13, dVar.f31790d, aVarF, dVar.f31779V, e0VarE, dVar.f31792e);
                } else {
                    d0Var.f7025g = e0VarE;
                    d0Var.f7033p = j13;
                }
                I3.d0 d0Var12 = gVar5.f32002m;
                if (d0Var12 == null) {
                    gVar5.f32000j = d0Var;
                    gVar5.f32001k = d0Var;
                    gVar5.l = d0Var;
                } else if (d0Var != d0Var12.f7030m) {
                    d0Var12.b();
                    d0Var12.f7030m = d0Var;
                    d0Var12.c();
                }
                gVar5.f32005p = null;
                gVar5.f32002m = d0Var;
                gVar5.f32004o++;
                gVar5.m();
                if (!d0Var.f7022d) {
                    long j15 = e0VarE.f7046b;
                    d0Var.f7022d = true;
                    d0Var.f7019a.d(this, j15);
                } else if (d0Var.f7023e) {
                    this.f31798h.obtainMessage(8, d0Var.f7019a).b();
                }
                if (this.f31778U.f32000j == d0Var) {
                    Q(e0VarE.f7046b, true);
                }
                u(false);
            }
        }
        if (this.f31811r0) {
            this.f31811r0 = z(this.f31778U.f32002m);
            w0();
        } else {
            C();
        }
        long j16 = 10000000;
        if (this.f31808o0 || !this.f31787b0 || this.f31772H0 || f() || (d0Var7 = (gVar2 = this.f31778U).l) == null || d0Var7 != gVar2.f32001k || (d0Var8 = d0Var7.f7030m) == null || !(z13 = d0Var8.f7023e)) {
            j10 = 10000000;
        } else {
            m.y(z13);
            if (((long) ((d0Var8.e() - this.f31821z0) / this.f31774L.getPlaybackParameters().f86454a)) > 10000000) {
                j10 = 10000000;
            } else {
                I3.d0 d0Var13 = gVar2.l;
                d0Var13.getClass();
                gVar2.l = d0Var13.f7030m;
                gVar2.m();
                gVar2.l.getClass();
                I3.d0 d0Var14 = gVar2.l;
                if (d0Var14 == null) {
                    j10 = 10000000;
                } else {
                    w wVar4 = d0Var14.f7032o;
                    int i17 = 0;
                    while (true) {
                        x0[] x0VarArr2 = this.f31784a;
                        if (i17 >= x0VarArr2.length) {
                            break;
                        }
                        if (wVar4.b(i17)) {
                            x0 x0Var2 = x0VarArr2[i17];
                            j11 = j16;
                            if (x0Var2.f7183c != null && !x0Var2.e()) {
                                x0 x0Var3 = x0VarArr2[i17];
                                m.y(!x0Var3.e());
                                if (x0.g(x0Var3.f7181a)) {
                                    i15 = 3;
                                } else {
                                    j jVar2 = x0Var3.f7183c;
                                    i15 = (jVar2 == null || jVar2.getState() == 0) ? 2 : 4;
                                }
                                x0Var3.f7184d = i15;
                                w wVar5 = wVar4;
                                i14 = i17;
                                wVar3 = wVar5;
                                k(d0Var14, i14, false, d0Var14.e());
                            }
                            i17 = i14 + 1;
                            wVar4 = wVar3;
                            j16 = j11;
                        } else {
                            j11 = j16;
                        }
                        wVar3 = wVar4;
                        i14 = i17;
                        i17 = i14 + 1;
                        wVar4 = wVar3;
                        j16 = j11;
                    }
                    j10 = j16;
                    if (f()) {
                        this.f31770G0 = d0Var14.f7019a.readDiscontinuity();
                        if (!d0Var14.g()) {
                            gVar2.p(d0Var14);
                            u(false);
                            C();
                        }
                    }
                }
            }
        }
        androidx.media3.exoplayer.g gVar6 = this.f31778U;
        I3.d0 d0Var15 = gVar6.f32001k;
        if (d0Var15 != null) {
            I3.d0 d0Var16 = d0Var15.f7030m;
            x0[] x0VarArr3 = this.f31784a;
            if (d0Var16 == null || this.f31808o0) {
                if (d0Var15.f7025g.f7055k || this.f31808o0) {
                    for (x0 x0Var4 : x0VarArr3) {
                        if (x0Var4.c(d0Var15) != null) {
                            j jVarC = x0Var4.c(d0Var15);
                            jVarC.getClass();
                            if (jVarC.hasReadStreamToEnd()) {
                                long j17 = d0Var15.f7025g.f7050f;
                                long j18 = (j17 == C.TIME_UNSET || j17 == Long.MIN_VALUE) ? -9223372036854775807L : d0Var15.f7033p + j17;
                                j jVarC2 = x0Var4.c(d0Var15);
                                jVarC2.getClass();
                                x0.k(jVarC2, j18);
                            }
                        }
                    }
                }
            } else if (d0Var15.f7023e) {
                int i18 = 0;
                while (true) {
                    if (i18 >= x0VarArr3.length) {
                        if (!f() || gVar6.l != gVar6.f32001k) {
                            I3.d0 d0Var17 = d0Var15.f7030m;
                            if (!d0Var17.f7023e && this.f31821z0 < d0Var17.e()) {
                                break;
                            }
                            I3.d0 d0Var18 = d0Var15.f7030m;
                            boolean z14 = d0Var18.f7023e;
                            if (!z14) {
                                w wVar6 = d0Var15.f7032o;
                                d0Var4 = gVar6.l;
                                d0Var5 = gVar6.f32001k;
                                if (d0Var4 == d0Var5) {
                                    d0Var5.getClass();
                                    gVar6.l = d0Var5.f7030m;
                                }
                                I3.d0 d0Var19 = gVar6.f32001k;
                                d0Var19.getClass();
                                gVar6.f32001k = d0Var19.f7030m;
                                gVar6.m();
                                d0Var6 = gVar6.f32001k;
                                d0Var6.getClass();
                                wVar = d0Var6.f7032o;
                                M m10 = this.f31804k0.f7140a;
                                wVar2 = wVar6;
                                C0(m10, d0Var6.f7025g.f7045a, m10, d0Var15.f7025g.f7045a, C.TIME_UNSET, false);
                                if (d0Var6.f7023e) {
                                    length = x0VarArr3.length;
                                    i10 = 0;
                                    while (i10 < length) {
                                        x0Var = x0VarArr3[i10];
                                        long jE = d0Var6.e();
                                        int i19 = x0Var.f7182b;
                                        w wVar7 = wVar2;
                                        zB = wVar7.b(i19);
                                        boolean zB2 = wVar.b(i19);
                                        j jVar3 = x0Var.f7181a;
                                        jVar = x0Var.f7183c;
                                        if (jVar != null) {
                                            i12 = x0Var.f7184d;
                                            i11 = length;
                                            if (i12 != 3) {
                                            }
                                            if (!zB) {
                                            }
                                            i10++;
                                            wVar2 = wVar7;
                                            length = i11;
                                        } else {
                                            i11 = length;
                                        }
                                        jVar = jVar3;
                                        if (!zB) {
                                        }
                                        i10++;
                                        wVar2 = wVar7;
                                        length = i11;
                                    }
                                    break;
                                    break;
                                }
                                length = x0VarArr3.length;
                                i10 = 0;
                                while (i10 < length) {
                                    x0Var = x0VarArr3[i10];
                                    long jE2 = d0Var6.e();
                                    int i110 = x0Var.f7182b;
                                    w wVar8 = wVar2;
                                    zB = wVar8.b(i110);
                                    boolean zB3 = wVar.b(i110);
                                    j jVar4 = x0Var.f7181a;
                                    jVar = x0Var.f7183c;
                                    if (jVar != null) {
                                        i12 = x0Var.f7184d;
                                        i11 = length;
                                        if (i12 != 3) {
                                        }
                                        if (!zB) {
                                        }
                                        i10++;
                                        wVar2 = wVar8;
                                        length = i11;
                                    } else {
                                        i11 = length;
                                    }
                                    jVar = jVar4;
                                    if (!zB) {
                                    }
                                    i10++;
                                    wVar2 = wVar8;
                                    length = i11;
                                }
                                break;
                                break;
                            }
                            m.y(z14);
                            if (((long) ((d0Var18.e() - this.f31821z0) / this.f31774L.getPlaybackParameters().f86454a)) > j10) {
                                break;
                            }
                            w wVar9 = d0Var15.f7032o;
                            d0Var4 = gVar6.l;
                            d0Var5 = gVar6.f32001k;
                            if (d0Var4 == d0Var5) {
                                d0Var5.getClass();
                                gVar6.l = d0Var5.f7030m;
                            }
                            I3.d0 d0Var110 = gVar6.f32001k;
                            d0Var110.getClass();
                            gVar6.f32001k = d0Var110.f7030m;
                            gVar6.m();
                            d0Var6 = gVar6.f32001k;
                            d0Var6.getClass();
                            wVar = d0Var6.f7032o;
                            M m11 = this.f31804k0.f7140a;
                            wVar2 = wVar9;
                            C0(m11, d0Var6.f7025g.f7045a, m11, d0Var15.f7025g.f7045a, C.TIME_UNSET, false);
                            if (d0Var6.f7023e && (((z12 = this.f31787b0) && this.f31770G0 != C.TIME_UNSET) || d0Var6.f7019a.readDiscontinuity() != C.TIME_UNSET)) {
                                this.f31770G0 = C.TIME_UNSET;
                                boolean z15 = z12 && !this.f31772H0;
                                if (z15) {
                                    for (int i20 = 0; i20 < x0VarArr3.length; i20++) {
                                        if (wVar.b(i20) && x0VarArr3[i20].f7181a.getTrackType() != -2) {
                                            q[] qVarArr = wVar.f22053c;
                                            if (!p509z3.A.a(qVarArr[i20].getSelectedFormat().f86915o, qVarArr[i20].getSelectedFormat().f86912k) && !x0VarArr3[i20].e()) {
                                                z15 = false;
                                                break;
                                            }
                                        }
                                    }
                                }
                                if (!z15) {
                                    long jE3 = d0Var6.e();
                                    for (x0 x0Var5 : x0VarArr3) {
                                        j jVar5 = x0Var5.f7181a;
                                        if (x0.g(jVar5) && (i13 = x0Var5.f7184d) != 4 && i13 != 2) {
                                            x0.k(jVar5, jE3);
                                        }
                                        j jVar6 = x0Var5.f7183c;
                                        if (jVar6 != null) {
                                            if ((jVar6.getState() != 0) && x0Var5.f7184d != 3) {
                                                x0.k(jVar6, jE3);
                                            }
                                        }
                                    }
                                    if (!d0Var6.g()) {
                                        gVar6.p(d0Var6);
                                        u(false);
                                        C();
                                        break;
                                    }
                                    break;
                                }
                                length = x0VarArr3.length;
                                i10 = 0;
                                while (i10 < length) {
                                    x0Var = x0VarArr3[i10];
                                    long jE4 = d0Var6.e();
                                    int i111 = x0Var.f7182b;
                                    w wVar10 = wVar2;
                                    zB = wVar10.b(i111);
                                    boolean zB4 = wVar.b(i111);
                                    j jVar7 = x0Var.f7181a;
                                    jVar = x0Var.f7183c;
                                    if (jVar != null) {
                                        i12 = x0Var.f7184d;
                                        i11 = length;
                                        if (i12 != 3) {
                                        }
                                        if (!zB) {
                                        }
                                        i10++;
                                        wVar2 = wVar10;
                                        length = i11;
                                    } else {
                                        i11 = length;
                                    }
                                    jVar = jVar7;
                                    if (!zB) {
                                    }
                                    i10++;
                                    wVar2 = wVar10;
                                    length = i11;
                                }
                                break;
                                break;
                            }
                            length = x0VarArr3.length;
                            i10 = 0;
                            while (i10 < length) {
                                x0Var = x0VarArr3[i10];
                                long jE5 = d0Var6.e();
                                int i112 = x0Var.f7182b;
                                w wVar11 = wVar2;
                                zB = wVar11.b(i112);
                                boolean zB5 = wVar.b(i112);
                                j jVar8 = x0Var.f7181a;
                                jVar = x0Var.f7183c;
                                if (jVar != null) {
                                    i12 = x0Var.f7184d;
                                    i11 = length;
                                    if (i12 != 3 || (i12 == 0 && x0.g(jVar8))) {
                                    }
                                    if (!zB && !jVar.isCurrentStreamFinal()) {
                                        boolean z16 = jVar8.getTrackType() == -2;
                                        w0 w0Var = wVar11.f22052b[i112];
                                        w0 w0Var2 = wVar.f22052b[i112];
                                        if (!zB5 || !Objects.equals(w0Var2, w0Var) || z16 || x0Var.e()) {
                                            x0.k(jVar, jE5);
                                        }
                                    }
                                    i10++;
                                    wVar2 = wVar11;
                                    length = i11;
                                } else {
                                    i11 = length;
                                }
                                jVar = jVar8;
                                if (!zB) {
                                }
                                i10++;
                                wVar2 = wVar11;
                                length = i11;
                            }
                            break;
                        }
                        break;
                    }
                    x0 x0Var6 = x0VarArr3[i18];
                    if (!x0Var6.d(d0Var15, x0Var6.f7181a) || !x0Var6.d(d0Var15, x0Var6.f7183c)) {
                        break;
                    } else {
                        i18++;
                    }
                }
            }
        }
        androidx.media3.exoplayer.g gVar7 = this.f31778U;
        I3.d0 d0Var20 = gVar7.f32001k;
        if (d0Var20 != null && gVar7.f32000j != d0Var20 && !d0Var20.f7026h) {
            w wVar12 = d0Var20.f7032o;
            int i21 = 0;
            boolean z17 = true;
            while (true) {
                x0VarArr = this.f31784a;
                if (i21 >= x0VarArr.length) {
                    break;
                }
                int iB = x0VarArr[i21].b();
                x0 x0Var7 = x0VarArr[i21];
                j jVar9 = x0Var7.f7181a;
                C1287h c1287h = this.f31774L;
                int i22 = x0Var7.i(jVar9, d0Var20, wVar12, c1287h);
                int i23 = x0Var7.i(x0Var7.f7183c, d0Var20, wVar12, c1287h);
                if (i22 == 1) {
                    i22 = i23;
                }
                if ((i22 & 2) != 0 && (z11 = this.f31816w0) && z11) {
                    this.f31816w0 = false;
                    if (this.f31804k0.f7154p) {
                        this.f31798h.sendEmptyMessage(2);
                    }
                }
                this.f31818x0 -= iB - x0VarArr[i21].b();
                z17 &= (i22 & 1) != 0;
                i21++;
            }
            if (z17) {
                for (int i24 = 0; i24 < x0VarArr.length; i24++) {
                    if (wVar12.b(i24)) {
                        if (!(x0VarArr[i24].c(d0Var20) != null)) {
                            k(d0Var20, i24, false, d0Var20.e());
                        }
                    }
                }
            }
            if (z17) {
                gVar7.f32001k.f7026h = true;
            }
        }
        boolean z18 = false;
        while (r0() && !this.f31808o0 && (d0Var2 = (gVar = this.f31778U).f32000j) != null && (d0Var3 = d0Var2.f7030m) != null && this.f31821z0 >= d0Var3.e() && d0Var3.f7026h) {
            if (z18) {
                E();
            }
            this.f31772H0 = false;
            I3.d0 d0VarA = gVar.a();
            d0VarA.getClass();
            if (this.f31804k0.f7141b.f16825a.equals(d0VarA.f7025g.f7045a.f16825a)) {
                InterfaceC1871v.b bVar = this.f31804k0.f7141b;
                if (bVar.f16826b == -1) {
                    InterfaceC1871v.b bVar2 = d0VarA.f7025g.f7045a;
                    if (bVar2.f16826b != -1 || bVar.f16829e == bVar2.f16829e) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            e0 e0Var2 = d0VarA.f7025g;
            boolean z19 = z10;
            InterfaceC1871v.b bVar3 = e0Var2.f7045a;
            long j19 = e0Var2.f7046b;
            this.f31804k0 = y(bVar3, j19, e0Var2.f7048d, j19, !z19, 0);
            P();
            B0();
            boolean zF = f();
            x0[] x0VarArr4 = this.f31784a;
            if (zF && d0VarA == gVar.l) {
                for (x0 x0Var8 : x0VarArr4) {
                    int i25 = x0Var8.f7184d;
                    if (i25 == 3 || i25 == 4) {
                        boolean z20 = i25 == 4;
                        j jVar10 = x0Var8.f7181a;
                        j jVar11 = x0Var8.f7183c;
                        if (z20) {
                            jVar11.getClass();
                            jVar11.handleMessage(17, jVar10);
                        } else {
                            jVar11.getClass();
                            jVar10.handleMessage(17, jVar11);
                        }
                        x0Var8.f7184d = x0Var8.f7184d == 4 ? 0 : 1;
                    } else if (i25 == 2) {
                        x0Var8.f7184d = 0;
                    }
                }
            }
            if (this.f31804k0.f7144e == 3) {
                t0();
            }
            w wVar13 = gVar.f32000j.f7032o;
            for (int i26 = 0; i26 < x0VarArr4.length; i26++) {
                if (wVar13.b(i26)) {
                    x0 x0Var9 = x0VarArr4[i26];
                    j jVar12 = x0Var9.f7181a;
                    if (x0.g(jVar12)) {
                        jVar12.d();
                    } else {
                        j jVar13 = x0Var9.f7183c;
                        if (jVar13 != null) {
                            if (jVar13.getState() != 0) {
                                jVar13.d();
                            }
                        }
                    }
                }
            }
            z18 = true;
        }
        this.f31769F0.getClass();
    }
}
