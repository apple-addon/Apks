package p150H;

import kotlin.jvm.internal.AbstractC19983n;
import p253M0.C3584q;
import p803oi.InterfaceC21233l;
import p984z0.C25549S;
import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: H.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1809i extends AbstractC19983n implements InterfaceC21233l<C25549S, InterfaceC25546Q> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3584q<Object> f5851a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5852b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1827r<Object> f5853c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1809i(C3584q<Object> c3584q, Object obj, C1827r<Object> c1827r) {
        super(1);
        this.f5851a = c3584q;
        this.f5852b = obj;
        this.f5853c = c1827r;
    }

    @Override // p803oi.InterfaceC21233l
    public final InterfaceC25546Q invoke(C25549S c25549s) {
        return new C1807h(this.f5851a, this.f5852b, this.f5853c);
    }
}
