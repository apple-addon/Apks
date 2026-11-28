package p020Ak;

import androidx.paging.C9314e;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Ak.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0200r extends AbstractC19983n implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f660a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f661b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0200r(Object obj, int i10) {
        super(1);
        this.f660a = i10;
        this.f661b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f660a) {
            case 0:
                ((InterfaceC0186d) this.f661b).cancel();
                break;
            default:
                ((C9314e) this.f661b).f33208b.mo7104a(null);
                break;
        }
        return Unit.f64582a;
    }
}
