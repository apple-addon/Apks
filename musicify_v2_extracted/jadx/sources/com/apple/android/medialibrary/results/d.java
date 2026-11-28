package com.apple.android.medialibrary.results;

import com.apple.android.music.model.CollectionItemView;
import java.util.Vector;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CollectionItemView f37818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public l f37819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f37820h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f37821j;

    public d(CollectionItemView collectionItemView, l lVar, String str, long j10, int i10) {
        super(l.a.ITEMS, lVar.m(), 0, str);
        this.f37818f = collectionItemView;
        this.f37819g = lVar;
        this.f37820h = j10;
        this.f37821j = i10;
    }

    public static d o(CollectionItemView collectionItemView, l lVar, String str) {
        return new d(collectionItemView, lVar, str, 0L, 0);
    }

    @Override // com.apple.android.medialibrary.results.l
    public final synchronized B6.f a(int i10) {
        return !h() ? this.f37819g.a(i10) : null;
    }

    @Override // com.apple.android.medialibrary.results.l
    public final synchronized int c(long j10) {
        return !h() ? this.f37819g.c(j10) : -1;
    }

    @Override // com.apple.android.medialibrary.results.l, Z6.c, Z6.f
    public final synchronized CollectionItemView getItemAtIndex(int i10) {
        return !h() ? this.f37819g.getItemAtIndex(i10) : null;
    }

    @Override // com.apple.android.medialibrary.results.l
    public final synchronized Vector<N6.k> n() {
        return (h() || this.f37818f.getContentType() == 4) ? null : super.n();
    }

    @Override // com.apple.android.medialibrary.results.l, Z6.c
    public final synchronized void release() {
        super.release();
        this.f37819g = null;
    }
}
