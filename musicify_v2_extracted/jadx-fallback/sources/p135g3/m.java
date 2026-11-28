package p135g3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f58571a;

    public /* synthetic */ m(int r1) {
            r0 = this;
            r0.<init>()
            r0.f58571a = r1
            return
    }

    public static java.lang.String a(int r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ContentScale(value="
            r0.<init>(r1)
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p135g3.m
            if (r0 != 0) goto L5
            goto Ld
        L5:
            g3.m r2 = (p135g3.m) r2
            int r2 = r2.f58571a
            int r1 = r1.f58571a
            if (r1 == r2) goto Lf
        Ld:
            r1 = 0
            return r1
        Lf:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f58571a
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            int r0 = r0.f58571a
            java.lang.String r0 = a(r0)
            return r0
    }
}
