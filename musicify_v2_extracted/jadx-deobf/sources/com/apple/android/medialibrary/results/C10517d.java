package com.apple.android.medialibrary.results;

import com.apple.android.music.model.CollectionItemView;
import java.util.Vector;
import p028B6.C0249f;
import p280N6.C3923k;

/* JADX INFO: renamed from: com.apple.android.medialibrary.results.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10517d extends AbstractC10525l {

    /* JADX INFO: renamed from: f */
    public final CollectionItemView f38413f;

    /* JADX INFO: renamed from: g */
    public AbstractC10525l f38414g;

    /* JADX INFO: renamed from: h */
    public final long f38415h;

    /* JADX INFO: renamed from: j */
    public final int f38416j;

    public C10517d(CollectionItemView collectionItemView, AbstractC10525l abstractC10525l, String str, long j10, int i10) {
        super(AbstractC10525l.a.ITEMS, abstractC10525l.m15167m(), 0, str);
        this.f38413f = collectionItemView;
        this.f38414g = abstractC10525l;
        this.f38415h = j10;
        this.f38416j = i10;
    }

    /* JADX INFO: renamed from: o */
    public static C10517d m15151o(CollectionItemView collectionItemView, AbstractC10525l abstractC10525l, String str) {
        return new C10517d(collectionItemView, abstractC10525l, str, 0L, 0);
    }

    @Override // com.apple.android.medialibrary.results.AbstractC10525l
    /* JADX INFO: renamed from: a */
    public final synchronized C0249f mo15149a(int i10) {
        return !m15162h() ? this.f38414g.mo15149a(i10) : null;
    }

    @Override // com.apple.android.medialibrary.results.AbstractC10525l
    /* JADX INFO: renamed from: c */
    public final synchronized int mo15152c(long j10) {
        return !m15162h() ? this.f38414g.mo15152c(j10) : -1;
    }

    @Override // com.apple.android.medialibrary.results.AbstractC10525l, p524Z6.C8236c, p524Z6.InterfaceC8239f
    public final synchronized CollectionItemView getItemAtIndex(int i10) {
        return !m15162h() ? this.f38414g.getItemAtIndex(i10) : null;
    }

    @Override // com.apple.android.medialibrary.results.AbstractC10525l
    /* JADX INFO: renamed from: n */
    public final synchronized Vector<C3923k> mo15153n() {
        return (m15162h() || this.f38413f.getContentType() == 4) ? null : super.mo15153n();
    }

    @Override // com.apple.android.medialibrary.results.AbstractC10525l, p524Z6.C8236c
    public final synchronized void release() {
        super.release();
        this.f38414g = null;
    }
}
