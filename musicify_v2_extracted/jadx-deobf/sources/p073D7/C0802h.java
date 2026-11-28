package p073D7;

import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;

/* JADX INFO: renamed from: D7.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0802h {

    /* JADX INFO: renamed from: a */
    public final C0813s f2693a;

    /* JADX INFO: renamed from: b */
    public final boolean f2694b;

    /* JADX INFO: renamed from: c */
    public final C0808n f2695c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC0814t f2696d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC0804j f2697e;

    /* JADX INFO: renamed from: f */
    public final boolean f2698f;

    public C0802h(C0813s c0813s, boolean z10, C0808n c0808n, InterfaceC0814t interfaceC0814t, InterfaceC0804j interfaceC0804j, boolean z11) {
        this.f2693a = c0813s;
        this.f2694b = z10;
        this.f2695c = c0808n;
        this.f2696d = interfaceC0814t;
        this.f2697e = interfaceC0804j;
        this.f2698f = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0802h)) {
            return false;
        }
        C0802h c0802h = (C0802h) obj;
        return C19981l.m26521c(this.f2693a, c0802h.f2693a) && this.f2694b == c0802h.f2694b && C19981l.m26521c(this.f2695c, c0802h.f2695c) && C19981l.m26521c(this.f2696d, c0802h.f2696d) && C19981l.m26521c(this.f2697e, c0802h.f2697e) && this.f2698f == c0802h.f2698f;
    }

    public final int hashCode() {
        int iHashCode = (this.f2696d.hashCode() + ((this.f2695c.hashCode() + C1364j.m2296b(this.f2693a.f2746c.hashCode() * 31, 31, this.f2694b)) * 31)) * 31;
        InterfaceC0804j interfaceC0804j = this.f2697e;
        return Boolean.hashCode(this.f2698f) + ((iHashCode + (interfaceC0804j == null ? 0 : interfaceC0804j.hashCode())) * 31);
    }

    public final String toString() {
        return "TrackDisplayItem(rowId=" + this.f2693a + ", isHighlighted=" + this.f2694b + ", identity=" + this.f2695c + ", leading=" + this.f2696d + ", headerAbove=" + this.f2697e + ", headerBelow=" + this.f2698f + ")";
    }
}
