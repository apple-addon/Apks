package com.apple.mediaservices.amskit.fairplay;

import ai.C8541r;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.accounts.AccountIdentity;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bag.BagImpl;
import com.apple.mediaservices.amskit.bindings.BundleInfoWrapper;
import com.apple.mediaservices.amskit.bindings.DataBuffer;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.OTPResponseTask;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask;
import fi.EnumC18475a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p212K.C2991Z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ>\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J>\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\b2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u001f\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u001c\u0010&\u001a\n #*\u0004\u0018\u00010\"0\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/fairplay/AnisetteProvider;", "Lcom/apple/mediaservices/amskit/fairplay/IAnisetteProvider;", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;)V", "Lai/z;", AccountProperties.DSID, "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$OTPResponse;", "request-4PLdz1A", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "request", "", "sim", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "identity", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;", "type", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "", "synchronize", "([BLcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "spim", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "account", "provisioning", "([BLcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eraseProvisioning-4PLdz1A", "eraseProvisioning", "Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;", "kotlin.jvm.PlatformType", "getNative", "()Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;", "native", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AnisetteProvider implements IAnisetteProvider {
    private final AMSKit amsKit;

    public AnisetteProvider(AMSKit amsKit) {
        C19981l.m26525g(amsKit, "amsKit");
        this.amsKit = amsKit;
    }

    private final com.apple.mediaservices.amskit.bindings.IAnisetteProvider getNative() {
        return this.amsKit.getAnisetteProvider$AMSKit_fullRelease();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final INativeAnisetteProvider.OTPResponse request_4PLdz1A$lambda$0(com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.OTPResponse oTPResponse) {
        return new INativeAnisetteProvider.OTPResponse(oTPResponse.mid().getData(), oTPResponse.otp().getData());
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IAnisetteProvider
    /* JADX INFO: renamed from: eraseProvisioning-4PLdz1A, reason: not valid java name */
    public Object mo32520eraseProvisioning4PLdz1A(long j10, Continuation<? super Expected<Unit>> continuation) {
        return getNative().eraseProvisioningNormally(j10).await(getNative(), continuation);
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IAnisetteProvider
    public Object provisioning(byte[] bArr, MediaAccount mediaAccount, EncodeHTTPRequestTask.AnisetteType anisetteType, Bag bag, AndroidBundleInfo androidBundleInfo, Continuation<? super Expected<Unit>> continuation) {
        com.apple.mediaservices.amskit.bindings.IAnisetteProvider iAnisetteProvider = getNative();
        Session sessionOrThrow = this.amsKit.getSessionOrThrow();
        DataBuffer dataBuffer = new DataBuffer(bArr);
        MediaAccountAdaptor internal = mediaAccount.getInternal();
        byte value = anisetteType.getValue();
        C19981l.m26523e(bag, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagImpl");
        return iAnisetteProvider.provisionNormally(sessionOrThrow, dataBuffer, internal, value, ((BagImpl) bag).getBag(), BundleInfoWrapper.INSTANCE.invoke(androidBundleInfo)).await(getNative(), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.fairplay.IAnisetteProvider
    /* JADX INFO: renamed from: request-4PLdz1A, reason: not valid java name */
    public Object mo32521request4PLdz1A(long j10, Continuation<? super Expected<INativeAnisetteProvider.OTPResponse>> continuation) {
        AnisetteProvider$request$1 anisetteProvider$request$1;
        if (continuation instanceof AnisetteProvider$request$1) {
            anisetteProvider$request$1 = (AnisetteProvider$request$1) continuation;
            int i10 = anisetteProvider$request$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anisetteProvider$request$1.label = i10 - Integer.MIN_VALUE;
            } else {
                anisetteProvider$request$1 = new AnisetteProvider$request$1(this, continuation);
            }
        } else {
            anisetteProvider$request$1 = new AnisetteProvider$request$1(this, continuation);
        }
        Object objAwait = anisetteProvider$request$1.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = anisetteProvider$request$1.label;
        if (i11 == 0) {
            C8541r.m11034b(objAwait);
            OTPResponseTask oTPResponseTaskRequestNormally = getNative().requestNormally(j10);
            com.apple.mediaservices.amskit.bindings.IAnisetteProvider iAnisetteProvider = getNative();
            anisetteProvider$request$1.label = 1;
            objAwait = oTPResponseTaskRequestNormally.await(iAnisetteProvider, anisetteProvider$request$1);
            if (objAwait == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objAwait);
        }
        return ExpectedKt.map((Expected) objAwait, new C2991Z0(3));
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IAnisetteProvider
    public Object synchronize(byte[] bArr, AccountIdentity accountIdentity, EncodeHTTPRequestTask.AnisetteType anisetteType, Bag bag, AndroidBundleInfo androidBundleInfo, Continuation<? super Expected<Unit>> continuation) {
        com.apple.mediaservices.amskit.bindings.IAnisetteProvider iAnisetteProvider = getNative();
        Session sessionOrThrow = this.amsKit.getSessionOrThrow();
        DataBuffer dataBuffer = new DataBuffer(bArr);
        AccountIdentityImpl accountIdentityImpl = accountIdentity.getNative();
        byte value = anisetteType.getValue();
        C19981l.m26523e(bag, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagImpl");
        return iAnisetteProvider.synchronizeNormally(sessionOrThrow, dataBuffer, accountIdentityImpl, value, ((BagImpl) bag).getBag(), BundleInfoWrapper.INSTANCE.invoke(androidBundleInfo)).await(getNative(), continuation);
    }
}
