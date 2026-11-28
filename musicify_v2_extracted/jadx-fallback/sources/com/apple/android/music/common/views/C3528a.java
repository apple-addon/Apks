package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3528a implements p398t8.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.Set<p398t8.d> f42548b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.ref.WeakReference<com.apple.android.music.common.SwipingAddDownloadStateButton> f42549a;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C0510a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f42550a = null;

        static {
                t8.d[] r0 = p398t8.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                t8.d r1 = p398t8.d.SERVICE_PAUSED     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                t8.d r1 = p398t8.d.SERVICE_CANCEL_ALL     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                t8.d r1 = p398t8.d.SERVICE_COMPLETE_ALL     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                t8.d r1 = p398t8.d.SERVICE_OUT_OF_STORAGE     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                t8.d r1 = p398t8.d.CANCEL     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                t8.d r1 = p398t8.d.COMPLETE     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                t8.d r1 = p398t8.d.START     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                t8.d r1 = p398t8.d.IDLE     // Catch: java.lang.NoSuchFieldError -> L50
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                t8.d r1 = p398t8.d.REQUEST_RECEIVED     // Catch: java.lang.NoSuchFieldError -> L5a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5a
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5a
            L5a:
                t8.d r1 = p398t8.d.ERROR     // Catch: java.lang.NoSuchFieldError -> L64
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L64
                r2 = 10
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L64
            L64:
                com.apple.android.music.common.views.C3528a.C0510a.f42550a = r0
                return
        }
    }

    static {
            t8.d r0 = p398t8.d.SERVICE_CANCEL_ALL
            t8.d r1 = p398t8.d.SERVICE_COMPLETE_ALL
            t8.d r2 = p398t8.d.SERVICE_OUT_OF_STORAGE
            t8.d r3 = p398t8.d.SERVICE_PAUSED
            t8.d[] r0 = new p398t8.d[]{r0, r1, r2, r3}
            java.util.Set r0 = p042bi.n.q0(r0)
            com.apple.android.music.common.views.C3528a.f42548b = r0
            return
    }

    public C3528a(java.lang.ref.WeakReference<com.apple.android.music.common.SwipingAddDownloadStateButton> r1) {
            r0 = this;
            r0.<init>()
            r0.f42549a = r1
            return
    }

    public final void a() {
            r3 = this;
            java.lang.ref.WeakReference<com.apple.android.music.common.SwipingAddDownloadStateButton> r3 = r3.f42549a
            java.lang.Object r3 = r3.get()
            com.apple.android.music.common.SwipingAddDownloadStateButton r3 = (com.apple.android.music.common.SwipingAddDownloadStateButton) r3
            if (r3 != 0) goto Lb
            goto L27
        Lb:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r3.getItem()
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r3.l(r0, r1)
            boolean r1 = r0 instanceof com.apple.android.music.mediaapi.models.Album
            if (r1 == 0) goto L28
            android.os.Handler r0 = r3.getHandler()
            if (r0 == 0) goto L27
            com.apple.android.music.commerce.fragments.L r1 = new com.apple.android.music.commerce.fragments.L
            r2 = 1
            r1.<init>(r3, r2)
            r0.post(r1)
        L27:
            return
        L28:
            com.apple.android.music.download.controller.a r1 = com.apple.android.music.download.controller.a.f43025a
            r1.getClass()
            int r0 = com.apple.android.music.download.controller.a.i(r0)
            r3.setNewState(r0)
            return
    }

    @Override // p398t8.c
    public final java.lang.String getIdForDownloadProgress() {
            r0 = this;
            java.lang.ref.WeakReference<com.apple.android.music.common.SwipingAddDownloadStateButton> r0 = r0.f42549a
            java.lang.Object r0 = r0.get()
            com.apple.android.music.common.SwipingAddDownloadStateButton r0 = (com.apple.android.music.common.SwipingAddDownloadStateButton) r0
            if (r0 == 0) goto L15
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getItem()
            if (r0 == 0) goto L15
            java.lang.Long r0 = r0.getPersistentId()
            goto L16
        L15:
            r0 = 0
        L16:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
    }

    @Override // p398t8.c
    public final void onDownloadProgressChanged(float r3) {
            r2 = this;
            java.lang.ref.WeakReference<com.apple.android.music.common.SwipingAddDownloadStateButton> r2 = r2.f42549a
            java.lang.Object r2 = r2.get()
            com.apple.android.music.common.SwipingAddDownloadStateButton r2 = (com.apple.android.music.common.SwipingAddDownloadStateButton) r2
            if (r2 == 0) goto Lf
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r2.getItem()
            goto L10
        Lf:
            r0 = 0
        L10:
            if (r0 != 0) goto L13
            return
        L13:
            r0.getTitle()
            r0.getPersistentId()
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            java.util.Objects.toString(r1)
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L2d
            java.lang.Float r1 = java.lang.Float.valueOf(r3)
            r0.setDownloadProgress(r1)
        L2d:
            androidx.databinding.ViewDataBinding r2 = r2.getBinding()
            if (r2 == 0) goto L3c
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            r0 = 343(0x157, float:4.8E-43)
            r2.j0(r0, r3)
        L3c:
            return
    }

    @Override // p398t8.c
    public final void onDownloadStateChanged(p398t8.b r9, p398t8.d r10) {
            r8 = this;
            java.lang.String r0 = "newState"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.ref.WeakReference<com.apple.android.music.common.SwipingAddDownloadStateButton> r0 = r8.f42549a
            java.lang.Object r1 = r0.get()
            com.apple.android.music.common.SwipingAddDownloadStateButton r1 = (com.apple.android.music.common.SwipingAddDownloadStateButton) r1
            if (r1 != 0) goto L11
            goto L183
        L11:
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r1.getItem()
            if (r2 == 0) goto L1a
            r2.getPersistentId()
        L1a:
            r10.toString()
            t8.d r3 = p398t8.d.SERVICE_DOWNLOAD_NUMBER_UPDATE
            if (r10 != r3) goto L23
            goto L183
        L23:
            r3 = 3
            r4 = 2
            r5 = 1
            if (r9 == 0) goto L8e
            r9.getId()
            if (r2 == 0) goto L30
            r2.getPersistentId()
        L30:
            java.util.Objects.toString(r10)
            if (r2 == 0) goto L183
            java.lang.Long r1 = r2.getPersistentId()
            if (r1 != 0) goto L3d
            goto L183
        L3d:
            long r1 = r1.longValue()
            long r6 = r9.f76163c
            int r9 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r9 != 0) goto L183
            t8.d r9 = p398t8.d.CANCEL
            if (r10 != r9) goto L4f
            r8.a()
            return
        L4f:
            java.util.Objects.toString(r10)
            java.lang.Object r8 = r0.get()
            com.apple.android.music.common.SwipingAddDownloadStateButton r8 = (com.apple.android.music.common.SwipingAddDownloadStateButton) r8
            if (r8 != 0) goto L5c
            goto L183
        L5c:
            int[] r9 = com.apple.android.music.common.views.C3528a.C0510a.f42550a
            int r0 = r10.ordinal()
            r9 = r9[r0]
            switch(r9) {
                case 5: goto L8a;
                case 6: goto L77;
                case 7: goto L73;
                case 8: goto L73;
                case 9: goto L6f;
                case 10: goto L6b;
                default: goto L67;
            }
        L67:
            r10.toString()
            return
        L6b:
            r8.setNewState(r5)
            return
        L6f:
            r8.f()
            return
        L73:
            r8.setNewState(r4)
            return
        L77:
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r8.getItem()
            if (r9 == 0) goto L86
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r9 = r9.getLibraryAttributes()
            if (r9 == 0) goto L86
            r9.setDownloaded(r5)
        L86:
            r8.setNewState(r3)
            return
        L8a:
            r8.setNewState(r5)
            return
        L8e:
            if (r2 == 0) goto L183
            java.util.Set<t8.d> r9 = com.apple.android.music.common.views.C3528a.f42548b
            boolean r9 = r9.contains(r10)
            if (r9 == 0) goto L183
            int[] r9 = com.apple.android.music.common.views.C3528a.C0510a.f42550a
            int r0 = r10.ordinal()
            r9 = r9[r0]
            r0 = 4
            if (r9 == r5) goto Lb1
            if (r9 == r4) goto Lad
            if (r9 == r3) goto Lad
            if (r9 == r0) goto Lad
            r10.toString()
            return
        Lad:
            r8.a()
            return
        Lb1:
            r2.getTitle()
            r2.getPersistentId()
            com.apple.android.music.download.controller.a.f()
            java.lang.Long r8 = r2.getPersistentId()
            r9 = 0
            if (r8 == 0) goto Le4
            java.lang.String r8 = r8.toString()
            if (r8 == 0) goto Le4
            java.lang.ref.WeakReference<t8.e> r10 = r1.f40669f
            if (r10 == 0) goto Ldc
            java.lang.Object r10 = r10.get()
            t8.e r10 = (p398t8.e) r10
            if (r10 == 0) goto Ldc
            boolean r8 = r10.c(r8)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            goto Ldd
        Ldc:
            r8 = 0
        Ldd:
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            boolean r8 = kotlin.jvm.internal.l.c(r8, r10)
            goto Le5
        Le4:
            r8 = r9
        Le5:
            java.lang.ref.WeakReference<t8.e> r10 = r1.f40669f
            if (r10 == 0) goto L10c
            java.lang.Object r10 = r10.get()
            t8.e r10 = (p398t8.e) r10
            if (r10 == 0) goto L10c
            java.lang.Long r6 = r2.getPersistentId()
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.util.HashMap<java.lang.String, t8.d> r10 = r10.f76166a
            java.lang.Object r10 = r10.get(r6)
            t8.d r10 = (p398t8.d) r10
            if (r10 == 0) goto L10c
            t8.d r6 = p398t8.d.ERROR
            if (r10 == r6) goto L10b
            t8.d r6 = p398t8.d.CANCEL
            if (r10 != r6) goto L10c
        L10b:
            r8 = r9
        L10c:
            java.lang.ref.WeakReference<t8.e> r10 = r1.f40669f
            if (r10 == 0) goto L128
            java.lang.Object r10 = r10.get()
            t8.e r10 = (p398t8.e) r10
            if (r10 == 0) goto L128
            java.lang.Long r6 = r2.getPersistentId()
            java.lang.String r6 = java.lang.String.valueOf(r6)
            boolean r10 = r10.b(r6)
            if (r10 != r5) goto L128
            r10 = r5
            goto L129
        L128:
            r10 = r9
        L129:
            r2.getTitle()
            r2.getPersistentId()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r2.getLibraryAttributes()
            if (r6 == 0) goto L138
            r6.getInMyLibrary()
        L138:
            int r6 = com.apple.android.music.common.SwipingAddDownloadStateButton.f40662L
            if (r8 == 0) goto L150
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r8 = r2.getLibraryAttributes()
            if (r8 == 0) goto L14c
            boolean r8 = r8.getInMyLibrary()
            if (r8 != r5) goto L14c
            r1.setNewState(r3)
            goto L17e
        L14c:
            r1.setNewState(r9)
            goto L17e
        L150:
            if (r10 == 0) goto L16b
            r1.setNewState(r4)
            java.lang.Long r8 = r2.getPersistentId()
            java.lang.String r8 = java.lang.String.valueOf(r8)
            float r8 = com.apple.android.music.download.controller.a.g(r8)
            r10 = 0
            int r10 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r10 <= 0) goto L167
            r5 = r9
        L167:
            r1.l(r2, r8)
            goto L17e
        L16b:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r8 = r2.getLibraryAttributes()
            if (r8 == 0) goto L17b
            boolean r8 = r8.getInMyLibrary()
            if (r8 != r5) goto L17b
            r1.setNewState(r5)
            goto L17e
        L17b:
            r1.setNewState(r9)
        L17e:
            if (r5 == 0) goto L183
            r1.setNewState(r0)
        L183:
            return
    }

    @Override // p398t8.c
    public final boolean shouldReceiveDownloadProgress() {
            r4 = this;
            java.lang.ref.WeakReference<com.apple.android.music.common.SwipingAddDownloadStateButton> r4 = r4.f42549a
            java.lang.Object r4 = r4.get()
            com.apple.android.music.common.SwipingAddDownloadStateButton r4 = (com.apple.android.music.common.SwipingAddDownloadStateButton) r4
            if (r4 == 0) goto Lf
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.getItem()
            goto L10
        Lf:
            r4 = 0
        L10:
            r0 = 0
            if (r4 == 0) goto L1f
            java.lang.Long r2 = r4.getPersistentId()
            if (r2 == 0) goto L1f
            long r2 = r2.longValue()
            goto L20
        L1f:
            r2 = r0
        L20:
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L26
            r0 = 1
            goto L27
        L26:
            r0 = 0
        L27:
            if (r4 == 0) goto L2c
            r4.getTitle()
        L2c:
            if (r4 == 0) goto L31
            r4.getPersistentId()
        L31:
            return r0
    }
}
