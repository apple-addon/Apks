package Uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E implements ei.e.b<Uj.D<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.ThreadLocal<?> f22912a;

    public E(java.lang.ThreadLocal<?> r1) {
            r0 = this;
            r0.<init>()
            r0.f22912a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof Uj.E
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Uj.E r4 = (Uj.E) r4
            java.lang.ThreadLocal<?> r3 = r3.f22912a
            java.lang.ThreadLocal<?> r4 = r4.f22912a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            java.lang.ThreadLocal<?> r0 = r0.f22912a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ThreadLocalKey(threadLocal="
            r0.<init>(r1)
            java.lang.ThreadLocal<?> r2 = r2.f22912a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
