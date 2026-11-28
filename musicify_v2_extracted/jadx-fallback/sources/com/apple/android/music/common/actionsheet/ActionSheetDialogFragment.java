package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ActionSheetDialogFragment extends com.google.android.material.bottomsheet.c {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f40737y = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.common.actionsheet.C3413e f40738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Z6.b f40739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.common.r f40740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView f40741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p338q8.AbstractC5900g f40742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel f40743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Jh.b f40744g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f40745h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.util.HashMap<java.lang.Integer, java.lang.String> f40746j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.lifecycle.K<? super java.lang.Long> f40747k;
    public final androidx.lifecycle.K<? super kotlin.Pair<java.lang.Integer, java.lang.Integer>> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final androidx.lifecycle.K<? super java.lang.Boolean> f40748x;




    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.apple.android.music.model.CollectionItemView f40749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f40750b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public F9.a f40751c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f40752d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public com.apple.android.music.model.CollectionItemView f40753e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public com.apple.android.music.common.actionsheet.J f40754f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f40755g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f40756h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f40757i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f40758j;

        public a(com.apple.android.music.model.CollectionItemView r1) {
                r0 = this;
                r0.<init>()
                r0.f40749a = r1
                return
        }
    }

    public ActionSheetDialogFragment() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f40745h = r0
            com.apple.android.music.common.actionsheet.ActionSheetDialogFragment$1 r0 = new com.apple.android.music.common.actionsheet.ActionSheetDialogFragment$1
            r0.<init>(r1)
            r1.f40747k = r0
            com.apple.android.music.common.actionsheet.ActionSheetDialogFragment$2 r0 = new com.apple.android.music.common.actionsheet.ActionSheetDialogFragment$2
            r0.<init>(r1)
            r1.l = r0
            com.apple.android.music.common.actionsheet.ActionSheetDialogFragment$3 r0 = new com.apple.android.music.common.actionsheet.ActionSheetDialogFragment$3
            r0.<init>(r1)
            r1.f40748x = r0
            return
    }

    public static com.apple.android.music.common.actionsheet.ActionSheetDialogFragment d1(com.apple.android.music.common.actionsheet.ActionSheetDialogFragment.a r4) {
            com.apple.android.music.common.actionsheet.ActionSheetDialogFragment r0 = new com.apple.android.music.common.actionsheet.ActionSheetDialogFragment
            r0.<init>()
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r2 = "item"
            com.apple.android.music.model.CollectionItemView r3 = r4.f40749a
            r1.putSerializable(r2, r3)
            java.lang.String r2 = "containerItem"
            com.apple.android.music.model.CollectionItemView r3 = r4.f40753e
            r1.putSerializable(r2, r3)
            java.lang.String r2 = "actionSheetCmd"
            com.apple.android.music.common.actionsheet.J r3 = r4.f40754f
            r1.putSerializable(r2, r3)
            java.lang.String r2 = "datasource"
            r3 = 0
            r1.putSerializable(r2, r3)
            java.lang.String r2 = "showPlayButton"
            boolean r3 = r4.f40750b
            r1.putBoolean(r2, r3)
            java.lang.String r2 = "reLookupArtwork"
            boolean r3 = r4.f40756h
            r1.putBoolean(r2, r3)
            java.lang.String r2 = "show_library_mode"
            boolean r3 = r4.f40755g
            r1.putBoolean(r2, r3)
            java.lang.String r2 = "playbackIndex"
            r3 = -1
            r1.putInt(r2, r3)
            java.lang.String r2 = "userprofile"
            boolean r3 = r4.f40752d
            r1.putBoolean(r2, r3)
            java.lang.String r2 = "playMoreLikeThis"
            r3 = 0
            r1.putBoolean(r2, r3)
            java.lang.String r2 = "userprofile_item_hide"
            r1.putBoolean(r2, r3)
            java.lang.String r2 = "show_edit_playlist"
            boolean r3 = r4.f40757i
            r1.putBoolean(r2, r3)
            java.lang.String r2 = "intent_key_filter_by_entity"
            F9.a r3 = r4.f40751c
            r1.putParcelable(r2, r3)
            java.lang.String r2 = "is_song_credits"
            boolean r4 = r4.f40758j
            r1.putBoolean(r2, r4)
            r0.setArguments(r1)
            return r0
    }

    @Override // com.google.android.material.bottomsheet.c, androidx.fragment.app.DialogFragment
    public void dismiss() {
            r1 = this;
            Jh.b r0 = r1.f40744g
            if (r0 == 0) goto L7
            Eh.b.a(r0)
        L7:
            super.dismiss()
            return
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
            r0 = this;
            r0 = 2132083057(0x7f150171, float:1.9806246E38)
            return r0
    }

    @Override // com.google.android.material.bottomsheet.c, p212k.s, androidx.fragment.app.DialogFragment
    public android.app.Dialog onCreateDialog(android.os.Bundle r3) {
            r2 = this;
            com.apple.android.music.common.actionsheet.v r3 = new com.apple.android.music.common.actionsheet.v
            android.content.Context r0 = r2.getContext()
            int r1 = r2.getTheme()
            r3.<init>(r0, r1)
            android.view.Window r0 = r3.getWindow()
            if (r0 == 0) goto L21
            android.content.res.Resources r2 = r2.getResources()
            r1 = 2131099698(0x7f060032, float:1.7811757E38)
            int r2 = r2.getColor(r1)
            r0.setNavigationBarColor(r2)
        L21:
            return r3
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public android.view.View onCreateView(android.view.LayoutInflater r21, android.view.ViewGroup r22, android.os.Bundle r23) {
            r20 = this;
            r1 = r20
            android.os.Bundle r0 = r1.getArguments()
            java.lang.String r2 = "showPlayButton"
            r9 = 1
            boolean r0 = r0.getBoolean(r2, r9)
            androidx.lifecycle.f0 r2 = r1.getViewModelStore()
            androidx.lifecycle.e0$c r3 = r1.getDefaultViewModelProviderFactory()
            s3.a r4 = r1.getDefaultViewModelCreationExtras()
            java.lang.String r5 = "store"
            kotlin.jvm.internal.l.g(r2, r5)
            java.lang.String r5 = "factory"
            kotlin.jvm.internal.l.g(r3, r5)
            java.lang.String r5 = "defaultCreationExtras"
            u3.d r2 = B3.b.b(r4, r5, r2, r3, r4)
            java.lang.Class<com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel> r3 = com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel.class
            vi.d r3 = p287ni.a.k(r3)
            java.lang.String r4 = r3.h()
            if (r4 == 0) goto L416
            java.lang.String r5 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r4 = r5.concat(r4)
            androidx.lifecycle.b0 r2 = r2.a(r4, r3)
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r2 = (com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel) r2
            r1.f40743f = r2
            com.apple.android.music.common.actionsheet.a r10 = new com.apple.android.music.common.actionsheet.a
            r10.<init>(r0)
            r0 = 2131558432(0x7f0d0020, float:1.874218E38)
            r11 = 0
            r2 = r21
            r3 = r22
            androidx.databinding.ViewDataBinding r0 = androidx.databinding.g.d(r2, r0, r3, r11, r10)
            q8.g r0 = (p338q8.AbstractC5900g) r0
            r1.f40742e = r0
            android.os.Bundle r0 = r1.getArguments()
            java.lang.String r2 = "item"
            java.io.Serializable r0 = r0.getSerializable(r2)
            r13 = r0
            com.apple.android.music.model.CollectionItemView r13 = (com.apple.android.music.model.CollectionItemView) r13
            boolean r0 = r13 instanceof com.apple.android.music.model.AlbumCollectionItem
            if (r0 == 0) goto L7d
            r0 = r13
            com.apple.android.music.model.AlbumCollectionItem r0 = (com.apple.android.music.model.AlbumCollectionItem) r0
            java.lang.String r2 = r0.getNonRepresentativeAlbumTitle()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L7d
            java.lang.String r0 = r0.getNonRepresentativeAlbumTitle()
            r13.setTitle(r0)
        L7d:
            android.os.Bundle r0 = r1.getArguments()
            java.lang.String r2 = "containerItem"
            java.io.Serializable r0 = r0.getSerializable(r2)
            r14 = r0
            com.apple.android.music.model.CollectionItemView r14 = (com.apple.android.music.model.CollectionItemView) r14
            android.os.Bundle r0 = r1.getArguments()
            java.lang.String r2 = "actionSheetCmd"
            java.io.Serializable r0 = r0.getSerializable(r2)
            r18 = r0
            com.apple.android.music.common.actionsheet.J r18 = (com.apple.android.music.common.actionsheet.J) r18
            java.util.Objects.toString(r18)
            android.os.Bundle r0 = r1.getArguments()
            java.lang.String r2 = "playMoreLikeThis"
            boolean r0 = r0.getBoolean(r2)
            r3 = 8
            if (r0 == 0) goto L11f
            q8.g r0 = r1.f40742e
            android.content.Context r4 = r1.getContext()
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r5 = r1.f40743f
            com.apple.android.music.common.actionsheet.t r5 = r5.getDataSource()
            if (r5 != 0) goto Lc3
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r5 = r1.f40743f
            M7.b r6 = new M7.b
            java.util.List<com.apple.android.music.common.actionsheet.C> r7 = com.apple.android.music.common.actionsheet.C3429u.f41120b
            r6.<init>(r4, r13, r7)
            r5.setDataSource(r6)
        Lc3:
            java.util.ArrayList r5 = new java.util.ArrayList
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r6 = r1.f40743f
            com.apple.android.music.common.actionsheet.t r6 = r6.getDataSource()
            java.util.List<com.apple.android.music.common.actionsheet.C> r6 = r6.f41116c
            int r6 = r6.size()
            r5.<init>(r6)
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r6 = r1.f40743f
            com.apple.android.music.common.actionsheet.t r6 = r6.getDataSource()
            java.util.List<com.apple.android.music.common.actionsheet.C> r6 = r6.f41116c
            r5.addAll(r6)
            M7.a r6 = new M7.a
            r6.<init>(r1, r5, r13, r14)
            com.apple.android.music.common.r r5 = r1.f40740c
            r6.l(r5)
            Z6.b r5 = new Z6.b
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r7 = r1.f40743f
            com.apple.android.music.common.actionsheet.t r7 = r7.getDataSource()
            M7.c r8 = new M7.c
            r8.<init>()
            r5.<init>(r4, r7, r8)
            r1.f40739b = r5
            r5.l = r10
            r0.o0(r6)
            Z6.b r4 = r1.f40739b
            r4.z(r6)
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r4 = r0.f72396d0
            r1.f40741d = r4
            androidx.recyclerview.widget.LinearLayoutManager r5 = new androidx.recyclerview.widget.LinearLayoutManager
            r5.<init>(r9)
            r4.setLayoutManager(r5)
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r4 = r1.f40741d
            Z6.b r5 = r1.f40739b
            r4.setAdapter(r5)
            android.widget.LinearLayout r0 = r0.f72390X
            r0.setVisibility(r3)
            goto L405
        L11f:
            q8.g r0 = r1.f40742e
            android.content.Context r12 = r1.getContext()
            android.os.Bundle r4 = r1.getArguments()
            java.lang.String r5 = "userprofile"
            r4.getBoolean(r5)
            android.os.Bundle r4 = r1.getArguments()
            java.lang.String r5 = "userprofile_item_hide"
            boolean r15 = r4.getBoolean(r5)
            android.os.Bundle r4 = r1.getArguments()
            java.lang.String r5 = "datasource"
            java.io.Serializable r4 = r4.getSerializable(r5)
            r5 = r4
            Z6.f r5 = (Z6.f) r5
            android.os.Bundle r4 = r1.getArguments()
            java.lang.String r6 = "intent_key_filter_by_entity"
            android.os.Parcelable r4 = r4.getParcelable(r6)
            F9.a r4 = (F9.a) r4
            android.os.Bundle r6 = r1.getArguments()
            java.lang.String r7 = "playbackIndex"
            r8 = -1
            r6.getInt(r7, r8)
            android.os.Bundle r6 = r1.getArguments()
            java.lang.String r7 = "show_library_mode"
            boolean r7 = r6.getBoolean(r7, r11)
            android.os.Bundle r6 = r1.getArguments()
            java.lang.String r2 = "show_edit_playlist"
            boolean r16 = r6.getBoolean(r2, r11)
            android.os.Bundle r2 = r1.getArguments()
            java.lang.String r6 = "is_song_credits"
            boolean r19 = r2.getBoolean(r6, r11)
            if (r4 != 0) goto L17d
            F9.a r4 = F9.a.f4102h
        L17d:
            r6 = r4
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r2 = r1.f40743f
            if (r2 == 0) goto L1d5
            com.apple.android.music.common.actionsheet.t r2 = r2.getDataSource()
            if (r2 != 0) goto L1d5
            com.apple.android.music.common.r r2 = r1.f40740c
            if (r2 == 0) goto L1d5
            r17 = r2
            com.apple.android.music.common.actionsheet.t r2 = com.apple.android.music.common.actionsheet.C3429u.h(r12, r13, r14, r15, r16, r17, r18, r19)     // Catch: java.lang.Exception -> L193
            goto L194
        L193:
            r2 = 0
        L194:
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r4 = r1.f40743f
            r4.setDataSource(r2)
            if (r2 == 0) goto L1d5
            com.apple.android.music.common.actionsheet.A r4 = com.apple.android.music.common.actionsheet.A.SLEEP_TIMER
            java.util.List<com.apple.android.music.common.actionsheet.C> r2 = r2.f41116c
            boolean r15 = r2.contains(r4)
            if (r15 == 0) goto L1d5
            int r2 = r2.indexOf(r4)
            int r2 = r2 + r9
            r1.f40745h = r2
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.playback.SleepTimer r2 = com.apple.android.music.playback.SleepTimer.getInstance(r2)
            boolean r2 = r2.isSleepTimerSet()
            if (r2 == 0) goto L1d5
            com.apple.android.music.playback.SleepTimer$Companion r2 = com.apple.android.music.playback.SleepTimer.Companion
            androidx.lifecycle.MutableLiveData r4 = r2.getOnTickLiveData()
            androidx.lifecycle.K<? super java.lang.Long> r15 = r1.f40747k
            r4.observe(r1, r15)
            androidx.lifecycle.MutableLiveData r4 = r2.getOnPlayerQueueLiveData()
            androidx.lifecycle.K<? super kotlin.Pair<java.lang.Integer, java.lang.Integer>> r15 = r1.l
            r4.observe(r1, r15)
            com.apple.android.music.viewmodel.SingleLiveEventObservable r2 = r2.getOnFinishLiveData()
            androidx.lifecycle.K<? super java.lang.Boolean> r4 = r1.f40748x
            r2.observe(r1, r4)
        L1d5:
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r2 = r1.f40743f
            if (r2 == 0) goto L405
            com.apple.android.music.common.actionsheet.t r2 = r2.getDataSource()
            if (r2 == 0) goto L405
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r2 = r1.f40743f
            com.apple.android.music.common.actionsheet.t r2 = r2.getDataSource()
            java.util.List<com.apple.android.music.common.actionsheet.C> r2 = r2.f41117d
            if (r2 == 0) goto L1ef
            int r4 = r2.size()
            r15 = r4
            goto L1f0
        L1ef:
            r15 = r11
        L1f0:
            java.util.ArrayList r4 = new java.util.ArrayList
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r3 = r1.f40743f
            com.apple.android.music.common.actionsheet.t r3 = r3.getDataSource()
            java.util.List<com.apple.android.music.common.actionsheet.C> r3 = r3.f41116c
            int r3 = r3.size()
            int r3 = r3 + r15
            r4.<init>(r3)
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r3 = r1.f40743f
            com.apple.android.music.common.actionsheet.t r3 = r3.getDataSource()
            java.util.List<com.apple.android.music.common.actionsheet.C> r3 = r3.f41116c
            r4.addAll(r3)
            if (r2 == 0) goto L212
            r4.addAll(r2)
        L212:
            r2 = r0
            com.apple.android.music.common.actionsheet.e r0 = new com.apple.android.music.common.actionsheet.e
            r3 = r13
            r13 = r2
            r2 = r4
            r4 = r14
            r14 = r8
            r8 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r1.f40738a = r0
            com.apple.android.music.common.r r4 = r1.f40740c
            r0.l(r4)
            Z6.b r0 = new Z6.b
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r4 = r1.f40743f
            com.apple.android.music.common.actionsheet.t r4 = r4.getDataSource()
            com.apple.android.music.common.actionsheet.E r5 = new com.apple.android.music.common.actionsheet.E
            int r6 = r3.getContentType()
            r5.<init>(r6)
            r0.<init>(r12, r4, r5)
            r1.f40739b = r0
            r0.l = r10
            com.apple.android.music.common.actionsheet.e r0 = r1.f40738a
            r13.o0(r0)
            Z6.b r0 = r1.f40739b
            com.apple.android.music.common.actionsheet.e r4 = r1.f40738a
            r0.z(r4)
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r0 = r13.f72396d0
            r1.f40741d = r0
            androidx.recyclerview.widget.LinearLayoutManager r4 = new androidx.recyclerview.widget.LinearLayoutManager
            r4.<init>(r9)
            r0.setLayoutManager(r4)
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r0 = r1.f40741d
            Z6.b r4 = r1.f40739b
            r0.setAdapter(r4)
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r0 = r1.f40741d
            com.apple.android.music.common.actionsheet.B r4 = new com.apple.android.music.common.actionsheet.B
            r4.<init>(r12)
            r0.g(r4)
            if (r15 != 0) goto L26c
            r0 = 8
            goto L26d
        L26c:
            r0 = r11
        L26d:
            android.widget.LinearLayout r4 = r13.f72390X
            r4.setVisibility(r0)
            L8.c r0 = new L8.c
            android.content.res.Resources r4 = r12.getResources()
            r0.<init>(r4)
            android.widget.ImageView r4 = r13.f72394b0
            r4.setImageDrawable(r0)
            r0 = r11
        L281:
            android.widget.LinearLayout r4 = r13.f72391Y
            int r5 = r4.getChildCount()
            if (r0 >= r5) goto L295
            android.view.View r4 = r4.getChildAt(r0)
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            r4.setGravity(r9)
            int r0 = r0 + 1
            goto L281
        L295:
            if (r15 <= 0) goto L2e2
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r0 = r1.f40743f
            com.apple.android.music.common.actionsheet.t r0 = r0.getDataSource()
            java.util.List<com.apple.android.music.common.actionsheet.C> r4 = r0.f41117d
            if (r4 != 0) goto L2a4
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            goto L2ca
        L2a4:
            java.util.ArrayList r5 = new java.util.ArrayList
            int r6 = r4.size()
            r5.<init>(r6)
            java.util.Iterator r4 = r4.iterator()
        L2b1:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L2c9
            java.lang.Object r6 = r4.next()
            com.apple.android.music.common.actionsheet.C r6 = (com.apple.android.music.common.actionsheet.C) r6
            android.content.Context r7 = r0.f41114a
            com.apple.android.music.model.CollectionItemView r8 = r0.f41115b
            com.apple.android.music.model.CommonHeaderCollectionItem r6 = r0.a(r7, r6, r8)
            r5.add(r6)
            goto L2b1
        L2c9:
            r0 = r5
        L2ca:
            r13.p0(r0)
            int r0 = r2.size()
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r2 = r1.f40743f
            com.apple.android.music.common.actionsheet.t r2 = r2.getDataSource()
            java.util.List<com.apple.android.music.common.actionsheet.C> r2 = r2.f41117d
            int r2 = r2.size()
            int r0 = r0 - r2
            int r0 = r0 + r9
            r13.q0(r0)
        L2e2:
            q8.Ld r0 = r13.f72392Z
            android.widget.LinearLayout r2 = r0.f70448X
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r5 = 2132018758(0x7f140646, float:1.9675832E38)
            java.lang.String r6 = r12.getString(r5)
            r4.append(r6)
            r6 = 2132020095(0x7f140b7f, float:1.9678543E38)
            java.lang.String r7 = r12.getString(r6)
            r4.append(r7)
            java.lang.String r4 = r4.toString()
            r2.setContentDescription(r4)
            q8.Ld r2 = r13.f72393a0
            android.widget.LinearLayout r4 = r2.f70448X
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r8 = 2132018282(0x7f14046a, float:1.9674866E38)
            java.lang.String r9 = r12.getString(r8)
            r7.append(r9)
            java.lang.String r6 = r12.getString(r6)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            r4.setContentDescription(r6)
            int r4 = r3.getLikeState()
            r6 = 2131099777(0x7f060081, float:1.7811917E38)
            r7 = 2
            r9 = 2132019472(0x7f140910, float:1.967728E38)
            if (r4 == r7) goto L36c
            r0 = 3
            if (r4 == r0) goto L338
            goto L39f
        L338:
            android.content.res.Resources r0 = r1.getResources()
            int r0 = r0.getColor(r6)
            android.view.View r4 = r2.f30564d
            r4.setBackgroundColor(r0)
            com.apple.android.music.common.views.TintableImageView r0 = r2.f70449Y
            r0.setTintColor(r14)
            com.apple.android.music.common.views.AutosizeTextView r0 = r2.f70450Z
            r0.setTextColor(r14)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = r12.getString(r8)
            r0.append(r4)
            java.lang.String r4 = r12.getString(r9)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            android.widget.LinearLayout r2 = r2.f70448X
            r2.setContentDescription(r0)
            goto L39f
        L36c:
            android.content.res.Resources r2 = r1.getResources()
            int r2 = r2.getColor(r6)
            android.view.View r4 = r0.f30564d
            r4.setBackgroundColor(r2)
            com.apple.android.music.common.views.TintableImageView r2 = r0.f70449Y
            r2.setTintColor(r14)
            com.apple.android.music.common.views.AutosizeTextView r2 = r0.f70450Z
            r2.setTextColor(r14)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = r12.getString(r5)
            r2.append(r4)
            java.lang.String r4 = r12.getString(r9)
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            android.widget.LinearLayout r0 = r0.f70448X
            r0.setContentDescription(r2)
        L39f:
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r0 = r1.f40743f
            com.apple.android.music.common.actionsheet.t r0 = r0.getDataSource()
            com.apple.android.music.common.actionsheet.A[] r0 = r0.f41118e
            if (r0 == 0) goto L405
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r0 = r1.f40743f
            com.apple.android.music.common.actionsheet.t r0 = r0.getDataSource()
            com.apple.android.music.common.actionsheet.A[] r0 = r0.f41118e
            int r2 = r0.length
            r4 = r11
        L3b3:
            if (r4 >= r2) goto L405
            r5 = r0[r4]
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r6 = r1.f40743f
            com.apple.android.music.common.actionsheet.t r6 = r6.getDataSource()
            java.util.List<com.apple.android.music.common.actionsheet.C> r6 = r6.f41116c
            boolean r5 = r6.contains(r5)
            if (r5 == 0) goto L402
            java.lang.String r5 = r3.getShortUrl()
            if (r5 == 0) goto L3d1
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L3d5
        L3d1:
            java.lang.String r5 = r3.getUrl()
        L3d5:
            if (r5 == 0) goto L3dd
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L402
        L3dd:
            zh.g r0 = W7.c.a(r12, r3, r11)
            zh.l r2 = p502yh.a.a()
            r0.getClass()
            Jh.h r4 = new Jh.h
            r4.<init>(r0, r2)
            com.apple.android.music.common.actionsheet.w r0 = new com.apple.android.music.common.actionsheet.w
            r0.<init>(r1, r3, r12)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            com.apple.android.music.common.D0$a r2 = r2.a()
            Jh.b r0 = r4.a(r0, r2)
            r1.f40744g = r0
            goto L405
        L402:
            int r4 = r4 + 1
            goto L3b3
        L405:
            q8.g r0 = r1.f40742e
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r0 = r0.f72396d0
            androidx.lifecycle.C r2 = r1.getViewLifecycleOwner()
            r3 = 0
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.b(r0, r2, r3, r11, r11)
            q8.g r0 = r1.f40742e
            android.view.View r0 = r0.f30564d
            return r0
        L416:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Local and anonymous classes can not be ViewModels"
            r0.<init>(r1)
            throw r0
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
            r1 = this;
            super.onDestroyView()
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r1 = r1.f40741d
            if (r1 == 0) goto Lb
            r0 = 0
            r1.setAdapter(r0)
        Lb:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r3 = this;
            boolean r0 = r3 instanceof com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment
            if (r0 != 0) goto L2f
            android.content.Context r0 = r3.getContext()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            if (r0 == 0) goto L2f
            android.app.Dialog r0 = r3.getDialog()
            android.view.Window r0 = r0.getWindow()
            android.content.res.Resources r1 = r3.getResources()
            r2 = 2131165469(0x7f07011d, float:1.7945156E38)
            int r1 = r1.getDimensionPixelSize(r2)
            android.view.WindowManager$LayoutParams r2 = r0.getAttributes()
            int r2 = r2.height
            r0.setLayout(r1, r2)
            r1 = 17
            r0.setGravity(r1)
        L2f:
            super.onResume()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(android.view.View r1, android.os.Bundle r2) {
            r0 = this;
            super.onViewCreated(r1, r2)
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r1 = r0.f40743f
            if (r1 == 0) goto L10
            com.apple.android.music.common.actionsheet.t r1 = r1.getDataSource()
            if (r1 != 0) goto L10
            r0.dismissAllowingStateLoss()
        L10:
            return
    }
}
