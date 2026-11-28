package p731k8;

import kotlin.Unit;
import p710j8.C19329C;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: k8.s1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19838s1 implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21233l<C19329C, Unit> f64131a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19329C f64132b;

    /* JADX WARN: Multi-variable type inference failed */
    public C19838s1(InterfaceC21233l<? super C19329C, Unit> interfaceC21233l, C19329C c19329c) {
        this.f64131a = interfaceC21233l;
        this.f64132b = c19329c;
    }

    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        this.f64131a.invoke(this.f64132b);
        return Unit.f64582a;
    }
}
