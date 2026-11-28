package p003a0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements p003a0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f28632a;

    public c(float r1) {
            r0 = this;
            r0.<init>()
            r0.f28632a = r1
            return
    }

    @Override // p003a0.b
    public final float a(long r1, O1.c r3) {
            r0 = this;
            float r0 = r0.f28632a
            float r0 = r3.A1(r0)
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L3
            goto L16
        L3:
            boolean r0 = r2 instanceof p003a0.c
            if (r0 != 0) goto L8
            goto L14
        L8:
            a0.c r2 = (p003a0.c) r2
            float r1 = r1.f28632a
            float r2 = r2.f28632a
            boolean r1 = O1.f.e(r1, r2)
            if (r1 != 0) goto L16
        L14:
            r1 = 0
            return r1
        L16:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r0 = this;
            float r0 = r0.f28632a
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CornerSize(size = "
            r0.<init>(r1)
            float r2 = r2.f28632a
            r0.append(r2)
            java.lang.String r2 = ".dp)"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
