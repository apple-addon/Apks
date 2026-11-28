package com.apple.android.music.download;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends com.apple.android.music.download.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.download.d f43002a;

    public c(com.apple.android.music.download.d r1) {
            r0 = this;
            r0.f43002a = r1
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final java.lang.String getTitle() {
            r1 = this;
            boolean r0 = com.apple.android.music.download.controller.a.m()
            com.apple.android.music.download.d r1 = r1.f43002a
            if (r0 != 0) goto L1d
            boolean r0 = com.apple.android.music.download.controller.a.l()
            if (r0 != 0) goto Lf
            goto L1d
        Lf:
            android.content.Context r1 = r1.f43041c
            android.content.res.Resources r1 = r1.getResources()
            r0 = 2132019126(0x7f1407b6, float:1.9676578E38)
            java.lang.String r1 = r1.getString(r0)
            return r1
        L1d:
            android.content.Context r1 = r1.f43041c
            android.content.res.Resources r1 = r1.getResources()
            r0 = 2132019387(0x7f1408bb, float:1.9677107E38)
            java.lang.String r1 = r1.getString(r0)
            return r1
    }
}
