package p315p4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends p315p4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f68083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f68084b;

    public a(long r1, long r3) {
            r0 = this;
            r0.<init>()
            r0.f68083a = r3
            r0.f68084b = r1
            return
    }

    @Override // p315p4.b
    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SCTE-35 PrivateCommand { ptsAdjustment="
            r0.<init>(r1)
            long r1 = r3.f68083a
            r0.append(r1)
            java.lang.String r1 = ", identifier= "
            r0.append(r1)
            long r1 = r3.f68084b
            java.lang.String r3 = " }"
            java.lang.String r3 = F9.k.b(r1, r3, r0)
            return r3
    }
}
