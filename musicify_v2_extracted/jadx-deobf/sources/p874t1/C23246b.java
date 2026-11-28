package p874t1;

import kotlin.jvm.internal.AbstractC19983n;
import p234L0.C3408a;
import p295O1.C4299m;
import p419U0.C6544d;
import p786o1.AbstractC20995d0;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: t1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23246b extends AbstractC19983n implements InterfaceC21222a<C6544d> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21222a<C6544d> f77559a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC20995d0 f77560b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23246b(InterfaceC21222a interfaceC21222a, AbstractC20995d0 abstractC20995d0) {
        super(0);
        this.f77559a = interfaceC21222a;
        this.f77560b = abstractC20995d0;
    }

    @Override // p803oi.InterfaceC21222a
    public final C6544d invoke() {
        C6544d c6544dInvoke;
        InterfaceC21222a<C6544d> interfaceC21222a = this.f77559a;
        if (interfaceC21222a != null && (c6544dInvoke = interfaceC21222a.invoke()) != null) {
            return c6544dInvoke;
        }
        AbstractC20995d0 abstractC20995d0 = this.f77560b;
        if (!abstractC20995d0.mo27548n1().f14548H) {
            abstractC20995d0 = null;
        }
        if (abstractC20995d0 != null) {
            return C3408a.m5300e(0L, C4299m.m6495c(abstractC20995d0.f66672c));
        }
        return null;
    }
}
