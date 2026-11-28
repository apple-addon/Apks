package P0;

import android.graphics.Rect;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.n implements p308oi.r<Integer, Integer, Integer, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f15259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f15260b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b bVar, int i10) {
        super(4);
        this.f15259a = bVar;
        this.f15260b = i10;
    }

    @Override // p308oi.r
    public final Unit invoke(Integer num, Integer num2, Integer num3, Integer num4) {
        int iIntValue = num.intValue();
        int iIntValue2 = num2.intValue();
        int iIntValue3 = num3.intValue();
        int iIntValue4 = num4.intValue();
        b bVar = this.f15259a;
        q qVar = bVar.f15249a;
        qVar.f15276a.notifyViewEntered(bVar.f15251c, this.f15260b, new Rect(iIntValue, iIntValue2, iIntValue3, iIntValue4));
        return Unit.f62964a;
    }
}
