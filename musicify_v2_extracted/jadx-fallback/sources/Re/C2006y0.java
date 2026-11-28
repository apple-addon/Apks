package Re;

/* JADX INFO: renamed from: Re.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2006y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f18223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f18224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f18226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Re.C2001x0 f18227e;

    public C2006y0(Re.C2001x0 r1, java.lang.String r2, long r3) {
            r0 = this;
            r0.<init>()
            r0.f18227e = r1
            p283ne.C5538m.e(r2)
            r0.f18223a = r2
            r0.f18224b = r3
            return
    }

    public final long a() {
            r4 = this;
            boolean r0 = r4.f18225c
            if (r0 != 0) goto L17
            r0 = 1
            r4.f18225c = r0
            Re.x0 r0 = r4.f18227e
            android.content.SharedPreferences r0 = r0.q()
            java.lang.String r1 = r4.f18223a
            long r2 = r4.f18224b
            long r0 = r0.getLong(r1, r2)
            r4.f18226d = r0
        L17:
            long r0 = r4.f18226d
            return r0
    }

    public final void b(long r3) {
            r2 = this;
            Re.x0 r0 = r2.f18227e
            android.content.SharedPreferences r0 = r0.q()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r1 = r2.f18223a
            r0.putLong(r1, r3)
            r0.apply()
            r2.f18226d = r3
            return
    }
}
