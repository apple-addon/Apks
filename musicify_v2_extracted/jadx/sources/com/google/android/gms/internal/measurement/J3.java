package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class J3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile T3 f53464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile X2 f53465b;

    public final int a() {
        if (this.f53465b != null) {
            return this.f53465b.r();
        }
        if (this.f53464a != null) {
            return this.f53464a.c();
        }
        return 0;
    }

    public final X2 b() {
        if (this.f53465b != null) {
            return this.f53465b;
        }
        synchronized (this) {
            try {
                if (this.f53465b != null) {
                    return this.f53465b;
                }
                if (this.f53464a == null) {
                    this.f53465b = X2.f53652b;
                } else {
                    this.f53465b = this.f53464a.e();
                }
                return this.f53465b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final T3 c(T3 t9) {
        if (this.f53464a == null) {
            synchronized (this) {
                if (this.f53464a == null) {
                    try {
                        this.f53464a = t9;
                        this.f53465b = X2.f53652b;
                    } catch (B3 unused) {
                        this.f53464a = t9;
                        this.f53465b = X2.f53652b;
                    }
                }
            }
        }
        return this.f53464a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J3)) {
            return false;
        }
        J3 j10 = (J3) obj;
        T3 t9 = this.f53464a;
        T3 t10 = j10.f53464a;
        if (t9 == null && t10 == null) {
            return b().equals(j10.b());
        }
        if (t9 == null || t10 == null) {
            return t9 != null ? t9.equals(j10.c(t9.a())) : c(t10.a()).equals(t10);
        }
        return t9.equals(t10);
    }

    public int hashCode() {
        return 1;
    }
}
