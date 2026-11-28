package p663h1;

import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19964F;
import p786o1.InterfaceC20971L0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: h1.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18868h extends AbstractC19983n implements InterfaceC21233l<Object, Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19964F<Object> f60593a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18868h(C19964F<Object> c19964f) {
        super(1);
        this.f60593a = c19964f;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, o1.L0, o1.j] */
    @Override // p803oi.InterfaceC21233l
    public final Boolean invoke(Object obj) {
        boolean z10;
        ?? r10 = (InterfaceC20971L0) obj;
        if (r10.mo6438g().f14548H) {
            this.f60593a.f64587a = r10;
            z10 = false;
        } else {
            z10 = true;
        }
        return Boolean.valueOf(z10);
    }
}
