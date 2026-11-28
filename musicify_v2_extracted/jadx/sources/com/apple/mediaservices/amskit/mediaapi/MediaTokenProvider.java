package com.apple.mediaservices.amskit.mediaapi;

import N5.b0;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.accounts.AccountProvider;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bindings.BagService;
import com.apple.mediaservices.amskit.bindings.BundleInfoWrapper;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.MediaTokenRefreshProperties;
import com.apple.mediaservices.amskit.bindings.MediaTokenRefreshPropertiesGuaranteedTask;
import com.apple.mediaservices.amskit.bindings.NetworkMediaTokenProvider;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p020ai.r;
import p129fi.a;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC2824d
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;", "", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;)V", "load", "Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;", "profile", "", "profileVersion", "bundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaTokenProvider {
    private final AMSKit amsKit;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider$load$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider", f = "MediaTokenProvider.kt", l = {45, 51, 54}, m = "load")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaTokenProvider.this.load(null, null, null, this);
        }
    }

    public MediaTokenProvider(AMSKit amsKit) {
        l.g(amsKit, "amsKit");
        this.amsKit = amsKit;
    }

    public static /* synthetic */ Object load$default(MediaTokenProvider mediaTokenProvider, String str, String str2, AndroidBundleInfo androidBundleInfo, Continuation continuation, int i10, Object obj) throws AMSException {
        if ((i10 & 4) != 0) {
            androidBundleInfo = mediaTokenProvider.amsKit.getBundleInfo();
        }
        return mediaTokenProvider.load(str, str2, androidBundleInfo, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [com.apple.mediaservices.amskit.bindings.MediaTokenProvider, org.bytedeco.javacpp.Pointer] */
    /* JADX WARN: Type inference failed for: r13v5, types: [com.apple.mediaservices.amskit.bindings.MediaTokenTask, com.apple.mediaservices.amskit.bindings.Task] */
    public final Object load(String str, String str2, AndroidBundleInfo androidBundleInfo, Continuation<? super MediaToken> continuation) throws AMSException {
        AnonymousClass1 anonymousClass1;
        Throwable th2;
        ?? r10;
        AutoCloseable autoCloseableMake;
        ?? r11;
        BagService bagService;
        AutoCloseable autoCloseable;
        BagService bagService2;
        com.apple.mediaservices.amskit.bindings.MediaToken mediaToken;
        com.apple.mediaservices.amskit.bindings.MediaToken mediaToken2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object localMediaAccount = anonymousClass1.result;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        try {
            if (i11 == 0) {
                r.b(localMediaAccount);
                Session sessionOrThrow = this.amsKit.getSessionOrThrow();
                BagService bagService3 = new BagService(sessionOrThrow, str, str2, BundleInfoWrapper.INSTANCE.invoke(androidBundleInfo));
                autoCloseableMake = NetworkMediaTokenProvider.make(sessionOrThrow, bagService3);
                AccountProvider accountProvider = new AccountProvider(this.amsKit);
                String identifier = androidBundleInfo.getIdentifier();
                l.f(identifier, "getIdentifier(...)");
                anonymousClass1.L$0 = bagService3;
                anonymousClass1.L$1 = autoCloseableMake;
                anonymousClass1.L$2 = autoCloseableMake;
                anonymousClass1.label = 1;
                localMediaAccount = accountProvider.getLocalMediaAccount(identifier, anonymousClass1);
                if (localMediaAccount != aVar) {
                    r11 = autoCloseableMake;
                    bagService = bagService3;
                }
                return aVar;
            }
            if (i11 != 1) {
                if (i11 == 2) {
                    autoCloseable = (AutoCloseable) anonymousClass1.L$1;
                    bagService2 = (BagService) anonymousClass1.L$0;
                    try {
                        r.b(localMediaAccount);
                        autoCloseable = autoCloseable;
                        mediaToken = (com.apple.mediaservices.amskit.bindings.MediaToken) ((Expected) localMediaAccount).getOrThrow();
                        b0.b(autoCloseable, null);
                        MediaTokenRefreshPropertiesGuaranteedTask mediaTokenRefreshPropertiesGuaranteedTaskMake = MediaTokenRefreshProperties.make(bagService2);
                        anonymousClass1.L$0 = mediaToken;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.label = 3;
                        localMediaAccount = mediaTokenRefreshPropertiesGuaranteedTaskMake.await(null, anonymousClass1);
                        if (localMediaAccount != aVar) {
                            mediaToken2 = mediaToken;
                        }
                        return aVar;
                    } catch (Throwable th3) {
                        th2 = th3;
                        r10 = autoCloseable;
                        try {
                            throw th2;
                        } catch (Throwable th4) {
                            b0.b(r10, th2);
                            throw th4;
                        }
                    }
                }
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mediaToken2 = (com.apple.mediaservices.amskit.bindings.MediaToken) anonymousClass1.L$0;
                r.b(localMediaAccount);
                MediaTokenRefreshProperties mediaTokenRefreshProperties = (MediaTokenRefreshProperties) localMediaAccount;
                l.d(mediaToken2);
                l.d(mediaTokenRefreshProperties);
                return new MediaToken(mediaToken2, mediaTokenRefreshProperties);
            }
            com.apple.mediaservices.amskit.bindings.MediaTokenProvider mediaTokenProvider = (com.apple.mediaservices.amskit.bindings.MediaTokenProvider) anonymousClass1.L$2;
            autoCloseableMake = (AutoCloseable) anonymousClass1.L$1;
            bagService = (BagService) anonymousClass1.L$0;
            r.b(localMediaAccount);
            r11 = mediaTokenProvider;
            MediaAccount mediaAccount = (MediaAccount) ((Expected) localMediaAccount).getOrThrow();
            if (mediaAccount == null) {
                throw new AMSException(AMSException.ErrorCode.noAccount, AMSException.Category.Accounts, "no account found", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null);
            }
            ?? Load = r11.load(mediaAccount.getInternal());
            anonymousClass1.L$0 = bagService;
            anonymousClass1.L$1 = autoCloseableMake;
            anonymousClass1.L$2 = null;
            anonymousClass1.label = 2;
            localMediaAccount = Load.await(r11, anonymousClass1);
            if (localMediaAccount != aVar) {
                autoCloseable = autoCloseableMake;
                bagService2 = bagService;
                mediaToken = (com.apple.mediaservices.amskit.bindings.MediaToken) ((Expected) localMediaAccount).getOrThrow();
                b0.b(autoCloseable, null);
                MediaTokenRefreshPropertiesGuaranteedTask mediaTokenRefreshPropertiesGuaranteedTaskMake2 = MediaTokenRefreshProperties.make(bagService2);
                anonymousClass1.L$0 = mediaToken;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 3;
                localMediaAccount = mediaTokenRefreshPropertiesGuaranteedTaskMake2.await(null, anonymousClass1);
                if (localMediaAccount != aVar) {
                    mediaToken2 = mediaToken;
                    MediaTokenRefreshProperties mediaTokenRefreshProperties2 = (MediaTokenRefreshProperties) localMediaAccount;
                    l.d(mediaToken2);
                    l.d(mediaTokenRefreshProperties2);
                    return new MediaToken(mediaToken2, mediaTokenRefreshProperties2);
                }
            }
            return aVar;
        } catch (Throwable th5) {
            th2 = th5;
            r10 = str;
        }
    }
}
