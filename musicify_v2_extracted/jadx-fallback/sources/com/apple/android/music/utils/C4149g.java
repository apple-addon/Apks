package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4149g implements kotlin.coroutines.Continuation<com.apple.android.music.utils.StoreLoc> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.utils.C4147f f51265a;

    /* JADX INFO: renamed from: com.apple.android.music.utils.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f51266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.utils.C4149g f51267b;

        public a(com.apple.android.music.utils.C4149g r1, java.lang.String r2) {
                r0 = this;
                r0.<init>()
                r0.f51267b = r1
                r0.f51266a = r2
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r7) {
                r6 = this;
                java.lang.String r7 = "android.intent.action.VIEW"
                java.lang.String r0 = "market://details?id="
                com.apple.android.music.utils.g r1 = r6.f51267b
                com.apple.android.music.utils.f r1 = r1.f51265a
                android.content.Context r2 = r1.f51258a
                java.lang.String r2 = r2.getPackageName()
                android.content.Context r3 = r1.f51258a
                android.content.pm.PackageManager r3 = r3.getPackageManager()
                com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Exception -> L71
                android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Exception -> L71
                com.apple.android.music.utils.i r5 = com.apple.android.music.utils.C4153i.f51285a     // Catch: java.lang.Exception -> L71
                android.content.pm.PackageManager r5 = r4.getPackageManager()     // Catch: java.lang.Throwable -> L2d
                java.lang.String r4 = r4.getPackageName()     // Catch: java.lang.Throwable -> L2d
                android.content.pm.InstallSourceInfo r4 = r5.getInstallSourceInfo(r4)     // Catch: java.lang.Throwable -> L2d
                java.lang.String r4 = r4.getInstallingPackageName()     // Catch: java.lang.Throwable -> L2d
                goto L2e
            L2d:
                r4 = 0
            L2e:
                java.lang.String r5 = "com.android.vending"
                boolean r4 = r5.equals(r4)     // Catch: java.lang.Exception -> L71
                if (r4 == 0) goto L57
                android.content.Intent r6 = new android.content.Intent     // Catch: java.lang.Exception -> L71
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L71
                r4.<init>(r0)     // Catch: java.lang.Exception -> L71
                r4.append(r2)     // Catch: java.lang.Exception -> L71
                java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L71
                android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L71
                r6.<init>(r7, r0)     // Catch: java.lang.Exception -> L71
                android.content.ComponentName r0 = r6.resolveActivity(r3)     // Catch: java.lang.Exception -> L71
                if (r0 == 0) goto La1
                android.content.Context r0 = r1.f51258a     // Catch: java.lang.Exception -> L71
                r0.startActivity(r6)     // Catch: java.lang.Exception -> L71
                return
            L57:
                android.content.Intent r0 = new android.content.Intent     // Catch: java.lang.Exception -> L71
                r0.<init>(r7)     // Catch: java.lang.Exception -> L71
                java.lang.String r6 = r6.f51266a     // Catch: java.lang.Exception -> L71
                android.net.Uri r6 = android.net.Uri.parse(r6)     // Catch: java.lang.Exception -> L71
                r0.setData(r6)     // Catch: java.lang.Exception -> L71
                android.content.ComponentName r6 = r0.resolveActivity(r3)     // Catch: java.lang.Exception -> L71
                if (r6 == 0) goto La1
                android.content.Context r6 = r1.f51258a     // Catch: java.lang.Exception -> L71
                r6.startActivity(r0)     // Catch: java.lang.Exception -> L71
                return
            L71:
                android.content.Intent r6 = new android.content.Intent
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                android.content.Context r4 = r1.f51258a
                android.content.res.Resources r4 = r4.getResources()
                r5 = 2132019163(0x7f1407db, float:1.9676653E38)
                java.lang.String r4 = r4.getString(r5)
                r0.append(r4)
                r0.append(r2)
                java.lang.String r0 = r0.toString()
                android.net.Uri r0 = android.net.Uri.parse(r0)
                r6.<init>(r7, r0)
                android.content.ComponentName r7 = r6.resolveActivity(r3)
                if (r7 == 0) goto La1
                android.content.Context r7 = r1.f51258a
                r7.startActivity(r6)
            La1:
                return
        }
    }

    public C4149g(com.apple.android.music.utils.C4147f r1) {
            r0 = this;
            r0.<init>()
            r0.f51265a = r1
            return
    }

    @Override // kotlin.coroutines.Continuation
    public final p108ei.e getContext() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(java.lang.Object r7) {
            r6 = this;
            com.apple.android.music.utils.StoreLoc r7 = (com.apple.android.music.utils.StoreLoc) r7
            java.lang.String r0 = "FUSE.Android.Download.Url"
            java.lang.String r7 = r7.getValueByKey(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            com.apple.android.music.utils.f r2 = r6.f51265a
            android.content.Context r3 = r2.f51258a
            r4 = 2132020105(0x7f140b89, float:1.9678564E38)
            java.lang.String r3 = r3.getString(r4)
            r4 = 0
            r1.<init>(r3, r4)
            r0.add(r1)
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            r3 = 2132020104(0x7f140b88, float:1.9678562E38)
            android.content.Context r4 = r2.f51258a
            java.lang.String r3 = r4.getString(r3)
            com.apple.android.music.utils.g$a r5 = new com.apple.android.music.utils.g$a
            r5.<init>(r6, r7)
            r1.<init>(r3, r5)
            com.apple.android.music.commerce.fragments.b$c r6 = I6.P.d(r0, r1)
            r7 = 2132020107(0x7f140b8b, float:1.9678568E38)
            java.lang.String r7 = r4.getString(r7)
            java.lang.String r7 = r7.toUpperCase()
            r6.f40223a = r7
            r7 = 2132020106(0x7f140b8a, float:1.9678566E38)
            java.lang.String r7 = r4.getString(r7)
            r6.f40224b = r7
            r6.f40225c = r0
            com.apple.android.music.commerce.fragments.b r6 = com.apple.android.music.commerce.fragments.C3368b.e1(r6)
            androidx.fragment.app.H r7 = r2.f51259b
            java.lang.String r0 = "b"
            r6.show(r7, r0)
            return
    }
}
