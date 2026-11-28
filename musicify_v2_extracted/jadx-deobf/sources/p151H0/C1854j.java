package p151H0;

import kotlin.jvm.internal.C19981l;
import p149Gj.C1710a;

/* JADX INFO: renamed from: H0.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1854j {

    /* JADX INFO: renamed from: a */
    public int f5992a;

    public C1854j() {
        this(0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IntRef(element = ");
        sb2.append(this.f5992a);
        sb2.append(")@");
        int iHashCode = hashCode();
        C1710a.m2894h(16);
        String string = Integer.toString(iHashCode, 16);
        C19981l.m26524f(string, "toString(...)");
        sb2.append(string);
        return sb2.toString();
    }

    public C1854j(int i10) {
        this.f5992a = 0;
    }
}
