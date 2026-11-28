package p377S;

import kotlin.Metadata;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: S.x0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS/x0;", "Lo1/Y;", "LS/y0;", "foundation-layout"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class C5642x0 extends AbstractC20986Y<C5645y0> {

    /* JADX INFO: renamed from: a */
    public final float f19132a;

    /* JADX INFO: renamed from: b */
    public final boolean f19133b;

    public C5642x0(float f10, boolean z10) {
        this.f19132a = f10;
        this.f19133b = z10;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C5645y0 c5645y0 = new C5645y0();
        c5645y0.f19141L = this.f19132a;
        c5645y0.f19142M = this.f19133b;
        return c5645y0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C5645y0 c5645y0 = (C5645y0) cVar;
        c5645y0.f19141L = this.f19132a;
        c5645y0.f19142M = this.f19133b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C5642x0 c5642x0 = obj instanceof C5642x0 ? (C5642x0) obj : null;
        return c5642x0 != null && this.f19132a == c5642x0.f19132a && this.f19133b == c5642x0.f19133b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f19133b) + (Float.hashCode(this.f19132a) * 31);
    }
}
