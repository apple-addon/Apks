package p509z3;

import C3.d0;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: renamed from: z3.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7056t extends G {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f86975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f86976e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f86977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f86978c;

    static {
        int i10 = d0.f1720a;
        f86975d = Integer.toString(1, 36);
        f86976e = Integer.toString(2, 36);
    }

    public C7056t() {
        this.f86977b = false;
        this.f86978c = false;
    }

    @Override // p509z3.G
    public final boolean b() {
        return this.f86977b;
    }

    @Override // p509z3.G
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(G.f86478a, 0);
        bundle.putBoolean(f86975d, this.f86977b);
        bundle.putBoolean(f86976e, this.f86978c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7056t)) {
            return false;
        }
        C7056t c7056t = (C7056t) obj;
        return this.f86978c == c7056t.f86978c && this.f86977b == c7056t.f86977b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f86977b), Boolean.valueOf(this.f86978c));
    }

    public C7056t(boolean z10) {
        this.f86977b = true;
        this.f86978c = z10;
    }
}
