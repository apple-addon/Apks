package androidx.profileinstaller;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.profileinstaller.c.a f33034a = null;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.profileinstaller.c.InterfaceC0396c {
        @Override // androidx.profileinstaller.c.InterfaceC0396c
        public final void a(int r1, java.io.Serializable r2) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements androidx.profileinstaller.c.InterfaceC0396c {
        @Override // androidx.profileinstaller.c.InterfaceC0396c
        public final void a(int r1, java.io.Serializable r2) {
                r0 = this;
                r0 = 6
                if (r1 == r0) goto Lb
                r0 = 7
                if (r1 == r0) goto Lb
                r0 = 8
                if (r1 == r0) goto Lb
                return
            Lb:
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                return
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0396c {
        void a(int r1, java.io.Serializable r2);
    }

    static {
            androidx.profileinstaller.c$a r0 = new androidx.profileinstaller.c$a
            r0.<init>()
            androidx.profileinstaller.c.f33034a = r0
            return
    }

    public static void a(android.content.pm.PackageInfo r2, java.io.File r3) {
            java.io.File r0 = new java.io.File
            java.lang.String r1 = "profileinstaller_profileWrittenFor_lastUpdateTime.dat"
            r0.<init>(r3, r1)
            java.io.DataOutputStream r3 = new java.io.DataOutputStream     // Catch: java.io.IOException -> L24
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L24
            r1.<init>(r0)     // Catch: java.io.IOException -> L24
            r3.<init>(r1)     // Catch: java.io.IOException -> L24
            long r0 = r2.lastUpdateTime     // Catch: java.lang.Throwable -> L1a
            r3.writeLong(r0)     // Catch: java.lang.Throwable -> L1a
            r3.close()     // Catch: java.io.IOException -> L24
            return
        L1a:
            r2 = move-exception
            r3.close()     // Catch: java.lang.Throwable -> L1f
            goto L23
        L1f:
            r3 = move-exception
            r2.addSuppressed(r3)     // Catch: java.io.IOException -> L24
        L23:
            throw r2     // Catch: java.io.IOException -> L24
        L24:
            return
    }

    public static void b(android.content.Context r18, java.util.concurrent.Executor r19, androidx.profileinstaller.c.InterfaceC0396c r20, boolean r21) {
            r1 = r18
            r5 = r20
            android.content.Context r0 = r1.getApplicationContext()
            java.lang.String r2 = r0.getPackageName()
            android.content.pm.ApplicationInfo r3 = r0.getApplicationInfo()
            android.content.res.AssetManager r4 = r0.getAssets()
            java.io.File r0 = new java.io.File
            java.lang.String r3 = r3.sourceDir
            r0.<init>(r3)
            java.lang.String r6 = r0.getName()
            android.content.pm.PackageManager r0 = r1.getPackageManager()
            r8 = 7
            r9 = 0
            android.content.pm.PackageInfo r10 = r0.getPackageInfo(r2, r9)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2b3
            java.io.File r11 = r1.getFilesDir()
            r12 = 0
            if (r21 != 0) goto L78
            java.io.File r0 = new java.io.File
            java.lang.String r3 = "profileinstaller_profileWrittenFor_lastUpdateTime.dat"
            r0.<init>(r11, r3)
            boolean r3 = r0.exists()
            if (r3 != 0) goto L3f
        L3d:
            r0 = r9
            goto L6d
        L3f:
            java.io.DataInputStream r3 = new java.io.DataInputStream     // Catch: java.io.IOException -> L3d
            java.io.FileInputStream r7 = new java.io.FileInputStream     // Catch: java.io.IOException -> L3d
            r7.<init>(r0)     // Catch: java.io.IOException -> L3d
            r3.<init>(r7)     // Catch: java.io.IOException -> L3d
            long r14 = r3.readLong()     // Catch: java.lang.Throwable -> L62
            r3.close()     // Catch: java.io.IOException -> L3d
            r16 = r14
            long r13 = r10.lastUpdateTime
            int r0 = (r16 > r13 ? 1 : (r16 == r13 ? 0 : -1))
            if (r0 != 0) goto L5a
            r0 = 1
            goto L5b
        L5a:
            r0 = r9
        L5b:
            if (r0 == 0) goto L6d
            r3 = 2
            r5.a(r3, r12)
            goto L6d
        L62:
            r0 = move-exception
            r7 = r0
            r3.close()     // Catch: java.lang.Throwable -> L68
            goto L6c
        L68:
            r0 = move-exception
            r7.addSuppressed(r0)     // Catch: java.io.IOException -> L3d
        L6c:
            throw r7     // Catch: java.io.IOException -> L3d
        L6d:
            if (r0 != 0) goto L70
            goto L78
        L70:
            r1.getPackageName()
            androidx.profileinstaller.d.c(r1, r9)
            goto L2b2
        L78:
            r1.getPackageName()
            java.io.File r7 = new java.io.File
            java.io.File r0 = new java.io.File
            java.lang.String r3 = "/data/misc/profiles/cur/0"
            r0.<init>(r3, r2)
            java.lang.String r2 = "primary.prof"
            r7.<init>(r0, r2)
            androidx.profileinstaller.b r2 = new androidx.profileinstaller.b
            java.lang.String r0 = "dexopt/baseline.prof"
            r3 = r4
            r4 = r19
            r2.<init>(r3, r4, r5, r6, r7)
            byte[] r4 = r2.f33028c
            if (r4 != 0) goto La4
            int r0 = android.os.Build.VERSION.SDK_INT
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3 = 3
            r2.b(r3, r0)
        La1:
            r7 = 1
            goto L2a7
        La4:
            boolean r6 = r7.exists()
            r13 = 4
            if (r6 == 0) goto Lb7
            boolean r6 = r7.canWrite()
            if (r6 != 0) goto Lb5
            r2.b(r13, r12)
            goto La1
        Lb5:
            r6 = 1
            goto Lc4
        Lb7:
            boolean r6 = r7.createNewFile()     // Catch: java.io.IOException -> Lc1
            if (r6 != 0) goto Lb5
            r2.b(r13, r12)     // Catch: java.io.IOException -> Lc1
            goto La1
        Lc1:
            r7 = 1
            goto L2a4
        Lc4:
            r2.f33031f = r6
            byte[] r6 = p029b5.f.f35088a
            r7 = 6
            java.io.FileInputStream r0 = r2.a(r3, r0)     // Catch: java.io.IOException -> Lcf java.io.FileNotFoundException -> Ld4
            r14 = r0
            goto Ld9
        Lcf:
            r0 = move-exception
            r5.a(r8, r0)
            goto Ld8
        Ld4:
            r0 = move-exception
            r5.a(r7, r0)
        Ld8:
            r14 = r12
        Ld9:
            java.lang.String r15 = "Invalid magic"
            r7 = 8
            if (r14 == 0) goto L129
            byte[] r0 = p029b5.c.b(r13, r14)     // Catch: java.lang.Throwable -> Lfe java.lang.IllegalStateException -> L100 java.io.IOException -> L102
            boolean r0 = java.util.Arrays.equals(r6, r0)     // Catch: java.lang.Throwable -> Lfe java.lang.IllegalStateException -> L100 java.io.IOException -> L102
            if (r0 == 0) goto L104
            byte[] r0 = p029b5.c.b(r13, r14)     // Catch: java.lang.Throwable -> Lfe java.lang.IllegalStateException -> L100 java.io.IOException -> L102
            java.lang.String r9 = r2.f33030e     // Catch: java.lang.Throwable -> Lfe java.lang.IllegalStateException -> L100 java.io.IOException -> L102
            b5.b[] r9 = p029b5.f.g(r14, r0, r9)     // Catch: java.lang.Throwable -> Lfe java.lang.IllegalStateException -> L100 java.io.IOException -> L102
            r14.close()     // Catch: java.io.IOException -> Lf7
            goto L11d
        Lf7:
            r0 = move-exception
            r5.a(r8, r0)
            goto L11d
        Lfc:
            r1 = r0
            goto L120
        Lfe:
            r0 = move-exception
            goto Lfc
        L100:
            r0 = move-exception
            goto L10a
        L102:
            r0 = move-exception
            goto L116
        L104:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lfe java.lang.IllegalStateException -> L100 java.io.IOException -> L102
            r0.<init>(r15)     // Catch: java.lang.Throwable -> Lfe java.lang.IllegalStateException -> L100 java.io.IOException -> L102
            throw r0     // Catch: java.lang.Throwable -> Lfe java.lang.IllegalStateException -> L100 java.io.IOException -> L102
        L10a:
            r5.a(r7, r0)     // Catch: java.lang.Throwable -> Lfe
            r14.close()     // Catch: java.io.IOException -> L111
            goto L11c
        L111:
            r0 = move-exception
            r5.a(r8, r0)
            goto L11c
        L116:
            r5.a(r8, r0)     // Catch: java.lang.Throwable -> Lfe
            r14.close()     // Catch: java.io.IOException -> L111
        L11c:
            r9 = r12
        L11d:
            r2.f33032g = r9
            goto L129
        L120:
            r14.close()     // Catch: java.io.IOException -> L124
            goto L128
        L124:
            r0 = move-exception
            r5.a(r8, r0)
        L128:
            throw r1
        L129:
            b5.b[] r0 = r2.f33032g
            if (r0 == 0) goto L187
            int r9 = android.os.Build.VERSION.SDK_INT
            r14 = 31
            if (r9 < r14) goto L187
            java.lang.String r9 = "dexopt/baseline.profm"
            java.io.FileInputStream r3 = r2.a(r3, r9)     // Catch: java.lang.IllegalStateException -> L156 java.io.IOException -> L158 java.io.FileNotFoundException -> L15a
            if (r3 == 0) goto L16e
            byte[] r9 = p029b5.f.f35089b     // Catch: java.lang.Throwable -> L15c
            byte[] r14 = p029b5.c.b(r13, r3)     // Catch: java.lang.Throwable -> L15c
            boolean r9 = java.util.Arrays.equals(r9, r14)     // Catch: java.lang.Throwable -> L15c
            if (r9 == 0) goto L15f
            byte[] r9 = p029b5.c.b(r13, r3)     // Catch: java.lang.Throwable -> L15c
            b5.b[] r0 = p029b5.f.d(r3, r9, r4, r0)     // Catch: java.lang.Throwable -> L15c
            r2.f33032g = r0     // Catch: java.lang.Throwable -> L15c
            r3.close()     // Catch: java.lang.IllegalStateException -> L156 java.io.IOException -> L158 java.io.FileNotFoundException -> L15a
            r0 = r2
            goto L184
        L156:
            r0 = move-exception
            goto L174
        L158:
            r0 = move-exception
            goto L17a
        L15a:
            r0 = move-exception
            goto L17e
        L15c:
            r0 = move-exception
            r4 = r0
            goto L165
        L15f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L15c
            r0.<init>(r15)     // Catch: java.lang.Throwable -> L15c
            throw r0     // Catch: java.lang.Throwable -> L15c
        L165:
            r3.close()     // Catch: java.lang.Throwable -> L169
            goto L16d
        L169:
            r0 = move-exception
            r4.addSuppressed(r0)     // Catch: java.lang.IllegalStateException -> L156 java.io.IOException -> L158 java.io.FileNotFoundException -> L15a
        L16d:
            throw r4     // Catch: java.lang.IllegalStateException -> L156 java.io.IOException -> L158 java.io.FileNotFoundException -> L15a
        L16e:
            if (r3 == 0) goto L183
            r3.close()     // Catch: java.lang.IllegalStateException -> L156 java.io.IOException -> L158 java.io.FileNotFoundException -> L15a
            goto L183
        L174:
            r2.f33032g = r12
            r5.a(r7, r0)
            goto L183
        L17a:
            r5.a(r8, r0)
            goto L183
        L17e:
            r3 = 9
            r5.a(r3, r0)
        L183:
            r0 = r12
        L184:
            if (r0 == 0) goto L187
            r2 = r0
        L187:
            androidx.profileinstaller.c$c r3 = r2.f33027b
            b5.b[] r0 = r2.f33032g
            java.lang.String r4 = "This device doesn't support aot. Did you call deviceSupportsAotProfile()?"
            if (r0 == 0) goto L1dd
            byte[] r5 = r2.f33028c
            if (r5 != 0) goto L194
            goto L1dd
        L194:
            boolean r9 = r2.f33031f
            if (r9 == 0) goto L1d7
            java.io.ByteArrayOutputStream r9 = new java.io.ByteArrayOutputStream     // Catch: java.lang.IllegalStateException -> L1b3 java.io.IOException -> L1b5
            r9.<init>()     // Catch: java.lang.IllegalStateException -> L1b3 java.io.IOException -> L1b5
            r9.write(r6)     // Catch: java.lang.Throwable -> L1b7
            r9.write(r5)     // Catch: java.lang.Throwable -> L1b7
            boolean r0 = p029b5.f.i(r9, r5, r0)     // Catch: java.lang.Throwable -> L1b7
            if (r0 != 0) goto L1ba
            r0 = 5
            r3.a(r0, r12)     // Catch: java.lang.Throwable -> L1b7
            r2.f33032g = r12     // Catch: java.lang.Throwable -> L1b7
            r9.close()     // Catch: java.lang.IllegalStateException -> L1b3 java.io.IOException -> L1b5
            goto L1dd
        L1b3:
            r0 = move-exception
            goto L1cd
        L1b5:
            r0 = move-exception
            goto L1d1
        L1b7:
            r0 = move-exception
            r5 = r0
            goto L1c4
        L1ba:
            byte[] r0 = r9.toByteArray()     // Catch: java.lang.Throwable -> L1b7
            r2.f33033h = r0     // Catch: java.lang.Throwable -> L1b7
            r9.close()     // Catch: java.lang.IllegalStateException -> L1b3 java.io.IOException -> L1b5
            goto L1d4
        L1c4:
            r9.close()     // Catch: java.lang.Throwable -> L1c8
            goto L1cc
        L1c8:
            r0 = move-exception
            r5.addSuppressed(r0)     // Catch: java.lang.IllegalStateException -> L1b3 java.io.IOException -> L1b5
        L1cc:
            throw r5     // Catch: java.lang.IllegalStateException -> L1b3 java.io.IOException -> L1b5
        L1cd:
            r3.a(r7, r0)
            goto L1d4
        L1d1:
            r3.a(r8, r0)
        L1d4:
            r2.f33032g = r12
            goto L1dd
        L1d7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r4)
            throw r0
        L1dd:
            byte[] r0 = r2.f33033h
            if (r0 != 0) goto L1e5
            r6 = 0
            r7 = 1
            goto L292
        L1e5:
            boolean r3 = r2.f33031f
            if (r3 == 0) goto L29e
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L22b java.io.IOException -> L27f java.io.FileNotFoundException -> L282
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L22b java.io.IOException -> L27f java.io.FileNotFoundException -> L282
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L273
            java.io.File r0 = r2.f33029d     // Catch: java.lang.Throwable -> L273
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L273
            java.nio.channels.FileChannel r5 = r4.getChannel()     // Catch: java.lang.Throwable -> L267
            java.nio.channels.FileLock r6 = r5.tryLock()     // Catch: java.lang.Throwable -> L259
            if (r6 == 0) goto L241
            boolean r0 = r6.isValid()     // Catch: java.lang.Throwable -> L243
            if (r0 == 0) goto L241
            r0 = 512(0x200, float:7.17E-43)
            byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> L243
        L209:
            int r7 = r3.read(r0)     // Catch: java.lang.Throwable -> L243
            if (r7 <= 0) goto L214
            r9 = 0
            r4.write(r0, r9, r7)     // Catch: java.lang.Throwable -> L243
            goto L209
        L214:
            r7 = 1
            r2.b(r7, r12)     // Catch: java.lang.Throwable -> L23e
            r6.close()     // Catch: java.lang.Throwable -> L23b
            r5.close()     // Catch: java.lang.Throwable -> L238
            r4.close()     // Catch: java.lang.Throwable -> L235
            r3.close()     // Catch: java.lang.Throwable -> L22b java.io.IOException -> L22e java.io.FileNotFoundException -> L231
            r2.f33033h = r12
            r2.f33032g = r12
            r6 = r7
            goto L292
        L22b:
            r0 = move-exception
            goto L299
        L22e:
            r0 = move-exception
            goto L285
        L231:
            r0 = move-exception
        L232:
            r3 = 6
            goto L28d
        L235:
            r0 = move-exception
        L236:
            r4 = r0
            goto L276
        L238:
            r0 = move-exception
        L239:
            r5 = r0
            goto L26a
        L23b:
            r0 = move-exception
        L23c:
            r6 = r0
            goto L25c
        L23e:
            r0 = move-exception
        L23f:
            r9 = r0
            goto L24e
        L241:
            r7 = 1
            goto L246
        L243:
            r0 = move-exception
            r7 = 1
            goto L23f
        L246:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L23e
            java.lang.String r9 = "Unable to acquire a lock on the underlying file channel."
            r0.<init>(r9)     // Catch: java.lang.Throwable -> L23e
            throw r0     // Catch: java.lang.Throwable -> L23e
        L24e:
            if (r6 == 0) goto L258
            r6.close()     // Catch: java.lang.Throwable -> L254
            goto L258
        L254:
            r0 = move-exception
            r9.addSuppressed(r0)     // Catch: java.lang.Throwable -> L23b
        L258:
            throw r9     // Catch: java.lang.Throwable -> L23b
        L259:
            r0 = move-exception
            r7 = 1
            goto L23c
        L25c:
            if (r5 == 0) goto L266
            r5.close()     // Catch: java.lang.Throwable -> L262
            goto L266
        L262:
            r0 = move-exception
            r6.addSuppressed(r0)     // Catch: java.lang.Throwable -> L238
        L266:
            throw r6     // Catch: java.lang.Throwable -> L238
        L267:
            r0 = move-exception
            r7 = 1
            goto L239
        L26a:
            r4.close()     // Catch: java.lang.Throwable -> L26e
            goto L272
        L26e:
            r0 = move-exception
            r5.addSuppressed(r0)     // Catch: java.lang.Throwable -> L235
        L272:
            throw r5     // Catch: java.lang.Throwable -> L235
        L273:
            r0 = move-exception
            r7 = 1
            goto L236
        L276:
            r3.close()     // Catch: java.lang.Throwable -> L27a
            goto L27e
        L27a:
            r0 = move-exception
            r4.addSuppressed(r0)     // Catch: java.lang.Throwable -> L22b java.io.IOException -> L22e java.io.FileNotFoundException -> L231
        L27e:
            throw r4     // Catch: java.lang.Throwable -> L22b java.io.IOException -> L22e java.io.FileNotFoundException -> L231
        L27f:
            r0 = move-exception
            r7 = 1
            goto L285
        L282:
            r0 = move-exception
            r7 = 1
            goto L232
        L285:
            r2.b(r8, r0)     // Catch: java.lang.Throwable -> L22b
        L288:
            r2.f33033h = r12
            r2.f33032g = r12
            goto L291
        L28d:
            r2.b(r3, r0)     // Catch: java.lang.Throwable -> L22b
            goto L288
        L291:
            r6 = 0
        L292:
            if (r6 == 0) goto L297
            a(r10, r11)
        L297:
            r9 = r6
            goto L2a8
        L299:
            r2.f33033h = r12
            r2.f33032g = r12
            throw r0
        L29e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r4)
            throw r0
        L2a4:
            r2.b(r13, r12)
        L2a7:
            r9 = 0
        L2a8:
            if (r9 == 0) goto L2ae
            if (r21 == 0) goto L2ae
            r9 = r7
            goto L2af
        L2ae:
            r9 = 0
        L2af:
            androidx.profileinstaller.d.c(r1, r9)
        L2b2:
            return
        L2b3:
            r0 = move-exception
            r5.a(r8, r0)
            r9 = 0
            androidx.profileinstaller.d.c(r1, r9)
            return
    }
}
