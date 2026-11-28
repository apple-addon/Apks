package p193j1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p193j1.d f59982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p193j1.d f59983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f59984c;

    public b() {
            r3 = this;
            r3.<init>()
            j1.d$a r0 = j1.d.a.Lsq2
            j1.d r1 = new j1.d
            r2 = 0
            r1.<init>(r2, r0)
            r3.f59982a = r1
            j1.d r1 = new j1.d
            r1.<init>(r2, r0)
            r3.f59983b = r1
            return
    }

    public final void a(long r3, long r5) {
            r2 = this;
            r0 = 32
            long r0 = r5 >> r0
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            j1.d r1 = r2.f59982a
            r1.a(r3, r0)
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r0
            int r5 = (int) r5
            float r5 = java.lang.Float.intBitsToFloat(r5)
            j1.d r2 = r2.f59983b
            r2.a(r3, r5)
            return
    }
}
