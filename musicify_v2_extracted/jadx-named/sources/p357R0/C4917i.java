package p357R0;

import kotlin.jvm.internal.AbstractC19983n;
import p424U5.C6623G;
import p740l0.C20067g1;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: R0.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4917i extends AbstractC19983n implements InterfaceC21233l<C4912d, InterfaceC4919k> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6623G f16505a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20067g1 f16506b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4917i(C6623G c6623g, C20067g1 c20067g1) {
        super(1);
        this.f16505a = c6623g;
        this.f16506b = c20067g1;
    }

    @Override // p803oi.InterfaceC21233l
    public final InterfaceC4919k invoke(C4912d c4912d) {
        if (((Boolean) this.f16505a.invoke(c4912d)).booleanValue()) {
            return this.f16506b;
        }
        return null;
    }
}
