package J4;

import android.os.Bundle;
import android.os.SystemClock;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v4 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f9074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f9075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f9076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f9077h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f9079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t4 f9081d;

    static {
        int i10 = C3.d0.f1720a;
        f9074e = Integer.toString(0, 36);
        f9075f = Integer.toString(1, 36);
        f9076g = Integer.toString(2, 36);
        f9077h = Integer.toString(3, 36);
    }

    public v4(int i10) {
        this(i10, Bundle.EMPTY);
    }

    public static v4 a(Bundle bundle) {
        t4 t4Var;
        int i10 = bundle.getInt(f9074e, -1);
        Bundle bundleN = C3.d0.n(bundle.getBundle(f9075f));
        long j10 = bundle.getLong(f9076g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(f9077h);
        if (bundle2 != null) {
            t4Var = t4.a(bundle2);
        } else {
            t4Var = i10 != 0 ? new t4(i10) : null;
        }
        t4 t4Var2 = t4Var;
        if (bundleN == null) {
            bundleN = Bundle.EMPTY;
        }
        return new v4(i10, bundleN, j10, t4Var2);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f9074e, this.f9078a);
        bundle.putBundle(f9075f, this.f9079b);
        bundle.putLong(f9076g, this.f9080c);
        t4 t4Var = this.f9081d;
        if (t4Var != null) {
            bundle.putBundle(f9077h, t4Var.b());
        }
        return bundle;
    }

    public v4(int i10, Bundle bundle) {
        this(i10, bundle, SystemClock.elapsedRealtime(), null);
    }

    public v4(int i10, Bundle bundle, long j10, t4 t4Var) {
        F3.m.n(t4Var == null || i10 < 0);
        this.f9078a = i10;
        this.f9079b = new Bundle(bundle);
        this.f9080c = j10;
        if (t4Var == null && i10 < 0) {
            t4Var = new t4(i10);
        }
        this.f9081d = t4Var;
    }
}
