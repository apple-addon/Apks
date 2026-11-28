package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f17173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f17174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f17175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Re.C2001x0 f17176d;

    public A0(Re.C2001x0 r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f17176d = r1
            p283ne.C5538m.e(r2)
            r0.f17173a = r2
            return
    }

    public final java.lang.String a() {
            r3 = this;
            boolean r0 = r3.f17174b
            if (r0 != 0) goto L16
            r0 = 1
            r3.f17174b = r0
            Re.x0 r0 = r3.f17176d
            android.content.SharedPreferences r0 = r0.q()
            java.lang.String r1 = r3.f17173a
            r2 = 0
            java.lang.String r0 = r0.getString(r1, r2)
            r3.f17175c = r0
        L16:
            java.lang.String r3 = r3.f17175c
            return r3
    }

    public final void b(java.lang.String r3) {
            r2 = this;
            Re.x0 r0 = r2.f17176d
            android.content.SharedPreferences r0 = r0.q()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r1 = r2.f17173a
            r0.putString(r1, r3)
            r0.apply()
            r2.f17175c = r3
            return
    }
}
