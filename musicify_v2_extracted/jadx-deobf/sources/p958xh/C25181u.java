package p958xh;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: xh.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25181u extends AbstractC19983n implements InterfaceC21233l<C25159Z<Object>, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C25156W<Object> f85955a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25181u(C25156W<Object> c25156w) {
        super(1);
        this.f85955a = c25156w;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C25159Z<Object> c25159z) {
        C25159Z<Object> DraggableAnchors = c25159z;
        C19981l.m26525g(DraggableAnchors, "$this$DraggableAnchors");
        for (Map.Entry entry : this.f85955a.f85847d.entrySet()) {
            DraggableAnchors.f85851a.put(entry.getKey(), Float.valueOf(((Number) entry.getValue()).floatValue()));
        }
        return Unit.f64582a;
    }
}
