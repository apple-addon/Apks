package p252m1;

import kotlin.jvm.internal.n;
import p308oi.p;

/* JADX INFO: renamed from: m1.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5465q extends n implements p<y0.a, Float, Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r[] f64995a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5465q(r[] rVarArr) {
        super(2);
        this.f64995a = rVarArr;
    }

    @Override // p308oi.p
    public final Float invoke(y0.a aVar, Float f10) {
        return Float.valueOf(G0.a(aVar, false, this.f64995a, f10.floatValue()));
    }
}
