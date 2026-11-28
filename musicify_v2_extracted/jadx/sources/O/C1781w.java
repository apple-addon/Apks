package O;

import Gj.C1149a;
import Nj.C1699g;
import Nj.C1709l;
import Nj.C1727u0;
import Nj.InterfaceC1721r0;
import X.C2689p;
import com.apple.android.music.playback.BR;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p291o1.C5567i;
import p291o1.InterfaceC5565h;

/* JADX INFO: renamed from: O.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1781w extends O0.i.c implements InterfaceC5565h, p291o1.A {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public D0 f14276L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final m1 f14277M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f14278Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public C2689p f14279T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final F7.m f14280U;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f14282W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f14284Y;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final C1773s f14281V = new C1773s();

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public long f14283X = 0;

    /* JADX INFO: renamed from: O.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Y.h.a.C0285a f14285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C1709l f14286b;

        public a(Y.h.a.C0285a c0285a, C1709l c1709l) {
            this.f14285a = c0285a;
            this.f14286b = c1709l;
        }

        public final String toString() {
            String strC;
            C1709l c1709l = this.f14286b;
            Nj.F f10 = (Nj.F) c1709l.f13641e.get(Nj.F.f13563b);
            String str = f10 != null ? f10.f13564a : null;
            StringBuilder sb2 = new StringBuilder("Request@");
            int iHashCode = hashCode();
            C1149a.h(16);
            String string = Integer.toString(iHashCode, 16);
            kotlin.jvm.internal.l.f(string, "toString(...)");
            sb2.append(string);
            if (str == null || (strC = F9.j.c("[", str, "](")) == null) {
                strC = "(";
            }
            sb2.append(strC);
            sb2.append("currentBounds()=");
            sb2.append(this.f14285a.invoke());
            sb2.append(", continuation=");
            sb2.append(c1709l);
            sb2.append(')');
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: O.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14287a;

        static {
            int[] iArr = new int[D0.values().length];
            try {
                iArr[D0.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[D0.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14287a = iArr;
        }
    }

    /* JADX INFO: renamed from: O.w$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2", f = "ContentInViewNode.kt", l = {BR.maskCornerRadiusBottom}, m = "invokeSuspend", v = 1)
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14288a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f14289b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ B1 f14291d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1775t f14292e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ long f14293f;

        /* JADX INFO: renamed from: O.w$c$a */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1", f = "ContentInViewNode.kt", l = {BR.menuIcon}, m = "invokeSuspend", v = 1)
        public static final class a extends p150gi.i implements p308oi.p<B0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f14294a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ Object f14295b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ B1 f14296c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ C1781w f14297d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1775t f14298e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ long f14299f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1721r0 f14300g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(B1 b10, C1781w c1781w, InterfaceC1775t interfaceC1775t, long j10, InterfaceC1721r0 interfaceC1721r0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f14296c = b10;
                this.f14297d = c1781w;
                this.f14298e = interfaceC1775t;
                this.f14299f = j10;
                this.f14300g = interfaceC1721r0;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f14296c, this.f14297d, this.f14298e, this.f14299f, this.f14300g, continuation);
                aVar.f14295b = obj;
                return aVar;
            }

            @Override // p308oi.p
            public final Object invoke(B0 b10, Continuation<? super Unit> continuation) {
                return ((a) create(b10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f14294a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    B0 b10 = (B0) this.f14295b;
                    C1781w c1781w = this.f14297d;
                    InterfaceC1775t interfaceC1775t = this.f14298e;
                    float fR2 = C1781w.r2(c1781w, interfaceC1775t, this.f14299f);
                    B1 b11 = this.f14296c;
                    b11.f13711e = fR2;
                    C1783x c1783x = new C1783x(c1781w, b11, this.f14300g, b10);
                    C1785y c1785y = new C1785y(c1781w, b11, interfaceC1775t, 0);
                    this.f14294a = 1;
                    if (b11.a(c1783x, c1785y, this) == aVar) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(B1 b10, InterfaceC1775t interfaceC1775t, long j10, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f14291d = b10;
            this.f14292e = interfaceC1775t;
            this.f14293f = j10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = C1781w.this.new c(this.f14291d, this.f14292e, this.f14293f, continuation);
            cVar.f14289b = obj;
            return cVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f14288a;
            C1781w c1781w = C1781w.this;
            try {
                try {
                    if (i10 == 0) {
                        p020ai.r.b(obj);
                        InterfaceC1721r0 interfaceC1721r0K = C1727u0.k(((Nj.G) this.f14289b).getCoroutineContext());
                        c1781w.f14284Y = true;
                        m1 m1Var = c1781w.f14277M;
                        K.O0 o10 = K.O0.Default;
                        a aVar2 = new a(this.f14291d, c1781w, this.f14292e, this.f14293f, interfaceC1721r0K, null);
                        this.f14288a = 1;
                        if (m1Var.f(o10, aVar2, this) == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p020ai.r.b(obj);
                    }
                    c1781w.f14281V.b();
                    c1781w.f14284Y = false;
                    c1781w.f14281V.a(null);
                    c1781w.f14282W = false;
                    return Unit.f62964a;
                } catch (CancellationException e10) {
                    throw e10;
                }
            } catch (Throwable th2) {
                c1781w.f14284Y = false;
                c1781w.f14281V.a(null);
                c1781w.f14282W = false;
                throw th2;
            }
        }
    }

    public C1781w(D0 d10, m1 m1Var, boolean z10, C2689p c2689p, F7.m mVar) {
        this.f14276L = d10;
        this.f14277M = m1Var;
        this.f14278Q = z10;
        this.f14279T = c2689p;
        this.f14280U = mVar;
    }

    public static final float r2(C1781w c1781w, InterfaceC1775t interfaceC1775t, long j10) {
        U0.d dVar;
        int iCompare;
        if (O1.l.b(c1781w.f14283X, 0L)) {
            return 0.0f;
        }
        B0.c<a> cVar = c1781w.f14281V.f14231a;
        int i10 = cVar.f757c - 1;
        a[] aVarArr = cVar.f755a;
        if (i10 < aVarArr.length) {
            dVar = null;
            while (i10 >= 0) {
                U0.d dVar2 = (U0.d) aVarArr[i10].f14285a.invoke();
                if (dVar2 != null) {
                    long jE = dVar2.e();
                    long jC = O1.m.c(c1781w.f14283X);
                    int i11 = b.f14287a[c1781w.f14276L.ordinal()];
                    if (i11 == 1) {
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jE & 4294967295L)), Float.intBitsToFloat((int) (jC & 4294967295L)));
                    } else {
                        if (i11 != 2) {
                            throw new p020ai.n();
                        }
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jE >> 32)), Float.intBitsToFloat((int) (jC >> 32)));
                    }
                    if (iCompare > 0) {
                        if (dVar != null) {
                            break;
                        }
                        dVar = dVar2;
                        break;
                    }
                    dVar = dVar2;
                }
                i10--;
            }
        } else {
            dVar = null;
        }
        if (dVar == null) {
            U0.d dVar3 = c1781w.f14282W ? (U0.d) c1781w.f14280U.invoke() : null;
            if (dVar3 == null) {
                return 0.0f;
            }
            dVar = dVar3;
        }
        long jC2 = O1.m.c(c1781w.f14283X);
        int i12 = b.f14287a[c1781w.f14276L.ordinal()];
        if (i12 == 1) {
            float f10 = dVar.f21746b;
            return interfaceC1775t.a(f10 - ((int) (j10 & 4294967295L)), dVar.f21748d - f10, Float.intBitsToFloat((int) (jC2 & 4294967295L)));
        }
        if (i12 != 2) {
            throw new p020ai.n();
        }
        float f11 = dVar.f21745a;
        return interfaceC1775t.a(f11 - ((int) (j10 >> 32)), dVar.f21747c - f11, Float.intBitsToFloat((int) (jC2 >> 32)));
    }

    public static boolean s2(C1781w c1781w, U0.d dVar, long j10, long j11, int i10) {
        if ((i10 & 1) != 0) {
            j10 = c1781w.f14283X;
        }
        long j12 = j10;
        if ((i10 & 2) != 0) {
            j11 = 0;
        }
        long jU2 = c1781w.u2(dVar, j12, j11);
        return Math.abs(Float.intBitsToFloat((int) (jU2 >> 32))) <= 0.5f && Math.abs(Float.intBitsToFloat((int) (jU2 & 4294967295L))) <= 0.5f;
    }

    @Override // p291o1.A
    public final void f(long j10) {
        int iH;
        long j11;
        long j12;
        long j13;
        long j14 = this.f14283X;
        this.f14283X = j10;
        int i10 = b.f14287a[this.f14276L.ordinal()];
        if (i10 == 1) {
            iH = kotlin.jvm.internal.l.h((int) (j10 & 4294967295L), (int) (j14 & 4294967295L));
        } else {
            if (i10 != 2) {
                throw new p020ai.n();
            }
            iH = kotlin.jvm.internal.l.h((int) (j10 >> 32), (int) (j14 >> 32));
        }
        if (iH >= 0) {
            return;
        }
        if (this.f14278Q) {
            j11 = 0;
        } else {
            if (this.f14276L == D0.Vertical) {
                j12 = ((long) 0) << 32;
                j13 = ((int) (j14 & 4294967295L)) - ((int) (j10 & 4294967295L));
            } else {
                j12 = ((long) (((int) (j14 >> 32)) - ((int) (j10 >> 32)))) << 32;
                j13 = 0;
            }
            j11 = j12 | (j13 & 4294967295L);
        }
        long j15 = j11;
        U0.d dVar = (U0.d) this.f14280U.invoke();
        if (dVar == null || this.f14284Y || this.f14282W || !s2(this, dVar, j14, 0L, 2) || s2(this, dVar, 0L, j15, 1)) {
            return;
        }
        this.f14282W = true;
        t2(j15);
    }

    @Override // O0.i.c
    public final boolean g2() {
        return false;
    }

    public final void t2(long j10) {
        InterfaceC1775t interfaceC1775t = this.f14279T;
        if (interfaceC1775t == null) {
            interfaceC1775t = (InterfaceC1775t) C5567i.a(this, C1779v.f14272a);
        }
        InterfaceC1775t interfaceC1775t2 = interfaceC1775t;
        if (this.f14284Y) {
            R.d.c("launchAnimation called when previous animation was running");
        }
        Object obj = this.f14279T;
        if (obj == null) {
            obj = (InterfaceC1775t) C5567i.a(this, C1779v.f14272a);
        }
        obj.getClass();
        InterfaceC1775t.f14241a.getClass();
        C1699g.c(f2(), null, Nj.I.UNDISPATCHED, new c(new B1(InterfaceC1775t.a.f14243b), interfaceC1775t2, j10, null), 1);
    }

    public final long u2(U0.d dVar, long j10, long j11) {
        long jFloatToRawIntBits;
        long jFloatToRawIntBits2;
        long jC = O1.m.c(j10);
        int i10 = b.f14287a[this.f14276L.ordinal()];
        if (i10 == 1) {
            InterfaceC1775t interfaceC1775t = this.f14279T;
            if (interfaceC1775t == null) {
                interfaceC1775t = (InterfaceC1775t) C5567i.a(this, C1779v.f14272a);
            }
            float f10 = (int) (j11 & 4294967295L);
            float f11 = dVar.f21746b;
            float fA = interfaceC1775t.a(f11 - f10, dVar.f21748d - f11, Float.intBitsToFloat((int) (jC & 4294967295L)));
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
            long jFloatToRawIntBits4 = Float.floatToRawIntBits(fA);
            jFloatToRawIntBits = jFloatToRawIntBits3 << 32;
            jFloatToRawIntBits2 = jFloatToRawIntBits4 & 4294967295L;
        } else {
            if (i10 != 2) {
                throw new p020ai.n();
            }
            InterfaceC1775t interfaceC1775t2 = this.f14279T;
            if (interfaceC1775t2 == null) {
                interfaceC1775t2 = (InterfaceC1775t) C5567i.a(this, C1779v.f14272a);
            }
            float f12 = (int) (j11 >> 32);
            float f13 = dVar.f21745a;
            jFloatToRawIntBits = ((long) Float.floatToRawIntBits(interfaceC1775t2.a(f13 - f12, dVar.f21747c - f13, Float.intBitsToFloat((int) (jC >> 32))))) << 32;
            jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(0.0f)) & 4294967295L;
        }
        return jFloatToRawIntBits | jFloatToRawIntBits2;
    }
}
