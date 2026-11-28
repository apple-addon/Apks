package p757m1;

import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: m1.R0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20492R0 extends AbstractC19983n implements InterfaceC21237p<AbstractC20556y0.a, Float, Float> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20496T0[] f66553a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20492R0(C20496T0[] c20496t0Arr) {
        super(2);
        this.f66553a = c20496t0Arr;
    }

    @Override // p803oi.InterfaceC21237p
    public final Float invoke(AbstractC20556y0.a aVar, Float f10) {
        return Float.valueOf(C20471G0.m27017a(aVar, true, this.f66553a, f10.floatValue()));
    }
}
