package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u000f²\u0006\u000e\u0010\u0006\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000b\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u0014\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;", "LYb/f;", "<init>", "()V", "d", "", "description", "title", "LV0/y;", "firstTrackColor", "", "saveClicked", "", "Ln7/a$a;", "coversData", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaylistEditCoverFragment extends Yb.f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.util.HashMap<java.lang.String, java.lang.String> f38841g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.C0 f38842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p020ai.t f38843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f38844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Sb.C2279s1 f38845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f38846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f38847f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.a<V0.C2558y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f38848a;

        public a(p506z0.InterfaceC7000t0 r1) {
                r0 = this;
                r0.<init>()
                r0.f38848a = r1
                return
        }

        @Override // p308oi.a
        public final V0.C2558y invoke() {
                r2 = this;
                java.util.HashMap<java.lang.String, java.lang.String> r0 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
                z0.t0 r2 = r2.f38848a
                java.lang.Object r2 = r2.getValue()
                V0.y r2 = (V0.C2558y) r2
                long r0 = r2.f23313a
                V0.y r2 = new V0.y
                r2.<init>(r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f38849a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment f38850b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f38851c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f38852d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f38853e;

        public b(p506z0.InterfaceC7000t0 r1, com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r2, p506z0.InterfaceC7000t0 r3, p506z0.InterfaceC7000t0 r4, p506z0.InterfaceC7000t0 r5) {
                r0 = this;
                r0.<init>()
                r0.f38849a = r1
                r0.f38850b = r2
                r0.f38851c = r3
                r0.f38852d = r4
                r0.f38853e = r5
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r21, java.lang.Integer r22) {
                r20 = this;
                r0 = r20
                r4 = r21
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                r1 = r22
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                r1 = r1 & 3
                r2 = 2
                if (r1 != r2) goto L1f
                boolean r1 = r4.j()
                if (r1 != 0) goto L1a
                goto L1f
            L1a:
                r4.I()
                goto L112
            L1f:
                z0.E1 r1 = p312p1.C5675o0.f67973p
                java.lang.Object r1 = r4.y(r1)
                r7 = r1
                p1.a1 r7 = (p312p1.InterfaceC5645a1) r7
                O0.i$a r11 = O0.i.a.f14365a
                O0.e r1 = O0.c.a.f14339a
                r15 = 0
                m1.a0 r1 = S.C2076l.d(r1, r15)
                long r2 = r4.m()
                int r2 = java.lang.Long.hashCode(r2)
                z0.J0 r3 = r4.q()
                O0.i r5 = O0.h.c(r11, r4)
                o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
                r6.getClass()
                o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r8 = r4.k()
                r12 = 0
                if (r8 == 0) goto L115
                r4.G()
                boolean r8 = r4.g()
                if (r8 == 0) goto L5c
                r4.H(r6)
                goto L5f
            L5c:
                r4.r()
            L5f:
                o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r1, r6, r4)
                o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r3, r1, r4)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
                o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r4, r1, r2)
                o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r4, r1)
                o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r5, r1, r4)
                z0.T r1 = Ua.X.f22387a
                java.lang.Object r2 = r4.y(r1)
                Ua.c r2 = (Ua.C2452c) r2
                oi.a<V0.y> r2 = r2.f22420b
                java.lang.Object r1 = r4.y(r1)
                Ua.c r1 = (Ua.C2452c) r1
                oi.a<android.graphics.Bitmap> r1 = r1.f22421c
                r3 = 0
                r5 = 0
                r6 = 4
                r19 = r2
                r2 = r1
                r1 = r19
                Ua.X.c(r1, r2, r3, r4, r5, r6)
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                com.apple.android.music.collection.mediaapi.fragment.u0 r5 = new com.apple.android.music.collection.mediaapi.fragment.u0
                r6 = r7
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r7 = r0.f38850b
                z0.t0 r8 = r0.f38851c
                z0.t0<java.lang.Boolean> r9 = r0.f38849a
                z0.t0<java.lang.String> r10 = r0.f38852d
                r5.<init>(r6, r7, r8, r9, r10)
                r2 = r9
                r3 = 1000108845(0x3b9c732d, float:0.004774472)
                r6 = 1
                H0.h r3 = H0.i.c(r3, r6, r5, r4)
                r1.add(r3)
                r3 = 1065353216(0x3f800000, float:1.0)
                O0.i r3 = S.C2062f1.d(r11, r3)
                long r8 = V0.C2558y.f23310h
                com.apple.android.music.collection.mediaapi.fragment.w0 r5 = new com.apple.android.music.collection.mediaapi.fragment.w0
                r5.<init>(r7, r1, r10)
                r1 = -54175909(0xfffffffffcc5575b, float:-8.197234E36)
                H0.h r1 = H0.i.c(r1, r6, r5, r4)
                com.apple.android.music.collection.mediaapi.fragment.x0 r5 = new com.apple.android.music.collection.mediaapi.fragment.x0
                z0.t0<java.lang.Boolean> r0 = r0.f38853e
                r5.<init>(r7, r10, r0, r2)
                r0 = 1490253798(0x58d377e6, float:1.8600953E15)
                H0.h r11 = H0.i.c(r0, r6, r5, r4)
                r13 = 819462198(0x30d80036, float:1.5716128E-9)
                r14 = 316(0x13c, float:4.43E-43)
                r0 = r2
                r2 = 0
                r5 = r0
                r0 = r3
                r3 = 0
                r7 = r12
                r12 = r4
                r4 = 0
                r10 = r5
                r5 = 0
                r16 = r10
                r10 = 0
                r18 = r6
                r17 = r7
                r6 = r8
                p446w0.P3.a(r0, r1, r2, r3, r4, r5, r6, r8, r10, r11, r12, r13, r14)
                r4 = r12
                r0 = 893975764(0x3548fcd4, float:7.487372E-7)
                r4.P(r0)
                java.lang.Object r0 = r16.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto L10c
                r0 = 1
                r7 = 0
                Sb.E1.a(r7, r4, r15, r0)
            L10c:
                r4.J()
                r4.u()
            L112:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            L115:
                r7 = r12
                Nj.K.g()
                throw r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p506z0.Q {
        @Override // p506z0.Q
        public final void dispose() {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final float f38854a = 0.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final float f38855b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final float f38856c = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final float f38857d = 0.0f;

        static {
                r0 = 14
                float r0 = (float) r0
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.d.f38854a = r0
                r0 = 25
                float r0 = (float) r0
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.d.f38855b = r0
                r0 = 40
                float r0 = (float) r0
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.d.f38856c = r0
                r0 = 9
                float r0 = (float) r0
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.d.f38857d = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$onCreateView$1", f = "PlaylistEditCoverFragment.kt", l = {152}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment f38859b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment f38860a;

            public a(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f38860a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    r4 = this;
                    r6 = 1
                    java.lang.Boolean r5 = (java.lang.Boolean) r5
                    boolean r5 = r5.booleanValue()
                    if (r5 == 0) goto L4e
                    java.util.HashMap<java.lang.String, java.lang.String> r5 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
                    com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r4 = r4.f38860a
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r5 = r4.x1()
                    r0 = 0
                    r1 = 0
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.populateCoversData$default(r5, r0, r6, r1)
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r5 = r4.x1()
                    J9.a r5 = r5.getPlaylistSession()
                    if (r5 == 0) goto L4e
                    com.apple.android.music.mediaapi.models.MediaEntity r5 = r5.k(r0)
                    if (r5 == 0) goto L4e
                    com.apple.android.music.model.CollectionItemView r5 = r5.toCollectionItemView(r1)
                    if (r5 == 0) goto L4e
                    com.apple.android.music.model.extensions.DelegatingCollectionItemView r0 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView
                    r0.<init>(r5)
                    com.apple.android.music.common.N r1 = com.apple.android.music.common.N.INSTANCE
                    r1.w(r0)
                    androidx.lifecycle.H r1 = r0.getLiveImageUrls()
                    androidx.lifecycle.C r2 = r4.getViewLifecycleOwner()
                    Y9.h r3 = new Y9.h
                    r3.<init>(r5, r6, r4)
                    com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$sam$androidx_lifecycle_Observer$0 r4 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$sam$androidx_lifecycle_Observer$0
                    r4.<init>(r3)
                    r1.observe(r2, r4)
                    r0.notifyInitialImageUrl()
                L4e:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public e(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.e> r2) {
                r0 = this;
                r0.f38859b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$e r1 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$e
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r0 = r0.f38859b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$e r0 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f38858a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 == r2) goto L11
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L11:
                p020ai.r.b(r5)
                goto L32
            L15:
                p020ai.r.b(r5)
                java.util.HashMap<java.lang.String, java.lang.String> r5 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r5 = r4.f38859b
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1 = r5.x1()
                Qj.x0 r1 = r1.getData()
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$e$a r3 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$e$a
                r3.<init>(r5)
                r4.f38858a = r2
                java.lang.Object r4 = r1.collect(r3, r4)
                if (r4 != r0) goto L32
                return r0
            L32:
                ai.h r4 = new ai.h
                r4.<init>()
                throw r4
        }
    }

    static {
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "pageType"
            java.lang.String r2 = "MetadataEditor"
            r0.<init>(r1, r2)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r0}
            java.util.HashMap r0 = p042bi.H.r(r0)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g = r0
            return
    }

    public PlaylistEditCoverFragment() {
            r2 = this;
            r2.<init>()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            r2.f38842a = r0
            Aa.f r0 = new Aa.f
            r1 = 4
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f38843b = r0
            r0 = 180(0xb4, float:2.52E-43)
            float r0 = (float) r0
            r2.f38844c = r0
            java.lang.String r0 = "save_in_progress"
            r2.f38846e = r0
            java.lang.String r0 = "is_edit_fragment_present"
            r2.f38847f = r0
            return
    }

    public static final void w1(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r2, java.lang.String r3, java.lang.String r4, p506z0.InterfaceC7000t0 r5) {
            if (r3 == 0) goto L11
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r2.x1()
            J9.a r0 = r0.getPlaylistSession()
            if (r0 == 0) goto L11
            J6.f$a r1 = J6.f.a.PLAYLIST_ARTWORK_URL
            r0.setPlaylistProperty(r1, r3)
        L11:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r3 = r2.x1()
            Nj.r0 r3 = r3.onSavePlaylist(r4)
            boolean r4 = r3.isActive()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r5.setValue(r4)
            R4.i r4 = new R4.i
            r5 = 4
            r4.<init>(r2, r5)
            r3.G(r4)
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r9, int r10) {
            r8 = this;
            r10 = 749690295(0x2caf5db7, float:4.9842036E-12)
            r9.P(r10)
            r10 = -1005124580(0xffffffffc417041c, float:-604.0642)
            r9.P(r10)
            java.lang.Object r10 = r9.A()
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r10 != r0) goto L1d
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            z0.C0 r10 = C4.f.h(r10)
            r9.t(r10)
        L1d:
            r2 = r10
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            r10 = -1005122569(0xffffffffc4170bf7, float:-604.18695)
            java.lang.Object r10 = A.b.c(r9, r10)
            if (r10 != r0) goto L3c
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r10 = r8.x1()
            java.lang.String r10 = r10.getNewDescription()
            if (r10 != 0) goto L35
            java.lang.String r10 = ""
        L35:
            z0.C0 r10 = C4.f.h(r10)
            r9.t(r10)
        L3c:
            r5 = r10
            z0.t0 r5 = (p506z0.InterfaceC7000t0) r5
            r9.J()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r10 = r8.x1()
            Qj.x0 r10 = r10.getTitleToShow()
            z0.t0 r4 = C4.f.c(r10, r9)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r10 = r8.x1()
            Qj.x0 r10 = r10.getFirstTrackColor()
            z0.t0 r10 = C4.f.c(r10, r9)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r3 = -1005115174(0xffffffffc41728da, float:-604.6383)
            r9.P(r3)
            java.lang.Object r3 = r9.A()
            if (r3 != r0) goto L71
            Sa.D r3 = new Sa.D
            r6 = 2
            r3.<init>(r6)
            r9.t(r3)
        L71:
            oi.l r3 = (p308oi.l) r3
            r9.J()
            p506z0.V.c(r1, r3, r9)
            r1 = -1005105896(0xffffffffc4174d18, float:-605.2046)
            r9.P(r1)
            java.lang.Object r1 = r9.A()
            if (r1 != r0) goto L8a
            z0.C0 r1 = r8.f38842a
            r9.t(r1)
        L8a:
            r6 = r1
            z0.t0 r6 = (p506z0.InterfaceC7000t0) r6
            r9.J()
            r1 = -1005103041(0xffffffffc417583f, float:-605.37885)
            r9.P(r1)
            boolean r1 = r9.C(r8)
            java.lang.Object r3 = r9.A()
            if (r1 != 0) goto La2
            if (r3 != r0) goto Lab
        La2:
            F7.l r3 = new F7.l
            r1 = 4
            r3.<init>(r8, r1)
            r9.t(r3)
        Lab:
            r7 = r3
            oi.a r7 = (p308oi.a) r7
            r9.J()
            r1 = -1005101011(0xffffffffc417602d, float:-605.50275)
            r9.P(r1)
            boolean r1 = r9.O(r10)
            java.lang.Object r3 = r9.A()
            if (r1 != 0) goto Lc3
            if (r3 != r0) goto Lcb
        Lc3:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$a r3 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$a
            r3.<init>(r10)
            r9.t(r3)
        Lcb:
            r10 = r3
            oi.a r10 = (p308oi.a) r10
            r9.J()
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$b r1 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$b
            r3 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            r8 = -633211759(0xffffffffda41f491, float:-1.3648394E16)
            r0 = 1
            H0.h r8 = H0.i.c(r8, r0, r1, r9)
            r0 = 384(0x180, float:5.38E-43)
            Ua.X.b(r7, r10, r8, r9, r0)
            r9.J()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r0.x1()
            java.lang.String r0 = r0.getMetricsPageId()
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "MetadataEditor"
            return r0
    }

    @Override // Yb.f
    public final boolean isDarkTheme(p506z0.InterfaceC6988n r1, int r2) {
            r0 = this;
            r0 = 1059933132(0x3f2d4bcc, float:0.6769378)
            r1.P(r0)
            r1.J()
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final boolean onBackPressed() {
            r1 = this;
            r0 = 0
            r1.y1(r0)
            r1 = 1
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r8) {
            r7 = this;
            super.onCreate(r8)
            r8 = 2132018320(0x7f140490, float:1.9674943E38)
            java.lang.String r2 = r7.getString(r8)
            K.n1 r3 = new K.n1
            r8 = 3
            r3.<init>(r7, r8)
            r4 = 0
            r5 = 0
            java.lang.String r1 = "temp_playlist_image_upload.png"
            r6 = 24
            r0 = r7
            Sb.s1 r7 = Sb.C2266q1.a(r0, r1, r2, r3, r4, r5, r6)
            r0.f38845d = r7
            return
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) {
            r4 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r5, r0)
            androidx.lifecycle.x r0 = E.a.g(r4)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$e r1 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$e
            r2 = 0
            r1.<init>(r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            android.view.View r4 = super.onCreateView(r5, r6, r7)
            return r4
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r1 = this;
            super.onDestroyView()
            androidx.fragment.app.t r1 = r1.getActivity()
            if (r1 == 0) goto L17
            android.view.Window r1 = r1.getWindow()
            if (r1 == 0) goto L17
            r0 = 0
            r1.setNavigationBarContrastEnforced(r0)
            r0 = 1
            p468x2.T.a(r1, r0)
        L17:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r3) {
            r2 = this;
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onSaveInstanceState(r3)
            z0.C0 r0 = r2.f38842a
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.String r1 = r2.f38846e
            r3.putBoolean(r1, r0)
            O4.w r0 = E1.M.g(r2)     // Catch: java.lang.IllegalArgumentException -> L27
            R4.m r0 = r0.f14735b     // Catch: java.lang.IllegalArgumentException -> L27
            r1 = 2131361920(0x7f0a0080, float:1.8343606E38)
            r0.e(r1)     // Catch: java.lang.IllegalArgumentException -> L27
            r0 = 1
            goto L28
        L27:
            r0 = 0
        L28:
            java.lang.String r2 = r2.f38847f
            r3.putBoolean(r2, r0)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r3, android.os.Bundle r4) {
            r2 = this;
            r0 = 3
            java.lang.String r1 = "view"
            kotlin.jvm.internal.l.g(r3, r1)
            super.onViewCreated(r3, r4)
            androidx.fragment.app.t r4 = r2.getActivity()
            if (r4 == 0) goto L27
            android.view.Window r4 = r4.getWindow()
            if (r4 == 0) goto L27
            r1 = 0
            p468x2.T.a(r4, r1)
            r1 = 1
            r4.setNavigationBarContrastEnforced(r1)
            J3.F r4 = new J3.F
            r4.<init>(r0)
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            x2.E.d.m(r3, r4)
        L27:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r3 = r2.x1()
            androidx.lifecycle.H r3 = r3.getStartEditSessionLiveData()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            O4.D r1 = new O4.D
            r1.<init>(r2, r0)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$sam$androidx_lifecycle_Observer$0 r0 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$sam$androidx_lifecycle_Observer$0
            r0.<init>(r1)
            r3.observe(r4, r0)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r3 = r2.x1()
            androidx.lifecycle.H r3 = r3.getEndEditSessionLiveData()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            U5.N r0 = new U5.N
            r1 = 2
            r0.<init>(r2, r1)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$sam$androidx_lifecycle_Observer$0 r2 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$sam$androidx_lifecycle_Observer$0
            r2.<init>(r0)
            r3.observe(r4, r2)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewStateRestored(android.os.Bundle r4) {
            r3 = this;
            super.onViewStateRestored(r4)
            r0 = 0
            if (r4 == 0) goto Ld
            java.lang.String r1 = r3.f38846e
            boolean r1 = r4.getBoolean(r1, r0)
            goto Le
        Ld:
            r1 = r0
        Le:
            if (r1 == 0) goto L49
            if (r4 == 0) goto L1d
            java.lang.String r1 = r3.f38847f
            boolean r4 = r4.getBoolean(r1, r0)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            goto L1e
        L1d:
            r4 = 0
        L1e:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1 = r3.x1()
            Nj.r0 r1 = r1.getPlaylistSaveJob()
            if (r1 == 0) goto L30
            boolean r1 = r1.isActive()
            r2 = 1
            if (r1 != r2) goto L30
            r0 = r2
        L30:
            if (r0 == 0) goto L46
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r3.x1()
            Nj.r0 r0 = r0.getPlaylistSaveJob()
            if (r0 == 0) goto L49
            com.apple.android.music.collection.mediaapi.fragment.k0 r1 = new com.apple.android.music.collection.mediaapi.fragment.k0
            r2 = 0
            r1.<init>(r3, r2, r4)
            r0.G(r1)
            return
        L46:
            r3.y1(r4)
        L49:
            return
    }

    public final void s1(p277n7.a.C0776a r20, int r21, X.C2677d r22, boolean r23, p308oi.l r24, p506z0.InterfaceC6988n r25, int r26) {
            r19 = this;
            r2 = r21
            r8 = r26
            r9 = 1
            r0 = 458473933(0x1b53c1cd, float:1.7516131E-22)
            r1 = r25
            z0.q r10 = r1.i(r0)
            r0 = r8 & 6
            r5 = r20
            if (r0 != 0) goto L1f
            boolean r0 = r10.C(r5)
            if (r0 == 0) goto L1c
            r0 = 4
            goto L1d
        L1c:
            r0 = 2
        L1d:
            r0 = r0 | r8
            goto L20
        L1f:
            r0 = r8
        L20:
            r1 = r8 & 48
            if (r1 != 0) goto L30
            boolean r1 = r10.e(r2)
            if (r1 == 0) goto L2d
            r1 = 32
            goto L2f
        L2d:
            r1 = 16
        L2f:
            r0 = r0 | r1
        L30:
            r1 = r8 & 384(0x180, float:5.38E-43)
            r4 = r22
            if (r1 != 0) goto L42
            boolean r1 = r10.O(r4)
            if (r1 == 0) goto L3f
            r1 = 256(0x100, float:3.59E-43)
            goto L41
        L3f:
            r1 = 128(0x80, float:1.8E-43)
        L41:
            r0 = r0 | r1
        L42:
            r1 = r8 & 3072(0xc00, float:4.305E-42)
            r6 = r23
            if (r1 != 0) goto L54
            boolean r1 = r10.c(r6)
            if (r1 == 0) goto L51
            r1 = 2048(0x800, float:2.87E-42)
            goto L53
        L51:
            r1 = 1024(0x400, float:1.435E-42)
        L53:
            r0 = r0 | r1
        L54:
            r1 = r8 & 24576(0x6000, float:3.4438E-41)
            r7 = r24
            if (r1 != 0) goto L66
            boolean r1 = r10.C(r7)
            if (r1 == 0) goto L63
            r1 = 16384(0x4000, float:2.2959E-41)
            goto L65
        L63:
            r1 = 8192(0x2000, float:1.148E-41)
        L65:
            r0 = r0 | r1
        L66:
            r1 = 196608(0x30000, float:2.75506E-40)
            r1 = r1 & r8
            if (r1 != 0) goto L7a
            r1 = r19
            boolean r3 = r10.C(r1)
            if (r3 == 0) goto L76
            r3 = 131072(0x20000, float:1.83671E-40)
            goto L78
        L76:
            r3 = 65536(0x10000, float:9.1835E-41)
        L78:
            r0 = r0 | r3
            goto L7c
        L7a:
            r1 = r19
        L7c:
            r3 = 74899(0x12493, float:1.04956E-40)
            r0 = r0 & r3
            r3 = 74898(0x12492, float:1.04954E-40)
            if (r0 != r3) goto L93
            boolean r0 = r10.j()
            if (r0 != 0) goto L8c
            goto L93
        L8c:
            r10.I()
            r16 = r10
            goto L119
        L93:
            java.lang.Object r0 = r10.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r3) goto La5
            z0.S r0 = p506z0.V.f85954a
            ei.e r0 = r10.p()
            z0.e1 r0 = I.B0.f(r0, r10)
        La5:
            Nj.G r0 = (Nj.G) r0
            r11 = 0
            if (r2 != 0) goto Lb8
            android.content.Context r12 = r1.getContext()
            if (r12 == 0) goto Ld7
            r11 = 2132017427(0x7f140113, float:1.9673132E38)
            java.lang.String r11 = r12.getString(r11)
            goto Ld7
        Lb8:
            android.content.Context r12 = r1.getContext()
            if (r12 == 0) goto Ld7
            int r11 = r2 + 1
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            int r13 = r4.o()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Object[] r11 = new java.lang.Object[]{r11, r13}
            r13 = 2132017428(0x7f140114, float:1.9673134E38)
            java.lang.String r11 = r12.getString(r13, r11)
        Ld7:
            O0.i$a r12 = O0.i.a.f14365a
            r13 = 1775181662(0x69cf1f5e, float:3.1299472E25)
            r10.P(r13)
            boolean r13 = r10.O(r11)
            java.lang.Object r14 = r10.A()
            if (r13 != 0) goto Leb
            if (r14 != r3) goto Lf4
        Leb:
            Sa.L r14 = new Sa.L
            r3 = 3
            r14.<init>(r11, r3)
            r10.t(r14)
        Lf4:
            oi.l r14 = (p308oi.l) r14
            r3 = 0
            r10.Y(r3)
            O0.i r11 = p447w1.v.a(r12, r14)
            r3 = r0
            com.apple.android.music.collection.mediaapi.fragment.o0 r0 = new com.apple.android.music.collection.mediaapi.fragment.o0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r1 = -693396069(0xffffffffd6ab9d9b, float:-9.43467E13)
            H0.h r15 = H0.i.c(r1, r9, r0, r10)
            r13 = 0
            r14 = 0
            r16 = r10
            r10 = r11
            r11 = 0
            r12 = 0
            r17 = 196608(0x30000, float:2.75506E-40)
            r18 = 30
            p446w0.T.a(r10, r11, r12, r13, r14, r15, r16, r17, r18)
        L119:
            z0.S0 r9 = r16.a0()
            if (r9 == 0) goto L133
            com.apple.android.music.collection.mediaapi.fragment.j0 r0 = new com.apple.android.music.collection.mediaapi.fragment.j0
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r9.f85921d = r0
        L133:
            return
    }

    public final void t1(java.lang.String r30, p308oi.l r31, p308oi.l r32, p308oi.l r33, boolean r34, p506z0.InterfaceC6988n r35, int r36) {
            r29 = this;
            r1 = r29
            r7 = r30
            r8 = r31
            r4 = r32
            java.lang.String r0 = "description"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "onCoverSelected"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "onCoverSaved"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "onSetDescription"
            r9 = r33
            kotlin.jvm.internal.l.g(r9, r0)
            r0 = -712542073(0xffffffffd5877887, float:-1.8618966E13)
            r2 = r35
            z0.q r10 = r2.i(r0)
            boolean r0 = r10.O(r7)
            r2 = 32
            if (r0 == 0) goto L31
            r0 = r2
            goto L33
        L31:
            r0 = 16
        L33:
            r0 = r36 | r0
            boolean r3 = r10.C(r8)
            if (r3 == 0) goto L3e
            r3 = 256(0x100, float:3.59E-43)
            goto L40
        L3e:
            r3 = 128(0x80, float:1.8E-43)
        L40:
            r0 = r0 | r3
            boolean r3 = r10.C(r4)
            if (r3 == 0) goto L4a
            r3 = 2048(0x800, float:2.87E-42)
            goto L4c
        L4a:
            r3 = 1024(0x400, float:1.435E-42)
        L4c:
            r0 = r0 | r3
            r3 = r34
            boolean r6 = r10.c(r3)
            if (r6 == 0) goto L58
            r6 = 131072(0x20000, float:1.83671E-40)
            goto L5a
        L58:
            r6 = 65536(0x10000, float:9.1835E-41)
        L5a:
            r0 = r0 | r6
            boolean r6 = r10.C(r1)
            if (r6 == 0) goto L64
            r6 = 1048576(0x100000, float:1.469368E-39)
            goto L66
        L64:
            r6 = 524288(0x80000, float:7.34684E-40)
        L66:
            r11 = r0 | r6
            r0 = 599187(0x92493, float:8.3964E-40)
            r0 = r0 & r11
            r6 = 599186(0x92492, float:8.39638E-40)
            if (r0 != r6) goto L7e
            boolean r0 = r10.j()
            if (r0 != 0) goto L78
            goto L7e
        L78:
            r10.I()
        L7b:
            r0 = r1
            goto L387
        L7e:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r1.x1()
            Qj.x0 r0 = r0.getData()
            z0.t0 r0 = C4.f.c(r0, r10)
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L7b
            z0.E1 r0 = p312p1.C5675o0.f67977t
            java.lang.Object r0 = r10.y(r0)
            p1.r1 r0 = (p312p1.r1) r0
            long r12 = r0.a()
            long r12 = r12 >> r2
            int r0 = (int) r12
            float r0 = com.apple.android.music.utils.ExtensionsKt.v(r10, r0)
            z0.E1 r2 = p312p1.C5675o0.f67966h
            java.lang.Object r2 = r10.y(r2)
            O1.c r2 = (O1.c) r2
            z0.E1 r12 = Rb.n.f17008c
            java.lang.Object r6 = r10.y(r12)
            bc.l r6 = (p036bc.l) r6
            float r14 = r6.f35822g
            kotlin.jvm.internal.C r6 = new kotlin.jvm.internal.C
            r6.<init>()
            float r13 = r1.f38844c
            float r0 = r0 - r13
            r15 = 2
            float r5 = (float) r15
            float r0 = r0 / r5
            r6.f62966a = r0
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r1.x1()
            Qj.x0 r0 = r0.getArtworkCovers()
            z0.t0 r0 = C4.f.c(r0, r10)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r5 = r1.x1()
            int r5 = r5.getCurrentCoverIndex()
            r15 = 1708965611(0x65dcbeeb, float:1.30305305E23)
            r10.P(r15)
            boolean r15 = r10.O(r0)
            java.lang.Object r3 = r10.A()
            r17 = r14
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r15 != 0) goto Lf1
            if (r3 != r14) goto Lfa
        Lf1:
            I.A0 r3 = new I.A0
            r15 = 6
            r3.<init>(r0, r15)
            r10.t(r3)
        Lfa:
            oi.a r3 = (p308oi.a) r3
            r15 = 0
            r10.Y(r15)
            X.d r3 = X.X.b(r3, r5, r10, r15)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r18 = r1.x1()
            long r18 = r18.getPid()
            java.lang.Long r15 = java.lang.Long.valueOf(r18)
            r18 = r0
            r0 = 1708968401(0x65dcc9d1, float:1.30330435E23)
            r10.P(r0)
            boolean r0 = r10.C(r1)
            r19 = r0
            java.lang.Object r0 = r10.A()
            if (r19 != 0) goto L126
            if (r0 != r14) goto L12f
        L126:
            F7.e r0 = new F7.e
            r4 = 3
            r0.<init>(r1, r4)
            r10.t(r0)
        L12f:
            oi.l r0 = (p308oi.l) r0
            r4 = 0
            r10.Y(r4)
            p506z0.V.c(r15, r0, r10)
            r0 = 1708973991(0x65dcdfa7, float:1.30380785E23)
            r10.P(r0)
            boolean r0 = r10.O(r3)
            r4 = r11 & 896(0x380, float:1.256E-42)
            r15 = 256(0x100, float:3.59E-43)
            if (r4 != r15) goto L14a
            r4 = 1
            goto L14b
        L14a:
            r4 = 0
        L14b:
            r0 = r0 | r4
            java.lang.Object r4 = r10.A()
            r15 = 0
            if (r0 != 0) goto L155
            if (r4 != r14) goto L15d
        L155:
            com.apple.android.music.collection.mediaapi.fragment.p0 r4 = new com.apple.android.music.collection.mediaapi.fragment.p0
            r4.<init>(r3, r8, r15)
            r10.t(r4)
        L15d:
            oi.p r4 = (p308oi.p) r4
            r0 = 0
            r10.Y(r0)
            p506z0.V.g(r3, r4, r10)
            O0.i$a r27 = O0.i.a.f14365a
            O0.e$a r0 = O0.c.a.f14351n
            S.e0 r4 = new S.e0
            r4.<init>(r0)
            r7 = 1065353216(0x3f800000, float:1.0)
            O0.i r4 = S.C2062f1.e(r4, r7)
            r15 = 1708985642(0x65dd0d2a, float:1.3048573E23)
            r10.P(r15)
            java.lang.Object r15 = r10.A()
            if (r15 != r14) goto L18a
            K.y0 r15 = new K.y0
            r7 = 3
            r15.<init>(r7)
            r10.t(r15)
        L18a:
            oi.l r15 = (p308oi.l) r15
            r7 = 0
            r10.Y(r7)
            O0.i r4 = p447w1.v.b(r4, r7, r15)
            com.apple.android.music.collection.mediaapi.fragment.d0 r15 = new com.apple.android.music.collection.mediaapi.fragment.d0
            r7 = 0
            r15.<init>(r7, r6, r2, r1)
            O0.i r7 = p252m1.C5460n0.a(r4, r15)
            float r2 = r6.f62966a
            r15 = 2
            S.T0 r16 = S.O0.a(r2, r15)
            X.n$a r2 = new X.n$a
            r2.<init>(r13)
            r4 = r0
            com.apple.android.music.collection.mediaapi.fragment.q0 r0 = new com.apple.android.music.collection.mediaapi.fragment.q0
            r13 = r4
            r4 = r5
            r6 = r18
            r5 = r32
            r18 = r2
            r2 = r3
            r3 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r3 = -706050909(0xffffffffd5ea84a3, float:-3.2231924E13)
            r4 = 1
            H0.h r23 = H0.i.c(r3, r4, r0, r10)
            r22 = 0
            r25 = 24576(0x6000, float:3.4438E-41)
            r0 = r14
            r14 = 1
            r3 = r12
            r12 = r16
            r16 = 0
            r4 = r15
            r15 = r17
            r17 = 0
            r5 = r13
            r13 = r18
            r18 = 0
            r19 = 0
            r6 = 0
            r20 = 0
            r21 = 0
            r26 = 16320(0x3fc0, float:2.2869E-41)
            r24 = r7
            r7 = r0
            r0 = r11
            r11 = r24
            r24 = r10
            r10 = r2
            r2 = r6
            r6 = 0
            X.A.a(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r11 = r10
            r10 = r24
            java.lang.Object r12 = r10.y(r3)
            bc.l r12 = (p036bc.l) r12
            float r12 = r12.f35822g
            java.lang.Object r13 = r10.y(r3)
            bc.l r13 = (p036bc.l) r13
            float r13 = r13.f35822g
            r22 = 0
            r24 = 0
            r25 = 10
            r21 = r12
            r23 = r13
            r20 = r27
            O0.i r12 = S.O0.j(r20, r21, r22, r23, r24, r25)
            r13 = r20
            r14 = 1709036214(0x65ddd2b6, float:1.3094124E23)
            r10.P(r14)
            java.lang.Object r14 = r10.y(r3)
            bc.l r14 = (p036bc.l) r14
            boolean r14 = r14.f35837x
            if (r14 != 0) goto L22b
            r14 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r13, r14)
            goto L240
        L22b:
            java.lang.Object r3 = r10.y(r3)
            bc.l r3 = (p036bc.l) r3
            float r3 = r3.f35832r
            O0.i r3 = S.C2062f1.s(r13, r3)
            S.e0 r14 = new S.e0
            r14.<init>(r5)
            O0.i r3 = r3.d1(r14)
        L240:
            r10.Y(r2)
            O0.i r3 = r12.d1(r3)
            int r12 = r0 >> 15
            r12 = r12 & 112(0x70, float:1.57E-43)
            r1.u1(r11, r10, r12)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r11 = r1.x1()
            Qj.x0 r11 = r11.getTitleToShow()
            z0.t0 r11 = C4.f.c(r11, r10)
            r12 = 1709062170(0x65de381a, float:1.3117503E23)
            r10.P(r12)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r12 = r1.x1()
            boolean r12 = r12.isEditMetaDataOnly()
            if (r12 == 0) goto L31e
            O0.i r12 = S.C2062f1.x(r13, r4)
            O0.e$b r13 = O0.c.a.f14349k
            O0.i r4 = S.C2062f1.v(r12, r13, r4)
            S.e0 r12 = new S.e0
            r12.<init>(r5)
            O0.i r13 = r4.d1(r12)
            r4 = 6
            float r4 = (float) r4
            r18 = 2
            r14 = r15
            r15 = 0
            r16 = r14
            r17 = r4
            O0.i r4 = S.O0.j(r13, r14, r15, r16, r17, r18)
            r5 = 1709075273(0x65de6b49, float:1.3129305E23)
            r10.P(r5)
            boolean r5 = r10.C(r1)
            java.lang.Object r12 = r10.A()
            if (r5 != 0) goto L29d
            if (r12 != r7) goto L2a6
        L29d:
            C9.k r12 = new C9.k
            r5 = 7
            r12.<init>(r1, r5)
            r10.t(r12)
        L2a6:
            oi.l r12 = (p308oi.l) r12
            r10.Y(r2)
            O0.i r4 = p447w1.v.b(r4, r2, r12)
            java.lang.Object r5 = r11.getValue()
            r11 = r5
            java.lang.String r11 = (java.lang.String) r11
            z0.E1 r5 = Rb.n.f17010e
            java.lang.Object r5 = r10.y(r5)
            bc.g r5 = (p036bc.g) r5
            g8.a r5 = r5.f35698a
            z1.X r13 = r5.d(r10)
            w0.u5 r5 = Xb.m.b(r10)
            z0.E1 r12 = Rb.n.f17009d
            java.lang.Object r12 = r10.y(r12)
            bc.a r12 = (p036bc.a) r12
            long r14 = r12.l
            r12 = 1060320051(0x3f333333, float:0.7)
            long r14 = V0.C2558y.b(r14, r12)
            r12 = -2
            w0.u5 r24 = p446w0.C6510u5.b(r5, r14, r6, r12)
            r5 = 1709081352(0x65de8308, float:1.3134781E23)
            r10.P(r5)
            boolean r5 = r10.C(r1)
            java.lang.Object r12 = r10.A()
            if (r5 != 0) goto L2f0
            if (r12 != r7) goto L2f9
        L2f0:
            Sb.K1 r12 = new Sb.K1
            r5 = 3
            r12.<init>(r1, r5)
            r10.t(r12)
        L2f9:
            oi.l r12 = (p308oi.l) r12
            r10.Y(r2)
            H0.h r16 = com.apple.android.music.collection.mediaapi.fragment.H.f38733a
            r23 = 0
            r26 = 1572864(0x180000, float:2.204052E-39)
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r27 = 0
            r28 = 16304(0x3fb0, float:2.2847E-41)
            r25 = r10
            r10 = r4
            Xb.m.a(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r10 = r25
        L31e:
            r10.Y(r2)
            r4 = r0 & 112(0x70, float:1.57E-43)
            r4 = r4 | 384(0x180, float:5.38E-43)
            int r0 = r0 >> 9
            r0 = r0 & 7168(0x1c00, float:1.0045E-41)
            r5 = r4 | r0
            r0 = r1
            r1 = r3
            r3 = r9
            r4 = r10
            r9 = r2
            r2 = r30
            r0.v1(r1, r2, r3, r4, r5)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r2 = r0.x1()
            boolean r2 = r2.getHidePublicSwitch()
            if (r2 != 0) goto L387
            android.content.Context r2 = r0.getContext()
            if (r2 == 0) goto L34e
            r3 = 2132019200(0x7f140800, float:1.9676728E38)
            java.lang.String r15 = r2.getString(r3)
            r2 = r15
            goto L34f
        L34e:
            r2 = r6
        L34f:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r3 = r0.x1()
            z0.t0 r3 = r3.getPlaylistPublicSwitchState()
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r4 = 1709110158(0x65def38e, float:1.3160727E23)
            r10.P(r4)
            boolean r4 = r10.C(r0)
            java.lang.Object r5 = r10.A()
            if (r4 != 0) goto L373
            if (r5 != r7) goto L37c
        L373:
            Sb.F5 r5 = new Sb.F5
            r4 = 5
            r5.<init>(r0, r4)
            r10.t(r5)
        L37c:
            r4 = r5
            oi.l r4 = (p308oi.l) r4
            r10.Y(r9)
            r6 = 0
            r5 = r10
            Sb.Q4.a(r1, r2, r3, r4, r5, r6)
        L387:
            z0.S0 r9 = r10.a0()
            if (r9 == 0) goto L3a1
            com.apple.android.music.collection.mediaapi.fragment.e0 r0 = new com.apple.android.music.collection.mediaapi.fragment.e0
            r1 = r29
            r2 = r30
            r4 = r32
            r5 = r33
            r6 = r34
            r7 = r36
            r3 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r9.f85921d = r0
        L3a1:
            return
    }

    public final void u1(X.C2677d r27, p506z0.InterfaceC6988n r28, int r29) {
            r26 = this;
            r0 = r26
            r1 = r27
            r2 = r29
            r3 = 0
            r5 = 1287955151(0x4cc4a2cf, float:1.0309388E8)
            r6 = r28
            z0.q r11 = r6.i(r5)
            r5 = 6
            r6 = r2 & 6
            r14 = 4
            if (r6 != 0) goto L21
            boolean r6 = r11.O(r1)
            if (r6 == 0) goto L1e
            r6 = r14
            goto L1f
        L1e:
            r6 = 2
        L1f:
            r6 = r6 | r2
            goto L22
        L21:
            r6 = r2
        L22:
            r7 = r2 & 48
            if (r7 != 0) goto L32
            boolean r7 = r11.C(r0)
            if (r7 == 0) goto L2f
            r7 = 32
            goto L31
        L2f:
            r7 = 16
        L31:
            r6 = r6 | r7
        L32:
            r15 = r6
            r6 = r15 & 19
            r7 = 18
            if (r6 != r7) goto L45
            boolean r6 = r11.j()
            if (r6 != 0) goto L40
            goto L45
        L40:
            r11.I()
            goto L20a
        L45:
            java.lang.Object r6 = r11.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r7) goto L57
            z0.S r6 = p506z0.V.f85954a
            ei.e r6 = r11.p()
            z0.e1 r6 = I.B0.f(r6, r11)
        L57:
            Nj.G r6 = (Nj.G) r6
            O0.i$a r8 = O0.i.a.f14365a
            r9 = 0
            r10 = 3
            O0.i r10 = S.C2062f1.v(r8, r9, r10)
            r12 = 1065353216(0x3f800000, float:1.0)
            O0.i r16 = S.C2062f1.e(r10, r12)
            float r18 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.d.f38855b
            float r20 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.d.f38856c
            r17 = 0
            r19 = 0
            r21 = 5
            O0.i r10 = S.O0.j(r16, r17, r18, r19, r20, r21)
            S.e$c r12 = S.C2057e.f18735e
            O0.e$b r13 = O0.c.a.f14348j
            S.a1 r12 = S.Y0.a(r12, r13, r11, r5)
            r16 = 1
            long r4 = r11.f86140T
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r11.T()
            O0.i r10 = O0.h.c(r10, r11)
            o1.g$a r13 = p291o1.InterfaceC5563g.f66765I
            r13.getClass()
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            boolean r9 = r11.f86139S
            if (r9 == 0) goto L9f
            r11.H(r13)
            goto La2
        L9f:
            r11.r()
        La2:
            o1.g$a$c r9 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r12, r9, r11)
            o1.g$a$e r9 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r9, r11)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r4, r5)
            o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r4)
            o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r10, r4, r11)
            r4 = 567273776(0x21cfe930, float:1.408859E-18)
            r11.P(r4)
            int r4 = r1.o()
            r5 = r3
        Lca:
            if (r5 >= r4) goto L202
            if (r5 != 0) goto Lde
            android.content.Context r9 = r0.getContext()
            if (r9 == 0) goto Ldc
            r10 = 2132017427(0x7f140113, float:1.9673132E38)
            java.lang.String r9 = r9.getString(r10)
            goto Lfd
        Ldc:
            r9 = 0
            goto Lfd
        Lde:
            android.content.Context r9 = r0.getContext()
            if (r9 == 0) goto Ldc
            int r10 = r5 + 1
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            int r12 = r1.o()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Object[] r10 = new java.lang.Object[]{r10, r12}
            r12 = 2132017428(0x7f140114, float:1.9673134E38)
            java.lang.String r9 = r9.getString(r12, r10)
        Lfd:
            S.r1 r10 = new S.r1
            r10.<init>()
            r12 = -57130293(0xfffffffffc9842cb, float:-6.324671E36)
            r11.P(r12)
            boolean r12 = r11.O(r9)
            java.lang.Object r13 = r11.A()
            if (r12 != 0) goto L114
            if (r13 != r7) goto L11c
        L114:
            com.apple.android.music.collection.mediaapi.fragment.f0 r13 = new com.apple.android.music.collection.mediaapi.fragment.f0
            r13.<init>(r9, r3)
            r11.t(r13)
        L11c:
            oi.l r13 = (p308oi.l) r13
            r11.Y(r3)
            O0.i r18 = p447w1.v.a(r10, r13)
            r9 = -57124228(0xfffffffffc985a7c, float:-6.328515E36)
            r11.P(r9)
            boolean r9 = r11.C(r6)
            r10 = r15 & 14
            if (r10 != r14) goto L136
            r10 = r16
            goto L137
        L136:
            r10 = r3
        L137:
            r9 = r9 | r10
            boolean r10 = r11.e(r5)
            r9 = r9 | r10
            java.lang.Object r10 = r11.A()
            if (r9 != 0) goto L145
            if (r10 != r7) goto L14d
        L145:
            Zb.k r10 = new Zb.k
            r10.<init>(r5, r6, r1)
            r11.t(r10)
        L14d:
            r22 = r10
            oi.a r22 = (p308oi.a) r22
            r11.Y(r3)
            r20 = 0
            r21 = 0
            r19 = 0
            r23 = 15
            O0.i r9 = K.U.c(r18, r19, r20, r21, r22, r23)
            z0.M r10 = r1.f25251u
            java.lang.Object r10 = r10.getValue()
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            if (r10 != r5) goto L182
            r10 = -57114951(0xfffffffffc987eb9, float:-6.334395E36)
            r11.P(r10)
            z0.E1 r10 = Rb.n.f17009d
            java.lang.Object r10 = r11.y(r10)
            bc.a r10 = (p036bc.a) r10
            long r12 = r10.l
        L17e:
            r11.Y(r3)
            goto L19a
        L182:
            r10 = -57113074(0xfffffffffc98860e, float:-6.3355846E36)
            r11.P(r10)
            z0.E1 r10 = Rb.n.f17009d
            java.lang.Object r10 = r11.y(r10)
            bc.a r10 = (p036bc.a) r10
            long r12 = r10.l
            r10 = 1045220557(0x3e4ccccd, float:0.2)
            long r12 = V0.C2558y.b(r12, r10)
            goto L17e
        L19a:
            if (r5 != 0) goto L1c9
            r10 = -1770396141(0xffffffff9679e613, float:-2.0186658E-25)
            r11.P(r10)
            r10 = 2131232680(0x7f0807a8, float:1.8081476E38)
            r14 = 6
            Z0.c r10 = p411u1.c.a(r10, r11, r14)
            float r14 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.d.f38854a
            O0.i r9 = S.C2062f1.n(r9, r14)
            r14 = r8
            r8 = r9
            r24 = r12
            r12 = r6
            r6 = r10
            r9 = r24
            r13 = 0
            r19 = r7
            r7 = 0
            r20 = r12
            r12 = 56
            r17 = 0
            p446w0.R1.b(r6, r7, r8, r9, r11, r12, r13)
            r11.Y(r3)
            goto L1ee
        L1c9:
            r20 = r6
            r19 = r7
            r14 = r8
            r17 = 0
            r6 = -1770042617(0xffffffff967f4b07, float:-2.062241E-25)
            r11.P(r6)
            float r6 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.d.f38857d
            O0.i r6 = S.C2062f1.n(r9, r6)
            a0.g r7 = p003a0.h.f28635a
            O0.i r6 = Kf.f.f(r6, r7)
            V0.a0$a r7 = V0.a0.f23213a
            O0.i r6 = K.C1565w.b(r6, r12, r7)
            S.C2076l.a(r6, r11, r3)
            r11.Y(r3)
        L1ee:
            r6 = 10
            float r6 = (float) r6
            O0.i r6 = S.C2062f1.n(r14, r6)
            E1.M.c(r6, r11)
            int r5 = r5 + 1
            r8 = r14
            r7 = r19
            r6 = r20
            r14 = 4
            goto Lca
        L202:
            r11.Y(r3)
            r3 = r16
            r11.Y(r3)
        L20a:
            z0.S0 r3 = r11.a0()
            if (r3 == 0) goto L217
            com.apple.android.music.collection.mediaapi.fragment.g0 r4 = new com.apple.android.music.collection.mediaapi.fragment.g0
            r4.<init>(r0, r1, r2)
            r3.f85921d = r4
        L217:
            return
    }

    public final void v1(O0.i r41, java.lang.String r42, p308oi.l<? super java.lang.String, kotlin.Unit> r43, p506z0.InterfaceC6988n r44, int r45) {
            r40 = this;
            r0 = r41
            r6 = r42
            r7 = r43
            r8 = r45
            r1 = -1438448046(0xffffffffaa430652, float:-1.7321672E-13)
            r2 = r44
            z0.q r15 = r2.i(r1)
            boolean r1 = r15.O(r0)
            r9 = 2
            if (r1 == 0) goto L1a
            r1 = 4
            goto L1b
        L1a:
            r1 = r9
        L1b:
            r1 = r1 | r8
            boolean r2 = r15.O(r6)
            if (r2 == 0) goto L25
            r2 = 32
            goto L27
        L25:
            r2 = 16
        L27:
            r1 = r1 | r2
            r2 = r8 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L38
            boolean r2 = r15.C(r7)
            if (r2 == 0) goto L35
            r2 = 256(0x100, float:3.59E-43)
            goto L37
        L35:
            r2 = 128(0x80, float:1.8E-43)
        L37:
            r1 = r1 | r2
        L38:
            r2 = r8 & 3072(0xc00, float:4.305E-42)
            r11 = r40
            if (r2 != 0) goto L4a
            boolean r2 = r15.C(r11)
            if (r2 == 0) goto L47
            r2 = 2048(0x800, float:2.87E-42)
            goto L49
        L47:
            r2 = 1024(0x400, float:1.435E-42)
        L49:
            r1 = r1 | r2
        L4a:
            r12 = r1
            r1 = r12 & 1171(0x493, float:1.641E-42)
            r2 = 1170(0x492, float:1.64E-42)
            if (r1 != r2) goto L5d
            boolean r1 = r15.j()
            if (r1 != 0) goto L58
            goto L5d
        L58:
            r15.I()
            goto L246
        L5d:
            z0.E1 r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r1 = r15.y(r1)
            android.content.Context r1 = (android.content.Context) r1
            r2 = 2132019217(0x7f140811, float:1.9676763E38)
            java.lang.String r3 = r1.getString(r2)
            java.lang.String r4 = " "
            java.lang.String r3 = J3.C1334e.a(r3, r4, r6)
            O0.i$a r4 = O0.i.a.f14365a
            r5 = -304865801(0xffffffffedd41df7, float:-8.205881E27)
            r15.P(r5)
            boolean r5 = r15.O(r3)
            java.lang.Object r13 = r15.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != 0) goto L88
            if (r13 != r14) goto L91
        L88:
            U5.I r13 = new U5.I
            r5 = 1
            r13.<init>(r3, r5)
            r15.t(r13)
        L91:
            oi.l r13 = (p308oi.l) r13
            r3 = 0
            r15.Y(r3)
            r5 = 1
            O0.i r4 = p447w1.v.b(r4, r5, r13)
            S.e$l r13 = S.C2057e.f18733c
            O0.e$a r5 = O0.c.a.f14350m
            S.z r5 = S.C2099x.a(r13, r5, r15, r3)
            long r10 = r15.f86140T
            int r10 = java.lang.Long.hashCode(r10)
            z0.J0 r11 = r15.T()
            O0.i r4 = O0.h.c(r4, r15)
            o1.g$a r16 = p291o1.InterfaceC5563g.f66765I
            r16.getClass()
            o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
            r15.G()
            boolean r13 = r15.f86139S
            if (r13 == 0) goto Lc4
            r15.H(r3)
            goto Lc7
        Lc4:
            r15.r()
        Lc7:
            o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r3, r15)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r11, r3, r15)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r10)
            o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r15, r3, r5)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r15, r3)
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r3, r15)
            java.lang.String r10 = r1.getString(r2)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.l.f(r10, r1)
            z0.E1 r11 = Rb.n.f17008c
            java.lang.Object r1 = r15.y(r11)
            bc.l r1 = (p036bc.l) r1
            float r2 = r1.f35822g
            r3 = 0
            r4 = 0
            r1 = 0
            r5 = 13
            r13 = 0
            O0.i r1 = S.O0.j(r0, r1, r2, r3, r4, r5)
            java.lang.Object r2 = r15.y(r11)
            bc.l r2 = (p036bc.l) r2
            float r2 = r2.f35828n
            O0.i r1 = S.C2062f1.f(r1, r2)
            r2 = 50641627(0x304badb, float:3.9005813E-37)
            r15.P(r2)
            java.lang.Object r2 = r15.A()
            if (r2 != r14) goto L122
            K.Z0 r2 = new K.Z0
            r3 = 1
            r2.<init>(r3)
            r15.t(r2)
        L122:
            oi.l r2 = (p308oi.l) r2
            r15.Y(r13)
            O0.i r1 = p447w1.v.a(r1, r2)
            O0.e$b r2 = O0.c.a.f14349k
            O0.i r1 = S.C2062f1.v(r1, r2, r9)
            z0.E1 r2 = Rb.n.f17009d
            java.lang.Object r3 = r15.y(r2)
            bc.a r3 = (p036bc.a) r3
            long r3 = r3.f35615B
            z0.E1 r5 = Rb.n.f17010e
            java.lang.Object r9 = r15.y(r5)
            bc.g r9 = (p036bc.g) r9
            g8.a r9 = r9.f35717u
            z1.X r29 = r9.d(r15)
            r28 = 0
            r31 = 0
            r16 = r13
            r9 = r14
            r13 = 0
            r30 = r15
            r15 = 0
            r18 = r16
            r16 = 0
            r19 = 256(0x100, float:3.59E-43)
            r17 = 0
            r21 = r18
            r20 = r19
            r18 = 0
            r22 = r20
            r20 = 0
            r23 = r21
            r21 = 0
            r24 = r22
            r25 = r23
            r22 = 0
            r26 = r24
            r24 = 0
            r27 = r25
            r25 = 0
            r32 = r26
            r26 = 0
            r33 = r27
            r27 = 0
            r34 = r32
            r32 = 0
            r35 = r33
            r33 = 131064(0x1fff8, float:1.8366E-40)
            r36 = r11
            r37 = r10
            r10 = r1
            r1 = r35
            r38 = r3
            r4 = r9
            r9 = r37
            r3 = r12
            r11 = r38
            p446w0.S5.b(r9, r10, r11, r13, r15, r16, r17, r18, r20, r21, r22, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            r15 = r30
            r9 = 50652763(0x304e65b, float:3.905575E-37)
            r15.P(r9)
            java.lang.Object r9 = r15.A()
            if (r9 != r4) goto L1b3
            com.apple.android.music.collection.mediaapi.fragment.h0 r9 = new com.apple.android.music.collection.mediaapi.fragment.h0
            r10 = 0
            r9.<init>(r10)
            r15.t(r9)
        L1b3:
            oi.l r9 = (p308oi.l) r9
            r15.Y(r1)
            O0.i r9 = p447w1.v.a(r0, r9)
            r10 = r36
            java.lang.Object r10 = r15.y(r10)
            bc.l r10 = (p036bc.l) r10
            float r10 = r10.f35828n
            O0.i r9 = S.C2062f1.f(r9, r10)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r10 = r40.x1()
            boolean r10 = r10.isPlaylistCollaborated()
            if (r10 == 0) goto L1e1
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r10 = r40.x1()
            boolean r10 = r10.isPlaylistHost()
            if (r10 == 0) goto L1df
            goto L1e1
        L1df:
            r10 = r1
            goto L1e2
        L1e1:
            r10 = 1
        L1e2:
            java.lang.Object r5 = r15.y(r5)
            bc.g r5 = (p036bc.g) r5
            g8.a r5 = r5.f35716t
            z1.X r5 = r5.d(r15)
            w0.u5 r11 = Xb.m.b(r15)
            java.lang.Object r2 = r15.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r12 = r2.l
            r2 = 0
            r14 = -2
            w0.u5 r14 = p446w0.C6510u5.b(r11, r12, r2, r14)
            r2 = 50661129(0x3050709, float:3.9093263E-37)
            r15.P(r2)
            r2 = r3 & 896(0x380, float:1.256E-42)
            r13 = 256(0x100, float:3.59E-43)
            if (r2 != r13) goto L20e
            r2 = 1
            goto L20f
        L20e:
            r2 = r1
        L20f:
            java.lang.Object r11 = r15.A()
            if (r2 != 0) goto L217
            if (r11 != r4) goto L220
        L217:
            F7.r r11 = new F7.r
            r2 = 5
            r11.<init>(r7, r2)
            r15.t(r11)
        L220:
            r2 = r11
            oi.l r2 = (p308oi.l) r2
            r15.Y(r1)
            H0.h r6 = com.apple.android.music.collection.mediaapi.fragment.H.f38734b
            r1 = r3 & 112(0x70, float:1.57E-43)
            r3 = 1572864(0x180000, float:2.204052E-39)
            r16 = r1 | r3
            r12 = 0
            r13 = 0
            r4 = 0
            r3 = r5
            r5 = 0
            r8 = 0
            r0 = r9
            r9 = 0
            r7 = r10
            r10 = 0
            r11 = 0
            r17 = 0
            r18 = 16176(0x3f30, float:2.2667E-41)
            r1 = r42
            Xb.m.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r0 = 1
            r15.Y(r0)
        L246:
            z0.S0 r6 = r15.a0()
            if (r6 == 0) goto L25d
            com.apple.android.music.collection.mediaapi.fragment.i0 r0 = new com.apple.android.music.collection.mediaapi.fragment.i0
            r1 = r40
            r2 = r41
            r3 = r42
            r4 = r43
            r5 = r45
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L25d:
            return
    }

    public final com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel x1() {
            r0 = this;
            ai.t r0 = r0.f38843b
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r0
            return r0
    }

    public final void y1(java.lang.Boolean r5) {
            r4 = this;
            if (r5 == 0) goto L7
            boolean r5 = r5.booleanValue()
            goto L16
        L7:
            O4.w r5 = E1.M.g(r4)     // Catch: java.lang.IllegalArgumentException -> L15
            R4.m r5 = r5.f14735b     // Catch: java.lang.IllegalArgumentException -> L15
            r0 = 2131361920(0x7f0a0080, float:1.8343606E38)
            r5.e(r0)     // Catch: java.lang.IllegalArgumentException -> L15
            r5 = 1
            goto L16
        L15:
            r5 = 0
        L16:
            if (r5 != 0) goto L1f
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r5 = r4.x1()
            r5.endSession()
        L1f:
            android.content.res.Resources r5 = r4.getResources()
            r0 = 2131427466(0x7f0b008a, float:1.847655E38)
            int r5 = r5.getInteger(r0)
            Ta.s r0 = Ta.C2393s.f21386a
            androidx.lifecycle.x r1 = E.a.g(r4)
            long r2 = (long) r5
            r0.getClass()
            Ta.C2393s.g(r1, r2)
            r4.finish()
            return
    }
}
