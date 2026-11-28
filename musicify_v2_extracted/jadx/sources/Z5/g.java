package Z5;

import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BitmapDrawable f28167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f28168b;

    public g(BitmapDrawable bitmapDrawable, boolean z10) {
        this.f28167a = bitmapDrawable;
        this.f28168b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f28167a.equals(gVar.f28167a) && this.f28168b == gVar.f28168b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f28168b) + (this.f28167a.hashCode() * 31);
    }
}
