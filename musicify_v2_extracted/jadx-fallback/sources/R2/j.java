package R2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f16462b;

    public /* synthetic */ j(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f16461a = r2
            r0.f16462b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            int r0 = r4.f16461a
            switch(r0) {
                case 0: goto L1a;
                default: goto L5;
            }
        L5:
            java.lang.Object r4 = r4.f16462b
            android.view.View r4 = (android.view.View) r4
            android.content.Context r0 = r4.getContext()
            java.lang.Class<android.view.inputmethod.InputMethodManager> r1 = android.view.inputmethod.InputMethodManager.class
            java.lang.Object r0 = r0.getSystemService(r1)
            android.view.inputmethod.InputMethodManager r0 = (android.view.inputmethod.InputMethodManager) r0
            r1 = 1
            r0.showSoftInput(r4, r1)
            return
        L1a:
            java.lang.Object r4 = r4.f16462b
            androidx.emoji2.text.e$b r4 = (androidx.emoji2.text.e.b) r4
            java.lang.String r0 = "fetchFonts result is not OK. ("
            java.lang.Object r1 = r4.f30843d
            monitor-enter(r1)
            androidx.emoji2.text.c$h r2 = r4.f30847h     // Catch: java.lang.Throwable -> L2a
            if (r2 != 0) goto L2d
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2a
            goto Lc7
        L2a:
            r4 = move-exception
            goto Lca
        L2d:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2a
            t2.m r1 = r4.c()     // Catch: java.lang.Throwable -> L3f
            int r2 = r1.f75862e     // Catch: java.lang.Throwable -> L3f
            r3 = 2
            if (r2 != r3) goto L42
            java.lang.Object r3 = r4.f30843d     // Catch: java.lang.Throwable -> L3f
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3c
            goto L42
        L3c:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3c
            throw r0     // Catch: java.lang.Throwable -> L3f
        L3f:
            r0 = move-exception
            goto Lb6
        L42:
            if (r2 != 0) goto L9f
            java.lang.String r0 = "EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface"
            android.os.Trace.beginSection(r0)     // Catch: java.lang.Throwable -> L9a
            androidx.emoji2.text.e$a r0 = r4.f30842c     // Catch: java.lang.Throwable -> L9a
            android.content.Context r2 = r4.f30840a     // Catch: java.lang.Throwable -> L9a
            r0.getClass()     // Catch: java.lang.Throwable -> L9a
            t2.m[] r0 = new p392t2.m[]{r1}     // Catch: java.lang.Throwable -> L9a
            r3 = 0
            android.graphics.Typeface r0 = p272n2.e.a(r2, r0, r3)     // Catch: java.lang.Throwable -> L9a
            android.content.Context r2 = r4.f30840a     // Catch: java.lang.Throwable -> L9a
            android.net.Uri r1 = r1.f75858a     // Catch: java.lang.Throwable -> L9a
            java.nio.MappedByteBuffer r1 = p272n2.h.a(r2, r1)     // Catch: java.lang.Throwable -> L9a
            if (r1 == 0) goto L92
            if (r0 == 0) goto L92
            java.lang.String r2 = "EmojiCompat.MetadataRepo.create"
            android.os.Trace.beginSection(r2)     // Catch: java.lang.Throwable -> L8d
            R2.l r2 = new R2.l     // Catch: java.lang.Throwable -> L8d
            S2.b r1 = R2.k.a(r1)     // Catch: java.lang.Throwable -> L8d
            r2.<init>(r0, r1)     // Catch: java.lang.Throwable -> L8d
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> L9a
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> L3f
            java.lang.Object r0 = r4.f30843d     // Catch: java.lang.Throwable -> L3f
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L3f
            androidx.emoji2.text.c$h r1 = r4.f30847h     // Catch: java.lang.Throwable -> L84
            if (r1 == 0) goto L86
            r1.b(r2)     // Catch: java.lang.Throwable -> L84
            goto L86
        L84:
            r1 = move-exception
            goto L8b
        L86:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L84
            r4.b()     // Catch: java.lang.Throwable -> L3f
            goto Lc7
        L8b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L84
            throw r1     // Catch: java.lang.Throwable -> L3f
        L8d:
            r0 = move-exception
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> L9a
            throw r0     // Catch: java.lang.Throwable -> L9a
        L92:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L9a
            java.lang.String r1 = "Unable to open file."
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L9a
            throw r0     // Catch: java.lang.Throwable -> L9a
        L9a:
            r0 = move-exception
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> L3f
            throw r0     // Catch: java.lang.Throwable -> L3f
        L9f:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L3f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3f
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L3f
            r3.append(r2)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r0 = ")"
            r3.append(r0)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L3f
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L3f
            throw r1     // Catch: java.lang.Throwable -> L3f
        Lb6:
            java.lang.Object r2 = r4.f30843d
            monitor-enter(r2)
            androidx.emoji2.text.c$h r1 = r4.f30847h     // Catch: java.lang.Throwable -> Lc1
            if (r1 == 0) goto Lc3
            r1.a(r0)     // Catch: java.lang.Throwable -> Lc1
            goto Lc3
        Lc1:
            r4 = move-exception
            goto Lc8
        Lc3:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc1
            r4.b()
        Lc7:
            return
        Lc8:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc1
            throw r4
        Lca:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2a
            throw r4
    }
}
