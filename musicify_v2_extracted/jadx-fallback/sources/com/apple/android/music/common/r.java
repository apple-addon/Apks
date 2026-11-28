package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class r implements com.apple.android.music.common.R0, com.apple.android.music.common.R0.a, p239l7.b {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final /* synthetic */ int f41690Q = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f41691H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f41692L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.String f41693M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Z6.f f41694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public J9.a f41695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.model.CollectionItemView f41697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.util.Map<java.lang.String, java.lang.Object> f41698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.util.Map<java.lang.String, java.lang.Object> f41699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.util.ArrayList f41700g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f41701h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.apple.android.music.model.BaseContentItem f41702j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.storeapi.model.BagConfig f41703k;
    public final java.lang.ref.WeakReference<com.apple.android.music.common.activity.BaseActivity> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public F9.a f41704x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f41705y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements kotlin.coroutines.Continuation<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.view.View f41706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.r f41707b;

        public a(com.apple.android.music.common.r r1, android.view.View r2) {
                r0 = this;
                r0.<init>()
                r0.f41707b = r1
                r0.f41706a = r2
                return
        }

        @Override // kotlin.coroutines.Continuation
        public final p108ei.e getContext() {
                r0 = this;
                ei.f r0 = p108ei.f.f57341a
                return r0
        }

        @Override // kotlin.coroutines.Continuation
        public final void resumeWith(java.lang.Object r4) {
                r3 = this;
                java.lang.String r4 = (java.lang.String) r4
                com.apple.android.music.common.r r0 = r3.f41707b
                com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
                android.net.Uri r4 = android.net.Uri.parse(r4)
                r1 = 0
                M9.s$a r4 = com.apple.android.music.utils.c1.a(r0, r4, r1)
                android.view.View r3 = r3.f41706a     // Catch: java.lang.Exception -> L17
                com.apple.android.music.common.r.V(r3, r4)     // Catch: java.lang.Exception -> L17
                return
            L17:
                boolean r3 = com.apple.android.music.utils.C4153i.v(r0)
                if (r3 == 0) goto L46
                M9.i r3 = M9.i.a()
                r3.getClass()
                android.content.Intent r3 = r4.f12368b
                if (r3 == 0) goto L29
                goto L53
            L29:
                boolean r3 = r0 instanceof M9.m
                if (r3 == 0) goto L53
                android.os.Bundle r3 = r4.f12367a
                java.lang.String r4 = "dialog_overlay"
                java.lang.Class<com.apple.android.music.navigation.NavigationIntentFragmentRequestCode> r2 = com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.class
                java.io.Serializable r4 = com.apple.android.music.utils.ExtensionsKt.l(r3, r4, r2)
                com.apple.android.music.navigation.NavigationIntentFragmentRequestCode r4 = (com.apple.android.music.navigation.NavigationIntentFragmentRequestCode) r4
                androidx.fragment.app.o r4 = com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.getFragmentForRequestCode(r4)
                M9.q r2 = new M9.q
                r2.<init>(r1)
                M9.i.b(r0, r4, r3, r2)
                goto L53
            L46:
                android.content.Intent r3 = r4.f12368b
                if (r3 == 0) goto L50
                r4 = 34
                r0.s0(r3, r4)
                goto L53
            L50:
                java.util.Objects.toString(r3)
            L53:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f41708a = null;

        static {
                com.apple.android.music.model.SocialProfileStatus[] r0 = com.apple.android.music.model.SocialProfileStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.common.r.b.f41708a = r0
                com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NOT_FOLLOWING     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = com.apple.android.music.common.r.b.f41708a     // Catch: java.lang.NoSuchFieldError -> L1d
                com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOWING     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = com.apple.android.music.common.r.b.f41708a     // Catch: java.lang.NoSuchFieldError -> L28
                com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOW_REQUESTED     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = com.apple.android.music.common.r.b.f41708a     // Catch: java.lang.NoSuchFieldError -> L33
                com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_BLOCKED     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                return
        }
    }

    public r(android.content.Context r2, Z6.f r3) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f41701h = r0
            r1.f41692L = r0
            r0 = 0
            r1.f41693M = r0
            r1.f41694a = r3
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            com.apple.android.music.common.activity.BaseActivity r2 = D1.v.j(r2)
            r3.<init>(r2)
            r1.l = r3
            com.apple.android.music.storeapi.model.BagConfig r2 = H.C1151a.b()
            r1.f41703k = r2
            if (r2 != 0) goto L36
            lb.b r2 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r2 = r2.d()
            Vi.N r3 = new Vi.N
            r0 = 1
            r3.<init>(r1, r0)
            com.apple.android.music.common.q r1 = new com.apple.android.music.common.q
            r1.<init>()
            r2.awaitBagConfigWithTimeout(r3, r1)
        L36:
            return
    }

    public static Kh.n J(com.apple.android.music.model.CollectionItemView r3) {
            java.lang.String r3 = O(r3)
            if (r3 == 0) goto L34
            android.net.Uri.parse(r3)
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.intent.action.SEND"
            r0.<init>(r1)
            java.lang.String r1 = "text/plain"
            r0.setType(r1)
            java.lang.String r1 = "android.intent.extra.TEXT"
            r0.putExtra(r1, r3)
            java.lang.String r1 = "android.intent.extra.SUBJECT"
            java.lang.String r2 = ""
            r0.putExtra(r1, r2)
            java.lang.String r1 = "sms_body"
            r0.putExtra(r1, r3)
            java.lang.String r1 = "label"
            android.content.ClipData r3 = android.content.ClipData.newPlainText(r1, r3)
            r0.setClipData(r3)
            Kh.n r3 = p522zh.i.h(r0)
            return r3
        L34:
            r3 = 0
            return r3
    }

    public static java.lang.String O(com.apple.android.music.model.CollectionItemView r2) {
            java.lang.String r0 = r2.getShortUrl()
            if (r0 == 0) goto Lc
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L10
        Lc:
            java.lang.String r0 = r2.getUrl()
        L10:
            if (r0 == 0) goto L46
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L46
            android.net.Uri r2 = android.net.Uri.parse(r0)
            java.util.Set r1 = r2.getQueryParameterNames()
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L33
            java.lang.String r2 = "?ls"
            boolean r1 = r0.contains(r2)
            if (r1 != 0) goto L46
            java.lang.String r2 = r0.concat(r2)
            return r2
        L33:
            java.util.Set r2 = r2.getQueryParameterNames()
            java.lang.String r1 = "ls"
            boolean r2 = r2.contains(r1)
            if (r2 == 0) goto L46
            java.lang.String r2 = "&ls"
            java.lang.String r2 = r0.concat(r2)
            return r2
        L46:
            return r0
    }

    public static void P(com.apple.android.music.common.activity.BaseActivity r3) {
            boolean r0 = r3 instanceof com.apple.android.music.common.MainActivity
            if (r0 == 0) goto L4a
            com.apple.android.music.common.MainActivity r3 = (com.apple.android.music.common.MainActivity) r3
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.lifecycle.f0 r0 = r3.getViewModelStore()
            androidx.lifecycle.e0$c r1 = r3.getDefaultViewModelProviderFactory()
            s3.a r3 = r3.getDefaultViewModelCreationExtras()
            java.lang.String r2 = "factory"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = "defaultCreationExtras"
            kotlin.jvm.internal.l.g(r3, r2)
            u3.d r2 = new u3.d
            r2.<init>(r0, r1, r3)
            java.lang.Class<com.apple.android.music.common.MainActivityViewModel> r3 = com.apple.android.music.common.MainActivityViewModel.class
            vi.d r3 = p287ni.a.k(r3)
            java.lang.String r0 = r3.h()
            if (r0 == 0) goto L42
            java.lang.String r1 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r0 = r1.concat(r0)
            androidx.lifecycle.b0 r3 = r2.a(r0, r3)
            com.apple.android.music.common.MainActivityViewModel r3 = (com.apple.android.music.common.MainActivityViewModel) r3
            r3.requestPlayerSheetCollapse()
            return
        L42:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Local and anonymous classes can not be ViewModels"
            r3.<init>(r0)
            throw r3
        L4a:
            return
    }

    public static boolean R(com.apple.android.music.common.activity.BaseActivity r4, com.apple.android.music.model.CollectionItemView r5) {
            boolean r0 = r4 instanceof com.apple.android.music.common.E
            if (r0 == 0) goto L4a
            com.apple.android.music.common.E r4 = (com.apple.android.music.common.E) r4
            java.lang.String r0 = r4.B()
            if (r0 == 0) goto L27
            java.lang.String r0 = "0"
            java.lang.String r1 = r4.B()
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L27
            java.lang.String r0 = r4.B()
            java.lang.String r1 = r5.getId()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L27
            goto L48
        L27:
            int r0 = r5.getContentType()
            r1 = 3
            if (r0 == r1) goto L32
            r1 = 4
            if (r0 == r1) goto L32
            goto L4a
        L32:
            long r0 = r4.G()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L4a
            long r0 = r4.G()
            long r4 = r5.getPersistentId()
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 != 0) goto L4a
        L48:
            r4 = 1
            return r4
        L4a:
            r4 = 0
            return r4
    }

    public static boolean T(int r1) {
            r0 = 2
            if (r1 == r0) goto L16
            r0 = 14
            if (r1 == r0) goto L16
            r0 = 27
            if (r1 == r0) goto L16
            r0 = 30
            if (r1 == r0) goto L16
            r0 = 31
            if (r1 != r0) goto L14
            goto L16
        L14:
            r1 = 0
            return r1
        L16:
            r1 = 1
            return r1
    }

    public static void V(android.view.View r2, M9.s.a r3) {
            android.os.Bundle r3 = r3.f12367a
            java.lang.String r0 = "intent_destination_id"
            r1 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            int r0 = r3.getInt(r0, r1)
            M9.p.o(r2, r0, r3)
            return
    }

    public static void h0(com.apple.android.music.model.CollectionItemView r0) {
            if (r0 == 0) goto L7
            int r0 = r0.getContentType()
            goto L8
        L7:
            r0 = 0
        L8:
            boolean r0 = T(r0)
            if (r0 == 0) goto L11
            M9.p.l()
        L11:
            return
    }

    public static void u0(android.app.Activity r6) {
            if (r6 == 0) goto L4c
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L24
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS
            if (r0 == r1) goto L20
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS
            if (r0 != r1) goto L24
        L20:
            r0 = 2132018719(0x7f14061f, float:1.9675753E38)
            goto L27
        L24:
            r0 = 2132018677(0x7f1405f5, float:1.9675667E38)
        L27:
            android.content.res.Resources r1 = r6.getResources()
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 1
            r2.<init>(r3)
            com.apple.android.music.commerce.fragments.b$d r3 = new com.apple.android.music.commerce.fragments.b$d
            r4 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r4 = r1.getString(r4)
            r5 = 0
            r3.<init>(r4, r5)
            r2.add(r3)
            com.apple.android.music.common.activity.BaseActivity r6 = (com.apple.android.music.common.activity.BaseActivity) r6
            java.lang.String r3 = ""
            java.lang.String r0 = r1.getString(r0)
            r6.n0(r3, r2, r0)
        L4c:
            return
    }

    public final android.util.Pair<java.lang.String, java.lang.Object>[] B(android.view.View r4) {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Map<java.lang.String, java.lang.Object> r1 = r3.f41699f
            if (r1 == 0) goto L1f
            java.lang.String r2 = "sectionName"
            boolean r1 = r1.containsKey(r2)
            if (r1 == 0) goto L1f
            android.util.Pair r1 = new android.util.Pair
            java.util.Map<java.lang.String, java.lang.Object> r3 = r3.f41699f
            java.lang.Object r3 = r3.get(r2)
            r1.<init>(r2, r3)
            r0.add(r1)
        L1f:
            if (r4 == 0) goto L38
            r3 = 2131363715(0x7f0a0783, float:1.8347247E38)
            java.lang.Object r1 = r4.getTag(r3)
            if (r1 == 0) goto L38
            android.util.Pair r1 = new android.util.Pair
            java.lang.String r2 = "kind"
            java.lang.Object r3 = r4.getTag(r3)
            r1.<init>(r2, r3)
            r0.add(r1)
        L38:
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L57
            int r3 = r0.size()
            android.util.Pair[] r3 = new android.util.Pair[r3]
            int r4 = r0.size()
            r1 = 0
        L49:
            if (r1 >= r4) goto L56
            java.lang.Object r2 = r0.get(r1)
            android.util.Pair r2 = (android.util.Pair) r2
            r3[r1] = r2
            int r1 = r1 + 1
            goto L49
        L56:
            return r3
        L57:
            r3 = 0
            return r3
    }

    public final void C(android.os.Bundle r3) {
            r2 = this;
            J9.a r0 = r2.f41695b
            if (r0 == 0) goto L14
            java.lang.String r0 = "intent_key_playlist_track_count"
            int r1 = r2.f41696c
            r3.putInt(r0, r1)
            int r2 = r2.f41705y
            int r2 = r2 + 1
            java.lang.String r0 = "intent_key_fragments_to_pop"
            r3.putInt(r0, r2)
        L14:
            return
    }

    public M9.s.a D(int r7, android.view.View r8, com.apple.android.music.common.activity.BaseActivity r9, com.apple.android.music.model.CollectionItemView r10) {
            r6 = this;
            r4 = 0
            r0 = r6
            r2 = r7
            r5 = r8
            r1 = r9
            r3 = r10
            M9.s$a r6 = r0.E(r1, r2, r3, r4, r5)
            return r6
    }

    public M9.s.a E(com.apple.android.music.common.activity.BaseActivity r1, int r2, com.apple.android.music.model.CollectionItemView r3, java.lang.String r4, android.view.View r5) {
            r0 = this;
            M9.s$a r0 = r0.G(r1, r2, r3, r4, r5)
            return r0
    }

    public M9.s.a F(int r7, android.view.View r8, com.apple.android.music.common.activity.BaseActivity r9, com.apple.android.music.model.CollectionItemView r10) {
            r6 = this;
            r4 = 0
            r0 = r6
            r2 = r7
            r5 = r8
            r1 = r9
            r3 = r10
            M9.s$a r6 = r0.G(r1, r2, r3, r4, r5)
            return r6
    }

    public M9.s.a G(com.apple.android.music.common.activity.BaseActivity r2, int r3, com.apple.android.music.model.CollectionItemView r4, java.lang.String r5, android.view.View r6) {
            r1 = this;
            if (r5 != 0) goto L6
            java.lang.String r5 = r4.getUrl()
        L6:
            Z6.f r2 = r1.f41694a
            boolean r0 = r2 instanceof com.apple.android.music.model.PageModule
            if (r0 == 0) goto L13
            com.apple.android.music.model.PageModule r2 = (com.apple.android.music.model.PageModule) r2
            java.lang.String r2 = r2.getPlayActivityFeatureName()
            goto L14
        L13:
            r2 = 0
        L14:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            if (r6 == 0) goto L1e
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.e(r6, r0)
        L1e:
            java.lang.String r6 = "intent_destination_id"
            r0.putInt(r6, r3)
            java.lang.String r3 = r4.getId()
            java.lang.String r6 = "adamId"
            r0.putString(r6, r3)
            java.lang.String r3 = "url"
            r0.putString(r3, r5)
            java.lang.String r3 = "medialibrary_pid"
            long r5 = r4.getPersistentId()
            r0.putLong(r3, r5)
            java.lang.String r3 = "intent_key_content_type"
            int r5 = r4.getContentType()
            r0.putInt(r3, r5)
            java.lang.String r3 = "titleOfPage"
            java.lang.String r5 = r4.getTitle()
            r0.putString(r3, r5)
            java.lang.String r3 = "intent_key_recommendation_id"
            java.lang.String r5 = r4.getRecommendationId()
            r0.putString(r3, r5)
            java.lang.String r3 = "KEY_RECOMMENDATION_ID"
            java.lang.String r5 = r4.getRecommendationId()
            r0.putString(r3, r5)
            java.lang.String r3 = "intent_key_library_downloaded_music"
            boolean r5 = r1.S()
            r0.putBoolean(r3, r5)
            java.lang.String r3 = "playActivityFeatureNameSuffix"
            r0.putString(r3, r2)
            java.lang.String r2 = "intent_key_ignore_downloadd_mode"
            boolean r3 = r1.l0()
            r0.putBoolean(r2, r3)
            boolean r2 = r4 instanceof com.apple.android.music.model.ArtistCollectionItem
            if (r2 == 0) goto L91
            com.apple.android.music.model.ArtistCollectionItem r4 = (com.apple.android.music.model.ArtistCollectionItem) r4
            com.apple.android.music.model.Artwork r2 = r4.artwork
            if (r2 == 0) goto L91
            java.lang.String r3 = "artwork_url"
            java.lang.String r2 = r2.url
            r0.putString(r3, r2)
            com.apple.android.music.model.Artwork r2 = r4.artwork
            int r2 = r2.getBgColor()
            java.lang.String r3 = "artwork_background_color"
            r0.putInt(r3, r2)
        L91:
            J9.a r2 = r1.f41695b
            if (r2 == 0) goto L98
            r1.C(r0)
        L98:
            F9.a r1 = r1.f41704x
            if (r1 == 0) goto La1
            java.lang.String r2 = "intent_key_filter_by_entity"
            r0.putParcelable(r2, r1)
        La1:
            M9.s$a r1 = new M9.s$a
            r1.<init>(r0)
            return r1
    }

    public final M9.s.a H(int r4, android.view.View r5, com.apple.android.music.common.activity.BaseActivity r6, com.apple.android.music.model.CollectionItemView r7) {
            r3 = this;
            J9.a r0 = r3.f41695b
            if (r0 == 0) goto Lb
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.d(r5)
            if (r0 == 0) goto Lb
            goto L17
        Lb:
            int r0 = r7.getContentType()
            r1 = 26
            if (r0 == r1) goto L17
            r0 = 2131361880(0x7f0a0058, float:1.8343525E38)
            goto L1a
        L17:
            r0 = 2131361881(0x7f0a0059, float:1.8343527E38)
        L1a:
            M9.s$a r5 = r3.D(r0, r5, r6, r7)
            android.os.Bundle r0 = r5.f12367a
            boolean r1 = r3.m0(r6, r7)
            java.lang.String r2 = "launchMode"
            if (r1 == 0) goto L2d
            r1 = 1
            r0.putInt(r2, r1)
            goto L31
        L2d:
            r1 = 0
            r0.putInt(r2, r1)
        L31:
            java.lang.String r1 = "intent_key_item_adapter_position"
            r0.putInt(r1, r4)
            java.lang.String r4 = "intent_key_add_item_to_playlist_in_mode"
            boolean r6 = r3.m0(r6, r7)
            r0.putBoolean(r4, r6)
            java.lang.String r4 = "intent_key_library_downloaded_music"
            boolean r6 = r3.S()
            r0.putBoolean(r4, r6)
            java.lang.String r4 = r3.f41693M
            if (r4 == 0) goto L51
            java.lang.String r6 = "highlightItemId"
            r0.putString(r6, r4)
        L51:
            r3.C(r0)
            return r5
    }

    public final com.apple.android.music.common.activity.BaseActivity I() {
            r0 = this;
            java.lang.ref.WeakReference<com.apple.android.music.common.activity.BaseActivity> r0 = r0.l
            java.lang.Object r0 = r0.get()
            com.apple.android.music.common.activity.BaseActivity r0 = (com.apple.android.music.common.activity.BaseActivity) r0
            return r0
    }

    public final com.apple.android.music.common.activity.BaseActivity K() {
            r0 = this;
            java.lang.ref.WeakReference<com.apple.android.music.common.activity.BaseActivity> r0 = r0.l
            java.lang.Object r0 = r0.get()
            com.apple.android.music.common.activity.BaseActivity r0 = (com.apple.android.music.common.activity.BaseActivity) r0
            return r0
    }

    public java.util.ArrayList L(int r8, com.apple.android.music.model.CollectionItemView r9) {
            r7 = this;
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r7
            r2 = r8
            r1 = r9
            java.util.ArrayList r7 = r0.N(r1, r2, r3, r4, r5, r6)
            return r7
    }

    public java.util.ArrayList M(com.apple.android.music.model.CollectionItemView r8, int r9, java.lang.String r10, java.lang.String r11) {
            r7 = this;
            r4 = 0
            r5 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r6 = r11
            java.util.ArrayList r7 = r0.N(r1, r2, r3, r4, r5, r6)
            return r7
    }

    public final java.util.ArrayList N(com.apple.android.music.model.CollectionItemView r2, int r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7) {
            r1 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.HashMap r2 = com.apple.android.music.metrics.b.a(r2, r3, r4, r5, r6, r7)
            r0.add(r2)
            java.util.Map<java.lang.String, java.lang.Object> r1 = r1.f41698e
            if (r1 == 0) goto L13
            r0.add(r1)
        L13:
            return r0
    }

    public boolean Q() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean S() {
            r0 = this;
            boolean r0 = r0 instanceof com.apple.android.music.library2.LibraryDownloadsEpoxyController.a
            return r0
    }

    public final void U(androidx.fragment.app.ActivityC2871t r10, com.apple.android.music.model.CollectionItemView r11, com.apple.android.music.model.CollectionItemView r12, int r13, boolean r14, com.apple.android.music.common.actionsheet.J r15) {
            r9 = this;
            long r0 = r11.getPersistentId()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L1e
            long r4 = r11.getPersistentId()
            java.lang.String r0 = java.lang.String.valueOf(r4)
            int r4 = r11.getContentType()
            M6.d r0 = F9.o.k(r0, r4, r2, r3)
            goto L2a
        L1e:
            java.lang.String r0 = r11.getId()
            int r4 = r11.getContentType()
            M6.d r0 = F9.o.k(r0, r4, r1, r3)
        L2a:
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 == 0) goto Lba
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            boolean r4 = r4.isReady()
            if (r4 == 0) goto Lba
            if (r0 == 0) goto Lba
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            int r5 = r11.getContentType()
            if (r5 == r2) goto L85
            r2 = 2
            if (r5 == r2) goto L85
            r2 = 3
            if (r5 == r2) goto L7a
            r2 = 4
            if (r5 == r2) goto L74
            r2 = 5
            if (r5 == r2) goto L7a
            r2 = 27
            if (r5 == r2) goto L69
            r2 = 30
            if (r5 == r2) goto L5e
            r2 = r3
            goto L8a
        L5e:
            N6.f$a r2 = new N6.f$a
            r2.<init>()
            N6.g$c r5 = N6.g.c.MediaTypeMovie
            r2.c(r5)
            goto L8a
        L69:
            N6.f$a r2 = new N6.f$a
            r2.<init>()
            N6.g$c r5 = N6.g.c.MediaTypeTVShow
            r2.c(r5)
            goto L8a
        L74:
            N6.i$a r2 = new N6.i$a
            r2.<init>()
            goto L8a
        L7a:
            N6.a$b r2 = new N6.a$b
            r2.<init>()
            N6.a$a r5 = N6.a.EnumC0127a.COMPILATION
            r2.b(r5)
            goto L8a
        L85:
            N6.f$a r2 = new N6.f$a
            r2.<init>()
        L8a:
            if (r2 == 0) goto L92
            r2.f13181f = r1
            N6.g r3 = r2.a()
        L92:
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            zh.m r0 = r4.C(r0, r3)
            zh.l r1 = p502yh.a.a()
            Mh.m r0 = r0.i(r1)
            com.apple.android.music.common.h r1 = new com.apple.android.music.common.h
            r2 = r9
            r4 = r10
            r3 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            r8 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            com.apple.android.music.common.k r2 = new com.apple.android.music.common.k
            r5 = r9
            r6 = r11
            r7 = r12
            r3 = r13
            r8 = r14
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r0.j(r1, r2)
            return
        Lba:
            r9.q0(r10, r11, r12, r13, r14)
            return
    }

    public final void W(com.apple.android.music.model.CollectionItemView r16, int r17, boolean r18, java.lang.String r19, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType r20, android.view.View r21, java.lang.String r22) {
            r15 = this;
            r1 = r16
            r0 = r17
            r2 = r19
            r6 = r21
            r3 = r22
            r4 = 1
            com.apple.android.music.common.activity.BaseActivity r5 = r15.K()
            boolean r7 = r1.isFolder()
            java.lang.String r8 = "intent_key_is_editing_collaboration_playlist"
            java.lang.String r9 = "launchMode"
            if (r7 == 0) goto L5b
            r7 = 2131363528(0x7f0a06c8, float:1.8346867E38)
            M9.s$a r5 = r15.D(r7, r6, r5, r1)
            android.os.Bundle r7 = r5.f12367a
            java.lang.String r10 = "intent_key_library_detail_title"
            java.lang.String r11 = r1.getTitle()
            r7.putString(r10, r11)
            r7.putInt(r9, r4)
            com.apple.android.music.model.CollectionItemView r9 = r15.f41697d
            if (r9 == 0) goto L37
            java.lang.String r10 = "intent_key_add_item_to_playlist"
            r7.putSerializable(r10, r9)
        L37:
            int r9 = r15.f41705y
            if (r9 == 0) goto L44
            int r10 = r9 + 1
            r15.f41705y = r10
            java.lang.String r10 = "intent_key_fragments_to_pop"
            r7.putInt(r10, r9)
        L44:
            boolean r9 = r15.f41692L
            r7.putBoolean(r8, r9)
            com.apple.android.music.library.model.LibrarySections r8 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS
            int r8 = r8.getPosition()
            java.lang.String r9 = "intent_key_library_detail_pagetype_position"
            r7.putInt(r9, r8)
            java.lang.String r8 = "intent_key_is_playlist_folder"
            r7.putBoolean(r8, r4)
            r7 = r5
            goto Lb2
        L5b:
            r7 = 2131361925(0x7f0a0085, float:1.8343616E38)
            M9.s$a r7 = r15.D(r7, r6, r5, r1)
            boolean r10 = r1 instanceof com.apple.android.music.model.Playlist
            if (r10 == 0) goto L96
            r10 = r1
            com.apple.android.music.model.Playlist r10 = (com.apple.android.music.model.Playlist) r10
            android.os.Bundle r11 = r7.f12367a
            java.lang.String r12 = "cloudUId"
            java.lang.String r13 = r10.getCloudLibraryUniversalId()
            r11.putString(r12, r13)
            boolean r11 = r10.isFavoritesPlaylist()
            android.os.Bundle r12 = r7.f12367a
            java.lang.String r13 = "intent_key_favorite_songs_playlist"
            r12.putBoolean(r13, r11)
            java.lang.String r11 = "query_collaboration_data"
            boolean r13 = r10.getIsCollaborativeInCatalog()
            r12.putBoolean(r11, r13)
            java.lang.String r11 = "intent_key_is_playlist_public"
            boolean r10 = r10.isPublic()
            r12.putBoolean(r11, r10)
            boolean r10 = r15.f41692L
            r12.putBoolean(r8, r10)
        L96:
            android.os.Bundle r8 = r7.f12367a
            boolean r5 = r15.m0(r5, r1)
            if (r5 == 0) goto La2
            r8.putInt(r9, r4)
            goto La6
        La2:
            r4 = 0
            r8.putInt(r9, r4)
        La6:
            r4 = r1
            com.apple.android.music.model.PlaylistCollectionItem r4 = (com.apple.android.music.model.PlaylistCollectionItem) r4
            boolean r4 = r4.hasTrackBadges()
            java.lang.String r5 = "hasTrackBadges"
            r8.putBoolean(r5, r4)
        Lb2:
            long r4 = r1.getParentPersistentId()
            android.os.Bundle r8 = r7.f12367a
            java.lang.String r9 = "intent_key_new_playlist_parent_pid"
            r8.putLong(r9, r4)
            r15.C(r8)
            J9.a r4 = r15.f41695b
            if (r4 == 0) goto Lc8
            V(r6, r7)
            return
        Lc8:
            com.apple.android.music.model.CollectionItemView r4 = r15.f41697d
            if (r4 == 0) goto Ld6
            boolean r4 = r1.isFolder()
            if (r4 == 0) goto Ld6
            V(r6, r7)
            return
        Ld6:
            boolean r4 = r15.p0()
            if (r4 != 0) goto L123
            if (r18 == 0) goto L10d
            com.apple.android.music.common.activity.BaseActivity r8 = r15.K()
            java.util.ArrayList r13 = r15.M(r1, r0, r2, r3)
            com.apple.android.music.metrics.b r15 = com.apple.android.music.metrics.b.INSTANCE
            java.lang.String r15 = r1.getRoomUrl()
            if (r15 != 0) goto Lf2
            java.lang.String r15 = r1.getUrl()
        Lf2:
            r12 = r15
            java.util.HashMap r14 = new java.util.HashMap
            r14.<init>()
            java.lang.String r15 = "navigateTo"
            java.lang.String r0 = r1.getTitle()
            r14.put(r15, r0)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r9 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.playlist
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r10 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r11 = r1.getId()
            com.apple.android.music.metrics.b.t(r8, r9, r10, r11, r12, r13, r14)
            goto L123
        L10d:
            com.apple.android.music.common.activity.BaseActivity r4 = r15.K()
            java.util.ArrayList r2 = r15.M(r1, r0, r2, r3)
            java.util.Map<java.lang.String, java.lang.Object> r5 = r15.f41699f
            com.apple.android.music.metrics.b r15 = com.apple.android.music.metrics.b.INSTANCE
            java.lang.String r3 = r1.getId()
            r0 = r4
            r4 = r20
            com.apple.android.music.metrics.b.D(r0, r1, r2, r3, r4, r5)
        L123:
            V(r6, r7)
            return
    }

    public final void X(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            r0 = 0
            com.apple.android.music.model.CollectionItemView r2 = r2.toCollectionItemView(r0)
            com.apple.android.music.common.activity.BaseActivity r0 = r1.K()
            com.apple.android.music.metrics.b.P(r0, r2)
            com.apple.android.music.common.activity.BaseActivity r0 = r1.K()
            F9.a r1 = r1.f41704x
            com.apple.android.music.player.L0.b(r1, r0, r2)
            return
    }

    public final void Y(com.apple.android.music.mediaapi.models.MediaEntity r8, java.lang.String r9, boolean r10) {
            r7 = this;
            r0 = 0
            if (r8 != 0) goto L5
            goto L113
        L5:
            r1 = 0
            com.apple.android.music.model.CollectionItemView r8 = r8.toCollectionItemView(r1)
            if (r8 != 0) goto Le
            goto L113
        Le:
            com.apple.android.music.common.activity.BaseActivity r2 = r7.K()
            if (r2 == 0) goto L113
            boolean r2 = r8 instanceof com.apple.android.music.model.BaseContentItem
            if (r2 == 0) goto L113
            boolean r2 = r8.isDownloaded()
            if (r2 == 0) goto L69
            com.apple.android.music.settings.services.MediaTransferService$b r2 = com.apple.android.music.settings.services.MediaTransferService.f49220f
            com.apple.android.music.settings.services.MediaTransferService$b r3 = com.apple.android.music.settings.services.MediaTransferService.b.ONGOING
            if (r2 != r3) goto L69
            com.apple.android.music.common.activity.BaseActivity r8 = r7.K()
            com.apple.android.music.commerce.fragments.b$c r9 = new com.apple.android.music.commerce.fragments.b$c
            r9.<init>()
            com.apple.android.music.common.activity.BaseActivity r10 = r7.K()
            android.content.res.Resources r10 = r10.getResources()
            r0 = 2132018946(0x7f140702, float:1.9676213E38)
            java.lang.String r10 = r10.getString(r0)
            r9.f40223a = r10
            com.apple.android.music.download.g r10 = com.apple.android.music.settings.services.MediaTransferService.f49219e
            com.apple.android.music.download.g r0 = com.apple.android.music.download.g.SDCARD
            if (r10 != r0) goto L54
            com.apple.android.music.common.activity.BaseActivity r7 = r7.K()
            android.content.res.Resources r7 = r7.getResources()
            r10 = 2132018944(0x7f140700, float:1.9676209E38)
            java.lang.String r7 = r7.getString(r10)
            goto L63
        L54:
            com.apple.android.music.common.activity.BaseActivity r7 = r7.K()
            android.content.res.Resources r7 = r7.getResources()
            r10 = 2132018942(0x7f1406fe, float:1.9676205E38)
            java.lang.String r7 = r7.getString(r10)
        L63:
            r9.f40224b = r7
            r8.l0(r9)
            return
        L69:
            boolean r2 = r8.isDownloaded()
            if (r2 == 0) goto L113
            boolean r2 = r8 instanceof com.apple.android.music.model.BasePlaybackItem
            if (r2 == 0) goto L77
            r2 = r8
            com.apple.android.music.model.BasePlaybackItem r2 = (com.apple.android.music.model.BasePlaybackItem) r2
            goto L78
        L77:
            r2 = r1
        L78:
            r3 = 1
            if (r2 == 0) goto L8c
            int r2 = r2.getPlaybackEndpointType()
            r4 = 2
            if (r2 != r4) goto L8c
            com.apple.android.music.common.activity.BaseActivity r7 = r7.K()
            com.apple.android.music.model.BaseContentItem r8 = (com.apple.android.music.model.BaseContentItem) r8
            com.apple.android.music.common.actionsheet.C3413e.C0(r1, r7, r8, r3)
            return
        L8c:
            if (r10 == 0) goto L103
            com.apple.android.music.common.activity.BaseActivity r7 = r7.K()
            com.apple.android.music.model.BaseContentItem r8 = (com.apple.android.music.model.BaseContentItem) r8
            java.util.ArrayList r9 = new java.util.ArrayList
            r10 = 3
            r9.<init>(r10)
            r10 = 2132020081(0x7f140b71, float:1.9678515E38)
            r2 = 2132020084(0x7f140b74, float:1.9678521E38)
            r4 = 2132020082(0x7f140b72, float:1.9678517E38)
            r5 = 2132020083(0x7f140b73, float:1.967852E38)
            int r10 = com.apple.android.music.common.actionsheet.C3427s.a(r10, r2, r4, r5)
            java.lang.String r10 = r7.getString(r10)
            com.apple.android.music.commerce.fragments.b$e r2 = com.apple.android.music.commerce.fragments.C3368b.e.VERTICAL
            com.apple.android.music.commerce.fragments.b$d r4 = new com.apple.android.music.commerce.fragments.b$d
            r5 = 2132020079(0x7f140b6f, float:1.967851E38)
            java.lang.String r5 = r7.getString(r5)
            com.apple.android.music.common.actionsheet.b r6 = new com.apple.android.music.common.actionsheet.b
            r6.<init>(r7, r0, r8)
            r4.<init>(r5, r6)
            r9.add(r4)
            com.apple.android.music.commerce.fragments.b$d r4 = new com.apple.android.music.commerce.fragments.b$d
            r5 = 2132018227(0x7f140433, float:1.9674755E38)
            java.lang.String r5 = r7.getString(r5)
            com.apple.android.music.common.actionsheet.c r6 = new com.apple.android.music.common.actionsheet.c
            r6.<init>(r7, r0, r8)
            r4.<init>(r5, r6)
            r8 = 2131100725(0x7f060435, float:1.781384E38)
            int r8 = r7.getColor(r8)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r4.f40231c = r8
            r9.add(r4)
            com.apple.android.music.commerce.fragments.b$d r8 = new com.apple.android.music.commerce.fragments.b$d
            r0 = 2132017813(0x7f140295, float:1.9673915E38)
            java.lang.String r0 = r7.getString(r0)
            r8.<init>(r0, r1)
            com.apple.android.music.commerce.fragments.b$c r8 = I6.P.d(r9, r8)
            r8.f40224b = r10
            r8.f40225c = r9
            r8.f40226d = r3
            if (r2 == 0) goto Lff
            r8.f40228f = r2
        Lff:
            r7.l0(r8)
            return
        L103:
            com.apple.android.music.common.activity.BaseActivity r10 = r7.K()
            com.apple.android.music.metrics.b.N(r10, r8)
            com.apple.android.music.common.activity.BaseActivity r7 = r7.K()
            com.apple.android.music.model.BaseContentItem r8 = (com.apple.android.music.model.BaseContentItem) r8
            F9.o.y(r7, r8, r9)
        L113:
            return
    }

    public final void Z(M9.s.a r9, com.apple.android.music.model.CollectionItemView r10, android.view.View r11) {
            r8 = this;
            J9.a r0 = r8.f41695b
            if (r0 == 0) goto L8
            V(r11, r9)
            return
        L8:
            com.apple.android.music.common.activity.BaseActivity r1 = r8.K()
            r0 = 0
            java.util.ArrayList r6 = r8.L(r0, r10)
            com.apple.android.music.metrics.b r8 = com.apple.android.music.metrics.b.INSTANCE
            java.lang.String r8 = r10.getRoomUrl()
            if (r8 != 0) goto L1d
            java.lang.String r8 = r10.getUrl()
        L1d:
            r5 = r8
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r4 = r10.getTitle()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r8 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.SEE_ALL
            java.util.HashMap r7 = r8.getActionDetail()
            com.apple.android.music.metrics.b.t(r1, r2, r3, r4, r5, r6, r7)
            V(r11, r9)
            return
    }

    public final void a0(com.apple.android.music.model.CollectionItemView r27, android.view.View r28, int r29, com.apple.android.music.common.actionsheet.J r30) {
            r26 = this;
            r0 = r26
            r1 = r27
            r6 = r28
            r2 = r29
            r3 = r30
            r4 = 1
            boolean r5 = r1 instanceof com.apple.android.music.model.ItemWrapper
            if (r5 == 0) goto L15
            com.apple.android.music.model.ItemWrapper r1 = (com.apple.android.music.model.ItemWrapper) r1
            com.apple.android.music.model.CollectionItemView r1 = r1.getSourceItem()
        L15:
            r8 = r1
            r1 = 0
            if (r3 == 0) goto L1c
            java.lang.String r3 = r3.f40802g
            goto L1d
        L1c:
            r3 = r1
        L1d:
            com.apple.android.music.common.activity.BaseActivity r5 = r0.K()
            P(r5)
            if (r8 == 0) goto L827
            if (r6 == 0) goto L3b
            r5 = 2131363720(0x7f0a0788, float:1.8347257E38)
            java.lang.Object r7 = r6.getTag(r5)
            boolean r7 = r7 instanceof com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType
            if (r7 == 0) goto L3b
            java.lang.Object r5 = r6.getTag(r5)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r5 = (com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType) r5
            r11 = r5
            goto L3c
        L3b:
            r11 = r1
        L3c:
            if (r11 == 0) goto L43
            java.lang.String r5 = r11.getTargetName()
            goto L44
        L43:
            r5 = r1
        L44:
            int r7 = r8.getContentType()
            r9 = 26
            if (r7 == r9) goto L7cc
            r9 = 27
            if (r7 == r9) goto L777
            r10 = 30
            if (r7 == r10) goto L777
            r10 = 31
            if (r7 == r10) goto L273
            r10 = 33
            if (r7 == r10) goto L6fd
            r10 = 40
            java.lang.String r12 = "navigateTo"
            if (r7 == r10) goto L685
            r10 = 42
            if (r7 == r10) goto L273
            r10 = 45
            if (r7 == r10) goto L2a8
            r10 = 52
            java.lang.String r15 = "titleOfPage"
            r14 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            java.lang.String r9 = "intent_destination_id"
            if (r7 == r10) goto L5da
            r10 = 57
            if (r7 == r10) goto L5de
            r10 = 36
            if (r7 == r10) goto L273
            r10 = 37
            if (r7 == r10) goto L5da
            java.lang.String r10 = "kind"
            r13 = 2131363714(0x7f0a0782, float:1.8347245E38)
            switch(r7) {
                case 0: goto L58c;
                case 1: goto L273;
                case 2: goto L273;
                case 3: goto L557;
                case 4: goto L549;
                case 5: goto L557;
                case 6: goto L45a;
                case 7: goto L3eb;
                case 8: goto L3eb;
                case 9: goto L2df;
                case 10: goto L2ac;
                case 11: goto L2a8;
                case 12: goto L279;
                default: goto L89;
            }
        L89:
            switch(r7) {
                case 14: goto L273;
                case 15: goto L180;
                case 16: goto L8e;
                default: goto L8c;
            }
        L8c:
            goto L827
        L8e:
            boolean r7 = r8 instanceof com.apple.android.music.model.Link
            if (r7 == 0) goto L827
            r7 = r8
            com.apple.android.music.model.Link r7 = (com.apple.android.music.model.Link) r7
            java.lang.String r7 = r7.getFeature()
            java.lang.String r10 = r8.getUrl()
            android.net.Uri r10 = android.net.Uri.parse(r10)
            java.lang.String r12 = r10.getHost()
            java.lang.String r13 = r10.getPath()
            if (r7 == 0) goto Lbb
            boolean r15 = r7.isEmpty()
            if (r15 != 0) goto Lbb
            java.lang.String r15 = "replay"
            boolean r7 = r7.equalsIgnoreCase(r15)
            if (r7 == 0) goto Lbb
            r7 = r4
            goto Lbc
        Lbb:
            r7 = 0
        Lbc:
            if (r12 == 0) goto Lc8
            java.lang.String r15 = "replay.music.apple.com"
            boolean r12 = r12.contains(r15)
            if (r12 == 0) goto Lc8
            r12 = r4
            goto Lc9
        Lc8:
            r12 = 0
        Lc9:
            if (r13 == 0) goto Ld4
            java.lang.String r15 = "concerts"
            boolean r13 = r13.contains(r15)
            if (r13 == 0) goto Ld4
            goto Ld5
        Ld4:
            r4 = 0
        Ld5:
            if (r4 == 0) goto Ldb
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r11 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.category
            java.lang.String r5 = "categoryBrick"
        Ldb:
            p200j8.w.c()
            com.apple.android.music.storeapi.model.BagConfig r13 = r0.f41703k
            if (r13 == 0) goto Led
            boolean r13 = r13.isReplayInAppWebViewEnabled()
            if (r13 == 0) goto Led
            if (r7 != 0) goto Lef
            if (r12 == 0) goto Led
            goto Lef
        Led:
            r9 = r11
            goto L135
        Lef:
            boolean r4 = A.b.g()
            if (r4 == 0) goto L110
            Qb.a r4 = Qb.a.f15781a
            r4.getClass()
            boolean r4 = Qb.a.j()
            if (r4 != 0) goto L101
            goto L110
        L101:
            r1 = 2131364160(0x7f0a0940, float:1.834815E38)
            android.os.Bundle r1 = F9.f.b(r1, r9)
            int r4 = r1.getInt(r9, r14)
            M9.p.o(r6, r4, r1)
            goto L11e
        L110:
            lh.b r4 = p248lh.b.b()
            com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload r6 = new com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload
            java.lang.String r7 = "subscribe"
            r6.<init>(r7, r1, r1)
            r4.f(r6)
        L11e:
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            java.util.ArrayList r7 = r0.M(r8, r2, r5, r3)
            java.util.Map<java.lang.String, java.lang.Object> r10 = r0.f41699f
            com.apple.android.music.metrics.b r0 = com.apple.android.music.metrics.b.INSTANCE
            r6 = r8
            java.lang.String r8 = r6.getId()
            r5 = r1
            r9 = r11
            com.apple.android.music.metrics.b.D(r5, r6, r7, r8, r9, r10)
            return
        L135:
            if (r4 == 0) goto L15a
            boolean r4 = p200j8.w.c()
            if (r4 == 0) goto L15a
            java.lang.String r1 = r8.getUrl()
            p200j8.w.b(r6, r1)
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            java.util.ArrayList r7 = r0.M(r8, r2, r5, r3)
            java.util.Map<java.lang.String, java.lang.Object> r10 = r0.f41699f
            com.apple.android.music.metrics.b r0 = com.apple.android.music.metrics.b.INSTANCE
            r6 = r8
            java.lang.String r8 = r6.getId()
            r5 = r1
            com.apple.android.music.metrics.b.D(r5, r6, r7, r8, r9, r10)
            return
        L15a:
            r6 = r8
            com.apple.android.music.common.activity.BaseActivity r4 = r0.K()
            com.apple.android.music.navigation.deeplink.e r7 = com.apple.android.music.navigation.deeplink.C3836e.f45607a
            java.lang.String r7 = "activity"
            kotlin.jvm.internal.l.g(r4, r7)
            r7 = 12
            com.apple.android.music.navigation.deeplink.C3836e.c(r10, r4, r1, r7)
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            java.util.ArrayList r7 = r0.M(r6, r2, r5, r3)
            java.util.Map<java.lang.String, java.lang.Object> r10 = r0.f41699f
            com.apple.android.music.metrics.b r0 = com.apple.android.music.metrics.b.INSTANCE
            java.lang.String r8 = r6.getId()
            r5 = r1
            com.apple.android.music.metrics.b.D(r5, r6, r7, r8, r9, r10)
            return
        L180:
            java.lang.String r7 = r8.getUrl()
            if (r7 == 0) goto L827
            java.lang.String r7 = r8.getUrl()
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L827
            com.apple.android.music.common.activity.BaseActivity r7 = r0.K()
            java.lang.String r9 = r8.getUrl()
            android.net.Uri r9 = android.net.Uri.parse(r9)
            M9.s$a r4 = com.apple.android.music.utils.c1.a(r7, r9, r4)
            android.os.Bundle r14 = r4.f12367a
            java.lang.String r7 = "is_store_page_intent"
            r9 = 0
            boolean r7 = r14.getBoolean(r7, r9)
            if (r7 == 0) goto L1b8
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
            if (r0 == 0) goto L827
            r1 = 2131364443(0x7f0a0a5b, float:1.8348723E38)
            M9.p.b(r0, r1, r14)
            return
        L1b8:
            java.lang.String r7 = r8.getUrl()
            android.net.Uri r7 = android.net.Uri.parse(r7)
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
            com.apple.android.music.utils.d1 r10 = com.apple.android.music.utils.c1.f51239a
            r10.b(r7, r9)
            java.lang.String r7 = "page_code"
            r10 = -1
            int r7 = r9.getInt(r7, r10)
            r9 = 27
            if (r7 != r9) goto L205
            com.apple.android.music.common.activity.BaseActivity r16 = r0.K()
            java.util.ArrayList r21 = r0.M(r8, r2, r5, r3)
            com.apple.android.music.metrics.b r0 = com.apple.android.music.metrics.b.INSTANCE
            java.lang.String r0 = r8.getRoomUrl()
            if (r0 != 0) goto L1e9
            java.lang.String r0 = r8.getUrl()
        L1e9:
            r20 = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = r8.getTitle()
            r0.put(r12, r1)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r17 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.menuItem
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r18 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r19 = r8.getTitle()
            r22 = r0
            com.apple.android.music.metrics.b.t(r16, r17, r18, r19, r20, r21, r22)
            goto L261
        L205:
            java.lang.Object r7 = r6.getTag(r13)
            java.util.HashMap r12 = new java.util.HashMap
            r12.<init>()
            boolean r9 = r7 instanceof p448w2.b
            if (r9 == 0) goto L220
            w2.b r7 = (p448w2.b) r7
            F r9 = r7.f80194a
            java.lang.String r9 = r9.toString()
            S r7 = r7.f80195b
            r12.put(r9, r7)
            goto L247
        L220:
            boolean r9 = r7 instanceof kotlin.Pair
            if (r9 == 0) goto L236
            kotlin.Pair r7 = (kotlin.Pair) r7
            java.lang.Object r9 = r7.getFirst()
            java.lang.String r9 = r9.toString()
            java.lang.Object r7 = r7.getSecond()
            r12.put(r9, r7)
            goto L247
        L236:
            boolean r9 = r7 instanceof android.util.Pair
            if (r9 == 0) goto L247
            android.util.Pair r7 = (android.util.Pair) r7
            java.lang.Object r9 = r7.first
            java.lang.String r9 = r9.toString()
            java.lang.Object r7 = r7.second
            r12.put(r9, r7)
        L247:
            r7 = 2131363719(0x7f0a0787, float:1.8347255E38)
            java.lang.Object r7 = r6.getTag(r7)
            boolean r9 = r7 instanceof java.lang.String
            if (r9 == 0) goto L255
            r1 = r7
            java.lang.String r1 = (java.lang.String) r1
        L255:
            r10 = r1
            com.apple.android.music.common.activity.BaseActivity r7 = r0.K()
            java.util.ArrayList r9 = r0.M(r8, r2, r5, r3)
            com.apple.android.music.metrics.b.D(r7, r8, r9, r10, r11, r12)
        L261:
            java.lang.String r0 = r8.getTitle()
            r14.putString(r15, r0)
            if (r3 == 0) goto L26f
            java.lang.String r0 = "KEY_RECOMMENDATION_ID"
            r14.putString(r0, r3)
        L26f:
            V(r6, r4)
            return
        L273:
            r11 = r2
            r13 = r3
            r3 = r6
            r2 = r0
            goto L705
        L279:
            java.lang.String r1 = r8.getId()
            if (r1 != 0) goto L281
            goto L827
        L281:
            boolean r1 = r0.p0()
            if (r1 != 0) goto L299
            com.apple.android.music.common.activity.BaseActivity r7 = r0.K()
            java.util.ArrayList r9 = r0.M(r8, r2, r5, r3)
            com.apple.android.music.metrics.b r1 = com.apple.android.music.metrics.b.INSTANCE
            java.lang.String r10 = r8.getId()
            r12 = 0
            com.apple.android.music.metrics.b.D(r7, r8, r9, r10, r11, r12)
        L299:
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            r2 = 2131362508(0x7f0a02cc, float:1.8344799E38)
            M9.s$a r0 = r0.F(r2, r6, r1, r8)
            V(r6, r0)
            return
        L2a8:
            r2 = r0
            r3 = r6
            goto L676
        L2ac:
            java.lang.String r1 = r8.getId()
            if (r1 != 0) goto L2b4
            goto L827
        L2b4:
            J9.a r1 = r0.f41695b
            if (r1 != 0) goto L2d0
            boolean r1 = r0.p0()
            if (r1 != 0) goto L2d0
            com.apple.android.music.common.activity.BaseActivity r7 = r0.K()
            java.util.ArrayList r9 = r0.M(r8, r2, r5, r3)
            com.apple.android.music.metrics.b r1 = com.apple.android.music.metrics.b.INSTANCE
            java.lang.String r10 = r8.getId()
            r12 = 0
            com.apple.android.music.metrics.b.D(r7, r8, r9, r10, r11, r12)
        L2d0:
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            r2 = 2131362508(0x7f0a02cc, float:1.8344799E38)
            M9.s$a r0 = r0.F(r2, r6, r1, r8)
            V(r6, r0)
            return
        L2df:
            J9.a r5 = r0.f41695b
            if (r5 != 0) goto L827
            boolean r5 = r8 instanceof com.apple.android.music.model.RadioStation
            if (r5 == 0) goto L396
            java.lang.Object r5 = r6.getTag(r13)
            boolean r7 = r5 instanceof p448w2.b
            if (r7 == 0) goto L2fb
            android.util.Pair r7 = new android.util.Pair
            w2.b r5 = (p448w2.b) r5
            F r9 = r5.f80194a
            S r5 = r5.f80195b
            r7.<init>(r9, r5)
            goto L320
        L2fb:
            boolean r7 = r5 instanceof kotlin.Pair
            if (r7 == 0) goto L30f
            android.util.Pair r7 = new android.util.Pair
            kotlin.Pair r5 = (kotlin.Pair) r5
            java.lang.Object r9 = r5.getFirst()
            java.lang.Object r5 = r5.getSecond()
            r7.<init>(r9, r5)
            goto L320
        L30f:
            boolean r7 = r5 instanceof android.util.Pair
            if (r7 == 0) goto L31f
            android.util.Pair r7 = new android.util.Pair
            android.util.Pair r5 = (android.util.Pair) r5
            java.lang.Object r9 = r5.first
            java.lang.Object r5 = r5.second
            r7.<init>(r9, r5)
            goto L320
        L31f:
            r7 = r1
        L320:
            java.util.Map<java.lang.String, java.lang.Object> r5 = r0.f41699f
            if (r5 == 0) goto L338
            java.lang.String r9 = "sectionName"
            boolean r5 = r5.containsKey(r9)
            if (r5 == 0) goto L338
            android.util.Pair r5 = new android.util.Pair
            java.util.Map<java.lang.String, java.lang.Object> r12 = r0.f41699f
            java.lang.Object r12 = r12.get(r9)
            r5.<init>(r9, r12)
            goto L339
        L338:
            r5 = r1
        L339:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r12 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.card
            if (r11 != r12) goto L353
            android.util.Pair r10 = new android.util.Pair
            Y6.a r12 = Y6.a.NAVIGATE
            java.lang.String r12 = r12.name()
            java.lang.String r13 = "actionSubType"
            r10.<init>(r13, r12)
            r9.add(r10)
            goto L380
        L353:
            r12 = r8
            com.apple.android.music.model.RadioStation r12 = (com.apple.android.music.model.RadioStation) r12
            android.util.Pair r13 = new android.util.Pair
            boolean r14 = r12.isLiveEventNow()
            if (r14 != 0) goto L368
            boolean r12 = r12.isLiveRadio()
            if (r12 == 0) goto L365
            goto L368
        L365:
            r16 = 0
            goto L36a
        L368:
            r16 = r4
        L36a:
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r16)
            java.lang.String r14 = "isLive"
            r13.<init>(r14, r12)
            r9.add(r13)
            android.util.Pair r12 = new android.util.Pair
            java.lang.String r13 = "radioStation"
            r12.<init>(r10, r13)
            r9.add(r12)
        L380:
            if (r7 == 0) goto L385
            r9.add(r7)
        L385:
            if (r5 == 0) goto L38a
            r9.add(r5)
        L38a:
            int r5 = r9.size()
            android.util.Pair[] r5 = new android.util.Pair[r5]
            r9.toArray(r5)
            r7 = r11
            r11 = r5
            goto L398
        L396:
            r7 = r11
            r11 = r1
        L398:
            r5 = 2131363717(0x7f0a0785, float:1.834725E38)
            java.lang.Object r9 = r6.getTag(r5)
            boolean r9 = r9 instanceof java.lang.String
            if (r9 == 0) goto L3aa
            java.lang.Object r5 = r6.getTag(r5)
            java.lang.String r5 = (java.lang.String) r5
            goto L3ab
        L3aa:
            r5 = r1
        L3ab:
            r9 = 2131363716(0x7f0a0784, float:1.8347249E38)
            java.lang.Object r10 = r6.getTag(r9)
            boolean r10 = r10 instanceof java.lang.String
            if (r10 == 0) goto L3bc
            java.lang.Object r1 = r6.getTag(r9)
            java.lang.String r1 = (java.lang.String) r1
        L3bc:
            if (r7 == 0) goto L3bf
            goto L3c2
        L3bf:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.shelfItem
            r7 = r6
        L3c2:
            N8.f$a r9 = new N8.f$a
            r9.<init>()
            r9.f13263b = r4
            if (r3 == 0) goto L3ce
            r8.setRecommendationId(r3)
        L3ce:
            com.apple.android.music.common.activity.BaseActivity r10 = r0.K()
            r6 = r3
            java.lang.String r3 = r7.getTargetName()
            r4 = r5
            r5 = r1
            r1 = r8
            java.util.ArrayList r0 = r0.N(r1, r2, r3, r4, r5, r6)
            r6 = r1
            N8.f r5 = r9.a()
            r9 = 0
            r8 = r6
            r6 = r10
            r10 = r0
            com.apple.android.music.player.L0.F(r5, r6, r7, r8, r9, r10, r11)
            return
        L3eb:
            r7 = r3
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            r3 = 2131363528(0x7f0a06c8, float:1.8346867E38)
            M9.s$a r1 = r0.D(r3, r6, r1, r8)
            android.os.Bundle r1 = r1.f12367a
            r1.putInt(r9, r3)
            int r3 = r8.getContentType()
            r10 = 7
            if (r3 == r10) goto L40a
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.ALBUMS
            int r3 = r3.getPosition()
            goto L410
        L40a:
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.COMPOSERS
            int r3 = r3.getPosition()
        L410:
            java.lang.String r10 = "intent_key_library_detail_pagetype_position"
            r1.putInt(r10, r3)
            java.lang.String r3 = "intent_key_ignore_downloadd_mode"
            boolean r10 = r0.l0()
            r1.putBoolean(r3, r10)
            java.lang.String r3 = "intent_key_show_albums"
            r1.putBoolean(r3, r4)
            java.lang.String r3 = "intent_key_show_albums_for_type"
            int r4 = r8.getContentType()
            r1.putInt(r3, r4)
            java.lang.String r3 = "intent_key_library_detail_title"
            java.lang.String r4 = r8.getTitle()
            r1.putString(r3, r4)
            boolean r3 = r0.p0()
            if (r3 != 0) goto L451
            com.apple.android.music.common.activity.BaseActivity r3 = r0.K()
            r4 = r9
            java.util.ArrayList r9 = r0.M(r8, r2, r5, r7)
            com.apple.android.music.metrics.b r0 = com.apple.android.music.metrics.b.INSTANCE
            java.lang.String r10 = r8.getId()
            r12 = 0
            r7 = r3
            r0 = r4
            com.apple.android.music.metrics.b.D(r7, r8, r9, r10, r11, r12)
            goto L452
        L451:
            r0 = r9
        L452:
            int r0 = r1.getInt(r0, r14)
            M9.p.o(r6, r0, r1)
            return
        L45a:
            r7 = r3
            java.lang.String r1 = r8.getId()
            if (r1 != 0) goto L463
            goto L827
        L463:
            J9.a r1 = r0.f41695b
            if (r1 != 0) goto L4e4
            java.util.ArrayList r22 = r0.M(r8, r2, r5, r7)
            if (r6 == 0) goto L4d3
            r1 = 2131363713(0x7f0a0781, float:1.8347243E38)
            java.lang.Object r2 = r6.getTag(r1)
            if (r2 == 0) goto L4d3
            java.lang.Object r2 = r6.getTag(r1)
            boolean r2 = r2 instanceof java.lang.String
            if (r2 == 0) goto L4d3
            java.lang.String r2 = r8.getRoomUrl()
            if (r2 == 0) goto L48b
            java.lang.String r2 = r8.getRoomUrl()
        L488:
            r21 = r2
            goto L490
        L48b:
            java.lang.String r2 = r8.getUrl()
            goto L488
        L490:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r3 = r8.getTitle()
            r2.put(r12, r3)
            com.apple.android.music.common.activity.BaseActivity r3 = r0.K()
            int r5 = r8.getContentType()
            java.lang.String r3 = com.apple.android.music.utils.L0.b(r3, r5)
            boolean r5 = android.text.TextUtils.isEmpty(r3)
            if (r5 != 0) goto L4b1
            r2.put(r10, r3)
        L4b1:
            com.apple.android.music.common.activity.BaseActivity r17 = r0.K()
            if (r11 == 0) goto L4ba
        L4b7:
            r18 = r11
            goto L4bd
        L4ba:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r11 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.shelfItem
            goto L4b7
        L4bd:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r19 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r20 = r8.getId()
            java.lang.Object r1 = r6.getTag(r1)
            r25 = r1
            java.lang.String r25 = (java.lang.String) r25
            r24 = 0
            r23 = r2
            com.apple.android.music.metrics.b.u(r17, r18, r19, r20, r21, r22, r23, r24, r25)
            goto L4e4
        L4d3:
            com.apple.android.music.common.activity.BaseActivity r7 = r0.K()
            java.util.Map<java.lang.String, java.lang.Object> r12 = r0.f41699f
            com.apple.android.music.metrics.b r1 = com.apple.android.music.metrics.b.INSTANCE
            java.lang.String r10 = r8.getId()
            r9 = r22
            com.apple.android.music.metrics.b.D(r7, r8, r9, r10, r11, r12)
        L4e4:
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            boolean r2 = r8 instanceof com.apple.android.music.model.ArtistCollectionItem
            if (r2 == 0) goto L50f
            r2 = r8
            com.apple.android.music.model.ArtistCollectionItem r2 = (com.apple.android.music.model.ArtistCollectionItem) r2
            java.lang.String r2 = r2.getArtistId()
            androidx.fragment.app.o r3 = M9.p.j(r1)
            boolean r5 = r3 instanceof com.apple.android.music.profiles.GenericProfileFragment
            if (r5 == 0) goto L50f
            com.apple.android.music.profiles.GenericProfileFragment r3 = (com.apple.android.music.profiles.GenericProfileFragment) r3
            com.apple.android.music.profiles.GenericProfileViewModel r3 = r3.getVm()
            java.lang.String r3 = r3.getId()
            if (r3 == 0) goto L50f
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L50f
            r2 = r4
            goto L510
        L50f:
            r2 = 0
        L510:
            boolean r3 = r8 instanceof com.apple.android.music.model.CuratorCollectionItem
            if (r3 == 0) goto L533
            java.lang.String r3 = r8.getId()
            androidx.fragment.app.o r1 = M9.p.j(r1)
            boolean r5 = r1 instanceof com.apple.android.music.profiles.GenericProfileFragment
            if (r5 == 0) goto L533
            com.apple.android.music.profiles.GenericProfileFragment r1 = (com.apple.android.music.profiles.GenericProfileFragment) r1
            com.apple.android.music.profiles.GenericProfileViewModel r1 = r1.getVm()
            java.lang.String r1 = r1.getId()
            if (r1 == 0) goto L533
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L533
            goto L534
        L533:
            r4 = 0
        L534:
            if (r2 != 0) goto L827
            if (r4 == 0) goto L53a
            goto L827
        L53a:
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            r2 = 2131362056(0x7f0a0108, float:1.8343882E38)
            M9.s$a r0 = r0.F(r2, r6, r1, r8)
            V(r6, r0)
            return
        L549:
            r7 = r3
            if (r7 == 0) goto L54f
            r8.setRecommendationId(r7)
        L54f:
            r3 = 0
            r4 = r5
            r1 = r8
            r5 = r11
            r0.W(r1, r2, r3, r4, r5, r6, r7)
            return
        L557:
            r13 = r3
            r3 = r6
            r9 = r11
            r11 = r2
            r2 = r0
            J9.a r0 = r2.f41695b
            if (r0 == 0) goto L7d1
            boolean r0 = r2.p0()
            if (r0 != 0) goto L57b
            com.apple.android.music.common.activity.BaseActivity r0 = r2.K()
            java.util.ArrayList r7 = r2.M(r8, r11, r5, r13)
            com.apple.android.music.metrics.b r1 = com.apple.android.music.metrics.b.INSTANCE
            r6 = r8
            java.lang.String r8 = r6.getId()
            r10 = 0
            r5 = r0
            com.apple.android.music.metrics.b.D(r5, r6, r7, r8, r9, r10)
            r8 = r6
        L57b:
            if (r13 == 0) goto L580
            r8.setRecommendationId(r13)
        L580:
            com.apple.android.music.common.activity.BaseActivity r0 = r2.K()
            M9.s$a r0 = r2.H(r11, r3, r0, r8)
            V(r3, r0)
            return
        L58c:
            r2 = r0
            boolean r0 = r8 instanceof p013ab.d
            if (r0 == 0) goto L827
            boolean r0 = p202ja.T0.b()
            if (r0 != 0) goto L827
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r3 = "title"
            java.lang.String r4 = r8.getLabel()
            r0.put(r3, r4)
            com.apple.android.music.common.activity.BaseActivity r9 = r2.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r10 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r11 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            ab.d r8 = (p013ab.d) r8
            r15 = 0
            r16 = 0
            java.lang.String r12 = "SocialProfile"
            r13 = 0
            r14 = 0
            r17 = 0
            com.apple.android.music.metrics.b.u(r9, r10, r11, r12, r13, r14, r15, r16, r17)
            com.apple.android.music.common.activity.BaseActivity r0 = r2.K()
            if (r0 == 0) goto L827
            com.apple.android.music.common.activity.BaseActivity r2 = r2.K()
            if (r2 == 0) goto L5d3
            java.lang.String r2 = r2.getMetricPageContext()
            if (r2 == 0) goto L5d3
            java.lang.String r1 = "pageContext"
            android.os.Bundle r1 = F9.g.d(r1, r2)
        L5d3:
            r2 = 2131364366(0x7f0a0a0e, float:1.8348567E38)
            M9.p.b(r0, r2, r1)
            return
        L5da:
            r2 = r0
            r3 = r6
            r0 = r9
            goto L62e
        L5de:
            r13 = r2
            r2 = r0
            r0 = r9
            r9 = r11
            r11 = r13
            r13 = r3
            r3 = r6
            r1 = 2131362457(0x7f0a0299, float:1.8344695E38)
            android.os.Bundle r1 = F9.f.b(r1, r0)
            java.lang.String r4 = "adamId"
            java.lang.String r6 = r8.getId()
            r1.putString(r4, r6)
            r4 = r8
            com.apple.android.music.model.Concert r4 = (com.apple.android.music.model.Concert) r4
            java.lang.String r6 = r4.getArtistId()
            java.lang.String r7 = "artist"
            r1.putString(r7, r6)
            if (r13 == 0) goto L608
            java.lang.String r6 = "intent_key_recommendation_id"
            r1.putString(r6, r13)
        L608:
            int r0 = r1.getInt(r0, r14)
            M9.p.o(r3, r0, r1)
            boolean r0 = r8 instanceof com.apple.android.music.model.Concert
            if (r0 == 0) goto L827
            com.apple.android.music.model.CollectionItemView r0 = r4.getArtist()
            if (r0 == 0) goto L827
            java.lang.String r0 = r0.getId()
            com.apple.android.music.common.activity.BaseActivity r1 = r2.K()
            java.util.ArrayList r7 = r2.M(r8, r11, r5, r13)
            java.util.Map<java.lang.String, java.lang.Object> r10 = r2.f41699f
            r5 = r1
            r6 = r8
            r8 = r0
            com.apple.android.music.metrics.b.D(r5, r6, r7, r8, r9, r10)
            return
        L62e:
            boolean r1 = r2.p0()
            if (r1 != 0) goto L657
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            com.apple.android.music.model.SocialProfileStatus r4 = r8.getSocialProfileFollowStatus()
            java.lang.String r4 = r4.toString()
            r1.put(r12, r4)
            com.apple.android.music.common.activity.BaseActivity r16 = r2.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r17 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.circle
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r18 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            r21 = 0
            r19 = 0
            r20 = 0
            r22 = r1
            com.apple.android.music.metrics.b.t(r16, r17, r18, r19, r20, r21, r22)
        L657:
            r1 = 2131361942(0x7f0a0096, float:1.834365E38)
            android.os.Bundle r1 = F9.f.b(r1, r0)
            java.lang.String r2 = "key_profile_id"
            java.lang.String r4 = r8.getId()
            r1.putString(r2, r4)
            java.lang.String r2 = r8.getTitle()
            r1.putString(r15, r2)
            int r0 = r1.getInt(r0, r14)
            M9.p.o(r3, r0, r1)
            return
        L676:
            com.apple.android.music.common.activity.BaseActivity r0 = r2.K()
            r1 = 2131362508(0x7f0a02cc, float:1.8344799E38)
            M9.s$a r0 = r2.D(r1, r3, r0, r8)
            V(r3, r0)
            return
        L685:
            r2 = r0
            r3 = r6
            java.lang.String r0 = r8.getPieceId()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L6b0
            ja.c r0 = p202ja.C5107c.f60731a
            r0.getClass()
            ja.E0 r0 = p202ja.C5107c.f()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r4 = p202ja.C5107c.f60723S
            r0.h(r4, r1)
            com.apple.android.music.common.activity.BaseActivity r0 = r2.K()
            com.apple.android.music.model.notifications.NotificationsDB r0 = com.apple.android.music.model.notifications.InappNotificationsDB.getInstance(r0)
            java.lang.String r1 = r8.getPieceId()
            r0.setBannerSetClicked(r1)
        L6b0:
            java.lang.String r0 = r8.getUrl()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L6cd
            r8.getUrl()
            com.apple.android.music.utils.a r0 = com.apple.android.music.utils.C4137a.C0614a.a()
            java.lang.String r1 = r8.getUrl()
            com.apple.android.music.common.r$a r4 = new com.apple.android.music.common.r$a
            r4.<init>(r2, r3)
            r0.c(r1, r4)
        L6cd:
            java.lang.String r0 = r8.getReason()
            com.apple.android.music.model.notifications.TemplateParameters$DisplayStyle r1 = com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle.WARNING
            java.lang.String r1 = r1.getDisplayStyle()
            if (r0 != r1) goto L6dd
            java.lang.String r0 = "errorBanner"
        L6db:
            r4 = r0
            goto L6e0
        L6dd:
            java.lang.String r0 = "upsellBanner"
            goto L6db
        L6e0:
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            java.lang.String r0 = r8.getDescription()
            r7.put(r12, r0)
            com.apple.android.music.common.activity.BaseActivity r1 = r2.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.banner
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r5 = r8.getUrl()
            r6 = 0
            com.apple.android.music.metrics.b.t(r1, r2, r3, r4, r5, r6, r7)
            return
        L6fd:
            r13 = r3
            r3 = r6
            r9 = r11
            r11 = r2
            r2 = r0
            r6 = 0
            goto L77d
        L705:
            J9.a r0 = r2.f41695b
            if (r0 != 0) goto L827
            r2.K()
            h0(r8)
            android.util.Pair[] r10 = r2.B(r3)
            Z6.f r0 = r2.f41694a
            if (r0 == 0) goto L74a
            int r0 = r0.getItemCount()
            if (r0 >= r4) goto L71e
            goto L74a
        L71e:
            if (r10 == 0) goto L734
            int r0 = r10.length
            if (r0 <= 0) goto L734
            Z6.f r0 = r2.f41694a
            com.apple.android.music.common.activity.BaseActivity r7 = r2.K()
            java.util.ArrayList r9 = r2.M(r8, r11, r5, r13)
            r5 = r0
            r6 = r8
            r8 = r13
            com.apple.android.music.player.L0.v(r5, r6, r7, r8, r9, r10)
            return
        L734:
            r6 = r13
            Z6.f r0 = r2.f41694a
            com.apple.android.music.common.activity.BaseActivity r7 = r2.K()
            java.util.ArrayList r9 = r2.M(r8, r11, r5, r6)
            r1 = 0
            android.util.Pair[] r10 = new android.util.Pair[r1]
            r5 = r8
            r8 = r6
            r6 = r5
            r5 = r0
            com.apple.android.music.player.L0.v(r5, r6, r7, r8, r9, r10)
            return
        L74a:
            if (r13 == 0) goto L74f
            r8.setRecommendationId(r13)
        L74f:
            if (r10 == 0) goto L764
            int r0 = r10.length
            if (r0 <= 0) goto L764
            com.apple.android.music.common.activity.BaseActivity r0 = r2.K()
            boolean r1 = r2.p0()
            java.util.ArrayList r2 = r2.M(r8, r11, r5, r13)
            com.apple.android.music.player.L0.t(r8, r0, r1, r2, r10)
            return
        L764:
            com.apple.android.music.common.activity.BaseActivity r0 = r2.K()
            boolean r1 = r2.p0()
            java.util.ArrayList r2 = r2.M(r8, r11, r5, r13)
            r6 = 0
            android.util.Pair[] r3 = new android.util.Pair[r6]
            com.apple.android.music.player.L0.t(r8, r0, r1, r2, r3)
            return
        L777:
            r13 = r3
            r3 = r6
            r9 = r11
            r6 = 0
            r11 = r2
            r2 = r0
        L77d:
            boolean r0 = r2.p0()
            if (r0 != 0) goto L7b8
            android.util.Pair[] r0 = r2.B(r3)
            if (r0 == 0) goto L7a3
            int r7 = r0.length
            if (r7 <= 0) goto L7a3
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            int r7 = r0.length
        L792:
            if (r6 >= r7) goto L7a3
            r10 = r0[r6]
            if (r10 == 0) goto L7a1
            java.lang.Object r12 = r10.first
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r10 = r10.second
            r1.put(r12, r10)
        L7a1:
            int r6 = r6 + r4
            goto L792
        L7a3:
            r10 = r1
            com.apple.android.music.common.activity.BaseActivity r0 = r2.K()
            java.util.ArrayList r7 = r2.M(r8, r11, r5, r13)
            com.apple.android.music.metrics.b r1 = com.apple.android.music.metrics.b.INSTANCE
            r6 = r8
            java.lang.String r8 = r6.getId()
            r5 = r0
            com.apple.android.music.metrics.b.D(r5, r6, r7, r8, r9, r10)
            r8 = r6
        L7b8:
            if (r13 == 0) goto L7bd
            r8.setRecommendationId(r13)
        L7bd:
            com.apple.android.music.common.activity.BaseActivity r0 = r2.K()
            r1 = 2131364324(0x7f0a09e4, float:1.8348482E38)
            M9.s$a r0 = r2.D(r1, r3, r0, r8)
            V(r3, r0)
            return
        L7cc:
            r13 = r3
            r3 = r6
            r9 = r11
            r11 = r2
            r2 = r0
        L7d1:
            boolean r0 = r2.p0()
            if (r0 != 0) goto L7ed
            com.apple.android.music.common.activity.BaseActivity r0 = r2.K()
            java.util.ArrayList r7 = r2.M(r8, r11, r5, r13)
            java.util.Map<java.lang.String, java.lang.Object> r10 = r2.f41699f
            com.apple.android.music.metrics.b r1 = com.apple.android.music.metrics.b.INSTANCE
            r6 = r8
            java.lang.String r8 = r6.getId()
            r5 = r0
            com.apple.android.music.metrics.b.D(r5, r6, r7, r8, r9, r10)
            r8 = r6
        L7ed:
            boolean r0 = r8 instanceof com.apple.android.music.model.AlbumCollectionItem
            if (r0 == 0) goto L817
            com.apple.android.music.common.activity.BaseActivity r0 = r2.K()
            r1 = r8
            com.apple.android.music.model.AlbumCollectionItem r1 = (com.apple.android.music.model.AlbumCollectionItem) r1
            androidx.fragment.app.o r0 = M9.p.j(r0)
            boolean r4 = r0 instanceof com.apple.android.music.collection.mediaapi.fragment.AlbumFragment
            if (r4 == 0) goto L817
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r0 = (com.apple.android.music.collection.mediaapi.fragment.AlbumFragment) r0
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r0.w1()
            java.lang.String r0 = r0.getId()
            java.lang.String r1 = r1.getId()
            if (r0 == 0) goto L817
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L817
            goto L827
        L817:
            if (r13 == 0) goto L81c
            r8.setRecommendationId(r13)
        L81c:
            com.apple.android.music.common.activity.BaseActivity r0 = r2.K()
            M9.s$a r0 = r2.H(r11, r3, r0, r8)
            V(r3, r0)
        L827:
            return
    }

    @Override // com.apple.android.music.common.R0
    public void b(android.view.View r2, com.apple.android.music.model.CollectionItemView r3) {
            r1 = this;
            r0 = 0
            r1.c0(r3, r2, r0)
            return
    }

    public final boolean b0(com.apple.android.music.model.CollectionItemView r7, int r8, com.apple.android.music.common.actionsheet.J r9) {
            r6 = this;
            boolean r0 = r7 instanceof com.apple.android.music.model.ItemWrapper
            if (r0 == 0) goto La
            com.apple.android.music.model.ItemWrapper r7 = (com.apple.android.music.model.ItemWrapper) r7
            com.apple.android.music.model.CollectionItemView r7 = r7.getSourceItem()
        La:
            r2 = r7
            if (r2 == 0) goto L2b
            boolean r7 = r6.o0(r2)
            if (r7 == 0) goto L2b
            com.apple.android.music.common.activity.BaseActivity r7 = r6.K()
            if (r7 == 0) goto L2b
            J9.a r7 = r6.f41695b
            if (r7 != 0) goto L2b
            com.apple.android.music.common.activity.BaseActivity r1 = r6.K()
            com.apple.android.music.model.BaseContentItem r3 = r6.f41702j
            r0 = r6
            r4 = r8
            r5 = r9
            r0.s0(r1, r2, r3, r4, r5)
            r6 = 1
            return r6
        L2b:
            r6 = 0
            return r6
    }

    @Override // com.apple.android.music.common.R0.a
    public com.apple.android.music.player.fragment.PlayerMainFragment.l c() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final void c0(com.apple.android.music.model.CollectionItemView r6, android.view.View r7, java.lang.Integer r8) {
            r5 = this;
            if (r6 == 0) goto L84
            int r0 = r6.getContentType()
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L42
            r3 = 2
            if (r0 == r3) goto L42
            r3 = 9
            if (r0 == r3) goto L33
            r3 = 14
            if (r0 == r3) goto L42
            r3 = 27
            if (r0 == r3) goto L42
            r3 = 36
            if (r0 == r3) goto L42
            r3 = 42
            if (r0 == r3) goto L42
            r3 = 30
            if (r0 == r3) goto L42
            r3 = 31
            if (r0 == r3) goto L42
            F9.a r7 = F9.a.f4102h
            com.apple.android.music.common.activity.BaseActivity r5 = r5.K()
            com.apple.android.music.player.L0.q(r7, r5, r6)
            return
        L33:
            com.apple.android.music.common.activity.BaseActivity r5 = r5.K()
            com.apple.android.music.player.L0 r7 = com.apple.android.music.player.L0.f45981a
            java.lang.String r7 = "context"
            kotlin.jvm.internal.l.g(r5, r7)
            com.apple.android.music.player.L0.G(r5, r6, r1)
            return
        L42:
            r5.K()
            h0(r6)
            r0 = 2131363715(0x7f0a0783, float:1.8347247E38)
            java.lang.Object r7 = r7.getTag(r0)
            r0 = 0
            if (r7 == 0) goto L5e
            android.util.Pair[] r2 = new android.util.Pair[r2]
            android.util.Pair r3 = new android.util.Pair
            java.lang.String r4 = "kind"
            r3.<init>(r4, r7)
            r2[r1] = r3
            goto L5f
        L5e:
            r2 = r0
        L5f:
            if (r8 == 0) goto L69
            int r7 = r8.intValue()
            java.util.ArrayList r0 = r5.L(r7, r6)
        L69:
            if (r2 == 0) goto L77
            com.apple.android.music.common.activity.BaseActivity r7 = r5.K()
            boolean r5 = r5.p0()
            com.apple.android.music.player.L0.t(r6, r7, r5, r0, r2)
            return
        L77:
            com.apple.android.music.common.activity.BaseActivity r7 = r5.K()
            boolean r5 = r5.p0()
            android.util.Pair[] r8 = new android.util.Pair[r1]
            com.apple.android.music.player.L0.t(r6, r7, r5, r0, r8)
        L84:
            return
    }

    @Override // p239l7.b
    public final boolean d(int r5) {
            r4 = this;
            J9.a r0 = r4.f41695b
            r1 = 1
            if (r0 == 0) goto L2e
            Z6.f r0 = r4.f41694a
            com.apple.android.music.model.CollectionItemView r5 = r0.getItemAtIndex(r5)
            boolean r0 = r5 instanceof com.apple.android.music.model.BasePlaybackItem
            if (r0 == 0) goto L2e
            r0 = r5
            com.apple.android.music.model.BasePlaybackItem r0 = (com.apple.android.music.model.BasePlaybackItem) r0
            int r0 = r0.getPlaybackEndpointType()
            r2 = 2
            r3 = 0
            if (r0 == r2) goto L1f
            if (r0 != r1) goto L1d
            goto L1f
        L1d:
            r0 = r3
            goto L20
        L1f:
            r0 = r1
        L20:
            J9.a r4 = r4.f41695b
            boolean r4 = r4.C()
            if (r4 == 0) goto L2e
            if (r0 == 0) goto L2e
            r5.getTitle()
            return r3
        L2e:
            return r1
    }

    public final void d0(com.apple.android.music.mediaapi.models.MediaEntity r4) {
            r3 = this;
            r0 = 0
            com.apple.android.music.model.CollectionItemView r4 = r4.toCollectionItemView(r0)
            com.apple.android.music.common.activity.BaseActivity r1 = r3.K()
            com.apple.android.music.metrics.b.Q(r1, r4)
            com.apple.android.music.common.activity.BaseActivity r1 = r3.K()
            F9.a r3 = r3.f41704x
            com.apple.android.music.player.L0 r2 = com.apple.android.music.player.L0.f45981a
            java.lang.String r2 = "context"
            kotlin.jvm.internal.l.g(r1, r2)
            r2 = 2
            com.apple.android.music.player.L0.C(r4, r1, r3, r2, r0)
            return
    }

    @Override // com.apple.android.music.common.R0
    public void e(android.widget.CompoundButton r1, boolean r2, com.apple.android.music.model.CollectionItemView r3, int r4) {
            r0 = this;
            return
    }

    public final void e0(com.apple.android.music.mediaapi.models.MediaEntity r8, com.apple.android.music.mediaapi.models.MediaEntity r9) {
            r7 = this;
            if (r9 != 0) goto L3
            return
        L3:
            r0 = 0
            com.apple.android.music.model.CollectionItemView r2 = r8.toCollectionItemView(r0)
            r8 = 0
            com.apple.android.music.model.CollectionItemView r4 = r9.toCollectionItemView(r0, r8)
            com.apple.android.music.common.activity.BaseActivity r8 = r7.K()
            com.apple.android.music.metrics.b.Q(r8, r2)
            com.apple.android.music.common.activity.BaseActivity r3 = r7.K()
            F9.a r5 = r7.f41704x
            com.apple.android.music.player.L0 r7 = com.apple.android.music.player.L0.f45981a
            java.lang.String r7 = "container"
            kotlin.jvm.internal.l.g(r4, r7)
            java.lang.String r7 = "context"
            kotlin.jvm.internal.l.g(r3, r7)
            com.apple.android.music.player.L0 r7 = com.apple.android.music.player.L0.f45981a
            r7.getClass()
            boolean r7 = com.apple.android.music.player.L0.i(r2)
            if (r7 != 0) goto L32
            return
        L32:
            boolean r7 = com.apple.android.music.player.L0.e(r0, r2)
            if (r7 != 0) goto L39
            return
        L39:
            Nj.G r7 = com.apple.android.music.player.L0.O(r3)
            com.apple.android.music.player.S0 r1 = new com.apple.android.music.player.S0
            r6 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            r8 = 3
            Nj.C1699g.c(r7, r0, r0, r1, r8)
            return
    }

    @Override // com.apple.android.music.common.R0
    public final void f(android.view.View r2, com.apple.android.music.model.CollectionItemView r3) {
            r1 = this;
            r0 = 0
            r1.s(r0, r2, r3)
            return
    }

    public final void f0(com.apple.android.music.model.BaseShow r2, com.apple.android.music.common.activity.BaseActivity r3, android.view.View r4) {
            r1 = this;
            r0 = 2131363528(0x7f0a06c8, float:1.8346867E38)
            M9.s$a r1 = r1.D(r0, r4, r3, r2)
            android.os.Bundle r1 = r1.f12367a
            java.lang.String r3 = r2.getTitle()
            java.lang.String r0 = "intent_key_library_detail_title"
            r1.putString(r0, r3)
            java.lang.String r3 = "intent_key_show_albums"
            r0 = 1
            r1.putBoolean(r3, r0)
            java.lang.String r3 = "intent_key_show_albums_for_type"
            r0 = 26
            r1.putInt(r3, r0)
            boolean r3 = r2 instanceof com.apple.android.music.model.TvSeason
            if (r3 == 0) goto L2c
            java.lang.String r3 = "intent_key_library_see_more_title"
            java.lang.String r2 = r2.getArtistName()
            r1.putString(r3, r2)
        L2c:
            com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.SHOWS
            int r2 = r2.getPosition()
            java.lang.String r3 = "intent_key_library_detail_pagetype_position"
            r1.putInt(r3, r2)
            java.lang.String r2 = "intent_destination_id"
            r3 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            int r2 = r1.getInt(r2, r3)
            M9.p.o(r4, r2, r1)
            return
    }

    public final void g0(com.apple.android.music.model.CollectionItemView r4, com.apple.android.music.common.activity.BaseActivity r5, boolean r6, android.view.View r7) {
            r3 = this;
            com.apple.android.music.library.model.LibraryQueryHelper r0 = new com.apple.android.music.library.model.LibraryQueryHelper
            r0.<init>(r6)
            long r1 = r4.getPersistentId()
            zh.m r6 = r0.getShowSeasons(r1)
            zh.l r0 = p502yh.a.a()
            Mh.m r6 = r6.i(r0)
            androidx.fragment.app.f r0 = new androidx.fragment.app.f
            r0.<init>(r3, r5, r7, r4)
            Dh.e r3 = F9.o.e()
            r6.j(r0, r3)
            return
    }

    @Override // com.apple.android.music.common.R0
    public void h(android.view.View r9) {
            r8 = this;
            int r9 = r9.getId()
            r0 = 2131364459(0x7f0a0a6b, float:1.8348756E38)
            if (r9 != r0) goto L4a
            boolean r9 = p202ja.C5107c.e()
            int r0 = p202ja.a1.b()
            if (r0 <= 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            if (r9 != 0) goto L2e
            if (r0 == 0) goto L1b
            goto L2e
        L1b:
            lh.b r9 = p248lh.b.b()
            com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload r0 = new com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload
            java.lang.String r1 = "subscribe"
            java.lang.String r2 = ""
            java.lang.String r3 = "banner"
            r0.<init>(r1, r2, r3)
            r9.f(r0)
            goto L3a
        L2e:
            lh.b r9 = p248lh.b.b()
            com.apple.android.music.commerce.events.ShowStorePageEvent r0 = new com.apple.android.music.commerce.events.ShowStorePageEvent
            r0.<init>()
            r9.f(r0)
        L3a:
            com.apple.android.music.common.activity.BaseActivity r1 = r8.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.headerItem
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r4 = "FUSE.UpsellBanner.Subscribe"
            r5 = 0
            r6 = 0
            r7 = 0
            com.apple.android.music.metrics.b.t(r1, r2, r3, r4, r5, r6, r7)
        L4a:
            return
    }

    public void i0(Z6.f r1) {
            r0 = this;
            r0.f41694a = r1
            return
    }

    public final void j0(android.content.Context r8, com.apple.android.music.model.CollectionItemView r9, java.lang.String r10, java.lang.String r11) {
            r7 = this;
            java.lang.String r0 = O(r9)
            r1 = 1
            if (r0 == 0) goto L5f
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Le
            goto L5f
        Le:
            int r0 = r9.getContentType()
            r2 = 3
            if (r0 == r2) goto L3a
            int r0 = r9.getContentType()
            r2 = 4
            if (r0 == r2) goto L3a
            int r0 = r9.getContentType()
            if (r0 == r1) goto L3a
            int r0 = r9.getContentType()
            r1 = 36
            if (r0 != r1) goto L2b
            goto L3a
        L2b:
            Kh.n r9 = J(r9)
            com.apple.android.music.common.l r0 = new com.apple.android.music.common.l
            r0.<init>(r7, r10, r8, r11)
            Fh.a$j r7 = Fh.a.f4432e
            r9.j(r0, r7)
            return
        L3a:
            com.apple.android.music.common.actionsheet.U r8 = new com.apple.android.music.common.actionsheet.U
            r8.<init>()
            android.os.Bundle r11 = new android.os.Bundle
            r11.<init>()
            java.lang.String r0 = "BUNDLE_KEY_ITEM"
            r11.putSerializable(r0, r9)
            java.lang.String r9 = "BUNDLE_KEY_TITLE"
            r11.putString(r9, r10)
            r8.setArguments(r11)
            com.apple.android.music.common.activity.BaseActivity r7 = r7.I()
            androidx.fragment.app.H r7 = r7.M()
            java.lang.String r9 = "ShareSheet"
            r8.show(r7, r9)
            return
        L5f:
            zh.g r0 = W7.c.a(r8, r9, r1)
            com.apple.android.music.common.j r1 = new com.apple.android.music.common.j
            r2 = r7
            r4 = r8
            r3 = r9
            r5 = r10
            r6 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            com.apple.android.music.common.D0 r7 = new com.apple.android.music.common.D0
            r7.<init>()
            com.apple.android.music.common.D0$a r7 = r7.a()
            r0.a(r1, r7)
            return
    }

    @Override // com.apple.android.music.common.R0.a
    public final void k(int r2, com.apple.android.music.model.CollectionItemView r3) {
            r1 = this;
            java.util.ArrayList r1 = r1.f41700g
            if (r1 == 0) goto L1a
            java.util.Iterator r1 = r1.iterator()
        L8:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1a
            java.lang.Object r0 = r1.next()
            com.apple.android.music.common.R0$a r0 = (com.apple.android.music.common.R0.a) r0
            if (r0 == 0) goto L8
            r0.k(r2, r3)
            goto L8
        L1a:
            return
    }

    public final void k0(android.content.Context r2, com.apple.android.music.model.CollectionItemView r3, int r4, android.os.Bundle r5) {
            r1 = this;
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.h()
            if (r0 == 0) goto L46
            boolean r0 = r3 instanceof com.apple.android.music.model.PlaybackItem
            if (r0 == 0) goto L46
            r0 = r3
            com.apple.android.music.model.PlaybackItem r0 = (com.apple.android.music.model.PlaybackItem) r0
            boolean r0 = r0.hasLyrics()
            if (r0 == 0) goto L46
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r2 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment
            r2.<init>()
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            if (r5 == 0) goto L27
            r0.putAll(r5)
        L27:
            java.lang.String r5 = "BUNDLE_KEY_ITEM"
            r0.putSerializable(r5, r3)
            java.lang.String r3 = "BUNDLE_INITIAL_SELECTED_LINE"
            r0.putInt(r3, r4)
            r2.setArguments(r0)
            com.apple.android.music.common.activity.BaseActivity r1 = r1.I()
            androidx.fragment.app.H r1 = r1.M()
            java.lang.Class<com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment> r3 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.class
            java.lang.String r3 = r3.getSimpleName()
            r2.show(r1, r3)
            return
        L46:
            Kh.n r3 = J(r3)     // Catch: java.lang.Exception -> L55
            androidx.fragment.app.e r4 = new androidx.fragment.app.e     // Catch: java.lang.Exception -> L55
            r4.<init>(r1, r2)     // Catch: java.lang.Exception -> L55
            Fh.a$j r1 = Fh.a.f4432e     // Catch: java.lang.Exception -> L55
            r3.j(r4, r1)     // Catch: java.lang.Exception -> L55
            return
        L55:
            androidx.appcompat.app.d$a r1 = new androidx.appcompat.app.d$a
            r1.<init>(r2)
            r2 = 2132020074(0x7f140b6a, float:1.96785E38)
            r1.a(r2)
            r2 = 2132019111(0x7f1407a7, float:1.9676548E38)
            r3 = 0
            androidx.appcompat.app.d$a r1 = r1.setPositiveButton(r2, r3)
            r1.d()
            return
    }

    @Override // com.apple.android.music.common.R0
    public final void l(com.apple.android.music.common.R0.a r2) {
            r1 = this;
            java.util.ArrayList r0 = r1.f41700g
            if (r0 != 0) goto Lb
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f41700g = r0
        Lb:
            java.util.ArrayList r1 = r1.f41700g
            r1.add(r2)
            return
    }

    public boolean l0() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean m(int r5) {
            r4 = this;
            J9.a r0 = r4.f41695b
            if (r0 == 0) goto L2f
            Z6.f r0 = r4.f41694a
            com.apple.android.music.model.CollectionItemView r5 = r0.getItemAtIndex(r5)
            J9.a r0 = r4.f41695b
            if (r0 == 0) goto L2f
            java.lang.String r0 = r5.getId()
            if (r0 != 0) goto L1e
            long r0 = r5.getPersistentId()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L2f
        L1e:
            J9.a r4 = r4.f41695b
            java.lang.String r0 = r5.getId()
            boolean r4 = r4.o(r0)
            r5.toString()
            r5.getTitle()
            return r4
        L2f:
            r4 = 0
            return r4
    }

    public boolean m0(com.apple.android.music.common.activity.BaseActivity r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            boolean r0 = M9.p.k(r1)
            if (r0 == 0) goto Lc
            boolean r0 = r2.isInLibrary()
            if (r0 != 0) goto L31
        Lc:
            boolean r0 = r2 instanceof com.apple.android.music.model.PlaylistCollectionItem
            if (r0 == 0) goto L19
            r0 = r2
            com.apple.android.music.model.PlaylistCollectionItem r0 = (com.apple.android.music.model.PlaylistCollectionItem) r0
            boolean r0 = r0.isOwner()
            if (r0 != 0) goto L31
        L19:
            boolean r0 = r2.isInLibrary()
            if (r0 == 0) goto L33
            java.lang.String r0 = r2.getId()
            if (r0 == 0) goto L31
            java.lang.String r0 = r2.getId()
            java.lang.String r1 = "0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L33
        L31:
            r0 = 1
            return r0
        L33:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.R0
    public void n(int r12, android.view.View r13, com.apple.android.music.model.CollectionItemView r14) {
            r11 = this;
            boolean r13 = r14 instanceof p013ab.d
            if (r13 == 0) goto L2d
            java.util.HashMap r13 = new java.util.HashMap
            r13.<init>()
            r0 = r14
            ab.d r0 = (p013ab.d) r0
            java.lang.String r0 = r0.getLabel()
            java.lang.String r1 = "title"
            r13.put(r1, r0)
            com.apple.android.music.common.activity.BaseActivity r2 = r11.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DISMISS
            r13 = r14
            ab.d r13 = (p013ab.d) r13
            r13.getClass()
            r8 = 0
            r9 = 0
            java.lang.String r5 = "DismissX"
            r6 = 0
            r7 = 0
            r10 = 0
            com.apple.android.music.metrics.b.u(r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L2d:
            java.util.ArrayList r11 = r11.f41700g
            if (r11 == 0) goto L45
            java.util.Iterator r11 = r11.iterator()
        L35:
            boolean r13 = r11.hasNext()
            if (r13 == 0) goto L45
            java.lang.Object r13 = r11.next()
            com.apple.android.music.common.R0$a r13 = (com.apple.android.music.common.R0.a) r13
            r13.k(r12, r14)
            goto L35
        L45:
            return
    }

    public boolean n0(com.apple.android.music.model.CollectionItemView r2) {
            r1 = this;
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            if (r1 == 0) goto L33
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            boolean r1 = r1.isReady()
            if (r1 != 0) goto L13
            goto L33
        L13:
            int r1 = r2.getContentType()
            r2 = 3
            r0 = 1
            if (r1 == r2) goto L32
            r2 = 4
            if (r1 == r2) goto L32
            if (r1 == r0) goto L32
            r2 = 36
            if (r1 == r2) goto L32
            r2 = 2
            if (r1 == r2) goto L32
            r2 = 27
            if (r1 == r2) goto L32
            r2 = 30
            if (r1 == r2) goto L32
            r2 = 5
            if (r1 != r2) goto L33
        L32:
            return r0
        L33:
            r1 = 0
            return r1
    }

    public void o(int r2, com.apple.android.music.model.CollectionItemView r3) {
            r1 = this;
            java.util.ArrayList r1 = r1.f41700g
            if (r1 == 0) goto L1a
            java.util.Iterator r1 = r1.iterator()
        L8:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1a
            java.lang.Object r0 = r1.next()
            com.apple.android.music.common.R0$a r0 = (com.apple.android.music.common.R0.a) r0
            if (r0 == 0) goto L8
            r0.o(r2, r3)
            goto L8
        L1a:
            return
    }

    public final boolean o0(com.apple.android.music.model.CollectionItemView r2) {
            r1 = this;
            J9.a r1 = r1.f41695b
            if (r1 == 0) goto L5
            goto L3d
        L5:
            int r1 = r2.getContentType()
            r0 = 14
            if (r1 == r0) goto L3f
            r0 = 30
            if (r1 == r0) goto L3f
            r0 = 33
            if (r1 == r0) goto L3f
            r0 = 42
            if (r1 == r0) goto L3f
            r0 = 45
            if (r1 == r0) goto L3f
            r0 = 26
            if (r1 == r0) goto L3f
            r0 = 27
            if (r1 == r0) goto L3f
            r0 = 36
            if (r1 == r0) goto L3f
            r0 = 37
            if (r1 == r0) goto L3f
            switch(r1) {
                case 1: goto L3f;
                case 2: goto L3f;
                case 3: goto L3f;
                case 4: goto L37;
                case 5: goto L3f;
                case 6: goto L3f;
                default: goto L30;
            }
        L30:
            switch(r1) {
                case 9: goto L3f;
                case 10: goto L3f;
                case 11: goto L3f;
                case 12: goto L3f;
                default: goto L33;
            }
        L33:
            switch(r1) {
                case 55: goto L3f;
                case 56: goto L3f;
                case 57: goto L3f;
                default: goto L36;
            }
        L36:
            goto L3d
        L37:
            boolean r1 = r2.isFolder()
            if (r1 == 0) goto L3f
        L3d:
            r1 = 0
            return r1
        L3f:
            r1 = 1
            return r1
    }

    @Override // com.apple.android.music.common.R0
    public final void p(java.util.Map<java.lang.String, java.lang.Object> r1) {
            r0 = this;
            r0.f41698e = r1
            return
    }

    public boolean p0() {
            r0 = this;
            boolean r0 = r0 instanceof h9.a
            return r0
    }

    public void q0(androidx.fragment.app.ActivityC2871t r10, com.apple.android.music.model.CollectionItemView r11, com.apple.android.music.model.CollectionItemView r12, int r13, boolean r14) {
            r9 = this;
            r7 = 0
            r8 = 0
            r5 = 0
            r0 = r9
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r6 = r14
            r0.r0(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    @Override // com.apple.android.music.common.R0.a
    public boolean r() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final void r0(androidx.fragment.app.ActivityC2871t r3, com.apple.android.music.model.CollectionItemView r4, com.apple.android.music.model.CollectionItemView r5, int r6, boolean r7, boolean r8, boolean r9, com.apple.android.music.common.actionsheet.J r10) {
            r2 = this;
            if (r7 == 0) goto L8
            r7 = r8
            r8 = r10
            r2.U(r3, r4, r5, r6, r7, r8)
            return
        L8:
            r7 = r8
            r8 = r10
            r10 = 0
            r0 = 37
            if (r7 == 0) goto L75
            int r5 = r4.getContentType()
            if (r5 != r0) goto L1f
            com.apple.android.music.model.SocialProfileStatus r5 = r4.getSocialProfileFollowStatus()
            com.apple.android.music.model.SocialProfileStatus r7 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NONE
            if (r5 != r7) goto L1f
            goto L114
        L1f:
            m8.e r5 = p259m8.e.b()
            r5.getClass()
            lb.b r7 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r7 = r7.a()
            r7.dsid()
            java.util.HashSet r7 = r5.f65167a
            if (r7 != 0) goto L49
            Mh.a r7 = p259m8.e.a(r10)
            m8.e$a r8 = r5.f65168b
            Mh.i r7 = r7.f(r8)
            m8.d r8 = new m8.d
            r8.<init>(r5, r4)
            Mh.l r5 = r7.h(r8)
            goto L5b
        L49:
            java.util.HashSet r5 = r5.f65167a
            java.lang.String r7 = r4.getId()
            boolean r5 = r5.contains(r7)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            Mh.k r5 = p522zh.m.g(r5)
        L5b:
            zh.l r7 = p502yh.a.a()
            Mh.m r5 = r5.i(r7)
            com.apple.android.music.common.v r7 = new com.apple.android.music.common.v
            r7.<init>(r2, r4, r3, r6)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            com.apple.android.music.common.D0$a r2 = r2.a()
            r5.j(r7, r2)
            return
        L75:
            com.apple.android.music.model.SocialProfileStatus r6 = r4.getSocialProfileFollowStatus()
            com.apple.android.music.model.SocialProfileStatus r7 = com.apple.android.music.model.SocialProfileStatus.PROFILE_SELF
            r1 = 1
            if (r6 == r7) goto Lbc
            int r6 = r4.getContentType()
            if (r6 != r0) goto Lbc
            Xa.h$a r5 = Xa.h.f26124a
            java.lang.String r5 = "activity"
            kotlin.jvm.internal.l.g(r3, r5)
            Nj.J0 r5 = Xa.h.f26127d
            if (r5 == 0) goto L9c
            boolean r5 = r5.isActive()
            if (r5 != r1) goto L9c
            Nj.J0 r5 = Xa.h.f26127d
            if (r5 == 0) goto L9c
            r5.a(r10)
        L9c:
            java.lang.ref.WeakReference r5 = new java.lang.ref.WeakReference
            r5.<init>(r3)
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r2)
            Uj.d r2 = Xa.h.f26125b
            Nj.D$a r6 = Nj.D.a.f13561a
            Xa.f r7 = new Xa.f
            r7.<init>(r6)
            Xa.g r6 = new Xa.g
            r6.<init>(r4, r5, r3, r10)
            r3 = 2
            Nj.J0 r2 = Nj.C1699g.c(r2, r7, r10, r6, r3)
            Xa.h.f26127d = r2
            return
        Lbc:
            java.util.Objects.toString(r8)
            int r6 = r4.getContentType()
            r7 = 27
            r10 = 0
            if (r6 == r7) goto Lca
            r6 = r1
            goto Lcb
        Lca:
            r6 = r10
        Lcb:
            if (r8 == 0) goto Ld0
            boolean r7 = r8.f40804j
            goto Ld1
        Ld0:
            r7 = r10
        Ld1:
            com.apple.android.music.common.actionsheet.ActionSheetDialogFragment$a r0 = new com.apple.android.music.common.actionsheet.ActionSheetDialogFragment$a
            r0.<init>(r4)
            if (r6 == 0) goto Ldd
            boolean r6 = r2 instanceof com.apple.android.music.player.e1
            if (r6 != 0) goto Ldd
            goto Lde
        Ldd:
            r1 = r10
        Lde:
            r0.f40750b = r1
            F9.a r6 = r2.f41704x
            r0.f40751c = r6
            r0.f40756h = r9
            com.apple.android.music.common.activity.BaseActivity r6 = r2.K()
            boolean r4 = r2.m0(r6, r4)
            r0.f40755g = r4
            r0.f40753e = r5
            r0.f40754f = r8
            boolean r4 = r2.Q()
            r0.f40757i = r4
            r0.f40758j = r7
            com.apple.android.music.common.actionsheet.ActionSheetDialogFragment r4 = com.apple.android.music.common.actionsheet.ActionSheetDialogFragment.d1(r0)
            r4.f40740c = r2
            androidx.fragment.app.H r2 = r3.M()
            java.lang.String r5 = "actionsheet"
            r4.show(r2, r5)
            android.view.View r2 = r3.getCurrentFocus()
            if (r2 == 0) goto L114
            r2.clearFocus()
        L114:
            return
    }

    @Override // com.apple.android.music.common.R0
    public boolean s(int r7, android.view.View r8, com.apple.android.music.model.CollectionItemView r9) {
            r6 = this;
            boolean r8 = r9 instanceof com.apple.android.music.model.ItemWrapper
            if (r8 == 0) goto La
            com.apple.android.music.model.ItemWrapper r9 = (com.apple.android.music.model.ItemWrapper) r9
            com.apple.android.music.model.CollectionItemView r9 = r9.getSourceItem()
        La:
            r2 = r9
            if (r2 == 0) goto L2b
            boolean r8 = r6.o0(r2)
            if (r8 == 0) goto L2b
            com.apple.android.music.common.activity.BaseActivity r8 = r6.K()
            if (r8 == 0) goto L2b
            J9.a r8 = r6.f41695b
            if (r8 != 0) goto L2b
            com.apple.android.music.common.activity.BaseActivity r1 = r6.K()
            com.apple.android.music.model.BaseContentItem r3 = r6.f41702j
            r5 = 0
            r0 = r6
            r4 = r7
            r0.s0(r1, r2, r3, r4, r5)
            r6 = 1
            return r6
        L2b:
            r6 = 0
            return r6
    }

    public final void s0(com.apple.android.music.common.activity.BaseActivity r10, com.apple.android.music.model.CollectionItemView r11, com.apple.android.music.model.CollectionItemView r12, int r13, com.apple.android.music.common.actionsheet.J r14) {
            r9 = this;
            boolean r5 = r9.n0(r11)
            int r0 = r11.getContentType()
            r1 = 6
            if (r0 == r1) goto L15
            r1 = 37
            if (r0 == r1) goto L15
            switch(r0) {
                case 10: goto L15;
                case 11: goto L15;
                case 12: goto L15;
                default: goto L12;
            }
        L12:
            r0 = 0
        L13:
            r6 = r0
            goto L17
        L15:
            r0 = 1
            goto L13
        L17:
            r7 = 0
            r0 = r9
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r8 = r14
            r0.r0(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    @Override // com.apple.android.music.common.R0
    public void t(android.view.View r3, com.apple.android.music.model.CollectionItemView r4) {
            r2 = this;
            J9.a r3 = r2.f41695b
            if (r3 == 0) goto L6
            goto L13d
        L6:
            boolean r3 = r4 instanceof com.apple.android.music.model.ItemWrapper
            if (r3 == 0) goto L10
            com.apple.android.music.model.ItemWrapper r4 = (com.apple.android.music.model.ItemWrapper) r4
            com.apple.android.music.model.CollectionItemView r4 = r4.getSourceItem()
        L10:
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            if (r3 == 0) goto L13e
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            boolean r3 = r3.isReady()
            if (r3 != 0) goto L24
            goto L13e
        L24:
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            if (r3 == 0) goto L126
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            boolean r3 = r3.isReady()
            if (r3 == 0) goto L126
            boolean r3 = r4 instanceof com.apple.android.music.model.BaseContentItem
            if (r3 == 0) goto L13d
            boolean r3 = r4.isAvailable()
            if (r3 != 0) goto L50
            lh.b r2 = p248lh.b.b()
            com.apple.android.music.common.event.ShowSongRevokedDialogEvent r3 = new com.apple.android.music.common.event.ShowSongRevokedDialogEvent
            r4.getTitle()
            r3.<init>()
            r2.f(r3)
            return
        L50:
            boolean r3 = r4.isInLibrary()
            if (r3 != 0) goto L90
            r3 = r4
            com.apple.android.music.model.BaseContentItem r3 = (com.apple.android.music.model.BaseContentItem) r3
            boolean r0 = r3.isDownloading()
            if (r0 != 0) goto L90
            gc.d r0 = p144gc.d.d()
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            r0.getClass()
            boolean r0 = p144gc.d.f(r1)
            if (r0 == 0) goto L81
            com.apple.android.music.common.activity.BaseActivity r0 = r2.K()
            com.apple.android.music.metrics.b.r(r0, r4)
            com.apple.android.music.common.activity.BaseActivity r2 = r2.K()
            F9.o.a(r3, r2)
            return
        L81:
            gc.d r3 = p144gc.d.d()
            com.apple.android.music.common.activity.BaseActivity r2 = r2.K()
            r3.getClass()
            p144gc.d.i(r2)
            return
        L90:
            boolean r3 = r4.isDownloaded()
            r0 = 0
            if (r3 == 0) goto L10e
            com.apple.android.music.settings.services.MediaTransferService$b r3 = com.apple.android.music.settings.services.MediaTransferService.f49220f
            com.apple.android.music.settings.services.MediaTransferService$b r1 = com.apple.android.music.settings.services.MediaTransferService.b.ONGOING
            if (r3 != r1) goto Le2
            com.apple.android.music.common.activity.BaseActivity r3 = r2.K()
            com.apple.android.music.commerce.fragments.b$c r4 = new com.apple.android.music.commerce.fragments.b$c
            r4.<init>()
            com.apple.android.music.common.activity.BaseActivity r0 = r2.K()
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2132018946(0x7f140702, float:1.9676213E38)
            java.lang.String r0 = r0.getString(r1)
            r4.f40223a = r0
            com.apple.android.music.download.g r0 = com.apple.android.music.settings.services.MediaTransferService.f49219e
            com.apple.android.music.download.g r1 = com.apple.android.music.download.g.SDCARD
            if (r0 != r1) goto Lcd
            com.apple.android.music.common.activity.BaseActivity r2 = r2.K()
            android.content.res.Resources r2 = r2.getResources()
            r0 = 2132018944(0x7f140700, float:1.9676209E38)
            java.lang.String r2 = r2.getString(r0)
            goto Ldc
        Lcd:
            com.apple.android.music.common.activity.BaseActivity r2 = r2.K()
            android.content.res.Resources r2 = r2.getResources()
            r0 = 2132018942(0x7f1406fe, float:1.9676205E38)
            java.lang.String r2 = r2.getString(r0)
        Ldc:
            r4.f40224b = r2
            r3.l0(r4)
            return
        Le2:
            com.apple.android.music.common.activity.BaseActivity r3 = r2.K()
            if (r3 == 0) goto L13d
            boolean r3 = r4.isInLibrary()
            if (r3 != 0) goto Lf6
            com.apple.android.music.model.BaseContentItem r4 = (com.apple.android.music.model.BaseContentItem) r4
            boolean r2 = r2.f41691H
            F9.o.z(r4, r2)
            return
        Lf6:
            com.apple.android.music.common.activity.BaseActivity r3 = r2.K()
            com.apple.android.music.model.BaseContentItem r4 = (com.apple.android.music.model.BaseContentItem) r4
            boolean r2 = r2.f41691H
            java.lang.String r1 = "activity"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "item"
            kotlin.jvm.internal.l.g(r4, r1)
            r1 = 48
            com.apple.android.music.common.actionsheet.C3427s.f(r3, r4, r2, r0, r1)
            return
        L10e:
            com.apple.android.music.common.activity.BaseActivity r2 = r2.K()
            com.apple.android.music.model.BaseContentItem r4 = (com.apple.android.music.model.BaseContentItem) r4
            com.apple.android.music.download.controller.a r3 = com.apple.android.music.download.controller.a.f43025a
            java.lang.String r3 = "context"
            kotlin.jvm.internal.l.g(r2, r3)
            java.lang.String r3 = "downloadItem"
            kotlin.jvm.internal.l.g(r4, r3)
            r3 = 28
            com.apple.android.music.download.controller.a.d(r2, r4, r0, r3)
            return
        L126:
            Qb.a r2 = Qb.a.f15781a
            r2.getClass()
            boolean r2 = Qb.a.h()
            if (r2 != 0) goto L13d
            lh.b r2 = p248lh.b.b()
            com.apple.android.music.common.event.UpsellEvent r3 = new com.apple.android.music.common.event.UpsellEvent
            r3.<init>(r4)
            r2.f(r3)
        L13d:
            return
        L13e:
            com.apple.android.music.common.activity.BaseActivity r2 = r2.K()
            u0(r2)
            return
    }

    public final void t0(com.apple.android.music.model.CollectionItemView r4, Xa.c.b r5, int r6) {
            r3 = this;
            Xa.c r0 = new Xa.c
            r0.<init>()
            java.lang.String r0 = r4.getId()
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.util.List r0 = java.util.Arrays.asList(r0)
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            org.json.JSONArray r2 = new org.json.JSONArray     // Catch: org.json.JSONException -> L29
            r2.<init>(r0)     // Catch: org.json.JSONException -> L29
            java.lang.String r0 = "ids"
            r1.put(r0, r2)     // Catch: org.json.JSONException -> L29
            java.lang.String r0 = "actionType"
            java.lang.String r2 = r5.name()     // Catch: org.json.JSONException -> L29
            r1.put(r0, r2)     // Catch: org.json.JSONException -> L29
        L29:
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "jsonBody"
            kotlin.jvm.internal.l.g(r0, r1)
            kb.A r1 = new kb.A
            r1.<init>(r0)
            Mh.a r0 = new Mh.a
            r0.<init>(r1)
            zh.l r1 = p502yh.a.a()
            Mh.m r0 = r0.i(r1)
            com.apple.android.music.common.w r1 = new com.apple.android.music.common.w
            r1.<init>(r3, r5, r4, r6)
            com.apple.android.music.common.D0 r3 = new com.apple.android.music.common.D0
            r3.<init>()
            com.apple.android.music.common.D0$a r3 = r3.a()
            r0.j(r1, r3)
            return
    }

    @Override // com.apple.android.music.common.R0.a
    public boolean v() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final void v0(com.apple.android.music.model.CollectionItemView r3, boolean r4) {
            r2 = this;
            com.apple.android.music.common.activity.BaseActivity r2 = r2.K()
            if (r2 == 0) goto L36
            boolean r0 = r3 instanceof com.apple.android.music.model.BaseContentItem
            if (r0 != 0) goto Lb
            goto L36
        Lb:
            boolean r0 = r3.isInLibrary()
            if (r0 != 0) goto L12
            goto L36
        L12:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L33
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            if (r0 != 0) goto L25
            goto L33
        L25:
            com.apple.android.music.model.BaseContentItem r3 = (com.apple.android.music.model.BaseContentItem) r3
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 1
            r1 = 32
            com.apple.android.music.common.actionsheet.C3427s.f(r2, r3, r4, r0, r1)
            return
        L33:
            u0(r2)
        L36:
            return
    }

    @Override // com.apple.android.music.common.R0
    public void x(android.view.View r7, com.apple.android.music.model.CollectionItemView r8) {
            r6 = this;
            com.apple.android.music.common.activity.BaseActivity r1 = r6.K()
            java.lang.String r4 = r8.getRoomUrl()
            r2 = 2131361929(0x7f0a0089, float:1.8343624E38)
            r0 = r6
            r5 = r7
            r3 = r8
            M9.s$a r6 = r0.E(r1, r2, r3, r4, r5)
            android.os.Bundle r7 = r6.f12367a
            com.apple.android.music.common.activity.BaseActivity r8 = r0.K()
            if (r8 == 0) goto L3a
            com.apple.android.music.common.activity.BaseActivity r8 = r0.K()
            java.lang.String r8 = r8.getMetricPageType()
            java.lang.String r1 = "pageType"
            r7.putString(r1, r8)
            java.lang.String r8 = "adamId"
            java.lang.String r1 = r7.getString(r8)
            if (r1 != 0) goto L3a
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            java.lang.String r1 = r1.getMetricPageId()
            r7.putString(r8, r1)
        L3a:
            boolean r8 = r3 instanceof com.apple.android.music.model.PageModule
            if (r8 == 0) goto L5b
            r8 = r3
            com.apple.android.music.model.PageModule r8 = (com.apple.android.music.model.PageModule) r8
            java.lang.String r1 = r8.getSectionName()
            java.lang.String r2 = "sectionName"
            r7.putString(r2, r1)
            r8.getContentItems()
            java.util.List r8 = r8.getContentIds()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r8)
            java.lang.String r8 = "arrayListOfIds"
            r7.putSerializable(r8, r1)
        L5b:
            boolean r7 = r3 instanceof M9.t
            if (r7 == 0) goto L8a
            r8 = r3
            M9.t r8 = (M9.t) r8
            com.apple.android.music.storeapi.model.UserProfile r6 = r8.f12369a
            java.lang.String r7 = "intent_destination_id"
            r8 = 2131361942(0x7f0a0096, float:1.834365E38)
            android.os.Bundle r7 = F9.f.b(r8, r7)
            java.lang.String r8 = r6.getSocialProfileId()
            java.lang.String r1 = "key_profile_id"
            r7.putString(r1, r8)
            java.lang.String r8 = "intent_key_is_top_level_activity"
            r1 = 1
            r7.putBoolean(r8, r1)
            java.lang.String r8 = "titleOfPage"
            java.lang.String r6 = r6.getName()
            r7.putString(r8, r6)
            M9.s$a r6 = new M9.s$a
            r6.<init>(r7)
        L8a:
            r0.Z(r6, r3, r5)
            return
    }

    @Override // com.apple.android.music.common.R0
    public final void y(int r13, android.view.View r14, com.apple.android.music.model.CollectionItemView r15) {
            r12 = this;
            r0 = 5
            r12.K()
            boolean r1 = Xa.c.e()
            if (r1 != 0) goto Lc
            goto L238
        Lc:
            int r1 = r15.getContentType()
            r2 = 37
            r3 = 0
            if (r1 != r2) goto L1f2
            r1 = r15
            com.apple.android.music.model.SocialProfile r1 = (com.apple.android.music.model.SocialProfile) r1
            java.lang.String r7 = r1.socialProfileId
            com.apple.android.music.model.SocialProfileStatus r1 = r15.getSocialProfileFollowStatus()
            com.apple.android.music.model.SocialProfileStatus r2 = com.apple.android.music.model.SocialProfileStatus.PROFILE_SELF
            java.lang.String r4 = "action"
            if (r1 != r2) goto L5e
            r15.setSocialProfileFollowStatus(r2)
            android.os.Bundle r13 = new android.os.Bundle
            r13.<init>()
            java.lang.String r0 = "intent_destination_id"
            r1 = 2131361942(0x7f0a0096, float:1.834365E38)
            r13.putInt(r0, r1)
            java.lang.String r1 = "key_profile_id"
            r13.putString(r1, r7)
            r1 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            int r0 = r13.getInt(r0, r1)
            M9.p.o(r14, r0, r13)
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            java.lang.String r13 = "edit"
            r10.put(r4, r13)
            com.apple.android.music.common.activity.BaseActivity r4 = r12.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
            java.lang.String r8 = r15.getUrl()
            r9 = 0
            com.apple.android.music.metrics.b.t(r4, r5, r6, r7, r8, r9, r10)
            return
        L5e:
            Qb.a r1 = Qb.a.f15781a
            r1.getClass()
            boolean r1 = Qb.a.j()
            r2 = 1
            if (r1 != 0) goto L8f
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r5 = "SOCIAL_ITEM"
            r1.putSerializable(r5, r15)
            com.apple.android.music.common.activity.BaseActivity r5 = r12.K()
            if (r5 == 0) goto L80
            r6 = 2131364370(0x7f0a0a12, float:1.8348575E38)
            M9.p.b(r5, r6, r1)
        L80:
            boolean r1 = r14 instanceof com.apple.android.music.common.views.CustomTextToggleButton
            if (r1 == 0) goto L8f
            r1 = r14
            com.apple.android.music.common.views.CustomTextToggleButton r1 = (com.apple.android.music.common.views.CustomTextToggleButton) r1
            boolean r5 = r1.isChecked()
            r5 = r5 ^ r2
            r1.setChecked(r5)
        L8f:
            int[] r1 = com.apple.android.music.common.r.b.f41708a
            com.apple.android.music.model.SocialProfileStatus r5 = r15.getSocialProfileFollowStatus()
            int r5 = r5.ordinal()
            r1 = r1[r5]
            java.lang.String r5 = "profileId"
            if (r1 == r2) goto L1a1
            r2 = 2
            java.lang.String r6 = "unfollow"
            if (r1 == r2) goto L150
            r2 = 3
            if (r1 == r2) goto Lff
            r2 = 4
            if (r1 == r2) goto Lac
            goto L238
        Lac:
            java.lang.String r1 = r15.getId()
            Xa.p r2 = Xa.p.f26160a
            kotlin.jvm.internal.l.g(r1, r5)
            Xa.n r2 = new Xa.n
            r2.<init>(r1, r3)
            Xa.p r3 = Xa.p.f26160a
            r3.getClass()
            Xa.k r3 = new Xa.k
            java.lang.String r5 = "unblock"
            r3.<init>(r2, r5, r1)
            Mh.a r1 = new Mh.a
            r1.<init>(r3)
            zh.l r2 = p502yh.a.a()
            Mh.m r1 = r1.i(r2)
            com.apple.android.music.common.o r2 = new com.apple.android.music.common.o
            r2.<init>(r12, r15, r13)
            C2.e r13 = new C2.e
            r13.<init>(r14, r0)
            r1.j(r2, r13)
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            ab.e r13 = p013ab.e.unblock
            java.lang.String r13 = r13.name()
            r10.put(r4, r13)
            com.apple.android.music.common.activity.BaseActivity r4 = r12.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
            java.lang.String r8 = r15.getUrl()
            r9 = 0
            com.apple.android.music.metrics.b.t(r4, r5, r6, r7, r8, r9, r10)
            return
        Lff:
            java.lang.String r1 = r15.getId()
            Xa.p r2 = Xa.p.f26160a
            kotlin.jvm.internal.l.g(r1, r5)
            Xa.o r2 = new Xa.o
            r2.<init>(r1, r3)
            Xa.p r3 = Xa.p.f26160a
            r3.getClass()
            Xa.k r3 = new Xa.k
            r3.<init>(r2, r6, r1)
            Mh.a r1 = new Mh.a
            r1.<init>(r3)
            zh.l r2 = p502yh.a.a()
            Mh.m r1 = r1.i(r2)
            Nd.g r2 = new Nd.g
            r2.<init>(r12, r13, r15)
            C2.e r13 = new C2.e
            r13.<init>(r14, r0)
            r1.j(r2, r13)
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            ab.e r13 = p013ab.e.removeFollowRequest
            java.lang.String r13 = r13.name()
            r10.put(r4, r13)
            com.apple.android.music.common.activity.BaseActivity r4 = r12.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
            java.lang.String r8 = r15.getUrl()
            r9 = 0
            com.apple.android.music.metrics.b.t(r4, r5, r6, r7, r8, r9, r10)
            return
        L150:
            java.lang.String r1 = r15.getId()
            Xa.p r2 = Xa.p.f26160a
            kotlin.jvm.internal.l.g(r1, r5)
            Xa.o r2 = new Xa.o
            r2.<init>(r1, r3)
            Xa.p r3 = Xa.p.f26160a
            r3.getClass()
            Xa.k r3 = new Xa.k
            r3.<init>(r2, r6, r1)
            Mh.a r1 = new Mh.a
            r1.<init>(r3)
            zh.l r2 = p502yh.a.a()
            Mh.m r1 = r1.i(r2)
            com.apple.android.music.common.n r2 = new com.apple.android.music.common.n
            r2.<init>(r12, r15, r13)
            C2.e r13 = new C2.e
            r13.<init>(r14, r0)
            r1.j(r2, r13)
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            ab.e r13 = p013ab.e.unfollow
            java.lang.String r13 = r13.name()
            r10.put(r4, r13)
            com.apple.android.music.common.activity.BaseActivity r4 = r12.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
            java.lang.String r8 = r15.getUrl()
            r9 = 0
            com.apple.android.music.metrics.b.t(r4, r5, r6, r7, r8, r9, r10)
            return
        L1a1:
            java.lang.String r1 = r15.getId()
            Xa.p r2 = Xa.p.f26160a
            kotlin.jvm.internal.l.g(r1, r5)
            Xa.j r2 = new Xa.j
            r2.<init>(r1, r3)
            Xa.p r3 = Xa.p.f26160a
            r3.getClass()
            Xa.k r3 = new Xa.k
            java.lang.String r5 = "follow"
            r3.<init>(r2, r5, r1)
            Mh.a r1 = new Mh.a
            r1.<init>(r3)
            zh.l r2 = p502yh.a.a()
            Mh.m r1 = r1.i(r2)
            com.apple.android.music.common.m r2 = new com.apple.android.music.common.m
            r2.<init>(r12, r15, r13)
            C2.e r13 = new C2.e
            r13.<init>(r14, r0)
            r1.j(r2, r13)
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>()
            ab.e r13 = p013ab.e.follow
            java.lang.String r13 = r13.name()
            r11.put(r4, r13)
            com.apple.android.music.common.activity.BaseActivity r5 = r12.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r7 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
            r10 = 0
            r8 = 0
            r9 = 0
            com.apple.android.music.metrics.b.t(r5, r6, r7, r8, r9, r10, r11)
            return
        L1f2:
            int r13 = r15.getContentType()
            r14 = 13
            if (r13 != r14) goto L238
            java.lang.String r13 = "InlineUpsellContacts"
            java.lang.String r14 = r15.getId()
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L225
            com.apple.android.music.common.activity.BaseActivity r13 = r12.K()
            if (r13 == 0) goto L238
            com.apple.android.music.common.activity.BaseActivity r12 = r12.K()
            if (r12 == 0) goto L21e
            java.lang.String r12 = r12.getMetricPageContext()
            if (r12 == 0) goto L21e
            java.lang.String r14 = "pageContext"
            android.os.Bundle r3 = F9.g.d(r14, r12)
        L21e:
            r12 = 2131364363(0x7f0a0a0b, float:1.834856E38)
            M9.p.b(r13, r12, r3)
            return
        L225:
            java.lang.String r12 = "InlineUpsellFacebook"
            java.lang.String r13 = r15.getId()
            boolean r12 = r12.equals(r13)
            if (r12 == 0) goto L235
            r15.getId()
            return
        L235:
            r15.getId()
        L238:
            return
    }

    @Override // com.apple.android.music.common.R0
    public void z(int r2, android.view.View r3, com.apple.android.music.model.CollectionItemView r4) {
            r1 = this;
            r0 = 0
            r1.a0(r4, r3, r2, r0)
            return
    }
}
