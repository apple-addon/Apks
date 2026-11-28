package com.apple.android.music.common.actionsheet;

import android.view.View;
import com.apple.android.music.common.D0;
import com.apple.android.music.model.BaseContentItem;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC3423n implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseContentItem f41098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3413e f41099b;

    public ViewOnClickListenerC3423n(C3413e c3413e, BaseContentItem baseContentItem) {
        this.f41099b = c3413e;
        this.f41098a = baseContentItem;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Ah.a aVar = this.f41099b.f40953f0;
        BaseContentItem baseContentItem = this.f41098a;
        String profileId = baseContentItem.getId();
        Xa.p pVar = Xa.p.f26160a;
        kotlin.jvm.internal.l.g(profileId, "profileId");
        Xa.i iVar = new Xa.i(profileId, null);
        Xa.p.f26160a.getClass();
        aVar.c(new Mh.a(new Xa.k(iVar, "block", profileId)).i(p502yh.a.a()).j(new J4.Y(baseContentItem, 7), new D0().a()));
    }
}
