package p079db;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f56713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f56714b;

    public f(int r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f56713a = r1
            r0.f56714b = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L1d
        L3:
            boolean r0 = r3 instanceof p079db.f
            if (r0 != 0) goto L8
            goto L1b
        L8:
            db.f r3 = (p079db.f) r3
            int r0 = r3.f56713a
            int r1 = r2.f56713a
            if (r1 == r0) goto L11
            goto L1b
        L11:
            java.lang.String r2 = r2.f56714b
            java.lang.String r3 = r3.f56714b
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L1d
        L1b:
            r2 = 0
            return r2
        L1d:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f56713a
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 * 31
            java.lang.String r1 = r1.f56714b
            if (r1 != 0) goto Le
            r1 = 0
            goto L12
        Le:
            int r1 = r1.hashCode()
        L12:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ProfileWriteFailure(messageRes="
            r0.<init>(r1)
            int r1 = r2.f56713a
            r0.append(r1)
            java.lang.String r1 = ", suggestedHandle="
            r0.append(r1)
            java.lang.String r2 = r2.f56714b
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
