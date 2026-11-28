package Vb;

import J3.C1340h;

/* JADX INFO: renamed from: Vb.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2594w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f24066c;

    public C2594w(int i10, int i11, boolean z10) {
        this.f24064a = i10;
        this.f24065b = i11;
        this.f24066c = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2594w)) {
            return false;
        }
        C2594w c2594w = (C2594w) obj;
        return this.f24064a == c2594w.f24064a && this.f24065b == c2594w.f24065b && this.f24066c == c2594w.f24066c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f24066c) + I.W.a(this.f24065b, Integer.hashCode(this.f24064a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StateIcon(iconRes=");
        sb2.append(this.f24064a);
        sb2.append(", descriptionRes=");
        sb2.append(this.f24065b);
        sb2.append(", isClickable=");
        return C1340h.b(sb2, this.f24066c, ")");
    }
}
