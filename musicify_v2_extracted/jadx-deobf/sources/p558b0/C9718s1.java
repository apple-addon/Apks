package p558b0;

import kotlin.Unit;
import p149Gj.C1710a;
import p438V0.C6973T;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21233l;
import p993z9.C25771i;

/* JADX INFO: renamed from: b0.s1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9718s1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f35212a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f35213b;

    public /* synthetic */ C9718s1(Object obj, int i10) {
        this.f35212a = i10;
        this.f35213b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f35212a) {
            case 0:
                float[] fArr = ((C6973T) obj).f23504a;
                InterfaceC20458A interfaceC20458A = (InterfaceC20458A) this.f35213b;
                if (interfaceC20458A.mo26998b()) {
                    C1710a.m2899m(interfaceC20458A).mo26993G(interfaceC20458A, fArr);
                }
                break;
            default:
                ((C25771i) this.f35213b).dispose();
                break;
        }
        return Unit.f64582a;
    }
}
