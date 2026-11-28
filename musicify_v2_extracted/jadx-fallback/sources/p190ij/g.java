package p190ij;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f59905a;

    public g(T r1) {
            r0 = this;
            r0.<init>()
            r0.f59905a = r1
            return
    }

    public abstract p426uj.AbstractC6333z a(Ei.D r1);

    public T b() {
            r0 = this;
            T r0 = r0.f59905a
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 == r3) goto L1e
            java.lang.Object r2 = r2.b()
            boolean r0 = r3 instanceof p190ij.g
            r1 = 0
            if (r0 == 0) goto Le
            ij.g r3 = (p190ij.g) r3
            goto Lf
        Le:
            r3 = r1
        Lf:
            if (r3 == 0) goto L15
            java.lang.Object r1 = r3.b()
        L15:
            boolean r2 = kotlin.jvm.internal.l.c(r2, r1)
            if (r2 == 0) goto L1c
            goto L1e
        L1c:
            r2 = 0
            return r2
        L1e:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r0 = this;
            java.lang.Object r0 = r0.b()
            if (r0 == 0) goto Lb
            int r0 = r0.hashCode()
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public java.lang.String toString() {
            r0 = this;
            java.lang.Object r0 = r0.b()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
    }
}
