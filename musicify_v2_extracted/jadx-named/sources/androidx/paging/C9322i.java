package androidx.paging;

import kotlin.jvm.internal.AbstractC19983n;
import p292Nj.AbstractC4044C;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: androidx.paging.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9322i extends AbstractC19983n implements InterfaceC21222a<AbstractC9309b0<Object, Object>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC4044C f33259a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC9320h.b<Object, Object> f33260b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9322i(AbstractC4044C abstractC4044C, AbstractC9320h.b<Object, Object> bVar) {
        super(0);
        this.f33259a = abstractC4044C;
        this.f33260b = bVar;
    }

    @Override // p803oi.InterfaceC21222a
    public final AbstractC9309b0<Object, Object> invoke() {
        return new C9342u(this.f33259a, this.f33260b.mo10791a());
    }
}
