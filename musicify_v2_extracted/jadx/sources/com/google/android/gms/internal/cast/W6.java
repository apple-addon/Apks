package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class W6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile i7 f53025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile AbstractC4502s6 f53026b;

    public final int a() {
        if (this.f53026b != null) {
            return ((C4494r6) this.f53026b).f53275c.length;
        }
        if (this.f53025a != null) {
            return this.f53025a.a();
        }
        return 0;
    }

    public final AbstractC4502s6 b() {
        if (this.f53026b != null) {
            return this.f53026b;
        }
        synchronized (this) {
            try {
                if (this.f53026b != null) {
                    return this.f53026b;
                }
                if (this.f53025a == null) {
                    this.f53026b = AbstractC4502s6.f53286b;
                } else {
                    this.f53026b = this.f53025a.c();
                }
                return this.f53026b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c(i7 i7Var) {
        if (this.f53025a != null) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f53025a != null) {
                    return;
                }
                this.f53025a = i7Var;
                this.f53026b = AbstractC4502s6.f53286b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W6)) {
            return false;
        }
        W6 w10 = (W6) obj;
        i7 i7Var = this.f53025a;
        i7 i7Var2 = w10.f53025a;
        if (i7Var == null && i7Var2 == null) {
            return b().equals(w10.b());
        }
        if (i7Var != null && i7Var2 != null) {
            return i7Var.equals(i7Var2);
        }
        if (i7Var != null) {
            w10.c(i7Var.o());
            return i7Var.equals(w10.f53025a);
        }
        c(i7Var2.o());
        return this.f53025a.equals(i7Var2);
    }

    public int hashCode() {
        return 1;
    }
}
