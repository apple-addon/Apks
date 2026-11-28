package O;

import I.C1247k;
import I.C1253n;
import I.C1269v0;
import I.InterfaceC1274y;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2", f = "Scrollable.kt", l = {1048}, m = "invokeSuspend", v = 1)
public final class B extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Float>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.C f13700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1253n f13701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f13703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C f13704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1.a f13705f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(float f10, C c10, i1.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f13703d = f10;
        this.f13704e = c10;
        this.f13705f = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new B(this.f13703d, this.f13704e, this.f13705f, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Float> continuation) {
        return ((B) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        float f10;
        C1253n c1253n;
        kotlin.jvm.internal.C c10;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f13702c;
        if (i10 == 0) {
            p020ai.r.b(obj);
            f10 = this.f13703d;
            if (Math.abs(f10) > 1.0f) {
                final kotlin.jvm.internal.C c11 = new kotlin.jvm.internal.C();
                c11.f62966a = f10;
                final kotlin.jvm.internal.C c12 = new kotlin.jvm.internal.C();
                C1253n c1253nB = Gj.p.b(0.0f, f10, 28);
                try {
                    final C c13 = this.f13704e;
                    InterfaceC1274y<Float> interfaceC1274y = c13.f13712a;
                    final i1.a aVar2 = this.f13705f;
                    p308oi.l lVar = new p308oi.l() { // from class: O.A
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p308oi.l
                        public final Object invoke(Object obj2) {
                            C1247k c1247k = (C1247k) obj2;
                            float fFloatValue = ((Number) c1247k.f6784e.getValue()).floatValue();
                            kotlin.jvm.internal.C c14 = c12;
                            float f11 = fFloatValue - c14.f62966a;
                            float fC = aVar2.c(f11);
                            c14.f62966a = ((Number) c1247k.f6784e.getValue()).floatValue();
                            c11.f62966a = ((Number) c1247k.f6780a.b().invoke(c1247k.f6785f)).floatValue();
                            if (Math.abs(f11 - fC) > 0.5f) {
                                c1247k.a();
                            }
                            c13.getClass();
                            return Unit.f62964a;
                        }
                    };
                    this.f13700a = c11;
                    this.f13701b = c1253nB;
                    this.f13702c = 1;
                    if (C1269v0.d(c1253nB, interfaceC1274y, false, lVar, this) == aVar) {
                        return aVar;
                    }
                    c10 = c11;
                    f10 = c10.f62966a;
                } catch (CancellationException unused) {
                    c1253n = c1253nB;
                    c10 = c11;
                    c10.f62966a = ((Number) c1253n.d()).floatValue();
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1253n = this.f13701b;
            c10 = this.f13700a;
            try {
                p020ai.r.b(obj);
            } catch (CancellationException unused2) {
                c10.f62966a = ((Number) c1253n.d()).floatValue();
            }
            f10 = c10.f62966a;
        }
        return new Float(f10);
    }
}
