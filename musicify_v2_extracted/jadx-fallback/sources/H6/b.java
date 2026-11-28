package H6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Dh.e, G6.k, Z3.r, com.airbnb.epoxy.i0, Dh.g, com.airbnb.epoxy.g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6132c;

    public /* synthetic */ b(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f6130a = r2
            r0.f6131b = r1
            r0.f6132c = r3
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r2) {
            r1 = this;
            com.apple.android.medialibrary.results.l r2 = (com.apple.android.medialibrary.results.l) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.getItemCount()
            java.lang.Object r0 = r1.f6131b
            kotlin.jvm.internal.F r0 = (kotlin.jvm.internal.F) r0
            r0.f62969a = r2
            java.lang.Object r1 = r1.f6132c
            java.util.concurrent.Semaphore r1 = (java.util.concurrent.Semaphore) r1
            r1.release()
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r6) {
            r5 = this;
            v6.a r6 = (p434v6.a) r6
            java.lang.Object r0 = r5.f6132c
            java.util.HashMap r0 = (java.util.HashMap) r0
            if (r6 == 0) goto L44
            java.util.HashMap<M6.d, java.util.Vector<v6.a$a>> r1 = r6.f77394a
            java.util.Set r1 = r1.keySet()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L44
            java.lang.Object r5 = r5.f6131b
            java.util.List r5 = (java.util.List) r5
            java.util.Iterator r5 = r5.iterator()
        L1c:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L44
            java.lang.Object r1 = r5.next()
            M6.d r1 = (M6.d) r1
            java.util.Vector r2 = r6.a(r1)
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L1c
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r1 = r1.f12307a
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative r1 = r1.get()
            long r3 = r1.itemID()
            java.lang.String r1 = java.lang.String.valueOf(r3)
            r0.put(r1, r2)
            goto L1c
        L44:
            return r0
    }

    @Override // G6.k
    public void b(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r3) {
            r2 = this;
            java.lang.Object r0 = r2.f6131b
            I6.u r0 = (I6.C1324u) r0
            r0.getClass()
            if (r3 != 0) goto La
            goto L58
        La:
            boolean r1 = r3.a()
            if (r1 == 0) goto L2c
            boolean r1 = r0.f7348i
            if (r1 == 0) goto L17
            r0.f7349j = r3
            return
        L17:
            r0.v(r3)
            Ah.b r0 = r0.f7272d
            boolean r0 = r0.e()
            if (r0 != 0) goto L58
            com.apple.android.medialibrary.results.SVMediaError r3 = r3.f37762b
            java.lang.Object r2 = r2.f6132c
            zh.o r2 = (p522zh.o) r2
            r2.onSuccess(r3)
            return
        L2c:
            int r2 = r3.f37761a
            r1 = 100
            if (r2 <= r1) goto L59
            boolean r2 = r3 instanceof p492y6.a
            if (r2 == 0) goto L45
            y6.a r3 = (p492y6.a) r3
            com.apple.android.medialibrary.utils.DeorphaningException r2 = new com.apple.android.medialibrary.utils.DeorphaningException
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            r3.toString()
            goto L46
        L45:
            r2 = 0
        L46:
            if (r2 == 0) goto L58
            r2.toString()
            com.google.firebase.crashlytics.FirebaseCrashlytics r3 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            if (r3 == 0) goto L58
            com.google.firebase.crashlytics.FirebaseCrashlytics r3 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r3.recordException(r2)
        L58:
            return
        L59:
            r1 = 1
            if (r2 == r1) goto L93
            r1 = 2
            if (r2 == r1) goto L8d
            r1 = 3
            if (r2 == r1) goto L87
            r1 = 5
            if (r2 == r1) goto L81
            switch(r2) {
                case 60: goto L7b;
                case 61: goto L75;
                case 62: goto L6f;
                case 63: goto L69;
                default: goto L68;
            }
        L68:
            goto L98
        L69:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.TASTES_INITIALIZED
            r0.w(r2)
            goto L98
        L6f:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.LYRICS_INITIALIZED
            r0.w(r2)
            goto L98
        L75:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.CONTAINERS_INITIALIZED
            r0.w(r2)
            goto L98
        L7b:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ITEMS_INITIALIZED
            r0.w(r2)
            goto L98
        L81:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS
            r0.w(r2)
            goto L98
        L87:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS
            r0.w(r2)
            goto L98
        L8d:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIAL_IMPORT_IN_PROGRESS
            r0.w(r2)
            goto L98
        L93:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.VALIDATING
            r0.w(r2)
        L98:
            r0.x(r3)
            return
    }

    @Override // Z3.r
    public Z3.InterfaceC2806n[] createExtractors() {
            r2 = this;
            java.lang.Object r0 = r2.f6131b
            R3.n r0 = (R3.C1864n) r0
            w4.e r1 = r0.f16771c
            java.lang.Object r2 = r2.f6132c
            z3.r r2 = (p509z3.r) r2
            boolean r1 = r1.a(r2)
            if (r1 == 0) goto L1c
            w4.k r1 = new w4.k
            w4.e r0 = r0.f16771c
            w4.n r2 = r0.c(r2)
            r1.<init>(r2)
            goto L21
        L1c:
            R3.n$b r1 = new R3.n$b
            r1.<init>(r2)
        L21:
            r2 = 1
            Z3.n[] r2 = new Z3.InterfaceC2806n[r2]
            r0 = 0
            r2[r0] = r1
            return r2
    }

    @Override // com.airbnb.epoxy.g0
    public void d(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f6130a
            switch(r0) {
                case 5: goto L15;
                default: goto L5;
            }
        L5:
            com.apple.android.music.v1 r2 = (com.apple.android.music.v1) r2
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            java.lang.Object r0 = r1.f6132c
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0 = (com.apple.android.music.collection.mediaapi.controller.AlbumPageController) r0
            java.lang.Object r1 = r1.f6131b
            java.lang.String r1 = (java.lang.String) r1
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController.B(r1, r0, r2, r3)
            return
        L15:
            com.apple.android.music.M0 r2 = (com.apple.android.music.M0) r2
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            java.lang.Object r0 = r1.f6132c
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            java.lang.Object r1 = r1.f6131b
            androidx.lifecycle.K r1 = (androidx.lifecycle.K) r1
            com.apple.android.music.listennow.ListenNowEpoxyController.z(r1, r0, r2, r3)
            return
    }

    @Override // com.airbnb.epoxy.i0
    public void g(com.airbnb.epoxy.AbstractC3245w r8, java.lang.Object r9, int r10) {
            r7 = this;
            com.apple.android.music.D1 r8 = (com.apple.android.music.D1) r8
            com.airbnb.epoxy.l$a r9 = (com.airbnb.epoxy.AbstractC3235l.a) r9
            if (r10 != 0) goto L4b
            r8 = 0
            if (r9 == 0) goto Lc
            androidx.databinding.ViewDataBinding r9 = r9.f37500a
            goto Ld
        Lc:
            r9 = r8
        Ld:
            boolean r10 = r9 instanceof p338q8.Ge
            if (r10 == 0) goto L14
            q8.Ge r9 = (p338q8.Ge) r9
            goto L15
        L14:
            r9 = r8
        L15:
            if (r9 == 0) goto L4b
            r10 = 2131363718(0x7f0a0786, float:1.8347253E38)
            android.view.View r0 = r9.f30564d
            java.lang.Object r10 = r0.getTag(r10)
            boolean r0 = r10 instanceof java.lang.Integer
            if (r0 == 0) goto L27
            r8 = r10
            java.lang.Integer r8 = (java.lang.Integer) r8
        L27:
            if (r8 == 0) goto L2f
            int r8 = r8.intValue()
        L2d:
            r2 = r8
            goto L31
        L2f:
            r8 = -1
            goto L2d
        L31:
            java.lang.Object r8 = r7.f6131b
            r0 = r8
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            java.lang.String r4 = r0.getId()
            java.lang.String r3 = "ShelfItem"
            r5 = 0
            android.view.View r1 = r9.f30564d
            r6 = 96
            com.apple.android.music.metrics.c.c(r0, r1, r2, r3, r4, r5, r6)
            java.lang.Object r7 = r7.f6132c
            X8.m0 r7 = (X8.m0) r7
            r7.getClass()
        L4b:
            return
    }
}
