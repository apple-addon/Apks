package com.apple.android.music.common.activity;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.model.BaseContentItem;
import p658gc.C18715d;
import p922w2.InterfaceC24286a;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11763I implements InterfaceC24286a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerActivity f42416a;

    public /* synthetic */ C11763I(PlayerActivity playerActivity) {
        this.f42416a = playerActivity;
    }

    @Override // p922w2.InterfaceC24286a
    public final void accept(Object obj) {
        BaseContentItem baseContentItem = (BaseContentItem) obj;
        PlayerActivity playerActivity = this.f42416a;
        playerActivity.getClass();
        C18715d.m24829d().getClass();
        boolean zM24831f = C18715d.m24831f(playerActivity);
        baseContentItem.getId();
        baseContentItem.getTitle();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        C12357a.m16307c(AppleMusicApplication.C10541a.m15193a(), baseContentItem, false, true, !zM24831f);
    }
}
