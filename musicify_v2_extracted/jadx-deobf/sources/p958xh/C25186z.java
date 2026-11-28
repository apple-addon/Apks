package p958xh;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p757m1.AbstractC20556y0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p837qi.C22829a;

/* JADX INFO: renamed from: xh.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25186z extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21222a<Float> f85991a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f85992b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC20556y0 f85993c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC20556y0 f85994d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f85995e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AbstractC20556y0 f85996f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC20556y0 f85997g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25186z(InterfaceC21222a<Float> interfaceC21222a, int i10, AbstractC20556y0 abstractC20556y0, AbstractC20556y0 abstractC20556y1, int i11, AbstractC20556y0 abstractC20556y2, AbstractC20556y0 abstractC20556y3) {
        super(1);
        this.f85991a = interfaceC21222a;
        this.f85992b = i10;
        this.f85993c = abstractC20556y0;
        this.f85994d = abstractC20556y1;
        this.f85995e = i11;
        this.f85996f = abstractC20556y2;
        this.f85997g = abstractC20556y3;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(AbstractC20556y0.a aVar) {
        AbstractC20556y0.a layout = aVar;
        C19981l.m26525g(layout, "$this$layout");
        int iM29134b = C22829a.m29134b(this.f85991a.invoke().floatValue());
        AbstractC20556y0 abstractC20556y0 = this.f85993c;
        int i10 = abstractC20556y0.f66670a;
        int i11 = this.f85992b;
        int iMax = Integer.max(0, (i11 - i10) / 2);
        AbstractC20556y0 abstractC20556y1 = this.f85994d;
        int i12 = (i11 - abstractC20556y1.f66670a) / 2;
        float f10 = abstractC20556y1.f66671b * 2.0f;
        int i13 = this.f85995e;
        int i14 = ((float) (i13 - iM29134b)) < Math.min(f10, ((float) i13) * 0.3f) ? iM29134b - abstractC20556y1.f66671b : i13 - abstractC20556y1.f66671b;
        AbstractC20556y0.a.m27088k(layout, this.f85996f, 0, 0);
        AbstractC20556y0 abstractC20556y2 = this.f85997g;
        if (abstractC20556y2 != null) {
            AbstractC20556y0.a.m27088k(layout, abstractC20556y2, 0, 0);
        }
        AbstractC20556y0.a.m27088k(layout, abstractC20556y0, iMax, iM29134b);
        AbstractC20556y0.a.m27088k(layout, abstractC20556y1, i12, i14);
        return Unit.f64582a;
    }
}
