package U9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements java.io.Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f22227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f22228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f22229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f22230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f22231e;

    public final long a() {
            r6 = this;
            java.lang.String r0 = "GMT"
            java.util.TimeZone r0 = java.util.TimeZone.getTimeZone(r0)
            java.util.Calendar r0 = java.util.Calendar.getInstance(r0)
            long r1 = r0.getTimeInMillis()
            r3 = 2001(0x7d1, float:2.804E-42)
            r4 = 1
            r0.set(r4, r3)
            r3 = 2
            r5 = 0
            r0.set(r3, r5)
            r3 = 5
            r0.set(r3, r4)
            r3 = 12
            r0.set(r3, r5)
            r3 = 13
            r0.set(r3, r5)
            r3 = 11
            r0.set(r3, r5)
            long r3 = r0.getTimeInMillis()
            long r1 = r1 - r3
            r3 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 / r3
            r6.f22231e = r1
            return r1
    }
}
