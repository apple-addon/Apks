package M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f11923b;

    public /* synthetic */ s(com.apple.android.music.player.V0 r1, int r2) {
            r0 = this;
            r2 = 7
            r0.f11922a = r2
            r0.<init>()
            r0.f11923b = r1
            return
    }

    public /* synthetic */ s(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f11922a = r2
            r0.f11923b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            r0 = 0
            r1 = 2
            r2 = 1
            int r3 = r6.f11922a
            switch(r3) {
                case 0: goto L157;
                case 1: goto L146;
                case 2: goto L136;
                case 3: goto L128;
                case 4: goto L114;
                case 5: goto L109;
                case 6: goto Lac;
                case 7: goto L6d;
                case 8: goto L57;
                case 9: goto L46;
                case 10: goto L3a;
                case 11: goto L2c;
                case 12: goto L1b;
                default: goto L8;
            }
        L8:
            m1.A r7 = (p252m1.A) r7
            java.lang.String r0 = "lc"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.Object r6 = r6.f11923b
            oi.l r6 = (p308oi.l) r6
            if (r6 == 0) goto L18
            r6.invoke(r7)
        L18:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L1b:
            X0.e r7 = (X0.e) r7
            java.lang.String r0 = "$this$record"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.Object r6 = r6.f11923b
            X0.c r6 = (X0.c) r6
            r6.Z1()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L2c:
            java.lang.Object r6 = r6.f11923b
            g0.b r6 = (p132g0.C4984b) r6
            android.view.ActionMode r6 = r6.f58399h
            if (r6 == 0) goto L37
            r6.invalidate()
        L37:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L3a:
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            java.lang.Object r6 = r6.f11923b
            Ah.b r6 = (Ah.b) r6
            r6.dispose()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L46:
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.Object r6 = r6.f11923b
            z0.t0 r6 = (p506z0.InterfaceC7000t0) r6
            r6.setValue(r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L57:
            android.view.View r7 = (android.view.View) r7
            java.lang.String r0 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r7, r0)
            r7.toString()
            java.lang.Object r6 = r6.f11923b
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r6.removeView(r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L6d:
            android.widget.TextView r7 = (android.widget.TextView) r7
            java.lang.Object r6 = r6.f11923b
            com.apple.android.music.player.V0 r6 = (com.apple.android.music.player.V0) r6
            r6.getClass()
            android.util.Property r3 = android.view.View.SCALE_X
            float r4 = r6.f46260u
            float r6 = r6.f46261v
            float[] r5 = new float[r1]
            r5[r0] = r4
            r5[r2] = r6
            android.animation.PropertyValuesHolder r3 = android.animation.PropertyValuesHolder.ofFloat(r3, r5)
            android.util.Property r5 = android.view.View.SCALE_Y
            float[] r1 = new float[r1]
            r1[r0] = r4
            r1[r2] = r6
            android.animation.PropertyValuesHolder r6 = android.animation.PropertyValuesHolder.ofFloat(r5, r1)
            android.animation.PropertyValuesHolder[] r6 = new android.animation.PropertyValuesHolder[]{r3, r6}
            android.animation.ObjectAnimator r6 = android.animation.ObjectAnimator.ofPropertyValuesHolder(r7, r6)
            r7 = 50
            long r0 = (long) r7
            r6.setStartDelay(r0)
            r7 = 350(0x15e, float:4.9E-43)
            long r0 = (long) r7
            r6.setDuration(r0)
            android.view.animation.PathInterpolator r7 = com.apple.android.music.utils.G.f51112i
            r6.setInterpolator(r7)
            return r6
        Lac:
            com.apple.android.music.collection.mediaapi.viewmodel.i r7 = (com.apple.android.music.collection.mediaapi.viewmodel.i) r7
            int r0 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            com.apple.android.music.collection.mediaapi.viewmodel.h r0 = r7.f39620a
            r0.name()
            int[] r0 = com.apple.android.music.collection2.fragment.AlbumPageFragment.k.f39733a
            com.apple.android.music.collection.mediaapi.viewmodel.h r3 = r7.f39620a
            int r4 = r3.ordinal()
            r0 = r0[r4]
            java.lang.Object r6 = r6.f11923b
            com.apple.android.music.collection2.fragment.AlbumPageFragment r6 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r6
            if (r0 == r2) goto Lf7
            if (r0 == r1) goto Le5
            r1 = 3
            if (r0 == r1) goto Ld7
            r7 = 4
            if (r0 == r7) goto Ld1
            r7 = 5
            if (r0 == r7) goto Ld1
            goto L106
        Ld1:
            z0.C0 r6 = r6.f39679h
            r6.setValue(r3)
            goto L106
        Ld7:
            com.apple.android.music.collection.mediaapi.viewmodel.h r7 = r7.a()
            if (r7 == 0) goto L106
            O4.w r6 = E1.M.g(r6)
            r6.f()
            goto L106
        Le5:
            com.apple.android.music.collection.mediaapi.viewmodel.h r7 = r7.a()
            if (r7 == 0) goto L106
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r7 = r6.y1()
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r7.getData()
            r6.showContextualUpsell(r7)
            goto L106
        Lf7:
            com.apple.android.music.collection.mediaapi.viewmodel.h r7 = r7.a()
            if (r7 == 0) goto L106
            androidx.fragment.app.t r6 = r6.getActivity()
            if (r6 == 0) goto L106
            com.apple.android.music.common.r.u0(r6)
        L106:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L109:
            java.lang.Object r6 = r6.f11923b
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r6 = (com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel) r6
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            androidx.lifecycle.H r6 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.j(r6, r7)
            return r6
        L114:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            java.lang.String r0 = com.apple.android.music.collection.fragment.DialogHostFragment.f38410d
            java.lang.Object r6 = r6.f11923b
            q8.q4 r6 = (p338q8.AbstractC6074q4) r6
            android.widget.ImageView r6 = r6.f73250d0
            boolean r7 = r7.booleanValue()
            r6.setEnabled(r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L128:
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r6.f11923b
            com.apple.android.music.AMApplicationObserver r6 = (com.apple.android.music.AMApplicationObserver) r6
            android.content.Context r6 = r6.f37858a
            com.apple.android.music.pushnotifications.PushNotificationsHandler.sendRegistrationToServer(r6, r7, r2)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L136:
            p5.b r7 = (p316p5.b) r7
            java.lang.String r0 = "db"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.Object r6 = r6.f11923b
            androidx.room.u r6 = (androidx.room.u) r6
            r6.f33808g = r7
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L146:
            b0.R0 r7 = (p024b0.R0) r7
            java.lang.String r0 = "$this$KeyboardActions"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.Object r6 = r6.f11923b
            oi.a r6 = (p308oi.a) r6
            r6.invoke()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L157:
            java.lang.Object r6 = r6.f11923b
            M0.t r6 = (M0.t) r6
            r6.getClass()
            java.lang.Object r0 = r6.f11930g
            monitor-enter(r0)
            M0.t$a r6 = r6.f11932i     // Catch: java.lang.Throwable -> L187
            kotlin.jvm.internal.l.d(r6)     // Catch: java.lang.Throwable -> L187
            java.lang.Object r1 = r6.f11935b     // Catch: java.lang.Throwable -> L187
            kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Throwable -> L187
            int r2 = r6.f11937d     // Catch: java.lang.Throwable -> L187
            F.G<java.lang.Object> r3 = r6.f11936c     // Catch: java.lang.Throwable -> L187
            if (r3 != 0) goto L180
            F.G r3 = new F.G     // Catch: java.lang.Throwable -> L187
            r4 = 0
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L187
            r6.f11936c = r3     // Catch: java.lang.Throwable -> L187
            F.K<java.lang.Object, F.G<java.lang.Object>> r4 = r6.f11939f     // Catch: java.lang.Throwable -> L187
            r4.m(r1, r3)     // Catch: java.lang.Throwable -> L187
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L187
        L180:
            r6.b(r7, r2, r1, r3)     // Catch: java.lang.Throwable -> L187
            monitor-exit(r0)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L187:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
    }
}
