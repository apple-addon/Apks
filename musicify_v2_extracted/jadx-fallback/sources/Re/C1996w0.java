package Re;

/* JADX INFO: renamed from: Re.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1996w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f18173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f18176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Re.C2001x0 f18177e;

    public C1996w0(Re.C2001x0 r1, java.lang.String r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f18177e = r1
            p283ne.C5538m.e(r2)
            r0.f18173a = r2
            r0.f18174b = r3
            return
    }

    public final void a(boolean r3) {
            r2 = this;
            Re.x0 r0 = r2.f18177e
            android.content.SharedPreferences r0 = r0.q()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r1 = r2.f18173a
            r0.putBoolean(r1, r3)
            r0.apply()
            r2.f18176d = r3
            return
    }

    public final boolean b() {
            r3 = this;
            boolean r0 = r3.f18175c
            if (r0 != 0) goto L17
            r0 = 1
            r3.f18175c = r0
            Re.x0 r0 = r3.f18177e
            android.content.SharedPreferences r0 = r0.q()
            java.lang.String r1 = r3.f18173a
            boolean r2 = r3.f18174b
            boolean r0 = r0.getBoolean(r1, r2)
            r3.f18176d = r0
        L17:
            boolean r3 = r3.f18176d
            return r3
    }
}
