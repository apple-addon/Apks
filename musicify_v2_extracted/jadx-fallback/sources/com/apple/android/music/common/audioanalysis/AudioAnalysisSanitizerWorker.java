package com.apple.android.music.common.audioanalysis;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/common/audioanalysis/AudioAnalysisSanitizerWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioAnalysisSanitizerWorker extends androidx.work.Worker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uj.C2505d f41345a;

    public AudioAnalysisSanitizerWorker(android.content.Context r2, androidx.work.WorkerParameters r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "workerParameters"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            Uj.d r2 = Nj.H.a(r2)
            r1.f41345a = r2
            return
    }

    public static final java.io.Serializable g(com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker r10, p150gi.c r11) {
            java.lang.String r0 = "_"
            boolean r1 = r11 instanceof P7.d
            if (r1 == 0) goto L15
            r1 = r11
            P7.d r1 = (P7.d) r1
            int r2 = r1.f15320c
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f15320c = r2
            goto L1a
        L15:
            P7.d r1 = new P7.d
            r1.<init>(r10, r11)
        L1a:
            java.lang.Object r11 = r1.f15318a
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f15320c
            r4 = 1
            if (r3 == 0) goto L31
            if (r3 != r4) goto L29
            p020ai.r.b(r11)
            goto L3d
        L29:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L31:
            p020ai.r.b(r11)
            r1.f15320c = r4
            java.lang.Object r11 = r10.h(r1)
            if (r11 != r2) goto L3d
            return r2
        L3d:
            java.io.File r11 = (java.io.File) r11
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            if (r11 == 0) goto Leb
            boolean r1 = r11.isDirectory()
            if (r1 == 0) goto Leb
            java.io.File[] r11 = r11.listFiles()
            if (r11 == 0) goto Leb
            int r1 = r11.length
            r2 = 0
            r3 = r2
        L55:
            if (r3 >= r1) goto Leb
            r4 = r11[r3]
            java.lang.String r5 = r4.getName()
            boolean r6 = r4.isDirectory()     // Catch: java.lang.Exception -> L9d
            if (r6 == 0) goto La2
            java.lang.String r6 = r4.getName()     // Catch: java.lang.Exception -> L9d
            java.lang.String r7 = "hls"
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)     // Catch: java.lang.Exception -> L9d
            if (r6 == 0) goto La2
            java.io.File[] r4 = r4.listFiles()     // Catch: java.lang.Exception -> L9d
            if (r4 == 0) goto Lbf
            int r5 = r4.length     // Catch: java.lang.Exception -> L9d
            r6 = r2
        L77:
            if (r6 >= r5) goto Lbf
            r7 = r4[r6]     // Catch: java.lang.Exception -> L9d
            if (r7 == 0) goto L9f
            boolean r8 = r7.isDirectory()     // Catch: java.lang.Exception -> L9d
            if (r8 == 0) goto L9f
            java.lang.String r8 = r7.getName()     // Catch: java.lang.Exception -> L9d
            java.lang.String r9 = "getName(...)"
            kotlin.jvm.internal.l.f(r8, r9)     // Catch: java.lang.Exception -> L9d
            boolean r8 = android.text.TextUtils.isDigitsOnly(r8)     // Catch: java.lang.Exception -> L9d
            if (r8 == 0) goto L9f
            r7.getName()     // Catch: java.lang.Exception -> L9d
            java.lang.String r7 = r7.getName()     // Catch: java.lang.Exception -> L9d
            r10.add(r7)     // Catch: java.lang.Exception -> L9d
            goto L9f
        L9d:
            r4 = move-exception
            goto Le4
        L9f:
            int r6 = r6 + 1
            goto L77
        La2:
            kotlin.jvm.internal.l.d(r5)     // Catch: java.lang.Exception -> L9d
            r4 = 6
            int r6 = Gj.A.O(r5, r0, r2, r2, r4)     // Catch: java.lang.Exception -> L9d
            r7 = -1
            if (r6 == r7) goto Lbf
            int r4 = Gj.A.O(r5, r0, r2, r2, r4)     // Catch: java.lang.Exception -> L9d
            java.lang.String r4 = r5.substring(r2, r4)     // Catch: java.lang.Exception -> L9d
            java.lang.String r5 = "substring(...)"
            kotlin.jvm.internal.l.f(r4, r5)     // Catch: java.lang.Exception -> L9d
            java.lang.Integer r5 = Gj.v.q(r4)     // Catch: java.lang.Exception -> L9d
            goto Lc1
        Lbf:
            r4 = 0
            r5 = r4
        Lc1:
            if (r5 == 0) goto Lc9
            if (r4 == 0) goto Lc9
            r10.add(r4)     // Catch: java.lang.Exception -> L9d
            goto Le7
        Lc9:
            java.lang.String r5 = "AudioAnalysisSanitizer"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L9d
            r6.<init>()     // Catch: java.lang.Exception -> L9d
            java.lang.String r7 = "This file is not an asset "
            r6.append(r7)     // Catch: java.lang.Exception -> L9d
            r6.append(r4)     // Catch: java.lang.Exception -> L9d
            java.lang.String r4 = r6.toString()     // Catch: java.lang.Exception -> L9d
            int r4 = android.util.Log.d(r5, r4)     // Catch: java.lang.Exception -> L9d
            Nj.K.c(r4)     // Catch: java.lang.Exception -> L9d
            goto Le7
        Le4:
            r4.toString()
        Le7:
            int r3 = r3 + 1
            goto L55
        Leb:
            return r10
    }

    @Override // androidx.work.Worker
    public final androidx.work.c.a doWork() {
            r3 = this;
            Uj.d r0 = r3.f41345a
            P7.b r1 = new P7.b
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            androidx.work.c$a$c r3 = new androidx.work.c$a$c
            r3.<init>()
            return r3
    }

    public final java.lang.Object h(p150gi.c r5) {
            r4 = this;
            boolean r0 = r5 instanceof P7.c
            if (r0 == 0) goto L13
            r0 = r5
            P7.c r0 = (P7.c) r0
            int r1 = r0.f15317c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15317c = r1
            goto L18
        L13:
            P7.c r0 = new P7.c
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r4 = r0.f15315a
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f15317c
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r4)
            goto L3d
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r4)
            ja.J r4 = p202ja.J.f60481a
            r0.f15317c = r2
            java.lang.Enum r4 = r4.b(r0)
            if (r4 != r5) goto L3d
            return r5
        L3d:
            com.apple.android.music.download.g r4 = (com.apple.android.music.download.g) r4
            com.apple.android.music.download.g r5 = com.apple.android.music.download.g.SDCARD     // Catch: java.io.IOException -> L5a
            if (r4 != r5) goto L48
            s8.j$a r4 = p379s8.j.e()     // Catch: java.io.IOException -> L5a
            return r4
        L48:
            com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.io.IOException -> L5a
            android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.io.IOException -> L5a
            java.io.File r5 = new java.io.File     // Catch: java.io.IOException -> L5a
            java.io.File r4 = r4.getNoBackupFilesDir()     // Catch: java.io.IOException -> L5a
            java.lang.String r0 = "assets"
            r5.<init>(r4, r0)     // Catch: java.io.IOException -> L5a
            return r5
        L5a:
            r4 = 0
            return r4
    }
}
