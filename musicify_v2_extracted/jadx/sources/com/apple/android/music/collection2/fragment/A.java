package com.apple.android.music.collection2.fragment;

import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A<T> implements Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AlbumPageFragment f39669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CollectionItemView f39670b;

    public A(AlbumPageFragment albumPageFragment, CollectionItemView collectionItemView) {
        this.f39669a = albumPageFragment;
        this.f39670b = collectionItemView;
    }

    @Override // Dh.e
    public final void accept(Object obj) {
        String fetchedUrl = (String) obj;
        kotlin.jvm.internal.l.g(fetchedUrl, "fetchedUrl");
        int length = fetchedUrl.length();
        AlbumPageFragment albumPageFragment = this.f39669a;
        if (length <= 0 || !albumPageFragment.isAdded()) {
            if (albumPageFragment.isAdded()) {
                return;
            }
            int i10 = AlbumPageFragment.f39671k;
        } else {
            CollectionItemView collectionItemView = this.f39670b;
            collectionItemView.setUrl(fetchedUrl);
            albumPageFragment.C1(collectionItemView);
        }
    }
}
