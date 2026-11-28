package X3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25724c;

    public /* synthetic */ l(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f25722a = r2
            r0.f25723b = r1
            r0.f25724c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r17 = this;
            r0 = r17
            int r1 = r0.f25722a
            switch(r1) {
                case 0: goto L12f;
                default: goto L7;
            }
        L7:
            java.lang.Object r1 = r0.f25723b
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r1 = (com.apple.android.music.player.fragment.NewPlayerQueueViewFragment) r1
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$onCreateView$3 r2 = r1.f46504w0
            if (r2 != 0) goto L11
            goto L12e
        L11:
            J4.x r3 = r1.getMediaBrowser()
            if (r3 != 0) goto L19
            goto L12e
        L19:
            android.os.Bundle r4 = r3.g()
            java.lang.String r5 = "com.apple.android.music.playback.playbackstate.EXTRA_CAN_EDIT_QUEUE"
            r6 = 1
            boolean r4 = r4.getBoolean(r5, r6)
            boolean r5 = r1.f46503v0
            if (r5 == 0) goto L12e
            r1.f46494m0 = r6
            java.lang.Boolean r5 = r1.f46496o0
            if (r5 == 0) goto L36
            boolean r5 = r1.f46495n0
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r1.f46496o0 = r5
        L36:
            int r5 = r2.e1()
            int r7 = r2.f1()
            ea.a r8 = r1.f46501t0
            r9 = 0
            java.lang.String r10 = "adapter"
            if (r8 == 0) goto L12a
            int r8 = r8.f57197n
            if (r5 > r8) goto L54
            if (r8 > r7) goto L54
            android.view.View r2 = r2.E(r8)
            if (r2 == 0) goto L54
            r2.getTop()
        L54:
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.lang.Object r0 = r0.f25724c
            z3.M r0 = (p509z3.M) r0
            r2 = 0
            if (r0 == 0) goto Lbd
            boolean r5 = r0.p()
            if (r5 != 0) goto Lbd
            z3.M$d r5 = new z3.M$d
            r5.<init>()
            int r3 = r3.Z()
            int r7 = r0.o()
        L73:
            if (r3 >= r7) goto Lbd
            r13 = 0
            z3.M$d r8 = r0.m(r3, r5, r13)
            z3.w r8 = r8.f86534c
            java.lang.String r11 = "mediaItem"
            kotlin.jvm.internal.l.f(r8, r11)
            z3.y r11 = r8.f86992d
            android.os.Bundle r13 = r11.f87167J
            if (r13 == 0) goto L9a
            java.lang.String r14 = "com.apple.android.music.playback.metadata.METADATA_KEY_IS_IN_QUEUE_SECTION"
            boolean r13 = r13.getBoolean(r14, r2)
            if (r13 != r6) goto L9a
            fa.e r11 = new fa.e
            r13 = 4
            r11.<init>(r8, r13)
            r12.add(r11)
            goto Lba
        L9a:
            android.os.Bundle r11 = r11.f87167J
            if (r11 == 0) goto Lb1
            java.lang.String r13 = "com.apple.android.music.playback.metadata.METADATA_KEY_IS_FROM_CONTINUOUS_PLAYBACK"
            boolean r11 = r11.getBoolean(r13, r2)
            if (r11 != r6) goto Lb1
            fa.e r11 = new fa.e
            r13 = 9
            r11.<init>(r8, r13)
            r12.add(r11)
            goto Lba
        Lb1:
            fa.e r11 = new fa.e
            r13 = 7
            r11.<init>(r8, r13)
            r12.add(r11)
        Lba:
            int r3 = r3 + 1
            goto L73
        Lbd:
            boolean r0 = r12.isEmpty()
            if (r0 != 0) goto L12e
            com.apple.android.music.player.Y0 r0 = r1.f46817b
            int r0 = r0.f46293H
            r3 = 2
            if (r0 != r3) goto Lcc
            r14 = r6
            goto Lcd
        Lcc:
            r14 = r2
        Lcd:
            com.apple.android.music.player.queuefa.NewPlayerQueueViewModel r11 = r1.f2()
            com.apple.android.music.player.e1 r13 = r1.f46816a
            java.lang.String r0 = "viewController"
            kotlin.jvm.internal.l.f(r13, r0)
            androidx.fragment.app.t r0 = r1.getActivity()
            if (r0 == 0) goto Lf4
            J4.x r0 = r1.getMediaBrowser()
            if (r0 == 0) goto Le9
            android.os.Bundle r0 = r0.g()
            goto Lea
        Le9:
            r0 = r9
        Lea:
            if (r0 == 0) goto Lf4
            java.lang.String r3 = "com.apple.android.music.playback.playbackstate.EXTRA_CAN_ADD_TO_QUEUE_SECTION"
            boolean r0 = r0.getBoolean(r3)
            r15 = r0
            goto Lf5
        Lf4:
            r15 = r2
        Lf5:
            androidx.fragment.app.t r0 = r1.getActivity()
            if (r0 == 0) goto L10f
            J4.x r0 = r1.getMediaBrowser()
            if (r0 == 0) goto L106
            android.os.Bundle r0 = r0.g()
            goto L107
        L106:
            r0 = r9
        L107:
            if (r0 == 0) goto L10f
            java.lang.String r2 = "com.apple.android.music.playback.playbackstate.EXTRA_HAS_MULTIPLE_CONTAINERS"
            boolean r2 = r0.getBoolean(r2)
        L10f:
            r16 = r2
            r11.updateQueue(r12, r13, r14, r15, r16)
            com.apple.android.music.player.queuefa.NewPlayerQueueViewModel r0 = r1.f2()
            java.lang.String r2 = r1.e2()
            r0.updateContinuePlayingSubtitle(r2)
            ea.a r0 = r1.f46501t0
            if (r0 == 0) goto L126
            r0.f57195k = r4
            goto L12e
        L126:
            kotlin.jvm.internal.l.m(r10)
            throw r9
        L12a:
            kotlin.jvm.internal.l.m(r10)
            throw r9
        L12e:
            return
        L12f:
            java.lang.Object r1 = r0.f25723b
            X3.J$a r1 = (X3.J.a) r1
            java.lang.Object r0 = r0.f25724c
            z3.W r0 = (p509z3.W) r0
            r1.onVideoSizeChanged(r0)
            return
    }
}
