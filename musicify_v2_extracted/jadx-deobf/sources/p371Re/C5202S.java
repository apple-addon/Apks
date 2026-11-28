package p371Re;

import com.google.android.gms.internal.measurement.C17167h0;

/* JADX INFO: renamed from: Re.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5202S<V> {

    /* JADX INFO: renamed from: f */
    public static final Object f17845f = new Object();

    /* JADX INFO: renamed from: a */
    public final String f17846a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC5193Q<V> f17847b;

    /* JADX INFO: renamed from: c */
    public final V f17848c;

    /* JADX INFO: renamed from: d */
    public final Object f17849d;

    /* JADX INFO: renamed from: e */
    public volatile V f17850e;

    public C5202S() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C5202S(String str, Object obj, InterfaceC5193Q interfaceC5193Q) {
        this.f17849d = new Object();
        this.f17850e = null;
        this.f17846a = str;
        this.f17848c = obj;
        this.f17847b = interfaceC5193Q;
    }

    /* JADX INFO: renamed from: a */
    public final V m7600a(V v9) {
        synchronized (this.f17849d) {
        }
        if (v9 != null) {
            return v9;
        }
        if (C17167h0.f55209a == null) {
            return this.f17848c;
        }
        synchronized (f17845f) {
            try {
                if (C5266e.m7722g()) {
                    return this.f17850e == null ? this.f17848c : this.f17850e;
                }
                try {
                    for (C5202S<?> c5202s : C5153I.f17569a) {
                        if (C5266e.m7722g()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        V v10 = null;
                        try {
                            InterfaceC5193Q<?> interfaceC5193Q = c5202s.f17847b;
                            if (interfaceC5193Q != null) {
                                v10 = (V) interfaceC5193Q.mo500a();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f17845f) {
                            c5202s.f17850e = v10;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                InterfaceC5193Q<V> interfaceC5193Q2 = this.f17847b;
                if (interfaceC5193Q2 == null) {
                    return this.f17848c;
                }
                try {
                    return interfaceC5193Q2.mo500a();
                } catch (IllegalStateException unused3) {
                    return this.f17848c;
                } catch (SecurityException unused4) {
                    return this.f17848c;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
