package p808p1;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p111F2.C1236a;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: p1.k1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21460k1 extends AbstractC19983n implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC21428a f69629a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewOnAttachStateChangeListenerC21463l1 f69630b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C21457j1 f69631c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21460k1(AbstractC21428a abstractC21428a, ViewOnAttachStateChangeListenerC21463l1 viewOnAttachStateChangeListenerC21463l1, C21457j1 c21457j1) {
        super(0);
        this.f69629a = abstractC21428a;
        this.f69630b = viewOnAttachStateChangeListenerC21463l1;
        this.f69631c = c21457j1;
    }

    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        AbstractC21428a abstractC21428a = this.f69629a;
        abstractC21428a.removeOnAttachStateChangeListener(this.f69630b);
        C1236a.m2156h(abstractC21428a).f3713a.remove(this.f69631c);
        return Unit.f64582a;
    }
}
