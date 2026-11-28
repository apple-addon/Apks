package p278N4;

import android.os.Bundle;
import p195J3.C2501h;

/* JADX INFO: renamed from: N4.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3827h {

    /* JADX INFO: renamed from: a */
    public final Bundle f12950a;

    /* JADX INFO: renamed from: b */
    public C3831l f12951b;

    public C3827h(C3831l c3831l, boolean z10) {
        if (c3831l == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        Bundle bundle = new Bundle();
        this.f12950a = bundle;
        this.f12951b = c3831l;
        bundle.putBundle("selector", c3831l.f12981a);
        bundle.putBoolean("activeScan", z10);
    }

    /* JADX INFO: renamed from: a */
    public final void m5861a() {
        if (this.f12951b == null) {
            C3831l c3831lM5873b = C3831l.m5873b(this.f12950a.getBundle("selector"));
            this.f12951b = c3831lM5873b;
            if (c3831lM5873b == null) {
                this.f12951b = C3831l.f12980c;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5862b() {
        return this.f12950a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3827h) {
            C3827h c3827h = (C3827h) obj;
            m5861a();
            C3831l c3831l = this.f12951b;
            c3827h.m5861a();
            if (c3831l.equals(c3827h.f12951b) && m5862b() == c3827h.m5862b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        m5861a();
        return (m5862b() ? 1 : 0) ^ this.f12951b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DiscoveryRequest{ selector=");
        m5861a();
        sb2.append(this.f12951b);
        sb2.append(", activeScan=");
        sb2.append(m5862b());
        sb2.append(", isValid=");
        m5861a();
        C3831l c3831l = this.f12951b;
        c3831l.m5874a();
        return C2501h.m3991b(sb2, !c3831l.f12982b.contains(null), " }");
    }
}
