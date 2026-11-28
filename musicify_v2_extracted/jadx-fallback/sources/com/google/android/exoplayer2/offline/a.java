package com.google.android.exoplayer2.offline;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f52532b;

    public /* synthetic */ a(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f52531a = r2
            r0.f52532b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r6 = this;
            int r0 = r6.f52531a
            switch(r0) {
                case 0: goto L8c;
                default: goto L5;
            }
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 1
            r2 = 33
            if (r0 < r2) goto L89
            android.content.ComponentName r3 = new android.content.ComponentName
            java.lang.Object r6 = r6.f52532b
            android.content.Context r6 = (android.content.Context) r6
            java.lang.String r4 = "androidx.appcompat.app.AppLocalesMetadataHolderService"
            r3.<init>(r6, r4)
            android.content.pm.PackageManager r4 = r6.getPackageManager()
            int r4 = r4.getComponentEnabledSetting(r3)
            if (r4 == r1) goto L89
            java.lang.String r4 = "locale"
            if (r0 < r2) goto L60
            F.b<java.lang.ref.WeakReference<k.f>> r0 = p212k.f.f61557g
            r0.getClass()
            F.b$a r2 = new F.b$a
            r2.<init>(r0)
        L2f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L4e
            java.lang.Object r0 = r2.next()
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
            java.lang.Object r0 = r0.get()
            k.f r0 = (p212k.f) r0
            if (r0 == 0) goto L2f
            android.content.Context r0 = r0.f()
            if (r0 == 0) goto L2f
            java.lang.Object r0 = r0.getSystemService(r4)
            goto L4f
        L4e:
            r0 = 0
        L4f:
            if (r0 == 0) goto L65
            android.os.LocaleList r0 = k.f.b.a(r0)
            r2.f r2 = new r2.f
            r2.h r5 = new r2.h
            r5.<init>(r0)
            r2.<init>(r5)
            goto L67
        L60:
            r2.f r2 = p212k.f.f61553c
            if (r2 == 0) goto L65
            goto L67
        L65:
            r2.f r2 = p352r2.f.f74668b
        L67:
            r2.h r0 = r2.f74669a
            android.os.LocaleList r0 = r0.f74671a
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L82
            java.lang.String r0 = p215k2.e.b(r6)
            java.lang.Object r2 = r6.getSystemService(r4)
            if (r2 == 0) goto L82
            android.os.LocaleList r0 = k.f.a.a(r0)
            k.f.b.b(r2, r0)
        L82:
            android.content.pm.PackageManager r6 = r6.getPackageManager()
            r6.setComponentEnabledSetting(r3, r1, r1)
        L89:
            p212k.f.f61556f = r1
            return
        L8c:
            java.lang.Object r6 = r6.f52532b
            com.google.android.exoplayer2.offline.DownloadHelper r6 = (com.google.android.exoplayer2.offline.DownloadHelper) r6
            com.google.android.exoplayer2.offline.DownloadHelper.c(r6)
            return
    }
}
