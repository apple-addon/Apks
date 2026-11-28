package com.apple.android.music.browse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends com.apple.android.music.common.w0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.List<com.apple.android.music.model.CollectionItemView> f38366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.List<java.lang.String> f38367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.List<java.lang.String> f38368e;

    public e(java.util.List<java.lang.String> r3, java.util.List<? extends com.apple.android.music.model.CollectionItemView> r4) {
            r2 = this;
            r2.<init>()
            java.lang.String r0 = "119"
            java.lang.String r1 = "135"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            java.util.List r0 = java.util.Arrays.asList(r0)
            r2.f38368e = r0
            r2.f38366c = r4
            r2.f38367d = r3
            r2.o()
            return
    }

    public static void n(java.util.List r3) {
            r0 = 0
        L1:
            int r1 = r3.size()
            if (r0 >= r1) goto L24
            java.lang.Object r1 = r3.get(r0)
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            if (r1 == 0) goto L21
            boolean r2 = r1 instanceof com.apple.android.music.model.PlaylistCollectionItem
            if (r2 == 0) goto L1c
            r2 = r1
            com.apple.android.music.model.PlaylistCollectionItem r2 = (com.apple.android.music.model.PlaylistCollectionItem) r2
            boolean r2 = r2.isChart()
            if (r2 != 0) goto L21
        L1c:
            int r2 = r0 + 1
            r1.setPositionInPlaylist(r2)
        L21:
            int r0 = r0 + 1
            goto L1
        L24:
            return
    }

    @Override // com.apple.android.music.common.w0
    public final java.util.List<java.lang.String> getContentIds() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.f38367d
            return r0
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r0.f38366c
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            return r0
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
            r0 = this;
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r0.f38366c
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.common.w0
    public final void m(java.util.ArrayList r5, java.util.HashMap r6) {
            r4 = this;
            java.util.List<java.lang.String> r0 = r4.f38367d
            r0.removeAll(r5)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r1 = 0
        Lb:
            int r2 = r0.size()
            if (r1 >= r2) goto L29
            java.lang.Object r2 = r0.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            boolean r3 = r6.containsKey(r2)
            if (r3 == 0) goto L26
            java.lang.Object r2 = r6.get(r2)
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            r5.add(r2)
        L26:
            int r1 = r1 + 1
            goto Lb
        L29:
            java.util.List<com.apple.android.music.model.CollectionItemView> r6 = r4.f38366c
            r6.clear()
            r6.addAll(r5)
            r4.o()
            return
    }

    public final void o() {
            r5 = this;
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r5.f38366c
            int r1 = r0.size()
            if (r1 != 0) goto L9
            goto L35
        L9:
            r1 = 0
            java.lang.Object r2 = r0.get(r1)
            boolean r2 = r2 instanceof com.apple.android.music.model.PageModule
            if (r2 == 0) goto L36
        L12:
            int r2 = r0.size()
            if (r1 >= r2) goto L35
            java.lang.Object r2 = r0.get(r1)
            com.apple.android.music.model.PageModule r2 = (com.apple.android.music.model.PageModule) r2
            java.lang.String r3 = r2.getId()
            java.util.List<java.lang.String> r4 = r5.f38368e
            boolean r3 = r4.contains(r3)
            if (r3 == 0) goto L2b
            goto L32
        L2b:
            java.util.List r2 = r2.getContentItems()
            n(r2)
        L32:
            int r1 = r1 + 1
            goto L12
        L35:
            return
        L36:
            n(r0)
            return
    }
}
