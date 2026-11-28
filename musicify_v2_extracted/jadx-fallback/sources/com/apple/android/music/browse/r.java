package com.apple.android.music.browse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r extends com.apple.android.music.common.w0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.browse.e f38394c;

    @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
    public final int f(int r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.w0
    public final java.util.List<java.lang.String> getContentIds() {
            r0 = this;
            com.apple.android.music.browse.e r0 = r0.f38394c
            java.util.List<java.lang.String> r0 = r0.f38367d
            return r0
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r1) {
            r0 = this;
            com.apple.android.music.browse.e r0 = r0.f38394c
            com.apple.android.music.model.CollectionItemView r0 = r0.getItemAtIndex(r1)
            return r0
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
            r0 = this;
            com.apple.android.music.browse.e r0 = r0.f38394c
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r0.f38366c
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.common.w0
    public final void m(java.util.ArrayList r1, java.util.HashMap r2) {
            r0 = this;
            com.apple.android.music.browse.e r0 = r0.f38394c
            r0.m(r1, r2)
            return
    }
}
