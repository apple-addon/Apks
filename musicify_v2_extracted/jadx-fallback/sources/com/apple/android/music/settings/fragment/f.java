package com.apple.android.music.settings.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends com.apple.android.music.model.BaseContentItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Long f49196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.settings.fragment.e f49197b;

    public f(com.apple.android.music.settings.fragment.e r1, java.lang.Long r2) {
            r0 = this;
            r0.f49197b = r1
            r0.f49196a = r2
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final java.lang.String getSecondarySubTitle() {
            r5 = this;
            com.apple.android.music.settings.fragment.e r0 = r5.f49197b
            android.content.Context r0 = r0.getContext()
            java.lang.Long r5 = r5.f49196a
            long r1 = r5.longValue()
            r3 = 1024(0x400, double:5.06E-321)
            long r1 = r1 * r3
            java.lang.String r5 = android.text.format.Formatter.formatFileSize(r0, r1)
            return r5
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final java.lang.String getTitle() {
            r1 = this;
            com.apple.android.music.settings.fragment.e r1 = r1.f49197b
            r0 = 2132018312(0x7f140488, float:1.9674927E38)
            java.lang.String r1 = r1.getString(r0)
            return r1
    }
}
