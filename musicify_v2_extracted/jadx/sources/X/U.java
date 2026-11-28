package X;

import C3.C0984b;
import K.O0;
import O.D0;
import O.e1;
import W.B0;
import W.C2633c;
import W.C2638e0;
import W.C2640f0;
import W.C2649k;
import com.google.android.exoplayer2.util.Log;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.A0;
import p506z0.C0;
import p506z0.C7004v0;
import p506z0.C7012z0;
import p506z0.G1;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class U implements e1 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final S f25223A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f25224B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final C2638e0 f25225C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final InterfaceC7000t0<Unit> f25226D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final InterfaceC7000t0<Unit> f25227E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final C0 f25228F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final C0 f25229G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final C0 f25230H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final C0 f25231I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f25232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public J f25233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0 f25234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final M f25235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f25238g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f25239h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f25240i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f25241j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final O.D f25242k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f25243m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C2640f0.b f25244n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f25245o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0 f25246p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public O1.c f25247q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Q.l f25248r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final A0 f25249s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final A0 f25250t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final p506z0.M f25251u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final C2640f0 f25252v;
    public final C2690q w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C2649k f25253x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final C2633c f25254y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final C0 f25255z;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.pager.PagerState", f = "PagerState.kt", l = {691, 696}, m = "scroll$suspendImpl", v = 1)
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public U f25256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public O0 f25257b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p308oi.p f25258c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f25259d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f25261f;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f25259d = obj;
            this.f25261f |= Integer.MIN_VALUE;
            return U.u(U.this, null, null, this);
        }
    }

    public U(int i10, float f10) {
        double d10 = f10;
        if (-0.5d > d10 || d10 > 0.5d) {
            R.d.a("currentPageOffsetFraction " + f10 + " is not within the range -0.5 to 0.5");
        }
        this.f25234c = C4.f.h(new U0.c(0L));
        this.f25235d = new M(i10, f10, this);
        this.f25236e = i10;
        this.f25238g = Long.MAX_VALUE;
        this.f25242k = new O.D(new Vb.A0(this, 1));
        this.l = true;
        this.f25243m = -1;
        this.f25246p = new C0(X.f25269c, C7004v0.f86196a);
        this.f25247q = X.f25268b;
        this.f25248r = new Q.l();
        this.f25249s = new A0(-1);
        this.f25250t = new A0(i10);
        G1 g10 = G1.f85886a;
        this.f25251u = C4.f.g(new G5.e(this, 3), g10);
        C4.f.g(new G5.f(this, 4), g10);
        this.f25252v = new C2640f0(null, new R4.j(this, 3));
        C0984b c0984b = new C0984b(this);
        new Ba.K(this, 1);
        this.w = new C2690q(c0984b);
        this.f25253x = new C2649k();
        this.f25254y = new C2633c();
        this.f25255z = C4.f.h(null);
        this.f25223A = new S(this);
        this.f25224B = O1.b.b(0, 0, 15);
        this.f25225C = new C2638e0();
        this.f25226D = B0.a();
        this.f25227E = B0.a();
        Boolean bool = Boolean.FALSE;
        this.f25228F = C4.f.h(bool);
        this.f25229G = C4.f.h(bool);
        this.f25230H = C4.f.h(bool);
        this.f25231I = C4.f.h(bool);
    }

    public static int j(boolean z10, J j10) {
        int i10 = j10.f25186h;
        if (!z10) {
            return (((InterfaceC2686m) p042bi.v.b0(j10.i())).getIndex() - i10) - 1;
        }
        int i11 = i10 + 1;
        return i11 < 0 ? Log.LOG_LEVEL_OFF : ((InterfaceC2686m) p042bi.v.l0(j10.i())).getIndex() + i11;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
    
        if (r5.f25242k.a(r6, r7, r0) == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object u(X.U r5, K.O0 r6, p308oi.p<? super O.O0, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            boolean r0 = r8 instanceof X.U.a
            if (r0 == 0) goto L13
            r0 = r8
            X.U$a r0 = (X.U.a) r0
            int r1 = r0.f25261f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25261f = r1
            goto L18
        L13:
            X.U$a r0 = new X.U$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f25259d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f25261f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            X.U r5 = r0.f25256a
            p020ai.r.b(r8)
            goto L73
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            oi.p r7 = r0.f25258c
            K.O0 r6 = r0.f25257b
            X.U r5 = r0.f25256a
            p020ai.r.b(r8)
            goto L50
        L3e:
            p020ai.r.b(r8)
            r0.f25256a = r5
            r0.f25257b = r6
            r0.f25258c = r7
            r0.f25261f = r4
            java.lang.Object r8 = r5.i(r0)
            if (r8 != r1) goto L50
            goto L72
        L50:
            O.D r8 = r5.f25242k
            boolean r8 = r8.b()
            if (r8 != 0) goto L61
            int r8 = r5.l()
            z0.A0 r2 = r5.f25250t
            r2.f(r8)
        L61:
            r0.f25256a = r5
            r8 = 0
            r0.f25257b = r8
            r0.f25258c = r8
            r0.f25261f = r3
            O.D r8 = r5.f25242k
            java.lang.Object r6 = r8.a(r6, r7, r0)
            if (r6 != r1) goto L73
        L72:
            return r1
        L73:
            z0.A0 r5 = r5.f25249s
            r6 = -1
            r5.f(r6)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.U.u(X.U, K.O0, oi.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // O.e1
    public final Object a(O0 o10, p308oi.p<? super O.O0, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super Unit> continuation) {
        return u(this, o10, pVar, continuation);
    }

    @Override // O.e1
    public final boolean b() {
        return this.f25242k.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // O.e1
    public final boolean c() {
        return ((Boolean) this.f25229G.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // O.e1
    public final boolean d() {
        return ((Boolean) this.f25228F.getValue()).booleanValue();
    }

    @Override // O.e1
    public final float e(float f10) {
        return this.f25242k.e(f10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a6, code lost:
    
        if (a(K.O0.Default, r5, r0) == r1) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(int r12, I.C1250l0 r13, p150gi.c r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof X.P
            if (r0 == 0) goto L13
            r0 = r14
            X.P r0 = (X.P) r0
            int r1 = r0.f25213e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25213e = r1
            goto L18
        L13:
            X.P r0 = new X.P
            r0.<init>(r11, r14)
        L18:
            java.lang.Object r14 = r0.f25211c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f25213e
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3d
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2c
            p020ai.r.b(r14)
            goto La9
        L2c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L34:
            int r12 = r0.f25209a
            I.l r13 = r0.f25210b
            p020ai.r.b(r14)
        L3b:
            r9 = r13
            goto L65
        L3d:
            p020ai.r.b(r14)
            int r14 = r11.l()
            if (r12 != r14) goto L4f
            float r14 = r11.m()
            int r14 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r14 != 0) goto L4f
            goto L55
        L4f:
            int r14 = r11.o()
            if (r14 != 0) goto L58
        L55:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L58:
            r0.f25210b = r13
            r0.f25209a = r12
            r0.f25213e = r5
            java.lang.Object r14 = r11.i(r0)
            if (r14 != r1) goto L3b
            goto La8
        L65:
            double r13 = (double) r3
            r5 = -4620693217682128896(0xbfe0000000000000, double:-0.5)
            int r2 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r2 > 0) goto L73
            r5 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r13 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
            if (r13 > 0) goto L73
            goto L89
        L73:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "pageOffsetFraction "
            r13.<init>(r14)
            r13.append(r3)
            java.lang.String r14 = " is not within the range -0.5 to 0.5"
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            R.d.a(r13)
        L89:
            int r7 = r11.k(r12)
            int r12 = r11.q()
            float r12 = (float) r12
            float r8 = r3 * r12
            X.Q r5 = new X.Q
            r10 = 0
            r6 = r11
            r5.<init>(r6, r7, r8, r9, r10)
            r11 = 0
            r0.f25210b = r11
            r0.f25213e = r4
            K.O0 r11 = K.O0.Default
            java.lang.Object r11 = r6.a(r11, r5, r0)
            if (r11 != r1) goto La9
        La8:
            return r1
        La9:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.U.f(int, I.l0, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:71:0x011e A[Catch: all -> 0x012c, TryCatch #0 {all -> 0x012c, blocks: (B:53:0x00bb, B:57:0x00ca, B:60:0x00d3, B:63:0x00e0, B:65:0x00ee, B:73:0x0124, B:71:0x011e, B:68:0x0106), top: B:89:0x00bb }] */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    public final void h(J j10, boolean z10, boolean z11) {
        ?? r10 = j10.f25179a;
        this.f25252v.f24498f = r10.size();
        if (!z10 && this.f25232a) {
            this.f25233b = j10;
            return;
        }
        boolean z12 = true;
        if (z10) {
            this.f25232a = true;
        }
        M m10 = this.f25235d;
        float f10 = j10.f25189k;
        if (z11) {
            m10.f25202c.o(f10);
        } else {
            m10.getClass();
            C2685l c2685l = j10.f25188j;
            m10.f25204e = c2685l != null ? c2685l.f25318d : null;
            if (m10.f25203d || !((Collection) r10).isEmpty()) {
                m10.f25203d = true;
                int i10 = c2685l != null ? c2685l.f25315a : 0;
                m10.f25201b.f(i10);
                m10.f25205f.d(i10);
                m10.f25202c.o(f10);
            }
            if (this.f25243m != -1 && !j10.i().isEmpty()) {
                if (this.f25243m != j(this.f25245o, j10)) {
                    this.f25243m = -1;
                    C2640f0.b bVar = this.f25244n;
                    if (bVar != null) {
                        bVar.cancel();
                    }
                    this.f25244n = null;
                }
            }
        }
        this.f25246p.setValue(j10);
        this.f25228F.setValue(Boolean.valueOf(j10.f25190m));
        C2685l c2685l2 = j10.f25187i;
        int i11 = c2685l2 != null ? c2685l2.f25315a : 0;
        int i12 = j10.l;
        if (i11 == 0 && i12 == 0) {
            z12 = false;
        }
        this.f25229G.setValue(Boolean.valueOf(z12));
        if (c2685l2 != null) {
            this.f25236e = c2685l2.f25315a;
        }
        this.f25237f = i12;
        M0.g gVarA = M0.g.a.a();
        p308oi.l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
        M0.g gVarB = M0.g.a.b(gVarA);
        try {
            if (this.l && j10.f25186h < o() && Math.abs(this.f25241j) > 0.5f) {
                float f11 = this.f25241j;
                if (n().a() == D0.Vertical) {
                    if (Math.signum(f11) != Math.signum(-Float.intBitsToFloat((int) (r() & 4294967295L)))) {
                        if (s()) {
                        }
                    }
                } else if (Math.signum(f11) != Math.signum(-Float.intBitsToFloat((int) (r() >> 32)))) {
                    if (s()) {
                    }
                }
                t(this.f25241j, j10);
                Unit unit = Unit.f62964a;
            }
            M0.g.a.d(gVarA, gVarB, lVarE);
            this.f25238g = X.a(j10, o());
            o();
            int iC = (int) (j10.f25183e == D0.Horizontal ? j10.c() >> 32 : j10.c() & 4294967295L);
            j10.f25191n.getClass();
            long jH = p425ui.j.h(0, 0, iC);
            long j11 = this.f25238g;
            if (jH > j11) {
                jH = j11;
            }
            this.f25239h = jH;
        } catch (Throwable th2) {
            M0.g.a.d(gVarA, gVarB, lVarE);
            throw th2;
        }
    }

    public final Object i(p150gi.c cVar) {
        if (this.f25246p.getValue() != X.f25269c) {
            return Unit.f62964a;
        }
        Object objE = this.f25254y.e(cVar);
        return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
    }

    public final int k(int i10) {
        if (o() > 0) {
            return p425ui.j.h(i10, 0, o() - 1);
        }
        return 0;
    }

    public final int l() {
        return this.f25235d.f25201b.p();
    }

    public final float m() {
        return this.f25235d.f25202c.a();
    }

    public final B n() {
        return (B) this.f25246p.getValue();
    }

    public abstract int o();

    /* JADX WARN: Multi-variable type inference failed */
    public final int p() {
        return ((J) this.f25246p.getValue()).f25180b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int q() {
        return ((J) this.f25246p.getValue()).f25181c + p();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long r() {
        return ((U0.c) this.f25234c.getValue()).f21743a;
    }

    public final boolean s() {
        return ((int) Float.intBitsToFloat((int) (r() >> 32))) == 0 && ((int) Float.intBitsToFloat((int) (r() & 4294967295L))) == 0;
    }

    public final void t(float f10, J j10) {
        C2640f0.b bVar;
        C2640f0.b bVar2;
        C2640f0.b bVar3;
        if (this.l && !j10.i().isEmpty()) {
            boolean z10 = f10 > 0.0f;
            int iJ = j(z10, j10);
            if (iJ < 0 || iJ >= o()) {
                return;
            }
            if (iJ != this.f25243m) {
                if (this.f25245o != z10 && (bVar3 = this.f25244n) != null) {
                    bVar3.cancel();
                }
                this.f25245o = z10;
                this.f25243m = iJ;
                this.f25244n = this.f25252v.a(iJ, this.f25224B, true, null);
            }
            if (z10) {
                if ((((InterfaceC2686m) p042bi.v.l0(j10.i())).a() + (j10.f25181c + j10.f25180b)) - j10.f25185g >= f10 || (bVar2 = this.f25244n) == null) {
                    return;
                }
                bVar2.c();
                return;
            }
            if (j10.f25184f - ((InterfaceC2686m) p042bi.v.b0(j10.i())).a() >= (-f10) || (bVar = this.f25244n) == null) {
                return;
            }
            bVar.c();
        }
    }

    public final void v(float f10, int i10, boolean z10) {
        M m10 = this.f25235d;
        int iP = m10.f25201b.p();
        C7012z0 c7012z0 = m10.f25202c;
        if (iP != i10 || c7012z0.a() != f10) {
            this.w.b();
        }
        m10.f25201b.f(i10);
        m10.f25205f.d(i10);
        c7012z0.o(f10);
        m10.f25204e = null;
        if (!z10) {
            B0.b(this.f25227E);
            return;
        }
        p252m1.C0 c10 = (p252m1.C0) this.f25255z.getValue();
        if (c10 != null) {
            c10.f();
        }
    }
}
