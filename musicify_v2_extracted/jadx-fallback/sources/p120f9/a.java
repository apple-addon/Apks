package p120f9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends com.apple.android.music.common.w0 implements p120f9.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f58009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.ArrayList f58010d;

    public a(java.util.List<com.apple.android.music.model.CommonHeaderCollectionItem> r2) {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r2)
            r1.f58009c = r0
            return
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final void addObserver(Z6.f.a r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
    public final int f(int r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.getItemAtIndex(r1)
            int r0 = r0.getContentType()
            return r0
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final java.util.List<com.apple.android.music.model.CollectionItemView> getGroupedCollectionItemAtIndex(int r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r1) {
            r0 = this;
            java.util.ArrayList r0 = r0.f58009c
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            return r0
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
            r0 = this;
            java.util.ArrayList r0 = r0.f58009c
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.common.w0
    public final boolean isEnabled() {
            r1 = this;
            boolean r0 = r1.f42691b
            if (r0 == 0) goto Le
            java.util.ArrayList r1 = r1.f58009c
            int r1 = r1.size()
            if (r1 <= 0) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.common.w0
    public final void k(int r2, com.apple.android.music.model.CollectionItemView r3) {
            r1 = this;
            boolean r0 = r3 instanceof com.apple.android.music.model.CommonHeaderCollectionItem
            if (r0 == 0) goto Lc
            java.util.ArrayList r1 = r1.f58009c
            com.apple.android.music.model.CommonHeaderCollectionItem r3 = (com.apple.android.music.model.CommonHeaderCollectionItem) r3
            r1.add(r2, r3)
            return
        Lc:
            java.util.Objects.toString(r3)
            return
    }

    @Override // p120f9.i
    public final boolean moveItemToIdx(int r1, int r2) {
            r0 = this;
            java.util.ArrayList r0 = r0.f58009c
            java.lang.Object r1 = r0.remove(r1)
            com.apple.android.music.model.CommonHeaderCollectionItem r1 = (com.apple.android.music.model.CommonHeaderCollectionItem) r1
            r0.add(r2, r1)
            r0 = 1
            return r0
    }

    public final java.util.ArrayList n() {
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.ArrayList r1 = r6.f58009c
            int r2 = r1.size()
            r0.<init>(r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r6.f58010d = r2
            r2 = 0
        L13:
            int r3 = r1.size()
            if (r2 >= r3) goto L5f
            android.util.Pair r3 = new android.util.Pair
            java.lang.Object r4 = r1.get(r2)
            com.apple.android.music.model.CommonHeaderCollectionItem r4 = (com.apple.android.music.model.CommonHeaderCollectionItem) r4
            int r4 = r4.getPosition()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object r5 = r1.get(r2)
            com.apple.android.music.model.CommonHeaderCollectionItem r5 = (com.apple.android.music.model.CommonHeaderCollectionItem) r5
            boolean r5 = r5.isInLibrary()
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r3.<init>(r4, r5)
            r0.add(r3)
            java.lang.Object r3 = r1.get(r2)
            com.apple.android.music.model.CommonHeaderCollectionItem r3 = (com.apple.android.music.model.CommonHeaderCollectionItem) r3
            boolean r3 = r3.isInLibrary()
            if (r3 == 0) goto L5c
            java.util.ArrayList r3 = r6.f58010d
            java.lang.Object r4 = r1.get(r2)
            com.apple.android.music.model.CommonHeaderCollectionItem r4 = (com.apple.android.music.model.CommonHeaderCollectionItem) r4
            int r4 = r4.getPosition()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.add(r4)
        L5c:
            int r2 = r2 + 1
            goto L13
        L5f:
            return r0
    }

    public final java.util.List<java.lang.Integer> o() {
            r3 = this;
            java.util.ArrayList r0 = r3.f58010d
            if (r0 != 0) goto L36
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.f58010d = r0
            r0 = 0
        Lc:
            java.util.ArrayList r1 = r3.f58009c
            int r2 = r1.size()
            if (r0 >= r2) goto L36
            java.lang.Object r2 = r1.get(r0)
            com.apple.android.music.model.CommonHeaderCollectionItem r2 = (com.apple.android.music.model.CommonHeaderCollectionItem) r2
            boolean r2 = r2.isInLibrary()
            if (r2 == 0) goto L33
            java.util.ArrayList r2 = r3.f58010d
            java.lang.Object r1 = r1.get(r0)
            com.apple.android.music.model.CommonHeaderCollectionItem r1 = (com.apple.android.music.model.CommonHeaderCollectionItem) r1
            int r1 = r1.getPosition()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2.add(r1)
        L33:
            int r0 = r0 + 1
            goto Lc
        L36:
            java.util.ArrayList r3 = r3.f58010d
            return r3
    }

    @Override // com.apple.android.music.common.w0
    public final void release() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.w0, p120f9.i
    public final void removeItem(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final void removeItemAt(int r1) {
            r0 = this;
            java.util.ArrayList r0 = r0.f58009c
            r0.remove(r1)
            return
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final void removeObserver(Z6.f.a r1) {
            r0 = this;
            return
    }
}
