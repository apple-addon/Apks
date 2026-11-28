package com.apple.mediaservices.amskit.webcontainers.action;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 !2\u00020\u0001:\u0001!BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR#\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010 R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001f¨\u0006\""}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "LQj/j0;", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "activityContextHint", "Lcom/apple/mediaservices/amskit/purchase/google/StoreSKU;", "externalStoreSKU", "Lcom/apple/mediaservices/amskit/purchase/google/OfferTag;", "externalOfferTag", "Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;", "accountOption", "", "redeemCode", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;LQj/j0;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;Ljava/lang/String;Lkotlin/jvm/internal/g;)V", "Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;", "webActionContext", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "runAction", "(Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/bag/Bag;", "LQj/j0;", "getActivityContextHint", "()LQj/j0;", "Ljava/lang/String;", "Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayStoreBuyAction implements com.apple.mediaservices.amskit.webcontainers.IWebAction {
    public static final com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction.Companion Companion = null;
    private static final gk.AbstractC5005c json = null;
    private final com.apple.mediaservices.amskit.webcontainers.JSAccountOption accountOption;
    private final Qj.j0<java.lang.ref.WeakReference<android.content.Context>> activityContextHint;
    private final com.apple.mediaservices.amskit.AMSKit amsKit;
    private final com.apple.mediaservices.amskit.bag.Bag bag;
    private final java.lang.String externalOfferTag;
    private final java.lang.String externalStoreSKU;
    private final java.lang.String redeemCode;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\nj\u0002`\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LQj/j0;", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "activityContextHint", "Lkotlin/Function2;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "Lcom/apple/mediaservices/amskit/webcontainers/WebActionFactory;", "makeFactory", "(Lcom/apple/mediaservices/amskit/AMSKit;LQj/j0;)Loi/p;", "Lgk/c;", "json", "Lgk/c;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

            static {
                    com.apple.mediaservices.amskit.webcontainers.action.BuyType[] r0 = com.apple.mediaservices.amskit.webcontainers.action.BuyType.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.apple.mediaservices.amskit.webcontainers.action.BuyType r1 = com.apple.mediaservices.amskit.webcontainers.action.BuyType.BuyProduct     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    com.apple.mediaservices.amskit.webcontainers.action.BuyType r1 = com.apple.mediaservices.amskit.webcontainers.action.BuyType.BackgroundUpdateProduct     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    com.apple.mediaservices.amskit.webcontainers.action.BuyType r1 = com.apple.mediaservices.amskit.webcontainers.action.BuyType.DownloadProduct     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    com.apple.mediaservices.amskit.webcontainers.action.BuyType r1 = com.apple.mediaservices.amskit.webcontainers.action.BuyType.InAppBuy     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r2 = 4
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    com.apple.mediaservices.amskit.webcontainers.action.BuyType r1 = com.apple.mediaservices.amskit.webcontainers.action.BuyType.UpdateProduct     // Catch: java.lang.NoSuchFieldError -> L34
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                    r2 = 5
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
                L34:
                    com.apple.mediaservices.amskit.webcontainers.action.BuyType r1 = com.apple.mediaservices.amskit.webcontainers.action.BuyType.VolumeStoreDownloadProduct     // Catch: java.lang.NoSuchFieldError -> L3d
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                    r2 = 6
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
                L3d:
                    com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction.Companion.WhenMappings.$EnumSwitchMapping$0 = r0
                    return
            }
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.bindings.Expected a(com.apple.mediaservices.amskit.AMSKit r0, Qj.j0 r1, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2, com.apple.mediaservices.amskit.webcontainers.WebClientContext r3) {
                com.apple.mediaservices.amskit.bindings.Expected r0 = makeFactory$lambda$1(r0, r1, r2, r3)
                return r0
        }

        private static final com.apple.mediaservices.amskit.bindings.Expected makeFactory$lambda$1(com.apple.mediaservices.amskit.AMSKit r21, Qj.j0 r22, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r23, com.apple.mediaservices.amskit.webcontainers.WebClientContext r24) {
                r0 = r23
                java.lang.String r1 = "data"
                kotlin.jvm.internal.l.g(r0, r1)
                java.lang.String r1 = "context"
                r2 = r24
                kotlin.jvm.internal.l.g(r2, r1)
                com.apple.mediaservices.amskit.webcontainers.JSAccountOption$Companion r1 = com.apple.mediaservices.amskit.webcontainers.JSAccountOption.Companion
                com.apple.mediaservices.amskit.bindings.Expected r1 = r1.make(r0)
                boolean r3 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                if (r3 == 0) goto Lf5
                com.apple.mediaservices.amskit.bindings.Expected$Success r1 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r1
                java.lang.Object r1 = r1.getValue()
                r8 = r1
                com.apple.mediaservices.amskit.webcontainers.JSAccountOption r8 = (com.apple.mediaservices.amskit.webcontainers.JSAccountOption) r8
                gk.c r1 = com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction.access$getJson$cp()     // Catch: p044bk.i -> Ldc
                r3 = 1
                r4 = 0
                java.lang.String r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyMap.toJson$default(r0, r4, r3, r4)     // Catch: p044bk.i -> Ldc
                r1.getClass()     // Catch: p044bk.i -> Ldc
                com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyActionData$Companion r3 = com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyActionData.Companion     // Catch: p044bk.i -> Ldc
                bk.c r3 = r3.serializer()     // Catch: p044bk.i -> Ldc
                java.lang.Object r0 = r1.b(r3, r0)     // Catch: p044bk.i -> Ldc
                com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyActionData r0 = (com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyActionData) r0     // Catch: p044bk.i -> Ldc
                com.apple.mediaservices.amskit.webcontainers.action.BuyType r1 = r0.getType()
                int[] r3 = com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction.Companion.WhenMappings.$EnumSwitchMapping$0
                int r1 = r1.ordinal()
                r1 = r3[r1]
                switch(r1) {
                    case 1: goto L77;
                    case 2: goto L4f;
                    case 3: goto L4f;
                    case 4: goto L4f;
                    case 5: goto L4f;
                    case 6: goto L4f;
                    default: goto L49;
                }
            L49:
                ai.n r0 = new ai.n
                r0.<init>()
                throw r0
            L4f:
                com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.AMSException r2 = new com.apple.mediaservices.amskit.AMSException
                com.apple.mediaservices.amskit.AMSException$ErrorCode r3 = com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidArgument
                com.apple.mediaservices.amskit.AMSException$Category r4 = com.apple.mediaservices.amskit.AMSException.Category.Generic
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r6 = "Unsupported buy type "
                r5.<init>(r6)
                com.apple.mediaservices.amskit.webcontainers.action.BuyType r0 = r0.getType()
                r5.append(r0)
                java.lang.String r5 = r5.toString()
                r7 = 0
                r8 = 0
                r6 = 0
                r9 = 56
                r10 = 0
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
                com.apple.mediaservices.amskit.bindings.Expected r0 = r1.failure(r2)
                return r0
            L77:
                java.lang.String r1 = r0.getExternalStoreSKU()
                if (r1 != 0) goto L95
                com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.AMSException r1 = new com.apple.mediaservices.amskit.AMSException
                com.apple.mediaservices.amskit.AMSException$ErrorCode r2 = com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidArgument
                com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.Generic
                r6 = 0
                r7 = 0
                java.lang.String r4 = "externalStoreSKU missing from `Buy` type purchase with Android billing"
                r5 = 0
                r8 = 56
                r9 = 0
                r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
                com.apple.mediaservices.amskit.bindings.Expected r0 = r0.failure(r1)
                return r0
            L95:
                com.apple.mediaservices.amskit.bindings.Expected$Companion r11 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.bag.Bag r2 = r2.getBag()
                if (r2 != 0) goto Lb7
                com.apple.mediaservices.amskit.AMSException r12 = new com.apple.mediaservices.amskit.AMSException
                com.apple.mediaservices.amskit.AMSException$ErrorCode r13 = com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidArgument
                com.apple.mediaservices.amskit.AMSException$Category r14 = com.apple.mediaservices.amskit.AMSException.Category.Generic
                r17 = 0
                r18 = 0
                java.lang.String r15 = "Bag was null"
                r16 = 0
                r19 = 56
                r20 = 0
                r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20)
                com.apple.mediaservices.amskit.bindings.Expected r0 = r11.failure(r12)
                return r0
            Lb7:
                java.lang.String r6 = com.apple.mediaservices.amskit.purchase.google.StoreSKU.m343constructorimpl(r1)
                java.lang.String r1 = r0.getExternalOfferTag()
                if (r1 == 0) goto Lc5
                java.lang.String r4 = com.apple.mediaservices.amskit.purchase.google.OfferTag.m329constructorimpl(r1)
            Lc5:
                r7 = r4
                java.lang.String r9 = r0.getRedeemCode()
                r4 = r2
                com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction r2 = new com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction
                r10 = 0
                r3 = r21
                r5 = r22
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
                com.apple.mediaservices.amskit.bindings.Expected r0 = r11.success(r2)
                return r0
            Lda:
                r6 = r0
                goto Lde
            Ldc:
                r0 = move-exception
                goto Lda
            Lde:
                com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.AMSException r1 = new com.apple.mediaservices.amskit.AMSException
                com.apple.mediaservices.amskit.AMSException$ErrorCode r2 = com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidArgument
                com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.Generic
                r5 = 0
                r7 = 0
                java.lang.String r4 = "failed to parse json data"
                r8 = 40
                r9 = 0
                r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
                com.apple.mediaservices.amskit.bindings.Expected r0 = r0.failure(r1)
                return r0
            Lf5:
                boolean r0 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                if (r0 == 0) goto L106
                com.apple.mediaservices.amskit.bindings.Expected$Failure r1 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r1
                com.apple.mediaservices.amskit.AMSException r0 = r1.getException()
                com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.bindings.Expected r0 = r1.failure(r0)
                return r0
            L106:
                ai.n r0 = new ai.n
                r0.<init>()
                throw r0
        }

        public final p308oi.p<com.apple.mediaservices.amskit.datastorage.AMSAnyMap, com.apple.mediaservices.amskit.webcontainers.WebClientContext, com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.webcontainers.IWebAction>> makeFactory(com.apple.mediaservices.amskit.AMSKit r1, Qj.j0<java.lang.ref.WeakReference<android.content.Context>> r2) {
                r0 = this;
                java.lang.String r0 = "amsKit"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "activityContextHint"
                kotlin.jvm.internal.l.g(r2, r0)
                cb.k1 r0 = new cb.k1
                r0.<init>(r1, r2)
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction$runAction$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction", f = "AndroidBuyAction.kt", l = {79, 97, 109}, m = "runAction")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.runAction(r0, r1)
                return r1
        }
    }

    static {
            com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction$Companion r0 = new com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction.Companion = r0
            I.U0 r0 = new I.U0
            r1 = 6
            r0.<init>(r1)
            gk.r r0 = gk.s.a(r0)
            com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction.json = r0
            return
    }

    private PlayStoreBuyAction(com.apple.mediaservices.amskit.AMSKit r2, com.apple.mediaservices.amskit.bag.Bag r3, Qj.j0<java.lang.ref.WeakReference<android.content.Context>> r4, java.lang.String r5, java.lang.String r6, com.apple.mediaservices.amskit.webcontainers.JSAccountOption r7, java.lang.String r8) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "bag"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "activityContextHint"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "externalStoreSKU"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "accountOption"
            kotlin.jvm.internal.l.g(r7, r0)
            r1.<init>()
            r1.amsKit = r2
            r1.bag = r3
            r1.activityContextHint = r4
            r1.externalStoreSKU = r5
            r1.externalOfferTag = r6
            r1.accountOption = r7
            r1.redeemCode = r8
            return
    }

    public /* synthetic */ PlayStoreBuyAction(com.apple.mediaservices.amskit.AMSKit r1, com.apple.mediaservices.amskit.bag.Bag r2, Qj.j0 r3, java.lang.String r4, java.lang.String r5, com.apple.mediaservices.amskit.webcontainers.JSAccountOption r6, java.lang.String r7, kotlin.jvm.internal.C5263g r8) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static /* synthetic */ kotlin.Unit a(gk.g r0) {
            kotlin.Unit r0 = json$lambda$3(r0)
            return r0
    }

    public static final /* synthetic */ gk.AbstractC5005c access$getJson$cp() {
            gk.c r0 = com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction.json
            return r0
    }

    private static final kotlin.Unit json$lambda$3(gk.g r1) {
            java.lang.String r0 = "$this$Json"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 1
            r1.f58912c = r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public final Qj.j0<java.lang.ref.WeakReference<android.content.Context>> getActivityContextHint() {
            r0 = this;
            Qj.j0<java.lang.ref.WeakReference<android.content.Context>> r0 = r0.activityContextHint
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebAction
    public java.lang.Object runAction(com.apple.mediaservices.amskit.webcontainers.WebActionContext r19, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAny>> r20) {
            r18 = this;
            r0 = r18
            r1 = r20
            boolean r2 = r1 instanceof com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction.AnonymousClass1
            if (r2 == 0) goto L18
            r2 = r1
            com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction$runAction$1 r2 = (com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction.AnonymousClass1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.label = r3
        L16:
            r12 = r2
            goto L1e
        L18:
            com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction$runAction$1 r2 = new com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction$runAction$1
            r2.<init>(r0, r1)
            goto L16
        L1e:
            java.lang.Object r1 = r12.result
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r12.label
            r4 = 3
            r5 = 1
            r6 = 2
            r15 = 0
            if (r3 == 0) goto L89
            if (r3 == r5) goto L6e
            if (r3 == r6) goto L4d
            if (r3 != r4) goto L45
            java.lang.Object r0 = r12.L$2
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r0
            java.lang.Object r2 = r12.L$1
            java.lang.AutoCloseable r2 = (java.lang.AutoCloseable) r2
            java.lang.Object r3 = r12.L$0
            com.apple.mediaservices.amskit.bindings.Expected$Companion r3 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r3
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> L41
            goto L129
        L41:
            r0 = move-exception
            r1 = r0
            goto L160
        L45:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4d:
            java.lang.Object r3 = r12.L$3
            com.apple.mediaservices.amskit.bindings.Expected$Companion r3 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r3
            java.lang.Object r5 = r12.L$2
            android.app.Activity r5 = (android.app.Activity) r5
            java.lang.Object r6 = r12.L$1
            com.apple.mediaservices.amskit.bindings.Expected$Companion r6 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r6
            java.lang.Object r7 = r12.L$0
            com.apple.mediaservices.amskit.webcontainers.WebActionContext r7 = (com.apple.mediaservices.amskit.webcontainers.WebActionContext) r7
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> L68 com.apple.mediaservices.amskit.AMSException -> L6b
            r17 = r6
            r6 = r1
        L63:
            r1 = r3
            r3 = r17
            goto Ld6
        L68:
            r0 = move-exception
            goto L1b4
        L6b:
            r0 = move-exception
            goto L1cb
        L6e:
            java.lang.Object r3 = r12.L$2
            com.apple.mediaservices.amskit.bindings.Expected$Companion r3 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r3
            java.lang.Object r5 = r12.L$1
            com.apple.mediaservices.amskit.bindings.Expected$Companion r5 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r5
            java.lang.Object r7 = r12.L$0
            com.apple.mediaservices.amskit.webcontainers.WebActionContext r7 = (com.apple.mediaservices.amskit.webcontainers.WebActionContext) r7
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> L7e com.apple.mediaservices.amskit.AMSException -> L82 Nj.Q0 -> L86
            goto Laf
        L7e:
            r0 = move-exception
            r6 = r5
            goto L1b4
        L82:
            r0 = move-exception
            r6 = r5
            goto L1cb
        L86:
            r0 = move-exception
            goto L198
        L89:
            p020ai.r.b(r1)
            com.apple.mediaservices.amskit.bindings.Expected$Companion r3 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            int r1 = Hj.a.f6551d     // Catch: java.lang.Throwable -> L19b com.apple.mediaservices.amskit.AMSException -> L19d Nj.Q0 -> L19f
            Hj.c r1 = Hj.c.SECONDS     // Catch: java.lang.Throwable -> L19b com.apple.mediaservices.amskit.AMSException -> L19d Nj.Q0 -> L19f
            long r7 = Gj.C1149a.u(r6, r1)     // Catch: java.lang.Throwable -> L19b com.apple.mediaservices.amskit.AMSException -> L19d Nj.Q0 -> L19f
            com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction$runAction$2$context$1 r1 = new com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction$runAction$2$context$1     // Catch: java.lang.Throwable -> L19b com.apple.mediaservices.amskit.AMSException -> L19d Nj.Q0 -> L19f
            r1.<init>(r0, r15)     // Catch: java.lang.Throwable -> L19b com.apple.mediaservices.amskit.AMSException -> L19d Nj.Q0 -> L19f
            r9 = r19
            r12.L$0 = r9     // Catch: java.lang.Throwable -> L19b com.apple.mediaservices.amskit.AMSException -> L19d Nj.Q0 -> L19f
            r12.L$1 = r3     // Catch: java.lang.Throwable -> L19b com.apple.mediaservices.amskit.AMSException -> L19d Nj.Q0 -> L19f
            r12.L$2 = r3     // Catch: java.lang.Throwable -> L19b com.apple.mediaservices.amskit.AMSException -> L19d Nj.Q0 -> L19f
            r12.label = r5     // Catch: java.lang.Throwable -> L19b com.apple.mediaservices.amskit.AMSException -> L19d Nj.Q0 -> L19f
            java.lang.Object r1 = Nj.S0.c(r7, r1, r12)     // Catch: java.lang.Throwable -> L19b com.apple.mediaservices.amskit.AMSException -> L19d Nj.Q0 -> L19f
            if (r1 != r2) goto Lad
            goto L122
        Lad:
            r5 = r3
            r7 = r9
        Laf:
            android.content.Context r1 = (android.content.Context) r1     // Catch: java.lang.Throwable -> L7e com.apple.mediaservices.amskit.AMSException -> L82 Nj.Q0 -> L86
            boolean r8 = r1 instanceof android.app.Activity     // Catch: java.lang.Throwable -> L7e com.apple.mediaservices.amskit.AMSException -> L82
            if (r8 == 0) goto Lb8
            android.app.Activity r1 = (android.app.Activity) r1     // Catch: java.lang.Throwable -> L7e com.apple.mediaservices.amskit.AMSException -> L82
            goto Lb9
        Lb8:
            r1 = r15
        Lb9:
            if (r1 == 0) goto L186
            com.apple.mediaservices.amskit.webcontainers.JSAccountOption r8 = r0.accountOption     // Catch: java.lang.Throwable -> L7e com.apple.mediaservices.amskit.AMSException -> L82
            com.apple.mediaservices.amskit.webcontainers.WebClientContext r9 = r7.getContext()     // Catch: java.lang.Throwable -> L7e com.apple.mediaservices.amskit.AMSException -> L82
            r12.L$0 = r7     // Catch: java.lang.Throwable -> L7e com.apple.mediaservices.amskit.AMSException -> L82
            r12.L$1 = r5     // Catch: java.lang.Throwable -> L7e com.apple.mediaservices.amskit.AMSException -> L82
            r12.L$2 = r1     // Catch: java.lang.Throwable -> L7e com.apple.mediaservices.amskit.AMSException -> L82
            r12.L$3 = r3     // Catch: java.lang.Throwable -> L7e com.apple.mediaservices.amskit.AMSException -> L82
            r12.label = r6     // Catch: java.lang.Throwable -> L7e com.apple.mediaservices.amskit.AMSException -> L82
            java.lang.Object r6 = r8.resolveAccount(r9, r12)     // Catch: java.lang.Throwable -> L7e com.apple.mediaservices.amskit.AMSException -> L82
            if (r6 != r2) goto Ld2
            goto L122
        Ld2:
            r17 = r5
            r5 = r1
            goto L63
        Ld6:
            com.apple.mediaservices.amskit.bindings.Expected r6 = (com.apple.mediaservices.amskit.bindings.Expected) r6     // Catch: java.lang.Throwable -> L166 com.apple.mediaservices.amskit.AMSException -> L16c
            java.lang.Object r6 = r6.getOrThrow()     // Catch: java.lang.Throwable -> L166 com.apple.mediaservices.amskit.AMSException -> L16c
            com.apple.mediaservices.amskit.accounts.MediaAccount r6 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r6     // Catch: java.lang.Throwable -> L166 com.apple.mediaservices.amskit.AMSException -> L16c
            com.apple.mediaservices.amskit.authentication.AuthContext$Companion r8 = com.apple.mediaservices.amskit.authentication.AuthContext.Companion     // Catch: java.lang.Throwable -> L166 com.apple.mediaservices.amskit.AMSException -> L16c
            java.lang.String r9 = r0.redeemCode     // Catch: java.lang.Throwable -> L166 com.apple.mediaservices.amskit.AMSException -> L16c
            com.apple.mediaservices.amskit.authentication.AuthContext r11 = r8.purchaseOrFreeTrial(r9)     // Catch: java.lang.Throwable -> L166 com.apple.mediaservices.amskit.AMSException -> L16c
            com.apple.mediaservices.amskit.webcontainers.WebClientContext r7 = r7.getContext()     // Catch: java.lang.Throwable -> L166 com.apple.mediaservices.amskit.AMSException -> L16c
            com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor r10 = r7.getFinanceRequestHandler$AMSKit_fullRelease()     // Catch: java.lang.Throwable -> L166 com.apple.mediaservices.amskit.AMSException -> L16c
            if (r10 == 0) goto L172
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r7 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask     // Catch: java.lang.Throwable -> L166 com.apple.mediaservices.amskit.AMSException -> L16c
            com.apple.mediaservices.amskit.AMSKit r8 = r0.amsKit     // Catch: java.lang.Throwable -> L166 com.apple.mediaservices.amskit.AMSException -> L16c
            android.content.Context r9 = r5.getApplicationContext()     // Catch: java.lang.Throwable -> L166 com.apple.mediaservices.amskit.AMSException -> L16c
            java.lang.String r13 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r9, r13)     // Catch: java.lang.Throwable -> L166 com.apple.mediaservices.amskit.AMSException -> L16c
            r7.<init>(r8, r9)     // Catch: java.lang.Throwable -> L166 com.apple.mediaservices.amskit.AMSException -> L16c
            r8 = r5
            com.apple.mediaservices.amskit.bag.Bag r5 = r0.bag     // Catch: java.lang.Throwable -> L158
            java.lang.String r9 = r0.externalStoreSKU     // Catch: java.lang.Throwable -> L158
            java.lang.String r0 = r0.externalOfferTag     // Catch: java.lang.Throwable -> L158
            r12.L$0 = r3     // Catch: java.lang.Throwable -> L158
            r12.L$1 = r7     // Catch: java.lang.Throwable -> L158
            r12.L$2 = r1     // Catch: java.lang.Throwable -> L158
            r12.L$3 = r15     // Catch: java.lang.Throwable -> L158
            r12.label = r4     // Catch: java.lang.Throwable -> L158
            r4 = r3
            r3 = r7
            r7 = r9
            r9 = 0
            r13 = 32
            r14 = 0
            r16 = r4
            r4 = r8
            r8 = r0
            java.lang.Object r0 = com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.m313purchaseDFOHRDs$AMSKit_fullRelease$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> L156
            if (r0 != r2) goto L123
        L122:
            return r2
        L123:
            r2 = r1
            r1 = r0
            r0 = r2
            r2 = r3
            r3 = r16
        L129:
            com.apple.mediaservices.amskit.bindings.Expected r1 = (com.apple.mediaservices.amskit.bindings.Expected) r1     // Catch: java.lang.Throwable -> L41
            java.lang.Object r1 = r1.getOrThrow()     // Catch: java.lang.Throwable -> L41
            com.apple.mediaservices.amskit.accounts.MediaAccount r1 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r1     // Catch: java.lang.Throwable -> L41
            N5.b0.b(r2, r15)     // Catch: java.lang.Throwable -> L14e com.apple.mediaservices.amskit.AMSException -> L152
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder r1 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder     // Catch: java.lang.Throwable -> L14e com.apple.mediaservices.amskit.AMSException -> L152
            r1.<init>()     // Catch: java.lang.Throwable -> L14e com.apple.mediaservices.amskit.AMSException -> L152
            java.lang.String r2 = "success"
            java.lang.String r4 = "true"
            r1.put(r2, r4)     // Catch: java.lang.Throwable -> L14e com.apple.mediaservices.amskit.AMSException -> L152
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r1.build()     // Catch: java.lang.Throwable -> L14e com.apple.mediaservices.amskit.AMSException -> L152
            com.apple.mediaservices.amskit.datastorage.AMSAny r2 = new com.apple.mediaservices.amskit.datastorage.AMSAny     // Catch: java.lang.Throwable -> L14e com.apple.mediaservices.amskit.AMSException -> L152
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L14e com.apple.mediaservices.amskit.AMSException -> L152
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.success(r2)     // Catch: java.lang.Throwable -> L14e com.apple.mediaservices.amskit.AMSException -> L152
            return r0
        L14e:
            r0 = move-exception
            r6 = r3
            goto L1b4
        L152:
            r0 = move-exception
            r6 = r3
            goto L1cb
        L156:
            r0 = move-exception
            goto L15c
        L158:
            r0 = move-exception
            r16 = r3
            r3 = r7
        L15c:
            r1 = r0
            r2 = r3
            r3 = r16
        L160:
            throw r1     // Catch: java.lang.Throwable -> L161
        L161:
            r0 = move-exception
            N5.b0.b(r2, r1)     // Catch: java.lang.Throwable -> L14e com.apple.mediaservices.amskit.AMSException -> L152
            throw r0     // Catch: java.lang.Throwable -> L14e com.apple.mediaservices.amskit.AMSException -> L152
        L166:
            r0 = move-exception
            r16 = r3
        L169:
            r6 = r16
            goto L1b4
        L16c:
            r0 = move-exception
            r16 = r3
        L16f:
            r6 = r16
            goto L1cb
        L172:
            r16 = r3
            com.apple.mediaservices.amskit.AMSErrorCode$Network r2 = com.apple.mediaservices.amskit.AMSErrorCode.Network.FinanceError     // Catch: java.lang.Throwable -> L182 com.apple.mediaservices.amskit.AMSException -> L184
            java.lang.String r3 = "The webActionContext.context.networkHandler was not a FinanceRequestHandler"
            java.lang.String r4 = ""
            com.apple.mediaservices.amskit.AMSException r1 = new com.apple.mediaservices.amskit.AMSException     // Catch: java.lang.Throwable -> L182 com.apple.mediaservices.amskit.AMSException -> L184
            r5 = 0
            r6 = 0
            r1.<init>(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L182 com.apple.mediaservices.amskit.AMSException -> L184
            throw r1     // Catch: java.lang.Throwable -> L182 com.apple.mediaservices.amskit.AMSException -> L184
        L182:
            r0 = move-exception
            goto L169
        L184:
            r0 = move-exception
            goto L16f
        L186:
            com.apple.mediaservices.amskit.AMSException r6 = new com.apple.mediaservices.amskit.AMSException     // Catch: java.lang.Throwable -> L7e com.apple.mediaservices.amskit.AMSException -> L82
            com.apple.mediaservices.amskit.AMSException$ErrorCode r7 = com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidArgument     // Catch: java.lang.Throwable -> L7e com.apple.mediaservices.amskit.AMSException -> L82
            com.apple.mediaservices.amskit.AMSException$Category r8 = com.apple.mediaservices.amskit.AMSException.Category.Generic     // Catch: java.lang.Throwable -> L7e com.apple.mediaservices.amskit.AMSException -> L82
            java.lang.String r9 = "requires an Activity Context"
            r13 = 56
            r14 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> L7e com.apple.mediaservices.amskit.AMSException -> L82
            throw r6     // Catch: java.lang.Throwable -> L7e com.apple.mediaservices.amskit.AMSException -> L82
        L198:
            r3 = r5
        L199:
            r9 = r0
            goto L1a3
        L19b:
            r0 = move-exception
            goto L1a1
        L19d:
            r0 = move-exception
            goto L1cc
        L19f:
            r0 = move-exception
            goto L199
        L1a1:
            r12 = r0
            goto L1b6
        L1a3:
            com.apple.mediaservices.amskit.AMSException r4 = new com.apple.mediaservices.amskit.AMSException     // Catch: java.lang.Throwable -> L14e com.apple.mediaservices.amskit.AMSException -> L152
            com.apple.mediaservices.amskit.AMSException$ErrorCode r5 = com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidArgument     // Catch: java.lang.Throwable -> L14e com.apple.mediaservices.amskit.AMSException -> L152
            com.apple.mediaservices.amskit.AMSException$Category r6 = com.apple.mediaservices.amskit.AMSException.Category.Generic     // Catch: java.lang.Throwable -> L14e com.apple.mediaservices.amskit.AMSException -> L152
            java.lang.String r7 = "PlayStoreBuyAction requires an Activity Context;"
            r11 = 40
            r12 = 0
            r8 = 0
            r10 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L14e com.apple.mediaservices.amskit.AMSException -> L152
            throw r4     // Catch: java.lang.Throwable -> L14e com.apple.mediaservices.amskit.AMSException -> L152
        L1b4:
            r3 = r6
            goto L1a1
        L1b6:
            com.apple.mediaservices.amskit.AMSException r7 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r8 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
            com.apple.mediaservices.amskit.AMSException$Category r9 = com.apple.mediaservices.amskit.AMSException.Category.Jni
            r14 = 40
            r15 = 0
            java.lang.String r10 = "unknown jni error"
            r11 = 0
            r13 = 0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15)
            com.apple.mediaservices.amskit.bindings.Expected r0 = r3.failure(r7)
            goto L1d0
        L1cb:
            r3 = r6
        L1cc:
            com.apple.mediaservices.amskit.bindings.Expected r0 = r3.failure(r0)
        L1d0:
            return r0
    }
}
