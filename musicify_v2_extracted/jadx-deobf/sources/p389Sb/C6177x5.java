package p389Sb;

import p138G8.C1592m;

/* JADX INFO: renamed from: Sb.x5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6177x5 {

    /* JADX INFO: renamed from: a */
    public final int f20823a;

    /* JADX INFO: renamed from: b */
    public final int f20824b;

    public C6177x5(int i10, int i11) {
        this.f20823a = i10;
        this.f20824b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6177x5)) {
            return false;
        }
        C6177x5 c6177x5 = (C6177x5) obj;
        return this.f20823a == c6177x5.f20823a && this.f20824b == c6177x5.f20824b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f20824b) + (Integer.hashCode(this.f20823a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StateIcon(iconRes=");
        sb2.append(this.f20823a);
        sb2.append(", descriptionRes=");
        return C1592m.m2677b(this.f20824b, ")", sb2);
    }
}
