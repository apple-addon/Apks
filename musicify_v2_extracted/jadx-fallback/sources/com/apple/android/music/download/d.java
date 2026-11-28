package com.apple.android.music.download;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends com.apple.android.music.common.w0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.content.Context f43041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.download.c f43042d;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends com.apple.android.music.model.BaseCollectionItemView {
    }

    @Override // com.apple.android.music.common.w0, com.apple.android.music.model.BaseCollectionItemView, Z6.f
    public final com.apple.android.music.model.CollectionItemView clone() {
            r1 = this;
            com.apple.android.music.model.CollectionItemView r1 = super.clone()
            com.apple.android.music.download.d r1 = (com.apple.android.music.download.d) r1
            r1.getClass()
            com.apple.android.music.download.c r0 = new com.apple.android.music.download.c
            r0.<init>(r1)
            r1.f43042d = r0
            return r1
    }

    @Override // com.apple.android.music.common.w0, com.apple.android.music.model.BaseCollectionItemView
    /* JADX INFO: renamed from: clone */
    public final /* bridge */ /* synthetic */ java.lang.Object mo18clone() throws java.lang.CloneNotSupportedException {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.clone()
            return r0
    }

    @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
    public final int f(int r1) {
            r0 = this;
            r0 = 2
            return r0
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r1) {
            r0 = this;
            com.apple.android.music.download.c r0 = r0.f43042d
            return r0
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
            r0 = this;
            r0 = 1
            return r0
    }
}
