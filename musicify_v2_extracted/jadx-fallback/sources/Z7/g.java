package Z7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends Z7.d<java.util.List<com.apple.android.music.model.CollectionItemView>> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Z6.f f28246g;

    @Override // Z7.d
    public final void j(java.util.ArrayList r3, int r4, int r5) {
            r2 = this;
            Z6.f r2 = r2.f28246g
            boolean r0 = r2 instanceof com.apple.android.music.model.PageModule
            if (r0 == 0) goto L48
            com.apple.android.music.model.PageModule r2 = (com.apple.android.music.model.PageModule) r2
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = r2.getGroupedItemCountForIds()
            int r5 = java.lang.Math.min(r5, r1)
            boolean r1 = r2.isGroupedCollectionItemDataSource()
            if (r1 == 0) goto L27
        L1b:
            if (r4 >= r5) goto L45
            java.util.List r1 = r2.getGroupedCollectionIdsAtIndex(r4)
            r0.addAll(r1)
            int r4 = r4 + 1
            goto L1b
        L27:
            if (r4 >= r5) goto L45
        L29:
            if (r4 >= r5) goto L45
            java.util.List r1 = r2.getContentItems()
            java.lang.Object r1 = r1.get(r4)
            if (r1 != 0) goto L42
            java.util.List r1 = r2.getContentIds()
            java.lang.Object r1 = r1.get(r4)
            java.lang.String r1 = (java.lang.String) r1
            r0.add(r1)
        L42:
            int r4 = r4 + 1
            goto L29
        L45:
            r3.addAll(r0)
        L48:
            return
    }

    @Override // Z7.d
    public final java.util.List<com.apple.android.music.model.CollectionItemView> l(int r1) {
            r0 = this;
            Z6.f r0 = r0.f28246g
            java.util.List r0 = r0.getGroupedCollectionItemAtIndex(r1)
            return r0
    }

    @Override // Z7.d
    public final int m() {
            r2 = this;
            Z6.f r2 = r2.f28246g
            int r0 = r2.getItemCount()
            boolean r1 = r2 instanceof com.apple.android.music.model.PageModule
            if (r1 == 0) goto L11
            com.apple.android.music.model.PageModule r2 = (com.apple.android.music.model.PageModule) r2
            int r2 = r2.getItemCountForPagination()
            return r2
        L11:
            return r0
    }

    @Override // Z7.d
    public final java.util.List<java.util.List<com.apple.android.music.model.CollectionItemView>> r(int r4, int r5, java.util.List<com.apple.android.music.model.CollectionItemView> r6) {
            r3 = this;
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            Z6.f r3 = r3.f28246g
            boolean r5 = r3 instanceof com.apple.android.music.model.PageModule
            if (r5 == 0) goto L35
            com.apple.android.music.model.PageModule r3 = (com.apple.android.music.model.PageModule) r3
            int r3 = r3.getCountPerGroup()
            r5 = 0
        L12:
            int r0 = r6.size()
            if (r5 >= r0) goto L34
            int r0 = r6.size()
            if (r5 < r0) goto L1f
            goto L34
        L1f:
            int r0 = r6.size()
            int r1 = r5 + r3
            int r2 = r1 + 1
            int r0 = java.lang.Math.min(r0, r2)
            java.util.List r5 = r6.subList(r5, r0)
            r4.add(r5)
            r5 = r1
            goto L12
        L34:
            return r4
        L35:
            r4.add(r6)
            return r4
    }
}
