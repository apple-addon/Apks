package com.apple.android.music.common.actionsheet;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC3412d implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f40928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f40929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f40930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f40931d;

    public ViewOnClickListenerC3412d(java.lang.String r1, long r2, com.apple.android.music.mediaapi.models.MediaEntity r4, int r5) {
            r0 = this;
            r0.<init>()
            r0.f40928a = r1
            r0.f40929b = r2
            r0.f40930c = r4
            r0.f40931d = r5
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r5) {
            r4 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r4.f40930c
            if (r5 != 0) goto L5
            goto L12
        L5:
            r0 = 0
            com.apple.android.music.model.CollectionItemView r5 = r5.toCollectionItemView(r0)
            com.apple.android.music.model.BaseContentItem r5 = (com.apple.android.music.model.BaseContentItem) r5
            boolean r0 = F9.o.s(r5)
            if (r0 != 0) goto L13
        L12:
            return
        L13:
            D9.i r0 = new D9.i
            java.lang.String r1 = r4.f40928a
            long r2 = r4.f40929b
            r0.<init>(r1, r2, r5)
            int r4 = r4.f40931d
            r0.f2834f = r4
            r0.d()
            return
    }
}
