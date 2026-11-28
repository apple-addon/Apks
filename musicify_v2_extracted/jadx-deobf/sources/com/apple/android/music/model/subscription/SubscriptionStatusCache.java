package com.apple.android.music.model.subscription;

import ai.C8537n;
import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import lb.C20307b;
import p067D1.C0767v;
import p150H.C1787a;
import p326Pb.C4603e;
import p537Zj.C8349d;
import p537Zj.InterfaceC8346a;
import p679hi.InterfaceC18961a;
import p994zb.C25785m;
import p994zb.C25786n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001%B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J&\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006&"}, m26487d2 = {"Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;", "", "<init>", "()V", "Llb/b;", "storeApi", "Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;", "source", "", "forceServerRefresh", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "getSubscriptionStatusInternal", "(Llb/b;Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchFromServer", "(Llb/b;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "resetCache", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSubscriptionStatus", "(Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "TAG", "Ljava/lang/String;", "", "DEFAULT_REFRESH_INTERVAL", "I", "cachedStatus", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "", "lastCheckTimeSeconds", "J", "LZj/a;", "mutex", "LZj/a;", "getBAG_REFRESH_INTERVAL", "()I", "BAG_REFRESH_INTERVAL", "SubscriptionStatusSource", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SubscriptionStatusCache {
    private static final int DEFAULT_REFRESH_INTERVAL = 86400;
    private static final String TAG = "SubscriptionStatusCache";
    private static SubscriptionStatus cachedStatus;
    private static long lastCheckTimeSeconds;
    public static final SubscriptionStatusCache INSTANCE = new SubscriptionStatusCache();
    private static final InterfaceC8346a mutex = C8349d.m10877a();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;", "", "<init>", "(Ljava/lang/String;I)V", "SUBSCRIPTION_STATUS_FROM_CACHE", "SUBSCRIPTION_STATUS_FROM_SERVER", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum SubscriptionStatusSource {
        SUBSCRIPTION_STATUS_FROM_CACHE,
        SUBSCRIPTION_STATUS_FROM_SERVER;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        public static InterfaceC18961a<SubscriptionStatusSource> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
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

    /* JADX INFO: renamed from: com.apple.android.music.model.subscription.SubscriptionStatusCache$fetchFromServer$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.model.subscription.SubscriptionStatusCache", m24904f = "SubscriptionStatusCache.kt", m24905l = {122, 124}, m24906m = "fetchFromServer")
    public static final class C133761 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C133761(Continuation<? super C133761> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubscriptionStatusCache.this.fetchFromServer(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.model.subscription.SubscriptionStatusCache$getSubscriptionStatusInternal$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.model.subscription.SubscriptionStatusCache", m24904f = "SubscriptionStatusCache.kt", m24905l = {C13449BR.hideEndMargin, 69, 88, 101}, m24906m = "getSubscriptionStatusInternal")
    public static final class C133771 extends AbstractC18775c {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C133771(Continuation<? super C133771> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubscriptionStatusCache.this.getSubscriptionStatusInternal(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.model.subscription.SubscriptionStatusCache$resetCache$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.model.subscription.SubscriptionStatusCache", m24904f = "SubscriptionStatusCache.kt", m24905l = {C13449BR.hideEndMargin}, m24906m = "resetCache")
    public static final class C133781 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C133781(Continuation<? super C133781> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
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
    */
    public final Object fetchFromServer(C20307b c20307b, boolean z10, Continuation<? super SubscriptionStatus> continuation) {
        C133761 c133761;
        if (continuation instanceof C133761) {
            c133761 = (C133761) continuation;
            int i10 = c133761.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c133761.label = i10 - Integer.MIN_VALUE;
            } else {
                c133761 = new C133761(continuation);
            }
        } else {
            c133761 = new C133761(continuation);
        }
        Object objM6901b = c133761.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c133761.label;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    C8541r.m11034b(objM6901b);
                    return (SubscriptionStatus) objM6901b;
                }
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM6901b);
                return (SubscriptionStatus) objM6901b;
            }
            C8541r.m11034b(objM6901b);
            if (z10) {
                c133761.label = 1;
                objM6901b = C4603e.m6901b(new C25786n(1, null), c133761);
                if (objM6901b == enumC18475a) {
                }
                return (SubscriptionStatus) objM6901b;
            }
            c133761.label = 2;
            objM6901b = C4603e.m6901b(new C25785m(1, null), c133761);
            return enumC18475a;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    private final int getBAG_REFRESH_INTERVAL() {
        BagConfig bagConfigM3016b = C1787a.m3016b();
        return bagConfigM3016b != null ? bagConfigM3016b.getSubscriptionStatusRefreshIntervalInSeconds() : DEFAULT_REFRESH_INTERVAL;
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
    public final Object getSubscriptionStatusInternal(C20307b c20307b, SubscriptionStatusSource subscriptionStatusSource, boolean z10, Continuation<? super SubscriptionStatus> continuation) throws Throwable {
        C133771 c133771;
        InterfaceC8346a interfaceC8346a;
        ?? r14;
        InterfaceC8346a interfaceC8346a2;
        long j10;
        InterfaceC8346a interfaceC8346a3;
        long j11;
        InterfaceC8346a interfaceC8346a4;
        long j12;
        SubscriptionStatus subscriptionStatus;
        SubscriptionStatus subscriptionStatus2;
        SubscriptionStatus subscriptionStatus3;
        if (continuation instanceof C133771) {
            c133771 = (C133771) continuation;
            int i10 = c133771.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c133771.label = i10 - Integer.MIN_VALUE;
            } else {
                c133771 = new C133771(continuation);
            }
        } else {
            c133771 = new C133771(continuation);
        }
        Object obj = c133771.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c133771.label;
        try {
            try {
                if (i11 == 0) {
                    C8541r.m11034b(obj);
                    interfaceC8346a = mutex;
                    c133771.L$0 = c20307b;
                    c133771.L$1 = subscriptionStatusSource;
                    c133771.L$2 = interfaceC8346a;
                    c133771.Z$0 = z10;
                    c133771.label = 1;
                    r14 = z10;
                    if (interfaceC8346a.mo10873a(c133771) != enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i11 != 1) {
                    if (i11 == 2) {
                        j12 = c133771.J$0;
                        interfaceC8346a4 = (InterfaceC8346a) c133771.L$0;
                        C8541r.m11034b(obj);
                        subscriptionStatus = (SubscriptionStatus) obj;
                        if (subscriptionStatus != null) {
                            cachedStatus = subscriptionStatus;
                            lastCheckTimeSeconds = j12;
                        } else {
                            subscriptionStatus = null;
                        }
                        interfaceC8346a4.mo10874b(null);
                        return subscriptionStatus;
                    }
                    if (i11 == 3) {
                        j10 = c133771.J$0;
                        interfaceC8346a2 = (InterfaceC8346a) c133771.L$0;
                        C8541r.m11034b(obj);
                        subscriptionStatus2 = (SubscriptionStatus) obj;
                        if (subscriptionStatus2 != null) {
                            cachedStatus = subscriptionStatus2;
                            lastCheckTimeSeconds = j10;
                        } else {
                            subscriptionStatus2 = cachedStatus;
                        }
                        interfaceC8346a2.mo10874b(null);
                        return subscriptionStatus2;
                    }
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j11 = c133771.J$0;
                    interfaceC8346a3 = (InterfaceC8346a) c133771.L$0;
                    C8541r.m11034b(obj);
                    subscriptionStatus3 = (SubscriptionStatus) obj;
                    if (subscriptionStatus3 != null) {
                        cachedStatus = subscriptionStatus3;
                        lastCheckTimeSeconds = j11;
                    } else {
                        subscriptionStatus3 = cachedStatus;
                    }
                    interfaceC8346a3.mo10874b(null);
                    return subscriptionStatus3;
                }
                boolean z11 = c133771.Z$0;
                InterfaceC8346a interfaceC8346a5 = (InterfaceC8346a) c133771.L$2;
                subscriptionStatusSource = (SubscriptionStatusSource) c133771.L$1;
                C20307b c20307b2 = (C20307b) c133771.L$0;
                C8541r.m11034b(obj);
                interfaceC8346a = interfaceC8346a5;
                c20307b = c20307b2;
                r14 = z11;
                long jCurrentTimeMillis = System.currentTimeMillis() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                Objects.toString(subscriptionStatusSource);
                if (cachedStatus == null) {
                    ?? r13 = INSTANCE;
                    c133771.L$0 = interfaceC8346a;
                    c133771.L$1 = null;
                    c133771.L$2 = null;
                    c133771.J$0 = jCurrentTimeMillis;
                    c133771.label = 2;
                    Object objFetchFromServer = r13.fetchFromServer(c20307b, r14, c133771);
                    if (objFetchFromServer != enumC18475a) {
                        interfaceC8346a4 = interfaceC8346a;
                        obj = objFetchFromServer;
                        j12 = jCurrentTimeMillis;
                        subscriptionStatus = (SubscriptionStatus) obj;
                        if (subscriptionStatus != null) {
                            cachedStatus = subscriptionStatus;
                            lastCheckTimeSeconds = j12;
                        } else {
                            subscriptionStatus = null;
                        }
                        interfaceC8346a4.mo10874b(null);
                        return subscriptionStatus;
                    }
                } else {
                    int i12 = WhenMappings.$EnumSwitchMapping$0[subscriptionStatusSource.ordinal()];
                    if (i12 == 1) {
                        long j13 = jCurrentTimeMillis - lastCheckTimeSeconds;
                        ?? r15 = INSTANCE;
                        if (j13 < r15.getBAG_REFRESH_INTERVAL()) {
                            SubscriptionStatus subscriptionStatus4 = cachedStatus;
                            interfaceC8346a.mo10874b(null);
                            return subscriptionStatus4;
                        }
                        c133771.L$0 = interfaceC8346a;
                        c133771.L$1 = null;
                        c133771.L$2 = null;
                        c133771.J$0 = jCurrentTimeMillis;
                        c133771.label = 3;
                        Object objFetchFromServer2 = r15.fetchFromServer(c20307b, r14, c133771);
                        if (objFetchFromServer2 != enumC18475a) {
                            interfaceC8346a2 = interfaceC8346a;
                            obj = objFetchFromServer2;
                            j10 = jCurrentTimeMillis;
                            subscriptionStatus2 = (SubscriptionStatus) obj;
                            if (subscriptionStatus2 != null) {
                                cachedStatus = subscriptionStatus2;
                                lastCheckTimeSeconds = j10;
                            } else {
                                subscriptionStatus2 = cachedStatus;
                            }
                            interfaceC8346a2.mo10874b(null);
                            return subscriptionStatus2;
                        }
                    } else {
                        if (i12 != 2) {
                            throw new C8537n();
                        }
                        ?? r16 = INSTANCE;
                        c133771.L$0 = interfaceC8346a;
                        c133771.L$1 = null;
                        c133771.L$2 = null;
                        c133771.J$0 = jCurrentTimeMillis;
                        c133771.label = 4;
                        Object objFetchFromServer3 = r16.fetchFromServer(c20307b, r14, c133771);
                        if (objFetchFromServer3 != enumC18475a) {
                            interfaceC8346a3 = interfaceC8346a;
                            obj = objFetchFromServer3;
                            j11 = jCurrentTimeMillis;
                            subscriptionStatus3 = (SubscriptionStatus) obj;
                            if (subscriptionStatus3 != null) {
                                cachedStatus = subscriptionStatus3;
                                lastCheckTimeSeconds = j11;
                            } else {
                                subscriptionStatus3 = cachedStatus;
                            }
                            interfaceC8346a3.mo10874b(null);
                            return subscriptionStatus3;
                        }
                    }
                }
                return enumC18475a;
            } catch (Throwable th2) {
                z10 = interfaceC8346a;
                th = th2;
                z10.mo10874b(null);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static /* synthetic */ Object getSubscriptionStatusInternal$default(SubscriptionStatusCache subscriptionStatusCache, C20307b c20307b, SubscriptionStatusSource subscriptionStatusSource, boolean z10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            subscriptionStatusSource = SubscriptionStatusSource.SUBSCRIPTION_STATUS_FROM_CACHE;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return subscriptionStatusCache.getSubscriptionStatusInternal(c20307b, subscriptionStatusSource, z10, continuation);
    }

    public final Object getSubscriptionStatus(SubscriptionStatusSource subscriptionStatusSource, boolean z10, Continuation<? super SubscriptionStatus> continuation) {
        return getSubscriptionStatusInternal(C0767v.m1394e(), subscriptionStatusSource, z10, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object resetCache(Continuation<? super Unit> continuation) {
        C133781 c133781;
        InterfaceC8346a interfaceC8346a;
        if (continuation instanceof C133781) {
            c133781 = (C133781) continuation;
            int i10 = c133781.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c133781.label = i10 - Integer.MIN_VALUE;
            } else {
                c133781 = new C133781(continuation);
            }
        } else {
            c133781 = new C133781(continuation);
        }
        Object obj = c133781.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c133781.label;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            InterfaceC8346a interfaceC8346a2 = mutex;
            c133781.L$0 = interfaceC8346a2;
            c133781.label = 1;
            if (interfaceC8346a2.mo10873a(c133781) == enumC18475a) {
                return enumC18475a;
            }
            interfaceC8346a = interfaceC8346a2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC8346a = (InterfaceC8346a) c133781.L$0;
            C8541r.m11034b(obj);
        }
        try {
            cachedStatus = null;
            lastCheckTimeSeconds = 0L;
            return Unit.f64582a;
        } finally {
            interfaceC8346a.mo10874b(null);
        }
    }
}
