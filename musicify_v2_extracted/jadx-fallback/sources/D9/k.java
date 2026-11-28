package D9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements Dh.e, C3.C1004w.a, p326pg.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2816b;

    public /* synthetic */ k(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2815a = r2
            r0.f2816b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r4) {
            r3 = this;
            java.lang.Object r0 = r3.f2816b
            int r3 = r3.f2815a
            switch(r3) {
                case 0: goto L6b;
                case 3: goto Lf;
                default: goto L7;
            }
        L7:
            Dh.e r0 = (Dh.e) r0
            com.apple.android.medialibrary.results.l r4 = (com.apple.android.medialibrary.results.l) r4
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.d(r0, r4)
            return
        Lf:
            com.apple.android.medialibrary.results.SVMediaError r4 = (com.apple.android.medialibrary.results.SVMediaError) r4
            com.apple.android.music.library2.J$a r3 = com.apple.android.music.library2.J.f44065t
            java.lang.String r3 = "updateLibraryResult"
            kotlin.jvm.internal.l.g(r4, r3)
            com.apple.android.medialibrary.results.SVMediaError$a r3 = r4.code()
            java.lang.String r3 = r3.name()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "updateLibrary: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r1 = 1
            java.lang.String r2 = "BaseVM"
            p080dc.c.d(r2, r3, r1)
            com.apple.android.music.library2.J r0 = (com.apple.android.music.library2.J) r0
            r3 = 0
            r0.showLoader(r3)
            com.apple.android.music.library2.LibraryViewModel r1 = r0.getLibraryViewModel()
            r1.updatePullToRefreshState(r3)
            androidx.lifecycle.H r3 = r0.getViewLifecycleOwnerLiveData()
            java.lang.Object r3 = r3.getValue()
            if (r3 == 0) goto L6a
            com.apple.android.medialibrary.results.SVMediaError$a r3 = r4.code()
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            if (r3 != r1) goto L57
            r0.F()
            goto L6a
        L57:
            com.apple.android.medialibrary.results.SVMediaError$a r3 = r4.code()
            r3.name()
            com.apple.android.medialibrary.results.SVMediaError$a r3 = r4.code()
            java.lang.String r4 = "code(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            r0.a1(r3)
        L6a:
            return
        L6b:
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction r0 = (com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction) r0
            com.apple.android.music.model.BaseContentItem r3 = r0.f45406g
            java.lang.String r4 = "RemoveOfflineAvailableMLAction555 ERROR there was an exception while trying to get the contentItem from an entity, most likely this has not been clear the downloaded flag "
            r0.q(r3, r4)
            return
    }

    @Override // p326pg.d
    public java.lang.Object c(p326pg.v r1) {
            r0 = this;
            java.lang.Object r0 = r0.f2816b
            pg.u r0 = (p326pg.u) r0
            com.google.firebase.messaging.FirebaseMessaging r0 = com.google.firebase.messaging.FirebaseMessagingRegistrar.a(r0, r1)
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f2815a
            z3.F$c r2 = (z3.F.c) r2
            switch(r0) {
                case 1: goto L13;
                default: goto L7;
            }
        L7:
            java.lang.Object r1 = r1.f2816b
            J4.o1$c r1 = (J4.C1441o1.c) r1
            J4.m4 r1 = r1.f8863a
            z3.E r1 = r1.f8803g
            r2.onPlaybackParametersChanged(r1)
            return
        L13:
            java.lang.Object r1 = r1.f2816b
            z3.P r1 = (p509z3.P) r1
            r2.onTrackSelectionParametersChanged(r1)
            return
    }
}
