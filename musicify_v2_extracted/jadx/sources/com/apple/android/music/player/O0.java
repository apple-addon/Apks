package com.apple.android.music.player;

import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O0<T> implements Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final O0<T> f46088a = new O0<>();

    @Override // Dh.e
    public final void accept(Object obj) {
        com.apple.android.mediaservices.utils.b bVar = (com.apple.android.mediaservices.utils.b) obj;
        if (bVar != null && !bVar.b()) {
            com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) bVar.a();
            if (lVar.getItemCount() > 0) {
                CollectionItemView itemAtIndex = lVar.getItemAtIndex(0);
                L0.f45981a.getClass();
                if (L0.g(itemAtIndex)) {
                    return;
                }
                if (com.apple.android.music.common.r.T(itemAtIndex != null ? itemAtIndex.getContentType() : 0)) {
                    M9.p.l();
                }
            }
        }
        L0.f45982b.d();
    }
}
