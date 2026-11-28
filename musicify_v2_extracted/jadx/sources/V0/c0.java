package V0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c0 implements M {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public long f23219H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public f0 f23220L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f23221M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f23222Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public long f23223T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public O1.c f23224U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public O1.n f23225V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public b0 f23226W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f23227X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public U f23228Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f23230b = 1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f23231c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f23232d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f23233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f23234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f23235g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f23236h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f23237j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f23238k;
    public float l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f23239x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f23240y;

    public c0() {
        long j10 = N.f23197a;
        this.f23236h = j10;
        this.f23237j = j10;
        this.f23240y = 8.0f;
        this.f23219H = l0.f23288b;
        this.f23220L = a0.f23213a;
        this.f23222Q = 0;
        this.f23223T = 9205357640488583168L;
        this.f23224U = p133g1.c.b();
        this.f23225V = O1.n.Ltr;
        this.f23227X = 3;
    }

    @Override // V0.M
    public final void B1(f0 f0Var) {
        if (kotlin.jvm.internal.l.c(this.f23220L, f0Var)) {
            return;
        }
        this.f23229a |= com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        this.f23220L = f0Var;
    }

    @Override // V0.M
    public final void F(float f10) {
        if (this.f23234f == f10) {
            return;
        }
        this.f23229a |= 16;
        this.f23234f = f10;
    }

    @Override // V0.M
    public final void K0(float f10) {
        if (this.f23240y == f10) {
            return;
        }
        this.f23229a |= com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        this.f23240y = f10;
    }

    @Override // V0.M
    public final void L(b0 b0Var) {
        if (kotlin.jvm.internal.l.c(this.f23226W, b0Var)) {
            return;
        }
        this.f23229a |= 131072;
        this.f23226W = b0Var;
    }

    @Override // V0.M
    public final void L0(float f10) {
        if (this.f23238k == f10) {
            return;
        }
        this.f23229a |= 256;
        this.f23238k = f10;
    }

    @Override // V0.M
    public final void L1(float f10) {
        if (this.f23233e == f10) {
            return;
        }
        this.f23229a |= 8;
        this.f23233e = f10;
    }

    @Override // V0.M
    public final void N0(float f10) {
        if (this.l == f10) {
            return;
        }
        this.f23229a |= 512;
        this.l = f10;
    }

    @Override // V0.M
    public final void P(int i10) {
        if (this.f23222Q == i10) {
            return;
        }
        this.f23229a |= 32768;
        this.f23222Q = i10;
    }

    @Override // V0.M
    public final void Q0(float f10) {
        if (this.f23235g == f10) {
            return;
        }
        this.f23229a |= 32;
        this.f23235g = f10;
    }

    @Override // V0.M
    public final void a1(float f10) {
        if (this.f23239x == f10) {
            return;
        }
        this.f23229a |= 1024;
        this.f23239x = f10;
    }

    public final void b() {
        r0(1.0f);
        f1(1.0f);
        r(1.0f);
        L1(0.0f);
        F(0.0f);
        Q0(0.0f);
        long j10 = N.f23197a;
        o0(j10);
        z0(j10);
        L0(0.0f);
        N0(0.0f);
        a1(0.0f);
        K0(8.0f);
        y0(l0.f23288b);
        B1(a0.f23213a);
        v0(false);
        L(null);
        e(3);
        P(0);
        this.f23223T = 9205357640488583168L;
        this.f23228Y = null;
        this.f23229a = 0;
    }

    @Override // V0.M
    public final long c() {
        return this.f23223T;
    }

    @Override // V0.M
    public final void e(int i10) {
        if (this.f23227X == i10) {
            return;
        }
        this.f23229a |= 524288;
        this.f23227X = i10;
    }

    @Override // V0.M
    public final void f1(float f10) {
        if (this.f23231c == f10) {
            return;
        }
        this.f23229a |= 2;
        this.f23231c = f10;
    }

    @Override // O1.c
    public final float getDensity() {
        return this.f23224U.getDensity();
    }

    @Override // V0.M
    public final void o0(long j10) {
        if (C2558y.c(this.f23236h, j10)) {
            return;
        }
        this.f23229a |= 64;
        this.f23236h = j10;
    }

    @Override // V0.M
    public final void r(float f10) {
        if (this.f23232d == f10) {
            return;
        }
        this.f23229a |= 4;
        this.f23232d = f10;
    }

    @Override // V0.M
    public final void r0(float f10) {
        if (this.f23230b == f10) {
            return;
        }
        this.f23229a |= 1;
        this.f23230b = f10;
    }

    @Override // V0.M
    public final void v0(boolean z10) {
        if (this.f23221M != z10) {
            this.f23229a |= com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            this.f23221M = z10;
        }
    }

    @Override // V0.M
    public final void y0(long j10) {
        if (l0.a(this.f23219H, j10)) {
            return;
        }
        this.f23229a |= 4096;
        this.f23219H = j10;
    }

    @Override // O1.c
    public final float y1() {
        return this.f23224U.y1();
    }

    @Override // V0.M
    public final void z0(long j10) {
        if (C2558y.c(this.f23237j, j10)) {
            return;
        }
        this.f23229a |= 128;
        this.f23237j = j10;
    }

    @Override // V0.M
    public final void q0() {
    }
}
