package U;

import I.C1253n;
import I.i1;
import K.f1;
import Nj.C1699g;
import Nj.C1735z;
import Nj.J0;
import O.O0;
import O.e1;
import W.A0;
import W.B0;
import W.C2633c;
import W.C2638e0;
import W.C2640f0;
import W.C2644h0;
import W.C2649k;
import android.os.Trace;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.C0;
import p506z0.C7004v0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L implements e1 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final L0.u f21602x = L0.a.q(new Nj.B(2), new C1735z(1, 0));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2401a f21603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f21604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z f21605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f21606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F f21607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0 f21608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Q.l f21609g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f21610h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final O.D f21611i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f21612j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p291o1.E f21613k;
    public final K l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C2633c f21614m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final W.A<A> f21615n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C2649k f21616o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C2640f0 f21617p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final J f21618q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C2638e0 f21619r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final InterfaceC7000t0<Unit> f21620s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0 f21621t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C0 f21622u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final InterfaceC7000t0<Unit> f21623v;
    public final C2644h0 w;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.lazy.LazyListState$requestScrollToItem$1", f = "LazyListState.kt", l = {BR.startMargin}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f21624a;

        /* JADX INFO: renamed from: U.L$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.lazy.LazyListState$requestScrollToItem$1$1", f = "LazyListState.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class C0227a extends p150gi.i implements p308oi.p<O0, Continuation<? super Unit>, Object> {
            public C0227a() {
                throw null;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0227a(2, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(O0 o10, Continuation<? super Unit> continuation) {
                return ((C0227a) create(o10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                return Unit.f62964a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return L.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f21624a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                C0227a c0227a = new C0227a(2, null);
                this.f21624a = 1;
                if (L.this.a(K.O0.Default, c0227a, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.lazy.LazyListState", f = "LazyListState.kt", l = {BR.widthPercent, 464}, m = "scroll", v = 1)
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public K.O0 f21626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p308oi.p f21627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f21628c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f21630e;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f21628c = obj;
            this.f21630e |= Integer.MIN_VALUE;
            return L.this.a(null, null, this);
        }
    }

    public L() {
        C2401a c2401a = new C2401a();
        c2401a.f21642a = -1;
        c2401a.f21645d = -1;
        this(0, 0, c2401a);
    }

    public static Object f(L l, int i10, Continuation continuation) {
        l.getClass();
        Object objA = l.a(K.O0.Default, new I(l, i10, null), continuation);
        return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0063, code lost:
    
        if (r5.f21611i.a(r6, r7, r0) == r1) goto L23;
     */
    @Override // O.e1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(K.O0 r6, p308oi.p<? super O.O0, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof U.L.b
            if (r0 == 0) goto L13
            r0 = r8
            U.L$b r0 = (U.L.b) r0
            int r1 = r0.f21630e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f21630e = r1
            goto L18
        L13:
            U.L$b r0 = new U.L$b
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f21628c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f21630e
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
            oi.p r7 = r0.f21627b
            K.O0 r6 = r0.f21626a
            p020ai.r.b(r8)
            goto L56
        L3a:
            p020ai.r.b(r8)
            z0.C0 r8 = r5.f21608f
            java.lang.Object r8 = r8.getValue()
            U.z r2 = U.O.f21635a
            if (r8 != r2) goto L56
            r0.f21626a = r6
            r0.f21627b = r7
            r0.f21630e = r4
            W.c r8 = r5.f21614m
            java.lang.Object r8 = r8.e(r0)
            if (r8 != r1) goto L56
            goto L65
        L56:
            r8 = 0
            r0.f21626a = r8
            r0.f21627b = r8
            r0.f21630e = r3
            O.D r5 = r5.f21611i
            java.lang.Object r5 = r5.a(r6, r7, r0)
            if (r5 != r1) goto L66
        L65:
            return r1
        L66:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: U.L.a(K.O0, oi.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // O.e1
    public final boolean b() {
        return this.f21611i.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // O.e1
    public final boolean c() {
        return ((Boolean) this.f21622u.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // O.e1
    public final boolean d() {
        return ((Boolean) this.f21621t.getValue()).booleanValue();
    }

    @Override // O.e1
    public final float e(float f10) {
        return this.f21611i.e(f10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    public final void g(z zVar, boolean z10, boolean z11) {
        ?? r10 = zVar.f21733k;
        this.f21617p.f24498f = r10.size();
        C2644h0 c2644h0 = this.w;
        F f10 = this.f21607e;
        int i10 = zVar.f21724b;
        A a10 = zVar.f21723a;
        if (!z10 && this.f21604b) {
            this.f21605c = zVar;
            M0.g gVarA = M0.g.a.a();
            p308oi.l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
            M0.g gVarB = M0.g.a.b(gVarA);
            try {
                if (((Number) c2644h0.f24510b.f6803b.getValue()).floatValue() != 0.0f && a10 != null && a10.f21559a == f10.f21587a.p() && i10 == f10.f21588b.p()) {
                    J0 j10 = c2644h0.f24509a;
                    if (j10 != null) {
                        j10.a(null);
                    }
                    c2644h0.f24510b = new C1253n<>(i1.f6768a, Float.valueOf(0.0f), null, 60);
                }
                Unit unit = Unit.f62964a;
                return;
            } finally {
                M0.g.a.d(gVarA, gVarB, lVarE);
            }
        }
        if (z10) {
            this.f21604b = true;
        }
        this.f21622u.setValue(Boolean.valueOf(((a10 != null ? a10.f21559a : 0) == 0 && i10 == 0) ? false : true));
        this.f21621t.setValue(Boolean.valueOf(zVar.f21725c));
        this.f21610h -= zVar.f21726d;
        this.f21608f.setValue(zVar);
        if (z11) {
            f10.getClass();
            if (!(((float) i10) >= 0.0f)) {
                R.d.c("scrollOffset should be non-negative");
            }
            f10.f21588b.f(i10);
        } else {
            A a11 = (A) p042bi.v.d0(r10);
            A a12 = (A) p042bi.v.m0(r10);
            Trace.setCounter("firstVisibleItem:index", a11 != null ? a11.f21559a : -1L);
            Trace.setCounter("lastVisibleItem:index", a12 != null ? a12.f21559a : -1L);
            f10.getClass();
            f10.f21590d = a10 != null ? a10.f21569k : null;
            boolean z12 = f10.f21589c;
            int i11 = zVar.f21735n;
            if (z12 || i11 > 0) {
                f10.f21589c = true;
                if (!(((float) i10) >= 0.0f)) {
                    R.d.c("scrollOffset should be non-negative");
                }
                f10.a(a10 != null ? a10.f21559a : 0, i10);
            }
            if (this.f21612j) {
                C2401a c2401a = this.f21603a;
                int i12 = c2401a.f21642a;
                boolean z13 = c2401a.f21644c;
                if (i12 != -1 && !zVar.h().isEmpty() && i12 != C2401a.a(zVar, z13)) {
                    c2401a.f21642a = -1;
                    C2640f0.b bVar = c2401a.f21643b;
                    if (bVar != null) {
                        bVar.cancel();
                    }
                    c2401a.f21643b = null;
                }
                int i13 = c2401a.f21645d;
                if (i13 != -1 && c2401a.f21646e != 0.0f && i13 != i11 && !zVar.h().isEmpty()) {
                    int iA = C2401a.a(zVar, c2401a.f21646e < 0.0f);
                    if (iA >= 0 && iA < i11) {
                        c2401a.f21642a = iA;
                        L l = this.f21618q.f21600a;
                        M0.g gVarA2 = M0.g.a.a();
                        p308oi.l<Object, Unit> lVarE2 = gVarA2 != null ? gVarA2.e() : null;
                        M0.g gVarB2 = M0.g.a.b(gVarA2);
                        try {
                            z zVar2 = (z) l.f21608f.getValue();
                            M0.g.a.d(gVarA2, gVarB2, lVarE2);
                            c2401a.f21643b = l.f21617p.a(iA, zVar2.f21732j, l.f21606d, new f1(iA, zVar2));
                        } catch (Throwable th2) {
                            M0.g.a.d(gVarA2, gVarB2, lVarE2);
                            throw th2;
                        }
                    }
                }
                c2401a.f21645d = i11;
            }
        }
        if (z10) {
            c2644h0.a(zVar.f21728f, zVar.f21731i, zVar.f21730h);
        }
    }

    public final int h() {
        return this.f21607e.f21587a.p();
    }

    public final int i() {
        return this.f21607e.f21588b.p();
    }

    public final w j() {
        return (w) this.f21608f.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i10, int i11) {
        if (this.f21611i.b()) {
            C1699g.c(((z) this.f21608f.getValue()).f21730h, null, null, new a(null), 3);
        }
        l(i10, i11, false);
    }

    public final void l(int i10, int i11, boolean z10) {
        F f10 = this.f21607e;
        if (f10.f21587a.p() != i10 || f10.f21588b.p() != i11) {
            W.A<A> a10 = this.f21615n;
            a10.e();
            a10.f24344b = null;
            a10.f24345c = -1;
        }
        f10.a(i10, i11);
        f10.f21590d = null;
        if (!z10) {
            B0.b(this.f21620s);
            return;
        }
        p291o1.E e10 = this.f21613k;
        if (e10 != null) {
            e10.f();
        }
    }

    public L(int i10, int i11) {
        C2401a c2401a = new C2401a();
        c2401a.f21642a = -1;
        c2401a.f21645d = -1;
        this(i10, i11, c2401a);
    }

    public L(final int i10, int i11, C2401a c2401a) {
        this.f21603a = c2401a;
        this.f21607e = new F(i10, i11);
        this.f21608f = new C0(O.f21635a, C7004v0.f86196a);
        this.f21609g = new Q.l();
        this.f21611i = new O.D(new S.B0(this, 1));
        this.f21612j = true;
        this.l = new K(this);
        this.f21614m = new C2633c();
        this.f21615n = new W.A<>();
        this.f21616o = new C2649k();
        this.f21617p = new C2640f0(null, new p308oi.l() { // from class: U.H
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                A0 a10 = (A0) obj;
                C2401a c2401a2 = this.f21594a.f21603a;
                M0.g gVarA = M0.g.a.a();
                M0.g.a.d(gVarA, M0.g.a.b(gVarA), gVarA != null ? gVarA.e() : null);
                c2401a2.getClass();
                int iB = a10.b() == -1 ? 2 : a10.b();
                for (int i12 = 0; i12 < iB; i12++) {
                    a10.a(i10 + i12);
                }
                return Unit.f62964a;
            }
        });
        this.f21618q = new J(this);
        this.f21619r = new C2638e0();
        this.f21620s = B0.a();
        Boolean bool = Boolean.FALSE;
        this.f21621t = C4.f.h(bool);
        this.f21622u = C4.f.h(bool);
        this.f21623v = B0.a();
        this.w = new C2644h0();
    }
}
