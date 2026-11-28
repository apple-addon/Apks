package p958xh;

import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p170I.InterfaceC2125l;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: xh.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25170j extends AbstractC19983n implements InterfaceC21233l<Object, C25175o<Object>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21233l<Float, Float> f85895a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a<Float> f85896b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC2125l<Float> f85897c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21233l<Object, Boolean> f85898d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C25170j(InterfaceC21233l<? super Float, Float> interfaceC21233l, InterfaceC21222a<Float> interfaceC21222a, InterfaceC2125l<Float> interfaceC2125l, InterfaceC21233l<Object, Boolean> interfaceC21233l2) {
        super(1);
        this.f85895a = interfaceC21233l;
        this.f85896b = interfaceC21222a;
        this.f85897c = interfaceC2125l;
        this.f85898d = interfaceC21233l2;
    }

    @Override // p803oi.InterfaceC21233l
    public final C25175o<Object> invoke(Object it) {
        C19981l.m26525g(it, "it");
        return new C25175o<>(it, this.f85895a, this.f85896b, this.f85897c, this.f85898d);
    }
}
