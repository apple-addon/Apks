package p771n2;

import android.graphics.Insets;
import p195J3.C2533x;

/* JADX INFO: renamed from: n2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20728b {

    /* JADX INFO: renamed from: e */
    public static final C20728b f67325e = new C20728b(0, 0, 0, 0);

    /* JADX INFO: renamed from: a */
    public final int f67326a;

    /* JADX INFO: renamed from: b */
    public final int f67327b;

    /* JADX INFO: renamed from: c */
    public final int f67328c;

    /* JADX INFO: renamed from: d */
    public final int f67329d;

    public C20728b(int i10, int i11, int i12, int i13) {
        this.f67326a = i10;
        this.f67327b = i11;
        this.f67328c = i12;
        this.f67329d = i13;
    }

    /* JADX INFO: renamed from: a */
    public static C20728b m27294a(int i10, int i11, int i12, int i13) {
        return (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) ? f67325e : new C20728b(i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: b */
    public static C20728b m27295b(Insets insets) {
        return m27294a(insets.left, insets.top, insets.right, insets.bottom);
    }

    /* JADX INFO: renamed from: c */
    public final Insets m27296c() {
        return Insets.of(this.f67326a, this.f67327b, this.f67328c, this.f67329d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C20728b.class != obj.getClass()) {
            return false;
        }
        C20728b c20728b = (C20728b) obj;
        return this.f67329d == c20728b.f67329d && this.f67326a == c20728b.f67326a && this.f67328c == c20728b.f67328c && this.f67327b == c20728b.f67327b;
    }

    public final int hashCode() {
        return (((((this.f67326a * 31) + this.f67327b) * 31) + this.f67328c) * 31) + this.f67329d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Insets{left=");
        sb2.append(this.f67326a);
        sb2.append(", top=");
        sb2.append(this.f67327b);
        sb2.append(", right=");
        sb2.append(this.f67328c);
        sb2.append(", bottom=");
        return C2533x.m4043d(sb2, this.f67329d, '}');
    }
}
