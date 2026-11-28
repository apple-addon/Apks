package J4;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Uf.l0 f8984d = Uf.E.E(40010);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Uf.l0 f8985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f8986f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f8987g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f8988h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f8991c;

    static {
        Object[] objArr = {50000, 50001, 50002, 50003, 50004, 50005, 50006};
        com.apple.android.music.library3.librarypin.q.g(7, objArr);
        f8985e = Uf.E.s(7, objArr);
        int i10 = C3.d0.f1720a;
        f8986f = Integer.toString(0, 36);
        f8987g = Integer.toString(1, 36);
        f8988h = Integer.toString(2, 36);
    }

    public r4(int i10) {
        F3.m.m("commandCode shouldn't be COMMAND_CODE_CUSTOM", i10 != 0);
        this.f8989a = i10;
        this.f8990b = "";
        this.f8991c = Bundle.EMPTY;
    }

    public static r4 a(Bundle bundle) {
        int i10 = bundle.getInt(f8986f, 0);
        if (i10 != 0) {
            return new r4(i10);
        }
        String string = bundle.getString(f8987g);
        string.getClass();
        Bundle bundleN = C3.d0.n(bundle.getBundle(f8988h));
        if (bundleN == null) {
            bundleN = Bundle.EMPTY;
        }
        return new r4(string, bundleN);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f8986f, this.f8989a);
        bundle.putString(f8987g, this.f8990b);
        bundle.putBundle(f8988h, this.f8991c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r4)) {
            return false;
        }
        r4 r4Var = (r4) obj;
        return this.f8989a == r4Var.f8989a && TextUtils.equals(this.f8990b, r4Var.f8990b);
    }

    public final int hashCode() {
        return Objects.hash(this.f8990b, Integer.valueOf(this.f8989a));
    }

    public r4(String str, Bundle bundle) {
        this.f8989a = 0;
        str.getClass();
        this.f8990b = str;
        bundle.getClass();
        this.f8991c = new Bundle(bundle);
    }
}
