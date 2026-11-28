package p377S;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p294O0.C4276e;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: S.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS/e0;", "Lo1/Y;", "LS/f0;", "foundation-layout"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class C5585e0 extends AbstractC20986Y<C5588f0> {

    /* JADX INFO: renamed from: a */
    public final C4276e.a f18989a;

    public C5585e0(C4276e.a aVar) {
        this.f18989a = aVar;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C5588f0 c5588f0 = new C5588f0();
        c5588f0.f18997L = this.f18989a;
        return c5588f0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        ((C5588f0) cVar).f18997L = this.f18989a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C5585e0 c5585e0 = obj instanceof C5585e0 ? (C5585e0) obj : null;
        if (c5585e0 == null) {
            return false;
        }
        return C19981l.m26521c(this.f18989a, c5585e0.f18989a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f18989a.f14539a);
    }
}
