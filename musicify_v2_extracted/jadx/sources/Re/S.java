package Re;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S<V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f17616f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q<V> f17618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V f17619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f17620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile V f17621e;

    public S() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public S(String str, Object obj, Q q2) {
        this.f17620d = new Object();
        this.f17621e = null;
        this.f17617a = str;
        this.f17619c = obj;
        this.f17618b = q2;
    }

    public final V a(V v9) {
        synchronized (this.f17620d) {
        }
        if (v9 != null) {
            return v9;
        }
        if (C4609h0.f53765a == null) {
            return this.f17619c;
        }
        synchronized (f17616f) {
            try {
                if (C1906e.g()) {
                    return this.f17621e == null ? this.f17619c : this.f17621e;
                }
                try {
                    for (S<?> s10 : I.f17348a) {
                        if (C1906e.g()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        V v10 = null;
                        try {
                            Q<?> q2 = s10.f17618b;
                            if (q2 != null) {
                                v10 = (V) q2.a();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f17616f) {
                            s10.f17621e = v10;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                Q<V> q10 = this.f17618b;
                if (q10 == null) {
                    return this.f17619c;
                }
                try {
                    return q10.a();
                } catch (IllegalStateException unused3) {
                    return this.f17619c;
                } catch (SecurityException unused4) {
                    return this.f17619c;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
