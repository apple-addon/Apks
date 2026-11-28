package p731k8;

import kotlin.Unit;
import p710j8.C19329C;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: k8.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C19806j0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f64003a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f64004b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f64005c;

    public /* synthetic */ C19806j0(Object obj, int i10, Object obj2) {
        this.f64003a = i10;
        this.f64004b = obj;
        this.f64005c = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f64003a) {
            case 0:
                ((InterfaceC25623t0) this.f64004b).setValue(Boolean.FALSE);
                ((InterfaceC21222a) this.f64005c).invoke();
                break;
            default:
                ((InterfaceC21233l) this.f64004b).invoke((C19329C) this.f64005c);
                break;
        }
        return Unit.f64582a;
    }
}
