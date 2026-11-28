package com.apple.android.music.common.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class I implements p448w2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.activity.PlayerActivity f41224a;

    public /* synthetic */ I(com.apple.android.music.common.activity.PlayerActivity r1) {
            r0 = this;
            r0.<init>()
            r0.f41224a = r1
            return
    }

    @Override // p448w2.a
    public final void accept(java.lang.Object r4) {
            r3 = this;
            com.apple.android.music.model.BaseContentItem r4 = (com.apple.android.music.model.BaseContentItem) r4
            com.apple.android.music.common.activity.PlayerActivity r3 = r3.f41224a
            r3.getClass()
            gc.d r0 = p144gc.d.d()
            r0.getClass()
            boolean r3 = p144gc.d.f(r3)
            r4.getId()
            r4.getTitle()
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            r1 = 1
            r3 = r3 ^ r1
            r2 = 0
            com.apple.android.music.download.controller.a.c(r0, r4, r2, r1, r3)
            return
    }
}
