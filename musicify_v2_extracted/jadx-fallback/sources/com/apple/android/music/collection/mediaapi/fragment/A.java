package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A implements p398t8.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.B f38590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f38591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f38592c;

    public A(com.apple.android.music.collection.mediaapi.fragment.B r1, java.lang.String r2, long r3) {
            r0 = this;
            r0.<init>()
            r0.f38590a = r1
            r0.f38591b = r2
            r0.f38592c = r3
            return
    }

    @Override // p398t8.c
    public final java.lang.String getIdForDownloadProgress() {
            r2 = this;
            long r0 = r2.f38592c
            java.lang.String r2 = java.lang.String.valueOf(r0)
            return r2
    }

    @Override // p398t8.c
    public final void onDownloadProgressChanged(float r7) {
            r6 = this;
            com.apple.android.music.collection.mediaapi.fragment.B r0 = r6.f38590a
            com.apple.android.music.common.BaseViewModel r1 = r0.f38660a
            java.lang.String r6 = r6.f38591b
            java.util.Set r6 = r1.getItemIndexesById(r6)
            if (r6 == 0) goto L6e
            r1 = r6
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L13:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L6e
            java.lang.Object r2 = r1.next()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            com.apple.android.music.common.BaseViewModel r3 = r0.f38660a
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.getItemAtPos(r2)
            if (r3 == 0) goto L2e
            r3.getTitle()
        L2e:
            if (r3 == 0) goto L33
            r3.getPersistentId()
        L33:
            if (r3 == 0) goto L13
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r3.getLibraryAttributes()
            if (r4 == 0) goto L51
            boolean r4 = r4.isDownloaded()
            r5 = 1
            if (r4 != r5) goto L51
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r3.getAttributes()
            if (r4 == 0) goto L68
            r5 = 0
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r4.setDownloadProgress(r5)
            goto L68
        L51:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r3.getLibraryAttributes()
            if (r4 == 0) goto L5b
            r5 = 2
            r4.setActionButtonState(r5)
        L5b:
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r3.getAttributes()
            if (r4 == 0) goto L68
            java.lang.Float r5 = java.lang.Float.valueOf(r7)
            r4.setDownloadProgress(r5)
        L68:
            com.apple.android.music.common.BaseViewModel r4 = r0.f38660a
            r4.updateItemWithDownloadStateInViewModel(r3, r2)
            goto L13
        L6e:
            java.util.Collection r6 = (java.util.Collection) r6
            if (r6 == 0) goto L7e
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L79
            goto L7e
        L79:
            com.apple.android.music.common.BaseViewModel r6 = r0.f38660a
            r6.refreshData()
        L7e:
            return
    }

    @Override // p398t8.c
    public final void onDownloadStateChanged(p398t8.b r1, p398t8.d r2) {
            r0 = this;
            return
    }

    @Override // p398t8.c
    public final boolean shouldReceiveDownloadProgress() {
            r0 = this;
            r0 = 1
            return r0
    }
}
