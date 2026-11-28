package I8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Dh.e, C3.C1004w.a, Od.m.a, n4.g.a, v5.p.e {
    public static java.lang.String a(java.lang.StringBuilder r0, boolean r1, char r2) {
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // Dh.e
    public void accept(java.lang.Object r4) {
            r3 = this;
            com.apple.android.medialibrary.results.l r4 = (com.apple.android.medialibrary.results.l) r4
            java.lang.String r3 = "it"
            kotlin.jvm.internal.l.g(r4, r3)
            I8.c r3 = I8.b.a.a(r4)
            java.util.List<com.apple.android.music.model.BasePlaybackItem> r4 = r3.f7384f
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L4f
            com.google.firebase.crashlytics.FirebaseCrashlytics r4 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            com.apple.android.music.download.v3.repair.AssetSanitizerException r0 = new com.apple.android.music.download.v3.repair.AssetSanitizerException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "AuditTool totalDownloadedItems: "
            r1.<init>(r2)
            int r2 = r3.f7379a
            r1.append(r2)
            java.lang.String r2 = " numOfMissingAssets: "
            r1.append(r2)
            int r2 = r3.f7380b
            r1.append(r2)
            java.lang.String r2 = " numOfCorruptAssets: "
            r1.append(r2)
            int r2 = r3.f7381c
            r1.append(r2)
            java.lang.String r2 = " numOfInvalidAssetSize "
            r1.append(r2)
            int r3 = r3.f7383e
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            r4.recordException(r0)
        L4f:
            return
    }

    @Override // Od.m.a
    public java.lang.Object apply(java.lang.Object r4) {
            r3 = this;
            android.database.Cursor r4 = (android.database.Cursor) r4
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L7:
            boolean r0 = r4.moveToNext()
            if (r0 == 0) goto L3c
            Hd.l$a r0 = Hd.u.a()
            r1 = 1
            java.lang.String r1 = r4.getString(r1)
            r0.b(r1)
            r1 = 2
            int r1 = r4.getInt(r1)
            Ed.e r1 = Rd.a.b(r1)
            r0.f6278c = r1
            r1 = 3
            java.lang.String r1 = r4.getString(r1)
            if (r1 != 0) goto L2d
            r1 = 0
            goto L32
        L2d:
            r2 = 0
            byte[] r1 = android.util.Base64.decode(r1, r2)
        L32:
            r0.f6277b = r1
            Hd.l r0 = r0.a()
            r3.add(r0)
            goto L7
        L3c:
            return r3
    }

    @Override // v5.p.e
    public void e(v5.p.d r1, p433v5.p r2) {
            r0 = this;
            r1.g(r2)
            return
    }

    @Override // n4.g.a
    public boolean evaluate(int r3, int r4, int r5, int r6, int r7) {
            r2 = this;
            r2 = 67
            r0 = 2
            r1 = 77
            if (r4 != r2) goto L11
            r2 = 79
            if (r5 != r2) goto L11
            if (r6 != r1) goto L11
            if (r7 == r1) goto L1f
            if (r3 == r0) goto L1f
        L11:
            if (r4 != r1) goto L21
            r2 = 76
            if (r5 != r2) goto L21
            if (r6 != r2) goto L21
            r2 = 84
            if (r7 == r2) goto L1f
            if (r3 != r0) goto L21
        L1f:
            r2 = 1
            return r2
        L21:
            r2 = 0
            return r2
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
