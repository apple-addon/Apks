package com.apple.android.music.collection2.fragment;

import com.apple.android.music.model.CollectionItemView;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0873e;

/* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11173A<T> implements InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AlbumPageFragment f40847a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ CollectionItemView f40848b;

    public C11173A(AlbumPageFragment albumPageFragment, CollectionItemView collectionItemView) {
        this.f40847a = albumPageFragment;
        this.f40848b = collectionItemView;
    }

    @Override // p083Dh.InterfaceC0873e
    public final void accept(Object obj) {
        String fetchedUrl = (String) obj;
        C19981l.m26525g(fetchedUrl, "fetchedUrl");
        int length = fetchedUrl.length();
        AlbumPageFragment albumPageFragment = this.f40847a;
        if (length <= 0 || !albumPageFragment.isAdded()) {
            if (albumPageFragment.isAdded()) {
                return;
            }
            int i10 = AlbumPageFragment.f40849k;
        } else {
            CollectionItemView collectionItemView = this.f40848b;
            collectionItemView.setUrl(fetchedUrl);
            albumPageFragment.m15601C1(collectionItemView);
        }
    }
}
