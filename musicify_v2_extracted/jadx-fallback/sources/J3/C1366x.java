package J3;

/* JADX INFO: renamed from: J3.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1366x implements C3.C1004w.a, T1.c.InterfaceC0208c, Od.m.a, Xg.f.a, com.airbnb.epoxy.h0, p326pg.d {
    public static java.lang.Object b(int r1, java.util.List r2) {
            int r0 = r2.size()
            int r0 = r0 - r1
            java.lang.Object r1 = r2.get(r0)
            return r1
    }

    public static java.lang.String d(java.lang.StringBuilder r0, int r1, char r2) {
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
    }

    public static void f(int r0, p506z0.C6994q r1, p291o1.InterfaceC5563g.a.b r2, p506z0.C6994q r3, p291o1.InterfaceC5563g.a.C0784a r4) {
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            p506z0.H1.a(r1, r0, r2)
            p506z0.H1.b(r3, r4)
            return
    }

    @Override // com.airbnb.epoxy.h0
    public void a(com.airbnb.epoxy.AbstractC3235l r1, com.airbnb.epoxy.AbstractC3235l.a r2, float r3, float r4, int r5, int r6) {
            r0 = this;
            r0 = r1
            com.apple.android.music.L r0 = (com.apple.android.music.L) r0
            r1 = r2
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r6
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.w(r0, r1, r2, r3, r4, r5)
            return
    }

    @Override // Od.m.a
    public java.lang.Object apply(java.lang.Object r2) {
            r1 = this;
            android.database.sqlite.SQLiteDatabase r2 = (android.database.sqlite.SQLiteDatabase) r2
            r1 = 0
            java.lang.String[] r1 = new java.lang.String[r1]
            java.lang.String r0 = "SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id"
            android.database.Cursor r1 = r2.rawQuery(r0, r1)
            I8.a r2 = new I8.a
            r2.<init>()
            java.lang.Object r1 = Od.m.n(r1, r2)
            java.util.List r1 = (java.util.List) r1
            return r1
    }

    @Override // p326pg.d
    public java.lang.Object c(p326pg.v r1) {
            r0 = this;
            pg.p<java.util.concurrent.ScheduledExecutorService> r0 = com.google.firebase.concurrent.ExecutorsRegistrar.f55546a
            qg.p r0 = p345qg.p.INSTANCE
            return r0
    }

    @Override // Xg.f.a
    public java.lang.String e(android.content.Context r1) {
            r0 = this;
            android.content.pm.PackageManager r0 = r1.getPackageManager()
            java.lang.String r1 = r1.getPackageName()
            java.lang.String r0 = r0.getInstallerPackageName(r1)
            if (r0 == 0) goto L13
            java.lang.String r0 = com.google.firebase.FirebaseCommonRegistrar.a(r0)
            return r0
        L13:
            java.lang.String r0 = ""
            return r0
    }

    @Override // T1.c.InterfaceC0208c
    public java.lang.Object g(T1.c.a r1) {
            r0 = this;
            java.lang.Object r0 = androidx.work.c.d(r1)
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
