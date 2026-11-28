package p120f9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class b extends com.apple.android.music.common.w0 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public long f58011H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public java.lang.String f58012L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f58013M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f58014Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f58015T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public java.util.List<java.lang.Integer> f58016U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public java.util.HashMap<java.lang.Integer, com.apple.android.music.model.CollectionItemView> f58017V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f58018W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f58019X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final java.util.HashSet f58020Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final F.C1093a<java.lang.Long, java.lang.Integer> f58021Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final F.C1093a<java.lang.String, java.lang.Integer> f58022a0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.medialibrary.results.l f58023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.ref.WeakReference<com.apple.android.medialibrary.results.l> f58024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f58025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.music.model.CollectionItemView[] f58026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Z6.f.a f58027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.content.Context f58028h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f58029j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.model.CollectionItemView f58030k;
    public final int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final java.lang.String f58031x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.util.ArrayList f58032y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends com.apple.android.music.model.CommonHeaderCollectionItem {
        @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final java.lang.String getLabel() {
                r0 = this;
                java.lang.String r0 = "recent_playlist_header"
                return r0
        }
    }

    /* JADX INFO: renamed from: f9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0683b extends com.apple.android.music.model.CommonHeaderCollectionItem {
        @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final java.lang.String getLabel() {
                r0 = this;
                java.lang.String r0 = "recent_playlist_header"
                return r0
        }
    }

    public b() {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.f58026f = r0
            r0 = 0
            r3.f58029j = r0
            r1 = 0
            r3.f58011H = r1
            r3.f58013M = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r3.f58016U = r0
            r0 = 1
            r3.f58019X = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r3.f58020Y = r0
            F.a r0 = new F.a
            r1 = 500(0x1f4, float:7.0E-43)
            r0.<init>(r1)
            r3.f58021Z = r0
            F.a r0 = new F.a
            r0.<init>(r1)
            r3.f58022a0 = r0
            return
    }

    public b(int r4, android.content.Context r5, java.lang.String r6, java.util.List r7) {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.f58026f = r0
            r0 = 0
            r3.f58029j = r0
            r1 = 0
            r3.f58011H = r1
            r3.f58013M = r0
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r3.f58016U = r1
            r1 = 1
            r3.f58019X = r1
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            r3.f58020Y = r1
            F.a r1 = new F.a
            r2 = 500(0x1f4, float:7.0E-43)
            r1.<init>(r2)
            r3.f58021Z = r1
            F.a r1 = new F.a
            r1.<init>(r2)
            r3.f58022a0 = r1
            r3.f58025e = r7
            android.content.Context r5 = r5.getApplicationContext()
            r3.f58028h = r5
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r5 = r3.f58025e
            if (r5 == 0) goto L48
            int r5 = r5.size()
            r3.f58029j = r5
            com.apple.android.music.model.CollectionItemView[] r7 = new com.apple.android.music.model.CollectionItemView[r5]
            r3.f58026f = r7
            if (r5 != 0) goto L4a
            r3.f42691b = r0
            goto L4a
        L48:
            r3.f42691b = r0
        L4a:
            r3.f58031x = r6
            r3.l = r4
            return
    }

    public b(android.content.Context r4, com.apple.android.medialibrary.results.l r5, java.lang.String r6, int r7) {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.f58026f = r0
            r0 = 0
            r3.f58029j = r0
            r1 = 0
            r3.f58011H = r1
            r3.f58013M = r0
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r3.f58016U = r1
            r1 = 1
            r3.f58019X = r1
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            r3.f58020Y = r1
            F.a r1 = new F.a
            r2 = 500(0x1f4, float:7.0E-43)
            r1.<init>(r2)
            r3.f58021Z = r1
            F.a r1 = new F.a
            r1.<init>(r2)
            r3.f58022a0 = r1
            r3.f58023c = r5
            android.content.Context r4 = r4.getApplicationContext()
            r3.f58028h = r4
            com.apple.android.medialibrary.results.l r4 = r3.f58023c
            if (r4 == 0) goto L44
            int r4 = r4.getItemCount()
            r3.f58029j = r4
            if (r4 != 0) goto L46
            r3.f42691b = r0
            goto L46
        L44:
            r3.f42691b = r0
        L46:
            r3.f58031x = r6
            r3.l = r7
            return
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final void addObserver(Z6.f.a r1) {
            r0 = this;
            r0.f58027g = r1
            return
    }

    @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
    public final int f(int r2) {
            r1 = this;
            com.apple.android.music.model.CollectionItemView r0 = r1.getItemAtIndex(r2)
            if (r0 == 0) goto Lf
            com.apple.android.music.model.CollectionItemView r1 = r1.getItemAtIndex(r2)
            int r1 = r1.getContentType()
            return r1
        Lf:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public java.util.List<com.apple.android.music.model.CollectionItemView> getGroupedCollectionItemAtIndex(int r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public com.apple.android.music.model.CollectionItemView getItemAtIndex(int r7) {
            r6 = this;
            com.apple.android.music.model.CollectionItemView r0 = r6.f58030k
            if (r0 == 0) goto L31
            int r1 = r6.f58029j
            if (r1 <= 0) goto L31
            if (r7 != 0) goto L19
            f9.b$a r7 = new f9.b$a
            android.content.Context r6 = r6.f58028h
            r0 = 2132019299(0x7f140863, float:1.9676929E38)
            java.lang.String r6 = r6.getString(r0)
            r7.<init>(r6)
            return r7
        L19:
            r1 = 1
            if (r7 != r1) goto L1d
            return r0
        L1d:
            r0 = 2
            if (r7 != r0) goto L2f
            f9.b$b r7 = new f9.b$b
            android.content.Context r6 = r6.f58028h
            r0 = 2132017551(0x7f14018f, float:1.9673384E38)
            java.lang.String r6 = r6.getString(r0)
            r7.<init>(r6)
            return r7
        L2f:
            int r7 = r7 + (-3)
        L31:
            com.apple.android.medialibrary.results.l r0 = r6.f58023c
            r1 = 0
            if (r0 == 0) goto L3b
            com.apple.android.music.model.CollectionItemView r7 = r0.getItemAtIndex(r7)
            goto L69
        L3b:
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r6.f58025e
            if (r0 == 0) goto L68
            int r0 = r0.size()
            if (r0 <= 0) goto L68
            if (r7 < 0) goto L68
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r6.f58025e
            int r0 = r0.size()
            if (r7 >= r0) goto L68
            com.apple.android.music.model.CollectionItemView[] r0 = r6.f58026f     // Catch: java.lang.Exception -> L68
            r0 = r0[r7]     // Catch: java.lang.Exception -> L68
            if (r0 == 0) goto L57
        L55:
            r7 = r0
            goto L69
        L57:
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r6.f58025e     // Catch: java.lang.Exception -> L68
            java.lang.Object r0 = r0.get(r7)     // Catch: java.lang.Exception -> L68
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0     // Catch: java.lang.Exception -> L68
            com.apple.android.music.model.CollectionItemView r0 = r0.toCollectionItemView(r1)     // Catch: java.lang.Exception -> L68
            com.apple.android.music.model.CollectionItemView[] r2 = r6.f58026f     // Catch: java.lang.Exception -> L55
            r2[r7] = r0     // Catch: java.lang.Exception -> L55
            goto L55
        L68:
            r7 = r1
        L69:
            if (r7 == 0) goto L164
            int r0 = r7.getContentType()
            r1 = 33
            if (r0 == r1) goto L122
            int r0 = r7.getContentType()
            r2 = 26
            if (r0 != r2) goto L7d
            goto L122
        L7d:
            int r0 = r7.getContentType()
            r1 = 27
            if (r0 != r1) goto Lb7
            r0 = r7
            com.apple.android.music.model.BaseShow r0 = (com.apple.android.music.model.BaseShow) r0
            int r1 = r0.getTrackNumber()
            r2 = r7
            com.apple.android.music.model.TvEpisode r2 = (com.apple.android.music.model.TvEpisode) r2
            java.lang.String r2 = r2.getEpisodeTypeDisplayName()
            if (r2 == 0) goto L96
            goto La7
        L96:
            android.content.Context r2 = r6.f58028h
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r3 = 2132018347(0x7f1404ab, float:1.9674998E38)
            java.lang.String r2 = r2.getString(r3, r1)
        La7:
            java.lang.String r1 = r2.toUpperCase()
            r7.setSubTitle(r1)
            int r1 = r6.o(r0)
            r0.setBookMarkPercentage(r1)
            goto L14f
        Lb7:
            int r0 = r7.getContentType()
            r1 = 30
            if (r0 != r1) goto L14f
            r0 = r7
            com.apple.android.music.model.BaseShow r0 = (com.apple.android.music.model.BaseShow) r0
            long r1 = r0.getPlaybackDuration()
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 <= 0) goto L11a
            r3 = 60000(0xea60, double:2.9644E-319)
            long r1 = r1 / r3
            int r1 = (int) r1
            int r2 = r1 / 60
            int r1 = r1 % 60
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            if (r2 <= 0) goto Lf9
            android.content.Context r4 = r6.f58028h
            android.content.res.Resources r4 = r4.getResources()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r5 = 2132019687(0x7f1409e7, float:1.9677716E38)
            java.lang.String r2 = r4.getString(r5, r2)
            r3.append(r2)
            java.lang.String r2 = " "
            r3.append(r2)
        Lf9:
            if (r1 <= 0) goto L113
            android.content.Context r2 = r6.f58028h
            android.content.res.Resources r2 = r2.getResources()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r4 = 2132019688(0x7f1409e8, float:1.9677718E38)
            java.lang.String r1 = r2.getString(r4, r1)
            r3.append(r1)
        L113:
            java.lang.String r1 = r3.toString()
            r7.setSubTitle(r1)
        L11a:
            int r1 = r6.o(r0)
            r0.setBookMarkPercentage(r1)
            goto L14f
        L122:
            int r0 = r7.getContentType()
            if (r0 != r1) goto L130
            r0 = r7
            com.apple.android.music.model.Show r0 = (com.apple.android.music.model.Show) r0
            int r0 = r0.getEpisodeCount()
            goto L137
        L130:
            r0 = r7
            com.apple.android.music.model.BaseShow r0 = (com.apple.android.music.model.BaseShow) r0
            int r0 = r0.getItemCount()
        L137:
            android.content.Context r1 = r6.f58028h
            android.content.res.Resources r1 = r1.getResources()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r3 = 2131886124(0x7f12002c, float:1.9406818E38)
            java.lang.String r0 = r1.getQuantityString(r3, r0, r2)
            r7.setSubTitle(r0)
        L14f:
            boolean r0 = r7 instanceof com.apple.android.music.model.Song
            if (r0 == 0) goto L163
            boolean r0 = r6.r(r7)
            if (r0 == 0) goto L15f
            boolean r6 = r6.f58013M
            r7.setPlaying(r6)
            goto L163
        L15f:
            r6 = 0
            r7.setPlaying(r6)
        L163:
            return r7
        L164:
            return r1
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public int getItemCount() {
            r2 = this;
            com.apple.android.medialibrary.results.l r0 = r2.f58023c
            r1 = 0
            if (r0 == 0) goto Lb
            boolean r0 = r0.h()
            if (r0 == 0) goto Lf
        Lb:
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r2.f58025e
            if (r0 == 0) goto L18
        Lf:
            int r0 = r2.f58029j
            com.apple.android.music.model.CollectionItemView r2 = r2.f58030k
            if (r2 == 0) goto L16
            r1 = 3
        L16:
            int r0 = r0 + r1
            return r0
        L18:
            return r1
    }

    @Override // com.apple.android.music.common.w0
    public final boolean isEnabled() {
            r1 = this;
            boolean r0 = r1.f42691b
            if (r0 == 0) goto L14
            com.apple.android.medialibrary.results.l r0 = r1.f58023c
            if (r0 == 0) goto L14
            boolean r0 = r0.h()
            if (r0 != 0) goto L14
            int r1 = r1.f58029j
            if (r1 <= 0) goto L14
            r1 = 1
            return r1
        L14:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public boolean isGroupedCollectionItemDataSource() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.util.ArrayList n(java.util.Vector r8) {
            r7 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r8.size()
            r0.<init>(r1)
            java.util.HashMap<java.lang.Integer, com.apple.android.music.model.CollectionItemView> r1 = r7.f58017V
            if (r1 != 0) goto L14
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r7.f58017V = r1
        L14:
            int r1 = r7.f58018W
            java.util.Iterator r8 = r8.iterator()
        L1a:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto L46
            java.lang.Object r2 = r8.next()
            N6.k r2 = (N6.k) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            r0.add(r3)
            java.util.HashMap<java.lang.Integer, com.apple.android.music.model.CollectionItemView> r3 = r7.f58017V
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            java.lang.String r5 = r2.f13203a
            com.apple.android.music.model.CommonHeaderCollectionItem r6 = new com.apple.android.music.model.CommonHeaderCollectionItem
            r6.<init>(r5)
            r3.put(r4, r6)
            long r3 = (long) r1
            long r1 = r2.f13205c
            long r3 = r3 + r1
            r1 = 1
            long r3 = r3 + r1
            int r1 = (int) r3
            goto L1a
        L46:
            return r0
    }

    public final int o(com.apple.android.music.model.BaseShow r7) {
            r6 = this;
            int r0 = r7.getBookMarkPercentage()
            if (r0 != 0) goto L5b
            java.util.HashSet r0 = r6.f58020Y
            java.lang.String r1 = r7.getId()
            boolean r1 = r0.contains(r1)
            if (r1 == 0) goto L13
            goto L5b
        L13:
            U9.d r1 = new U9.d
            android.content.Context r6 = r6.f58028h
            r1.<init>(r6)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.lang.String r2 = r7.getId()
            r6.add(r2)
            java.lang.String r2 = r7.getId()
            r0.add(r2)
            F.a r6 = r1.a(r6)
            int r0 = r6.f3590c
            if (r0 != 0) goto L36
            goto L59
        L36:
            java.lang.String r0 = r7.getId()
            java.lang.Object r6 = r6.get(r0)
            U9.b r6 = (U9.b) r6
            if (r6 == 0) goto L59
            long r0 = r6.f22228b
            long r2 = r7.getPlaybackDuration()
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L59
            r2 = 100000(0x186a0, double:4.94066E-319)
            long r0 = r0 * r2
            long r6 = r7.getPlaybackDuration()
            long r0 = r0 / r6
            int r6 = (int) r0
            return r6
        L59:
            r6 = 0
            return r6
        L5b:
            int r6 = r7.getBookMarkPercentage()
            return r6
    }

    public final int p(long r3, java.lang.String r5) {
            r2 = this;
            F.a<java.lang.Long, java.lang.Integer> r0 = r2.f58021Z
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            boolean r1 = r0.containsKey(r1)
            if (r1 == 0) goto L1b
            java.lang.Long r2 = java.lang.Long.valueOf(r3)
            java.lang.Object r2 = r0.get(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            return r2
        L1b:
            F.a<java.lang.String, java.lang.Integer> r2 = r2.f58022a0
            boolean r3 = r2.containsKey(r5)
            if (r3 == 0) goto L2e
            java.lang.Object r2 = r2.get(r5)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            return r2
        L2e:
            r2 = -1
            return r2
    }

    public final boolean r(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            long r0 = r4.f58011H
            java.lang.String r4 = r4.f58012L
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L12
            long r2 = r5.getPersistentId()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L1e
        L12:
            if (r4 == 0) goto L20
            java.lang.String r5 = r5.getId()
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L20
        L1e:
            r4 = 1
            return r4
        L20:
            r4 = 0
            return r4
    }

    @Override // com.apple.android.music.common.w0
    public void release() {
            r2 = this;
            com.apple.android.medialibrary.results.l r0 = r2.f58023c
            if (r0 == 0) goto Lb
            boolean r1 = r2.f58019X
            if (r1 == 0) goto Lb
            r0.release()
        Lb:
            r0 = 0
            r2.f58028h = r0
            r2.f58026f = r0
            r2.f58030k = r0
            r2.f58017V = r0
            return
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public void removeObserver(Z6.f.a r1) {
            r0 = this;
            return
    }

    public boolean t(int r3) {
            r2 = this;
            java.util.ArrayList r0 = r2.f58032y
            if (r0 != 0) goto L1f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.apple.android.music.model.CollectionItemView r1 = r2.f58030k
            if (r1 == 0) goto L1d
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            r1 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
        L1d:
            r2.f58032y = r0
        L1f:
            java.util.ArrayList r2 = r2.f58032y
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r2 = r2.contains(r3)
            return r2
    }
}
