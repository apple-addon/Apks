package com.apple.android.music.settings.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f49200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.settings.fragment.e f49201b;

    public i(com.apple.android.music.settings.fragment.e r1, java.util.ArrayList r2) {
            r0 = this;
            r0.<init>()
            r0.f49201b = r1
            r0.f49200a = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r9 = this;
            java.util.ArrayList r0 = r9.f49200a
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2b
            java.lang.Object r1 = r0.next()
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            com.apple.android.music.settings.fragment.e r2 = r9.f49201b
            android.content.Context r2 = r2.getContext()
            android.content.Context r3 = r2.getApplicationContext()
            long r4 = r1.getPersistentId()
            int r6 = r1.getContentType()
            r8 = 0
            java.lang.String r7 = "deleteLocalFilesForSelectedItems"
            p379s8.j.b(r3, r4, r6, r7, r8)
            goto L6
        L2b:
            return
    }
}
