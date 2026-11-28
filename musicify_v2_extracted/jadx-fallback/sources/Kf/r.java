package Kf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends Kf.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Integer f11003a;

    public /* synthetic */ r(java.lang.Integer r1) {
            r0 = this;
            r0.<init>()
            r0.f11003a = r1
            return
    }

    @Override // Kf.b
    public final java.lang.Integer a() {
            r0 = this;
            java.lang.Integer r0 = r0.f11003a
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r2 != r1) goto L3
            goto L14
        L3:
            boolean r0 = r2 instanceof Kf.b
            if (r0 == 0) goto L1f
            Kf.b r2 = (Kf.b) r2
            java.lang.Integer r1 = r1.f11003a
            if (r1 != 0) goto L16
            java.lang.Integer r1 = r2.a()
            if (r1 == 0) goto L14
            goto L1f
        L14:
            r1 = 1
            return r1
        L16:
            java.lang.Integer r2 = r2.a()
            boolean r1 = r1.equals(r2)
            return r1
        L1f:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r1 = this;
            java.lang.Integer r1 = r1.f11003a
            if (r1 != 0) goto L6
            r1 = 0
            goto La
        L6:
            int r1 = r1.hashCode()
        La:
            r0 = 1000003(0xf4243, float:1.401303E-39)
            r1 = r1 ^ r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AgeSignalsAccessResult{ageSignalsStatus="
            r0.<init>(r1)
            java.lang.Integer r2 = r2.f11003a
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
