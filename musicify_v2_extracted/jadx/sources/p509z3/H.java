package p509z3;

import C3.d0;
import F3.m;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H extends G {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f86479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f86480e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f86482c;

    static {
        int i10 = d0.f1720a;
        f86479d = Integer.toString(1, 36);
        f86480e = Integer.toString(2, 36);
    }

    public H(int i10) {
        m.m("maxStars must be a positive integer", i10 > 0);
        this.f86481b = i10;
        this.f86482c = -1.0f;
    }

    @Override // p509z3.G
    public final boolean b() {
        return this.f86482c != -1.0f;
    }

    @Override // p509z3.G
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(G.f86478a, 2);
        bundle.putInt(f86479d, this.f86481b);
        bundle.putFloat(f86480e, this.f86482c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof H)) {
            return false;
        }
        H h3 = (H) obj;
        return this.f86481b == h3.f86481b && this.f86482c == h3.f86482c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f86481b), Float.valueOf(this.f86482c));
    }

    public H(int i10, float f10) {
        boolean z10 = false;
        m.m("maxStars must be a positive integer", i10 > 0);
        if (f10 >= 0.0f && f10 <= i10) {
            z10 = true;
        }
        m.m("starRating is out of range [0, maxStars]", z10);
        this.f86481b = i10;
        this.f86482c = f10;
    }
}
