package p242la;

import I.C1231c;
import V0.M;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: renamed from: la.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5387x implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1231c f64223b;

    public /* synthetic */ C5387x(C1231c c1231c, int i10) {
        this.f64222a = i10;
        this.f64223b = c1231c;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        M graphicsLayer = (M) obj;
        switch (this.f64222a) {
            case 0:
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.F(((Number) this.f64223b.d()).floatValue());
                break;
            default:
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.F(((Number) this.f64223b.d()).floatValue());
                break;
        }
        return Unit.f62964a;
    }
}
