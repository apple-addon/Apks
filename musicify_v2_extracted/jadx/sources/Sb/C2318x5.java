package Sb;

/* JADX INFO: renamed from: Sb.x5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2318x5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20562b;

    public C2318x5(int i10, int i11) {
        this.f20561a = i10;
        this.f20562b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2318x5)) {
            return false;
        }
        C2318x5 c2318x5 = (C2318x5) obj;
        return this.f20561a == c2318x5.f20561a && this.f20562b == c2318x5.f20562b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f20562b) + (Integer.hashCode(this.f20561a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StateIcon(iconRes=");
        sb2.append(this.f20561a);
        sb2.append(", descriptionRes=");
        return G8.m.b(this.f20562b, ")", sb2);
    }
}
