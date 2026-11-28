package p757m1;

import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: m1.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20539q extends AbstractC19983n implements InterfaceC21237p<AbstractC20556y0.a, Float, Float> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20541r[] f66646a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20539q(C20541r[] c20541rArr) {
        super(2);
        this.f66646a = c20541rArr;
    }

    @Override // p803oi.InterfaceC21237p
    public final Float invoke(AbstractC20556y0.a aVar, Float f10) {
        return Float.valueOf(C20471G0.m27017a(aVar, false, this.f66646a, f10.floatValue()));
    }
}
