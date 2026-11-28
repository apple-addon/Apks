package p377S;

import kotlin.Metadata;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: S.n1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS/n1;", "Lo1/Y;", "LS/p1;", "foundation-layout"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C5613n1 extends AbstractC20986Y<C5619p1> {

    /* JADX INFO: renamed from: a */
    public final float f19065a;

    /* JADX INFO: renamed from: b */
    public final float f19066b;

    public C5613n1(float f10, float f11) {
        this.f19065a = f10;
        this.f19066b = f11;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C5619p1 c5619p1 = new C5619p1();
        c5619p1.f19075L = this.f19065a;
        c5619p1.f19076M = this.f19066b;
        return c5619p1;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C5619p1 c5619p1 = (C5619p1) cVar;
        c5619p1.f19075L = this.f19065a;
        c5619p1.f19076M = this.f19066b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5613n1)) {
            return false;
        }
        C5613n1 c5613n1 = (C5613n1) obj;
        return C4292f.m6472e(this.f19065a, c5613n1.f19065a) && C4292f.m6472e(this.f19066b, c5613n1.f19066b);
    }

    public final int hashCode() {
        return Float.hashCode(this.f19066b) + (Float.hashCode(this.f19065a) * 31);
    }
}
