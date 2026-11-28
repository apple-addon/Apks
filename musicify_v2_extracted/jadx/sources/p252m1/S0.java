package p252m1;

import kotlin.jvm.internal.n;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S0 extends n implements p<y0.a, Float, Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T0[] f64913a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S0(T0[] t0Arr) {
        super(2);
        this.f64913a = t0Arr;
    }

    @Override // p308oi.p
    public final Float invoke(y0.a aVar, Float f10) {
        return Float.valueOf(G0.a(aVar, false, this.f64913a, f10.floatValue()));
    }
}
