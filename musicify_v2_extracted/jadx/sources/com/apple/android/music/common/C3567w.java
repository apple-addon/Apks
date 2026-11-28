package com.apple.android.music.common;

import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: com.apple.android.music.common.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3567w implements Dh.e<BaseResponse> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Xa.c.b f42686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CollectionItemView f42687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f42688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f42689d;

    public C3567w(r rVar, Xa.c.b bVar, CollectionItemView collectionItemView, int i10) {
        this.f42689d = rVar;
        this.f42686a = bVar;
        this.f42687b = collectionItemView;
        this.f42688c = i10;
    }

    @Override // Dh.e
    public final void accept(BaseResponse baseResponse) throws Throwable {
        Xa.c.b bVar = Xa.c.b.hide;
        Xa.c.b bVar2 = this.f42686a;
        CollectionItemView collectionItemView = this.f42687b;
        if (bVar2 == bVar) {
            collectionItemView.setHiddenOnSocialProfile(true);
        } else {
            collectionItemView.setHiddenOnSocialProfile(false);
        }
        this.f42689d.o(this.f42688c, collectionItemView);
    }
}
