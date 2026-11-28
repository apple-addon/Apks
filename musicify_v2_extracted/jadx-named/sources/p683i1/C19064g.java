package p683i1;

import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19964F;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: i1.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19064g extends AbstractC19983n implements InterfaceC21233l<AbstractC19065h, Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19964F<AbstractC19065h> f61054a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19064g(C19964F<AbstractC19065h> c19964f) {
        super(1);
        this.f61054a = c19964f;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, i1.h, java.lang.Object] */
    @Override // p803oi.InterfaceC21233l
    public final Boolean invoke(AbstractC19065h abstractC19065h) {
        AbstractC19065h abstractC19065h2 = abstractC19065h;
        C19964F<AbstractC19065h> c19964f = this.f61054a;
        AbstractC19065h abstractC19065h3 = c19964f.f64587a;
        if (abstractC19065h3 == null && abstractC19065h2.f61057Q) {
            c19964f.f64587a = abstractC19065h2;
        } else if (abstractC19065h3 != null) {
            abstractC19065h2.getClass();
        }
        return Boolean.TRUE;
    }
}
