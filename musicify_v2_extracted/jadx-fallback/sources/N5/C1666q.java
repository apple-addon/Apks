package N5;

/* JADX INFO: renamed from: N5.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1666q extends p157h5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.content.Context f13111c;

    public C1666q(android.content.Context r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r2, r3)
            r0.f13111c = r1
            return
    }

    @Override // p157h5.a
    public final void b(p316p5.b r5) {
            r4 = this;
            java.lang.String r0 = "db"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r4.f59056b
            r1 = 10
            r2 = 1
            java.lang.String r3 = "reschedule_needed"
            if (r0 < r1) goto L1a
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r4 = new java.lang.Object[]{r3, r4}
            r5.q0(r4)
            return
        L1a:
            android.content.Context r4 = r4.f13111c
            java.lang.String r5 = "androidx.work.util.preferences"
            r0 = 0
            android.content.SharedPreferences r4 = r4.getSharedPreferences(r5, r0)
            android.content.SharedPreferences$Editor r4 = r4.edit()
            android.content.SharedPreferences$Editor r4 = r4.putBoolean(r3, r2)
            r4.apply()
            return
    }
}
