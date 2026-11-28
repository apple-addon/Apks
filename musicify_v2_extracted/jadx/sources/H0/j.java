package H0;

import Gj.C1149a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5946a;

    public j() {
        this(0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IntRef(element = ");
        sb2.append(this.f5946a);
        sb2.append(")@");
        int iHashCode = hashCode();
        C1149a.h(16);
        String string = Integer.toString(iHashCode, 16);
        kotlin.jvm.internal.l.f(string, "toString(...)");
        sb2.append(string);
        return sb2.toString();
    }

    public j(int i10) {
        this.f5946a = 0;
    }
}
