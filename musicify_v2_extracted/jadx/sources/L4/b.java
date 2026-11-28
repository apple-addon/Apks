package L4;

import android.graphics.Typeface;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f11570g = new b(-1, -16777216, 0, 0, -1, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f11575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Typeface f11576f;

    public b(int i10, int i11, int i12, int i13, int i14, Typeface typeface) {
        this.f11571a = i10;
        this.f11572b = i11;
        this.f11573c = i12;
        this.f11574d = i13;
        this.f11575e = i14;
        this.f11576f = typeface;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f11571a == bVar.f11571a && this.f11572b == bVar.f11572b && this.f11573c == bVar.f11573c && this.f11574d == bVar.f11574d && this.f11575e == bVar.f11575e && Objects.equals(this.f11576f, bVar.f11576f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f11571a), Integer.valueOf(this.f11572b), Integer.valueOf(this.f11573c), Integer.valueOf(this.f11574d), Integer.valueOf(this.f11575e), this.f11576f);
    }
}
