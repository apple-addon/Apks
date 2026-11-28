package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3338z implements p398t8.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.B f39335a;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39336a = null;

        static {
                t8.d[] r0 = p398t8.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                t8.d r1 = p398t8.d.START     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                t8.d r1 = p398t8.d.CANCEL     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                t8.d r1 = p398t8.d.ERROR     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                t8.d r1 = p398t8.d.COMPLETE     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                t8.d r1 = p398t8.d.SERVICE_CANCEL_ALL     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                t8.d r1 = p398t8.d.SERVICE_COMPLETE_ALL     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                t8.d r1 = p398t8.d.SERVICE_OUT_OF_STORAGE     // Catch: java.lang.NoSuchFieldError -> L46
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
                com.apple.android.music.collection.mediaapi.fragment.C3338z.a.f39336a = r0
                return
        }
    }

    public C3338z(com.apple.android.music.collection.mediaapi.fragment.B r1) {
            r0 = this;
            r0.<init>()
            r0.f39335a = r1
            return
    }

    @Override // p398t8.c
    public final java.lang.String getIdForDownloadProgress() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p398t8.c
    public final void onDownloadProgressChanged(float r1) {
            r0 = this;
            return
    }

    @Override // p398t8.c
    public final void onDownloadStateChanged(p398t8.b r13, p398t8.d r14) {
            r12 = this;
            java.lang.String r0 = "newState"
            kotlin.jvm.internal.l.g(r14, r0)
            if (r13 == 0) goto La
            r13.getId()
        La:
            com.apple.android.music.collection.mediaapi.fragment.B r12 = r12.f39335a
            com.apple.android.music.common.BaseViewModel r0 = r12.f38660a
            r0.getPersistentId()
            r14.toString()
            t8.d r0 = p398t8.d.SERVICE_CANCEL_ALL
            r1 = 0
            if (r14 == r0) goto L1d5
            t8.d r0 = p398t8.d.SERVICE_COMPLETE_ALL
            if (r14 == r0) goto L1d5
            t8.d r0 = p398t8.d.SERVICE_OUT_OF_STORAGE
            if (r14 != r0) goto L23
            goto L1d5
        L23:
            if (r13 == 0) goto L1d4
            boolean r0 = r13.f76161a
            r2 = 1
            r3 = 2
            r4 = 3
            if (r0 == 0) goto L41
            com.apple.android.music.common.BaseViewModel r0 = r12.f38660a
            java.lang.String r5 = r13.getId()
            java.lang.String r6 = "getId(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            long r5 = java.lang.Long.parseLong(r5)
            boolean r0 = r0.isCurrentCollection(r5)
            if (r0 != 0) goto L4d
        L41:
            com.apple.android.music.common.BaseViewModel r0 = r12.f38660a
            java.lang.String r5 = r13.getId()
            boolean r0 = r0.isCurrentCollection(r5)
            if (r0 == 0) goto Lef
        L4d:
            int[] r13 = com.apple.android.music.collection.mediaapi.fragment.C3338z.a.f39336a
            int r14 = r14.ordinal()
            r13 = r13[r14]
            switch(r13) {
                case 1: goto Lc3;
                case 2: goto Lac;
                case 3: goto Lac;
                case 4: goto L65;
                case 5: goto L5a;
                case 6: goto L5a;
                case 7: goto L5a;
                default: goto L58;
            }
        L58:
            goto L1d4
        L5a:
            com.apple.android.music.common.BaseViewModel r13 = r12.f38660a
            r13.reloadData(r1)
            com.apple.android.music.common.BaseViewModel r12 = r12.f38660a
            r12.invalidateOptionsMenu()
            return
        L65:
            com.apple.android.music.common.BaseViewModel r13 = r12.f38660a
            com.apple.android.music.mediaapi.models.MediaEntity r13 = r13.getData()
            if (r13 == 0) goto L76
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r13 = r13.getLibraryAttributes()
            if (r13 == 0) goto L76
            r13.setDownloaded(r2)
        L76:
            com.apple.android.music.common.BaseViewModel r13 = r12.f38660a
            com.apple.android.music.mediaapi.models.MediaEntity r13 = r13.getData()
            if (r13 == 0) goto L87
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r13 = r13.getLibraryAttributes()
            if (r13 == 0) goto L87
            r13.setActionButtonState(r4)
        L87:
            com.apple.android.music.common.BaseViewModel r13 = r12.f38660a
            com.apple.android.music.mediaapi.models.MediaEntity r13 = r13.getData()
            r14 = 0
            if (r13 == 0) goto L95
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r13 = r13.getLibraryAttributes()
            goto L96
        L95:
            r13 = r14
        L96:
            boolean r0 = r13 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r0 == 0) goto L9d
            r14 = r13
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r14 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r14
        L9d:
            if (r14 == 0) goto La6
            int r13 = r14.getLibraryItemCount()
            r14.setDownloadedItemCount(r13)
        La6:
            com.apple.android.music.common.BaseViewModel r12 = r12.f38660a
            r12.reloadData(r1)
            return
        Lac:
            com.apple.android.music.common.BaseViewModel r13 = r12.f38660a
            com.apple.android.music.mediaapi.models.MediaEntity r13 = r13.getData()
            if (r13 == 0) goto Lbd
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r13 = r13.getLibraryAttributes()
            if (r13 == 0) goto Lbd
            r13.setDownloaded(r1)
        Lbd:
            com.apple.android.music.common.BaseViewModel r12 = r12.f38660a
            r12.reloadData(r1)
            return
        Lc3:
            com.apple.android.music.common.BaseViewModel r13 = r12.f38660a
            com.apple.android.music.mediaapi.models.MediaEntity r13 = r13.getData()
            if (r13 == 0) goto Ld4
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r13 = r13.getLibraryAttributes()
            if (r13 == 0) goto Ld4
            r13.setActionButtonState(r3)
        Ld4:
            com.apple.android.music.common.BaseViewModel r13 = r12.f38660a
            com.apple.android.music.mediaapi.models.MediaEntity r13 = r13.getData()
            boolean r13 = r13 instanceof com.apple.android.music.mediaapi.models.Album
            if (r13 == 0) goto Le4
            com.apple.android.music.common.BaseViewModel r13 = r12.f38660a
            r13.refreshData()
            goto Le9
        Le4:
            com.apple.android.music.common.BaseViewModel r13 = r12.f38660a
            r13.refreshData()
        Le9:
            com.apple.android.music.common.BaseViewModel r12 = r12.f38660a
            r12.invalidateOptionsMenu()
            return
        Lef:
            com.apple.android.music.common.BaseViewModel r0 = r12.f38660a
            java.lang.String r13 = r13.getId()
            java.util.Set r13 = r0.getItemIndexesById(r13)
            if (r13 == 0) goto L1c4
            r0 = r13
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L102:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L1c4
            java.lang.Object r5 = r0.next()
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            com.apple.android.music.common.BaseViewModel r6 = r12.f38660a
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r6.getItemAtPos(r5)
            if (r6 == 0) goto L102
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r6.getLibraryAttributes()
            if (r7 != 0) goto L132
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r7 = new com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            java.lang.Long r8 = r6.getPersistentId()
            if (r8 == 0) goto L12d
            long r8 = r8.longValue()
            goto L12f
        L12d:
            r8 = 0
        L12f:
            r7.<init>(r8)
        L132:
            r6.setLibraryAttributes(r7)
            java.lang.String r7 = r6.getId()
            java.lang.Long r8 = r6.getPersistentId()
            int[] r9 = com.apple.android.music.collection.mediaapi.fragment.C3338z.a.f39336a
            int r10 = r14.ordinal()
            r9 = r9[r10]
            r10 = 8
            if (r9 == r2) goto L1a5
            if (r9 == r3) goto L183
            if (r9 == r4) goto L183
            r11 = 4
            if (r9 == r11) goto L161
            if (r9 == r10) goto L157
            r7 = 9
            if (r9 == r7) goto L157
            goto L1bd
        L157:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r6.getLibraryAttributes()
            if (r7 == 0) goto L1bd
            r7.setActionButtonState(r10)
            goto L1bd
        L161:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r9 = r6.getLibraryAttributes()
            if (r9 == 0) goto L16a
            r9.setDownloaded(r2)
        L16a:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r9 = r6.getLibraryAttributes()
            if (r9 == 0) goto L173
            r9.setActionButtonState(r4)
        L173:
            if (r7 == 0) goto L1bd
            if (r8 == 0) goto L1bd
            long r8 = r8.longValue()
            t8.c r7 = com.apple.android.music.collection.mediaapi.fragment.B.a(r12, r7, r8)
            com.apple.android.music.download.controller.a.u(r7)
            goto L1bd
        L183:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r9 = r6.getLibraryAttributes()
            if (r9 == 0) goto L18c
            r9.setDownloaded(r1)
        L18c:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r9 = r6.getLibraryAttributes()
            if (r9 == 0) goto L195
            r9.setActionButtonState(r2)
        L195:
            if (r7 == 0) goto L1bd
            if (r8 == 0) goto L1bd
            long r8 = r8.longValue()
            t8.c r7 = com.apple.android.music.collection.mediaapi.fragment.B.a(r12, r7, r8)
            com.apple.android.music.download.controller.a.u(r7)
            goto L1bd
        L1a5:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r9 = r6.getLibraryAttributes()
            if (r9 == 0) goto L1ae
            r9.setActionButtonState(r10)
        L1ae:
            if (r7 == 0) goto L1bd
            if (r8 == 0) goto L1bd
            long r8 = r8.longValue()
            t8.c r7 = com.apple.android.music.collection.mediaapi.fragment.B.a(r12, r7, r8)
            com.apple.android.music.download.controller.a.q(r7)
        L1bd:
            com.apple.android.music.common.BaseViewModel r7 = r12.f38660a
            r7.updateItemWithDownloadStateInViewModel(r6, r5)
            goto L102
        L1c4:
            java.util.Collection r13 = (java.util.Collection) r13
            if (r13 == 0) goto L1d4
            boolean r13 = r13.isEmpty()
            if (r13 == 0) goto L1cf
            goto L1d4
        L1cf:
            com.apple.android.music.common.BaseViewModel r12 = r12.f38660a
            r12.refreshData()
        L1d4:
            return
        L1d5:
            r14.toString()
            com.apple.android.music.common.BaseViewModel r13 = r12.f38660a
            r13.reloadData(r1)
            com.apple.android.music.common.BaseViewModel r12 = r12.f38660a
            r12.invalidateOptionsMenu()
            return
    }

    @Override // p398t8.c
    public final boolean shouldReceiveDownloadProgress() {
            r0 = this;
            r0 = 0
            return r0
    }
}
