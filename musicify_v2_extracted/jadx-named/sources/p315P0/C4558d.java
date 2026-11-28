package p315P0;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p786o1.C20956E;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: P0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4558d extends AbstractC19983n implements InterfaceC21239r<Integer, Integer, Integer, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4556b f15450a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20956E f15451b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4558d(C4556b c4556b, C20956E c20956e) {
        super(4);
        this.f15450a = c4556b;
        this.f15451b = c20956e;
    }

    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(Integer num, Integer num2, Integer num3, Integer num4) {
        int iIntValue = num.intValue();
        int iIntValue2 = num2.intValue();
        int iIntValue3 = num3.intValue();
        int iIntValue4 = num4.intValue();
        C4556b c4556b = this.f15450a;
        c4556b.f15443f.set(iIntValue, iIntValue2, iIntValue3, iIntValue4);
        int i10 = this.f15451b.f68149b;
        C4571q c4571q = c4556b.f15438a;
        c4571q.f15465a.requestAutofill(c4556b.f15440c, i10, c4556b.f15443f);
        return Unit.f64582a;
    }
}
