package J3;

/* JADX INFO: renamed from: J3.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1361s implements C3.C1004w.a, O3.y.d, Z3.C2803k.a.InterfaceC0312a, Pg.a.InterfaceC0161a {
    @Override // Z3.C2803k.a.InterfaceC0312a
    public java.lang.reflect.Constructor a() {
            r4 = this;
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            java.lang.String r0 = "androidx.media3.decoder.flac.FlacLibrary"
            java.lang.Class r0 = java.lang.Class.forName(r0)
            r1 = 0
            java.lang.Class[] r2 = new java.lang.Class[r1]
            java.lang.String r3 = "isAvailable"
            java.lang.reflect.Method r0 = r0.getMethod(r3, r2)
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 0
            java.lang.Object r0 = r0.invoke(r2, r1)
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L35
            java.lang.String r4 = "androidx.media3.decoder.flac.FlacExtractor"
            java.lang.Class r4 = java.lang.Class.forName(r4)
            java.lang.Class<Z3.n> r0 = Z3.InterfaceC2806n.class
            java.lang.Class r4 = r4.asSubclass(r0)
            java.lang.Class r0 = java.lang.Integer.TYPE
            java.lang.Class[] r0 = new java.lang.Class[]{r0}
            java.lang.reflect.Constructor r4 = r4.getConstructor(r0)
            return r4
        L35:
            return r2
    }

    @Override // Pg.a.InterfaceC0161a
    public void d(Pg.b r1) {
            r0 = this;
            java.lang.Object r0 = r1.get()
            Yg.a r0 = (Yg.a) r0
            r0.a()
            java.lang.String r0 = "FirebaseCrashlytics"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)
            return
    }

    @Override // O3.y.d
    public int getScore(java.lang.Object r1) {
            r0 = this;
            O3.r r1 = (O3.r) r1
            java.lang.String r0 = r1.f14487a
            java.lang.String r1 = "OMX.google"
            boolean r1 = r0.startsWith(r1)
            if (r1 != 0) goto L17
            java.lang.String r1 = "c2.android"
            boolean r0 = r0.startsWith(r1)
            if (r0 == 0) goto L15
            goto L17
        L15:
            r0 = 0
            return r0
        L17:
            r0 = 1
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
