package C2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Ve.InterfaceC2603f, Tf.e, Dh.e, com.airbnb.epoxy.e0, Ve.g, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1598a;

    public /* synthetic */ d(java.lang.Object r1) {
            r0 = this;
            r0.f1598a = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f1598a
            com.apple.android.music.browse.TopChartViewModel r0 = (com.apple.android.music.browse.TopChartViewModel) r0
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            com.apple.android.music.browse.TopChartViewModel.b(r0, r1)
            return
    }

    @Override // Tf.e
    public java.lang.Object apply(java.lang.Object r3) {
            r2 = this;
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            int r0 = J4.AbstractServiceC1423k3.f8673k
            java.lang.Object r2 = r2.f1598a
            J4.k3 r2 = (J4.AbstractServiceC1423k3) r2
            r2.getClass()
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L22
            boolean r3 = J4.C1413i3.d(r3)
            if (r3 == 0) goto L22
            android.os.Handler r3 = r2.f8675c
            Gf.A r0 = new Gf.A
            r1 = 2
            r0.<init>(r2, r1)
            r3.post(r0)
        L22:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            return r2
    }

    @Override // com.airbnb.epoxy.e0
    public void i(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, android.view.View r3, int r4) {
            r0 = this;
            com.apple.android.music.k0 r1 = (com.apple.android.music.C3613k0) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f1598a
            com.apple.android.music.library2.LibraryEditEpoxyController r0 = (com.apple.android.music.library2.LibraryEditEpoxyController) r0
            com.apple.android.music.library2.LibraryEditEpoxyController.c(r0, r1, r2, r3, r4)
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
            java.lang.Object r4 = r4.f1598a
            androidx.credentials.playservices.HiddenActivity r4 = (androidx.credentials.playservices.HiddenActivity) r4
            android.os.ResultReceiver r1 = r4.f30546a
            kotlin.jvm.internal.l.d(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "During save password, found password failure response from one tap "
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
            com.apple.android.music.o1 r1 = (com.apple.android.music.o1) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f1598a
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0 = (com.apple.android.music.collection.mediaapi.controller.AlbumPageController) r0
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController.w(r0, r1, r2, r3)
            return
    }

    @Override // Ve.g
    public void onSuccess(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f1598a
            com.google.firebase.messaging.FirebaseMessaging r0 = (com.google.firebase.messaging.FirebaseMessaging) r0
            ie.a r1 = (p186ie.C5063a) r1
            com.google.firebase.messaging.FirebaseMessaging.i(r0, r1)
            return
    }
}
