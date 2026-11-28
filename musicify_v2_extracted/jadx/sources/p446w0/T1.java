package p446w0;

import H.C1152a0;
import I.C1231c;
import I.C1251m;
import I.C1255o;
import I.InterfaceC1249l;
import I.i1;
import I.r;
import Nj.C1699g;
import Nj.G;
import Nj.J0;
import O1.f;
import Q.k;
import Qj.o0;
import S0.d;
import V0.C2558y;
import V0.f0;
import com.apple.android.music.collection.mediaapi.fragment.C3301m0;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p291o1.AbstractC5575m;
import p291o1.C5567i;
import p291o1.InterfaceC5565h;
import p308oi.p;
import p311p0.A0;
import p311p0.B0;
import p486y0.A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T1 extends AbstractC5575m implements InterfaceC5565h {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f78587Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f78588T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public k f78589U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public float f78590V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f78591W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f78592X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public J0 f78593Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public C6510u5 f78594Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public C1231c<C2558y, r> f78595a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public f0 f78596b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final C1231c<f, C1255o> f78597c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final S0.c f78598d0;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.material3.IndicatorLineNode$invalidateIndicator$1", f = "TextField.kt", l = {1599}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f78599a;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return T1.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f78599a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                T1 t9 = T1.this;
                C1231c<C2558y, r> c1231c = t9.f78595a0;
                if (c1231c != null) {
                    C6510u5 c6510u5F = t9.f78594Z;
                    if (c6510u5F == null) {
                        B5 b10 = B5.f78004a;
                        c6510u5F = B5.f((C6464o0) C5567i.a(t9, C6478q0.f79637a), (A0) C5567i.a(t9, B0.f67495a));
                    }
                    C2558y c2558y = new C2558y(c6510u5F.c(t9.f78587Q, t9.f78588T, t9.f78592X));
                    InterfaceC1249l interfaceC1249lA = t9.f78587Q ? U2.a((T2) C5567i.a(t9, Z1.f78833a), A.FastEffects) : C1251m.d();
                    this.f78599a = 1;
                    obj = C1231c.c(c1231c, c2558y, interfaceC1249lA, null, this, 12);
                    if (obj == aVar) {
                        return aVar;
                    }
                }
                return Unit.f62964a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.material3.IndicatorLineNode$invalidateIndicator$2", f = "TextField.kt", l = {1611}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f78601a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return T1.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f78601a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                T1 t9 = T1.this;
                C1231c<f, C1255o> c1231c = t9.f78597c0;
                f fVar = new f((t9.f78592X && t9.f78587Q) ? t9.f78590V : t9.f78591W);
                InterfaceC1249l interfaceC1249lA = t9.f78587Q ? U2.a((T2) C5567i.a(t9, Z1.f78833a), A.FastSpatial) : C1251m.d();
                this.f78601a = 1;
                if (C1231c.c(c1231c, fVar, interfaceC1249lA, null, this, 12) == aVar) {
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
    @e(c = "androidx.compose.material3.IndicatorLineNode$onAttach$1", f = "TextField.kt", l = {1569}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f78603a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return T1.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f78603a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f78603a = 1;
                if (T1.u2(T1.this, this) == aVar) {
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

    public T1(boolean z10, boolean z11, k kVar, C6510u5 c6510u5, f0 f0Var, float f10, float f11) {
        this.f78587Q = z10;
        this.f78588T = z11;
        this.f78589U = kVar;
        this.f78590V = f10;
        this.f78591W = f11;
        this.f78594Z = c6510u5;
        this.f78596b0 = f0Var;
        this.f78597c0 = new C1231c<>(new f((this.f78592X && z10) ? f10 : f11), i1.f6770c, null, 12);
        d dVar = new d(new S0.f(), new C3301m0(this, 9));
        r2(dVar);
        this.f78598d0 = dVar;
    }

    public static final Object u2(T1 t9, i iVar) throws Throwable {
        t9.f78592X = false;
        ArrayList arrayList = new ArrayList();
        o0 o0VarC = t9.f78589U.c();
        U1 u9 = new U1(arrayList, t9);
        o0VarC.getClass();
        p129fi.a aVarL = o0.l(o0VarC, u9, iVar);
        return aVarL == p129fi.a.COROUTINE_SUSPENDED ? aVarL : Unit.f62964a;
    }

    @Override // O0.i.c
    public final boolean g2() {
        return false;
    }

    @Override // O0.i.c
    public final void j2() {
        this.f78593Y = C1699g.c(f2(), null, null, new c(null), 3);
        if (this.f78595a0 == null) {
            C6510u5 c6510u5F = this.f78594Z;
            if (c6510u5F == null) {
                B5 b10 = B5.f78004a;
                c6510u5F = B5.f((C6464o0) C5567i.a(this, C6478q0.f79637a), (A0) C5567i.a(this, B0.f67495a));
            }
            long jC = c6510u5F.c(this.f78587Q, this.f78588T, this.f78592X);
            this.f78595a0 = new C1231c<>(new C2558y(jC), C1152a0.f5733a.invoke(C2558y.f(jC)), null, 12);
        }
    }

    public final void v2() {
        C1699g.c(f2(), null, null, new a(null), 3);
        C1699g.c(f2(), null, null, new b(null), 3);
    }
}
