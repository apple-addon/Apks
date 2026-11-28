package V;

import K.C1550o;
import K.O0;
import O.e1;
import W.A0;
import W.B0;
import W.C2633c;
import W.C2638e0;
import W.C2640f0;
import W.C2644h0;
import W.C2649k;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.C0;
import p506z0.C7004v0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z implements e1 {
    public static final L0.u w = L0.a.q(new C1550o(3), new L0.t(1));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2510a f23080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f23081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public H f23082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N f23083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0 f23084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Q.l f23085f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f23086g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final O.D f23087h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f23088i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p291o1.E f23089j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final X f23090k;
    public final C2633c l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final W.A<I> f23091m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C2649k f23092n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C2640f0 f23093o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final W f23094p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C2638e0 f23095q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final InterfaceC7000t0<Unit> f23096r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final InterfaceC7000t0<Unit> f23097s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0 f23098t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C0 f23099u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final C2644h0 f23100v;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.lazy.grid.LazyGridState", f = "LazyGridState.kt", l = {496, 498}, m = "scroll", v = 1)
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public O0 f23101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p308oi.p f23102b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f23103c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f23105e;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f23103c = obj;
            this.f23105e |= Integer.MIN_VALUE;
            return Z.this.a(null, null, this);
        }
    }

    public Z() {
        this(0, 0, new C2510a());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0063, code lost:
    
        if (r5.f23087h.a(r6, r7, r0) == r1) goto L23;
     */
    @Override // O.e1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(K.O0 r6, p308oi.p<? super O.O0, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof V.Z.a
            if (r0 == 0) goto L13
            r0 = r8
            V.Z$a r0 = (V.Z.a) r0
            int r1 = r0.f23105e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f23105e = r1
            goto L18
        L13:
            V.Z$a r0 = new V.Z$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f23103c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f23105e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r8)
            goto L66
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            oi.p r7 = r0.f23102b
            K.O0 r6 = r0.f23101a
            p020ai.r.b(r8)
            goto L56
        L3a:
            p020ai.r.b(r8)
            z0.C0 r8 = r5.f23084e
            java.lang.Object r8 = r8.getValue()
            V.H r2 = V.c0.f23116a
            if (r8 != r2) goto L56
            r0.f23101a = r6
            r0.f23102b = r7
            r0.f23105e = r4
            W.c r8 = r5.l
            java.lang.Object r8 = r8.e(r0)
            if (r8 != r1) goto L56
            goto L65
        L56:
            r8 = 0
            r0.f23101a = r8
            r0.f23102b = r8
            r0.f23105e = r3
            O.D r5 = r5.f23087h
            java.lang.Object r5 = r5.a(r6, r7, r0)
            if (r5 != r1) goto L66
        L65:
            return r1
        L66:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: V.Z.a(K.O0, oi.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // O.e1
    public final boolean b() {
        return this.f23087h.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // O.e1
    public final boolean c() {
        return ((Boolean) this.f23099u.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // O.e1
    public final boolean d() {
        return ((Boolean) this.f23098t.getValue()).booleanValue();
    }

    @Override // O.e1
    public final float e(float f10) {
        return this.f23087h.e(f10);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    public final void f(H h3, boolean z10, boolean z11) {
        I i10;
        I i11;
        this.f23093o.f24498f = h3.f23001m.size();
        if (!z10 && this.f23081b) {
            this.f23082c = h3;
            return;
        }
        if (z10) {
            this.f23081b = true;
        }
        this.f23086g -= h3.f22993d;
        this.f23084e.setValue(h3);
        J j10 = h3.f22990a;
        int i12 = j10 != null ? j10.f23030a : 0;
        int i13 = h3.f22991b;
        this.f23099u.setValue(Boolean.valueOf((i12 == 0 && i13 == 0) ? false : true));
        this.f23098t.setValue(Boolean.valueOf(h3.f22992c));
        N n10 = this.f23083d;
        if (z11) {
            n10.getClass();
            if (i13 < 0.0f) {
                R.d.c("scrollOffset should be non-negative");
            }
            n10.f23044b.f(i13);
        } else {
            n10.getClass();
            n10.f23046d = (j10 == null || (i11 = (I) p042bi.n.S(j10.f23031b)) == null) ? null : i11.f23009b;
            boolean z12 = n10.f23045c;
            int i14 = h3.f23004p;
            if (z12 || i14 > 0) {
                n10.f23045c = true;
                if (i13 < 0.0f) {
                    R.d.c("scrollOffset should be non-negative (" + i13 + ')');
                }
                n10.a((j10 == null || (i10 = (I) p042bi.n.S(j10.f23031b)) == null) ? 0 : i10.f23008a, i13);
            }
            if (this.f23088i) {
                C2510a c2510a = this.f23080a;
                int i15 = c2510a.f23106a;
                boolean z13 = c2510a.f23108c;
                B0.c<C2640f0.b> cVar = c2510a.f23107b;
                if (i15 != -1 && !h3.h().isEmpty() && i15 != C2510a.b(h3, z13)) {
                    c2510a.f23106a = -1;
                    C2640f0.b[] bVarArr = cVar.f755a;
                    int i16 = cVar.f757c;
                    for (int i17 = 0; i17 < i16; i17++) {
                        bVarArr[i17].cancel();
                    }
                    cVar.o();
                }
                int i18 = c2510a.f23109d;
                if (i18 != -1 && c2510a.f23110e != 0.0f && i18 != i14 && !h3.h().isEmpty()) {
                    int iB = C2510a.b(h3, c2510a.f23110e < 0.0f);
                    int iA = C2510a.a(h3, c2510a.f23110e < 0.0f);
                    if (iA >= 0 && iA < i14 && iB != c2510a.f23106a && iB >= 0) {
                        c2510a.f23106a = iB;
                        cVar.o();
                        cVar.g(cVar.f757c, this.f23094p.a(iB));
                    }
                }
                c2510a.f23109d = i14;
            }
        }
        if (z10) {
            this.f23100v.a(h3.f22995f, h3.f22998i, h3.f22997h);
        }
    }

    public final int g() {
        return this.f23083d.f23043a.p();
    }

    public final int h() {
        return this.f23083d.f23044b.p();
    }

    public final E i() {
        return (E) this.f23084e.getValue();
    }

    public final void j(int i10, int i11, boolean z10) {
        N n10 = this.f23083d;
        if (n10.f23043a.p() != i10 || n10.f23044b.p() != i11) {
            W.A<I> a10 = this.f23091m;
            a10.e();
            a10.f24344b = null;
            a10.f24345c = -1;
        }
        n10.a(i10, i11);
        n10.f23046d = null;
        if (!z10) {
            B0.b(this.f23097s);
            return;
        }
        p291o1.E e10 = this.f23089j;
        if (e10 != null) {
            e10.f();
        }
    }

    public Z(int i10, int i11) {
        this(i10, i11, new C2510a());
    }

    public Z(final int i10, int i11, C2510a c2510a) {
        this.f23080a = c2510a;
        this.f23083d = new N(i10, i11);
        this.f23084e = new C0(c0.f23116a, C7004v0.f86196a);
        this.f23085f = new Q.l();
        this.f23087h = new O.D(new Ba.W(this, 3));
        this.f23088i = true;
        this.f23090k = new X(this);
        this.l = new C2633c();
        this.f23091m = new W.A<>();
        this.f23092n = new C2649k();
        this.f23093o = new C2640f0(null, new p308oi.l() { // from class: V.T
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                A0 a10 = (A0) obj;
                C2510a c2510a2 = this.f23067a.f23080a;
                M0.g gVarA = M0.g.a.a();
                M0.g.a.d(gVarA, M0.g.a.b(gVarA), gVarA != null ? gVarA.e() : null);
                c2510a2.getClass();
                int iB = a10.b() == -1 ? 2 : a10.b();
                for (int i12 = 0; i12 < iB; i12++) {
                    a10.a(i10 + i12);
                }
                return Unit.f62964a;
            }
        });
        this.f23094p = new W(this);
        this.f23095q = new C2638e0();
        this.f23096r = B0.a();
        this.f23097s = B0.a();
        Boolean bool = Boolean.FALSE;
        this.f23098t = C4.f.h(bool);
        this.f23099u = C4.f.h(bool);
        this.f23100v = new C2644h0();
    }
}
