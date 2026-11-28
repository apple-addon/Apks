package Ua;

import V0.C2558y;
import android.graphics.Bitmap;

/* JADX INFO: renamed from: Ua.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2452c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.a<String> f22419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.a<C2558y> f22420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.a<Bitmap> f22421c;

    public C2452c() {
        this(null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2452c)) {
            return false;
        }
        C2452c c2452c = (C2452c) obj;
        return kotlin.jvm.internal.l.c(this.f22419a, c2452c.f22419a) && kotlin.jvm.internal.l.c(this.f22420b, c2452c.f22420b) && kotlin.jvm.internal.l.c(this.f22421c, c2452c.f22421c);
    }

    public final int hashCode() {
        return this.f22421c.hashCode() + ((this.f22420b.hashCode() + (this.f22419a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ArtworkInfo(artworkUrl=" + this.f22419a + ", firstColor=" + this.f22420b + ", bitmap=" + this.f22421c + ")";
    }

    public C2452c(p308oi.a<String> artworkUrl, p308oi.a<C2558y> firstColor, p308oi.a<Bitmap> bitmap) {
        kotlin.jvm.internal.l.g(artworkUrl, "artworkUrl");
        kotlin.jvm.internal.l.g(firstColor, "firstColor");
        kotlin.jvm.internal.l.g(bitmap, "bitmap");
        this.f22419a = artworkUrl;
        this.f22420b = firstColor;
        this.f22421c = bitmap;
    }

    public /* synthetic */ C2452c(Q q2, int i10) {
        this((i10 & 1) != 0 ? new Sa.U(1) : q2, (i10 & 2) != 0 ? C2450a.f22410a : X.a.f22388a, C2451b.f22412a);
    }
}
