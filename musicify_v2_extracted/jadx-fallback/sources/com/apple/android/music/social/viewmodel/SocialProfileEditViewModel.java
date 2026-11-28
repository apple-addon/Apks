package com.apple.android.music.social.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u0013R\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020 0#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R$\u0010*\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010(0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\"R'\u0010+\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010(0#8\u0006¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b,\u0010'R$\u0010-\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010(0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\"R'\u0010.\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010(0#8\u0006¢\u0006\f\n\u0004\b.\u0010%\u001a\u0004\b/\u0010'R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00102R\u0014\u00104\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00102¨\u00065"}, d2 = {"Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;", "Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;", "Landroid/app/Application;", "application", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "handle", "", "commitHandle", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ldb/f;", "failure", "", "postSaveFailure", "(Ldb/f;)V", "clearResults", "()V", "loadEditProfile", "Ldb/c;", "request", "Landroid/net/Uri;", "croppedImageUri", "saveEditProfile", "(Ldb/c;Landroid/net/Uri;)V", "deleteProfile", "LXa/c;", "socialHelper", "LXa/c;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/social/viewmodel/a;", "_editUiState", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/H;", "editUiState", "Landroidx/lifecycle/H;", "getEditUiState", "()Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "", "_saveResult", "saveResult", "getSaveResult", "_deleteResult", "deleteResult", "getDeleteResult", "LNj/D;", "loadErrorHandler", "LNj/D;", "saveErrorHandler", "deleteErrorHandler", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialProfileEditViewModel extends com.apple.android.music.social.viewmodel.ProfileEditViewModel {
    public static final int $stable = 8;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.lang.Object>> _deleteResult;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.social.viewmodel.a> _editUiState;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.lang.Object>> _saveResult;
    private final Nj.D deleteErrorHandler;
    private final androidx.lifecycle.H<com.apple.android.music.common.T0<java.lang.Object>> deleteResult;
    private final androidx.lifecycle.H<com.apple.android.music.social.viewmodel.a> editUiState;
    private final Nj.D loadErrorHandler;
    private final Nj.D saveErrorHandler;
    private final androidx.lifecycle.H<com.apple.android.music.common.T0<java.lang.Object>> saveResult;
    private final Xa.c socialHelper;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileEditViewModel", f = "SocialProfileEditViewModel.kt", l = {246}, m = "commitHandle")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.social.viewmodel.SocialProfileEditViewModel f50368a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f50369b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50370c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileEditViewModel f50371d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f50372e;

        public a(com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.a> r2) {
                r0 = this;
                r0.f50371d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f50370c = r2
                int r2 = r1.f50372e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f50372e = r2
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r2 = r1.f50371d
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.access$commitHandle(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.a<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.b f50373a = null;

        static {
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$b r0 = new com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$b
                r0.<init>()
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.b.f50373a = r0
                return
        }

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ java.lang.String invoke() {
                r0 = this;
                java.lang.String r0 = "Error deleting social profile: "
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$deleteProfile$1", f = "SocialProfileEditViewModel.kt", l = {273, 278}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50374a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileEditViewModel f50375b;

        public c(com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.c> r2) {
                r0 = this;
                r0.f50375b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$c r1 = new com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$c
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r0 = r0.f50375b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$c r0 = (com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f50374a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r6)
                goto L5a
            L10:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L18:
                p020ai.r.b(r6)
                goto L3b
            L1c:
                p020ai.r.b(r6)
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r6 = r5.f50375b
                Xa.c r6 = com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.access$getSocialHelper$p(r6)
                r6.getClass()
                kb.B r6 = new kb.B
                r6.<init>()
                Mh.a r1 = new Mh.a
                r1.<init>(r6)
                r5.f50374a = r3
                java.lang.Object r6 = p515z9.j.b(r1, r5)
                if (r6 != r0) goto L3b
                goto L59
            L3b:
                Xa.q r6 = Xa.q.f26161a
                r6.getClass()
                Xa.q.f26167g = r3
                D1.v.e()
                lb.b r6 = D1.v.e()
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r6 = r6.a()
                long r3 = r6.dsid()
                r5.f50374a = r2
                java.lang.Object r6 = p516zb.q.a(r3, r5)
                if (r6 != r0) goto L5a
            L59:
                return r0
            L5a:
                com.apple.android.music.storeapi.model.UserProfile r6 = (com.apple.android.music.storeapi.model.UserProfile) r6
                Xa.q.a(r6)
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r5 = r5.f50375b
                androidx.lifecycle.MutableLiveData r5 = com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.access$get_deleteResult$p(r5)
                com.apple.android.music.common.T0 r6 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.SUCCESS
                r1 = 0
                r6.<init>(r0, r1, r1)
                r5.postValue(r6)
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$loadEditProfile$1", f = "SocialProfileEditViewModel.kt", l = {132, 135, 153}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.storeapi.model.UserProfile f50376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.util.ArrayList f50377b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f50378c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileEditViewModel f50379d;

        public d(com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.d> r2) {
                r0 = this;
                r0.f50379d = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$d r1 = new com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$d
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r0 = r0.f50379d
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$d r0 = (com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
                r23 = this;
                r1 = r23
                r2 = 1
                fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r1.f50378c
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r4 = r1.f50379d
                r6 = 3
                r7 = 2
                java.lang.String r8 = ""
                if (r0 == 0) goto L38
                if (r0 == r2) goto L32
                if (r0 == r7) goto L29
                if (r0 != r6) goto L21
                java.util.ArrayList r0 = r1.f50377b
                com.apple.android.music.storeapi.model.UserProfile r1 = r1.f50376a
                p020ai.r.b(r24)
                r14 = r0
                r0 = r24
                goto L213
            L21:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L29:
                com.apple.android.music.storeapi.model.UserProfile r0 = r1.f50376a
                p020ai.r.b(r24)
                r7 = r24
            L30:
                r10 = r0
                goto L79
            L32:
                p020ai.r.b(r24)
                r0 = r24
                goto L54
            L38:
                p020ai.r.b(r24)
                lb.b r0 = D1.v.e()
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
                long r10 = r0.dsid()
                D1.v.e()
                r1.f50378c = r2
                java.lang.Object r0 = p516zb.q.a(r10, r1)
                if (r0 != r3) goto L54
                goto L210
            L54:
                com.apple.android.music.storeapi.model.UserProfile r0 = (com.apple.android.music.storeapi.model.UserProfile) r0
                Xa.q.a(r0)
                com.google.gson.Gson r10 = p224kb.C5252f.f62724a
                kb.d r10 = new kb.d
                r10.<init>()
                Mh.a r11 = new Mh.a
                r11.<init>(r10)
                zh.l r10 = p502yh.a.a()
                Mh.m r10 = r11.i(r10)
                r1.f50376a = r0
                r1.f50378c = r7
                java.lang.Object r7 = p515z9.j.b(r10, r1)
                if (r7 != r3) goto L30
                goto L210
            L79:
                com.apple.android.music.model.SocialPlaylistResponse r7 = (com.apple.android.music.model.SocialPlaylistResponse) r7
                com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
                com.apple.android.music.AppleMusicApplication.a.a()
                java.util.Map r0 = r7.getContentItems()
                com.apple.android.medialibrary.library.MediaLibrary$e r11 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeUnknown
                com.apple.android.medialibrary.library.MediaLibrary r11 = com.apple.android.medialibrary.library.a.d0()
                if (r11 == 0) goto L187
                com.apple.android.medialibrary.library.MediaLibrary r11 = com.apple.android.medialibrary.library.a.d0()
                com.apple.android.medialibrary.library.a r11 = (com.apple.android.medialibrary.library.a) r11
                boolean r11 = r11.r()
                if (r11 != 0) goto L9a
                goto L187
            L9a:
                F.a r11 = new F.a
                r11.<init>()
                java.util.ArrayList r12 = new java.util.ArrayList
                r12.<init>()
                java.util.Set r13 = r0.keySet()
                java.util.Iterator r13 = r13.iterator()
                r14 = 0
            Lad:
                boolean r15 = r13.hasNext()
                if (r15 == 0) goto L11c
                java.lang.Object r15 = r13.next()
                java.lang.String r15 = (java.lang.String) r15
                java.lang.Object r15 = r0.get(r15)
                com.apple.android.music.model.CollectionItemView r15 = (com.apple.android.music.model.CollectionItemView) r15
                int r5 = r15.getContentType()
                r9 = 4
                if (r5 != r9) goto L116
                java.lang.String[] r5 = r15.getFormerIds()
                if (r5 == 0) goto Le8
                int r9 = r5.length
                if (r9 <= 0) goto Le8
                r9 = 0
            Ld0:
                int r6 = r5.length
                if (r9 >= r6) goto Le8
                r6 = r5[r9]
                r16 = r2
                java.lang.String r2 = r15.getId()
                r11.put(r6, r2)
                r2 = r5[r9]
                r12.add(r2)
                int r9 = r9 + 1
                r2 = r16
                goto Ld0
            Le8:
                r16 = r2
                boolean r2 = r15 instanceof com.apple.android.music.model.PlaylistCollectionItem
                if (r2 == 0) goto L10e
                com.apple.android.music.model.PlaylistCollectionItem r15 = (com.apple.android.music.model.PlaylistCollectionItem) r15
                java.lang.String r2 = r15.getId()
                if (r2 == 0) goto Lfe
                java.lang.String r2 = r15.getId()
                r12.add(r2)
                goto L118
            Lfe:
                java.lang.String r2 = r15.getLibraryPlaylistId()
                if (r2 == 0) goto L118
                java.lang.String r2 = r15.getLibraryPlaylistId()
                r12.add(r2)
                r14 = r16
                goto L118
            L10e:
                java.lang.String r2 = r15.getId()
                r12.add(r2)
                goto L118
            L116:
                r16 = r2
            L118:
                r2 = r16
                r6 = 3
                goto Lad
            L11c:
                r16 = r2
                boolean r2 = r12.isEmpty()
                if (r2 != 0) goto L187
                java.util.concurrent.CountDownLatch r2 = new java.util.concurrent.CountDownLatch
                r5 = r16
                r2.<init>(r5)
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>()
                java.util.Iterator r6 = r12.iterator()
            L134:
                boolean r9 = r6.hasNext()
                if (r9 == 0) goto L159
                java.lang.Object r9 = r6.next()
                java.lang.String r9 = (java.lang.String) r9
                if (r14 == 0) goto L14c
                com.apple.android.medialibrary.library.MediaLibrary$e r12 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
                M6.d$b r13 = M6.d.b.ID_TYPE_UNIVERSAL_CLOUD_ID
                M6.d r15 = new M6.d
                r15.<init>(r12, r13, r9)
                goto L155
            L14c:
                com.apple.android.medialibrary.library.MediaLibrary$e r12 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
                M6.d$b r13 = M6.d.b.ID_TYPE_STORE_CLOUD_ID
                M6.d r15 = new M6.d
                r15.<init>(r12, r13, r9)
            L155:
                r5.add(r15)
                goto L134
            L159:
                Fh.a$j r6 = Fh.a.f4432e
                N6.i$a r9 = new N6.i$a
                r9.<init>()
                r12 = 1
                r9.f13181f = r12
                r9.f13195n = r14
                N6.g r9 = r9.a()
                com.apple.android.medialibrary.library.MediaLibrary r12 = com.apple.android.medialibrary.library.a.d0()
                com.apple.android.medialibrary.library.a r12 = (com.apple.android.medialibrary.library.a) r12
                zh.m r5 = r12.D(r5, r9)
                e8.a r9 = new e8.a
                r9.<init>(r14, r11, r0, r2)
                r5.j(r9, r6)
                java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.InterruptedException -> L183
                r5 = 10
                r2.await(r5, r0)     // Catch: java.lang.InterruptedException -> L183
                goto L187
            L183:
                r0 = move-exception
                r0.printStackTrace()
            L187:
                java.util.Map r0 = r7.getContentItems()
                java.util.List r2 = r7.getItemIds()
                if (r2 != 0) goto L193
                bi.x r2 = p042bi.x.f36258a
            L193:
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>()
                java.util.Iterator r2 = r2.iterator()
            L19e:
                boolean r6 = r2.hasNext()
                if (r6 == 0) goto L1f2
                java.lang.Object r6 = r2.next()
                java.lang.String r6 = (java.lang.String) r6
                java.lang.Object r7 = r0.get(r6)
                boolean r9 = r7 instanceof com.apple.android.music.model.PlaylistCollectionItem
                if (r9 == 0) goto L1b5
                com.apple.android.music.model.PlaylistCollectionItem r7 = (com.apple.android.music.model.PlaylistCollectionItem) r7
                goto L1b6
            L1b5:
                r7 = 0
            L1b6:
                if (r7 == 0) goto L1eb
                db.a r17 = new db.a
                java.lang.String r9 = r7.getLibraryPlaylistId()
                if (r9 != 0) goto L1c9
                java.lang.String r9 = r7.getId()
                if (r9 != 0) goto L1c9
                r18 = r6
                goto L1cb
            L1c9:
                r18 = r9
            L1cb:
                kotlin.jvm.internal.l.d(r18)
                java.lang.String r6 = r7.getTitle()
                if (r6 != 0) goto L1d7
                r19 = r8
                goto L1d9
            L1d7:
                r19 = r6
            L1d9:
                java.lang.String r20 = r7.getSubTitle()
                java.lang.String r22 = r7.getImageUrl()
                boolean r21 = r7.isSharedPlaylist()
                r17.<init>(r18, r19, r20, r21, r22)
                r6 = r17
                goto L1ec
            L1eb:
                r6 = 0
            L1ec:
                if (r6 == 0) goto L19e
                r5.add(r6)
                goto L19e
            L1f2:
                Xa.c r0 = com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.access$getSocialHelper$p(r4)
                r0.getClass()
                kb.w r0 = new kb.w
                r0.<init>()
                Mh.a r2 = new Mh.a
                r2.<init>(r0)
                r1.f50376a = r10
                r1.f50377b = r5
                r6 = 3
                r1.f50378c = r6
                java.lang.Object r0 = p515z9.j.b(r2, r1)
                if (r0 != r3) goto L211
            L210:
                return r3
            L211:
                r14 = r5
                r1 = r10
            L213:
                java.lang.String r2 = "toSuspendable(...)"
                kotlin.jvm.internal.l.f(r0, r2)
                com.apple.android.music.model.SocialProfileAdditionalSettingsResponse r0 = (com.apple.android.music.model.SocialProfileAdditionalSettingsResponse) r0
                com.apple.android.music.model.SocialProfileAdditionalSettings r0 = r0.additionalSettings
                if (r0 == 0) goto L227
                boolean r0 = r0.hideListeningTo
                r5 = 1
                if (r0 != r5) goto L225
                r0 = r5
                goto L229
            L225:
                r0 = 0
                goto L229
            L227:
                r5 = 1
                goto L225
            L229:
                if (r1 == 0) goto L232
                boolean r2 = r1.isPrivate()
                if (r2 != r5) goto L232
                goto L298
            L232:
                android.app.Application r2 = r4.getApplication()
                com.apple.android.music.utils.i r3 = com.apple.android.music.utils.C4153i.f51285a
                java.lang.String r3 = "context"
                kotlin.jvm.internal.l.g(r2, r3)
                ja.b r2 = p202ja.C5105b.f60694a
                r2.getClass()
                ja.E0 r3 = p202ja.C5105b.a()
                r5 = -1
                java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
                O2.e$a<java.lang.Integer> r7 = p202ja.C5105b.f60696c
                java.lang.Object r3 = r3.d(r7, r6)
                r6 = r3
                java.lang.Number r6 = (java.lang.Number) r6
                int r6 = r6.intValue()
                if (r6 < 0) goto L25b
                goto L25c
            L25b:
                r3 = 0
            L25c:
                java.lang.Integer r3 = (java.lang.Integer) r3
                r2.getClass()
                ja.E0 r2 = p202ja.C5105b.a()
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                O2.e$a<java.lang.Integer> r6 = p202ja.C5105b.f60695b
                java.lang.Object r2 = r2.d(r6, r5)
                r5 = r2
                java.lang.Number r5 = (java.lang.Number) r5
                int r5 = r5.intValue()
                if (r5 < 0) goto L279
                goto L27a
            L279:
                r2 = 0
            L27a:
                java.lang.Integer r2 = (java.lang.Integer) r2
                boolean r5 = p202ja.a1.k()
                com.apple.android.music.utils.i r2 = com.apple.android.music.utils.C4153i.f51285a
                java.lang.String r6 = "<this>"
                if (r3 == 0) goto L293
                int r3 = r3.intValue()
                r7 = 18
                if (r3 >= r7) goto L293
                kotlin.jvm.internal.l.g(r2, r6)
                r5 = 1
                goto L296
            L293:
                kotlin.jvm.internal.l.g(r2, r6)
            L296:
                if (r5 == 0) goto L29a
            L298:
                r13 = 1
                goto L29b
            L29a:
                r13 = 0
            L29b:
                androidx.lifecycle.MutableLiveData r2 = com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.access$get_editUiState$p(r4)
                if (r1 == 0) goto L2aa
                java.lang.String r3 = r1.getName()
                if (r3 != 0) goto L2a8
                goto L2aa
            L2a8:
                r10 = r3
                goto L2ab
            L2aa:
                r10 = r8
            L2ab:
                if (r1 == 0) goto L2b6
                java.lang.String r3 = r1.getHandle()
                if (r3 != 0) goto L2b4
                goto L2b6
            L2b4:
                r11 = r3
                goto L2b7
            L2b6:
                r11 = r8
            L2b7:
                if (r1 == 0) goto L2d4
                com.apple.android.music.storeapi.model.UserProfileImage r1 = r1.getProfileImage()
                if (r1 == 0) goto L2d4
                java.lang.String r1 = r1.getUrl()
                if (r1 == 0) goto L2d4
                int r3 = r1.length()
                if (r3 <= 0) goto L2cd
                r9 = 1
                goto L2ce
            L2cd:
                r9 = 0
            L2ce:
                if (r9 == 0) goto L2d4
                r12 = r1
            L2d1:
                r16 = 1
                goto L2d6
            L2d4:
                r12 = 0
                goto L2d1
            L2d6:
                r15 = r0 ^ 1
                db.b r9 = new db.b
                r9.<init>(r10, r11, r12, r13, r14, r15)
                com.apple.android.music.social.viewmodel.a$c r0 = new com.apple.android.music.social.viewmodel.a$c
                r0.<init>(r9)
                r2.postValue(r0)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.a<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.e f50380a = null;

        static {
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$e r0 = new com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$e
                r0.<init>()
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.e.f50380a = r0
                return
        }

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ java.lang.String invoke() {
                r0 = this;
                java.lang.String r0 = "Error loading edit-profile data: "
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$saveEditProfile$1", f = "SocialProfileEditViewModel.kt", l = {196, 208, 223, 229}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.Map f50381a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f50382b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f50383c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50384d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p079db.c f50385e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ android.net.Uri f50386f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileEditViewModel f50387g;

        public f(p079db.c r1, android.net.Uri r2, com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r3, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.f> r4) {
                r0 = this;
                r0.f50385e = r1
                r0.f50386f = r2
                r0.f50387g = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$f r0 = new com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$f
                android.net.Uri r1 = r3.f50386f
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r2 = r3.f50387g
                db.c r3 = r3.f50385e
                r0.<init>(r3, r1, r2, r5)
                r0.f50384d = r4
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$f r0 = (com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
                r16 = this;
                r0 = r16
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f50383c
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r3 = r0.f50387g
                db.c r4 = r0.f50385e
                r5 = 0
                java.lang.String r6 = "artworkToken"
                r7 = 4
                r8 = 3
                r9 = 2
                r10 = 1
                java.lang.String r11 = r4.f56697b
                if (r2 == 0) goto L56
                if (r2 == r10) goto L45
                if (r2 == r9) goto L33
                if (r2 == r8) goto L2c
                if (r2 != r7) goto L24
                p020ai.r.b(r17)
                r0 = r17
                goto L16a
            L24:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L2c:
                int r2 = r0.f50382b
                p020ai.r.b(r17)
                goto L159
            L33:
                int r2 = r0.f50382b
                java.util.Map r6 = r0.f50381a
                java.util.Map r6 = (java.util.Map) r6
                java.lang.Object r9 = r0.f50384d
                Nj.G r9 = (Nj.G) r9
                p020ai.r.b(r17)
                r14 = r2
                r2 = r17
                goto Lfc
            L45:
                int r2 = r0.f50382b
                java.util.Map r12 = r0.f50381a
                java.util.Map r12 = (java.util.Map) r12
                java.lang.Object r13 = r0.f50384d
                Nj.G r13 = (Nj.G) r13
                p020ai.r.b(r17)
                r14 = r2
                r2 = r17
                goto La4
            L56:
                p020ai.r.b(r17)
                java.lang.Object r2 = r0.f50384d
                r13 = r2
                Nj.G r13 = (Nj.G) r13
                java.lang.String r2 = r4.f56701f
                java.lang.String r12 = r4.f56696a
                boolean r2 = kotlin.jvm.internal.l.c(r12, r2)
                java.lang.String r14 = r4.f56702g
                boolean r14 = kotlin.jvm.internal.l.c(r11, r14)
                r14 = r14 ^ r10
                android.net.Uri r15 = r0.f50386f
                if (r15 == 0) goto L7b
                android.net.Uri r7 = android.net.Uri.EMPTY
                boolean r7 = r15.equals(r7)
                if (r7 != 0) goto L7b
                r7 = r10
                goto L7c
            L7b:
                r7 = 0
            L7c:
                java.util.LinkedHashMap r8 = new java.util.LinkedHashMap
                r8.<init>()
                if (r2 != 0) goto L88
                java.lang.String r2 = "name"
                r8.put(r2, r12)
            L88:
                if (r7 == 0) goto Lb6
                r3.setCroppedImageFileUri(r15)
                byte[] r2 = r3.readImageData()
                if (r2 == 0) goto La8
                r0.f50384d = r13
                r0.f50381a = r8
                r0.f50382b = r14
                r0.f50383c = r10
                java.lang.Object r2 = r3.uploadImageToServer(r2, r0)
                if (r2 != r1) goto La3
                goto L169
            La3:
                r12 = r8
            La4:
                com.apple.android.music.storeapi.model.UserProfileImage r2 = (com.apple.android.music.storeapi.model.UserProfileImage) r2
                r8 = r12
                goto La9
            La8:
                r2 = r5
            La9:
                if (r2 == 0) goto Lb4
                java.lang.String r2 = r2.getToken()
                if (r2 == 0) goto Lb4
                r8.put(r6, r2)
            Lb4:
                r6 = r8
                goto Lc4
            Lb6:
                android.net.Uri r2 = android.net.Uri.EMPTY
                boolean r2 = kotlin.jvm.internal.l.c(r15, r2)
                if (r2 == 0) goto Lb4
                java.lang.String r2 = " "
                r8.put(r6, r2)
                goto Lb4
            Lc4:
                boolean r2 = r4.f56703h
                if (r2 == 0) goto Ld3
                boolean r2 = r4.f56698c
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                java.lang.String r7 = "isPrivate"
                r6.put(r7, r2)
            Ld3:
                boolean r2 = r4.f56705j
                if (r2 == 0) goto Le3
                boolean r2 = r4.f56700e
                r2 = r2 ^ r10
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                java.lang.String r7 = "hideListeningTo"
                r6.put(r7, r2)
            Le3:
                Xa.q r2 = Xa.q.f26161a
                r0.f50384d = r13
                r7 = r6
                java.util.Map r7 = (java.util.Map) r7
                r0.f50381a = r7
                r0.f50382b = r14
                r0.f50383c = r9
                r2.getClass()
                java.lang.Object r2 = Xa.q.d(r6, r0)
                if (r2 != r1) goto Lfb
                goto L169
            Lfb:
                r9 = r13
            Lfc:
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 != 0) goto L11b
                N5.Y r0 = new N5.Y
                r1 = 5
                r0.<init>(r6, r1)
                C3.C0984b.i(r9, r0)
                db.f r0 = new db.f
                r1 = 2132020157(0x7f140bbd, float:1.967867E38)
                r0.<init>(r1, r5)
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.access$postSaveFailure(r3, r0)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            L11b:
                boolean r2 = r4.f56704i
                if (r2 == 0) goto L15a
                com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
                if (r2 == 0) goto L138
                com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
                boolean r2 = r2.isReady()
                if (r2 == 0) goto L138
                com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
                com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.a.c()
                com.apple.android.medialibrary.library.MediaLibrary$g r6 = com.apple.android.medialibrary.library.MediaLibrary.g.UserInitiatedPoll
                r2.l(r6, r5, r5)
            L138:
                Xa.q r2 = Xa.q.f26161a
                java.lang.Object r4 = r4.f56699d
                r0.f50384d = r5
                r0.f50381a = r5
                r0.f50382b = r14
                r6 = 3
                r0.f50383c = r6
                r2.getClass()
                Xj.c r2 = Nj.Y.f13596a
                Xj.b r2 = Xj.b.f26480b
                Xa.y r6 = new Xa.y
                r6.<init>(r4, r5)
                java.lang.Object r2 = Nj.C1699g.f(r2, r6, r0)
                if (r2 != r1) goto L158
                goto L169
            L158:
                r2 = r14
            L159:
                r14 = r2
            L15a:
                if (r14 == 0) goto L175
                r0.f50384d = r5
                r0.f50381a = r5
                r2 = 4
                r0.f50383c = r2
                java.lang.Object r0 = com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.access$commitHandle(r3, r11, r0)
                if (r0 != r1) goto L16a
            L169:
                return r1
            L16a:
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 != 0) goto L175
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            L175:
                p202ja.T0.n(r10)
                androidx.lifecycle.MutableLiveData r0 = com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.access$get_saveResult$p(r3)
                com.apple.android.music.common.T0 r1 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.SUCCESS
                r1.<init>(r2, r5, r5)
                r0.postValue(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements p308oi.a<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.g f50388a = null;

        static {
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$g r0 = new com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$g
                r0.<init>()
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.g.f50388a = r0
                return
        }

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ java.lang.String invoke() {
                r0 = this;
                java.lang.String r0 = "Error saving edit-profile data: "
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileEditViewModel f50389a;

        public h(com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f50389a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$e r1 = com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.e.f50380a
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r0 = r0.f50389a
                C3.C0984b.i(r0, r1)
                androidx.lifecycle.MutableLiveData r0 = com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.access$get_editUiState$p(r0)
                com.apple.android.music.social.viewmodel.a$a r1 = new com.apple.android.music.social.viewmodel.a$a
                r1.<init>(r2)
                r0.postValue(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileEditViewModel f50390a;

        public i(com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f50390a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$g r3 = com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.g.f50388a
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r2 = r2.f50390a
                C3.C0984b.i(r2, r3)
                androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.access$get_saveResult$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                boolean r2 = r2.isNetworkError(r4)
                if (r2 == 0) goto L16
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.NETWORK_FAIL
                goto L18
            L16:
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.FAIL
            L18:
                r1 = 0
                r0.<init>(r2, r1, r4)
                r3.postValue(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileEditViewModel f50391a;

        public j(com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f50391a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$b r3 = com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.b.f50373a
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r2 = r2.f50391a
                C3.C0984b.i(r2, r3)
                androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.access$get_deleteResult$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                boolean r2 = r2.isNetworkError(r4)
                if (r2 == 0) goto L16
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.NETWORK_FAIL
                goto L18
            L16:
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.FAIL
            L18:
                r1 = 0
                r0.<init>(r2, r1, r4)
                r3.postValue(r0)
                return
        }
    }

    public SocialProfileEditViewModel(android.app.Application r2, androidx.lifecycle.SavedStateHandle r3) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "savedStateHandle"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            Xa.c r2 = new Xa.c
            r2.<init>()
            r1.socialHelper = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            com.apple.android.music.social.viewmodel.a$b r3 = com.apple.android.music.social.viewmodel.a.b.f50508a
            r2.<init>(r3)
            r1._editUiState = r2
            r1.editUiState = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1._saveResult = r2
            r1.saveResult = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1._deleteResult = r2
            r1.deleteResult = r2
            com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$h r2 = new com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$h
            r2.<init>(r1)
            r1.loadErrorHandler = r2
            com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$i r2 = new com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$i
            r2.<init>(r1)
            r1.saveErrorHandler = r2
            com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$j r2 = new com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$j
            r2.<init>(r1)
            r1.deleteErrorHandler = r2
            return
    }

    public static final /* synthetic */ java.lang.Object access$commitHandle(com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r0, java.lang.String r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.commitHandle(r1, r2)
            return r0
    }

    public static final /* synthetic */ Xa.c access$getSocialHelper$p(com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r0) {
            Xa.c r0 = r0.socialHelper
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_deleteResult$p(com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r0) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.lang.Object>> r0 = r0._deleteResult
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_editUiState$p(com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r0) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.social.viewmodel.a> r0 = r0._editUiState
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_saveResult$p(com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r0) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.lang.Object>> r0 = r0._saveResult
            return r0
    }

    public static final /* synthetic */ void access$postSaveFailure(com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r0, p079db.f r1) {
            r0.postSaveFailure(r1)
            return
    }

    private final java.lang.Object commitHandle(java.lang.String r6, kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
            r5 = this;
            boolean r0 = r7 instanceof com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.a
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$a r0 = (com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.a) r0
            int r1 = r0.f50372e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f50372e = r1
            goto L18
        L13:
            com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$a r0 = new com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$a
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f50370c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f50372e
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            java.lang.String r6 = r0.f50369b
            com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r5 = r0.f50368a
            p020ai.r.b(r7)
            goto L58
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            p020ai.r.b(r7)
            Xa.q r7 = Xa.q.f26161a
            java.lang.String r2 = "handle"
            java.util.Map r2 = F9.d.a(r2, r6)
            r0.f50368a = r5
            r0.f50369b = r6
            r0.f50372e = r4
            r7.getClass()
            Xj.c r7 = Nj.Y.f13596a
            Xj.b r7 = Xj.b.f26480b
            Xa.x r4 = new Xa.x
            r4.<init>(r2, r3)
            java.lang.Object r7 = Nj.C1699g.f(r7, r4, r0)
            if (r7 != r1) goto L58
            return r1
        L58:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r7
            if (r7 == 0) goto L69
            com.apple.android.music.mediaapi.models.Error[] r0 = r7.getErrors()
            if (r0 == 0) goto L69
            java.lang.Object r0 = p042bi.n.S(r0)
            r3 = r0
            com.apple.android.music.mediaapi.models.Error r3 = (com.apple.android.music.mediaapi.models.Error) r3
        L69:
            if (r7 == 0) goto L70
            if (r3 != 0) goto L70
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            return r5
        L70:
            Rb.r r7 = new Rb.r
            r7.<init>(r6, r3)
            C3.C0984b.i(r5, r7)
            db.f r6 = r5.profileWriteFailureFor(r3)
            r5.postSaveFailure(r6)
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
    }

    private static final java.lang.String commitHandle$lambda$3(java.lang.String r4, com.apple.android.music.mediaapi.models.Error r5) {
            r0 = 0
            if (r5 == 0) goto L8
            java.lang.Integer r1 = r5.getStatus()
            goto L9
        L8:
            r1 = r0
        L9:
            if (r5 == 0) goto L10
            java.lang.String r2 = r5.getCode()
            goto L11
        L10:
            r2 = r0
        L11:
            if (r5 == 0) goto L17
            java.lang.String r0 = r5.getDetail()
        L17:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r3 = "commitHandle(): handle '"
            r5.<init>(r3)
            r5.append(r4)
            java.lang.String r4 = "' rejected status="
            r5.append(r4)
            r5.append(r1)
            java.lang.String r4 = " code="
            r5.append(r4)
            java.lang.String r4 = " detail="
            java.lang.String r4 = F9.k.c(r5, r2, r4, r0)
            return r4
    }

    public static /* synthetic */ java.lang.String g(java.lang.String r0, com.apple.android.music.mediaapi.models.Error r1) {
            java.lang.String r0 = commitHandle$lambda$3(r0, r1)
            return r0
    }

    private final void postSaveFailure(p079db.f r4) {
            r3 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.lang.Object>> r3 = r3._saveResult
            com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
            r2 = 0
            r0.<init>(r1, r4, r2)
            r3.postValue(r0)
            return
    }

    public final void clearResults() {
            r2 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.lang.Object>> r0 = r2._saveResult
            r1 = 0
            r0.setValue(r1)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.lang.Object>> r2 = r2._deleteResult
            r2.setValue(r1)
            return
    }

    public final void deleteProfile() {
            r4 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.lang.Object>> r0 = r4._deleteResult
            com.apple.android.music.common.T0 r1 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.LOADING
            r3 = 0
            r1.<init>(r2, r3, r3)
            r0.postValue(r1)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            Nj.D r2 = r4.deleteErrorHandler
            ei.e r1 = r1.plus(r2)
            com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$c r2 = new com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$c
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<java.lang.Object>> getDeleteResult() {
            r0 = this;
            androidx.lifecycle.H<com.apple.android.music.common.T0<java.lang.Object>> r0 = r0.deleteResult
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.social.viewmodel.a> getEditUiState() {
            r0 = this;
            androidx.lifecycle.H<com.apple.android.music.social.viewmodel.a> r0 = r0.editUiState
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<java.lang.Object>> getSaveResult() {
            r0 = this;
            androidx.lifecycle.H<com.apple.android.music.common.T0<java.lang.Object>> r0 = r0.saveResult
            return r0
    }

    public final void loadEditProfile() {
            r4 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.social.viewmodel.a> r0 = r4._editUiState
            com.apple.android.music.social.viewmodel.a$b r1 = com.apple.android.music.social.viewmodel.a.b.f50508a
            r0.postValue(r1)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            Nj.D r2 = r4.loadErrorHandler
            ei.e r1 = r1.plus(r2)
            com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$d r2 = new com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$d
            r3 = 0
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    public final void saveEditProfile(p079db.c r5, android.net.Uri r6) {
            r4 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r5, r0)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.lang.Object>> r0 = r4._saveResult
            com.apple.android.music.common.T0 r1 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.LOADING
            r3 = 0
            r1.<init>(r2, r3, r3)
            r0.postValue(r1)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            Nj.D r2 = r4.saveErrorHandler
            ei.e r1 = r1.plus(r2)
            com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$f r2 = new com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$f
            r2.<init>(r5, r6, r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }
}
