package p397t7;

import V0.C2551q;
import V0.M;
import kotlin.Unit;
import p308oi.a;
import p308oi.l;
import p447w1.C6556k;
import p447w1.H;
import p447w1.L;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f76115b;

    public /* synthetic */ c(int i10, a aVar) {
        this.f76114a = i10;
        this.f76115b = aVar;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f76114a) {
            case 0:
                M graphicsLayer = (M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                b bVar = (b) this.f76115b.invoke();
                graphicsLayer.F(bVar.f76110a);
                float f10 = bVar.f76111b;
                graphicsLayer.r0(f10);
                graphicsLayer.f1(f10);
                graphicsLayer.y0(C2551q.a(0.5f, 0.0f));
                break;
            default:
                L l = (L) obj;
                Object objInvoke = this.f76115b.invoke();
                if (Float.isNaN(((Number) objInvoke).floatValue())) {
                    objInvoke = null;
                }
                Float f11 = (Float) objInvoke;
                H.m(l, new C6556k(f11 != null ? f11.floatValue() : 0.0f, new p425ui.a(0.0f, 1.0f), 0));
                break;
        }
        return Unit.f62964a;
    }
}
