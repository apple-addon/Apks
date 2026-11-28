package Z7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d<T> extends androidx.paging.e0<T> implements Z6.f.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f28239f = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Z6.f f28240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.HashMap<java.lang.String, com.apple.android.music.model.CollectionItemView> f28242e;

    /* JADX INFO: compiled from: MusicApp */
    public interface a<T> {
        void b(java.util.List<T> r1);
    }

    public d(Z6.f r2, int r3) {
            r1 = this;
            r1.<init>()
            r0 = 2147483647(0x7fffffff, float:NaN)
            r1.f28241d = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f28242e = r0
            r1.f28240c = r2
            r1.f28241d = r3
            r2.addObserver(r1)
            r1.n(r2)
            boolean r1 = r2 instanceof com.apple.android.music.model.PageModule
            if (r1 == 0) goto L22
            com.apple.android.music.model.PageModule r2 = (com.apple.android.music.model.PageModule) r2
            r2.getTitle()
        L22:
            return
    }

    public static void i(Z7.d r3, Z6.f r4, java.util.ArrayList r5) {
            r3.getClass()
            boolean r0 = r4 instanceof com.apple.android.music.common.w0
            if (r0 == 0) goto Lf
            com.apple.android.music.common.w0 r4 = (com.apple.android.music.common.w0) r4
            java.util.HashMap<java.lang.String, com.apple.android.music.model.CollectionItemView> r3 = r3.f28242e
            r4.m(r5, r3)
            return
        Lf:
            boolean r0 = r4 instanceof com.apple.android.music.model.PageModule
            if (r0 == 0) goto L19
            com.apple.android.music.model.PageModule r4 = (com.apple.android.music.model.PageModule) r4
            r3.o(r4, r5)
            return
        L19:
            r0 = 0
        L1a:
            int r1 = r4.getItemCount()
            if (r0 >= r1) goto L3a
            com.apple.android.music.model.CollectionItemView r1 = r4.getItemAtIndex(r0)
            boolean r2 = r1 instanceof com.apple.android.music.model.ItemWrapper
            if (r2 == 0) goto L2e
            com.apple.android.music.model.ItemWrapper r1 = (com.apple.android.music.model.ItemWrapper) r1
            com.apple.android.music.model.CollectionItemView r1 = r1.getSourceItem()
        L2e:
            boolean r2 = r1 instanceof com.apple.android.music.model.PageModule
            if (r2 == 0) goto L37
            com.apple.android.music.model.PageModule r1 = (com.apple.android.music.model.PageModule) r1
            r3.o(r1, r5)
        L37:
            int r0 = r0 + 1
            goto L1a
        L3a:
            return
    }

    public static java.lang.String k(com.apple.android.music.model.CollectionItemView r1) {
            boolean r0 = r1 instanceof com.apple.android.music.model.Album
            if (r0 == 0) goto Lb
            com.apple.android.music.model.Album r1 = (com.apple.android.music.model.Album) r1
            java.lang.String r1 = r1.getCloudId()
            return r1
        Lb:
            boolean r0 = r1 instanceof com.apple.android.music.model.Playlist
            if (r0 == 0) goto L16
            com.apple.android.music.model.Playlist r1 = (com.apple.android.music.model.Playlist) r1
            java.lang.String r1 = r1.getCloudId()
            return r1
        L16:
            r1 = 0
            return r1
    }

    @Override // androidx.paging.e0
    public final void g(androidx.paging.e0.b r10, androidx.paging.e0.a<T> r11) {
            r9 = this;
            int r0 = r9.m()
            int r1 = r10.f32715a
            int r2 = r10.f32717c
            int r1 = r1 / r2
            int r1 = r1 * r2
            int r10 = r10.f32716b
            int r3 = r0 - r10
            int r3 = r3 + r2
            int r3 = r3 + (-1)
            int r3 = r3 / r2
            int r3 = r3 * r2
            int r1 = java.lang.Math.min(r3, r1)
            r2 = 0
            int r5 = java.lang.Math.max(r2, r1)
            int r0 = r0 - r5
            int r10 = java.lang.Math.min(r0, r10)
            int r0 = r5 + r10
            int r1 = r9.f28241d
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r1 == r3) goto L30
            int r10 = java.lang.Math.min(r1, r10)
            int r0 = r10 + r5
        L30:
            r6 = r0
            if (r6 > r5) goto L39
            java.util.List r9 = java.util.Collections.EMPTY_LIST
            r11.b(r2, r9)
            return
        L39:
            Z7.a r7 = new Z7.a
            r7.<init>(r11)
            Z7.b r3 = new Z7.b
            r4 = r9
            r8 = r11
            r3.<init>(r4, r5, r6, r7, r8)
            r9 = 0
            r4.p(r5, r6, r3, r9)
            return
    }

    @Override // androidx.paging.e0
    public final void h(androidx.paging.e0.d r4, androidx.paging.e0.c<T> r5) {
            r3 = this;
            int r0 = r4.f32720b
            int r4 = r4.f32719a
            int r0 = r0 + r4
            int r1 = r3.f28241d
            int r0 = java.lang.Math.min(r1, r0)
            I3.u r1 = new I3.u
            r1.<init>(r5)
            I3.v r5 = new I3.v
            r2 = 3
            r5.<init>(r3, r2)
            r3.p(r4, r0, r1, r5)
            return
    }

    public abstract void j(java.util.ArrayList r1, int r2, int r3);

    public abstract T l(int r1);

    public abstract int m();

    public final void n(Z6.f r6) {
            r5 = this;
            r0 = 0
            r1 = r0
        L2:
            int r2 = r6.getItemCount()
            if (r1 >= r2) goto L3a
            com.apple.android.music.model.CollectionItemView r2 = r6.getItemAtIndex(r1)
            boolean r3 = r2 instanceof com.apple.android.music.model.ItemWrapper
            if (r3 == 0) goto L16
            com.apple.android.music.model.ItemWrapper r2 = (com.apple.android.music.model.ItemWrapper) r2
            com.apple.android.music.model.CollectionItemView r2 = r2.getSourceItem()
        L16:
            boolean r3 = r2 instanceof com.apple.android.music.model.PageModule
            if (r3 == 0) goto L1b
            goto L37
        L1b:
            java.lang.String r3 = r2.getId()
            java.util.HashMap<java.lang.String, com.apple.android.music.model.CollectionItemView> r4 = r5.f28242e
            if (r3 == 0) goto L2a
            java.lang.String r3 = r2.getId()
            r4.put(r3, r2)
        L2a:
            java.lang.String r3 = k(r2)
            if (r3 == 0) goto L37
            java.lang.String r3 = k(r2)
            r4.put(r3, r2)
        L37:
            int r1 = r1 + 1
            goto L2
        L3a:
            int r1 = r6.getItemCount()
            if (r0 >= r1) goto L5a
            com.apple.android.music.model.CollectionItemView r1 = r6.getItemAtIndex(r0)
            boolean r2 = r1 instanceof com.apple.android.music.model.ItemWrapper
            if (r2 == 0) goto L4e
            com.apple.android.music.model.ItemWrapper r1 = (com.apple.android.music.model.ItemWrapper) r1
            com.apple.android.music.model.CollectionItemView r1 = r1.getSourceItem()
        L4e:
            boolean r2 = r1 instanceof com.apple.android.music.model.PageModule
            if (r2 == 0) goto L57
            com.apple.android.music.model.PageModule r1 = (com.apple.android.music.model.PageModule) r1
            r5.n(r1)
        L57:
            int r0 = r0 + 1
            goto L3a
        L5a:
            return
    }

    public final void o(com.apple.android.music.model.PageModule r7, java.util.ArrayList r8) {
            r6 = this;
            java.util.List r0 = r7.getContentIds()
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto Ld
            r0.removeAll(r8)
        Ld:
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.size()
            r1.<init>(r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r2 = 0
        L1c:
            int r3 = r0.size()
            if (r2 >= r3) goto L52
            java.lang.Object r3 = r0.get(r2)
            java.lang.String r3 = (java.lang.String) r3
            java.util.HashMap<java.lang.String, com.apple.android.music.model.CollectionItemView> r4 = r6.f28242e
            boolean r5 = r4.containsKey(r3)
            if (r5 == 0) goto L4f
            java.lang.Object r3 = r4.get(r3)
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
            r1.add(r3)
            boolean r4 = r7 instanceof com.apple.android.music.model.TopChartsPageModule
            if (r4 == 0) goto L4f
            boolean r4 = r3 instanceof com.apple.android.music.model.PlaylistCollectionItem
            if (r4 == 0) goto L4a
            r4 = r3
            com.apple.android.music.model.PlaylistCollectionItem r4 = (com.apple.android.music.model.PlaylistCollectionItem) r4
            boolean r4 = r4.isChart()
            if (r4 != 0) goto L4f
        L4a:
            int r4 = r2 + 1
            r3.setPositionInPlaylist(r4)
        L4f:
            int r2 = r2 + 1
            goto L1c
        L52:
            r7.setContentItems(r1)
            java.util.List r7 = r7.getChildren()
            java.util.Iterator r7 = r7.iterator()
        L5d:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L6d
            java.lang.Object r0 = r7.next()
            com.apple.android.music.model.PageModule r0 = (com.apple.android.music.model.PageModule) r0
            r6.o(r0, r8)
            goto L5d
        L6d:
            return
    }

    public final void p(int r9, int r10, Z7.d.a r11, I3.C1300v r12) {
            r8 = this;
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r8.j(r2, r9, r10)
            Z6.f r0 = r8.f28240c
            boolean r1 = r0 instanceof com.apple.android.music.model.PageModule
            if (r1 == 0) goto L3f
            r1 = r0
            com.apple.android.music.model.PageModule r1 = (com.apple.android.music.model.PageModule) r1
            java.util.List r1 = r1.getChildren()
            int r1 = r1.size()
            if (r1 == 0) goto L1c
            goto L55
        L1c:
            int r1 = r2.size()
            if (r1 != 0) goto L3f
            int r12 = r0.getItemCount()
            int r10 = java.lang.Math.min(r10, r12)
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
        L2f:
            if (r9 >= r10) goto L3b
            java.lang.Object r0 = r8.l(r9)
            r12.add(r0)
            int r9 = r9 + 1
            goto L2f
        L3b:
            r11.b(r12)
            return
        L3f:
            java.util.ArrayList r0 = r8.q(r2)
            int r1 = r0.size()
            int r3 = r2.size()
            if (r1 != r3) goto L55
            java.util.List r8 = r8.r(r9, r10, r0)
            r11.b(r8)
            return
        L55:
            java.util.HashMap<java.lang.String, com.apple.android.music.model.CollectionItemView> r0 = r8.f28242e
            java.util.Set r0 = r0.keySet()
            r2.remove(r0)
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L6e
            java.util.List r12 = java.util.Collections.EMPTY_LIST
            java.util.List r8 = r8.r(r9, r10, r12)
            r11.b(r8)
            return
        L6e:
            Mh.a r7 = p224kb.l.b(r2)
            Z7.c r0 = new Z7.c
            r1 = r8
            r4 = r9
            r5 = r10
            r3 = r11
            r6 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.b(r0)
            return
    }

    public final java.util.ArrayList q(java.util.ArrayList r5) {
            r4 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r5 = r5.iterator()
        L9:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L27
            java.lang.Object r1 = r5.next()
            java.lang.String r1 = (java.lang.String) r1
            java.util.HashMap<java.lang.String, com.apple.android.music.model.CollectionItemView> r2 = r4.f28242e
            boolean r3 = r2.containsKey(r1)
            if (r3 == 0) goto L9
            java.lang.Object r1 = r2.get(r1)
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            r0.add(r1)
            goto L9
        L27:
            return r0
    }

    public abstract java.util.List<T> r(int r1, int r2, java.util.List<com.apple.android.music.model.CollectionItemView> r3);
}
