package p291o1;

import F9.g;
import J3.C1358q;
import O1.f;
import p234l1.a;

/* JADX INFO: renamed from: o1.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5582q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f66792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f66793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f66794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f66795d;

    public C5582q(float f10, float f11, float f12, float f13) {
        this.f66792a = f10;
        this.f66793b = f11;
        this.f66794c = f12;
        this.f66795d = f13;
        if (f10 < 0.0f) {
            a.a("Left must be non-negative");
        }
        if (f11 < 0.0f) {
            a.a("Top must be non-negative");
        }
        if (f12 < 0.0f) {
            a.a("Right must be non-negative");
        }
        if (f13 >= 0.0f) {
            return;
        }
        a.a("Bottom must be non-negative");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5582q)) {
            return false;
        }
        C5582q c5582q = (C5582q) obj;
        return f.e(this.f66792a, c5582q.f66792a) && f.e(this.f66793b, c5582q.f66793b) && f.e(this.f66794c, c5582q.f66794c) && f.e(this.f66795d, c5582q.f66795d);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + g.b(this.f66795d, g.b(this.f66794c, g.b(this.f66793b, Float.hashCode(this.f66792a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DpTouchBoundsExpansion(start=");
        C1358q.e(this.f66792a, ", top=", sb2);
        C1358q.e(this.f66793b, ", end=", sb2);
        C1358q.e(this.f66794c, ", bottom=", sb2);
        sb2.append((Object) f.g(this.f66795d));
        sb2.append(", isLayoutDirectionAware=true)");
        return sb2.toString();
    }
}
