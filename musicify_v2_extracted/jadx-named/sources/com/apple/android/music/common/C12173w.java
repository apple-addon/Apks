package com.apple.android.music.common;

import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.model.CollectionItemView;
import p083Dh.InterfaceC0873e;
import p487Xa.C7754c;

/* JADX INFO: renamed from: com.apple.android.music.common.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12173w implements InterfaceC0873e<BaseResponse> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7754c.b f43892a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ CollectionItemView f43893b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f43894c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C11931r f43895d;

    public C12173w(C11931r c11931r, C7754c.b bVar, CollectionItemView collectionItemView, int i10) {
        this.f43895d = c11931r;
        this.f43892a = bVar;
        this.f43893b = collectionItemView;
        this.f43894c = i10;
    }

    @Override // p083Dh.InterfaceC0873e
    public final void accept(BaseResponse baseResponse) throws Throwable {
        C7754c.b bVar = C7754c.b.hide;
        C7754c.b bVar2 = this.f43892a;
        CollectionItemView collectionItemView = this.f43893b;
        if (bVar2 == bVar) {
            collectionItemView.setHiddenOnSocialProfile(true);
        } else {
            collectionItemView.setHiddenOnSocialProfile(false);
        }
        this.f43895d.mo15473o(this.f43894c, collectionItemView);
    }
}
