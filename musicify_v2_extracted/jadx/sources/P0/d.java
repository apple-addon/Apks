package P0;

import kotlin.Unit;
import p291o1.E;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.n implements p308oi.r<Integer, Integer, Integer, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f15261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E f15262b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(b bVar, E e10) {
        super(4);
        this.f15261a = bVar;
        this.f15262b = e10;
    }

    @Override // p308oi.r
    public final Unit invoke(Integer num, Integer num2, Integer num3, Integer num4) {
        int iIntValue = num.intValue();
        int iIntValue2 = num2.intValue();
        int iIntValue3 = num3.intValue();
        int iIntValue4 = num4.intValue();
        b bVar = this.f15261a;
        bVar.f15254f.set(iIntValue, iIntValue2, iIntValue3, iIntValue4);
        int i10 = this.f15262b.f66480b;
        q qVar = bVar.f15249a;
        qVar.f15276a.requestAutofill(bVar.f15251c, i10, bVar.f15254f);
        return Unit.f62964a;
    }
}
