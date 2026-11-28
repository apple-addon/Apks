package com.apple.android.music.model.subscription;

import D1.v;
import H.C1151a;
import Zj.a;
import Zj.d;
import com.apple.android.music.playback.BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.n;
import p020ai.r;
import p150gi.c;
import p150gi.e;
import p243lb.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001%B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J&\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;", "", "<init>", "()V", "Llb/b;", "storeApi", "Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;", "source", "", "forceServerRefresh", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "getSubscriptionStatusInternal", "(Llb/b;Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchFromServer", "(Llb/b;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "resetCache", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSubscriptionStatus", "(Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "TAG", "Ljava/lang/String;", "", "DEFAULT_REFRESH_INTERVAL", "I", "cachedStatus", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "", "lastCheckTimeSeconds", "J", "LZj/a;", "mutex", "LZj/a;", "getBAG_REFRESH_INTERVAL", "()I", "BAG_REFRESH_INTERVAL", "SubscriptionStatusSource", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SubscriptionStatusCache {
    private static final int DEFAULT_REFRESH_INTERVAL = 86400;
    private static final String TAG = "SubscriptionStatusCache";
    private static SubscriptionStatus cachedStatus;
    private static long lastCheckTimeSeconds;
    public static final SubscriptionStatusCache INSTANCE = new SubscriptionStatusCache();
    private static final a mutex = d.a();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;", "", "<init>", "(Ljava/lang/String;I)V", "SUBSCRIPTION_STATUS_FROM_CACHE", "SUBSCRIPTION_STATUS_FROM_SERVER", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum SubscriptionStatusSource {
        SUBSCRIPTION_STATUS_FROM_CACHE,
        SUBSCRIPTION_STATUS_FROM_SERVER;

        private static final /* synthetic */ p169hi.a $ENTRIES = C4609h0.e(values());

        public static p169hi.a<SubscriptionStatusSource> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SubscriptionStatusSource.values().length];
            try {
                iArr[SubscriptionStatusSource.SUBSCRIPTION_STATUS_FROM_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SubscriptionStatusSource.SUBSCRIPTION_STATUS_FROM_SERVER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.model.subscription.SubscriptionStatusCache$fetchFromServer$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.model.subscription.SubscriptionStatusCache", f = "SubscriptionStatusCache.kt", l = {122, 124}, m = "fetchFromServer")
    public static final class AnonymousClass1 extends c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubscriptionStatusCache.this.fetchFromServer(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.model.subscription.SubscriptionStatusCache$getSubscriptionStatusInternal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.model.subscription.SubscriptionStatusCache", f = "SubscriptionStatusCache.kt", l = {BR.hideEndMargin, 69, 88, 101}, m = "getSubscriptionStatusInternal")
    public static final class C38281 extends c {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C38281(Continuation<? super C38281> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubscriptionStatusCache.this.getSubscriptionStatusInternal(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.model.subscription.SubscriptionStatusCache$resetCache$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.model.subscription.SubscriptionStatusCache", f = "SubscriptionStatusCache.kt", l = {BR.hideEndMargin}, m = "resetCache")
    public static final class C38291 extends c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C38291(Continuation<? super C38291> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubscriptionStatusCache.this.resetCache(this);
        }
    }

    private SubscriptionStatusCache() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005a, code lost:
    
        if (r4 == r7) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchFromServer(p243lb.b r5, boolean r6, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.responses.SubscriptionStatus> r7) {
        /*
            r4 = this;
            boolean r5 = r7 instanceof com.apple.android.music.model.subscription.SubscriptionStatusCache.AnonymousClass1
            if (r5 == 0) goto L13
            r5 = r7
            com.apple.android.music.model.subscription.SubscriptionStatusCache$fetchFromServer$1 r5 = (com.apple.android.music.model.subscription.SubscriptionStatusCache.AnonymousClass1) r5
            int r0 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r5.label = r0
            goto L18
        L13:
            com.apple.android.music.model.subscription.SubscriptionStatusCache$fetchFromServer$1 r5 = new com.apple.android.music.model.subscription.SubscriptionStatusCache$fetchFromServer$1
            r5.<init>(r7)
        L18:
            java.lang.Object r4 = r5.result
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r5.label
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L39
            if (r0 == r3) goto L35
            if (r0 != r1) goto L2d
            p020ai.r.b(r4)     // Catch: java.lang.Exception -> L2b
            goto L5d
        L2b:
            r4 = move-exception
            goto L60
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            p020ai.r.b(r4)     // Catch: java.lang.Exception -> L2b
            goto L4c
        L39:
            p020ai.r.b(r4)
            if (r6 == 0) goto L4f
            r5.label = r3     // Catch: java.lang.Exception -> L2b
            zb.n r4 = new zb.n     // Catch: java.lang.Exception -> L2b
            r4.<init>(r3, r2)     // Catch: java.lang.Exception -> L2b
            java.lang.Object r4 = Pb.e.b(r4, r5)     // Catch: java.lang.Exception -> L2b
            if (r4 != r7) goto L4c
            goto L5c
        L4c:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r4 = (com.apple.android.music.storeapi.model.responses.SubscriptionStatus) r4     // Catch: java.lang.Exception -> L2b
            return r4
        L4f:
            r5.label = r1     // Catch: java.lang.Exception -> L2b
            zb.m r4 = new zb.m     // Catch: java.lang.Exception -> L2b
            r4.<init>(r3, r2)     // Catch: java.lang.Exception -> L2b
            java.lang.Object r4 = Pb.e.b(r4, r5)     // Catch: java.lang.Exception -> L2b
            if (r4 != r7) goto L5d
        L5c:
            return r7
        L5d:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r4 = (com.apple.android.music.storeapi.model.responses.SubscriptionStatus) r4     // Catch: java.lang.Exception -> L2b
            return r4
        L60:
            r4.getMessage()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.model.subscription.SubscriptionStatusCache.fetchFromServer(lb.b, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final int getBAG_REFRESH_INTERVAL() {
        BagConfig bagConfigB = C1151a.b();
        return bagConfigB != null ? bagConfigB.getSubscriptionStatusRefreshIntervalInSeconds() : DEFAULT_REFRESH_INTERVAL;
    }

    public static /* synthetic */ Object getSubscriptionStatus$default(SubscriptionStatusCache subscriptionStatusCache, SubscriptionStatusSource subscriptionStatusSource, boolean z10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            subscriptionStatusSource = SubscriptionStatusSource.SUBSCRIPTION_STATUS_FROM_CACHE;
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return subscriptionStatusCache.getSubscriptionStatus(subscriptionStatusSource, z10, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:39:0x00ad A[Catch: all -> 0x0038, TRY_LEAVE, TryCatch #1 {all -> 0x0038, blocks: (B:15:0x0033, B:53:0x00de, B:55:0x00e2, B:56:0x00e7, B:22:0x0049, B:67:0x0116, B:69:0x011a, B:70:0x011f, B:25:0x0054, B:37:0x00a9, B:39:0x00ad), top: B:79:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e2 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:15:0x0033, B:53:0x00de, B:55:0x00e2, B:56:0x00e7, B:22:0x0049, B:67:0x0116, B:69:0x011a, B:70:0x011f, B:25:0x0054, B:37:0x00a9, B:39:0x00ad), top: B:79:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e7 A[Catch: all -> 0x0038, TRY_LEAVE, TryCatch #1 {all -> 0x0038, blocks: (B:15:0x0033, B:53:0x00de, B:55:0x00e2, B:56:0x00e7, B:22:0x0049, B:67:0x0116, B:69:0x011a, B:70:0x011f, B:25:0x0054, B:37:0x00a9, B:39:0x00ad), top: B:79:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x011a A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:15:0x0033, B:53:0x00de, B:55:0x00e2, B:56:0x00e7, B:22:0x0049, B:67:0x0116, B:69:0x011a, B:70:0x011f, B:25:0x0054, B:37:0x00a9, B:39:0x00ad), top: B:79:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x011f A[Catch: all -> 0x0038, TRY_LEAVE, TryCatch #1 {all -> 0x0038, blocks: (B:15:0x0033, B:53:0x00de, B:55:0x00e2, B:56:0x00e7, B:22:0x0049, B:67:0x0116, B:69:0x011a, B:70:0x011f, B:25:0x0054, B:37:0x00a9, B:39:0x00ad), top: B:79:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v4, types: [com.apple.android.music.model.subscription.SubscriptionStatusCache] */
    /* JADX WARN: Type inference failed for: r13v5, types: [com.apple.android.music.model.subscription.SubscriptionStatusCache] */
    /* JADX WARN: Type inference failed for: r13v6, types: [com.apple.android.music.model.subscription.SubscriptionStatusCache] */
    /* JADX WARN: Type inference failed for: r14v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v1, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object getSubscriptionStatusInternal(b bVar, SubscriptionStatusSource subscriptionStatusSource, boolean z10, Continuation<? super SubscriptionStatus> continuation) throws Throwable {
        C38281 c38281;
        a aVar;
        ?? r14;
        a aVar2;
        long j10;
        a aVar3;
        long j11;
        a aVar4;
        long j12;
        SubscriptionStatus subscriptionStatus;
        SubscriptionStatus subscriptionStatus2;
        SubscriptionStatus subscriptionStatus3;
        if (continuation instanceof C38281) {
            c38281 = (C38281) continuation;
            int i10 = c38281.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c38281.label = i10 - Integer.MIN_VALUE;
            } else {
                c38281 = new C38281(continuation);
            }
        } else {
            c38281 = new C38281(continuation);
        }
        Object obj = c38281.result;
        p129fi.a aVar5 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c38281.label;
        try {
            try {
                if (i11 == 0) {
                    r.b(obj);
                    aVar = mutex;
                    c38281.L$0 = bVar;
                    c38281.L$1 = subscriptionStatusSource;
                    c38281.L$2 = aVar;
                    c38281.Z$0 = z10;
                    c38281.label = 1;
                    r14 = z10;
                    if (aVar.a(c38281) != aVar5) {
                    }
                    return aVar5;
                }
                if (i11 != 1) {
                    if (i11 == 2) {
                        j12 = c38281.J$0;
                        aVar4 = (a) c38281.L$0;
                        r.b(obj);
                        subscriptionStatus = (SubscriptionStatus) obj;
                        if (subscriptionStatus != null) {
                            cachedStatus = subscriptionStatus;
                            lastCheckTimeSeconds = j12;
                        } else {
                            subscriptionStatus = null;
                        }
                        aVar4.b(null);
                        return subscriptionStatus;
                    }
                    if (i11 == 3) {
                        j10 = c38281.J$0;
                        aVar2 = (a) c38281.L$0;
                        r.b(obj);
                        subscriptionStatus2 = (SubscriptionStatus) obj;
                        if (subscriptionStatus2 != null) {
                            cachedStatus = subscriptionStatus2;
                            lastCheckTimeSeconds = j10;
                        } else {
                            subscriptionStatus2 = cachedStatus;
                        }
                        aVar2.b(null);
                        return subscriptionStatus2;
                    }
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j11 = c38281.J$0;
                    aVar3 = (a) c38281.L$0;
                    r.b(obj);
                    subscriptionStatus3 = (SubscriptionStatus) obj;
                    if (subscriptionStatus3 != null) {
                        cachedStatus = subscriptionStatus3;
                        lastCheckTimeSeconds = j11;
                    } else {
                        subscriptionStatus3 = cachedStatus;
                    }
                    aVar3.b(null);
                    return subscriptionStatus3;
                }
                boolean z11 = c38281.Z$0;
                a aVar6 = (a) c38281.L$2;
                subscriptionStatusSource = (SubscriptionStatusSource) c38281.L$1;
                b bVar2 = (b) c38281.L$0;
                r.b(obj);
                aVar = aVar6;
                bVar = bVar2;
                r14 = z11;
                long jCurrentTimeMillis = System.currentTimeMillis() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                Objects.toString(subscriptionStatusSource);
                if (cachedStatus == null) {
                    ?? r13 = INSTANCE;
                    c38281.L$0 = aVar;
                    c38281.L$1 = null;
                    c38281.L$2 = null;
                    c38281.J$0 = jCurrentTimeMillis;
                    c38281.label = 2;
                    Object objFetchFromServer = r13.fetchFromServer(bVar, r14, c38281);
                    if (objFetchFromServer != aVar5) {
                        aVar4 = aVar;
                        obj = objFetchFromServer;
                        j12 = jCurrentTimeMillis;
                        subscriptionStatus = (SubscriptionStatus) obj;
                        if (subscriptionStatus != null) {
                            cachedStatus = subscriptionStatus;
                            lastCheckTimeSeconds = j12;
                        } else {
                            subscriptionStatus = null;
                        }
                        aVar4.b(null);
                        return subscriptionStatus;
                    }
                } else {
                    int i12 = WhenMappings.$EnumSwitchMapping$0[subscriptionStatusSource.ordinal()];
                    if (i12 == 1) {
                        long j13 = jCurrentTimeMillis - lastCheckTimeSeconds;
                        ?? r15 = INSTANCE;
                        if (j13 < r15.getBAG_REFRESH_INTERVAL()) {
                            SubscriptionStatus subscriptionStatus4 = cachedStatus;
                            aVar.b(null);
                            return subscriptionStatus4;
                        }
                        c38281.L$0 = aVar;
                        c38281.L$1 = null;
                        c38281.L$2 = null;
                        c38281.J$0 = jCurrentTimeMillis;
                        c38281.label = 3;
                        Object objFetchFromServer2 = r15.fetchFromServer(bVar, r14, c38281);
                        if (objFetchFromServer2 != aVar5) {
                            aVar2 = aVar;
                            obj = objFetchFromServer2;
                            j10 = jCurrentTimeMillis;
                            subscriptionStatus2 = (SubscriptionStatus) obj;
                            if (subscriptionStatus2 != null) {
                                cachedStatus = subscriptionStatus2;
                                lastCheckTimeSeconds = j10;
                            } else {
                                subscriptionStatus2 = cachedStatus;
                            }
                            aVar2.b(null);
                            return subscriptionStatus2;
                        }
                    } else {
                        if (i12 != 2) {
                            throw new n();
                        }
                        ?? r16 = INSTANCE;
                        c38281.L$0 = aVar;
                        c38281.L$1 = null;
                        c38281.L$2 = null;
                        c38281.J$0 = jCurrentTimeMillis;
                        c38281.label = 4;
                        Object objFetchFromServer3 = r16.fetchFromServer(bVar, r14, c38281);
                        if (objFetchFromServer3 != aVar5) {
                            aVar3 = aVar;
                            obj = objFetchFromServer3;
                            j11 = jCurrentTimeMillis;
                            subscriptionStatus3 = (SubscriptionStatus) obj;
                            if (subscriptionStatus3 != null) {
                                cachedStatus = subscriptionStatus3;
                                lastCheckTimeSeconds = j11;
                            } else {
                                subscriptionStatus3 = cachedStatus;
                            }
                            aVar3.b(null);
                            return subscriptionStatus3;
                        }
                    }
                }
                return aVar5;
            } catch (Throwable th2) {
                z10 = aVar;
                th = th2;
                z10.b(null);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static /* synthetic */ Object getSubscriptionStatusInternal$default(SubscriptionStatusCache subscriptionStatusCache, b bVar, SubscriptionStatusSource subscriptionStatusSource, boolean z10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            subscriptionStatusSource = SubscriptionStatusSource.SUBSCRIPTION_STATUS_FROM_CACHE;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return subscriptionStatusCache.getSubscriptionStatusInternal(bVar, subscriptionStatusSource, z10, continuation);
    }

    public final Object getSubscriptionStatus(SubscriptionStatusSource subscriptionStatusSource, boolean z10, Continuation<? super SubscriptionStatus> continuation) {
        return getSubscriptionStatusInternal(v.e(), subscriptionStatusSource, z10, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object resetCache(Continuation<? super Unit> continuation) {
        C38291 c38291;
        a aVar;
        if (continuation instanceof C38291) {
            c38291 = (C38291) continuation;
            int i10 = c38291.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c38291.label = i10 - Integer.MIN_VALUE;
            } else {
                c38291 = new C38291(continuation);
            }
        } else {
            c38291 = new C38291(continuation);
        }
        Object obj = c38291.result;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c38291.label;
        if (i11 == 0) {
            r.b(obj);
            a aVar3 = mutex;
            c38291.L$0 = aVar3;
            c38291.label = 1;
            if (aVar3.a(c38291) == aVar2) {
                return aVar2;
            }
            aVar = aVar3;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (a) c38291.L$0;
            r.b(obj);
        }
        try {
            cachedStatus = null;
            lastCheckTimeSeconds = 0L;
            return Unit.f62964a;
        } finally {
            aVar.b(null);
        }
    }
}
