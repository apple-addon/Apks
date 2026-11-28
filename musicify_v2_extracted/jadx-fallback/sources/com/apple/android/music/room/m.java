package com.apple.android.music.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class m extends com.apple.android.music.common.w0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.model.PageModule f48641c;

    @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
    public final int f(int r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.w0
    public final java.util.List<java.lang.String> getContentIds() {
            r0 = this;
            com.apple.android.music.model.PageModule r0 = r0.f48641c
            java.util.List r0 = r0.getContentIds()
            return r0
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r1) {
            r0 = this;
            com.apple.android.music.model.PageModule r0 = r0.f48641c
            com.apple.android.music.model.CollectionItemView r0 = r0.getItemAtIndex(r1)
            return r0
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
            r0 = this;
            com.apple.android.music.model.PageModule r0 = r0.f48641c
            int r0 = r0.getItemCount()
            return r0
    }

    @Override // com.apple.android.music.common.w0
    public final void m(java.util.ArrayList r5, java.util.HashMap r6) {
            r4 = this;
            com.apple.android.music.model.PageModule r4 = r4.f48641c
            java.util.List r0 = r4.getContentIds()
            r0.removeAll(r5)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r1 = 0
        Lf:
            int r2 = r0.size()
            if (r1 >= r2) goto L2d
            java.lang.Object r2 = r0.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            boolean r3 = r6.containsKey(r2)
            if (r3 == 0) goto L2a
            java.lang.Object r2 = r6.get(r2)
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            r5.add(r2)
        L2a:
            int r1 = r1 + 1
            goto Lf
        L2d:
            r4.setContentItems(r5)
            return
    }
}
