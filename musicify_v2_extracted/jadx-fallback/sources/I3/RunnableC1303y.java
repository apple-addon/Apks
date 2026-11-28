package I3;

/* JADX INFO: renamed from: I3.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1303y implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7188b;

    public /* synthetic */ RunnableC1303y(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f7187a = r2
            r0.f7188b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r6 = this;
            r0 = 0
            r1 = 1
            java.lang.Object r2 = r6.f7188b
            int r6 = r6.f7187a
            switch(r6) {
                case 0: goto L3a;
                case 1: goto L32;
                case 2: goto L28;
                case 3: goto Lf;
                default: goto L9;
            }
        L9:
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r2 = (com.google.android.exoplayer2.audio.AudioRendererEventListener.EventDispatcher) r2
            com.google.android.exoplayer2.audio.AudioRendererEventListener.EventDispatcher.f(r2)
            return
        Lf:
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r2 = (com.apple.android.music.player.fragment.NewPlayerQueueViewFragment) r2
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$onCreateView$3 r6 = r2.f46504w0
            if (r6 == 0) goto L27
            ea.a r2 = r2.f46501t0
            if (r2 == 0) goto L20
            int r2 = r2.f57197n
            int r2 = r2 + r1
            r6.u1(r2, r0)
            goto L27
        L20:
            java.lang.String r6 = "adapter"
            kotlin.jvm.internal.l.m(r6)
            r6 = 0
            throw r6
        L27:
            return
        L28:
            int r6 = com.apple.android.music.commerce.activities.StoreBaseActivity.f39972n0
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            Ck.I r2 = (Ck.I) r2
            r2.invoke(r6)
            return
        L32:
            X3.k r2 = (X3.k) r2
            int r6 = r2.f25692o
            int r6 = r6 - r1
            r2.f25692o = r6
            return
        L3a:
            androidx.media3.exoplayer.c r2 = (androidx.media3.exoplayer.c) r2
            r2.getClass()
            int r6 = C3.d0.f1720a
            android.content.Context r6 = r2.f31717e
            android.media.AudioManager r6 = A3.j.a(r6)
            int r6 = r6.generateAudioSessionId()
            r3 = -1
            if (r6 == r3) goto L4f
            goto L50
        L4f:
            r6 = r0
        L50:
            C3.f<java.lang.Integer> r3 = r2.f31686C
            r3.getClass()
            android.os.Looper r4 = android.os.Looper.myLooper()
            C3.t r5 = r3.f1742b
            android.os.Looper r5 = r5.getLooper()
            if (r4 != r5) goto L64
            T r4 = r3.f1744d
            goto L74
        L64:
            C3.t r5 = r3.f1741a
            android.os.Looper r5 = r5.getLooper()
            if (r4 != r5) goto L6e
            r4 = r1
            goto L6f
        L6e:
            r4 = r0
        L6f:
            F3.m.y(r4)
            T r4 = r3.f1745e
        L74:
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            if (r4 == r6) goto Lac
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
            r3.f1745e = r4
            C3.c r5 = new C3.c
            r5.<init>(r3, r0, r4)
            C3.t r0 = r3.f1742b
            android.os.Looper r3 = r0.getLooper()
            java.lang.Thread r3 = r3.getThread()
            boolean r3 = r3.isAlive()
            if (r3 != 0) goto L98
            goto L9b
        L98:
            r0.post(r5)
        L9b:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r3 = 10
            r2.E0(r1, r3, r0)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r0 = 2
            r2.E0(r0, r3, r6)
        Lac:
            return
    }
}
