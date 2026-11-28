package p377S;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;
import p808p1.C21390G0;

/* JADX INFO: renamed from: S.l1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS/l1;", "Lo1/Y;", "LS/m1;", "foundation-layout"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C5607l1 extends AbstractC20986Y<C5610m1> {

    /* JADX INFO: renamed from: a */
    public final C5543L f19045a;

    public C5607l1(C5543L c5543l, C21390G0.a aVar) {
        this.f19045a = c5543l;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C5610m1 c5610m1 = new C5610m1();
        c5610m1.f19054Q = this.f19045a;
        return c5610m1;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C5610m1 c5610m1 = (C5610m1) cVar;
        C5543L c5543l = c5610m1.f19054Q;
        C5543L c5543l2 = this.f19045a;
        if (C19981l.m26521c(c5543l2, c5543l)) {
            return;
        }
        c5610m1.f19054Q = c5543l2;
        c5610m1.mo8219s2();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5607l1) {
            return C19981l.m26521c(((C5607l1) obj).f19045a, this.f19045a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f19045a.hashCode();
    }
}
