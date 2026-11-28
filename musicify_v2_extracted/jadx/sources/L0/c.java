package L0;

import E1.L;
import kotlin.Unit;
import p506z0.C0;
import p506z0.InterfaceC7000t0;
import p506z0.t1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11316a;

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11316a) {
            case 0:
                w wVar = (w) obj;
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) obj2;
                if (!(interfaceC7000t0 instanceof M0.o)) {
                    throw new IllegalArgumentException("If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()");
                }
                M0.o oVar = (M0.o) interfaceC7000t0;
                Object objInvoke = ((p308oi.p) L.f3070d.f11356a).invoke(wVar, oVar.getValue());
                if (objInvoke == null) {
                    return null;
                }
                t1 t1VarB = oVar.b();
                kotlin.jvm.internal.l.e(t1VarB, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<kotlin.Any?>");
                return new C0(objInvoke, t1VarB);
            default:
                ((p236l3.a) obj).f63407d = (X2.s) obj2;
                return Unit.f62964a;
        }
    }
}
