package S3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class d extends S3.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f19115j;

    public d(F3.f r12, F3.n r13, p509z3.r r14, int r15, java.lang.Object r16, long r17, long r19, long r21) {
            r11 = this;
            r3 = 1
            r0 = r11
            r1 = r12
            r2 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r9 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r9)
            r12 = r21
            r11.f19115j = r12
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = super.toString()
            r0.append(r1)
            java.lang.String r1 = " "
            r0.append(r1)
            F3.n r3 = r3.f19105b
            long r1 = r3.f3764f
            r0.append(r1)
            java.lang.String r1 = "-"
            r0.append(r1)
            long r1 = r3.f3765g
            r0.append(r1)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
