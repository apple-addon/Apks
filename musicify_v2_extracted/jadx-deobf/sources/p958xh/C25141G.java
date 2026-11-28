package p958xh;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: xh.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25141G extends AbstractC19983n implements InterfaceC21238q<Integer, Object, Boolean, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21233l<Integer, InterfaceC25158Y<Object>> f85797a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25151Q<Object> f85798b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4052G f85799c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25141G(InterfaceC4052G interfaceC4052G, InterfaceC21233l interfaceC21233l, C25151Q c25151q) {
        super(3);
        this.f85797a = interfaceC21233l;
        this.f85798b = c25151q;
        this.f85799c = interfaceC4052G;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(Integer num, Object targetValue, Boolean bool) {
        int iIntValue = num.intValue();
        boolean zBooleanValue = bool.booleanValue();
        C19981l.m26525g(targetValue, "targetValue");
        InterfaceC25158Y<Object> newAnchors = this.f85797a.invoke(Integer.valueOf(iIntValue));
        C25151Q<Object> c25151q = this.f85798b;
        if (zBooleanValue) {
            C25175o<Object> c25175o = c25151q.f85825a;
            C19981l.m26525g(c25175o, "<this>");
            InterfaceC4052G interfaceC4052G = this.f85799c;
            C19981l.m26525g(newAnchors, "newAnchors");
            if (!C19981l.m26521c(c25175o.m31301e(), newAnchors)) {
                c25175o.f85936m.setValue(newAnchors);
                C4101g.m6221c(interfaceC4052G, null, null, new C25164d(c25175o, targetValue, null), 3);
            }
        } else {
            c25151q.f85825a.m31306j(newAnchors, targetValue);
        }
        return Unit.f64582a;
    }
}
