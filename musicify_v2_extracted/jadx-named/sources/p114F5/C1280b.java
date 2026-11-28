package p114F5;

import android.graphics.Rect;
import kotlin.jvm.internal.C19981l;
import p138G8.C1592m;
import p195J3.C2521r;

/* JADX INFO: renamed from: F5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1280b {

    /* JADX INFO: renamed from: a */
    public final int f3890a;

    /* JADX INFO: renamed from: b */
    public final int f3891b;

    /* JADX INFO: renamed from: c */
    public final int f3892c;

    /* JADX INFO: renamed from: d */
    public final int f3893d;

    static {
        new C1280b(0, 0, 0, 0);
    }

    public C1280b(int i10, int i11, int i12, int i13) {
        this.f3890a = i10;
        this.f3891b = i11;
        this.f3892c = i12;
        this.f3893d = i13;
        if (i10 > i12) {
            throw new IllegalArgumentException(C2521r.m4025d(i10, i12, "Left must be less than or equal to right, left: ", ", right: ").toString());
        }
        if (i11 > i13) {
            throw new IllegalArgumentException(C2521r.m4025d(i11, i13, "top must be less than or equal to bottom, top: ", ", bottom: ").toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m2239a() {
        return this.f3893d - this.f3891b;
    }

    /* JADX INFO: renamed from: b */
    public final int m2240b() {
        return this.f3892c - this.f3890a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C1280b.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C19981l.m26523e(obj, "null cannot be cast to non-null type androidx.window.core.Bounds");
        C1280b c1280b = (C1280b) obj;
        return this.f3890a == c1280b.f3890a && this.f3891b == c1280b.f3891b && this.f3892c == c1280b.f3892c && this.f3893d == c1280b.f3893d;
    }

    public final int hashCode() {
        return (((((this.f3890a * 31) + this.f3891b) * 31) + this.f3892c) * 31) + this.f3893d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C1280b.class.getSimpleName());
        sb2.append(" { [");
        sb2.append(this.f3890a);
        sb2.append(',');
        sb2.append(this.f3891b);
        sb2.append(',');
        sb2.append(this.f3892c);
        sb2.append(',');
        return C1592m.m2677b(this.f3893d, "] }", sb2);
    }

    public C1280b(Rect rect) {
        this(rect.left, rect.top, rect.right, rect.bottom);
    }
}
