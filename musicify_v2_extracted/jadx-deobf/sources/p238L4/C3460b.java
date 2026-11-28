package p238L4;

import android.graphics.Typeface;
import java.util.Objects;

/* JADX INFO: renamed from: L4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3460b {

    /* JADX INFO: renamed from: g */
    public static final C3460b f11702g = new C3460b(-1, -16777216, 0, 0, -1, null);

    /* JADX INFO: renamed from: a */
    public final int f11703a;

    /* JADX INFO: renamed from: b */
    public final int f11704b;

    /* JADX INFO: renamed from: c */
    public final int f11705c;

    /* JADX INFO: renamed from: d */
    public final int f11706d;

    /* JADX INFO: renamed from: e */
    public final int f11707e;

    /* JADX INFO: renamed from: f */
    public final Typeface f11708f;

    public C3460b(int i10, int i11, int i12, int i13, int i14, Typeface typeface) {
        this.f11703a = i10;
        this.f11704b = i11;
        this.f11705c = i12;
        this.f11706d = i13;
        this.f11707e = i14;
        this.f11708f = typeface;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C3460b.class == obj.getClass()) {
            C3460b c3460b = (C3460b) obj;
            if (this.f11703a == c3460b.f11703a && this.f11704b == c3460b.f11704b && this.f11705c == c3460b.f11705c && this.f11706d == c3460b.f11706d && this.f11707e == c3460b.f11707e && Objects.equals(this.f11708f, c3460b.f11708f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f11703a), Integer.valueOf(this.f11704b), Integer.valueOf(this.f11705c), Integer.valueOf(this.f11706d), Integer.valueOf(this.f11707e), this.f11708f);
    }
}
