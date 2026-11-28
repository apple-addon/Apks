package p272n2;

import J3.C1366x;
import android.graphics.Insets;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f65669e = new b(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f65671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f65672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f65673d;

    public b(int i10, int i11, int i12, int i13) {
        this.f65670a = i10;
        this.f65671b = i11;
        this.f65672c = i12;
        this.f65673d = i13;
    }

    public static b a(int i10, int i11, int i12, int i13) {
        return (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) ? f65669e : new b(i10, i11, i12, i13);
    }

    public static b b(Insets insets) {
        return a(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets c() {
        return Insets.of(this.f65670a, this.f65671b, this.f65672c, this.f65673d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f65673d == bVar.f65673d && this.f65670a == bVar.f65670a && this.f65672c == bVar.f65672c && this.f65671b == bVar.f65671b;
    }

    public final int hashCode() {
        return (((((this.f65670a * 31) + this.f65671b) * 31) + this.f65672c) * 31) + this.f65673d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Insets{left=");
        sb2.append(this.f65670a);
        sb2.append(", top=");
        sb2.append(this.f65671b);
        sb2.append(", right=");
        sb2.append(this.f65672c);
        sb2.append(", bottom=");
        return C1366x.d(sb2, this.f65673d, '}');
    }
}
