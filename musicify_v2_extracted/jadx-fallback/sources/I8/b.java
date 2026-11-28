package I8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements java.util.concurrent.Callable<kotlin.Unit> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static I8.c a(com.apple.android.medialibrary.results.l r31) {
                r0 = r31
                r1 = 1
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                if (r0 == 0) goto Lf
                int r4 = r0.getItemCount()
                goto L10
            Lf:
                r4 = 0
            L10:
                r5 = 0
            L11:
                if (r5 >= r4) goto L44
                if (r0 == 0) goto L1a
                com.apple.android.music.model.CollectionItemView r7 = r0.getItemAtIndex(r5)
                goto L1b
            L1a:
                r7 = 0
            L1b:
                boolean r8 = r7 instanceof com.apple.android.music.model.BasePlaybackItem
                if (r8 == 0) goto L23
                r6 = r7
                com.apple.android.music.model.BasePlaybackItem r6 = (com.apple.android.music.model.BasePlaybackItem) r6
                goto L24
            L23:
                r6 = 0
            L24:
                if (r6 == 0) goto L2a
                r2.add(r6)
                goto L42
            L2a:
                if (r7 == 0) goto L42
                int r6 = r7.getContentType()
                java.lang.String r7 = " Playback is null but item at index has content "
                java.lang.String r6 = F9.c.a(r6, r7)
                com.google.firebase.crashlytics.FirebaseCrashlytics r7 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
                com.apple.android.music.download.v3.repair.AssetSanitizerException r8 = new com.apple.android.music.download.v3.repair.AssetSanitizerException
                r8.<init>(r6)
                r7.recordException(r8)
            L42:
                int r5 = r5 + r1
                goto L11
            L44:
                r2.size()
                int r7 = r2.size()
                java.util.LinkedList r12 = new java.util.LinkedList
                r12.<init>()
                I8.c r13 = new I8.c
                r0 = 31
                r0 = r0 & 32
                if (r0 == 0) goto L60
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r19 = r0
                goto L62
            L60:
                r19 = r12
            L62:
                r14 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r13.<init>(r14, r15, r16, r17, r18, r19)
                if (r7 <= 0) goto L350
                com.apple.android.music.playback.drm.cache.PlayerDrmCache r4 = new com.apple.android.music.playback.drm.cache.PlayerDrmCache
                com.apple.android.music.playback.player.AppMediaPlayerContext r0 = new com.apple.android.music.playback.player.AppMediaPlayerContext
                r0.<init>()
                r4.<init>(r0)
                java.lang.String r0 = ""
                r5 = r0
                r8 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                r13 = 0
            L81:
                if (r8 >= r7) goto L344
                java.lang.Object r0 = r2.get(r8)
                r14 = r0
                com.apple.android.music.model.BasePlaybackItem r14 = (com.apple.android.music.model.BasePlaybackItem) r14
                if (r14 == 0) goto L339
                int r0 = r14.getContentType()
                r15 = 2
                if (r0 == r15) goto L339
                int r0 = r14.getPlaybackEndpointType()
                java.lang.String r3 = "_HQ.m4a"
                if (r0 == r1) goto Lad
                if (r0 == r15) goto La8
                java.lang.String r0 = r14.getId()
                java.lang.String r3 = "_HQ.m4p"
            La3:
                java.lang.String r0 = A.c.d(r0, r3)
                goto Lb2
            La8:
                java.lang.String r0 = r14.getId()
                goto La3
            Lad:
                java.lang.String r0 = r14.getId()
                goto La3
            Lb2:
                int r3 = r14.getContentType()
                com.apple.android.music.download.controller.a r17 = com.apple.android.music.download.controller.a.f43025a
                if (r3 == r15) goto Le4
                r15 = 30
                if (r3 == r15) goto Le4
                r15 = 27
                if (r3 != r15) goto Lc3
                goto Le4
            Lc3:
                com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
                java.io.File r3 = com.apple.android.music.download.a.b(r3)
                if (r3 == 0) goto Ld4
                java.lang.String r15 = r3.getPath()
                goto Ld5
            Ld4:
                r15 = 0
            Ld5:
                if (r15 == 0) goto Le4
                int r15 = r15.length()
                if (r15 != 0) goto Lde
                goto Le4
            Lde:
                java.io.File r15 = new java.io.File
                r15.<init>(r3, r0)
                goto Le5
            Le4:
                r15 = 0
            Le5:
                com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
                java.io.File r0 = com.apple.android.music.download.a.b(r0)
                if (r0 == 0) goto Lf6
                java.lang.String r3 = r0.getPath()
                goto Lf7
            Lf6:
                r3 = 0
            Lf7:
                if (r3 == 0) goto Lff
                int r3 = r3.length()
                if (r3 != 0) goto L102
            Lff:
                r19 = r2
                goto L126
            L102:
                java.io.File r3 = new java.io.File
                java.lang.String r6 = java.io.File.separator
                java.util.Locale r1 = java.util.Locale.ROOT
                r19 = r2
                java.lang.String r2 = "ROOT"
                kotlin.jvm.internal.l.f(r1, r2)
                java.lang.String r2 = "HLS"
                java.lang.String r1 = r2.toLowerCase(r1)
                java.lang.String r2 = "toLowerCase(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                java.lang.String r2 = r14.getId()
                java.lang.String r1 = I3.C1283d.d(r6, r1, r6, r2)
                r3.<init>(r0, r1)
                goto L127
            L126:
                r3 = 0
            L127:
                if (r15 != 0) goto L12d
                if (r3 != 0) goto L12d
                goto L310
            L12d:
                long r1 = r14.getFileSize()
                r20 = 0
                if (r15 == 0) goto L13a
                long r22 = r15.length()
                goto L13c
            L13a:
                r22 = r20
            L13c:
                r0 = 1024(0x400, float:1.435E-42)
                r24 = r1
                long r0 = (long) r0
                long r0 = r22 / r0
                r2 = 1000(0x3e8, float:1.401E-42)
                r26 = r0
                long r1 = (long) r2
                long r26 = r26 * r1
                long r22 = r22 / r1
                long r22 = r22 * r1
                if (r15 == 0) goto L185
                boolean r0 = r15.exists()
                r6 = 1
                if (r0 != r6) goto L185
                boolean r0 = r15.exists()     // Catch: java.lang.Exception -> L17c
                if (r0 != 0) goto L15e
                goto L183
            L15e:
                boolean r0 = r15.canRead()     // Catch: java.lang.Exception -> L17c
                if (r0 != 0) goto L165
                goto L183
            L165:
                long r28 = r15.length()     // Catch: java.lang.Exception -> L17c
                int r0 = (r28 > r20 ? 1 : (r28 == r20 ? 0 : -1))
                if (r0 > 0) goto L16e
                goto L183
            L16e:
                com.apple.android.music.playback.player.mediasource.SinfExtractor r0 = new com.apple.android.music.playback.player.mediasource.SinfExtractor     // Catch: java.lang.Exception -> L17c
                r0.<init>(r15)     // Catch: java.lang.Exception -> L17c
                com.apple.android.music.playback.model.MediaAssetInfo r6 = new com.apple.android.music.playback.model.MediaAssetInfo     // Catch: java.lang.Exception -> L17c
                r6.<init>()     // Catch: java.lang.Exception -> L17c
                r0.extractSinfs(r6)     // Catch: java.lang.Exception -> L17c
                goto L185
            L17c:
                r0 = move-exception
                r0.getMessage()
                r0.printStackTrace()
            L183:
                r6 = 1
                goto L186
            L185:
                r6 = 0
            L186:
                if (r3 == 0) goto L289
                boolean r0 = r3.exists()
                r20 = r1
                r1 = 1
                if (r0 != r1) goto L286
                boolean r0 = r3.exists()     // Catch: java.lang.Exception -> L27b
                if (r0 != 0) goto L19b
            L197:
                r28 = r3
                goto L284
            L19b:
                boolean r0 = r3.canRead()     // Catch: java.lang.Exception -> L27b
                if (r0 != 0) goto L1a2
                goto L197
            L1a2:
                com.apple.android.music.playback.util.HlsDownloadInfo$Companion r0 = com.apple.android.music.playback.util.HlsDownloadInfo.Companion     // Catch: java.lang.Exception -> L27b
                com.apple.android.music.playback.util.HlsDownloadInfo r0 = r0.deserializing(r3)     // Catch: java.lang.Exception -> L27b
                boolean r1 = r0.isValid()     // Catch: java.lang.Exception -> L27b
                if (r1 != 0) goto L1af
                goto L197
            L1af:
                java.io.File r1 = r0.getAssetFile()     // Catch: java.lang.Exception -> L27b
                boolean r2 = r1.exists()     // Catch: java.lang.Exception -> L27b
                if (r2 == 0) goto L197
                boolean r2 = r1.isFile()     // Catch: java.lang.Exception -> L27b
                if (r2 != 0) goto L1c0
                goto L197
            L1c0:
                long r1 = r1.length()     // Catch: java.lang.Exception -> L27b
                long r28 = r0.getAssetSize()     // Catch: java.lang.Exception -> L27b
                int r1 = (r1 > r28 ? 1 : (r1 == r28 ? 0 : -1))
                if (r1 == 0) goto L1cd
                goto L197
            L1cd:
                java.io.File r1 = r0.getMasterManifestFile()     // Catch: java.lang.Exception -> L27b
                boolean r2 = r1.exists()     // Catch: java.lang.Exception -> L27b
                if (r2 == 0) goto L197
                boolean r2 = r1.isFile()     // Catch: java.lang.Exception -> L27b
                if (r2 != 0) goto L1de
                goto L197
            L1de:
                java.lang.String r2 = r1.getPath()     // Catch: java.lang.Exception -> L27b
                android.net.Uri r2 = android.net.Uri.parse(r2)     // Catch: java.lang.Exception -> L27b
                r31 = r0
                com.apple.android.music.playback.player.ExoPlayerHlsParser$Companion r0 = com.apple.android.music.playback.player.ExoPlayerHlsParser.Companion     // Catch: java.lang.Exception -> L27b
                kotlin.jvm.internal.l.d(r2)     // Catch: java.lang.Exception -> L27b
                r28 = r3
                java.nio.charset.Charset r3 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> L279
                java.lang.String r1 = li.d.j(r1, r3)     // Catch: java.lang.Exception -> L279
                java.util.Map r0 = r0.getVariantsFromHlsMasterPlaylist(r2, r1)     // Catch: java.lang.Exception -> L279
                java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Exception -> L279
                java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Exception -> L279
            L201:
                boolean r1 = r0.hasNext()     // Catch: java.lang.Exception -> L279
                if (r1 == 0) goto L284
                java.lang.Object r1 = r0.next()     // Catch: java.lang.Exception -> L279
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Exception -> L279
                java.lang.Object r1 = r1.getKey()     // Catch: java.lang.Exception -> L279
                android.net.Uri r1 = (android.net.Uri) r1     // Catch: java.lang.Exception -> L279
                java.lang.String r1 = r1.getLastPathSegment()     // Catch: java.lang.Exception -> L279
                java.lang.String r2 = r31.getPlaylistManifest()     // Catch: java.lang.Exception -> L279
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)     // Catch: java.lang.Exception -> L279
                if (r1 == 0) goto L201
                java.io.File r0 = r31.getPlaylistManifestFile()     // Catch: java.lang.Exception -> L279
                boolean r1 = r0.exists()     // Catch: java.lang.Exception -> L279
                if (r1 == 0) goto L284
                boolean r1 = r0.isFile()     // Catch: java.lang.Exception -> L279
                if (r1 != 0) goto L232
                goto L284
            L232:
                java.lang.String r1 = r0.getPath()     // Catch: java.lang.Exception -> L279
                android.net.Uri r1 = android.net.Uri.parse(r1)     // Catch: java.lang.Exception -> L279
                com.apple.android.music.playback.player.ExoPlayerHlsParser$Companion r2 = com.apple.android.music.playback.player.ExoPlayerHlsParser.Companion     // Catch: java.lang.Exception -> L279
                kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Exception -> L279
                java.nio.charset.Charset r3 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> L279
                java.lang.String r0 = li.d.j(r0, r3)     // Catch: java.lang.Exception -> L279
                com.apple.android.music.playback.player.HlsPlaylistData r0 = r2.getPlaylistFromHlsPlaylist(r1, r0)     // Catch: java.lang.Exception -> L279
                if (r0 != 0) goto L24c
                goto L284
            L24c:
                java.lang.String r1 = r14.getId()     // Catch: java.lang.Exception -> L279
                java.lang.String r2 = "getId(...)"
                kotlin.jvm.internal.l.f(r1, r2)     // Catch: java.lang.Exception -> L279
                java.lang.String r2 = r28.getAbsolutePath()     // Catch: java.lang.Exception -> L279
                com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r1 = r4.readContentLicenseKeyData(r1, r2)     // Catch: java.lang.Exception -> L279
                if (r1 == 0) goto L284
                java.lang.String r2 = r1.getKey()     // Catch: java.lang.Exception -> L279
                int r2 = r2.length()     // Catch: java.lang.Exception -> L279
                if (r2 != 0) goto L26a
                goto L284
            L26a:
                java.lang.String r1 = r1.getKeyUri()     // Catch: java.lang.Exception -> L279
                java.lang.String r0 = r0.getEncryptionKeyUri()     // Catch: java.lang.Exception -> L279
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)     // Catch: java.lang.Exception -> L279
                if (r0 != 0) goto L28c
                goto L284
            L279:
                r0 = move-exception
                goto L27e
            L27b:
                r0 = move-exception
                r28 = r3
            L27e:
                r0.getMessage()
                r0.printStackTrace()
            L284:
                r0 = 1
                goto L28d
            L286:
                r28 = r3
                goto L28c
            L289:
                r20 = r1
                goto L286
            L28c:
                r0 = 0
            L28d:
                if (r15 == 0) goto L29f
                boolean r1 = r15.exists()
                if (r1 != 0) goto L29f
                if (r28 == 0) goto L29f
                boolean r1 = r28.exists()
                if (r1 != 0) goto L29f
                r1 = 1
                goto L2a0
            L29f:
                r1 = 0
            L2a0:
                java.util.Date r2 = r14.getDateDownloaded()
                if (r2 == 0) goto L2b5
                long r2 = r2.getTime()
                r29 = 978307200000(0xe3c7a73400, double:4.83347978599E-312)
                int r2 = (r2 > r29 ? 1 : (r2 == r29 ? 0 : -1))
                if (r2 != 0) goto L2b5
                r2 = 1
                goto L2b6
            L2b5:
                r2 = 0
            L2b6:
                long r26 = r26 / r20
                int r3 = (r26 > r24 ? 1 : (r26 == r24 ? 0 : -1))
                if (r3 == 0) goto L2cf
                long r22 = r22 / r20
                long r20 = r24 / r20
                int r3 = (r22 > r20 ? 1 : (r22 == r20 ? 0 : -1))
                if (r3 == 0) goto L2cf
                if (r15 == 0) goto L2cf
                boolean r3 = r15.exists()
                r15 = 1
                if (r3 != r15) goto L2cf
                r3 = 1
                goto L2d0
            L2cf:
                r3 = 0
            L2d0:
                if (r1 == 0) goto L2e2
                r14.getId()
                if (r28 == 0) goto L2da
                r28.getName()
            L2da:
                r18 = 1
                int r9 = r9 + 1
                r12.add(r14)
                goto L2f0
            L2e2:
                r18 = 1
                if (r6 != 0) goto L2e8
                if (r0 == 0) goto L2f0
            L2e8:
                r14.getId()
                int r10 = r10 + 1
                r12.add(r14)
            L2f0:
                if (r2 == 0) goto L2f4
                int r13 = r13 + 1
            L2f4:
                r14.getId()
                if (r28 == 0) goto L2fc
                r28.length()
            L2fc:
                if (r28 == 0) goto L301
                r28.getPath()
            L301:
                if (r3 == 0) goto L309
                if (r1 != 0) goto L309
                r18 = 1
                int r11 = r11 + 1
            L309:
                if (r1 != 0) goto L313
                if (r0 != 0) goto L313
                if (r6 == 0) goto L310
                goto L313
            L310:
                r18 = 1
                goto L33c
            L313:
                java.lang.String r0 = r14.getTitle()
                java.lang.String r1 = r14.getId()
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r2.append(r5)
                r2.append(r0)
                java.lang.String r0 = " ,  id: "
                r2.append(r0)
                r2.append(r1)
                java.lang.String r0 = " "
                r2.append(r0)
                java.lang.String r0 = r2.toString()
                r5 = r0
                goto L310
            L339:
                r19 = r2
                goto L310
            L33c:
                int r8 = r8 + 1
                r1 = r18
                r2 = r19
                goto L81
            L344:
                r12.size()
                I8.c r6 = new I8.c
                r8 = r9
                r9 = r10
                r10 = r13
                r6.<init>(r7, r8, r9, r10, r11, r12)
                return r6
            L350:
                return r13
        }
    }

    @Override // java.util.concurrent.Callable
    public final kotlin.Unit call() {
            r4 = this;
            I8.a r4 = new I8.a     // Catch: java.lang.Exception -> L34
            r4.<init>()     // Catch: java.lang.Exception -> L34
            I.B0 r0 = new I.B0     // Catch: java.lang.Exception -> L34
            r0.<init>()     // Catch: java.lang.Exception -> L34
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()     // Catch: java.lang.Exception -> L34
            if (r1 == 0) goto L3f
            N6.f$a r2 = new N6.f$a     // Catch: java.lang.Exception -> L34
            r2.<init>()     // Catch: java.lang.Exception -> L34
            r3 = 1
            r2.f13156n = r3     // Catch: java.lang.Exception -> L34
            N6.g$a r3 = N6.g.a.Downloaded     // Catch: java.lang.Exception -> L34
            r2.f13178c = r3     // Catch: java.lang.Exception -> L34
            r3 = 0
            r2.f13181f = r3     // Catch: java.lang.Exception -> L34
            N6.f r3 = new N6.f     // Catch: java.lang.Exception -> L34
            r3.<init>(r2)     // Catch: java.lang.Exception -> L34
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1     // Catch: java.lang.Exception -> L34
            zh.m r1 = r1.g(r3)     // Catch: java.lang.Exception -> L34
            Oh.f r2 = Wh.a.f25062c     // Catch: java.lang.Exception -> L34
            Mh.o r1 = r1.l(r2)     // Catch: java.lang.Exception -> L34
            r1.j(r4, r0)     // Catch: java.lang.Exception -> L34
            goto L3f
        L34:
            r4 = move-exception
            r4.getMessage()
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r0.recordException(r4)
        L3f:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
