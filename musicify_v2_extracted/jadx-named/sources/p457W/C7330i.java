package p457W;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p170I.C2126l0;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: W.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LW/i;", "Lo1/Y;", "LW/j;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final /* data */ class C7330i extends AbstractC20986Y<C7332j> {

    /* JADX INFO: renamed from: a */
    public final C2126l0 f24833a;

    /* JADX INFO: renamed from: b */
    public final C2126l0 f24834b;

    /* JADX INFO: renamed from: c */
    public final C2126l0 f24835c;

    public C7330i(C2126l0 c2126l0, C2126l0 c2126l1, C2126l0 c2126l2) {
        this.f24833a = c2126l0;
        this.f24834b = c2126l1;
        this.f24835c = c2126l2;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C7332j c7332j = new C7332j();
        c7332j.f24837L = this.f24833a;
        c7332j.f24838M = this.f24834b;
        c7332j.f24839Q = this.f24835c;
        return c7332j;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C7332j c7332j = (C7332j) cVar;
        c7332j.f24837L = this.f24833a;
        c7332j.f24838M = this.f24834b;
        c7332j.f24839Q = this.f24835c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7330i)) {
            return false;
        }
        C7330i c7330i = (C7330i) obj;
        return C19981l.m26521c(this.f24833a, c7330i.f24833a) && C19981l.m26521c(this.f24834b, c7330i.f24834b) && C19981l.m26521c(this.f24835c, c7330i.f24835c);
    }

    public final int hashCode() {
        C2126l0 c2126l0 = this.f24833a;
        int iHashCode = (c2126l0 == null ? 0 : c2126l0.hashCode()) * 31;
        C2126l0 c2126l1 = this.f24834b;
        int iHashCode2 = (iHashCode + (c2126l1 == null ? 0 : c2126l1.hashCode())) * 31;
        C2126l0 c2126l2 = this.f24835c;
        return iHashCode2 + (c2126l2 != null ? c2126l2.hashCode() : 0);
    }

    public final String toString() {
        return "LazyLayoutAnimateItemElement(fadeInSpec=" + this.f24833a + ", placementSpec=" + this.f24834b + ", fadeOutSpec=" + this.f24835c + ')';
    }
}
