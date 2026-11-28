package com.apple.android.music.settings.services;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class MediaTransferService extends android.app.IntentService {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static com.apple.android.music.download.g f49219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static com.apple.android.music.settings.services.MediaTransferService.b f49220f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f49221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p248lh.b f49222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F.C1094b f49223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f49224d;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.apple.android.music.download.g f49225a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings.services.MediaTransferService f49226b;

        public a(com.apple.android.music.settings.services.MediaTransferService r1, com.apple.android.music.download.g r2, com.apple.android.music.download.g r3) {
                r0 = this;
                r0.<init>()
                r0.f49226b = r1
                r0.f49225a = r3
                return
        }

        public static void b(java.io.File r3, java.io.File r4) throws java.io.IOException {
                r0 = 0
                java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L2d java.io.FileNotFoundException -> L30
                r1.<init>(r3)     // Catch: java.lang.Throwable -> L2d java.io.FileNotFoundException -> L30
                java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L2a
                r3.<init>(r4)     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L2a
                r4 = 1048576(0x100000, float:1.469368E-39)
                byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L1a java.io.FileNotFoundException -> L1d
            Lf:
                int r0 = r1.read(r4)     // Catch: java.lang.Throwable -> L1a java.io.FileNotFoundException -> L1d
                if (r0 <= 0) goto L20
                r2 = 0
                r3.write(r4, r2, r0)     // Catch: java.lang.Throwable -> L1a java.io.FileNotFoundException -> L1d
                goto Lf
            L1a:
                r4 = move-exception
            L1b:
                r0 = r1
                goto L3f
            L1d:
                r4 = move-exception
            L1e:
                r0 = r1
                goto L32
            L20:
                r1.close()
                r3.close()
                return
            L27:
                r4 = move-exception
                r3 = r0
                goto L1b
            L2a:
                r4 = move-exception
                r3 = r0
                goto L1e
            L2d:
                r4 = move-exception
                r3 = r0
                goto L3f
            L30:
                r4 = move-exception
                r3 = r0
            L32:
                com.apple.android.music.download.g r1 = com.apple.android.music.settings.services.MediaTransferService.f49219e     // Catch: java.lang.Throwable -> L3e
                r4.getMessage()     // Catch: java.lang.Throwable -> L3e
                r0.close()
                r3.close()
                return
            L3e:
                r4 = move-exception
            L3f:
                r0.close()
                r3.close()
                throw r4
        }

        public final boolean a(java.io.File r22, java.io.File r23, java.util.concurrent.atomic.AtomicLong r24, java.util.concurrent.atomic.AtomicInteger r25) {
                r21 = this;
                r1 = r21
                r2 = r23
                java.io.File[] r3 = r22.listFiles()
                r4 = 1
                if (r3 == 0) goto L12b
                int r0 = r3.length
                if (r0 != 0) goto L10
                goto L12b
            L10:
                com.apple.android.music.download.g r0 = com.apple.android.music.settings.services.MediaTransferService.f49219e
                com.apple.android.music.settings.services.MediaTransferService r5 = r1.f49226b
                int r6 = r3.length
                r7 = 0
                r8 = r7
            L17:
                if (r8 >= r6) goto L12b
                r9 = r3[r8]
                boolean r0 = java.lang.Thread.interrupted()
                if (r0 == 0) goto L2e
                lh.b r0 = r5.f49222b
                com.apple.android.music.settings.events.MediaTransferStatusEvent r1 = new com.apple.android.music.settings.events.MediaTransferStatusEvent
                com.apple.android.music.settings.events.MediaTransferStatusEvent$a r2 = com.apple.android.music.settings.events.MediaTransferStatusEvent.a.CANCELLED
                r1.<init>(r4, r2)
                r0.f(r1)
                return r7
            L2e:
                java.io.File r0 = new java.io.File     // Catch: java.io.IOException -> L64 java.nio.channels.ClosedByInterruptException -> L68 java.io.FileNotFoundException -> L6a
                java.lang.String r10 = r9.getName()     // Catch: java.io.IOException -> L64 java.nio.channels.ClosedByInterruptException -> L68 java.io.FileNotFoundException -> L6a
                r0.<init>(r2, r10)     // Catch: java.io.IOException -> L64 java.nio.channels.ClosedByInterruptException -> L68 java.io.FileNotFoundException -> L6a
                boolean r10 = r9.isDirectory()     // Catch: java.io.IOException -> L64 java.nio.channels.ClosedByInterruptException -> L68 java.io.FileNotFoundException -> L6a
                if (r10 != 0) goto Lbd
                boolean r10 = r0.createNewFile()     // Catch: java.io.IOException -> L64 java.nio.channels.ClosedByInterruptException -> L68 java.io.FileNotFoundException -> L6a
                if (r10 == 0) goto Lbd
                java.io.FileInputStream r10 = new java.io.FileInputStream     // Catch: java.io.IOException -> L64 java.nio.channels.ClosedByInterruptException -> L68 java.io.FileNotFoundException -> L6a
                r10.<init>(r9)     // Catch: java.io.IOException -> L64 java.nio.channels.ClosedByInterruptException -> L68 java.io.FileNotFoundException -> L6a
                java.nio.channels.FileChannel r11 = r10.getChannel()     // Catch: java.io.IOException -> L64 java.nio.channels.ClosedByInterruptException -> L68 java.io.FileNotFoundException -> L6a
                java.io.FileOutputStream r10 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L64 java.nio.channels.ClosedByInterruptException -> L68 java.io.FileNotFoundException -> L6a
                r10.<init>(r0)     // Catch: java.io.IOException -> L64 java.nio.channels.ClosedByInterruptException -> L68 java.io.FileNotFoundException -> L6a
                java.nio.channels.FileChannel r16 = r10.getChannel()     // Catch: java.io.IOException -> L64 java.nio.channels.ClosedByInterruptException -> L68 java.io.FileNotFoundException -> L6a
                long r12 = r11.size()     // Catch: java.io.IOException -> L64 java.nio.channels.ClosedByInterruptException -> L68 java.io.FileNotFoundException -> L6a
                r14 = 102400000(0x61a8000, double:5.0592322E-316)
                int r10 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
                if (r10 < 0) goto L6f
                b(r9, r0)     // Catch: java.io.IOException -> L64 java.nio.channels.ClosedByInterruptException -> L68 java.io.FileNotFoundException -> L6a
                goto L78
            L64:
                r0 = move-exception
                r12 = r24
                goto Lc0
            L68:
                r0 = move-exception
                goto Lcf
            L6a:
                r0 = move-exception
                r12 = r24
                goto Le1
            L6f:
                long r14 = r11.size()     // Catch: java.io.IOException -> L64 java.nio.channels.ClosedByInterruptException -> L68 java.io.FileNotFoundException -> L6a
                r12 = 0
                r11.transferTo(r12, r14, r16)     // Catch: java.io.IOException -> L64 java.nio.channels.ClosedByInterruptException -> L68 java.io.FileNotFoundException -> L6a
            L78:
                long r10 = r24.get()     // Catch: java.io.IOException -> L64 java.nio.channels.ClosedByInterruptException -> L68 java.io.FileNotFoundException -> L6a
                long r12 = r0.length()     // Catch: java.io.IOException -> L64 java.nio.channels.ClosedByInterruptException -> L68 java.io.FileNotFoundException -> L6a
                long r10 = r10 + r12
                r12 = r24
                r12.set(r10)     // Catch: java.nio.channels.ClosedByInterruptException -> L68 java.io.IOException -> Lb9 java.io.FileNotFoundException -> Lbb
                java.lang.String r10 = "download.nfo"
                java.lang.String r0 = r0.getName()     // Catch: java.nio.channels.ClosedByInterruptException -> L68 java.io.IOException -> Lb9 java.io.FileNotFoundException -> Lbb
                boolean r0 = r10.equals(r0)     // Catch: java.nio.channels.ClosedByInterruptException -> L68 java.io.IOException -> Lb9 java.io.FileNotFoundException -> Lbb
                if (r0 == 0) goto Lef
                com.apple.android.music.playback.util.HlsDownloadInfo$Companion r0 = com.apple.android.music.playback.util.HlsDownloadInfo.Companion     // Catch: java.nio.channels.ClosedByInterruptException -> L68 java.io.IOException -> Lb9 java.io.FileNotFoundException -> Lbb
                com.apple.android.music.playback.util.HlsDownloadInfo r10 = r0.deserializing(r2)     // Catch: java.nio.channels.ClosedByInterruptException -> L68 java.io.IOException -> Lb9 java.io.FileNotFoundException -> Lbb
                com.apple.android.music.playback.util.HlsDownloadInfo r13 = new com.apple.android.music.playback.util.HlsDownloadInfo     // Catch: java.nio.channels.ClosedByInterruptException -> L68 java.io.IOException -> Lb9 java.io.FileNotFoundException -> Lbb
                java.lang.String r14 = r2.getPath()     // Catch: java.nio.channels.ClosedByInterruptException -> L68 java.io.IOException -> Lb9 java.io.FileNotFoundException -> Lbb
                java.lang.String r15 = r10.getMasterManifest()     // Catch: java.nio.channels.ClosedByInterruptException -> L68 java.io.IOException -> Lb9 java.io.FileNotFoundException -> Lbb
                java.lang.String r16 = r10.getPlaylistManifest()     // Catch: java.nio.channels.ClosedByInterruptException -> L68 java.io.IOException -> Lb9 java.io.FileNotFoundException -> Lbb
                java.lang.String r17 = r10.getAssetFilename()     // Catch: java.nio.channels.ClosedByInterruptException -> L68 java.io.IOException -> Lb9 java.io.FileNotFoundException -> Lbb
                int r18 = r10.getVariantIndex()     // Catch: java.nio.channels.ClosedByInterruptException -> L68 java.io.IOException -> Lb9 java.io.FileNotFoundException -> Lbb
                long r19 = r10.getAssetSize()     // Catch: java.nio.channels.ClosedByInterruptException -> L68 java.io.IOException -> Lb9 java.io.FileNotFoundException -> Lbb
                r13.<init>(r14, r15, r16, r17, r18, r19)     // Catch: java.nio.channels.ClosedByInterruptException -> L68 java.io.IOException -> Lb9 java.io.FileNotFoundException -> Lbb
                r0.serializing(r2, r13)     // Catch: java.nio.channels.ClosedByInterruptException -> L68 java.io.IOException -> Lb9 java.io.FileNotFoundException -> Lbb
                goto Lef
            Lb9:
                r0 = move-exception
                goto Lc0
            Lbb:
                r0 = move-exception
                goto Le1
            Lbd:
                r12 = r24
                goto Lef
            Lc0:
                com.apple.android.music.download.g r10 = com.apple.android.music.settings.services.MediaTransferService.f49219e
                r0.toString()
                F.b r0 = r5.f49223c
                java.lang.String r10 = r9.getName()
                r0.add(r10)
                goto Lef
            Lcf:
                com.apple.android.music.download.g r1 = com.apple.android.music.settings.services.MediaTransferService.f49219e
                r0.toString()
                lh.b r0 = r5.f49222b
                com.apple.android.music.settings.events.MediaTransferStatusEvent r1 = new com.apple.android.music.settings.events.MediaTransferStatusEvent
                com.apple.android.music.settings.events.MediaTransferStatusEvent$a r2 = com.apple.android.music.settings.events.MediaTransferStatusEvent.a.CANCELLED
                r1.<init>(r7, r2)
                r0.f(r1)
                return r7
            Le1:
                com.apple.android.music.download.g r10 = com.apple.android.music.settings.services.MediaTransferService.f49219e
                r0.toString()
                F.b r0 = r5.f49223c
                java.lang.String r10 = r9.getName()
                r0.add(r10)
            Lef:
                java.lang.String r0 = r9.getName()
                java.lang.String r10 = ".mp4"
                boolean r0 = r0.endsWith(r10)
                if (r0 != 0) goto L107
                java.lang.String r0 = r9.getName()
                java.lang.String r10 = ".m4p"
                boolean r0 = r0.endsWith(r10)
                if (r0 == 0) goto L128
            L107:
                lh.b r0 = r5.f49222b
                com.apple.android.music.settings.events.MediaTransferProgressEvent r10 = new com.apple.android.music.settings.events.MediaTransferProgressEvent
                r12.get()
                r9.getName()
                int r9 = r25.get()
                int r11 = r5.f49224d
                r10.<init>()
                r10.f49120a = r9
                r10.f49122c = r11
                com.apple.android.music.download.g r9 = r1.f49225a
                r10.f49121b = r9
                r0.f(r10)
                r25.incrementAndGet()
            L128:
                int r8 = r8 + r4
                goto L17
            L12b:
                return r4
        }

        @Override // java.lang.Runnable
        public final void run() {
                r17 = this;
                r1 = r17
                r2 = 1
                com.apple.android.music.settings.services.MediaTransferService r3 = r1.f49226b
                r0 = 10
                android.os.Process.setThreadPriority(r0)
                r4 = 0
                com.apple.android.music.download.g r0 = com.apple.android.music.download.g.SDCARD     // Catch: java.io.IOException -> L31b
                com.apple.android.music.download.g r5 = com.apple.android.music.settings.services.MediaTransferService.f49219e     // Catch: java.io.IOException -> L31b
                s8.j$a r5 = p379s8.j.e()     // Catch: java.io.IOException -> L31b
                com.apple.android.music.download.g r6 = com.apple.android.music.download.g.APPSPACE     // Catch: java.io.IOException -> L31b
                if (r6 != r0) goto L1c
                s8.j$a r7 = p379s8.j.e()     // Catch: java.io.IOException -> L31b
                goto L2c
            L1c:
                android.content.Context r7 = r3.getApplicationContext()     // Catch: java.io.IOException -> L31b
                java.io.File r8 = new java.io.File     // Catch: java.io.IOException -> L31b
                java.io.File r7 = r7.getNoBackupFilesDir()     // Catch: java.io.IOException -> L31b
                java.lang.String r9 = "assets"
                r8.<init>(r7, r9)     // Catch: java.io.IOException -> L31b
                r7 = r8
            L2c:
                if (r5 != 0) goto L3b
                lh.b r0 = r3.f49222b
                com.apple.android.music.settings.events.MediaTransferStatusEvent r1 = new com.apple.android.music.settings.events.MediaTransferStatusEvent
                com.apple.android.music.settings.events.MediaTransferStatusEvent$a r2 = com.apple.android.music.settings.events.MediaTransferStatusEvent.a.FAIL_FILE_NOT_FOUND
                r1.<init>(r4, r2)
                r0.f(r1)
                return
            L3b:
                if (r7 != 0) goto L4a
                lh.b r0 = r3.f49222b
                com.apple.android.music.settings.events.MediaTransferStatusEvent r1 = new com.apple.android.music.settings.events.MediaTransferStatusEvent
                com.apple.android.music.settings.events.MediaTransferStatusEvent$a r2 = com.apple.android.music.settings.events.MediaTransferStatusEvent.a.FAIL_FILE_NOT_FOUND
                r1.<init>(r4, r2)
                r0.f(r1)
                return
            L4a:
                boolean r8 = r5.exists()
                if (r8 != 0) goto L5d
                lh.b r0 = r3.f49222b
                com.apple.android.music.settings.events.MediaTransferStatusEvent r1 = new com.apple.android.music.settings.events.MediaTransferStatusEvent
                com.apple.android.music.settings.events.MediaTransferStatusEvent$a r2 = com.apple.android.music.settings.events.MediaTransferStatusEvent.a.FAIL_IOEXCEPTION
                r1.<init>(r4, r2)
                r0.f(r1)
                return
            L5d:
                android.content.Context r8 = r3.getApplicationContext()
                java.io.File r8 = com.apple.android.music.download.a.b(r8)
                if (r8 == 0) goto L30e
                boolean r9 = r8.exists()
                if (r9 != 0) goto L6f
                goto L30e
            L6f:
                com.apple.android.music.download.g r9 = r1.f49225a
                if (r9 != r0) goto L74
                goto L77
            L74:
                if (r9 != r6) goto L301
                r5 = r7
            L77:
                com.apple.android.music.settings.services.MediaTransferService$b r0 = com.apple.android.music.settings.services.MediaTransferService.b.ONGOING
                com.apple.android.music.settings.services.MediaTransferService$b r6 = com.apple.android.music.settings.services.MediaTransferService.b.PAUSED
                java.lang.String r7 = "Illegal progress state for media transfer - ProgressState.PAUSED "
                if (r0 == r6) goto L2fb
                com.apple.android.music.settings.services.MediaTransferService.f49220f = r0
                r6 = 0
                java.util.ArrayList r0 = com.apple.android.music.settings.services.MediaTransferService.b(r8)     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                java.util.Iterator r0 = r0.iterator()     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
            L8a:
                boolean r10 = r0.hasNext()     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                if (r10 == 0) goto L117
                java.lang.Object r10 = r0.next()     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                java.io.File r10 = (java.io.File) r10     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                boolean r11 = r8.exists()     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                if (r11 == 0) goto Lae
                java.lang.String r11 = r10.getName()     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                java.lang.String r12 = "sinf1"
                java.lang.String r13 = "sinf2"
                java.lang.String r11 = r11.replace(r12, r13)     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                java.io.File r12 = new java.io.File     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                r12.<init>(r8, r11)     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                goto Laf
            Lae:
                r12 = r6
            Laf:
                java.io.FileInputStream r11 = new java.io.FileInputStream     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                r11.<init>(r10)     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                long r13 = r10.length()     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                int r13 = (int) r13     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                byte[] r13 = new byte[r13]     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                r11.read(r13)     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                r11.close()     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                java.io.FileInputStream r11 = new java.io.FileInputStream     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                r11.<init>(r12)     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                long r14 = r12.length()     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                int r14 = (int) r14     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                byte[] r14 = new byte[r14]     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                r11.read(r14)     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                r11.close()     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                boolean r11 = r8.exists()     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                if (r11 == 0) goto Leb
                java.lang.String r11 = r10.getName()     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                java.lang.String r15 = ".sinf1"
                java.lang.String[] r11 = r11.split(r15)     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                r11 = r11[r4]     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                java.io.File r15 = new java.io.File     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                r15.<init>(r8, r11)     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                goto Lec
            Leb:
                r15 = r6
            Lec:
                com.apple.android.music.playback.util.SubscriptionAssetFileProcessor r11 = new com.apple.android.music.playback.util.SubscriptionAssetFileProcessor     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                r11.<init>(r15)     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                java.lang.Integer r15 = java.lang.Integer.valueOf(r2)     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                java.util.Map r13 = java.util.Collections.singletonMap(r15, r13)     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                java.lang.Integer r15 = java.lang.Integer.valueOf(r2)     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                java.util.Map r14 = java.util.Collections.singletonMap(r15, r14)     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                r11.processAsset(r13, r14)     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                r10.delete()     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                r12.delete()     // Catch: java.io.IOException -> L10c java.io.FileNotFoundException -> L10e
                goto L8a
            L10c:
                r0 = move-exception
                goto L110
            L10e:
                r0 = move-exception
                goto L114
            L110:
                r0.printStackTrace()
                goto L117
            L114:
                r0.printStackTrace()
            L117:
                long r10 = com.apple.android.music.settings.services.MediaTransferService.a(r8)
                r3.f49221a = r10
                boolean r0 = r5.exists()
                if (r0 != 0) goto L129
                boolean r0 = r5.mkdir()
                r10 = r0
                goto L12a
            L129:
                r10 = r2
            L12a:
                boolean r0 = r5.exists()
                if (r0 == 0) goto L147
                java.io.File r0 = new java.io.File
                java.lang.String r11 = ".nomedia"
                r0.<init>(r5, r11)
                boolean r11 = r0.exists()
                if (r11 != 0) goto L147
                r0.createNewFile()     // Catch: java.io.IOException -> L141
                goto L147
            L141:
                r0 = move-exception
                com.apple.android.music.download.g r11 = com.apple.android.music.settings.services.MediaTransferService.f49219e
                r0.toString()
            L147:
                if (r10 != 0) goto L14b
                com.apple.android.music.download.g r0 = com.apple.android.music.settings.services.MediaTransferService.f49219e
            L14b:
                android.os.StatFs r0 = new android.os.StatFs
                java.lang.String r10 = r5.getAbsolutePath()
                r0.<init>(r10)
                long r10 = r0.getAvailableBytes()
                long r12 = r3.f49221a
                int r0 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
                if (r0 <= 0) goto L171
                com.apple.android.music.download.g r0 = com.apple.android.music.settings.services.MediaTransferService.f49219e
                com.apple.android.music.settings.events.MediaTransferStatusEvent r0 = new com.apple.android.music.settings.events.MediaTransferStatusEvent
                com.apple.android.music.settings.events.MediaTransferStatusEvent$a r1 = com.apple.android.music.settings.events.MediaTransferStatusEvent.a.FAIL_NO_SPACE
                r0.<init>(r4, r1)
                lh.b r1 = r3.f49222b
                r1.f(r0)
            L16c:
                r16 = r2
            L16e:
                r11 = r4
                goto L203
            L171:
                int r0 = p379s8.j.f(r8)
                r3.f49224d = r0
                java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
                r0.<init>(r2)
                java.util.concurrent.atomic.AtomicLong r10 = new java.util.concurrent.atomic.AtomicLong
                r10.<init>()
                boolean r11 = r1.a(r8, r5, r10, r0)
                if (r11 == 0) goto L201
                java.io.File r11 = new java.io.File
                java.lang.String r12 = "HLS"
                java.lang.String r13 = r12.toLowerCase()
                r11.<init>(r8, r13)
                boolean r8 = r11.exists()
                if (r8 != 0) goto L19d
                r11 = r2
                r16 = r11
                goto L203
            L19d:
                java.io.File[] r8 = r11.listFiles()
                if (r8 == 0) goto L1a6
                int r11 = r8.length
                if (r11 != 0) goto L1a9
            L1a6:
                r16 = r2
                goto L1fe
            L1a9:
                java.io.File r11 = new java.io.File
                java.lang.String r12 = r12.toLowerCase()
                r11.<init>(r5, r12)
                boolean r12 = r11.exists()
                if (r12 != 0) goto L1bf
                boolean r12 = r11.mkdir()
                if (r12 != 0) goto L1c6
            L1be:
                goto L16c
            L1bf:
                boolean r12 = r11.isDirectory()
                if (r12 != 0) goto L1c6
                goto L1be
            L1c6:
                int r12 = r8.length
                r14 = r2
                r13 = r4
            L1c9:
                if (r13 >= r12) goto L1fb
                r15 = r8[r13]
                boolean r16 = r15.isDirectory()
                if (r16 != 0) goto L1d6
                r16 = r2
                goto L1f6
            L1d6:
                java.io.File r14 = new java.io.File
                r16 = r2
                java.lang.String r2 = r15.getName()
                r14.<init>(r11, r2)
                boolean r2 = r14.exists()
                if (r2 != 0) goto L1ee
                boolean r2 = r14.mkdir()
                if (r2 != 0) goto L1ee
                goto L16e
            L1ee:
                boolean r14 = r1.a(r15, r14, r10, r0)
                if (r14 != 0) goto L1f6
            L1f4:
                r11 = r14
                goto L203
            L1f6:
                int r13 = r13 + 1
                r2 = r16
                goto L1c9
            L1fb:
                r16 = r2
                goto L1f4
            L1fe:
                r11 = r16
                goto L203
            L201:
                r16 = r2
            L203:
                com.apple.android.music.settings.services.MediaTransferService$b r0 = com.apple.android.music.settings.services.MediaTransferService.b.COMPLETE
                com.apple.android.music.settings.services.MediaTransferService$b r1 = com.apple.android.music.settings.services.MediaTransferService.b.PAUSED
                if (r0 == r1) goto L2f5
                com.apple.android.music.settings.services.MediaTransferService.f49220f = r0
                if (r11 == 0) goto L2f4
                android.content.Context r0 = r3.getApplicationContext()
                java.io.File r1 = com.apple.android.music.download.a.b(r0)
                if (r1 == 0) goto L24c
                boolean r0 = r1.exists()     // Catch: java.io.IOException -> L243
                if (r0 == 0) goto L24c
                r1.getAbsolutePath()     // Catch: java.io.IOException -> L243
                java.io.File r0 = new java.io.File     // Catch: java.io.IOException -> L243
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L243
                r2.<init>()     // Catch: java.io.IOException -> L243
                java.lang.String r7 = r1.getAbsolutePath()     // Catch: java.io.IOException -> L243
                r2.append(r7)     // Catch: java.io.IOException -> L243
                long r7 = java.lang.System.currentTimeMillis()     // Catch: java.io.IOException -> L243
                r2.append(r7)     // Catch: java.io.IOException -> L243
                java.lang.String r2 = r2.toString()     // Catch: java.io.IOException -> L243
                r0.<init>(r2)     // Catch: java.io.IOException -> L243
                r1.renameTo(r0)     // Catch: java.io.IOException -> L243
                p379s8.j.c(r0)     // Catch: java.io.IOException -> L243
                goto L24c
            L243:
                r0 = move-exception
                com.apple.android.music.download.g r2 = com.apple.android.music.settings.services.MediaTransferService.f49219e
                r1.getAbsolutePath()
                r0.toString()
            L24c:
                com.apple.android.music.download.g r0 = com.apple.android.music.download.g.APPSPACE
                if (r9 != r0) goto L253
                Ma.b$b r0 = Ma.b.EnumC0117b.DOWNLOAD_LOCATION_INTERNAL_STORAGE
                goto L255
            L253:
                Ma.b$b r0 = Ma.b.EnumC0117b.DOWNLOAD_LOCATION_SD_CARD
            L255:
                java.lang.String r1 = r0.toString()
                java.lang.String r2 = "location"
                kotlin.jvm.internal.l.g(r1, r2)
                java.lang.String r2 = "storageLocation"
                kotlin.jvm.internal.l.g(r9, r2)
                Xj.c r2 = Nj.Y.f13596a
                Xj.b r2 = Xj.b.f26480b
                ja.F r7 = new ja.F
                r7.<init>(r1, r9, r6)
                java.lang.Object r1 = Nj.C1699g.d(r2, r7)
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                r3.getApplicationContext()
                r5.getAbsolutePath()
                F.b r2 = r3.f49223c
                N6.f$a r5 = new N6.f$a
                r5.<init>()
                N6.g$a r6 = N6.g.a.Downloaded
                r5.f13178c = r6
                r5.f13181f = r4
                com.apple.android.medialibrary.library.MediaLibrary r6 = com.apple.android.medialibrary.library.a.d0()
                if (r6 != 0) goto L290
                goto L2b7
            L290:
                N6.f r7 = new N6.f
                r7.<init>(r5)
                r5 = r6
                com.apple.android.medialibrary.library.a r5 = (com.apple.android.medialibrary.library.a) r5
                zh.m r5 = r5.g(r7)
                J3.d r7 = new J3.d
                r7.<init>(r2, r6)
                Mh.i r2 = r5.f(r7)
                F9.d r5 = new F9.d
                r6 = 2
                r5.<init>(r6)
                com.apple.android.music.common.D0 r6 = new com.apple.android.music.common.D0
                r6.<init>()
                com.apple.android.music.common.D0$a r6 = r6.a()
                r2.j(r5, r6)
            L2b7:
                if (r1 != 0) goto L2c6
                lh.b r0 = r3.f49222b
                com.apple.android.music.settings.events.MediaTransferStatusEvent r1 = new com.apple.android.music.settings.events.MediaTransferStatusEvent
                com.apple.android.music.settings.events.MediaTransferStatusEvent$a r2 = com.apple.android.music.settings.events.MediaTransferStatusEvent.a.FAIL_IOEXCEPTION
                r1.<init>(r4, r2)
                r0.f(r1)
                return
            L2c6:
                int r1 = r3.f49224d
                if (r1 != 0) goto L2de
                com.apple.android.music.settings.events.MediaTransferStatusEvent$a r1 = com.apple.android.music.settings.events.MediaTransferStatusEvent.a.SUCCESS_NO_CONTENT
                Ma.b$b r2 = Ma.b.EnumC0117b.DOWNLOAD_LOCATION_INTERNAL_STORAGE
                if (r0 != r2) goto L2d7
                r0 = 2132018907(0x7f1406db, float:1.9676134E38)
                r1.g(r0)
                goto L2e0
            L2d7:
                r0 = 2132018908(0x7f1406dc, float:1.9676136E38)
                r1.g(r0)
                goto L2e0
            L2de:
                com.apple.android.music.settings.events.MediaTransferStatusEvent$a r1 = com.apple.android.music.settings.events.MediaTransferStatusEvent.a.SUCCESS
            L2e0:
                F.b r0 = r3.f49223c
                int r0 = r0.f3586c
                if (r0 <= 0) goto L2e8
                com.apple.android.music.settings.events.MediaTransferStatusEvent$a r1 = com.apple.android.music.settings.events.MediaTransferStatusEvent.a.PARTIAL_SUCCESS
            L2e8:
                lh.b r0 = r3.f49222b
                com.apple.android.music.settings.events.MediaTransferStatusEvent r2 = new com.apple.android.music.settings.events.MediaTransferStatusEvent
                r3 = r16
                r2.<init>(r3, r1)
                r0.f(r2)
            L2f4:
                return
            L2f5:
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                r0.<init>(r7)
                throw r0
            L2fb:
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                r0.<init>(r7)
                throw r0
            L301:
                lh.b r0 = r3.f49222b
                com.apple.android.music.settings.events.MediaTransferStatusEvent r1 = new com.apple.android.music.settings.events.MediaTransferStatusEvent
                com.apple.android.music.settings.events.MediaTransferStatusEvent$a r2 = com.apple.android.music.settings.events.MediaTransferStatusEvent.a.FAIL_WRONGFOLDER
                r1.<init>(r4, r2)
                r0.f(r1)
                return
            L30e:
                lh.b r0 = r3.f49222b
                com.apple.android.music.settings.events.MediaTransferStatusEvent r1 = new com.apple.android.music.settings.events.MediaTransferStatusEvent
                com.apple.android.music.settings.events.MediaTransferStatusEvent$a r2 = com.apple.android.music.settings.events.MediaTransferStatusEvent.a.FAIL_IOEXCEPTION
                r1.<init>(r4, r2)
                r0.f(r1)
                return
            L31b:
                lh.b r0 = r3.f49222b
                com.apple.android.music.settings.events.MediaTransferStatusEvent r1 = new com.apple.android.music.settings.events.MediaTransferStatusEvent
                com.apple.android.music.settings.events.MediaTransferStatusEvent$a r2 = com.apple.android.music.settings.events.MediaTransferStatusEvent.a.FAIL_FILE_NOT_FOUND
                r1.<init>(r4, r2)
                r0.f(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<com.apple.android.music.settings.services.MediaTransferService.b> {
        private static final /* synthetic */ com.apple.android.music.settings.services.MediaTransferService.b[] $VALUES = null;
        public static final com.apple.android.music.settings.services.MediaTransferService.b COMPLETE = null;
        public static final com.apple.android.music.settings.services.MediaTransferService.b ERROR = null;
        public static final com.apple.android.music.settings.services.MediaTransferService.b FORCED_PAUSE = null;
        public static final com.apple.android.music.settings.services.MediaTransferService.b NO_TRANSFER = null;
        public static final com.apple.android.music.settings.services.MediaTransferService.b ONGOING = null;
        public static final com.apple.android.music.settings.services.MediaTransferService.b PAUSED = null;

        static {
                com.apple.android.music.settings.services.MediaTransferService$b r0 = new com.apple.android.music.settings.services.MediaTransferService$b
                java.lang.String r1 = "NO_TRANSFER"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.settings.services.MediaTransferService.b.NO_TRANSFER = r0
                com.apple.android.music.settings.services.MediaTransferService$b r1 = new com.apple.android.music.settings.services.MediaTransferService$b
                java.lang.String r2 = "ONGOING"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.settings.services.MediaTransferService.b.ONGOING = r1
                com.apple.android.music.settings.services.MediaTransferService$b r2 = new com.apple.android.music.settings.services.MediaTransferService$b
                java.lang.String r3 = "PAUSED"
                r4 = 2
                r2.<init>(r3, r4)
                com.apple.android.music.settings.services.MediaTransferService.b.PAUSED = r2
                com.apple.android.music.settings.services.MediaTransferService$b r3 = new com.apple.android.music.settings.services.MediaTransferService$b
                java.lang.String r4 = "FORCED_PAUSE"
                r5 = 3
                r3.<init>(r4, r5)
                com.apple.android.music.settings.services.MediaTransferService.b.FORCED_PAUSE = r3
                com.apple.android.music.settings.services.MediaTransferService$b r4 = new com.apple.android.music.settings.services.MediaTransferService$b
                java.lang.String r5 = "COMPLETE"
                r6 = 4
                r4.<init>(r5, r6)
                com.apple.android.music.settings.services.MediaTransferService.b.COMPLETE = r4
                com.apple.android.music.settings.services.MediaTransferService$b r5 = new com.apple.android.music.settings.services.MediaTransferService$b
                java.lang.String r6 = "ERROR"
                r7 = 5
                r5.<init>(r6, r7)
                com.apple.android.music.settings.services.MediaTransferService.b.ERROR = r5
                com.apple.android.music.settings.services.MediaTransferService$b[] r0 = new com.apple.android.music.settings.services.MediaTransferService.b[]{r0, r1, r2, r3, r4, r5}
                com.apple.android.music.settings.services.MediaTransferService.b.$VALUES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.settings.services.MediaTransferService.b valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.settings.services.MediaTransferService$b> r0 = com.apple.android.music.settings.services.MediaTransferService.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.settings.services.MediaTransferService$b r1 = (com.apple.android.music.settings.services.MediaTransferService.b) r1
                return r1
        }

        public static com.apple.android.music.settings.services.MediaTransferService.b[] values() {
                com.apple.android.music.settings.services.MediaTransferService$b[] r0 = com.apple.android.music.settings.services.MediaTransferService.b.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.settings.services.MediaTransferService$b[] r0 = (com.apple.android.music.settings.services.MediaTransferService.b[]) r0
                return r0
        }
    }

    static {
            com.apple.android.music.settings.services.MediaTransferService$b r0 = com.apple.android.music.settings.services.MediaTransferService.b.NO_TRANSFER
            com.apple.android.music.settings.services.MediaTransferService.f49220f = r0
            return
    }

    public MediaTransferService() {
            r2 = this;
            java.lang.String r0 = "MediaTransferService"
            r2.<init>(r0)
            r0 = 0
            r2.f49221a = r0
            lh.b r0 = p248lh.b.b()
            r2.f49222b = r0
            F.b r0 = new F.b
            r1 = 0
            r0.<init>(r1)
            r2.f49223c = r0
            return
    }

    public static long a(java.io.File r6) {
            boolean r0 = r6.isDirectory()
            if (r0 == 0) goto L1b
            java.io.File[] r6 = r6.listFiles()
            int r0 = r6.length
            r1 = 0
            r3 = 0
        Le:
            if (r3 >= r0) goto L1a
            r4 = r6[r3]
            long r4 = a(r4)
            long r1 = r1 + r4
            int r3 = r3 + 1
            goto Le
        L1a:
            return r1
        L1b:
            long r0 = r6.length()
            return r0
    }

    public static java.util.ArrayList b(java.io.File r6) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            boolean r1 = r6.exists()
            if (r1 == 0) goto L27
            java.io.File[] r6 = r6.listFiles()
            int r1 = r6.length
            r2 = 0
        L11:
            if (r2 >= r1) goto L27
            r3 = r6[r2]
            java.lang.String r4 = r3.getName()
            java.lang.String r5 = ".sinf1"
            boolean r4 = r4.endsWith(r5)
            if (r4 == 0) goto L24
            r0.add(r3)
        L24:
            int r2 = r2 + 1
            goto L11
        L27:
            return r0
    }

    @Override // android.app.IntentService
    public final void onHandleIntent(android.content.Intent r3) {
            r2 = this;
            java.lang.String r0 = "media_transfer_event"
            java.lang.String r0 = r3.getStringExtra(r0)
            java.lang.String r1 = "value_start_transfer"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L2e
            java.lang.String r0 = "destinationLocation"
            java.lang.String r3 = r3.getStringExtra(r0)
            com.apple.android.music.download.g r3 = com.apple.android.music.download.g.valueOf(r3)
            com.apple.android.music.download.g r0 = com.apple.android.music.download.g.APPSPACE
            if (r3 != r0) goto L1e
            com.apple.android.music.download.g r0 = com.apple.android.music.download.g.SDCARD
        L1e:
            F.b r1 = r2.f49223c
            r1.clear()
            com.apple.android.music.settings.services.MediaTransferService.f49219e = r3
            com.apple.android.music.settings.services.MediaTransferService$a r1 = new com.apple.android.music.settings.services.MediaTransferService$a
            r1.<init>(r2, r0, r3)
            r1.run()
            return
        L2e:
            java.lang.String r2 = "value_cancel_transfer"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L3f
            com.apple.android.music.settings.services.MediaTransferService$b r2 = com.apple.android.music.settings.services.MediaTransferService.f49220f
            com.apple.android.music.settings.services.MediaTransferService$b r3 = com.apple.android.music.settings.services.MediaTransferService.b.ONGOING
            if (r2 == r3) goto L3d
            goto L3f
        L3d:
            r2 = 0
            throw r2
        L3f:
            return
    }
}
