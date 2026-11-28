package p171I0;

import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p170I.C2098c;
import p234L0.C3408a;
import p438V0.AbstractC6983b0;
import p438V0.C7009q;
import p438V0.InterfaceC6967M;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: I0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2168a implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7015a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7016b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f7017c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f7018d;

    public /* synthetic */ C2168a(Object obj, Object obj2, Object obj3, int i10) {
        this.f7015a = i10;
        this.f7016b = obj;
        this.f7017c = obj2;
        this.f7018d = obj3;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f7015a) {
            case 0:
                final InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) this.f7018d;
                InterfaceC9141K interfaceC9141K = new InterfaceC9141K() { // from class: I0.b
                    @Override // androidx.lifecycle.InterfaceC9141K
                    public final void onChanged(Object obj2) {
                        interfaceC25623t0.setValue(obj2);
                    }
                };
                InterfaceC9131C interfaceC9131C = (InterfaceC9131C) this.f7017c;
                AbstractC9138H abstractC9138H = (AbstractC9138H) this.f7016b;
                abstractC9138H.observe(interfaceC9131C, interfaceC9141K);
                return new C2170c(abstractC9138H, 0, interfaceC9141K);
            default:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9342L((AbstractC6983b0) this.f7016b);
                C2098c c2098c = (C2098c) this.f7017c;
                float fFloatValue = ((Number) c2098c.m3481d()).floatValue();
                List list = (List) this.f7018d;
                graphicsLayer.mo9355r0(C3408a.m5308m(fFloatValue, list, 1.0f));
                graphicsLayer.mo9351f1(C3408a.m5308m(((Number) c2098c.m3481d()).floatValue(), list, 1.0f));
                graphicsLayer.mo9357y0(C7009q.m9456a(0.5f, 0.0f));
                graphicsLayer.mo9346P(1);
                return Unit.f64582a;
        }
    }
}
