package Ed;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f3365a;

    public c(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            if (r1 == 0) goto L8
            r0.f3365a = r1
            return
        L8:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "name is null"
            r0.<init>(r1)
            throw r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof Ed.c
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            Ed.c r2 = (Ed.c) r2
            java.lang.String r2 = r2.f3365a
            java.lang.String r1 = r1.f3365a
            boolean r1 = r1.equals(r2)
            return r1
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r1 = r1.f3365a
            int r1 = r1.hashCode()
            r0 = 1000003(0xf4243, float:1.401303E-39)
            r1 = r1 ^ r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Encoding{name=\""
            r0.<init>(r1)
            java.lang.String r2 = r2.f3365a
            java.lang.String r1 = "\"}"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
