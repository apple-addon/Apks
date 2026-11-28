package C2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Ve.InterfaceC2603f, Dh.e, C3.C1004w.a, com.airbnb.epoxy.b0, Ve.g, com.airbnb.epoxy.g0, Tf.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1595b;

    public /* synthetic */ b(N4.w r1, N4.v r2) {
            r0 = this;
            r2 = 4
            r0.f1594a = r2
            r0.<init>()
            r0.f1595b = r1
            return
    }

    public /* synthetic */ b(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f1594a = r2
            r0.f1595b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f1594a
            switch(r0) {
                case 1: goto Lf;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f1595b
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider r1 = (com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider) r1
            com.apple.android.medialibrary.results.l r2 = (com.apple.android.medialibrary.results.l) r2
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.k(r1, r2)
            return
        Lf:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            java.lang.Object r1 = r1.f1595b
            com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction r1 = (com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction) r1
            r1.getClass()
            r2.getMessage()
            r1.a()
            return
    }

    @Override // Tf.e
    public java.lang.Object apply(java.lang.Object r1) {
            r0 = this;
            t4.l r1 = (p394t4.l) r1
            java.lang.Object r0 = r0.f1595b
            t4.d r0 = (p394t4.d) r0
            r0.getClass()
            return r1
    }

    @Override // com.airbnb.epoxy.g0
    public void d(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.L r1 = (com.apple.android.music.L) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f1595b
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0 = (com.apple.android.music.collection.mediaapi.controller.AlbumPageController) r0
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController.n(r0, r1, r2)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f1594a
            z3.F$c r2 = (z3.F.c) r2
            switch(r0) {
                case 2: goto L13;
                default: goto L7;
            }
        L7:
            java.lang.Object r1 = r1.f1595b
            J4.o1$c r1 = (J4.C1441o1.c) r1
            J4.m4 r1 = r1.f8863a
            int r1 = r1.f8790A
            r2.onPlaybackStateChanged(r1)
            return
        L13:
            java.lang.Object r1 = r1.f1595b
            Uf.l0 r1 = (Uf.l0) r1
            r2.onCues(r1)
            return
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(java.lang.Exception r5) {
            r4 = this;
            int r0 = androidx.credentials.playservices.HiddenActivity.f30545c
            boolean r0 = r5 instanceof p227ke.b
            if (r0 == 0) goto L1c
            java.util.Set<java.lang.Integer> r0 = D2.a.f2539a
            r1 = r5
            ke.b r1 = (p227ke.b) r1
            com.google.android.gms.common.api.Status r1 = r1.f62858a
            int r1 = r1.f52827a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L1c
            java.lang.String r0 = "CREATE_INTERRUPTED"
            goto L1e
        L1c:
            java.lang.String r0 = "CREATE_UNKNOWN"
        L1e:
            java.lang.Object r4 = r4.f1595b
            androidx.credentials.playservices.HiddenActivity r4 = (androidx.credentials.playservices.HiddenActivity) r4
            android.os.ResultReceiver r1 = r4.f30546a
            kotlin.jvm.internal.l.d(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "During create public key credential, fido registration failure: "
            r2.<init>(r3)
            java.lang.String r5 = r5.getMessage()
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            r4.a(r1, r0, r5)
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            com.apple.android.music.I r1 = (com.apple.android.music.I) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f1595b
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r0 = (com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController) r0
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController.f(r0, r1, r2, r3)
            return
    }

    @Override // Ve.g
    public void onSuccess(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f1595b
            com.google.firebase.messaging.FirebaseMessaging r0 = (com.google.firebase.messaging.FirebaseMessaging) r0
            java.lang.Void r1 = (java.lang.Void) r1
            com.google.firebase.messaging.FirebaseMessaging.a(r0, r1)
            return
    }
}
