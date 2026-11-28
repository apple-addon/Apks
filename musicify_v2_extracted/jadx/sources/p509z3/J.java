package p509z3;

import C3.d0;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J extends G {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f86489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f86490e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f86491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f86492c;

    static {
        int i10 = d0.f1720a;
        f86489d = Integer.toString(1, 36);
        f86490e = Integer.toString(2, 36);
    }

    public J() {
        this.f86491b = false;
        this.f86492c = false;
    }

    @Override // p509z3.G
    public final boolean b() {
        return this.f86491b;
    }

    @Override // p509z3.G
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(G.f86478a, 3);
        bundle.putBoolean(f86489d, this.f86491b);
        bundle.putBoolean(f86490e, this.f86492c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof J)) {
            return false;
        }
        J j10 = (J) obj;
        return this.f86492c == j10.f86492c && this.f86491b == j10.f86491b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f86491b), Boolean.valueOf(this.f86492c));
    }

    public J(boolean z10) {
        this.f86491b = true;
        this.f86492c = z10;
    }
}
