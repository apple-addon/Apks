package p609e;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: e.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18201l extends AbstractC19983n implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ActivityC18198i f58545a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18201l(ActivityC18198i activityC18198i) {
        super(0);
        this.f58545a = activityC18198i;
    }

    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        this.f58545a.reportFullyDrawn();
        return Unit.f64582a;
    }
}
