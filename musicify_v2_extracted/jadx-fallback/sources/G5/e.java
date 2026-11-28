package G5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5032b;

    public /* synthetic */ e(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f5031a = r2
            r0.f5032b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r8 = this;
            r0 = 0
            java.lang.Object r1 = r8.f5032b
            int r8 = r8.f5031a
            switch(r8) {
                case 0: goto Le3;
                case 1: goto Lce;
                case 2: goto L77;
                case 3: goto L5d;
                case 4: goto L53;
                case 5: goto L3d;
                case 6: goto L26;
                case 7: goto L1e;
                case 8: goto L12;
                default: goto L8;
            }
        L8:
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r1.setValue(r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L12:
            la.v0 r1 = (p242la.C5382v0) r1
            oi.a<kotlin.Unit> r8 = r1.f64200i
            if (r8 == 0) goto L1b
            r8.invoke()
        L1b:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L1e:
            l0.t r1 = (p233l0.C5305t) r1
            p291o1.C5571k.d(r1)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L26:
            int r8 = com.apple.android.music.settings2.fragment.SettingsFragment.f49489Y
            com.apple.android.music.settings2.fragment.SettingsFragment r1 = (com.apple.android.music.settings2.fragment.SettingsFragment) r1
            O4.w r2 = E1.M.g(r1)
            O4.L r5 = r1.f49502d
            r6 = 0
            r3 = 2131364289(0x7f0a09c1, float:1.834841E38)
            r4 = 0
            r7 = 10
            M9.p.p(r2, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L3d:
            int r8 = com.apple.android.music.player2.FullScreenVideoActivity.f47214n0
            com.apple.android.music.player2.FullScreenVideoActivity r1 = (com.apple.android.music.player2.FullScreenVideoActivity) r1
            J4.x r8 = r1.getMediaBrowser()
            if (r8 == 0) goto L4c
            long r0 = r8.getCurrentPosition()
            goto L4e
        L4c:
            r0 = 0
        L4e:
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
            return r8
        L53:
            int r8 = p033b9.AbstractC3109x.f35576j
            b9.x r1 = (p033b9.AbstractC3109x) r1
            r1.x1()
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L5d:
            X.U r1 = (X.U) r1
            O.D r8 = r1.f25242k
            boolean r8 = r8.b()
            if (r8 == 0) goto L6e
            z0.A0 r8 = r1.f25250t
            int r8 = r8.p()
            goto L72
        L6e:
            int r8 = r1.l()
        L72:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            return r8
        L77:
            android.app.Application r1 = (android.app.Application) r1
            android.content.Context r8 = r1.getApplicationContext()
            int r1 = Oa.o.f14912a
            Oa.h r1 = new Oa.h
            r1.<init>(r8)
            android.database.sqlite.SQLiteDatabase r1 = r1.a()
            java.lang.String r2 = Oa.o.h(r8)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "SELECT * FROM MOVIESRATINGS WHERE countrycode='"
            r3.<init>(r4)
            java.lang.String r2 = r2.toUpperCase()
            r3.append(r2)
            java.lang.String r2 = "'"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r3 = 0
            android.database.Cursor r2 = r1.rawQuery(r2, r3)
            Oa.i r2 = Oa.o.c(r2)
            r3 = 900(0x384, float:1.261E-42)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4 = 2132019710(0x7f1409fe, float:1.9677763E38)
            java.lang.String r4 = r8.getString(r4)
            r2.put(r3, r4)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3 = 2132019712(0x7f140a00, float:1.9677767E38)
            java.lang.String r8 = r8.getString(r3)
            r2.put(r0, r8)
            r1.close()
            return r2
        Lce:
            L0.e r1 = (L0.e) r1
            L0.s<T, java.lang.Object> r8 = r1.f11317a
            T r0 = r1.f11320d
            if (r0 == 0) goto Ldb
            java.lang.Object r8 = r8.a(r1, r0)
            return r8
        Ldb:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Value should be initialized"
            r8.<init>(r0)
            throw r8
        Le3:
            G5.g r1 = (G5.g) r1
            java.lang.Class r8 = r1.b()
            java.lang.Class[] r2 = new java.lang.Class[r0]
            java.lang.String r3 = "getSupportedWindowFeatures"
            java.lang.reflect.Method r8 = r8.getMethod(r3, r2)
            kotlin.jvm.internal.l.d(r8)
            int r2 = r8.getModifiers()
            boolean r2 = java.lang.reflect.Modifier.isPublic(r2)
            if (r2 == 0) goto L116
            java.lang.ClassLoader r1 = r1.f5035a
            java.lang.String r2 = "androidx.window.extensions.layout.SupportedWindowFeatures"
            java.lang.Class r1 = r1.loadClass(r2)
            java.lang.String r2 = "loadClass(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.Class r8 = r8.getReturnType()
            boolean r8 = r8.equals(r1)
            if (r8 == 0) goto L116
            r0 = 1
        L116:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r0)
            return r8
    }
}
