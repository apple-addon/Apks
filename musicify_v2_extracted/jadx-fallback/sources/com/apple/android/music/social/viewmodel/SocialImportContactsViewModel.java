package com.apple.android.music.social.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 >2\u00020\u0001:\u0001?B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR)\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020!0 0\u001f8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R$\u0010(\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010'\u0018\u00010&0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010#R'\u0010*\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010'\u0018\u00010&0)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\"\u0010.\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180&0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010#R%\u0010/\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180&0)8\u0006¢\u0006\f\n\u0004\b/\u0010+\u001a\u0004\b0\u0010-R\"\u00101\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0&0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010#R\u001c\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010#R\u001f\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0)8\u0006¢\u0006\f\n\u0004\b3\u0010+\u001a\u0004\b4\u0010-R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010:R\u0014\u0010<\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010:R\u0014\u0010=\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010:¨\u0006@"}, d2 = {"Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;", "Lcom/apple/android/music/social/viewmodel/SocialViewModel;", "Landroid/app/Application;", "application", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "loadProfileShareUrl", "()V", "", "profileId", "followContact", "(Ljava/lang/String;)V", "unfollowContact", "cancelContactFollowRequest", "", "offline", "fetchUserProfile", "(Z)V", "grantedContactsPermission", "loadListOfContacts", "Landroidx/lifecycle/SavedStateHandle;", "Lcom/apple/android/music/model/social/ContactsPageData;", "contactsPageData", "Lcom/apple/android/music/model/social/ContactsPageData;", "getContactsPageData", "()Lcom/apple/android/music/model/social/ContactsPageData;", "setContactsPageData", "(Lcom/apple/android/music/model/social/ContactsPageData;)V", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/apple/android/music/model/SocialProfileStatus;", "statusOverrides", "Landroidx/lifecycle/MutableLiveData;", "getStatusOverrides", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "Lcom/apple/android/music/storeapi/model/UserProfile;", "_userProfile", "Landroidx/lifecycle/H;", "userProfileLiveData", "Landroidx/lifecycle/H;", "getUserProfileLiveData", "()Landroidx/lifecycle/H;", "_contactsList", "contactsListLiveData", "getContactsListLiveData", "_contactAction", "_profileShareUrl", "profileShareUrlLiveData", "getProfileShareUrlLiveData", "LXa/c;", "socialHelper", "LXa/c;", "LNj/D;", "contactsErrorHandler", "LNj/D;", "userProfileErrorHandler", "contactActionErrorHandler", "shareUrlErrorHandler", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialImportContactsViewModel extends com.apple.android.music.social.viewmodel.SocialViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.a Companion = null;
    private static final int DEFAULT_HASH_MATCH_LENGTH = 29;
    private static final java.lang.String KEY_STATUS_OVERRIDES = "importContacts.statusOverrides";
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.lang.String>> _contactAction;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.model.social.ContactsPageData>> _contactsList;
    private final androidx.lifecycle.MutableLiveData<java.lang.String> _profileShareUrl;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.storeapi.model.UserProfile>> _userProfile;
    private final Nj.D contactActionErrorHandler;
    private final Nj.D contactsErrorHandler;
    private final androidx.lifecycle.H<com.apple.android.music.common.T0<com.apple.android.music.model.social.ContactsPageData>> contactsListLiveData;
    private com.apple.android.music.model.social.ContactsPageData contactsPageData;
    private final androidx.lifecycle.H<java.lang.String> profileShareUrlLiveData;
    private final androidx.lifecycle.SavedStateHandle savedStateHandle;
    private final Nj.D shareUrlErrorHandler;
    private final Xa.c socialHelper;
    private final androidx.lifecycle.MutableLiveData<java.util.Map<java.lang.String, com.apple.android.music.model.SocialProfileStatus>> statusOverrides;
    private final Nj.D userProfileErrorHandler;
    private final androidx.lifecycle.H<com.apple.android.music.common.T0<com.apple.android.music.storeapi.model.UserProfile>> userProfileLiveData;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$cancelContactFollowRequest$1", f = "SocialImportContactsViewModel.kt", l = {106}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50342a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f50343b;

        public b(java.lang.String r1, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.b> r2) {
                r0 = this;
                r0.f50343b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$b r1 = new com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$b
                java.lang.String r0 = r0.f50343b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$b r0 = (com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f50342a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L2d
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r4 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                w9.a r4 = r4.getMediaApi()
                java.lang.String r1 = r3.f50343b
                java.util.List r1 = Bd.c.l(r1)
                r3.f50342a = r2
                java.lang.Object r3 = r4.a0(r1, r3)
                if (r3 != r0) goto L2d
                return r0
            L2d:
                Xa.q r3 = Xa.q.f26161a
                r3.getClass()
                Xa.q.f26167g = r2
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.a<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.c f50344a = null;

        static {
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$c r0 = new com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$c
                r0.<init>()
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.c.f50344a = r0
                return
        }

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ java.lang.String invoke() {
                r0 = this;
                java.lang.String r0 = "Error on follow/unfollow action"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.a<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.d f50345a = null;

        static {
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$d r0 = new com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$d
                r0.<init>()
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.d.f50345a = r0
                return
        }

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ java.lang.String invoke() {
                r0 = this;
                java.lang.String r0 = "Error loading contacts list"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$fetchUserProfile$1", f = "SocialImportContactsViewModel.kt", l = {125, 127}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50346a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialImportContactsViewModel f50347b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f50348c;

        public e(com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r1, boolean r2, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.e> r3) {
                r0 = this;
                r0.f50347b = r1
                r0.f50348c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$e r2 = new com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$e
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r0 = r1.f50347b
                boolean r1 = r1.f50348c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$e r0 = (com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f50346a
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r2 = r10.f50347b
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L20
                if (r1 == r4) goto L1c
                if (r1 != r3) goto L14
                p020ai.r.b(r11)
                goto La2
            L14:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1c:
                p020ai.r.b(r11)
                goto L93
            L20:
                p020ai.r.b(r11)
                androidx.lifecycle.MutableLiveData r11 = com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.access$get_userProfile$p(r2)
                com.apple.android.music.common.T0 r1 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r6 = com.apple.android.music.common.U0.LOADING
                r1.<init>(r6, r5, r5)
                r11.postValue(r1)
                lb.b r11 = D1.v.e()
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r11 = r11.a()
                if (r11 != 0) goto L53
                androidx.lifecycle.MutableLiveData r10 = com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.access$get_userProfile$p(r2)
                com.apple.android.music.common.T0 r11 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "AccountStore is null"
                r1.<init>(r2)
                r11.<init>(r0, r5, r1)
                r10.postValue(r11)
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
            L53:
                long r6 = r11.dsid()
                r8 = 0
                int r11 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r11 != 0) goto L75
                androidx.lifecycle.MutableLiveData r10 = com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.access$get_userProfile$p(r2)
                com.apple.android.music.common.T0 r11 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "Invalid DSID"
                r1.<init>(r2)
                r11.<init>(r0, r5, r1)
                r10.postValue(r11)
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
            L75:
                boolean r11 = r10.f50348c
                if (r11 == 0) goto L96
                lb.b r11 = D1.v.e()
                com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r11 = r11.i()
                com.apple.android.music.storeapi.model.UserProfile r11 = r11.userProfile(r6)
                if (r11 != 0) goto La4
                D1.v.e()
                r10.f50346a = r4
                java.lang.Object r11 = p516zb.q.a(r6, r10)
                if (r11 != r0) goto L93
                goto La1
            L93:
                com.apple.android.music.storeapi.model.UserProfile r11 = (com.apple.android.music.storeapi.model.UserProfile) r11
                goto La4
            L96:
                D1.v.e()
                r10.f50346a = r3
                java.lang.Object r11 = p516zb.q.a(r6, r10)
                if (r11 != r0) goto La2
            La1:
                return r0
            La2:
                com.apple.android.music.storeapi.model.UserProfile r11 = (com.apple.android.music.storeapi.model.UserProfile) r11
            La4:
                androidx.lifecycle.MutableLiveData r10 = com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.access$get_userProfile$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS
                r0.<init>(r1, r11, r5)
                r10.postValue(r0)
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$followContact$1", f = "SocialImportContactsViewModel.kt", l = {87}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f50350b;

        public f(java.lang.String r1, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.f> r2) {
                r0 = this;
                r0.f50350b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$f r1 = new com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$f
                java.lang.String r0 = r0.f50350b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$f r0 = (com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f50349a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L2d
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r4 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                w9.a r4 = r4.getMediaApi()
                java.lang.String r1 = r3.f50350b
                java.util.List r1 = Bd.c.l(r1)
                r3.f50349a = r2
                java.lang.Object r3 = r4.c0(r1, r3)
                if (r3 != r0) goto L2d
                return r0
            L2d:
                Xa.q r3 = Xa.q.f26161a
                r3.getClass()
                Xa.q.f26167g = r2
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$loadListOfContacts$1", f = "SocialImportContactsViewModel.kt", l = {146}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.HashMap f50351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.util.HashMap f50352b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p224kb.E f50353c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f50354d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50355e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialImportContactsViewModel f50356f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ boolean f50357g;

        public g(com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r1, boolean r2, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.g> r3) {
                r0 = this;
                r0.f50356f = r1
                r0.f50357g = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$g r0 = new com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$g
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r1 = r2.f50356f
                boolean r2 = r2.f50357g
                r0.<init>(r1, r2, r4)
                r0.f50355e = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$g r0 = (com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r25) {
                r24 = this;
                r0 = r24
                r3 = 1
                fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
                int r5 = r0.f50354d
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r6 = r0.f50356f
                java.lang.String r7 = "contacts"
                r9 = 0
                if (r5 == 0) goto L2c
                if (r5 != r3) goto L24
                kb.E r1 = r0.f50353c
                java.util.HashMap r2 = r0.f50352b
                java.util.HashMap r4 = r0.f50351a
                java.lang.Object r0 = r0.f50355e
                Nj.G r0 = (Nj.G) r0
                p020ai.r.b(r25)
                r5 = r0
                r22 = r6
                r0 = r25
                goto L2b7
            L24:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L2c:
                p020ai.r.b(r25)
                java.lang.Object r5 = r0.f50355e
                Nj.G r5 = (Nj.G) r5
                androidx.lifecycle.MutableLiveData r10 = com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.access$get_contactsList$p(r6)
                com.apple.android.music.common.T0 r11 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r12 = com.apple.android.music.common.U0.LOADING
                r11.<init>(r12, r9, r9)
                r10.postValue(r11)
                boolean r10 = r0.f50357g
                if (r10 == 0) goto L3a9
                Xa.c r10 = com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.access$getSocialHelper$p(r6)
                r10.getClass()
                java.lang.String r14 = "mimetype"
                java.lang.String r15 = "data1"
                java.lang.String r11 = "contact_id"
                java.lang.String r12 = "display_name"
                java.lang.String r13 = "photo_uri"
                java.lang.String r16 = "data1"
                java.lang.String r17 = "is_primary"
                java.lang.String[] r20 = new java.lang.String[]{r11, r12, r13, r14, r15, r16, r17}
                com.apple.android.music.AppleMusicApplication r10 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r10 = com.apple.android.music.AppleMusicApplication.a.a()
                android.content.ContentResolver r18 = r10.getContentResolver()
                android.net.Uri r19 = android.provider.ContactsContract.Data.CONTENT_URI
                java.lang.String r10 = "vnd.android.cursor.item/email_v2"
                java.lang.String r11 = "vnd.android.cursor.item/phone_v2"
                java.lang.String[] r22 = new java.lang.String[]{r10, r11}
                r23 = 0
                java.lang.String r21 = "mimetype=? OR mimetype=?"
                android.database.Cursor r12 = r18.query(r19, r20, r21, r22, r23)
                java.util.HashMap r13 = new java.util.HashMap
                r13.<init>()
                boolean r14 = r12.moveToFirst()
                if (r14 == 0) goto L10a
            L85:
                java.lang.String r14 = "contact_id"
                int r14 = r12.getColumnIndex(r14)
                java.lang.String r14 = r12.getString(r14)
                java.lang.String r15 = "display_name"
                int r15 = r12.getColumnIndex(r15)
                java.lang.String r15 = r12.getString(r15)
                r16 = r3
                java.lang.String r3 = "photo_uri"
                int r3 = r12.getColumnIndex(r3)
                java.lang.String r3 = r12.getString(r3)
                r17 = 4
                java.lang.String r1 = "mimetype"
                int r1 = r12.getColumnIndex(r1)
                java.lang.String r1 = r12.getString(r1)
                boolean r18 = r13.containsKey(r14)
                if (r18 == 0) goto Lbe
                java.lang.Object r3 = r13.get(r14)
                com.apple.android.music.model.ContactRequestBodyModel r3 = (com.apple.android.music.model.ContactRequestBodyModel) r3
                goto Ld0
            Lbe:
                com.apple.android.music.model.ContactRequestBodyModel r8 = new com.apple.android.music.model.ContactRequestBodyModel
                r8.<init>()
                r8.setId(r14)
                r8.setName(r15)
                r8.setImageUrl(r3)
                r13.put(r14, r8)
                r3 = r8
            Ld0:
                boolean r8 = r1.equals(r11)
                java.lang.String r14 = "data1"
                if (r8 == 0) goto Le4
                int r1 = r12.getColumnIndex(r14)
                java.lang.String r1 = r12.getString(r1)
                r3.addPhoneNumber(r1)
                goto Lff
            Le4:
                boolean r1 = r1.equals(r10)
                if (r1 == 0) goto Lff
                java.lang.String r1 = "is_primary"
                int r1 = r12.getColumnIndex(r1)
                int r1 = r12.getInt(r1)
                int r8 = r12.getColumnIndex(r14)
                java.lang.String r8 = r12.getString(r8)
                r3.addEmailId(r8, r1)
            Lff:
                boolean r1 = r12.moveToNext()
                if (r1 != 0) goto L106
                goto L10e
            L106:
                r3 = r16
                goto L85
            L10a:
                r16 = r3
                r17 = 4
            L10e:
                r12.close()
                Xa.c r1 = com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.access$getSocialHelper$p(r6)
                r1.getClass()
                java.util.HashMap r1 = new java.util.HashMap
                r1.<init>()
                java.util.Collection r3 = r13.values()
                java.util.Iterator r3 = r3.iterator()
            L125:
                boolean r8 = r3.hasNext()
                if (r8 == 0) goto L1ab
                java.lang.Object r8 = r3.next()
                com.apple.android.music.model.ContactRequestBodyModel r8 = (com.apple.android.music.model.ContactRequestBodyModel) r8
                java.util.List r10 = r8.getPhoneNumbers()
                if (r10 == 0) goto L1a8
                java.util.List r10 = r8.getPhoneNumbers()
                boolean r10 = r10.isEmpty()
                if (r10 != 0) goto L1a8
                java.util.List r10 = r8.getPhoneNumbers()
                java.util.Iterator r10 = r10.iterator()
            L149:
                boolean r11 = r10.hasNext()
                if (r11 == 0) goto L177
                java.lang.Object r11 = r10.next()
                java.lang.String r11 = (java.lang.String) r11
                java.util.UUID r12 = java.util.UUID.randomUUID()
                java.lang.String r12 = r12.toString()
                com.apple.android.music.model.ContactHash r14 = new com.apple.android.music.model.ContactHash
                java.lang.String r15 = r8.getId()
                java.lang.String r2 = "\\D+"
                java.lang.String r9 = ""
                java.lang.String r2 = r11.replaceAll(r2, r9)
                java.lang.String r2 = E.a.k(r2)
                r14.<init>(r15, r2)
                r1.put(r12, r14)
                r9 = 0
                goto L149
            L177:
                java.util.List r2 = r8.getEmails()
                java.util.Iterator r2 = r2.iterator()
            L17f:
                boolean r9 = r2.hasNext()
                if (r9 == 0) goto L1a8
                java.lang.Object r9 = r2.next()
                java.lang.String r9 = (java.lang.String) r9
                java.util.UUID r10 = java.util.UUID.randomUUID()
                java.lang.String r10 = r10.toString()
                com.apple.android.music.model.ContactHash r11 = new com.apple.android.music.model.ContactHash
                java.lang.String r12 = r8.getId()
                java.lang.String r9 = r9.toLowerCase()
                java.lang.String r9 = E.a.k(r9)
                r11.<init>(r12, r9)
                r1.put(r10, r11)
                goto L17f
            L1a8:
                r9 = 0
                goto L125
            L1ab:
                boolean r2 = r1.isEmpty()
                if (r2 == 0) goto L1ba
                com.apple.android.music.model.social.ContactsPageData r0 = new com.apple.android.music.model.social.ContactsPageData
                r1 = 0
                r0.<init>(r1, r1)
                r2 = r6
                goto L3b3
            L1ba:
                com.apple.android.music.storeapi.model.BagConfig r2 = H.C1151a.b()
                if (r2 == 0) goto L1c5
                int r2 = r2.getPartialHashMatchLength()
                goto L1c7
            L1c5:
                r2 = 29
            L1c7:
                gk.r r3 = com.apple.android.music.utils.B0.f51059a
                gk.z r3 = new gk.z
                r3.<init>()
                boolean r8 = r1.isEmpty()
                if (r8 == 0) goto L1d8
                r22 = r6
                goto L286
            L1d8:
                gk.e r8 = new gk.e
                r8.<init>()
                java.util.Set r9 = r1.entrySet()
                java.util.Iterator r9 = r9.iterator()
            L1e5:
                boolean r10 = r9.hasNext()
                if (r10 == 0) goto L27b
                java.lang.Object r10 = r9.next()
                java.util.Map$Entry r10 = (java.util.Map.Entry) r10
                java.lang.Object r11 = r10.getKey()
                java.lang.String r11 = (java.lang.String) r11
                java.lang.Object r10 = r10.getValue()
                com.apple.android.music.model.ContactHash r10 = (com.apple.android.music.model.ContactHash) r10
                gk.z r12 = new gk.z
                r12.<init>()
                java.lang.String r14 = "id"
                gk.B r11 = gk.m.c(r11)
                r12.b(r11, r14)
                java.lang.String r10 = r10.fullHash
                java.math.BigInteger r11 = new java.math.BigInteger
                r14 = 16
                r11.<init>(r10, r14)
                r10 = 2
                java.lang.String r11 = r11.toString(r10)
                int r15 = r11.length()
                java.lang.String r14 = "0"
                r10 = 256(0x100, float:3.59E-43)
                if (r15 >= r10) goto L233
                r22 = r6
                r19 = r9
                r9 = 0
            L228:
                int r6 = 256 - r15
                if (r9 >= r6) goto L237
                java.lang.String r11 = A.b.e(r14, r11)
                int r9 = r9 + 1
                goto L228
            L233:
                r22 = r6
                r19 = r9
            L237:
                int r6 = r11.length()
                if (r6 <= r2) goto L254
                r6 = 0
                java.lang.String r9 = r11.substring(r6, r2)
                int r6 = r2 % 4
                int r6 = 4 - r6
                r11 = r17
                if (r6 == r11) goto L257
                r15 = 0
            L24b:
                if (r15 >= r6) goto L257
                java.lang.String r9 = A.c.d(r9, r14)
                int r15 = r15 + 1
                goto L24b
            L254:
                r11 = r17
                r9 = 0
            L257:
                java.math.BigInteger r6 = new java.math.BigInteger
                r14 = 2
                r6.<init>(r9, r14)
                r9 = 16
                java.lang.String r6 = r6.toString(r9)
                gk.B r6 = gk.m.c(r6)
                java.lang.String r9 = "tag"
                r12.b(r6, r9)
                gk.y r6 = r12.a()
                r8.a(r6)
                r17 = r11
                r9 = r19
                r6 = r22
                goto L1e5
            L27b:
                r22 = r6
                kotlin.Unit r2 = kotlin.Unit.f62964a
                gk.d r2 = r8.b()
                r3.b(r2, r7)
            L286:
                gk.y r2 = r3.a()
                java.lang.String r2 = r2.toString()
                kb.E r3 = p224kb.E.f62677a
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r6 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                w9.a r6 = r6.getMediaApi()
                java.nio.charset.Charset r8 = Gj.C1150b.f5517b
                byte[] r2 = r2.getBytes(r8)
                java.lang.String r8 = "getBytes(...)"
                kotlin.jvm.internal.l.f(r2, r8)
                r0.f50355e = r5
                r0.f50351a = r13
                r0.f50352b = r1
                r0.f50353c = r3
                r8 = r16
                r0.f50354d = r8
                java.lang.Object r0 = r6.r(r2, r0)
                if (r0 != r4) goto L2b4
                return r4
            L2b4:
                r2 = r1
                r1 = r3
                r4 = r13
            L2b7:
                com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse r0 = (com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse) r0
                r1.getClass()
                if (r0 != 0) goto L2c5
                com.apple.android.music.model.SocialContactsResponse r0 = new com.apple.android.music.model.SocialContactsResponse
                r0.<init>()
                goto L381
            L2c5:
                com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$Results r1 = r0.getResults()
                bi.x r3 = p042bi.x.f36258a
                r6 = 10
                if (r1 == 0) goto L306
                com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactGroup r1 = r1.getFriendsToFollow()
                if (r1 == 0) goto L306
                java.util.List r1 = r1.getFriends()
                if (r1 == 0) goto L306
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.ArrayList r8 = new java.util.ArrayList
                int r9 = p042bi.p.A(r1, r6)
                r8.<init>(r9)
                java.util.Iterator r1 = r1.iterator()
            L2ea:
                boolean r9 = r1.hasNext()
                if (r9 == 0) goto L307
                java.lang.Object r9 = r1.next()
                com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactEntry r9 = (com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.ContactEntry) r9
                java.lang.String r10 = r9.getContactId()
                java.lang.String r9 = r9.getPayload()
                java.util.Map r9 = p224kb.E.f(r10, r9)
                r8.add(r9)
                goto L2ea
            L306:
                r8 = r3
            L307:
                com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$Results r0 = r0.getResults()
                if (r0 == 0) goto L344
                com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactGroup r0 = r0.getContactsToInvite()
                if (r0 == 0) goto L344
                java.util.List r0 = r0.getContacts()
                if (r0 == 0) goto L344
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                java.util.ArrayList r3 = new java.util.ArrayList
                int r1 = p042bi.p.A(r0, r6)
                r3.<init>(r1)
                java.util.Iterator r0 = r0.iterator()
            L328:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L344
                java.lang.Object r1 = r0.next()
                com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse$ContactEntry r1 = (com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.ContactEntry) r1
                java.lang.String r6 = r1.getContactId()
                java.lang.String r1 = r1.getPayload()
                java.util.Map r1 = p224kb.E.f(r6, r1)
                r3.add(r1)
                goto L328
            L344:
                kotlin.Pair r0 = new kotlin.Pair
                java.lang.String r1 = "friends"
                r0.<init>(r1, r8)
                java.util.Map r0 = p042bi.G.o(r0)
                kotlin.Pair r1 = new kotlin.Pair
                java.lang.String r6 = "friendsToFollow"
                r1.<init>(r6, r0)
                kotlin.Pair r0 = new kotlin.Pair
                r0.<init>(r7, r3)
                java.util.Map r0 = p042bi.G.o(r0)
                kotlin.Pair r3 = new kotlin.Pair
                java.lang.String r6 = "contactsToInvite"
                r3.<init>(r6, r0)
                kotlin.Pair[] r0 = new kotlin.Pair[]{r1, r3}
                java.util.Map r0 = p042bi.H.s(r0)
                com.google.gson.Gson r1 = p224kb.E.f62678b
                java.lang.String r0 = r1.toJson(r0)
                java.lang.Class<com.apple.android.music.model.SocialContactsResponse> r3 = com.apple.android.music.model.SocialContactsResponse.class
                java.lang.Object r0 = r1.fromJson(r0, r3)
                java.lang.String r1 = "fromJson(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                com.apple.android.music.model.SocialContactsResponse r0 = (com.apple.android.music.model.SocialContactsResponse) r0
            L381:
                Xa.c r1 = com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.access$getSocialHelper$p(r22)
                r1.getClass()
                if (r2 == 0) goto L39d
                java.util.List r1 = r0.getContactsToFollow()
                r6 = 0
                java.util.ArrayList r1 = Xa.c.d(r4, r2, r1, r6)
                java.util.List r0 = r0.getContactsToInvite()
                r8 = 1
                java.util.ArrayList r0 = Xa.c.d(r4, r2, r0, r8)
                goto L39f
            L39d:
                r0 = 0
                r1 = 0
            L39f:
                com.apple.android.music.model.social.ContactsPageData r2 = new com.apple.android.music.model.social.ContactsPageData
                r2.<init>(r1, r0)
                r0 = r2
                r2 = r22
                r1 = 0
                goto L3b3
            L3a9:
                r22 = r6
                com.apple.android.music.model.social.ContactsPageData r0 = new com.apple.android.music.model.social.ContactsPageData
                r1 = 0
                r0.<init>(r1, r1)
                r2 = r22
            L3b3:
                r2.setContactsPageData(r0)
                java.lang.String r3 = "<this>"
                kotlin.jvm.internal.l.g(r5, r3)
                androidx.lifecycle.MutableLiveData r2 = com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.access$get_contactsList$p(r2)
                com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r4 = com.apple.android.music.common.U0.SUCCESS
                r3.<init>(r4, r0, r1)
                r2.postValue(r3)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$loadProfileShareUrl$1", f = "SocialImportContactsViewModel.kt", l = {80}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialImportContactsViewModel f50359b;

        public h(com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.h> r2) {
                r0 = this;
                r0.f50359b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$h r1 = new com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$h
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r0 = r0.f50359b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$h r0 = (com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.h) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f50358a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L24
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                Xa.q r4 = Xa.q.f26161a
                r3.f50358a = r2
                r1 = 0
                java.io.Serializable r4 = r4.b(r1, r3)
                if (r4 != r0) goto L24
                return r0
            L24:
                com.apple.android.music.mediaapi.models.PersonalSocialProfile r4 = (com.apple.android.music.mediaapi.models.PersonalSocialProfile) r4
                if (r4 == 0) goto L33
                com.apple.android.music.mediaapi.models.internals.Attributes r4 = r4.getAttributes()
                if (r4 == 0) goto L33
                java.lang.String r4 = r4.getUrl()
                goto L34
            L33:
                r4 = 0
            L34:
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r3 = r3.f50359b
                androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.access$get_profileShareUrl$p(r3)
                r3.postValue(r4)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements p308oi.a<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.i f50360a = null;

        static {
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$i r0 = new com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$i
                r0.<init>()
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.i.f50360a = r0
                return
        }

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ java.lang.String invoke() {
                r0 = this;
                java.lang.String r0 = "Error loading profile share url"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialImportContactsViewModel f50361a;

        public j(com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f50361a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$d r3 = com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.d.f50345a
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r2 = r2.f50361a
                C3.C0984b.i(r2, r3)
                androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.access$get_contactsList$p(r2)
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
    public static final class k extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialImportContactsViewModel f50362a;

        public k(com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f50362a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$o r3 = com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.o.f50367a
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r2 = r2.f50362a
                C3.C0984b.i(r2, r3)
                androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.access$get_userProfile$p(r2)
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
    public static final class l extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialImportContactsViewModel f50363a;

        public l(com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f50363a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$c r3 = com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.c.f50344a
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r2 = r2.f50363a
                C3.C0984b.i(r2, r3)
                androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.access$get_contactAction$p(r2)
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
    public static final class m extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialImportContactsViewModel f50364a;

        public m(com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f50364a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$i r1 = com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.i.f50360a
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r0 = r0.f50364a
                C3.C0984b.i(r0, r1)
                androidx.lifecycle.MutableLiveData r0 = com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.access$get_profileShareUrl$p(r0)
                r1 = 0
                r0.postValue(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$unfollowContact$1", f = "SocialImportContactsViewModel.kt", l = {95}, m = "invokeSuspend")
    public static final class n extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50365a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f50366b;

        public n(java.lang.String r1, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.n> r2) {
                r0 = this;
                r0.f50366b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$n r1 = new com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$n
                java.lang.String r0 = r0.f50366b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$n r0 = (com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.n) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f50365a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L29
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r4 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                w9.a r4 = r4.getMediaApi()
                java.lang.String r1 = r3.f50366b
                r3.f50365a = r2
                java.lang.Object r3 = r4.p0(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                Xa.q r3 = Xa.q.f26161a
                r3.getClass()
                Xa.q.f26167g = r2
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o implements p308oi.a<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.o f50367a = null;

        static {
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$o r0 = new com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$o
                r0.<init>()
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.o.f50367a = r0
                return
        }

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ java.lang.String invoke() {
                r0 = this;
                java.lang.String r0 = "Error fetching user profile"
                return r0
        }
    }

    static {
            com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$a r0 = new com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$a
            r0.<init>()
            com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.Companion = r0
            return
    }

    public SocialImportContactsViewModel(android.app.Application r3, androidx.lifecycle.SavedStateHandle r4) {
            r2 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "savedStateHandle"
            kotlin.jvm.internal.l.g(r4, r0)
            r2.<init>(r3)
            r2.savedStateHandle = r4
            bi.y r3 = p042bi.y.f36259a
            r0 = 1
            java.lang.String r1 = "importContacts.statusOverrides"
            androidx.lifecycle.SavedStateHandle$SavingStateLiveData r3 = r4.b(r1, r0, r3)
            r2.statusOverrides = r3
            androidx.lifecycle.MutableLiveData r3 = new androidx.lifecycle.MutableLiveData
            r3.<init>()
            r2._userProfile = r3
            r2.userProfileLiveData = r3
            androidx.lifecycle.MutableLiveData r3 = new androidx.lifecycle.MutableLiveData
            r3.<init>()
            r2._contactsList = r3
            r2.contactsListLiveData = r3
            androidx.lifecycle.MutableLiveData r3 = new androidx.lifecycle.MutableLiveData
            r3.<init>()
            r2._contactAction = r3
            androidx.lifecycle.MutableLiveData r3 = new androidx.lifecycle.MutableLiveData
            r3.<init>()
            r2._profileShareUrl = r3
            r2.profileShareUrlLiveData = r3
            Xa.c r3 = new Xa.c
            r3.<init>()
            r2.socialHelper = r3
            com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$j r3 = new com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$j
            r3.<init>(r2)
            r2.contactsErrorHandler = r3
            com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$k r3 = new com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$k
            r3.<init>(r2)
            r2.userProfileErrorHandler = r3
            com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$l r3 = new com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$l
            r3.<init>(r2)
            r2.contactActionErrorHandler = r3
            com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$m r3 = new com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$m
            r3.<init>(r2)
            r2.shareUrlErrorHandler = r3
            return
    }

    public static final /* synthetic */ Xa.c access$getSocialHelper$p(com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r0) {
            Xa.c r0 = r0.socialHelper
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_contactAction$p(com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r0) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.lang.String>> r0 = r0._contactAction
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_contactsList$p(com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r0) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.model.social.ContactsPageData>> r0 = r0._contactsList
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_profileShareUrl$p(com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r0) {
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0._profileShareUrl
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_userProfile$p(com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r0) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.storeapi.model.UserProfile>> r0 = r0._userProfile
            return r0
    }

    public static /* synthetic */ void fetchUserProfile$default(com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r0, boolean r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.fetchUserProfile(r1)
            return
    }

    public final void cancelContactFollowRequest(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "profileId"
            kotlin.jvm.internal.l.g(r4, r0)
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            Nj.D r3 = r3.contactActionErrorHandler
            ei.e r3 = r1.plus(r3)
            com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$b r1 = new com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$b
            r2 = 0
            r1.<init>(r4, r2)
            r4 = 2
            Nj.C1699g.c(r0, r3, r2, r1, r4)
            return
    }

    public final void fetchUserProfile(boolean r5) {
            r4 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            Nj.D r2 = r4.userProfileErrorHandler
            ei.e r1 = r1.plus(r2)
            com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$e r2 = new com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$e
            r3 = 0
            r2.<init>(r4, r5, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    public final void followContact(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "profileId"
            kotlin.jvm.internal.l.g(r4, r0)
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            Nj.D r3 = r3.contactActionErrorHandler
            ei.e r3 = r1.plus(r3)
            com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$f r1 = new com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$f
            r2 = 0
            r1.<init>(r4, r2)
            r4 = 2
            Nj.C1699g.c(r0, r3, r2, r1, r4)
            return
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<com.apple.android.music.model.social.ContactsPageData>> getContactsListLiveData() {
            r0 = this;
            androidx.lifecycle.H<com.apple.android.music.common.T0<com.apple.android.music.model.social.ContactsPageData>> r0 = r0.contactsListLiveData
            return r0
    }

    public final com.apple.android.music.model.social.ContactsPageData getContactsPageData() {
            r0 = this;
            com.apple.android.music.model.social.ContactsPageData r0 = r0.contactsPageData
            return r0
    }

    public final androidx.lifecycle.H<java.lang.String> getProfileShareUrlLiveData() {
            r0 = this;
            androidx.lifecycle.H<java.lang.String> r0 = r0.profileShareUrlLiveData
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.util.Map<java.lang.String, com.apple.android.music.model.SocialProfileStatus>> getStatusOverrides() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.util.Map<java.lang.String, com.apple.android.music.model.SocialProfileStatus>> r0 = r0.statusOverrides
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<com.apple.android.music.storeapi.model.UserProfile>> getUserProfileLiveData() {
            r0 = this;
            androidx.lifecycle.H<com.apple.android.music.common.T0<com.apple.android.music.storeapi.model.UserProfile>> r0 = r0.userProfileLiveData
            return r0
    }

    public final void loadListOfContacts(boolean r5) {
            r4 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            Nj.D r2 = r4.contactsErrorHandler
            ei.e r1 = r1.plus(r2)
            com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$g r2 = new com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$g
            r3 = 0
            r2.<init>(r4, r5, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    public final void loadProfileShareUrl() {
            r4 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            Nj.D r2 = r4.shareUrlErrorHandler
            ei.e r1 = r1.plus(r2)
            com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$h r2 = new com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$h
            r3 = 0
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    public final void setContactsPageData(com.apple.android.music.model.social.ContactsPageData r1) {
            r0 = this;
            r0.contactsPageData = r1
            return
    }

    public final void unfollowContact(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "profileId"
            kotlin.jvm.internal.l.g(r4, r0)
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            Nj.D r3 = r3.contactActionErrorHandler
            ei.e r3 = r1.plus(r3)
            com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$n r1 = new com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$n
            r2 = 0
            r1.<init>(r4, r2)
            r4 = 2
            Nj.C1699g.c(r0, r3, r2, r1, r4)
            return
    }
}
