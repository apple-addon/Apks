package p379s8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f75499a = 0;

    public k() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.io.File a(java.lang.String r4) {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            r1 = 0
            java.io.File r0 = r0.getExternalFilesDir(r1)
            if (r0 == 0) goto L3c
            java.io.File r0 = new java.io.File
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            java.io.File r1 = r3.getExternalFilesDir(r1)
            java.lang.String r1 = r1.getAbsolutePath()
            r2.append(r1)
            java.lang.String r1 = "/"
            r2.append(r1)
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            r0.<init>(r4)
            boolean r4 = r0.isDirectory()
            if (r4 != 0) goto L3b
            r0.mkdirs()
        L3b:
            return r0
        L3c:
            return r1
    }

    public static p398t8.a b(java.lang.String r3) throws java.io.IOException, java.lang.ClassNotFoundException {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "asset_data_"
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            java.io.FileInputStream r3 = r0.openFileInput(r3)
            java.io.ObjectInputStream r0 = new java.io.ObjectInputStream
            r0.<init>(r3)
            java.lang.Object r1 = r0.readObject()     // Catch: java.lang.Throwable -> L2a
            t8.a r1 = (p398t8.a) r1     // Catch: java.lang.Throwable -> L2a
            r3.close()
            r0.close()
            return r1
        L2a:
            r1 = move-exception
            r3.close()
            r0.close()
            throw r1
    }

    public static boolean c(java.io.File r9, java.io.File r10) throws java.io.IOException {
            java.io.FileInputStream r0 = new java.io.FileInputStream
            r0.<init>(r9)
            java.nio.channels.FileChannel r1 = r0.getChannel()
            java.io.FileOutputStream r0 = new java.io.FileOutputStream
            r0.<init>(r10)
            java.nio.channels.FileChannel r6 = r0.getChannel()
            r7 = 0
            r2 = r7
        L15:
            r4 = 8192(0x2000, double:4.0474E-320)
            long r4 = r1.transferTo(r2, r4, r6)     // Catch: java.lang.Throwable -> L36
            int r0 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r0 <= 0) goto L21
            long r2 = r2 + r4
            goto L15
        L21:
            r1.close()
            r6.close()
            long r0 = r10.length()
            int r10 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r10 <= 0) goto L34
            r9.delete()
            r9 = 1
            return r9
        L34:
            r9 = 0
            return r9
        L36:
            r0 = move-exception
            r9 = r0
            r1.close()
            r6.close()
            throw r9
    }

    public static void d(android.content.Context r3, java.io.File r4, java.lang.String r5) {
            r0 = 0
            t8.a r5 = b(r5)     // Catch: java.lang.Exception -> L3f
            if (r5 == 0) goto L47
            r5.f76160a = r3     // Catch: java.lang.Exception -> L3a
            com.apple.android.music.model.Song r3 = new com.apple.android.music.model.Song     // Catch: java.lang.Exception -> L3a
            r3.<init>()     // Catch: java.lang.Exception -> L3a
            r3.setId(r0)     // Catch: java.lang.Exception -> L3a
            r1 = 3
            r3.setPlaybackEndPointType(r1)     // Catch: java.lang.Exception -> L3a
            com.apple.android.music.download.controller.a r1 = com.apple.android.music.download.controller.a.f43025a     // Catch: java.lang.Exception -> L3a
            android.content.Context r1 = r5.f76160a     // Catch: java.lang.Exception -> L3a
            java.io.File r3 = com.apple.android.music.download.a.a(r1, r3)     // Catch: java.lang.Exception -> L3a
            boolean r1 = c(r4, r3)     // Catch: java.lang.Exception -> L33
            if (r1 != 0) goto L24
            goto L46
        L24:
            com.apple.android.music.playback.util.SubscriptionAssetFileProcessor r1 = new com.apple.android.music.playback.util.SubscriptionAssetFileProcessor     // Catch: java.lang.Exception -> L35
            r1.<init>(r3)     // Catch: java.lang.Exception -> L35
            r1.processAsset(r0, r0)     // Catch: java.lang.Exception -> L35
            r3.getAbsolutePath()     // Catch: java.lang.Exception -> L33
            r3.length()     // Catch: java.lang.Exception -> L33
            throw r0     // Catch: java.lang.Exception -> L33
        L33:
            r0 = move-exception
            goto L43
        L35:
            r0 = move-exception
            p080dc.c.c(r0)     // Catch: java.lang.Exception -> L33
            goto L46
        L3a:
            r3 = move-exception
            r2 = r0
            r0 = r3
            r3 = r2
            goto L43
        L3f:
            r3 = move-exception
            r5 = r0
            r0 = r3
            r3 = r5
        L43:
            p080dc.c.c(r0)
        L46:
            r0 = r3
        L47:
            r4.delete()
            if (r0 == 0) goto L4f
            r0.delete()
        L4f:
            if (r5 == 0) goto L62
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            java.lang.String r4 = "asset_data_null"
            r3.deleteFile(r4)
            com.apple.android.music.model.BaseContentItem r3 = new com.apple.android.music.model.BaseContentItem
            r4 = 0
            r3.<init>(r4)
        L62:
            return
    }
}
