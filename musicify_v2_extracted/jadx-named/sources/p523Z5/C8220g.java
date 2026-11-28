package p523Z5;

import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: renamed from: Z5.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8220g {

    /* JADX INFO: renamed from: a */
    public final BitmapDrawable f28565a;

    /* JADX INFO: renamed from: b */
    public final boolean f28566b;

    public C8220g(BitmapDrawable bitmapDrawable, boolean z10) {
        this.f28565a = bitmapDrawable;
        this.f28566b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8220g)) {
            return false;
        }
        C8220g c8220g = (C8220g) obj;
        return this.f28565a.equals(c8220g.f28565a) && this.f28566b == c8220g.f28566b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f28566b) + (this.f28565a.hashCode() * 31);
    }
}
