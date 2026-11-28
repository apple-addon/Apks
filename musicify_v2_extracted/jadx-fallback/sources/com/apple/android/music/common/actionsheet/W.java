package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W extends com.apple.android.music.model.CommonHeaderCollectionItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f40903a;

    public W(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.f40903a = r2
            r0.<init>(r1)
            return
    }

    @Override // com.apple.android.music.model.CommonHeaderCollectionItem, com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final android.graphics.drawable.Drawable getIconDrawable() {
            r2 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            java.lang.String r2 = r2.f40903a
            java.lang.String r1 = "copyLink"
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 == 0) goto L14
            r2 = 2131231948(0x7f0804cc, float:1.8079991E38)
            goto L23
        L14:
            java.lang.String r1 = "reportConcern"
            boolean r2 = kotlin.jvm.internal.l.c(r2, r1)
            if (r2 == 0) goto L20
            r2 = 2131231955(0x7f0804d3, float:1.8080006E38)
            goto L23
        L20:
            r2 = 2131231953(0x7f0804d1, float:1.8080002E38)
        L23:
            android.graphics.drawable.Drawable r2 = r0.getDrawable(r2)
            return r2
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f40903a
            return r0
    }
}
