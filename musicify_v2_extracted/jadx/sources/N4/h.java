package N4;

import J3.C1340h;
import android.os.Bundle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f12792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f12793b;

    public h(l lVar, boolean z10) {
        if (lVar == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        Bundle bundle = new Bundle();
        this.f12792a = bundle;
        this.f12793b = lVar;
        bundle.putBundle("selector", lVar.f12823a);
        bundle.putBoolean("activeScan", z10);
    }

    public final void a() {
        if (this.f12793b == null) {
            l lVarB = l.b(this.f12792a.getBundle("selector"));
            this.f12793b = lVarB;
            if (lVarB == null) {
                this.f12793b = l.f12822c;
            }
        }
    }

    public final boolean b() {
        return this.f12792a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            a();
            l lVar = this.f12793b;
            hVar.a();
            if (lVar.equals(hVar.f12793b) && b() == hVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        a();
        return (b() ? 1 : 0) ^ this.f12793b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DiscoveryRequest{ selector=");
        a();
        sb2.append(this.f12793b);
        sb2.append(", activeScan=");
        sb2.append(b());
        sb2.append(", isValid=");
        a();
        l lVar = this.f12793b;
        lVar.a();
        return C1340h.b(sb2, !lVar.f12824b.contains(null), " }");
    }
}
