package p315P0;

import android.graphics.Rect;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: P0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4557c extends AbstractC19983n implements InterfaceC21239r<Integer, Integer, Integer, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4556b f15448a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f15449b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4557c(C4556b c4556b, int i10) {
        super(4);
        this.f15448a = c4556b;
        this.f15449b = i10;
    }

    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(Integer num, Integer num2, Integer num3, Integer num4) {
        int iIntValue = num.intValue();
        int iIntValue2 = num2.intValue();
        int iIntValue3 = num3.intValue();
        int iIntValue4 = num4.intValue();
        C4556b c4556b = this.f15448a;
        C4571q c4571q = c4556b.f15438a;
        c4571q.f15465a.notifyViewEntered(c4556b.f15440c, this.f15449b, new Rect(iIntValue, iIntValue2, iIntValue3, iIntValue4));
        return Unit.f64582a;
    }
}
