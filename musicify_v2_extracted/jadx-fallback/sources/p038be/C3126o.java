package p038be;

/* JADX INFO: renamed from: be.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3126o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f36053a;

    public /* synthetic */ C3126o(long r1) {
            r0 = this;
            r0.<init>()
            r0.f36053a = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L19
        L3:
            boolean r0 = r3 instanceof p038be.C3126o
            if (r0 != 0) goto L8
            goto L1b
        L8:
            be.o r3 = (p038be.C3126o) r3
            long r0 = r3.f36053a
            long r2 = r2.f36053a
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto L1b
            r2 = 0
            boolean r2 = p283ne.C5537l.a(r2, r2)
            if (r2 == 0) goto L1b
        L19:
            r2 = 1
            return r2
        L1b:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            long r0 = r3.f36053a
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r2 = 0
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r0, r1, r2}
            int r3 = java.util.Arrays.hashCode(r3)
            return r3
    }
}
