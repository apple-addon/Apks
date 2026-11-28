package I0;

import I.C1231c;
import V0.C2551q;
import V0.M;
import V0.b0;
import androidx.lifecycle.C;
import androidx.lifecycle.H;
import androidx.lifecycle.K;
import java.util.List;
import kotlin.Unit;
import p308oi.l;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6950d;

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, int i10) {
        this.f6947a = i10;
        this.f6948b = obj;
        this.f6949c = obj2;
        this.f6950d = obj3;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f6947a) {
            case 0:
                final InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) this.f6950d;
                K k10 = new K() { // from class: I0.b
                    @Override // androidx.lifecycle.K
                    public final void onChanged(Object obj2) {
                        interfaceC7000t0.setValue(obj2);
                    }
                };
                C c10 = (C) this.f6949c;
                H h3 = (H) this.f6948b;
                h3.observe(c10, k10);
                return new c(h3, 0, k10);
            default:
                M graphicsLayer = (M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.L((b0) this.f6948b);
                C1231c c1231c = (C1231c) this.f6949c;
                float fFloatValue = ((Number) c1231c.d()).floatValue();
                List list = (List) this.f6950d;
                graphicsLayer.r0(L0.a.m(fFloatValue, list, 1.0f));
                graphicsLayer.f1(L0.a.m(((Number) c1231c.d()).floatValue(), list, 1.0f));
                graphicsLayer.y0(C2551q.a(0.5f, 0.0f));
                graphicsLayer.P(1);
                return Unit.f62964a;
        }
    }
}
