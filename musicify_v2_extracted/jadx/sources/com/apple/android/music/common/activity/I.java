package com.apple.android.music.common.activity;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.model.BaseContentItem;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class I implements p448w2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerActivity f41224a;

    public /* synthetic */ I(PlayerActivity playerActivity) {
        this.f41224a = playerActivity;
    }

    @Override // p448w2.a
    public final void accept(Object obj) {
        BaseContentItem baseContentItem = (BaseContentItem) obj;
        PlayerActivity playerActivity = this.f41224a;
        playerActivity.getClass();
        p144gc.d.d().getClass();
        boolean zF = p144gc.d.f(playerActivity);
        baseContentItem.getId();
        baseContentItem.getTitle();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        com.apple.android.music.download.controller.a.c(AppleMusicApplication.a.a(), baseContentItem, false, true, !zF);
    }
}
