package androidx.paging;

import bi.C10083v;
import kotlin.jvm.internal.AbstractC19983n;
import p402T4.C6288G;
import p402T4.EnumC6285D;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: androidx.paging.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9347z extends AbstractC19983n implements InterfaceC21222a<AbstractC9281C.b<Object>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6288G<Object> f33383a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9347z(C6288G<Object> c6288g) {
        super(0);
        this.f33383a = c6288g;
    }

    @Override // p803oi.InterfaceC21222a
    public final AbstractC9281C.b<Object> invoke() {
        AbstractC9281C abstractC9281C = (AbstractC9281C) C10083v.m14448d0(this.f33383a.f21113b.f33207a.f33276a.m13215b());
        if (abstractC9281C == null || !(abstractC9281C instanceof AbstractC9281C.b)) {
            return null;
        }
        AbstractC9281C.b<Object> bVar = (AbstractC9281C.b) abstractC9281C;
        if (bVar.f32952a == EnumC6285D.REFRESH) {
            return bVar;
        }
        return null;
    }
}
