package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0006\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0012\u001a\u00020\r2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0015J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001e\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010\u0015J\r\u0010!\u001a\u00020\u0007¢\u0006\u0004\b!\u0010\u0003R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0017\u0010)\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0015R\u0018\u0010,\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010*R$\u0010-\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010*\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001d\u00105\u001a\b\u0012\u0004\u0012\u0002040\u00058\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u00058\u0006¢\u0006\f\n\u0004\b:\u00106\u001a\u0004\b;\u00108R\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020\"0\u00058\u0006¢\u0006\f\n\u0004\b<\u00106\u001a\u0004\b=\u00108R\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020\"0>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b?\u0010AR$\u0010B\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010*\u001a\u0004\bC\u0010\u0015\"\u0004\bD\u00100R$\u0010F\u001a\u0004\u0018\u00010E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006O"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;", "Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;", "<init>", "()V", "T", "Landroidx/lifecycle/H;", "value", "", "post", "(Landroidx/lifecycle/H;Ljava/lang/Object;)V", "Landroid/os/Bundle;", "arguments", "", "", "", "parseArguments", "(Landroid/os/Bundle;)Ljava/util/Map;", "dataInfo", "getUpsellTitle", "(Ljava/util/Map;)Ljava/lang/String;", "getUpsellMessage", "()Ljava/lang/String;", "getUpsellButtonLabel", "getUpsellWarningMessage", "getLoaderDisplayText", "", "getUpsellTopImage", "()I", "socialProfileName", "socialProfileId", "proceedWithSession", "(Ljava/lang/String;Ljava/lang/String;)V", "getUpsellHeader", "checkUsersAge", "", "approveCollabChecked", "Z", "getApproveCollabChecked", "()Z", "setApproveCollabChecked", "(Z)V", "TAG", "Ljava/lang/String;", "getTAG", "collabUrl", "title", "getTitle", "setTitle", "(Ljava/lang/String;)V", "Lcom/apple/android/music/collection/mediaapi/viewmodel/f;", "upsellType", "Lcom/apple/android/music/collection/mediaapi/viewmodel/f;", "Lr9/f;", "joinCollabLiveData", "Landroidx/lifecycle/H;", "getJoinCollabLiveData", "()Landroidx/lifecycle/H;", "Lr9/j;", "startCollabLiveData", "getStartCollabLiveData", "inProgressLiveData", "getInProgressLiveData", "Landroidx/lifecycle/MutableLiveData;", "isUserUnder18", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "playlistId", "getPlaylistId", "setPlaylistId", "", "playlistPID", "Ljava/lang/Long;", "getPlaylistPID", "()Ljava/lang/Long;", "setPlaylistPID", "(Ljava/lang/Long;)V", "Lq9/l;", "collaborationApi", "Lq9/l;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CollabJoinSessionViewModel extends com.apple.android.music.social.lightidentity.JoinSocialSessionModel {
    public static final int $stable = 8;
    private final java.lang.String TAG;
    private boolean approveCollabChecked;
    private java.lang.String collabUrl;
    private final p339q9.l collaborationApi;
    private final androidx.lifecycle.H<java.lang.Boolean> inProgressLiveData;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> isUserUnder18;
    private final androidx.lifecycle.H<p359r9.f> joinCollabLiveData;
    private java.lang.String playlistId;
    private java.lang.Long playlistPID;
    private final androidx.lifecycle.H<p359r9.j> startCollabLiveData;
    private java.lang.String title;
    private com.apple.android.music.collection.mediaapi.viewmodel.f upsellType;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39400a = null;

        static {
                com.apple.android.music.collection.mediaapi.viewmodel.f[] r0 = com.apple.android.music.collection.mediaapi.viewmodel.f.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.collection.mediaapi.viewmodel.f r1 = com.apple.android.music.collection.mediaapi.viewmodel.f.JOIN_UPSELL_OPENINVITATION     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.collection.mediaapi.viewmodel.f r1 = com.apple.android.music.collection.mediaapi.viewmodel.f.JOIN_UPSELL_CLOSEINVITATION     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.collection.mediaapi.viewmodel.f r1 = com.apple.android.music.collection.mediaapi.viewmodel.f.INVITATION_UPSELL     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel.a.f39400a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel$checkUsersAge$1", f = "CollabJoinSessionViewModel.kt", l = {253}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.lifecycle.MutableLiveData f39401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f39402b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel f39403c;

        public b(com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel.b> r2) {
                r0 = this;
                r0.f39403c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel$b r1 = new com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel$b
                com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel r0 = r0.f39403c
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel$b r0 = (com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f39402b
                com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel r2 = r5.f39403c
                r3 = 1
                if (r1 == 0) goto L19
                if (r1 != r3) goto L11
                androidx.lifecycle.MutableLiveData r5 = r5.f39401a
                p020ai.r.b(r6)     // Catch: java.lang.Exception -> L3f
                goto L31
            L11:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L19:
                p020ai.r.b(r6)
                androidx.lifecycle.MutableLiveData r6 = r2.isUserUnder18()     // Catch: java.lang.Exception -> L3f
                D1.v.e()     // Catch: java.lang.Exception -> L3f
                r5.f39401a = r6     // Catch: java.lang.Exception -> L3f
                r5.f39402b = r3     // Catch: java.lang.Exception -> L3f
                java.lang.Object r5 = Nb.b.a(r5)     // Catch: java.lang.Exception -> L3f
                if (r5 != r0) goto L2e
                return r0
            L2e:
                r4 = r6
                r6 = r5
                r5 = r4
            L31:
                com.apple.android.music.storeapi.model.responses.subscription.AccountDataResponse r6 = (com.apple.android.music.storeapi.model.responses.subscription.AccountDataResponse) r6     // Catch: java.lang.Exception -> L3f
                boolean r6 = r6.isU18OrCountrysEquivalent()     // Catch: java.lang.Exception -> L3f
                java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch: java.lang.Exception -> L3f
                com.apple.android.music.utils.ExtensionsKt.x(r5, r6)     // Catch: java.lang.Exception -> L3f
                goto L4b
            L3f:
                r2.getTAG()
                androidx.lifecycle.MutableLiveData r5 = r2.isUserUnder18()
                java.lang.Boolean r6 = java.lang.Boolean.TRUE
                com.apple.android.music.utils.ExtensionsKt.x(r5, r6)
            L4b:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel$proceedWithSession$1", f = "CollabJoinSessionViewModel.kt", l = {213, 222}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel f39405b;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f39406a = null;

            static {
                    com.apple.android.music.collection.mediaapi.viewmodel.f[] r0 = com.apple.android.music.collection.mediaapi.viewmodel.f.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.apple.android.music.collection.mediaapi.viewmodel.f r1 = com.apple.android.music.collection.mediaapi.viewmodel.f.INVITATION_UPSELL     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    com.apple.android.music.collection.mediaapi.viewmodel.f r1 = com.apple.android.music.collection.mediaapi.viewmodel.f.JOIN_UPSELL_CLOSEINVITATION     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    com.apple.android.music.collection.mediaapi.viewmodel.f r1 = com.apple.android.music.collection.mediaapi.viewmodel.f.JOIN_UPSELL_OPENINVITATION     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel.c.a.f39406a = r0
                    return
            }
        }

        public c(com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel.c> r2) {
                r0 = this;
                r0.f39405b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel$c r1 = new com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel$c
                com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel r0 = r0.f39405b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel$c r0 = (com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f39404a
                com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel r2 = r7.f39405b
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L20
                if (r1 == r4) goto L1b
                if (r1 != r3) goto L13
                p020ai.r.b(r8)
                goto L92
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1b:
                p020ai.r.b(r8)
                goto Lf8
            L20:
                p020ai.r.b(r8)
                androidx.lifecycle.H r8 = r2.getInProgressLiveData()
                java.lang.Boolean r1 = java.lang.Boolean.TRUE
                com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel.access$post(r2, r8, r1)
                com.apple.android.music.collection.mediaapi.viewmodel.f r8 = com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel.access$getUpsellType$p(r2)
                if (r8 != 0) goto L34
                r8 = -1
                goto L3c
            L34:
                int[] r1 = com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel.c.a.f39406a
                int r8 = r8.ordinal()
                r8 = r1[r8]
            L3c:
                if (r8 == r4) goto Lcc
                if (r8 == r3) goto L62
                r1 = 3
                if (r8 == r1) goto L62
                java.lang.String r7 = r2.getTAG()
                com.apple.android.music.collection.mediaapi.viewmodel.f r8 = com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel.access$getUpsellType$p(r2)
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "proceedWithSession: unhandled upsellType "
                r0.<init>(r1)
                r0.append(r8)
                java.lang.String r8 = r0.toString()
                int r7 = android.util.Log.e(r7, r8)
                Nj.K.c(r7)
                goto L109
            L62:
                r2.getTAG()
                r2.getPlaylistId()
                com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel.access$getCollabUrl$p(r2)
                java.lang.String r8 = r2.getPlaylistId()
                if (r8 == 0) goto La2
                java.lang.String r8 = com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel.access$getCollabUrl$p(r2)
                if (r8 == 0) goto La2
                q9.l r8 = com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel.access$getCollaborationApi$p(r2)
                java.lang.String r1 = r2.getPlaylistId()
                kotlin.jvm.internal.l.d(r1)
                java.lang.String r4 = com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel.access$getCollabUrl$p(r2)
                kotlin.jvm.internal.l.d(r4)
                r7.f39404a = r3
                java.lang.Object r8 = r8.g(r1, r4, r7)
                if (r8 != r0) goto L92
                goto Lf7
            L92:
                r9.f r8 = (p359r9.f) r8
                r2.getTAG()
                java.util.Objects.toString(r8)
                androidx.lifecycle.H r7 = r2.getJoinCollabLiveData()
                com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel.access$post(r2, r7, r8)
                goto L109
            La2:
                java.lang.String r7 = r2.getTAG()
                java.lang.String r8 = r2.getPlaylistId()
                java.lang.String r0 = com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel.access$getCollabUrl$p(r2)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "proceedWithSession: unable to proceed with join! playlistId = "
                r1.<init>(r2)
                r1.append(r8)
                java.lang.String r8 = ", collabUrl = "
                r1.append(r8)
                r1.append(r0)
                java.lang.String r8 = r1.toString()
                int r7 = android.util.Log.e(r7, r8)
                Nj.K.c(r7)
                goto L109
            Lcc:
                r2.getTAG()
                r2.getPlaylistPID()
                r2.getApproveCollabChecked()
                java.lang.Long r8 = r2.getPlaylistPID()
                if (r8 == 0) goto L109
                q9.l r8 = com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel.access$getCollaborationApi$p(r2)
                java.lang.Long r1 = r2.getPlaylistPID()
                kotlin.jvm.internal.l.d(r1)
                long r5 = r1.longValue()
                boolean r1 = r2.getApproveCollabChecked()
                r1 = r1 ^ r4
                r7.f39404a = r4
                java.lang.Object r8 = r8.k(r5, r1, r7)
                if (r8 != r0) goto Lf8
            Lf7:
                return r0
            Lf8:
                r9.j r8 = (p359r9.j) r8
                r2.getTAG()
                java.lang.String r7 = r8.f74890b
                r8.toString()
                androidx.lifecycle.H r7 = r2.getStartCollabLiveData()
                com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel.access$post(r2, r7, r8)
            L109:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    public CollabJoinSessionViewModel() {
            r2 = this;
            r2.<init>()
            java.lang.String r0 = "CollabJoinSessionViewModel"
            r2.TAG = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r2.joinCollabLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r2.startCollabLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r2.inProgressLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.<init>(r1)
            r2.isUserUnder18 = r0
            q9.l r0 = new q9.l
            r0.<init>()
            r2.collaborationApi = r0
            return
    }

    public static final /* synthetic */ java.lang.String access$getCollabUrl$p(com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel r0) {
            java.lang.String r0 = r0.collabUrl
            return r0
    }

    public static final /* synthetic */ p339q9.l access$getCollaborationApi$p(com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel r0) {
            q9.l r0 = r0.collaborationApi
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.f access$getUpsellType$p(com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel r0) {
            com.apple.android.music.collection.mediaapi.viewmodel.f r0 = r0.upsellType
            return r0
    }

    public static final /* synthetic */ void access$post(com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel r0, androidx.lifecycle.H r1, java.lang.Object r2) {
            r0.post(r1, r2)
            return
    }

    private final <T> void post(androidx.lifecycle.H<T> r1, T r2) {
            r0 = this;
            boolean r0 = r1 instanceof androidx.lifecycle.MutableLiveData
            if (r0 == 0) goto La
            androidx.lifecycle.MutableLiveData r1 = (androidx.lifecycle.MutableLiveData) r1
            r1.postValue(r2)
            return
        La:
            java.util.Objects.toString(r2)
            return
    }

    public final void checkUsersAge() {
            r3 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel$b r1 = new com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel$b
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final boolean getApproveCollabChecked() {
            r0 = this;
            boolean r0 = r0.approveCollabChecked
            return r0
    }

    public final androidx.lifecycle.H<java.lang.Boolean> getInProgressLiveData() {
            r0 = this;
            androidx.lifecycle.H<java.lang.Boolean> r0 = r0.inProgressLiveData
            return r0
    }

    public final androidx.lifecycle.H<p359r9.f> getJoinCollabLiveData() {
            r0 = this;
            androidx.lifecycle.H<r9.f> r0 = r0.joinCollabLiveData
            return r0
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.lang.String getLoaderDisplayText() {
            r2 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.collection.mediaapi.viewmodel.f r2 = r2.upsellType
            if (r2 != 0) goto Lc
            r2 = -1
            goto L14
        Lc:
            int[] r1 = com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel.a.f39400a
            int r2 = r2.ordinal()
            r2 = r1[r2]
        L14:
            r1 = 1
            if (r2 == r1) goto L1d
            r1 = 2
            if (r2 == r1) goto L1d
            java.lang.String r2 = ""
            return r2
        L1d:
            r2 = 2132017995(0x7f14034b, float:1.9674284E38)
            java.lang.String r2 = r0.getString(r2)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
    }

    public final java.lang.String getPlaylistId() {
            r0 = this;
            java.lang.String r0 = r0.playlistId
            return r0
    }

    public final java.lang.Long getPlaylistPID() {
            r0 = this;
            java.lang.Long r0 = r0.playlistPID
            return r0
    }

    public final androidx.lifecycle.H<p359r9.j> getStartCollabLiveData() {
            r0 = this;
            androidx.lifecycle.H<r9.j> r0 = r0.startCollabLiveData
            return r0
    }

    public final java.lang.String getTAG() {
            r0 = this;
            java.lang.String r0 = r0.TAG
            return r0
    }

    public final java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.lang.String getUpsellButtonLabel() {
            r4 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.collection.mediaapi.viewmodel.f r1 = r4.upsellType
            if (r1 != 0) goto Lc
            r1 = -1
            goto L14
        Lc:
            int[] r2 = com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel.a.f39400a
            int r1 = r1.ordinal()
            r1 = r2[r1]
        L14:
            r2 = 1
            java.lang.String r3 = "getString(...)"
            if (r1 == r2) goto L49
            r2 = 2
            if (r1 == r2) goto L2d
            r4 = 3
            if (r1 == r4) goto L22
            java.lang.String r4 = " "
            return r4
        L22:
            r4 = 2132017961(0x7f140329, float:1.9674215E38)
            java.lang.String r4 = r0.getString(r4)
            kotlin.jvm.internal.l.f(r4, r3)
            return r4
        L2d:
            boolean r4 = r4.hasProfile()
            if (r4 == 0) goto L3e
            r4 = 2132017936(0x7f140310, float:1.9674164E38)
            java.lang.String r4 = r0.getString(r4)
            kotlin.jvm.internal.l.f(r4, r3)
            return r4
        L3e:
            r4 = 2132017972(0x7f140334, float:1.9674237E38)
            java.lang.String r4 = r0.getString(r4)
            kotlin.jvm.internal.l.f(r4, r3)
            return r4
        L49:
            r4 = 2132017966(0x7f14032e, float:1.9674225E38)
            java.lang.String r4 = r0.getString(r4)
            kotlin.jvm.internal.l.f(r4, r3)
            return r4
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.lang.String getUpsellHeader() {
            r1 = this;
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            r1 = 2132017976(0x7f140338, float:1.9674246E38)
            java.lang.String r0 = "getString(...)"
            java.lang.String r1 = J3.r.e(r1, r0)
            return r1
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.lang.String getUpsellMessage() {
            r8 = this;
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r0 = r0.i()
            lb.b r1 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r1 = r1.a()
            long r1 = r1.dsid()
            com.apple.android.music.storeapi.model.UserProfile r0 = r0.userProfile(r1)
            boolean r1 = r8.hasProfile()
            r2 = 1
            if (r1 == 0) goto L2b
            java.util.concurrent.atomic.AtomicBoolean r1 = r8.getHasAcceptedTerms()
            boolean r1 = r1.get()
            if (r1 == 0) goto L2b
            r1 = r2
            goto L2c
        L2b:
            r1 = 0
        L2c:
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.collection.mediaapi.viewmodel.f r4 = r8.upsellType
            if (r4 != 0) goto L38
            r4 = -1
            goto L40
        L38:
            int[] r5 = com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel.a.f39400a
            int r4 = r4.ordinal()
            r4 = r5[r4]
        L40:
            java.lang.String r5 = " (@%s)"
            java.lang.String r6 = ""
            if (r4 == r2) goto Lac
            r7 = 2
            if (r4 == r7) goto L6d
            r0 = 3
            if (r4 == r0) goto L4f
            java.lang.String r8 = " "
            return r8
        L4f:
            com.apple.android.music.collection.mediaapi.viewmodel.f r8 = r8.upsellType
            com.apple.android.music.collection.mediaapi.viewmodel.f r0 = com.apple.android.music.collection.mediaapi.viewmodel.f.INVITATION_UPSELL
            if (r8 != r0) goto L62
            if (r1 == 0) goto L62
            r8 = 2132017963(0x7f14032b, float:1.967422E38)
            java.lang.String r8 = r3.getString(r8)
            kotlin.jvm.internal.l.d(r8)
            return r8
        L62:
            r8 = 2132017965(0x7f14032d, float:1.9674223E38)
            java.lang.String r8 = r3.getString(r8)
            kotlin.jvm.internal.l.d(r8)
            return r8
        L6d:
            if (r1 == 0) goto La1
            if (r0 == 0) goto La1
            java.lang.String r8 = r0.getName()
            java.lang.String r1 = r0.getHandle()
            if (r1 == 0) goto L92
            int r1 = r1.length()
            if (r1 != 0) goto L82
            goto L92
        L82:
            java.lang.String r0 = r0.getHandle()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r2)
            java.lang.String r6 = java.lang.String.format(r5, r0)
        L92:
            java.lang.Object[] r8 = new java.lang.Object[]{r8, r6}
            r0 = 2132017937(0x7f140311, float:1.9674167E38)
            java.lang.String r8 = r3.getString(r0, r8)
            kotlin.jvm.internal.l.d(r8)
            return r8
        La1:
            r8 = 2132017973(0x7f140335, float:1.967424E38)
            java.lang.String r8 = r3.getString(r8)
            kotlin.jvm.internal.l.d(r8)
            return r8
        Lac:
            if (r1 == 0) goto Le0
            if (r0 == 0) goto Le0
            java.lang.String r8 = r0.getName()
            java.lang.String r1 = r0.getHandle()
            if (r1 == 0) goto Ld1
            int r1 = r1.length()
            if (r1 != 0) goto Lc1
            goto Ld1
        Lc1:
            java.lang.String r0 = r0.getHandle()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r2)
            java.lang.String r6 = java.lang.String.format(r5, r0)
        Ld1:
            java.lang.Object[] r8 = new java.lang.Object[]{r8, r6}
            r0 = 2132017967(0x7f14032f, float:1.9674227E38)
            java.lang.String r8 = r3.getString(r0, r8)
            kotlin.jvm.internal.l.d(r8)
            return r8
        Le0:
            r8 = 2132017977(0x7f140339, float:1.9674248E38)
            java.lang.String r8 = r3.getString(r8)
            kotlin.jvm.internal.l.d(r8)
            return r8
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.lang.String getUpsellTitle(java.util.Map<java.lang.String, ? extends java.lang.Object> r3) {
            r2 = this;
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.collection.mediaapi.viewmodel.f r0 = r2.upsellType
            if (r0 != 0) goto Lc
            r0 = -1
            goto L14
        Lc:
            int[] r1 = com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel.a.f39400a
            int r0 = r0.ordinal()
            r0 = r1[r0]
        L14:
            r1 = 1
            if (r0 == r1) goto L49
            r1 = 2
            if (r0 == r1) goto L2d
            r2 = 3
            if (r0 == r2) goto L20
            java.lang.String r2 = " "
            return r2
        L20:
            r2 = 2132017964(0x7f14032c, float:1.9674221E38)
            java.lang.String r2 = r3.getString(r2)
            java.lang.String r3 = "getString(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            return r2
        L2d:
            boolean r2 = r2.hasProfile()
            if (r2 == 0) goto L3e
            r2 = 2132017938(0x7f140312, float:1.9674169E38)
            java.lang.String r2 = r3.getString(r2)
            kotlin.jvm.internal.l.d(r2)
            return r2
        L3e:
            r2 = 2132017974(0x7f140336, float:1.9674242E38)
            java.lang.String r2 = r3.getString(r2)
            kotlin.jvm.internal.l.d(r2)
            return r2
        L49:
            boolean r2 = r2.hasProfile()
            if (r2 == 0) goto L5a
            r2 = 2132017968(0x7f140330, float:1.967423E38)
            java.lang.String r2 = r3.getString(r2)
            kotlin.jvm.internal.l.d(r2)
            return r2
        L5a:
            r2 = 2132017979(0x7f14033b, float:1.9674252E38)
            java.lang.String r2 = r3.getString(r2)
            kotlin.jvm.internal.l.d(r2)
            return r2
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public int getUpsellTopImage() {
            r0 = this;
            r0 = 2131232683(0x7f0807ab, float:1.8081482E38)
            return r0
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.lang.String getUpsellWarningMessage() {
            r3 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.collection.mediaapi.viewmodel.f r1 = r3.upsellType
            if (r1 != 0) goto Lc
            r1 = -1
            goto L14
        Lc:
            int[] r2 = com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel.a.f39400a
            int r1 = r1.ordinal()
            r1 = r2[r1]
        L14:
            r2 = 1
            if (r1 == r2) goto L32
            r2 = 2
            if (r1 == r2) goto L32
            r2 = 3
            if (r1 == r2) goto L1e
            goto L42
        L1e:
            boolean r3 = r3.approveCollabChecked
            if (r3 == 0) goto L2a
            r3 = 2132017637(0x7f1401e5, float:1.9673558E38)
            java.lang.String r3 = r0.getString(r3)
            return r3
        L2a:
            r3 = 2132017638(0x7f1401e6, float:1.967356E38)
            java.lang.String r3 = r0.getString(r3)
            return r3
        L32:
            boolean r1 = r3.hasProfile()
            if (r1 == 0) goto L44
            java.util.concurrent.atomic.AtomicBoolean r3 = r3.getHasAcceptedTerms()
            boolean r3 = r3.get()
            if (r3 == 0) goto L44
        L42:
            r3 = 0
            return r3
        L44:
            r3 = 2132017978(0x7f14033a, float:1.967425E38)
            java.lang.String r3 = r0.getString(r3)
            return r3
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> isUserUnder18() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.isUserUnder18
            return r0
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.util.Map<java.lang.String, java.lang.Object> parseArguments(android.os.Bundle r4) {
            r3 = this;
            java.lang.String r0 = com.apple.android.music.utils.C4153i.j()
            r3.setUserName(r0)
            r0 = 0
            if (r4 == 0) goto L11
            java.lang.String r1 = "collab_url"
            java.lang.String r1 = r4.getString(r1)
            goto L12
        L11:
            r1 = r0
        L12:
            r3.collabUrl = r1
            if (r4 == 0) goto L1d
            java.lang.String r1 = "titleOfPage"
            java.lang.String r1 = r4.getString(r1)
            goto L1e
        L1d:
            r1 = r0
        L1e:
            r3.title = r1
            java.lang.String r1 = "collab_upsell_type"
            if (r4 == 0) goto L29
            java.lang.String r2 = r4.getString(r1)
            goto L2a
        L29:
            r2 = r0
        L2a:
            if (r2 == 0) goto L39
            java.lang.String r1 = r4.getString(r1)
            kotlin.jvm.internal.l.d(r1)
            com.apple.android.music.collection.mediaapi.viewmodel.f r1 = com.apple.android.music.collection.mediaapi.viewmodel.f.valueOf(r1)
            r3.upsellType = r1
        L39:
            if (r4 == 0) goto L42
            java.lang.String r1 = "adamId"
            java.lang.String r1 = r4.getString(r1)
            goto L43
        L42:
            r1 = r0
        L43:
            r3.playlistId = r1
            if (r4 == 0) goto L52
            java.lang.String r1 = "medialibrary_pid"
            long r1 = r4.getLong(r1)
            java.lang.Long r4 = java.lang.Long.valueOf(r1)
            goto L53
        L52:
            r4 = r0
        L53:
            r3.playlistPID = r4
            return r0
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public void proceedWithSession(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.f r2 = r1.upsellType
            java.util.Objects.toString(r2)
            u3.a r2 = androidx.lifecycle.c0.a(r1)
            com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel$c r3 = new com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel$c
            r0 = 0
            r3.<init>(r1, r0)
            r1 = 3
            Nj.C1699g.c(r2, r0, r0, r3, r1)
            return
    }

    public final void setApproveCollabChecked(boolean r1) {
            r0 = this;
            r0.approveCollabChecked = r1
            return
    }

    public final void setPlaylistId(java.lang.String r1) {
            r0 = this;
            r0.playlistId = r1
            return
    }

    public final void setPlaylistPID(java.lang.Long r1) {
            r0 = this;
            r0.playlistPID = r1
            return
    }

    public final void setTitle(java.lang.String r1) {
            r0 = this;
            r0.title = r1
            return
    }
}
