package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.Deprecated
public final class D8 extends U7.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f69773c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f69774b;

    public D8(com.apple.android.music.model.PageModule r5) {
            r4 = this;
            r0 = 1
            r4.<init>()
            r4.f22217a = r5
            int r1 = p338q8.D8.f69773c
            r4.f69774b = r1
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131427366(0x7f0b0026, float:1.8476346E38)
            int r1 = r1.getInteger(r2)
            p338q8.D8.f69773c = r1
            r4.f69774b = r1
            boolean r1 = r5.isGroupedCollectionItemDataSource()
            if (r1 == 0) goto L50
            r1 = 0
            java.util.List r1 = r5.getGroupedCollectionItemAtIndex(r1)
            int r2 = r5.getCountPerGroup()
            int r1 = r1.size()
            if (r1 != r2) goto L4d
            int r1 = p338q8.D8.f69773c
            int r3 = r1 / r2
            r4.f69774b = r3
            int r1 = r1 % r2
            if (r1 <= 0) goto L40
            int r3 = r3 + r0
            r4.f69774b = r3
        L40:
            r4.f69774b = r3
            int r5 = r5.getItemCount()
            int r5 = java.lang.Math.min(r3, r5)
            r4.f69774b = r5
            return
        L4d:
            r4.f69774b = r0
            return
        L50:
            int r5 = r5.getKind()
            r0 = 410(0x19a, float:5.75E-43)
            if (r5 != r0) goto L5c
            r5 = 999(0x3e7, float:1.4E-42)
            r4.f69774b = r5
        L5c:
            return
    }

    @Override // com.apple.android.music.model.PageModule, Z6.f
    public final java.util.List<com.apple.android.music.model.CollectionItemView> getGroupedCollectionItemAtIndex(int r2) {
            r1 = this;
            int r0 = r1.f69774b
            int r0 = r0 + (-1)
            int r2 = java.lang.Math.min(r2, r0)
            com.apple.android.music.model.PageModule r1 = r1.f22217a
            java.util.List r1 = r1.getGroupedCollectionItemAtIndex(r2)
            return r1
    }

    @Override // com.apple.android.music.model.PageModule, Z6.f
    public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r4) {
            r3 = this;
            com.apple.android.music.model.PageModule r0 = r3.f22217a
            int r1 = r0.getItemCount()
            int r2 = r3.f69774b
            int r1 = java.lang.Math.min(r1, r2)
            int r2 = r1 + (-1)
            if (r4 <= r2) goto L2b
            java.util.Map r2 = r0.getStaticContentItems()
            if (r2 == 0) goto L2b
            java.util.ArrayList r3 = new java.util.ArrayList
            java.util.Map r0 = r0.getStaticContentItems()
            java.util.Collection r0 = r0.values()
            r3.<init>(r0)
            int r4 = r4 - r1
            java.lang.Object r3 = r3.get(r4)
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
            return r3
        L2b:
            int r3 = r3.f69774b
            int r3 = r3 + (-1)
            int r3 = java.lang.Math.min(r4, r3)
            com.apple.android.music.model.CollectionItemView r3 = r0.getItemAtIndex(r3)
            return r3
    }

    @Override // com.apple.android.music.model.PageModule, Z6.f
    public final int getItemCount() {
            r2 = this;
            com.apple.android.music.model.PageModule r0 = r2.f22217a
            java.util.Map r1 = r0.getStaticContentItems()
            if (r1 == 0) goto L26
            java.util.Map r1 = r0.getStaticContentItems()
            int r1 = r1.size()
            if (r1 <= 0) goto L26
            int r1 = r0.getItemCount()
            int r2 = r2.f69774b
            int r2 = java.lang.Math.min(r1, r2)
            java.util.Map r0 = r0.getStaticContentItems()
            int r0 = r0.size()
            int r0 = r0 + r2
            return r0
        L26:
            int r0 = r0.getItemCount()
            int r2 = r2.f69774b
            int r2 = java.lang.Math.min(r0, r2)
            return r2
    }
}
