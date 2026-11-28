package p283ne;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f65965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f65966c;

    public c0(String str, boolean z10) {
        C5538m.e(str);
        this.f65964a = str;
        C5538m.e("com.google.android.gms");
        this.f65965b = "com.google.android.gms";
        this.f65966c = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return C5537l.a(this.f65964a, c0Var.f65964a) && C5537l.a(this.f65965b, c0Var.f65965b) && C5537l.a(null, null) && this.f65966c == c0Var.f65966c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f65964a, this.f65965b, null, 4225, Boolean.valueOf(this.f65966c)});
    }

    public final String toString() {
        String str = this.f65964a;
        if (str != null) {
            return str;
        }
        C5538m.h(null);
        throw null;
    }
}
