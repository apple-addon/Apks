package p358R1;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19964F;
import p757m1.C20554x0;
import p757m1.InterfaceC20552w0;
import p786o1.C21004i;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: R1.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4936o extends AbstractC19983n implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19964F<InterfaceC20552w0> f16620a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4935n f16621b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4936o(C19964F<InterfaceC20552w0> c19964f, C4935n c4935n) {
        super(0);
        this.f16620a = c19964f;
        this.f16621b = c4935n;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        this.f16620a.f64587a = C21004i.m27763a(this.f16621b, C20554x0.f66664a);
        return Unit.f64582a;
    }
}
