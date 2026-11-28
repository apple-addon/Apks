package W;

import I.AbstractC1262s;
import I.C1250l0;
import I.C1251m;
import I.C1253n;
import I.C1255o;
import I.C1269v0;
import I.T0;
import I.i1;
import Nj.C1699g;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: W.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2644h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Nj.J0 f24509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1253n<Float, C1255o> f24510b;

    /* JADX INFO: renamed from: W.h0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.lazy.layout.LazyLayoutScrollDeltaBetweenPasses$updateScrollDeltaForApproach$2$1", f = "LazyLayoutScrollDeltaBetweenPasses.kt", l = {79}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24511a;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2644h0.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f24511a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                C1253n<Float, C1255o> c1253n = C2644h0.this.f24510b;
                Float f10 = new Float(0.0f);
                C1250l0 c1250l0E = C1251m.e(0.0f, 400.0f, new Float(0.5f), 1);
                this.f24511a = 1;
                if (C1269v0.f(c1253n, f10, c1250l0E, true, null, this, 8) == aVar) {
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

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public C2644h0() {
        T0 t9 = i1.f6768a;
        Object objValueOf = Float.valueOf(0.0f);
        this.f24510b = new C1253n<>(t9, objValueOf, (AbstractC1262s) t9.f6679a.invoke((T) objValueOf), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(float f10, O1.c cVar, Nj.G g10) {
        if (f10 <= cVar.A1(C2646i0.f24516a)) {
            return;
        }
        M0.g gVarA = M0.g.a.a();
        p308oi.l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
        M0.g gVarB = M0.g.a.b(gVarA);
        try {
            float fFloatValue = ((Number) this.f24510b.f6803b.getValue()).floatValue();
            Nj.J0 j10 = this.f24509a;
            if (j10 != null) {
                j10.a(null);
            }
            C1253n<Float, C1255o> c1253n = this.f24510b;
            if (c1253n.f6807f) {
                this.f24510b = Gj.p.e(c1253n, fFloatValue - f10, 0.0f, 30);
            } else {
                this.f24510b = new C1253n<>(i1.f6768a, Float.valueOf(-f10), null, 60);
            }
            this.f24509a = C1699g.c(g10, null, null, new a(null), 3);
            Unit unit = Unit.f62964a;
        } finally {
            M0.g.a.d(gVarA, gVarB, lVarE);
        }
    }
}
