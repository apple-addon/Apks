package Ck;

/* JADX INFO: renamed from: Ck.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1036v implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2427b;

    public /* synthetic */ C1036v(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2426a = r2
            r0.f2427b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            r0 = 0
            r1 = 0
            java.lang.Object r2 = r8.f2427b
            int r8 = r8.f2426a
            switch(r8) {
                case 0: goto L16d;
                case 1: goto L163;
                case 2: goto L149;
                case 3: goto L65;
                case 4: goto L5c;
                case 5: goto L3a;
                case 6: goto L2b;
                case 7: goto L18;
                default: goto L9;
            }
        L9:
            w0.E1 r9 = (p446w0.E1) r9
            w0.N4 r8 = r9.f78096a
            w0.N4 r2 = (p446w0.N4) r2
            boolean r8 = kotlin.jvm.internal.l.c(r8, r2)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            return r8
        L18:
            dk.a r9 = (p088dk.a) r9
            java.lang.String r8 = "$this$buildSerialDescriptor"
            kotlin.jvm.internal.l.g(r9, r8)
            fk.Z r2 = (fk.Z) r2
            r2.getClass()
            bi.x r8 = p042bi.x.f36258a
            r9.f56941b = r8
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L2b:
            z0.S r9 = (p506z0.S) r9
            java.lang.String r8 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r9, r8)
            com.apple.android.music.ui.modal.U0 r8 = new com.apple.android.music.ui.modal.U0
            p1.a1 r2 = (p312p1.InterfaceC5645a1) r2
            r8.<init>(r2, r1)
            return r8
        L3a:
            android.content.Intent r9 = (android.content.Intent) r9
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog r2 = (com.apple.android.music.settings.fragment.GiftCardRedeemDialog) r2
            com.apple.android.music.amplify.AmplifyLoadingViewModel r8 = r2.d1()
            r8.getFlowInterrupted()
            java.util.Objects.toString(r9)
            com.apple.android.music.amplify.AmplifyLoadingViewModel r8 = r2.d1()
            boolean r8 = r8.getFlowInterrupted()
            if (r8 == 0) goto L59
            com.apple.android.music.amplify.AmplifyLoadingViewModel r8 = r2.d1()
            r8.resumeRedeemFlow()
        L59:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L5c:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r2
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            com.apple.android.medialibrary.results.l r8 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.d(r2, r9)
            return r8
        L65:
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r9 = (com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent) r9
            com.apple.android.music.library2.J$a r8 = com.apple.android.music.library2.J.f44065t
            java.lang.String r8 = "event"
            kotlin.jvm.internal.l.g(r9, r8)
            int r8 = r9.f37761a
            com.apple.android.music.library2.J r2 = (com.apple.android.music.library2.J) r2
            r3 = 31
            if (r8 == 0) goto L132
            if (r8 == r3) goto L132
            r4 = 3
            if (r8 != r4) goto L7d
            goto L132
        L7d:
            r4 = 50
            if (r8 == r4) goto L84
            r2.S(r9)
        L84:
            com.apple.android.medialibrary.library.MediaLibrary r5 = com.apple.android.medialibrary.library.a.d0()
            if (r5 == 0) goto L12c
            com.apple.android.medialibrary.library.a r5 = (com.apple.android.medialibrary.library.a) r5
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r5 = r5.f37779h
            if (r5 != 0) goto L92
            goto L12c
        L92:
            r2.getClass()
            r2.I0(r5)
            r5.toString()
            boolean r6 = r2.I0(r5)
            r7 = 30
            if (r6 == 0) goto Ld6
            r1 = 1
            if (r8 == r4) goto Laf
            r3 = 61
            if (r8 == r3) goto Lab
            goto Lc7
        Lab:
            r2.F()
            goto Lc7
        Laf:
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            if (r3 == 0) goto Lc7
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            boolean r3 = r3.E()
            if (r3 != r1) goto Lc7
            r2.removeErrorPage()
            r2.H(r9)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            goto L148
        Lc7:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            if (r5 != r3) goto Ld2
            r2.k(r0, r0, r0, r1)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            goto L148
        Ld2:
            r2.f0(r9)
            goto L11b
        Ld6:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS
            if (r5 != r0) goto Lf7
            r0 = 5
            if (r8 == r0) goto Lf1
            r0 = 23
            if (r8 == r0) goto Led
            r0 = 19
            if (r8 == r0) goto Lf1
            r0 = 20
            if (r8 == r0) goto Lf1
            switch(r8) {
                case 10: goto Lf1;
                case 11: goto Lf1;
                case 12: goto Led;
                default: goto Lec;
            }
        Lec:
            goto L11b
        Led:
            r2.showLoader(r1)
            goto L11b
        Lf1:
            r2.n(r9)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            goto L148
        Lf7:
            if (r8 == r7) goto L118
            if (r8 == r3) goto L10e
            if (r8 == r4) goto L10a
            r0 = 51
            if (r8 == r0) goto L10a
            r0 = 60
            if (r8 == r0) goto L106
            goto L11b
        L106:
            r2.F()
            goto L11b
        L10a:
            r2.g0()
            goto L11b
        L10e:
            r2.showLoader(r1)
            r2.F()
            r2.g0()
            goto L11b
        L118:
            r2.F()
        L11b:
            if (r8 != r7) goto L126
            android.app.Activity r8 = r2.getActivity()
            if (r8 == 0) goto L126
            r8.invalidateOptionsMenu()
        L126:
            r2.H(r9)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            goto L148
        L12c:
            r2.getClass()
            kotlin.Unit r8 = kotlin.Unit.f62964a
            goto L148
        L132:
            boolean r0 = F9.o.t()
            if (r0 == 0) goto L13b
            r2.F()
        L13b:
            if (r8 != r3) goto L146
            r2.showLoader(r1)
            r2.g0()
            r2.H(r9)
        L146:
            kotlin.Unit r8 = kotlin.Unit.f62964a
        L148:
            return r8
        L149:
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            if (r9 == 0) goto L14f
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r8 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
        L14f:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r2
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r8 = r2.f38940g
            if (r8 == 0) goto L15d
            r8.onDragOverScrollEnded()
            r2.f38920Q = r0
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L15d:
            java.lang.String r8 = "playlistPageController"
            kotlin.jvm.internal.l.m(r8)
            throw r0
        L163:
            U0.c r9 = (U0.c) r9
            p0.p0 r2 = (p311p0.p0) r2
            r2.r()
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L16d:
            m1.A r9 = (p252m1.A) r9
            java.lang.String r8 = "it"
            kotlin.jvm.internal.l.g(r9, r8)
            r0 = 0
            long r8 = r9.I(r0)
            U0.c r0 = new U0.c
            r0.<init>(r8)
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            r2.setValue(r0)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
