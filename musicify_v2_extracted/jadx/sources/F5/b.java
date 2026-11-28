package F5;

import G8.m;
import J3.r;
import android.graphics.Rect;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3880d;

    static {
        new b(0, 0, 0, 0);
    }

    public b(int i10, int i11, int i12, int i13) {
        this.f3877a = i10;
        this.f3878b = i11;
        this.f3879c = i12;
        this.f3880d = i13;
        if (i10 > i12) {
            throw new IllegalArgumentException(r.d(i10, i12, "Left must be less than or equal to right, left: ", ", right: ").toString());
        }
        if (i11 > i13) {
            throw new IllegalArgumentException(r.d(i11, i13, "top must be less than or equal to bottom, top: ", ", bottom: ").toString());
        }
    }

    public final int a() {
        return this.f3880d - this.f3878b;
    }

    public final int b() {
        return this.f3879c - this.f3877a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!b.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type androidx.window.core.Bounds");
        b bVar = (b) obj;
        return this.f3877a == bVar.f3877a && this.f3878b == bVar.f3878b && this.f3879c == bVar.f3879c && this.f3880d == bVar.f3880d;
    }

    public final int hashCode() {
        return (((((this.f3877a * 31) + this.f3878b) * 31) + this.f3879c) * 31) + this.f3880d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b.class.getSimpleName());
        sb2.append(" { [");
        sb2.append(this.f3877a);
        sb2.append(',');
        sb2.append(this.f3878b);
        sb2.append(',');
        sb2.append(this.f3879c);
        sb2.append(',');
        return m.b(this.f3880d, "] }", sb2);
    }

    public b(Rect rect) {
        this(rect.left, rect.top, rect.right, rect.bottom);
    }
}
