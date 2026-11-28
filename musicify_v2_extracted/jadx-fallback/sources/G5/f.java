package G5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5034b;

    public /* synthetic */ f(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f5033a = r2
            r0.f5034b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r6 = this;
            r0 = 0
            r1 = 0
            r2 = 1
            java.lang.Object r3 = r6.f5034b
            int r6 = r6.f5033a
            switch(r6) {
                case 0: goto L11a;
                case 1: goto L113;
                case 2: goto Lbd;
                case 3: goto Lb5;
                case 4: goto L4c;
                case 5: goto L42;
                case 6: goto L32;
                case 7: goto L2a;
                case 8: goto L20;
                case 9: goto L16;
                default: goto La;
            }
        La:
            la.v0 r3 = (p242la.C5382v0) r3
            oi.a<kotlin.Unit> r6 = r3.f64201j
            if (r6 == 0) goto L13
            r6.invoke()
        L13:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L16:
            la.d r3 = (p242la.C5328d) r3
            O.l r6 = r3.l
            r6.invoke()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L20:
            l0.t r3 = (p233l0.C5305t) r3
            p0.p0 r6 = r3.f63374Y
            r6.h(r2)
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        L2a:
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            java.util.Objects.toString(r3)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L32:
            com.apple.android.music.common.views.b0 r6 = new com.apple.android.music.common.views.b0
            r0 = 2131361917(0x7f0a007d, float:1.83436E38)
            r6.<init>(r0)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r3 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r3
            r3.onOptionsItemSelected(r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L42:
            int r6 = p033b9.AbstractC3109x.f35576j
            b9.x r3 = (p033b9.AbstractC3109x) r3
            r3.z1()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L4c:
            X.U r3 = (X.U) r3
            O.D r6 = r3.f25242k
            boolean r6 = r6.b()
            if (r6 != 0) goto L5b
            int r6 = r3.l()
            goto Lac
        L5b:
            z0.A0 r6 = r3.f25249s
            int r0 = r6.p()
            r1 = -1
            if (r0 == r1) goto L69
            int r6 = r6.p()
            goto Lac
        L69:
            float r6 = r3.m()
            float r6 = java.lang.Math.abs(r6)
            O1.c r0 = r3.f25247q
            float r1 = X.X.f25267a
            float r0 = r0.A1(r1)
            int r1 = r3.p()
            float r1 = (float) r1
            r4 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r4
            float r0 = java.lang.Math.min(r0, r1)
            int r1 = r3.p()
            float r1 = (float) r1
            float r0 = r0 / r1
            float r0 = java.lang.Math.abs(r0)
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 < 0) goto La8
            z0.C0 r6 = r3.f25230H
            java.lang.Object r6 = r6.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto La5
            int r6 = r3.f25236e
            int r6 = r6 + r2
            goto Lac
        La5:
            int r6 = r3.f25236e
            goto Lac
        La8:
            int r6 = r3.l()
        Lac:
            int r6 = r3.k(r6)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            return r6
        Lb5:
            Sb.S0 r3 = (Sb.S0) r3
            r3.d()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        Lbd:
            android.app.Application r3 = (android.app.Application) r3
            android.content.Context r6 = r3.getApplicationContext()
            int r2 = Oa.o.f14912a
            Oa.h r2 = new Oa.h
            r2.<init>(r6)
            android.database.sqlite.SQLiteDatabase r2 = r2.a()
            java.lang.String r3 = Oa.o.h(r6)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "SELECT * FROM TVRATINGS WHERE countrycode='"
            r4.<init>(r5)
            java.lang.String r3 = r3.toUpperCase()
            r4.append(r3)
            java.lang.String r3 = "'"
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            android.database.Cursor r1 = r2.rawQuery(r3, r1)
            Oa.i r1 = Oa.o.c(r1)
            r3 = 900(0x384, float:1.261E-42)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4 = 2132019711(0x7f1409ff, float:1.9677765E38)
            java.lang.String r4 = r6.getString(r4)
            r1.put(r3, r4)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3 = 2132019713(0x7f140a01, float:1.9677769E38)
            java.lang.String r6 = r6.getString(r3)
            r1.put(r0, r6)
            r2.close()
            return r1
        L113:
            com.apple.android.music.settings2.model.AccountSettingsViewModel r3 = (com.apple.android.music.settings2.model.AccountSettingsViewModel) r3
            kotlin.Unit r6 = com.apple.android.music.settings2.model.AccountSettingsViewModel.b(r3)
            return r6
        L11a:
            G5.g r3 = (G5.g) r3
            F5.d r6 = r3.f5036b
            r6.getClass()
            java.lang.Class r1 = r6.b()     // Catch: java.lang.ClassNotFoundException -> L125
        L125:
            if (r1 != 0) goto L128
            goto L15d
        L128:
            java.lang.Class r6 = r3.b()
            java.lang.Class<android.app.Activity> r3 = android.app.Activity.class
            java.lang.Class[] r3 = new java.lang.Class[]{r3, r1}
            java.lang.String r4 = "addWindowLayoutInfoListener"
            java.lang.reflect.Method r3 = r6.getMethod(r4, r3)
            java.lang.String r4 = "removeWindowLayoutInfoListener"
            java.lang.Class[] r1 = new java.lang.Class[]{r1}
            java.lang.reflect.Method r6 = r6.getMethod(r4, r1)
            kotlin.jvm.internal.l.d(r3)
            int r1 = r3.getModifiers()
            boolean r1 = java.lang.reflect.Modifier.isPublic(r1)
            if (r1 == 0) goto L15d
            kotlin.jvm.internal.l.d(r6)
            int r6 = r6.getModifiers()
            boolean r6 = java.lang.reflect.Modifier.isPublic(r6)
            if (r6 == 0) goto L15d
            r0 = r2
        L15d:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r0)
            return r6
    }
}
