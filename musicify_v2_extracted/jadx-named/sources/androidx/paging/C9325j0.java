package androidx.paging;

import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p902ui.C23535f;

/* JADX INFO: renamed from: androidx.paging.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9325j0 extends AbstractC19983n implements InterfaceC21233l<C9333n0<Object>, Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23535f f33275a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9325j0(C23535f c23535f) {
        super(1);
        this.f33275a = c23535f;
    }

    @Override // p803oi.InterfaceC21233l
    public final Boolean invoke(C9333n0<Object> c9333n0) {
        C9333n0<Object> stash = c9333n0;
        C19981l.m26525g(stash, "stash");
        boolean z10 = false;
        for (int i10 : stash.f33326a) {
            if (this.f33275a.m29857g(i10)) {
                z10 = true;
                break;
            }
        }
        return Boolean.valueOf(z10);
    }
}
