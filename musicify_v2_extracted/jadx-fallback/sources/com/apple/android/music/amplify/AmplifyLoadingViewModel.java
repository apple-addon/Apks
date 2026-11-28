package com.apple.android.music.amplify;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 F2\u00020\u0001:\u0001GB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u0011\u0010\nJ\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\nR\u001c\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010#\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010(\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010 \"\u0004\b*\u0010\"R\"\u0010+\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010\u001e\u001a\u0004\b,\u0010 \"\u0004\b-\u0010\"R\u0018\u0010.\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001c\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0016R\u001c\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0016R\u001c\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0016R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010\u0016R#\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0014078FX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\b8\u00109*\u0004\b:\u0010;R\u0019\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u000100078F¢\u0006\u0006\u001a\u0004\b=\u00109R\u0019\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u000102078F¢\u0006\u0006\u001a\u0004\b?\u00109R\u0019\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u000104078F¢\u0006\u0006\u001a\u0004\bA\u00109R!\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001c078FX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\bC\u00109*\u0004\bD\u0010;¨\u0006H"}, d2 = {"Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "code", "", "redeemCode", "(Ljava/lang/String;)V", "getRedeemCodeDetails", "postRedeemCodeDetails", "()V", "resumeRedeemFlow", "redeemCodeSrv", "body", "redeemCodeWithBody", "redeemCodeSrv_New", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse;", "responseMutableLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "MZFreeProductCodeAlreadyClaimed", "I", "MZFreeProductCodeMaximumReached", "MZFreeProductCodeNoSuchExplanation", "", "dismissOnError", "Z", "getDismissOnError", "()Z", "setDismissOnError", "(Z)V", "retryRedeem", "getRetryRedeem", "()I", "setRetryRedeem", "(I)V", "flowInterrupted", "getFlowInterrupted", "setFlowInterrupted", "hasNavigatedToGoslo", "getHasNavigatedToGoslo", "setHasNavigatedToGoslo", "codeToUse", "Ljava/lang/String;", "Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;", "_codeDetailsResponseLiveData", "Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;", "_redeemCodeSrvResponseLiveData", "", "_redeemCodeSrvErrorResponseLiveData", "loadingMutableLiveData", "Landroidx/lifecycle/H;", "getResponseLiveData", "()Landroidx/lifecycle/H;", "getResponseLiveData$delegate", "(Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;)Ljava/lang/Object;", "responseLiveData", "getCodeDetailsResponseLiveData", "codeDetailsResponseLiveData", "getRedeemCodeSrvResponseLiveData", "redeemCodeSrvResponseLiveData", "getRedeemCodeSrvErrorResponseLiveData", "redeemCodeSrvErrorResponseLiveData", "getLoadingLiveData", "getLoadingLiveData$delegate", "loadingLiveData", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AmplifyLoadingViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.amplify.AmplifyLoadingViewModel.a Companion = null;
    private static final java.lang.String TAG = "AmplifyLoadingViewModel";
    private final int MZFreeProductCodeAlreadyClaimed;
    private final int MZFreeProductCodeMaximumReached;
    private final int MZFreeProductCodeNoSuchExplanation;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.RedeemCodeDetailsResponse> _codeDetailsResponseLiveData;
    private final androidx.lifecycle.MutableLiveData<java.lang.Throwable> _redeemCodeSrvErrorResponseLiveData;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse> _redeemCodeSrvResponseLiveData;
    private java.lang.String codeToUse;
    private boolean dismissOnError;
    private boolean flowInterrupted;
    private boolean hasNavigatedToGoslo;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> loadingMutableLiveData;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.IAPRedeemCodeResponse> responseMutableLiveData;
    private int retryRedeem;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.amplify.AmplifyLoadingViewModel$getRedeemCodeDetails$1", f = "AmplifyLoadingViewModel.kt", l = {112}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f38299b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.amplify.AmplifyLoadingViewModel f38300c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.amplify.AmplifyLoadingViewModel$getRedeemCodeDetails$1$1$1$1", f = "AmplifyLoadingViewModel.kt", l = {122}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f38301a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ java.lang.String f38302b;

            public a(java.lang.String r1, kotlin.coroutines.Continuation<? super com.apple.android.music.amplify.AmplifyLoadingViewModel.b.a> r2) {
                    r0 = this;
                    r0.f38302b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.amplify.AmplifyLoadingViewModel$b$a r1 = new com.apple.android.music.amplify.AmplifyLoadingViewModel$b$a
                    java.lang.String r0 = r0.f38302b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.amplify.AmplifyLoadingViewModel$b$a r0 = (com.apple.android.music.amplify.AmplifyLoadingViewModel.b.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f38301a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    goto L28
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    Qb.a r4 = Qb.a.f15781a
                    r3.f38301a = r2
                    java.lang.String r1 = r3.f38302b
                    r4.getClass()
                    java.lang.Object r3 = Qb.a.l(r1, r3)
                    if (r3 != r0) goto L28
                    return r0
                L28:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.amplify.AmplifyLoadingViewModel$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0461b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f38303a = null;

            static {
                    com.apple.android.music.commerce.model.RedeemActionType[] r0 = com.apple.android.music.commerce.model.RedeemActionType.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.apple.android.music.commerce.model.RedeemActionType r1 = com.apple.android.music.commerce.model.RedeemActionType.BUY_PRODUCT     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    com.apple.android.music.commerce.model.RedeemActionType r1 = com.apple.android.music.commerce.model.RedeemActionType.REDEEM_CODE_SRV     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    com.apple.android.music.amplify.AmplifyLoadingViewModel.b.C0461b.f38303a = r0
                    return
            }
        }

        public b(java.lang.String r1, com.apple.android.music.amplify.AmplifyLoadingViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.amplify.AmplifyLoadingViewModel.b> r3) {
                r0 = this;
                r0.f38299b = r1
                r0.f38300c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.amplify.AmplifyLoadingViewModel$b r2 = new com.apple.android.music.amplify.AmplifyLoadingViewModel$b
                java.lang.String r0 = r1.f38299b
                com.apple.android.music.amplify.AmplifyLoadingViewModel r1 = r1.f38300c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.amplify.AmplifyLoadingViewModel$b r0 = (com.apple.android.music.amplify.AmplifyLoadingViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f38298a
                r2 = 0
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r11)
                r7 = r10
                goto L59
            Lf:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L17:
                p020ai.r.b(r11)
                com.apple.android.music.AppleMusicApplication r11 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r11 = com.apple.android.music.AppleMusicApplication.a.a()
                android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
                boolean r1 = com.apple.android.music.utils.C4153i.v(r1)
                J7.b.f9237c = r1
                java.lang.Class<J7.b> r1 = J7.b.class
                kotlin.jvm.internal.H r4 = kotlin.jvm.internal.G.f62970a
                vi.d r1 = r4.b(r1)
                monitor-enter(r1)
                J7.b r4 = J7.b.f9238d     // Catch: java.lang.Throwable -> L3f
                if (r4 != 0) goto L43
                J7.b r4 = new J7.b     // Catch: java.lang.Throwable -> L3f
                r4.<init>(r11)     // Catch: java.lang.Throwable -> L3f
                J7.b.f9238d = r4     // Catch: java.lang.Throwable -> L3f
                goto L43
            L3f:
                r0 = move-exception
                r10 = r0
                goto Lcf
            L43:
                kotlin.Unit r11 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L3f
                monitor-exit(r1)
                J7.b r4 = J7.b.f9238d
                if (r4 == 0) goto Lc9
                java.lang.String r5 = r10.f38299b
                r10.f38298a = r3
                r8 = 2
                r9 = 0
                r6 = 0
                r7 = r10
                java.lang.Object r11 = com.apple.android.music.commerce.billing.network.CommerceApi.DefaultImpls.getRedeemCodeDetails$default(r4, r5, r6, r7, r8, r9)
                if (r11 != r0) goto L59
                return r0
            L59:
                com.apple.android.music.commerce.model.RedeemCodeDetailsResponse r11 = (com.apple.android.music.commerce.model.RedeemCodeDetailsResponse) r11
                if (r11 == 0) goto Lad
                com.apple.android.music.amplify.AmplifyLoadingViewModel r10 = r7.f38300c
                java.lang.String r0 = r7.f38299b
                com.apple.android.music.amplify.AmplifyLoadingViewModel.access$getTAG$cp()
                com.apple.android.music.commerce.model.RedeemActionType r1 = r11.getRedeemActionType()
                int[] r4 = com.apple.android.music.amplify.AmplifyLoadingViewModel.b.C0461b.f38303a
                int r1 = r1.ordinal()
                r1 = r4[r1]
                if (r1 == r3) goto L94
                r3 = 2
                if (r1 != r3) goto L8e
                com.apple.android.music.amplify.AmplifyLoadingViewModel.access$getTAG$cp()
                r11.getBuyParams()
                java.lang.String r1 = r11.getCode()
                if (r1 != 0) goto L82
                goto L83
            L82:
                r0 = r1
            L83:
                com.apple.android.music.amplify.AmplifyLoadingViewModel.access$setCodeToUse$p(r10, r0)
                java.lang.String r0 = com.apple.android.music.amplify.AmplifyLoadingViewModel.access$getCodeToUse$p(r10)
                com.apple.android.music.amplify.AmplifyLoadingViewModel.access$redeemCodeSrv(r10, r0)
                goto Lad
            L8e:
                ai.n r10 = new ai.n
                r10.<init>()
                throw r10
            L94:
                com.apple.android.music.amplify.AmplifyLoadingViewModel.access$getTAG$cp()
                r11.getBuyParams()
                java.lang.String r0 = r11.getBuyParams()
                if (r0 == 0) goto Lad
                u3.a r10 = androidx.lifecycle.c0.a(r10)
                com.apple.android.music.amplify.AmplifyLoadingViewModel$b$a r1 = new com.apple.android.music.amplify.AmplifyLoadingViewModel$b$a
                r1.<init>(r0, r2)
                r0 = 3
                Nj.C1699g.c(r10, r2, r2, r1, r0)
            Lad:
                com.apple.android.music.amplify.AmplifyLoadingViewModel.access$getTAG$cp()
                if (r11 == 0) goto Lb5
                r11.getBuyParams()
            Lb5:
                if (r11 == 0) goto Lbb
                com.apple.android.music.commerce.model.RedeemActionType r2 = r11.getRedeemActionType()
            Lbb:
                if (r11 == 0) goto Lc0
                r11.getHasError()
            Lc0:
                java.util.Objects.toString(r11)
                java.util.Objects.toString(r2)
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
            Lc9:
                java.lang.String r10 = "INSTANCE"
                kotlin.jvm.internal.l.m(r10)
                throw r2
            Lcf:
                monitor-exit(r1)
                throw r10
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.amplify.AmplifyLoadingViewModel$postRedeemCodeDetails$1$1", f = "AmplifyLoadingViewModel.kt", l = {147}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f38305b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.amplify.AmplifyLoadingViewModel f38306c;

        public c(java.lang.String r1, com.apple.android.music.amplify.AmplifyLoadingViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.amplify.AmplifyLoadingViewModel.c> r3) {
                r0 = this;
                r0.f38305b = r1
                r0.f38306c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.amplify.AmplifyLoadingViewModel$c r2 = new com.apple.android.music.amplify.AmplifyLoadingViewModel$c
                java.lang.String r0 = r1.f38305b
                com.apple.android.music.amplify.AmplifyLoadingViewModel r1 = r1.f38306c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.amplify.AmplifyLoadingViewModel$c r0 = (com.apple.android.music.amplify.AmplifyLoadingViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f38304a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L52
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r5 = com.apple.android.music.AppleMusicApplication.a.a()
                android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
                boolean r1 = com.apple.android.music.utils.C4153i.v(r1)
                J7.b.f9237c = r1
                java.lang.Class<J7.b> r1 = J7.b.class
                kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
                vi.d r1 = r3.b(r1)
                monitor-enter(r1)
                J7.b r3 = J7.b.f9238d     // Catch: java.lang.Throwable -> L3d
                if (r3 != 0) goto L3f
                J7.b r3 = new J7.b     // Catch: java.lang.Throwable -> L3d
                r3.<init>(r5)     // Catch: java.lang.Throwable -> L3d
                J7.b.f9238d = r3     // Catch: java.lang.Throwable -> L3d
                goto L3f
            L3d:
                r4 = move-exception
                goto L67
            L3f:
                kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L3d
                monitor-exit(r1)
                J7.b r5 = J7.b.f9238d
                if (r5 == 0) goto L60
                java.lang.String r1 = r4.f38305b
                r4.f38304a = r2
                r2 = 0
                java.lang.Object r5 = r5.getRedeemCodeDetails(r1, r2, r4)
                if (r5 != r0) goto L52
                return r0
            L52:
                com.apple.android.music.commerce.model.RedeemCodeDetailsResponse r5 = (com.apple.android.music.commerce.model.RedeemCodeDetailsResponse) r5
                com.apple.android.music.amplify.AmplifyLoadingViewModel r4 = r4.f38306c
                androidx.lifecycle.MutableLiveData r4 = com.apple.android.music.amplify.AmplifyLoadingViewModel.access$get_codeDetailsResponseLiveData$p(r4)
                r4.postValue(r5)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            L60:
                java.lang.String r4 = "INSTANCE"
                kotlin.jvm.internal.l.m(r4)
                r4 = 0
                throw r4
            L67:
                monitor-exit(r1)
                throw r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.amplify.AmplifyLoadingViewModel$redeemCode$1", f = "AmplifyLoadingViewModel.kt", l = {87}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38307a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f38308b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.amplify.AmplifyLoadingViewModel f38309c;

        public d(java.lang.String r1, com.apple.android.music.amplify.AmplifyLoadingViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.amplify.AmplifyLoadingViewModel.d> r3) {
                r0 = this;
                r0.f38308b = r1
                r0.f38309c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.amplify.AmplifyLoadingViewModel$d r2 = new com.apple.android.music.amplify.AmplifyLoadingViewModel$d
                java.lang.String r0 = r1.f38308b
                com.apple.android.music.amplify.AmplifyLoadingViewModel r1 = r1.f38309c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.amplify.AmplifyLoadingViewModel$d r0 = (com.apple.android.music.amplify.AmplifyLoadingViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f38307a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L51
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r5 = com.apple.android.music.AppleMusicApplication.a.a()
                android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
                boolean r1 = com.apple.android.music.utils.C4153i.v(r1)
                J7.b.f9237c = r1
                java.lang.Class<J7.b> r1 = J7.b.class
                kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
                vi.d r1 = r3.b(r1)
                monitor-enter(r1)
                J7.b r3 = J7.b.f9238d     // Catch: java.lang.Throwable -> L3d
                if (r3 != 0) goto L3f
                J7.b r3 = new J7.b     // Catch: java.lang.Throwable -> L3d
                r3.<init>(r5)     // Catch: java.lang.Throwable -> L3d
                J7.b.f9238d = r3     // Catch: java.lang.Throwable -> L3d
                goto L3f
            L3d:
                r4 = move-exception
                goto L88
            L3f:
                kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L3d
                monitor-exit(r1)
                J7.b r5 = J7.b.f9238d
                if (r5 == 0) goto L81
                java.lang.String r1 = r4.f38308b
                r4.f38307a = r2
                java.lang.Object r5 = r5.redeemOffer(r1, r4)
                if (r5 != r0) goto L51
                return r0
            L51:
                com.apple.android.music.commerce.model.IAPRedeemCodeResponse r5 = (com.apple.android.music.commerce.model.IAPRedeemCodeResponse) r5
                com.apple.android.music.amplify.AmplifyLoadingViewModel.access$getTAG$cp()
                if (r5 == 0) goto L5b
                r5.getExternalOfferId()
            L5b:
                if (r5 == 0) goto L60
                r5.getSkuId()
            L60:
                if (r5 == 0) goto L65
                r5.getError()
            L65:
                java.util.Objects.toString(r5)
                com.apple.android.music.amplify.AmplifyLoadingViewModel r0 = r4.f38309c
                androidx.lifecycle.MutableLiveData r0 = com.apple.android.music.amplify.AmplifyLoadingViewModel.access$getLoadingMutableLiveData$p(r0)
                java.lang.Boolean r1 = java.lang.Boolean.FALSE
                r0.postValue(r1)
                if (r5 == 0) goto L7e
                com.apple.android.music.amplify.AmplifyLoadingViewModel r4 = r4.f38309c
                androidx.lifecycle.MutableLiveData r4 = com.apple.android.music.amplify.AmplifyLoadingViewModel.access$getResponseMutableLiveData$p(r4)
                r4.postValue(r5)
            L7e:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            L81:
                java.lang.String r4 = "INSTANCE"
                kotlin.jvm.internal.l.m(r4)
                r4 = 0
                throw r4
            L88:
                monitor-exit(r1)
                throw r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.amplify.AmplifyLoadingViewModel$redeemCodeSrv_New$1$3", f = "AmplifyLoadingViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        public e() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.amplify.AmplifyLoadingViewModel$e r0 = new com.apple.android.music.amplify.AmplifyLoadingViewModel$e
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.amplify.AmplifyLoadingViewModel$e r0 = (com.apple.android.music.amplify.AmplifyLoadingViewModel.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r1) {
                r0 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements Dh.e<com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.amplify.AmplifyLoadingViewModel f38310a;

        public f(com.apple.android.music.amplify.AmplifyLoadingViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f38310a = r1
                return
        }

        @Override // Dh.e
        public final void accept(com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse r2) {
                r1 = this;
                com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse r2 = (com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse) r2
                java.lang.String r0 = "redeemCodeResponse"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.amplify.AmplifyLoadingViewModel.access$getTAG$cp()
                r2.toString()
                com.apple.android.music.amplify.AmplifyLoadingViewModel r1 = r1.f38310a
                androidx.lifecycle.MutableLiveData r0 = com.apple.android.music.amplify.AmplifyLoadingViewModel.access$get_redeemCodeSrvResponseLiveData$p(r1)
                r0.postValue(r2)
                r2 = 0
                r1.setFlowInterrupted(r2)
                return
        }
    }

    static {
            com.apple.android.music.amplify.AmplifyLoadingViewModel$a r0 = new com.apple.android.music.amplify.AmplifyLoadingViewModel$a
            r0.<init>()
            com.apple.android.music.amplify.AmplifyLoadingViewModel.Companion = r0
            return
    }

    public AmplifyLoadingViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.responseMutableLiveData = r2
            r2 = 9503(0x251f, float:1.3317E-41)
            r1.MZFreeProductCodeAlreadyClaimed = r2
            r2 = 9510(0x2526, float:1.3326E-41)
            r1.MZFreeProductCodeMaximumReached = r2
            r2 = 9502(0x251e, float:1.3315E-41)
            r1.MZFreeProductCodeNoSuchExplanation = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1._codeDetailsResponseLiveData = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1._redeemCodeSrvResponseLiveData = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1._redeemCodeSrvErrorResponseLiveData = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.loadingMutableLiveData = r2
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.amplify.AmplifyLoadingViewModel r0, java.lang.String r1, java.lang.Throwable r2) {
            redeemCodeWithBody$lambda$5(r0, r1, r2)
            return
    }

    public static final /* synthetic */ java.lang.String access$getCodeToUse$p(com.apple.android.music.amplify.AmplifyLoadingViewModel r0) {
            java.lang.String r0 = r0.codeToUse
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getLoadingMutableLiveData$p(com.apple.android.music.amplify.AmplifyLoadingViewModel r0) {
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.loadingMutableLiveData
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getResponseMutableLiveData$p(com.apple.android.music.amplify.AmplifyLoadingViewModel r0) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.IAPRedeemCodeResponse> r0 = r0.responseMutableLiveData
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.amplify.AmplifyLoadingViewModel.TAG
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_codeDetailsResponseLiveData$p(com.apple.android.music.amplify.AmplifyLoadingViewModel r0) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.RedeemCodeDetailsResponse> r0 = r0._codeDetailsResponseLiveData
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_redeemCodeSrvResponseLiveData$p(com.apple.android.music.amplify.AmplifyLoadingViewModel r0) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse> r0 = r0._redeemCodeSrvResponseLiveData
            return r0
    }

    public static final /* synthetic */ void access$redeemCodeSrv(com.apple.android.music.amplify.AmplifyLoadingViewModel r0, java.lang.String r1) {
            r0.redeemCodeSrv(r1)
            return
    }

    public static final /* synthetic */ void access$setCodeToUse$p(com.apple.android.music.amplify.AmplifyLoadingViewModel r0, java.lang.String r1) {
            r0.codeToUse = r1
            return
    }

    private static java.lang.Object getLoadingLiveData$delegate(com.apple.android.music.amplify.AmplifyLoadingViewModel r6) {
            kotlin.jvm.internal.v r0 = new kotlin.jvm.internal.v
            java.lang.String r4 = "getLoadingMutableLiveData()Landroidx/lifecycle/MutableLiveData;"
            r5 = 0
            java.lang.Class<com.apple.android.music.amplify.AmplifyLoadingViewModel> r2 = com.apple.android.music.amplify.AmplifyLoadingViewModel.class
            java.lang.String r3 = "loadingMutableLiveData"
            r1 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.jvm.internal.H r6 = kotlin.jvm.internal.G.f62970a
            vi.m r6 = r6.f(r0)
            return r6
    }

    private static java.lang.Object getResponseLiveData$delegate(com.apple.android.music.amplify.AmplifyLoadingViewModel r6) {
            kotlin.jvm.internal.v r0 = new kotlin.jvm.internal.v
            java.lang.String r4 = "getResponseMutableLiveData()Landroidx/lifecycle/MutableLiveData;"
            r5 = 0
            java.lang.Class<com.apple.android.music.amplify.AmplifyLoadingViewModel> r2 = com.apple.android.music.amplify.AmplifyLoadingViewModel.class
            java.lang.String r3 = "responseMutableLiveData"
            r1 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.jvm.internal.H r6 = kotlin.jvm.internal.G.f62970a
            vi.m r6 = r6.f(r0)
            return r6
    }

    private final void redeemCodeSrv(java.lang.String r12) {
            r11 = this;
            java.lang.String r12 = r11.codeToUse
            if (r12 == 0) goto L97
            int r0 = r12.length()
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
            r3 = r2
            r4 = r3
        Ld:
            r5 = 32
            if (r3 > r0) goto L32
            if (r4 != 0) goto L15
            r6 = r3
            goto L16
        L15:
            r6 = r0
        L16:
            char r6 = r12.charAt(r6)
            int r6 = kotlin.jvm.internal.l.h(r6, r5)
            if (r6 > 0) goto L22
            r6 = r1
            goto L23
        L22:
            r6 = r2
        L23:
            if (r4 != 0) goto L2c
            if (r6 != 0) goto L29
            r4 = r1
            goto Ld
        L29:
            int r3 = r3 + 1
            goto Ld
        L2c:
            if (r6 != 0) goto L2f
            goto L32
        L2f:
            int r0 = r0 + (-1)
            goto Ld
        L32:
            int r0 = r0 + r1
            java.lang.CharSequence r0 = r12.subSequence(r3, r0)
            java.lang.String r0 = r0.toString()
            int r0 = r0.length()
            if (r0 != 0) goto L42
            goto L97
        L42:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            lb.b r3 = D1.v.e()     // Catch: org.json.JSONException -> L90
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r3 = r3.a()     // Catch: org.json.JSONException -> L90
            long r3 = r3.dsid()     // Catch: org.json.JSONException -> L90
            java.lang.String r6 = "code"
            int r7 = r12.length()     // Catch: org.json.JSONException -> L90
            int r7 = r7 - r1
            r8 = r2
            r9 = r8
        L5c:
            if (r8 > r7) goto L7f
            if (r9 != 0) goto L62
            r10 = r8
            goto L63
        L62:
            r10 = r7
        L63:
            char r10 = r12.charAt(r10)     // Catch: org.json.JSONException -> L90
            int r10 = kotlin.jvm.internal.l.h(r10, r5)     // Catch: org.json.JSONException -> L90
            if (r10 > 0) goto L6f
            r10 = r1
            goto L70
        L6f:
            r10 = r2
        L70:
            if (r9 != 0) goto L79
            if (r10 != 0) goto L76
            r9 = r1
            goto L5c
        L76:
            int r8 = r8 + 1
            goto L5c
        L79:
            if (r10 != 0) goto L7c
            goto L7f
        L7c:
            int r7 = r7 + (-1)
            goto L5c
        L7f:
            int r7 = r7 + r1
            java.lang.CharSequence r12 = r12.subSequence(r8, r7)     // Catch: org.json.JSONException -> L90
            java.lang.String r12 = r12.toString()     // Catch: org.json.JSONException -> L90
            r0.put(r6, r12)     // Catch: org.json.JSONException -> L90
            java.lang.String r12 = "dsPersonId"
            r0.put(r12, r3)     // Catch: org.json.JSONException -> L90
        L90:
            java.lang.String r12 = r0.toString()
            r11.redeemCodeWithBody(r12)
        L97:
            return
    }

    private final void redeemCodeSrv_New(java.lang.String r12) {
            r11 = this;
            r0 = 1
            if (r12 == 0) goto Lc2
            int r1 = r12.length()
            int r1 = r1 - r0
            r2 = 0
            r3 = r2
            r4 = r3
        Lb:
            r5 = 32
            if (r3 > r1) goto L2f
            if (r4 != 0) goto L13
            r6 = r3
            goto L14
        L13:
            r6 = r1
        L14:
            char r6 = r12.charAt(r6)
            int r6 = kotlin.jvm.internal.l.h(r6, r5)
            if (r6 > 0) goto L20
            r6 = r0
            goto L21
        L20:
            r6 = r2
        L21:
            if (r4 != 0) goto L29
            if (r6 != 0) goto L27
            r4 = r0
            goto Lb
        L27:
            int r3 = r3 + r0
            goto Lb
        L29:
            if (r6 != 0) goto L2c
            goto L2f
        L2c:
            int r1 = r1 + (-1)
            goto Lb
        L2f:
            int r1 = r1 + r0
            java.lang.CharSequence r1 = r12.subSequence(r3, r1)
            java.lang.String r1 = r1.toString()
            int r1 = r1.length()
            if (r1 != 0) goto L40
            goto Lc2
        L40:
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            lb.b r3 = D1.v.e()     // Catch: org.json.JSONException -> La9
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r3 = r3.a()     // Catch: org.json.JSONException -> La9
            long r3 = r3.dsid()     // Catch: org.json.JSONException -> La9
            java.lang.String r6 = "code"
            int r7 = r12.length()     // Catch: org.json.JSONException -> La9
            int r7 = r7 - r0
            r8 = r2
            r9 = r8
        L5a:
            if (r8 > r7) goto L7c
            if (r9 != 0) goto L60
            r10 = r8
            goto L61
        L60:
            r10 = r7
        L61:
            char r10 = r12.charAt(r10)     // Catch: org.json.JSONException -> La9
            int r10 = kotlin.jvm.internal.l.h(r10, r5)     // Catch: org.json.JSONException -> La9
            if (r10 > 0) goto L6d
            r10 = r0
            goto L6e
        L6d:
            r10 = r2
        L6e:
            if (r9 != 0) goto L76
            if (r10 != 0) goto L74
            r9 = r0
            goto L5a
        L74:
            int r8 = r8 + r0
            goto L5a
        L76:
            if (r10 != 0) goto L79
            goto L7c
        L79:
            int r7 = r7 + (-1)
            goto L5a
        L7c:
            int r7 = r7 + r0
            java.lang.CharSequence r12 = r12.subSequence(r8, r7)     // Catch: org.json.JSONException -> La9
            java.lang.String r12 = r12.toString()     // Catch: org.json.JSONException -> La9
            r1.put(r6, r12)     // Catch: org.json.JSONException -> La9
            java.lang.String r12 = "guid"
            P8.a r0 = p242la.C5335f0.z()     // Catch: org.json.JSONException -> La9
            com.apple.android.music.foothill.impl.d r0 = r0.a()     // Catch: org.json.JSONException -> La9
            java.lang.String r0 = r0.a()     // Catch: org.json.JSONException -> La9
            r1.put(r12, r0)     // Catch: org.json.JSONException -> La9
            java.lang.String r12 = "dsPersonId"
            java.lang.String r0 = java.lang.String.valueOf(r3)     // Catch: org.json.JSONException -> La9
            r1.put(r12, r0)     // Catch: org.json.JSONException -> La9
            java.lang.String r12 = "response-content-type"
            java.lang.String r0 = "application\\/json"
            r1.put(r12, r0)     // Catch: org.json.JSONException -> La9
        La9:
            java.lang.String r12 = r1.toString()
            r11.redeemCodeWithBody(r12)
            u3.a r11 = androidx.lifecycle.c0.a(r11)
            Xj.c r12 = Nj.Y.f13596a
            Xj.b r12 = Xj.b.f26480b
            com.apple.android.music.amplify.AmplifyLoadingViewModel$e r0 = new com.apple.android.music.amplify.AmplifyLoadingViewModel$e
            r1 = 2
            r2 = 0
            r0.<init>(r1, r2)
            Nj.C1699g.c(r11, r12, r2, r0, r1)
        Lc2:
            return
    }

    @android.annotation.SuppressLint({"CheckResult"})
    private final void redeemCodeWithBody(java.lang.String r5) {
            r4 = this;
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            r0.isLoggedIn()
            if (r5 == 0) goto L34
            int r0 = r5.length()
            if (r0 != 0) goto L14
            goto L34
        L14:
            a7.l r0 = new a7.l
            r0.<init>(r5)
            Mh.a r1 = new Mh.a
            r1.<init>(r0)
            zh.l r0 = p502yh.a.a()
            Mh.m r0 = r1.i(r0)
            com.apple.android.music.amplify.AmplifyLoadingViewModel$f r1 = new com.apple.android.music.amplify.AmplifyLoadingViewModel$f
            r1.<init>(r4)
            a7.a r2 = new a7.a
            r3 = 0
            r2.<init>(r4, r3, r5)
            r0.j(r1, r2)
        L34:
            return
    }

    private static final void redeemCodeWithBody$lambda$5(com.apple.android.music.amplify.AmplifyLoadingViewModel r4, java.lang.String r5, java.lang.Throwable r6) {
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.getName()
            java.util.Objects.toString(r6)
            boolean r0 = r6 instanceof p400tb.g
            r1 = 1
            if (r0 == 0) goto L5f
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.getName()
            java.util.Objects.toString(r6)
            r0 = r6
            tb.g r0 = (p400tb.g) r0
            int r2 = r0.f76212a
            r3 = 405(0x195, float:5.68E-43)
            if (r2 != r3) goto L2e
            int r2 = r4.retryRedeem
            r3 = 2
            if (r2 >= r3) goto L2e
            int r2 = r2 + r1
            r4.retryRedeem = r2
            r4.redeemCodeWithBody(r5)
            goto L5f
        L2e:
            if (r0 == 0) goto L3e
            int r5 = r4.MZFreeProductCodeAlreadyClaimed
            java.lang.Integer r2 = r0.f76213b
            if (r2 != 0) goto L37
            goto L3e
        L37:
            int r2 = r2.intValue()
            if (r2 != r5) goto L3e
            goto L5d
        L3e:
            if (r0 == 0) goto L4e
            int r5 = r4.MZFreeProductCodeMaximumReached
            java.lang.Integer r2 = r0.f76213b
            if (r2 != 0) goto L47
            goto L4e
        L47:
            int r2 = r2.intValue()
            if (r2 != r5) goto L4e
            goto L5d
        L4e:
            if (r0 == 0) goto L5f
            int r5 = r4.MZFreeProductCodeNoSuchExplanation
            java.lang.Integer r0 = r0.f76213b
            if (r0 != 0) goto L57
            goto L5f
        L57:
            int r0 = r0.intValue()
            if (r0 != r5) goto L5f
        L5d:
            r4.dismissOnError = r1
        L5f:
            r4.flowInterrupted = r1
            androidx.lifecycle.MutableLiveData<java.lang.Throwable> r4 = r4._redeemCodeSrvErrorResponseLiveData
            r4.postValue(r6)
            return
    }

    public final androidx.lifecycle.H<com.apple.android.music.commerce.model.RedeemCodeDetailsResponse> getCodeDetailsResponseLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.RedeemCodeDetailsResponse> r0 = r0._codeDetailsResponseLiveData
            return r0
    }

    public final boolean getDismissOnError() {
            r0 = this;
            boolean r0 = r0.dismissOnError
            return r0
    }

    public final boolean getFlowInterrupted() {
            r0 = this;
            boolean r0 = r0.flowInterrupted
            return r0
    }

    public final boolean getHasNavigatedToGoslo() {
            r0 = this;
            boolean r0 = r0.hasNavigatedToGoslo
            return r0
    }

    public final androidx.lifecycle.H<java.lang.Boolean> getLoadingLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.loadingMutableLiveData
            return r0
    }

    public final void getRedeemCodeDetails(java.lang.String r5) {
            r4 = this;
            if (r5 == 0) goto L44
            int r0 = r5.length()
            if (r0 != 0) goto L9
            goto L44
        L9:
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            r0.isLoggedIn()
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            boolean r0 = r0.isLoggedIn()
            r1 = 0
            if (r0 == 0) goto L3c
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r4.loadingMutableLiveData
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r0.postValue(r2)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            com.apple.android.music.amplify.AmplifyLoadingViewModel$b r3 = new com.apple.android.music.amplify.AmplifyLoadingViewModel$b
            r3.<init>(r5, r4, r1)
            r4 = 2
            Nj.C1699g.c(r0, r2, r1, r3, r4)
            return
        L3c:
            com.apple.android.music.utils.StoreListener$c r4 = new com.apple.android.music.utils.StoreListener$c
            r4.<init>(r1)
            com.apple.android.music.utils.StoreListener.c(r4)
        L44:
            return
    }

    public final androidx.lifecycle.H<java.lang.Throwable> getRedeemCodeSrvErrorResponseLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Throwable> r0 = r0._redeemCodeSrvErrorResponseLiveData
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse> getRedeemCodeSrvResponseLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse> r0 = r0._redeemCodeSrvResponseLiveData
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.commerce.model.IAPRedeemCodeResponse> getResponseLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.IAPRedeemCodeResponse> r0 = r0.responseMutableLiveData
            return r0
    }

    public final int getRetryRedeem() {
            r0 = this;
            int r0 = r0.retryRedeem
            return r0
    }

    public final void postRedeemCodeDetails() {
            r5 = this;
            java.lang.String r0 = r5.codeToUse
            if (r0 == 0) goto L16
            u3.a r1 = androidx.lifecycle.c0.a(r5)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            com.apple.android.music.amplify.AmplifyLoadingViewModel$c r3 = new com.apple.android.music.amplify.AmplifyLoadingViewModel$c
            r4 = 0
            r3.<init>(r0, r5, r4)
            r5 = 2
            Nj.C1699g.c(r1, r2, r4, r3, r5)
        L16:
            return
    }

    public final void redeemCode(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "code"
            kotlin.jvm.internal.l.g(r5, r0)
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            r0.isLoggedIn()
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            boolean r0 = r0.isLoggedIn()
            if (r0 != 0) goto L1f
            return
        L1f:
            r0 = 0
            r4.hasNavigatedToGoslo = r0
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r4.loadingMutableLiveData
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.postValue(r1)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            com.apple.android.music.amplify.AmplifyLoadingViewModel$d r2 = new com.apple.android.music.amplify.AmplifyLoadingViewModel$d
            r3 = 0
            r2.<init>(r5, r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    public final void resumeRedeemFlow() {
            r1 = this;
            java.lang.String r0 = r1.codeToUse
            if (r0 == 0) goto L7
            r1.redeemCodeSrv(r0)
        L7:
            return
    }

    public final void setDismissOnError(boolean r1) {
            r0 = this;
            r0.dismissOnError = r1
            return
    }

    public final void setFlowInterrupted(boolean r1) {
            r0 = this;
            r0.flowInterrupted = r1
            return
    }

    public final void setHasNavigatedToGoslo(boolean r1) {
            r0 = this;
            r0.hasNavigatedToGoslo = r1
            return
    }

    public final void setRetryRedeem(int r1) {
            r0 = this;
            r0.retryRedeem = r1
            return
    }
}
