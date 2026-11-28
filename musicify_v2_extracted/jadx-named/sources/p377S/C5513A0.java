package p377S;

import kotlin.Metadata;
import p118F9.C1361g;
import p179I8.C2316a;
import p195J3.C2519q;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p786o1.AbstractC20986Y;
import p786o1.C20956E;
import p786o1.C21008k;

/* JADX INFO: renamed from: S.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS/A0;", "Lo1/Y;", "LS/F0;", "foundation-layout"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C5513A0 extends AbstractC20986Y<C5528F0> {

    /* JADX INFO: renamed from: a */
    public final float f18787a;

    /* JADX INFO: renamed from: b */
    public final float f18788b;

    /* JADX INFO: renamed from: c */
    public final boolean f18789c;

    public C5513A0() {
        throw null;
    }

    public C5513A0(float f10, float f11, C5519C0 c5519c0) {
        this.f18787a = f10;
        this.f18788b = f11;
        this.f18789c = true;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C5528F0 c5528f0 = new C5528F0();
        c5528f0.f18812L = this.f18787a;
        c5528f0.f18813M = this.f18788b;
        c5528f0.f18814Q = this.f18789c;
        return c5528f0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C5528F0 c5528f0 = (C5528F0) cVar;
        float f10 = c5528f0.f18812L;
        float f11 = this.f18787a;
        boolean zM6472e = C4292f.m6472e(f10, f11);
        float f12 = this.f18788b;
        boolean z10 = this.f18789c;
        if (!zM6472e || !C4292f.m6472e(c5528f0.f18813M, f12) || c5528f0.f18814Q != z10) {
            C20956E c20956eM27770g = C21008k.m27770g(c5528f0);
            C20956E.c cVar2 = C20956E.f68132u0;
            c20956eM27770g.m27586f0(false);
        }
        c5528f0.f18812L = f11;
        c5528f0.f18813M = f12;
        c5528f0.f18814Q = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C5513A0 c5513a0 = obj instanceof C5513A0 ? (C5513A0) obj : null;
        return c5513a0 != null && C4292f.m6472e(this.f18787a, c5513a0.f18787a) && C4292f.m6472e(this.f18788b, c5513a0.f18788b) && this.f18789c == c5513a0.f18789c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f18789c) + C1361g.m2290b(this.f18788b, Float.hashCode(this.f18787a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OffsetModifierElement(x=");
        C2519q.m4022e(this.f18787a, ", y=", sb2);
        C2519q.m4022e(this.f18788b, ", rtlAware=", sb2);
        return C2316a.m3648a(sb2, this.f18789c, ')');
    }
}
