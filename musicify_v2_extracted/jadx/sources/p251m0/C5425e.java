package p251m0;

import F9.h;
import I8.a;
import K1.g;
import U0.c;

/* JADX INFO: renamed from: m0.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5425e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C5425e f64694f = new C5425e(false, 9205357640488583168L, 0.0f, g.Ltr, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f64695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f64696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f64697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f64698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f64699e;

    public C5425e(boolean z10, long j10, float f10, g gVar, boolean z11) {
        this.f64695a = z10;
        this.f64696b = j10;
        this.f64697c = f10;
        this.f64698d = gVar;
        this.f64699e = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5425e)) {
            return false;
        }
        C5425e c5425e = (C5425e) obj;
        return this.f64695a == c5425e.f64695a && c.b(this.f64696b, c5425e.f64696b) && Float.compare(this.f64697c, c5425e.f64697c) == 0 && this.f64698d == c5425e.f64698d && this.f64699e == c5425e.f64699e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f64699e) + ((this.f64698d.hashCode() + F9.g.b(this.f64697c, h.b(Boolean.hashCode(this.f64695a) * 31, 31, this.f64696b), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextFieldHandleState(visible=");
        sb2.append(this.f64695a);
        sb2.append(", position=");
        sb2.append((Object) c.h(this.f64696b));
        sb2.append(", lineHeight=");
        sb2.append(this.f64697c);
        sb2.append(", direction=");
        sb2.append(this.f64698d);
        sb2.append(", handlesCrossed=");
        return a.a(sb2, this.f64699e, ')');
    }
}
