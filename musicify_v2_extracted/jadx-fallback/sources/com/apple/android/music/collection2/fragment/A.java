package com.apple.android.music.collection2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A<T> implements Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection2.fragment.AlbumPageFragment f39669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.CollectionItemView f39670b;

    public A(com.apple.android.music.collection2.fragment.AlbumPageFragment r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            r0.<init>()
            r0.f39669a = r1
            r0.f39670b = r2
            return
    }

    @Override // Dh.e
    public final void accept(java.lang.Object r3) {
            r2 = this;
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r0 = "fetchedUrl"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r3.length()
            com.apple.android.music.collection2.fragment.AlbumPageFragment r1 = r2.f39669a
            if (r0 <= 0) goto L1e
            boolean r0 = r1.isAdded()
            if (r0 == 0) goto L1e
            com.apple.android.music.model.CollectionItemView r2 = r2.f39670b
            r2.setUrl(r3)
            r1.C1(r2)
            return
        L1e:
            boolean r2 = r1.isAdded()
            if (r2 != 0) goto L26
            int r2 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
        L26:
            return
    }
}
