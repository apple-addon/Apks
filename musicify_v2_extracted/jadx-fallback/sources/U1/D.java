package U1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f21758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.LinkedHashMap f21759b;

    public D(java.lang.Object r1) {
            r0 = this;
            r0.<init>()
            r0.f21758a = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r0.f21759b = r1
            return
    }

    public java.lang.Object a() {
            r0 = this;
            java.lang.Object r0 = r0.f21758a
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L3
            goto L1a
        L3:
            boolean r0 = r2 instanceof U1.D
            if (r0 != 0) goto L8
            goto L18
        L8:
            java.lang.Object r1 = r1.a()
            U1.D r2 = (U1.D) r2
            java.lang.Object r2 = r2.a()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L1a
        L18:
            r1 = 0
            return r1
        L1a:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.Object r0 = r0.a()
            int r0 = r0.hashCode()
            return r0
    }
}
