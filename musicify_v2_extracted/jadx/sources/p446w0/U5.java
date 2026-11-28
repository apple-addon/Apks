package p446w0;

import I.C1231c;
import I.C1255o;
import I.E;
import I.InterfaceC1249l;
import Nj.C1699g;
import Nj.G;
import O0.i;
import Q.j;
import Q.k;
import Q.m;
import Qj.InterfaceC1833h;
import Qj.o0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.l;
import p020ai.r;
import p024b0.C2986a;
import p042bi.y;
import p150gi.e;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.Z;
import p252m1.y0;
import p291o1.B;
import p291o1.C5571k;
import p308oi.p;
import p486y0.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U5 extends i.c implements B {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public k f78645L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f78646M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public E<Float> f78647Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f78648T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public C1231c<Float, C1255o> f78649U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public C1231c<Float, C1255o> f78650V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f78651W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public float f78652X;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.material3.ThumbNode$measure$1", f = "Switch.kt", l = {BR.lineSpacing}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f78653a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f78655c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f78655c = f10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return U5.this.new a(this.f78655c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f78653a;
            if (i10 == 0) {
                r.b(obj);
                U5 u9 = U5.this;
                C1231c<Float, C1255o> c1231c = u9.f78650V;
                if (c1231c != null) {
                    Float f10 = new Float(this.f78655c);
                    InterfaceC1249l interfaceC1249l = u9.f78648T ? C6503t5.f79777f : u9.f78647Q;
                    this.f78653a = 1;
                    obj = C1231c.c(c1231c, f10, interfaceC1249l, null, this, 12);
                    if (obj == aVar) {
                        return aVar;
                    }
                }
                return Unit.f62964a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.material3.ThumbNode$measure$2", f = "Switch.kt", l = {BR.lyrics}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f78656a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f78658c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f10, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f78658c = f10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return U5.this.new b(this.f78658c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f78656a;
            if (i10 == 0) {
                r.b(obj);
                U5 u9 = U5.this;
                C1231c<Float, C1255o> c1231c = u9.f78649U;
                if (c1231c != null) {
                    Float f10 = new Float(this.f78658c);
                    InterfaceC1249l interfaceC1249l = u9.f78648T ? C6503t5.f79777f : u9.f78647Q;
                    this.f78656a = 1;
                    obj = C1231c.c(c1231c, f10, interfaceC1249l, null, this, 12);
                    if (obj == aVar) {
                        return aVar;
                    }
                }
                return Unit.f62964a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.material3.ThumbNode$onAttach$1", f = "Switch.kt", l = {BR.isFollowButtonInactive}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f78659a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ D f78661a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ U5 f78662b;

            public a(D d10, U5 u9) {
                this.f78661a = d10;
                this.f78662b = u9;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                j jVar = (j) obj;
                boolean z10 = jVar instanceof m.b;
                D d10 = this.f78661a;
                if (z10) {
                    d10.f62967a++;
                } else if ((jVar instanceof m.c) || (jVar instanceof m.a)) {
                    d10.f62967a--;
                }
                boolean z11 = d10.f62967a > 0;
                U5 u9 = this.f78662b;
                if (u9.f78648T != z11) {
                    u9.f78648T = z11;
                    C5571k.g(u9).P();
                }
                return Unit.f62964a;
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return U5.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f78659a;
            if (i10 == 0) {
                r.b(obj);
                D d10 = new D();
                U5 u9 = U5.this;
                o0 o0VarC = u9.f78645L.c();
                a aVar2 = new a(d10, u9);
                this.f78659a = 1;
                o0VarC.getClass();
                if (o0.l(o0VarC, aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    public U5() {
        throw null;
    }

    @Override // O0.i.c
    public final boolean g2() {
        return false;
    }

    @Override // O0.i.c
    public final void j2() {
        C1699g.c(f2(), null, null, new c(null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, Z z10, long j10) {
        float f10;
        boolean z11 = (z10.f(O1.a.h(j10)) == 0 || z10.x(O1.a.g(j10)) == 0) ? false : true;
        if (this.f78648T) {
            f10 = Q.f84335n;
        } else {
            f10 = (z11 || this.f78646M) ? C6503t5.f79772a : C6503t5.f79773b;
        }
        float fA1 = interfaceC5440d0.A1(f10);
        C1231c<Float, C1255o> c1231c = this.f78650V;
        int iFloatValue = (int) (c1231c != null ? c1231c.d().floatValue() : fA1);
        if (!((iFloatValue >= 0) & (iFloatValue >= 0))) {
            O1.i.a("width and height must be >= 0");
        }
        y0 y0VarZ = z10.z(O1.b.h(iFloatValue, iFloatValue, iFloatValue, iFloatValue));
        float fA2 = interfaceC5440d0.A1((C6503t5.f79775d - interfaceC5440d0.r1(fA1)) / 2.0f);
        float fA3 = interfaceC5440d0.A1((C6503t5.f79774c - C6503t5.f79772a) - C6503t5.f79776e);
        boolean z12 = this.f78648T;
        if (z12 && this.f78646M) {
            fA2 = fA3 - interfaceC5440d0.A1(Q.f84342u);
        } else if (z12 && !this.f78646M) {
            fA2 = interfaceC5440d0.A1(Q.f84342u);
        } else if (this.f78646M) {
            fA2 = fA3;
        }
        C1231c<Float, C1255o> c1231c2 = this.f78650V;
        if (!l.b(c1231c2 != null ? (Float) c1231c2.f6719e.getValue() : null, fA1)) {
            C1699g.c(f2(), null, null, new a(fA1, null), 3);
        }
        C1231c<Float, C1255o> c1231c3 = this.f78649U;
        if (!l.b(c1231c3 != null ? (Float) c1231c3.f6719e.getValue() : null, fA2)) {
            C1699g.c(f2(), null, null, new b(fA2, null), 3);
        }
        if (Float.isNaN(this.f78652X) && Float.isNaN(this.f78651W)) {
            this.f78652X = fA1;
            this.f78651W = fA2;
        }
        return interfaceC5440d0.G0(iFloatValue, iFloatValue, y.f36259a, new C2986a(y0VarZ, this, fA2));
    }
}
