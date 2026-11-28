package p004a1;

import F9.g;
import F9.h;
import I.W;
import J3.C1358q;
import O1.f;
import V0.C2551q;
import V0.C2558y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f28666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f28667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f28668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f28670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f28671f;

    public j(float f10, float f11, long j10, long j11, float f12, int i10) {
        this.f28666a = f10;
        this.f28667b = f11;
        this.f28668c = j10;
        this.f28669d = i10;
        this.f28670e = j11;
        this.f28671f = p425ui.j.g(f12, 0.0f, 1.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (f.e(this.f28666a, jVar.f28666a) && f.e(this.f28667b, jVar.f28667b) && this.f28668c == jVar.f28668c && this.f28671f == jVar.f28671f && this.f28669d == jVar.f28669d && C2558y.c(this.f28670e, jVar.f28670e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iA = W.a(this.f28669d, g.b(this.f28671f, h.b(g.b(this.f28667b, Float.hashCode(this.f28666a) * 31, 31), 31, this.f28668c), 31), 31);
        int i10 = C2558y.f23312j;
        return h.b(iA, 31, this.f28670e);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Shadow(radius=");
        C1358q.e(this.f28666a, ", spread=", sb2);
        C1358q.e(this.f28667b, ", offset=", sb2);
        sb2.append((Object) O1.g.a(this.f28668c));
        sb2.append(", alpha=");
        sb2.append(this.f28671f);
        sb2.append(", blendMode=");
        sb2.append((Object) C2551q.b(this.f28669d));
        sb2.append(", color=");
        sb2.append((Object) C2558y.i(this.f28670e));
        sb2.append(", brush=null)");
        return sb2.toString();
    }

    public j(float f10, long j10, float f11, long j11, float f12) {
        this(f10, f11, j11, j10 == 16 ? C2558y.f23304b : j10, f12, 3);
    }
}
