package p234L0;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0952L;
import p253M0.InterfaceC3582o;
import p480X2.InterfaceC7616s;
import p743l3.C20120a;
import p803oi.InterfaceC21237p;
import p984z0.C25512C0;
import p984z0.InterfaceC25623t0;
import p984z0.InterfaceC25624t1;

/* JADX INFO: renamed from: L0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3410c implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11442a;

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11442a) {
            case 0:
                InterfaceC3430w interfaceC3430w = (InterfaceC3430w) obj;
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) obj2;
                if (!(interfaceC25623t0 instanceof InterfaceC3582o)) {
                    throw new IllegalArgumentException("If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()");
                }
                InterfaceC3582o interfaceC3582o = (InterfaceC3582o) interfaceC25623t0;
                Object objInvoke = ((InterfaceC21237p) C0952L.f3073d.f11482a).invoke(interfaceC3430w, interfaceC3582o.getValue());
                if (objInvoke == null) {
                    return null;
                }
                InterfaceC25624t1 interfaceC25624t1Mo5551b = interfaceC3582o.mo5551b();
                C19981l.m26523e(interfaceC25624t1Mo5551b, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<kotlin.Any?>");
                return new C25512C0(objInvoke, interfaceC25624t1Mo5551b);
            default:
                ((C20120a) obj).f65031d = (InterfaceC7616s) obj2;
                return Unit.f64582a;
        }
    }
}
