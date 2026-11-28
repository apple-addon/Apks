package com.apple.android.music.common.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class z extends com.apple.android.music.model.BaseCollectionItemView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f41342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.activity.y f41343b;

    public z(com.apple.android.music.common.activity.y r1, boolean r2) {
            r0 = this;
            r0.f41343b = r1
            r0.f41342a = r2
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final java.lang.String getDescription() {
            r2 = this;
            r0 = 2132017623(0x7f1401d7, float:1.967353E38)
            com.apple.android.music.common.activity.y r1 = r2.f41343b
            java.lang.String r0 = r1.getString(r0)
            boolean r2 = r2.f41342a
            if (r2 == 0) goto L15
            r2 = 2132019390(0x7f1408be, float:1.9677114E38)
            java.lang.String r2 = r1.getString(r2)
            return r2
        L15:
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final java.lang.String getLabel() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final java.lang.String getTitle() {
            r2 = this;
            r0 = 2132017624(0x7f1401d8, float:1.9673532E38)
            com.apple.android.music.common.activity.y r1 = r2.f41343b
            java.lang.String r0 = r1.getString(r0)
            boolean r2 = r2.f41342a
            if (r2 == 0) goto L15
            r2 = 2132019391(0x7f1408bf, float:1.9677116E38)
            java.lang.String r2 = r1.getString(r2)
            return r2
        L15:
            return r0
    }
}
