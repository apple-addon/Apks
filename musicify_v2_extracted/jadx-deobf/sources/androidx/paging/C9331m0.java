package androidx.paging;

import kotlin.jvm.internal.C19981l;
import p292Nj.AbstractC4044C;
import p292Nj.InterfaceC4052G;

/* JADX INFO: renamed from: androidx.paging.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9331m0<T> extends AbstractC9299T<T> {

    /* JADX INFO: renamed from: l */
    public final AbstractC9299T<T> f33320l;

    /* JADX INFO: renamed from: x */
    public final boolean f33321x;

    /* JADX INFO: renamed from: y */
    public final boolean f33322y;

    /* JADX WARN: Illegal instructions before constructor call */
    public C9331m0(AbstractC9299T<T> pagedList) {
        C19981l.m26525g(pagedList, "pagedList");
        AbstractC9309b0<?, T> abstractC9309b0Mo13165n = pagedList.mo13165n();
        InterfaceC4052G interfaceC4052G = pagedList.f33102b;
        AbstractC4044C abstractC4044C = pagedList.f33103c;
        C9301V<T> c9301v = pagedList.f33104d;
        c9301v.getClass();
        super(abstractC9309b0Mo13165n, interfaceC4052G, abstractC4044C, new C9301V(c9301v), pagedList.f33105e);
        this.f33320l = pagedList;
        this.f33321x = true;
        this.f33322y = true;
    }

    @Override // androidx.paging.AbstractC9299T
    /* JADX INFO: renamed from: e */
    public final void mo13162e(C9308b callback) {
        C19981l.m26525g(callback, "callback");
    }

    @Override // androidx.paging.AbstractC9299T
    /* JADX INFO: renamed from: g */
    public final Object mo13164g() {
        return this.f33320l.mo13164g();
    }

    @Override // androidx.paging.AbstractC9299T
    /* JADX INFO: renamed from: q */
    public final boolean mo13166q() {
        return this.f33322y;
    }

    @Override // androidx.paging.AbstractC9299T
    /* JADX INFO: renamed from: r */
    public final boolean mo13167r() {
        return this.f33321x;
    }

    @Override // androidx.paging.AbstractC9299T
    /* JADX INFO: renamed from: u */
    public final void mo13169u(int i10) {
    }
}
