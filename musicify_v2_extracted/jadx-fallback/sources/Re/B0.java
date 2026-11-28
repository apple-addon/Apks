package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f17180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f17181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f17182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Re.C2001x0 f17184e;

    public B0(Re.C2001x0 r3, long r4) {
            r2 = this;
            r2.<init>()
            r2.f17184e = r3
            java.lang.String r3 = "health_monitor"
            p283ne.C5538m.e(r3)
            r0 = 0
            int r3 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r3 <= 0) goto L12
            r3 = 1
            goto L13
        L12:
            r3 = 0
        L13:
            p283ne.C5538m.b(r3)
            java.lang.String r3 = "health_monitor:start"
            r2.f17180a = r3
            java.lang.String r3 = "health_monitor:count"
            r2.f17181b = r3
            java.lang.String r3 = "health_monitor:value"
            r2.f17182c = r3
            r2.f17183d = r4
            return
    }

    public final void a() {
            r4 = this;
            Re.x0 r0 = r4.f17184e
            r0.g()
            Re.R0 r1 = r0.f18141a
            se.a r1 = r1.f17572H
            r1.getClass()
            long r1 = java.lang.System.currentTimeMillis()
            android.content.SharedPreferences r0 = r0.q()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r3 = r4.f17181b
            r0.remove(r3)
            java.lang.String r3 = r4.f17182c
            r0.remove(r3)
            java.lang.String r4 = r4.f17180a
            r0.putLong(r4, r1)
            r0.apply()
            return
    }
}
