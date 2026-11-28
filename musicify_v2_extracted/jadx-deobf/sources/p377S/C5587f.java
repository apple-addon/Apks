package p377S;

import kotlin.Metadata;
import p294O0.InterfaceC4280i;
import p397T.C6218a;
import p786o1.AbstractC20986Y;
import p808p1.C21390G0;

/* JADX INFO: renamed from: S.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS/f;", "Lo1/Y;", "LS/g;", "foundation-layout"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C5587f extends AbstractC20986Y<C5590g> {

    /* JADX INFO: renamed from: a */
    public final float f18995a;

    /* JADX INFO: renamed from: b */
    public final boolean f18996b;

    public C5587f(float f10, boolean z10, C21390G0.a aVar) {
        this.f18995a = f10;
        this.f18996b = z10;
        if (f10 > 0.0f) {
            return;
        }
        C6218a.m8500a("aspectRatio " + f10 + " must be > 0");
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C5590g c5590g = new C5590g();
        c5590g.f19007L = this.f18995a;
        c5590g.f19008M = this.f18996b;
        return c5590g;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C5590g c5590g = (C5590g) cVar;
        c5590g.f19007L = this.f18995a;
        c5590g.f19008M = this.f18996b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C5587f c5587f = obj instanceof C5587f ? (C5587f) obj : null;
        if (c5587f != null && this.f18995a == c5587f.f18995a) {
            return this.f18996b == ((C5587f) obj).f18996b;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f18996b) + (Float.hashCode(this.f18995a) * 31);
    }
}
