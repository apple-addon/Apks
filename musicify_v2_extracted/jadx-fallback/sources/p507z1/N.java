package p507z1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class N implements p507z1.C7015c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f86300a;

    public /* synthetic */ N(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f86300a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p507z1.N
            if (r0 != 0) goto L5
            goto L11
        L5:
            z1.N r2 = (p507z1.N) r2
            java.lang.String r2 = r2.f86300a
            java.lang.String r1 = r1.f86300a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f86300a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "StringAnnotation(value="
            r0.<init>(r1)
            java.lang.String r2 = r2.f86300a
            r1 = 41
            java.lang.String r2 = H.C1151a.f(r0, r2, r1)
            return r2
    }
}
