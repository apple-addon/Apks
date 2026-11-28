package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4147f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f51258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.fragment.app.H f51259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f51260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f51261d;

    /* JADX INFO: renamed from: com.apple.android.music.utils.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Dh.e<com.apple.android.music.storeapi.model.responses.update.SoftwareUpdatesResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.utils.C4147f f51262a;

        public a(com.apple.android.music.utils.C4147f r1) {
                r0 = this;
                r0.<init>()
                r0.f51262a = r1
                return
        }

        @Override // Dh.e
        public final void accept(com.apple.android.music.storeapi.model.responses.update.SoftwareUpdatesResponse r10) throws java.lang.Throwable {
                r9 = this;
                com.apple.android.music.storeapi.model.responses.update.SoftwareUpdatesResponse r10 = (com.apple.android.music.storeapi.model.responses.update.SoftwareUpdatesResponse) r10
                com.apple.android.music.utils.f r9 = r9.f51262a
                java.util.Map r10 = r10.getAppleApps()
                java.lang.String r0 = "AppleMusic_2"
                java.lang.Object r0 = r10.get(r0)
                com.google.gson.internal.LinkedTreeMap r0 = (com.google.gson.internal.LinkedTreeMap) r0
                java.lang.String r1 = "AppleMusic_Beta"
                java.lang.Object r10 = r10.get(r1)
                com.google.gson.internal.LinkedTreeMap r10 = (com.google.gson.internal.LinkedTreeMap) r10
                boolean r1 = r9.f51261d     // Catch: java.lang.Exception -> Lce
                if (r1 != 0) goto Le0
                r1 = 0
                r2 = 2
                java.lang.String r3 = "value"
                java.lang.String r4 = "mandatoryUpdate"
                java.lang.String r5 = "version"
                if (r0 == 0) goto L79
                java.lang.Object r6 = r0.get(r5)     // Catch: java.lang.Exception -> Lce
                if (r6 == 0) goto L79
                java.lang.Object r10 = r0.get(r5)     // Catch: java.lang.Exception -> Lce
                java.lang.Double r10 = (java.lang.Double) r10     // Catch: java.lang.Exception -> Lce
                double r5 = r10.doubleValue()     // Catch: java.lang.Exception -> Lce
                java.lang.String r10 = java.lang.String.valueOf(r5)     // Catch: java.lang.Exception -> Lce
                ja.c r7 = p202ja.C5107c.f60731a     // Catch: java.lang.Exception -> Lce
                kotlin.jvm.internal.l.g(r10, r3)     // Catch: java.lang.Exception -> Lce
                ja.c r3 = p202ja.C5107c.f60731a     // Catch: java.lang.Exception -> Lce
                r3.getClass()     // Catch: java.lang.Exception -> Lce
                ja.E0 r3 = p202ja.C5107c.f()     // Catch: java.lang.Exception -> Lce
                O2.e$a<java.lang.String> r7 = p202ja.C5107c.f60748j     // Catch: java.lang.Exception -> Lce
                r3.h(r7, r10)     // Catch: java.lang.Exception -> Lce
                int r10 = r9.f51260c     // Catch: java.lang.Exception -> Lce
                double r7 = (double) r10     // Catch: java.lang.Exception -> Lce
                int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r10 <= 0) goto Le0
                java.lang.Object r10 = r0.get(r4)     // Catch: java.lang.Exception -> Lce
                java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Exception -> Lce
                boolean r10 = r10.booleanValue()     // Catch: java.lang.Exception -> Lce
                if (r10 == 0) goto L70
                r9.c()     // Catch: java.lang.Exception -> Lce
                Xj.c r9 = Nj.Y.f13596a     // Catch: java.lang.Exception -> Lce
                Xj.b r9 = Xj.b.f26480b     // Catch: java.lang.Exception -> Lce
                ja.k r10 = new ja.k     // Catch: java.lang.Exception -> Lce
                r10.<init>(r2, r1)     // Catch: java.lang.Exception -> Lce
                Nj.C1699g.d(r9, r10)     // Catch: java.lang.Exception -> Lce
                return
            L70:
                com.apple.android.music.utils.g r10 = new com.apple.android.music.utils.g     // Catch: java.lang.Exception -> Lce
                r10.<init>(r9)     // Catch: java.lang.Exception -> Lce
                com.apple.android.music.utils.I0.l(r10)     // Catch: java.lang.Exception -> Lce
                return
            L79:
                if (r10 == 0) goto Le0
                java.lang.Object r0 = r10.get(r5)     // Catch: java.lang.Exception -> Lce
                if (r0 == 0) goto Le0
                java.lang.Object r0 = r10.get(r5)     // Catch: java.lang.Exception -> Lce
                java.lang.Double r0 = (java.lang.Double) r0     // Catch: java.lang.Exception -> Lce
                double r5 = r0.doubleValue()     // Catch: java.lang.Exception -> Lce
                java.lang.String r0 = java.lang.String.valueOf(r5)     // Catch: java.lang.Exception -> Lce
                ja.c r7 = p202ja.C5107c.f60731a     // Catch: java.lang.Exception -> Lce
                kotlin.jvm.internal.l.g(r0, r3)     // Catch: java.lang.Exception -> Lce
                ja.c r3 = p202ja.C5107c.f60731a     // Catch: java.lang.Exception -> Lce
                r3.getClass()     // Catch: java.lang.Exception -> Lce
                ja.E0 r3 = p202ja.C5107c.f()     // Catch: java.lang.Exception -> Lce
                O2.e$a<java.lang.String> r7 = p202ja.C5107c.f60748j     // Catch: java.lang.Exception -> Lce
                r3.h(r7, r0)     // Catch: java.lang.Exception -> Lce
                int r0 = r9.f51260c     // Catch: java.lang.Exception -> Lce
                double r7 = (double) r0     // Catch: java.lang.Exception -> Lce
                int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r0 <= 0) goto Le0
                java.lang.Object r10 = r10.get(r4)     // Catch: java.lang.Exception -> Lce
                java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Exception -> Lce
                boolean r10 = r10.booleanValue()     // Catch: java.lang.Exception -> Lce
                if (r10 == 0) goto Lc5
                r9.c()     // Catch: java.lang.Exception -> Lce
                Xj.c r9 = Nj.Y.f13596a     // Catch: java.lang.Exception -> Lce
                Xj.b r9 = Xj.b.f26480b     // Catch: java.lang.Exception -> Lce
                ja.k r10 = new ja.k     // Catch: java.lang.Exception -> Lce
                r10.<init>(r2, r1)     // Catch: java.lang.Exception -> Lce
                Nj.C1699g.d(r9, r10)     // Catch: java.lang.Exception -> Lce
                return
            Lc5:
                com.apple.android.music.utils.g r10 = new com.apple.android.music.utils.g     // Catch: java.lang.Exception -> Lce
                r10.<init>(r9)     // Catch: java.lang.Exception -> Lce
                com.apple.android.music.utils.I0.l(r10)     // Catch: java.lang.Exception -> Lce
                return
            Lce:
                r9 = move-exception
                java.lang.StringBuilder r10 = new java.lang.StringBuilder
                java.lang.String r0 = "Error when checking for app update "
                r10.<init>(r0)
                r10.append(r9)
                java.lang.String r9 = r10.toString()
                p080dc.c.b(r9)
            Le0:
                return
        }
    }

    public C4147f(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.f51258a = r1
            r1 = 1
            r0.f51261d = r1
            return
    }

    public C4147f(com.apple.android.music.common.activity.TopNavigationActivity r1, androidx.fragment.app.H r2) {
            r0 = this;
            r0.<init>()
            r0.f51258a = r1
            r1 = 0
            r0.f51261d = r1
            r0.f51259b = r2
            return
    }

    public final void a() {
            r9 = this;
            java.lang.String r0 = "0"
            r1 = 0
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1a
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.a.c()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1a
            android.content.pm.PackageManager r3 = r2.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1a
            java.lang.String r2 = r2.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1a
            android.content.pm.PackageInfo r2 = r3.getPackageInfo(r2, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1a
            int r2 = r2.versionCode     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1a
            r9.f51260c = r2     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1a
            goto L1c
        L1a:
            r9.f51260c = r1
        L1c:
            ja.c r1 = p202ja.C5107c.f60731a     // Catch: java.lang.NumberFormatException -> L32
            r1.getClass()     // Catch: java.lang.NumberFormatException -> L32
            ja.E0 r1 = p202ja.C5107c.f()     // Catch: java.lang.NumberFormatException -> L32
            O2.e$a<java.lang.String> r2 = p202ja.C5107c.f60748j     // Catch: java.lang.NumberFormatException -> L32
            java.lang.Object r1 = r1.d(r2, r0)     // Catch: java.lang.NumberFormatException -> L32
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.NumberFormatException -> L32
            double r1 = java.lang.Double.parseDouble(r1)     // Catch: java.lang.NumberFormatException -> L32
            goto L34
        L32:
            r1 = 0
        L34:
            ja.c r3 = p202ja.C5107c.f60731a
            r3.getClass()
            ja.E0 r4 = p202ja.C5107c.f()
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r6 = p202ja.C5107c.l
            java.lang.Object r4 = r4.d(r6, r5)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L58
            int r4 = r9.f51260c
            double r7 = (double) r4
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 >= 0) goto L58
            r9.c()
            goto Lb4
        L58:
            long r1 = java.lang.System.currentTimeMillis()
            boolean r4 = r9.f51261d
            java.lang.String r7 = "value"
            if (r4 == 0) goto L79
            java.lang.String r0 = java.lang.String.valueOf(r1)
            kotlin.jvm.internal.l.g(r0, r7)
            r3.getClass()
            ja.E0 r1 = p202ja.C5107c.f()
            O2.e$a<java.lang.String> r2 = p202ja.C5107c.f60749k
            r1.h(r2, r0)
            r9.b()
            goto Lb4
        L79:
            ja.E0 r3 = p202ja.C5107c.f()
            r3.h(r6, r5)
            ja.E0 r3 = p202ja.C5107c.f()     // Catch: java.lang.NumberFormatException -> L91
            O2.e$a<java.lang.String> r4 = p202ja.C5107c.f60749k     // Catch: java.lang.NumberFormatException -> L91
            java.lang.Object r0 = r3.d(r4, r0)     // Catch: java.lang.NumberFormatException -> L91
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.NumberFormatException -> L91
            long r3 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> L91
            goto L93
        L91:
            r3 = 0
        L93:
            long r3 = r1 - r3
            r5 = 86400000(0x5265c00, double:4.2687272E-316)
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 <= 0) goto Lb4
            java.lang.String r0 = java.lang.String.valueOf(r1)
            kotlin.jvm.internal.l.g(r0, r7)
            ja.c r1 = p202ja.C5107c.f60731a
            r1.getClass()
            ja.E0 r1 = p202ja.C5107c.f()
            O2.e$a<java.lang.String> r2 = p202ja.C5107c.f60749k
            r1.h(r2, r0)
            r9.b()
        Lb4:
            return
    }

    public final void b() {
            r5 = this;
            com.google.gson.Gson r0 = p224kb.C5252f.f62724a
            kb.a r0 = new kb.a
            r0.<init>()
            Mh.a r1 = new Mh.a
            r1.<init>(r0)
            zh.l r0 = p502yh.a.a()
            Mh.m r0 = r1.i(r0)
            com.apple.android.music.utils.f$a r1 = new com.apple.android.music.utils.f$a
            r1.<init>(r5)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            G8.i r3 = new G8.i
            r4 = 6
            r3.<init>(r5, r4)
            r2.f40435a = r3
            com.apple.android.music.common.D0$a r5 = r2.a()
            r0.j(r1, r5)
            return
    }

    public final void c() {
            r3 = this;
            java.lang.Class<cc.a> r0 = p058cc.a.class
            java.lang.String r0 = r0.getSimpleName()
            androidx.fragment.app.H r3 = r3.f51259b
            androidx.fragment.app.o r1 = r3.E(r0)
            cc.a r1 = (p058cc.a) r1
            if (r1 != 0) goto L1c
            cc.a r1 = new cc.a
            r1.<init>()
            r2 = 0
            r1.setCancelable(r2)
            r1.show(r3, r0)
        L1c:
            return
    }
}
