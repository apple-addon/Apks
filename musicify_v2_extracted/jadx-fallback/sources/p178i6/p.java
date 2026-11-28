package p178i6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p178i6.p f59664b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Map<java.lang.Class<?>, java.lang.Object> f59665a;

    static {
            i6.p r0 = new i6.p
            bi.y r1 = p042bi.y.f36259a
            r0.<init>(r1)
            p178i6.p.f59664b = r0
            return
    }

    public p(java.util.Map<java.lang.Class<?>, ? extends java.lang.Object> r1) {
            r0 = this;
            r0.<init>()
            r0.f59665a = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            r0 = 1
            if (r2 != r3) goto L4
            return r0
        L4:
            boolean r1 = r3 instanceof p178i6.p
            if (r1 == 0) goto L15
            i6.p r3 = (p178i6.p) r3
            java.util.Map<java.lang.Class<?>, java.lang.Object> r3 = r3.f59665a
            java.util.Map<java.lang.Class<?>, java.lang.Object> r2 = r2.f59665a
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L15
            return r0
        L15:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r0 = this;
            java.util.Map<java.lang.Class<?>, java.lang.Object> r0 = r0.f59665a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Tags(tags="
            r0.<init>(r1)
            java.util.Map<java.lang.Class<?>, java.lang.Object> r2 = r2.f59665a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
