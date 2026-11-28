package p357R0;

import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19960B;
import p741l1.C20115a;
import p786o1.C21008k;
import p786o1.EnumC20969K0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: R0.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4915g extends AbstractC19983n implements InterfaceC21233l<C4916h, EnumC20969K0> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4912d f16493a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4916h f16494b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19960B f16495c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4915g(C4912d c4912d, C4916h c4916h, C19960B c19960b) {
        super(1);
        this.f16493a = c4912d;
        this.f16494b = c4916h;
        this.f16495c = c19960b;
    }

    @Override // p803oi.InterfaceC21233l
    public final EnumC20969K0 invoke(C4916h c4916h) {
        C4916h c4916h2 = c4916h;
        if (!c4916h2.f14548H) {
            return EnumC20969K0.SkipSubtreeAndContinueTraversal;
        }
        if (c4916h2.f16499T != null) {
            C20115a.m26657b("DragAndDropTarget self reference must be null at the start of a drag and drop session");
        }
        InterfaceC21233l<C4912d, InterfaceC4919k> interfaceC21233l = c4916h2.f16496L;
        InterfaceC4919k interfaceC4919kInvoke = interfaceC21233l != null ? interfaceC21233l.invoke(this.f16493a) : null;
        c4916h2.f16499T = interfaceC4919kInvoke;
        boolean z10 = interfaceC4919kInvoke != null;
        if (z10) {
            C4916h c4916h3 = this.f16494b;
            c4916h3.getClass();
            C21008k.m27771h(c4916h3).getDragAndDropManager().mo7144a(c4916h2);
        }
        C19960B c19960b = this.f16495c;
        c19960b.f64583a = c19960b.f64583a || z10;
        return EnumC20969K0.ContinueTraversal;
    }
}
