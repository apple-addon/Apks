package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13752a;

    public /* synthetic */ H(int r1) {
            r0 = this;
            r0.f13752a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            r0 = 0
            int r3 = r3.f13752a
            switch(r3) {
                case 0: goto L3b;
                case 1: goto L35;
                case 2: goto L30;
                case 3: goto L2b;
                case 4: goto L26;
                case 5: goto L23;
                case 6: goto L1c;
                case 7: goto Lb;
                default: goto L6;
            }
        L6:
            androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.room.viewmodel.IdRoomViewModel.b()
            return r3
        Lb:
            java.lang.Class<android.database.sqlite.SQLiteDatabase> r3 = android.database.sqlite.SQLiteDatabase.class
            java.lang.String r1 = "getThreadSession"
            r2 = 0
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L1b
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r1, r2)     // Catch: java.lang.Throwable -> L1b
            r1 = 1
            r3.setAccessible(r1)     // Catch: java.lang.Throwable -> L1b
            r0 = r3
        L1b:
            return r0
        L1c:
            mh.W r3 = new mh.W
            r0 = 3
            r3.<init>(r0)
            return r3
        L23:
            z0.T r3 = p172i0.j.f59406a
            return r0
        L26:
            z0.C0 r3 = C4.f.h(r0)
            return r3
        L2b:
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            java.lang.String r3 = "Requesting Google Play Age Signals access failed"
            return r3
        L30:
            kotlin.Unit r3 = com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.r()
            return r3
        L35:
            java.lang.String r3 = "LocalGridSize"
            Rb.n.a(r3)
            throw r0
        L3b:
            float r3 = O.S.f13850a
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            return r3
    }
}
