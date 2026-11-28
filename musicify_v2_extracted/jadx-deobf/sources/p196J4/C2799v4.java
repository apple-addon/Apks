package p196J4;

import android.os.Bundle;
import android.os.SystemClock;
import p047C3.C0519d0;
import p112F3.C1255m;

/* JADX INFO: renamed from: J4.v4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2799v4 {

    /* JADX INFO: renamed from: e */
    public static final String f9184e;

    /* JADX INFO: renamed from: f */
    public static final String f9185f;

    /* JADX INFO: renamed from: g */
    public static final String f9186g;

    /* JADX INFO: renamed from: h */
    public static final String f9187h;

    /* JADX INFO: renamed from: a */
    public final int f9188a;

    /* JADX INFO: renamed from: b */
    public final Bundle f9189b;

    /* JADX INFO: renamed from: c */
    public final long f9190c;

    /* JADX INFO: renamed from: d */
    public final C2787t4 f9191d;

    static {
        int i10 = C0519d0.f1713a;
        f9184e = Integer.toString(0, 36);
        f9185f = Integer.toString(1, 36);
        f9186g = Integer.toString(2, 36);
        f9187h = Integer.toString(3, 36);
    }

    public C2799v4(int i10) {
        this(i10, Bundle.EMPTY);
    }

    /* JADX INFO: renamed from: a */
    public static C2799v4 m4653a(Bundle bundle) {
        C2787t4 c2787t4;
        int i10 = bundle.getInt(f9184e, -1);
        Bundle bundleM1000n = C0519d0.m1000n(bundle.getBundle(f9185f));
        long j10 = bundle.getLong(f9186g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(f9187h);
        if (bundle2 != null) {
            c2787t4 = C2787t4.m4643a(bundle2);
        } else {
            c2787t4 = i10 != 0 ? new C2787t4(i10) : null;
        }
        C2787t4 c2787t5 = c2787t4;
        if (bundleM1000n == null) {
            bundleM1000n = Bundle.EMPTY;
        }
        return new C2799v4(i10, bundleM1000n, j10, c2787t5);
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m4654b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f9184e, this.f9188a);
        bundle.putBundle(f9185f, this.f9189b);
        bundle.putLong(f9186g, this.f9190c);
        C2787t4 c2787t4 = this.f9191d;
        if (c2787t4 != null) {
            bundle.putBundle(f9187h, c2787t4.m4644b());
        }
        return bundle;
    }

    public C2799v4(int i10, Bundle bundle) {
        this(i10, bundle, SystemClock.elapsedRealtime(), null);
    }

    public C2799v4(int i10, Bundle bundle, long j10, C2787t4 c2787t4) {
        C1255m.m2200n(c2787t4 == null || i10 < 0);
        this.f9188a = i10;
        this.f9189b = new Bundle(bundle);
        this.f9190c = j10;
        if (c2787t4 == null && i10 < 0) {
            c2787t4 = new C2787t4(i10);
        }
        this.f9191d = c2787t4;
    }
}
