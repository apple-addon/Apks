package Sb;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class S2 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f19793b;

    public /* synthetic */ S2(int i10, p308oi.a aVar) {
        this.f19792a = i10;
        this.f19793b = aVar;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f19792a) {
            case 0:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.r(((Number) this.f19793b.invoke()).floatValue());
                break;
            default:
                p024b0.R0 KeyboardActions = (p024b0.R0) obj;
                kotlin.jvm.internal.l.g(KeyboardActions, "$this$KeyboardActions");
                this.f19793b.invoke();
                break;
        }
        return Unit.f62964a;
    }
}
