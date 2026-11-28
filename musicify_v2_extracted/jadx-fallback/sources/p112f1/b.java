package p112f1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57475a;

    public /* synthetic */ b(int r1) {
            r0 = this;
            r0.<init>()
            r0.f57475a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p112f1.b
            if (r0 != 0) goto L5
            goto Ld
        L5:
            f1.b r2 = (p112f1.b) r2
            int r2 = r2.f57475a
            int r1 = r1.f57475a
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
            int r0 = r0.f57475a
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "IndirectPointerEventPrimaryDirectionalMotionAxis(value="
            r0.<init>(r1)
            int r2 = r2.f57475a
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
