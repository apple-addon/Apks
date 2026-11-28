package com.apple.android.music.foothill.javanative;

import com.apple.android.music.playback.C13449BR;
import kotlin.Metadata;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByPtrPtr;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Platform(include = {"FairPlayPublicJSSign.h", "FairPlayStructuresPublic.h", "FairPlayInterfacePublic.h", "PlatformTypes.h"}, link = {"storeapi"})
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/foothill/javanative/FootHillPublic;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FootHillPublic extends Pointer {
    private static int kFPSAPComplete;
    private static int kFPSAP_UNSET;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static int kFPSAP_V1 = 1;
    private static int kFPSAP_V2 = 2;
    private static int kFPSAP_V2_5 = 3;
    private static int kFPSAP_REMOTE = 100;
    private static int kFPSAP_STORE = 200;
    private static int kFPSAP_STORE_PRIME = C13449BR.isCollaborative;
    private static int kFPSAPMSGNegotiating = 1;
    private static int kFPSAPFailure = -1;
    private static final int kFPJSKeyStorePlatformMac = 1;
    private static final int kFPJSKeyStorePlatformWin = 2;
    private static final int kFPJSKeyStorePlatformAndroid = 5;

    /* JADX INFO: compiled from: MusicApp */
    @Platform(include = {"FairPlayStructuresPublic.h", "FairPlayInterfacePublic.h", "PlatformTypes.h"}, link = {"storeapi"})
    @Namespace("")
    @Metadata(m26486d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\b\u001a\u00020\u00062\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\f\u001a\u00020\u00062\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0086 ¢\u0006\u0004\b\f\u0010\rJ(\u0010\u0010\u001a\u00020\u00062\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0086 ¢\u0006\u0004\b\u0010\u0010\u0011J\u001c\u0010\u0012\u001a\u00020\u00062\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0086 ¢\u0006\u0004\b\u0012\u0010\u0013Jh\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u00062\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u0019H\u0086 ¢\u0006\u0004\b\u001c\u0010\u001dJP\u0010#\u001a\u00020\u00062\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001e\u001a\u00020\u00062\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0006\u0010 \u001a\u00020\u00062\n\b\u0001\u0010!\u001a\u0004\u0018\u00010\u00172\n\b\u0001\u0010\"\u001a\u0004\u0018\u00010\u0019H\u0086 ¢\u0006\u0004\b#\u0010$JH\u0010%\u001a\u00020\u00062\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0006\u0010 \u001a\u00020\u00062\n\b\u0001\u0010!\u001a\u0004\u0018\u00010\u00172\n\b\u0001\u0010\"\u001a\u0004\u0018\u00010\u0019H\u0086 ¢\u0006\u0004\b%\u0010&J(\u0010)\u001a\u00020\u00062\n\b\u0001\u0010'\u001a\u0004\u0018\u00010\u00192\n\b\u0001\u0010(\u001a\u0004\u0018\u00010\u0019H\u0086 ¢\u0006\u0004\b)\u0010*J \u0010.\u001a\u00020\u00062\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b.\u0010/J\u001a\u00102\u001a\u00020\u00062\b\b\u0001\u00101\u001a\u000200H\u0086 ¢\u0006\u0004\b2\u00103J:\u00107\u001a\u00020\u00062\n\b\u0001\u00104\u001a\u0004\u0018\u00010\n2\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u00105\u001a\u0002002\b\b\u0001\u00106\u001a\u00020\u0019H\u0086 ¢\u0006\u0004\b7\u00108J\u0018\u00109\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b9\u0010:J>\u0010@\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00062\b\b\u0001\u0010;\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\u00062\b\b\u0001\u0010>\u001a\u00020=2\b\b\u0001\u0010?\u001a\u00020\u0019H\u0086 ¢\u0006\u0004\b@\u0010AJD\u0010H\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00062\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020\u00062\u0006\u0010E\u001a\u00020\u00062\b\b\u0001\u0010F\u001a\u00020\u00172\b\b\u0001\u0010G\u001a\u00020\u0019H\u0086 ¢\u0006\u0004\bH\u0010IJN\u0010N\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00062\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020\u00062\b\b\u0001\u0010J\u001a\u00020\u00042\u0006\u0010K\u001a\u00020\u00062\b\b\u0001\u0010L\u001a\u00020\u00172\b\b\u0001\u0010M\u001a\u00020\u0019H\u0086 ¢\u0006\u0004\bN\u0010OJ|\u0010V\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00062\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020\u00062\n\b\u0001\u0010P\u001a\u0004\u0018\u00010\u00042\u0006\u0010Q\u001a\u00020\u00062\n\b\u0001\u0010R\u001a\u0004\u0018\u00010\u00042\u0006\u0010S\u001a\u00020\u00062\n\b\u0001\u0010T\u001a\u0004\u0018\u00010\u00172\n\b\u0001\u0010U\u001a\u0004\u0018\u00010\u00192\b\b\u0001\u0010L\u001a\u00020\u00172\b\b\u0001\u0010M\u001a\u00020\u0019H\u0086 ¢\u0006\u0004\bV\u0010WJ\"\u0010Z\u001a\u00020\u00062\u0006\u0010X\u001a\u00020\u00062\b\b\u0001\u0010Y\u001a\u00020\u0017H\u0086 ¢\u0006\u0004\bZ\u0010[J\u0018\u0010^\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\\H\u0086 ¢\u0006\u0004\b^\u0010_J,\u0010b\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00062\b\b\u0001\u0010>\u001a\u00020`2\b\b\u0001\u0010a\u001a\u00020\u0019H\u0086 ¢\u0006\u0004\bb\u0010cJ>\u0010g\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00062\b\b\u0001\u0010d\u001a\u00020\u00042\u0006\u0010e\u001a\u00020\u00062\b\b\u0001\u0010f\u001a\u00020`2\b\b\u0001\u0010a\u001a\u00020\u0019H\u0086 ¢\u0006\u0004\bg\u0010hJ\u0018\u0010i\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\bi\u0010:¨\u0006j"}, m26487d2 = {"Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;", "", "<init>", "()V", "", "androidIDData", "", "androidIDSize", "FairPlaySetAndroidID", "([BI)I", "Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;", "hwInfo", "FairPlayGetGUID", "(Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;)I", "Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;", "session", "FairPlaySAPInit", "(Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;)I", "FairPlaySAPTeardown", "(Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;)I", "version", "input", "inputLength", "Lorg/bytedeco/javacpp/BytePointer;", "output", "Lorg/bytedeco/javacpp/IntPointer;", "outputLength", "returnCode", "FairPlaySAPExchange", "(ILcom/apple/android/music/foothill/javanative/FairPlayHWInfo;Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/IntPointer;)I", "action", "msgBody", "msgBodySize", "mescalData", "mescalDataSize", "FairPlaySAPPrimeForAction", "(Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;I[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I", "FairPlaySAPSign", "(Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I", "deviceType", "keybagSupportVersion", "FairPlayGetDeviceSupportInfo", "(Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/IntPointer;)I", "Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;", "androidHwInfo", "numHwInfoFields", "FairPlayGetAndroidGUIDFields", "(Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;I)I", "", "inFPLibPath", "FairPlayLoadLibraryWithPath", "(Ljava/lang/String;)I", "oldHwInfo", "folderPath", "contextID", "FairPlayInitContext", "(Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;Ljava/lang/String;Lorg/bytedeco/javacpp/IntPointer;)I", "FairPlayIsValidContext", "(I)I", "data", "dataLength", "Lcom/apple/android/music/foothill/javanative/FPDeleteContentInfo;", "contentInfoList", "contentInfoListLength", "FairPlayImportKeybagWithContentDeletion", "(I[BILcom/apple/android/music/foothill/javanative/FPDeleteContentInfo;Lorg/bytedeco/javacpp/IntPointer;)I", "", "accountID", "qtPlayerVer", "transactionType", "infoMessage", "msgSize", "FairPlayGenerateKeybagRequestWithTransactionType", "(IJIILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I", "machineID", "machineIDSize", "requestData", "requestSize", "FairPlayGenerateSubscriptionBagRequest", "(IJI[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I", "certData", "certSize", "assetID", "assetIDSize", "leaseReqData", "leaseReqSize", "FairPlayGenerateSubscriptionLeaseRequest", "(IJI[BI[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I", "keyID", "toSign", "FairPlayJSSign", "(ILorg/bytedeco/javacpp/BytePointer;)I", "Lorg/bytedeco/javacpp/Pointer;", "p", "FairPlayDisposeStorage", "(Lorg/bytedeco/javacpp/Pointer;)I", "Lcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;", "subscriptionInfoListLength", "FairPlayGetSubscriptionStatus", "(ILcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;Lorg/bytedeco/javacpp/IntPointer;)I", "responseData", "responseSize", "subscriptionInfoList", "FairPlayImportSubscriptionBag", "(I[BILcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;Lorg/bytedeco/javacpp/IntPointer;)I", "FairPlayStopSubscriptionLease", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i10) {
            this();
        }

        public final native int FairPlayDisposeStorage(Pointer p8);

        public final native int FairPlayGenerateKeybagRequestWithTransactionType(int contextID, long accountID, int qtPlayerVer, int transactionType, @Cast({"unsigned char**"}) @ByPtrPtr BytePointer infoMessage, @Cast({"UInt32 *"}) IntPointer msgSize);

        public final native int FairPlayGenerateSubscriptionBagRequest(int contextID, long accountID, int transactionType, @Cast({"unsigned char*"}) @Const byte[] machineID, int machineIDSize, @Cast({"unsigned char**"}) @ByPtrPtr BytePointer requestData, @Cast({"UInt32 *"}) IntPointer requestSize);

        public final native int FairPlayGenerateSubscriptionLeaseRequest(int contextID, long accountID, int transactionType, @Cast({"unsigned char*"}) @Const byte[] certData, int certSize, @Cast({"unsigned char*"}) @Const byte[] assetID, int assetIDSize, @Cast({"unsigned char**"}) @ByPtrPtr BytePointer leaseReqData, @Cast({"UInt32 *"}) IntPointer leaseReqSize, @Cast({"unsigned char**"}) @ByPtrPtr BytePointer requestData, @Cast({"UInt32 *"}) IntPointer requestSize);

        public final native int FairPlayGetAndroidGUIDFields(FairPlayAndroidHWInfo androidHwInfo, int numHwInfoFields);

        public final native int FairPlayGetDeviceSupportInfo(@Cast({"UInt32*"}) IntPointer deviceType, @Cast({"UInt32*"}) IntPointer keybagSupportVersion);

        public final native int FairPlayGetGUID(@ByPtr FairPlayHWInfo hwInfo);

        public final native int FairPlayGetSubscriptionStatus(int contextID, @ByPtrPtr FPSubscriptionInfo contentInfoList, @Cast({"UInt32 *"}) IntPointer subscriptionInfoListLength);

        public final native int FairPlayImportKeybagWithContentDeletion(int contextID, @Cast({"unsigned char*"}) @Const byte[] data, int dataLength, @ByPtrPtr FPDeleteContentInfo contentInfoList, @Cast({"UInt32 *"}) IntPointer contentInfoListLength);

        public final native int FairPlayImportSubscriptionBag(int contextID, @Cast({"unsigned char*"}) @Const byte[] responseData, int responseSize, @ByPtrPtr FPSubscriptionInfo subscriptionInfoList, @Cast({"UInt32 *"}) IntPointer subscriptionInfoListLength);

        public final native int FairPlayInitContext(@Const FairPlayHWInfo oldHwInfo, @Const FairPlayHWInfo hwInfo, @Cast({"char*"}) @Const String folderPath, @Cast({"UInt32 *"}) @ByPtr IntPointer contextID);

        public final native int FairPlayIsValidContext(int contextID);

        public final native int FairPlayJSSign(int keyID, @Cast({"UInt8 *"}) BytePointer toSign);

        public final native int FairPlayLoadLibraryWithPath(@Cast({"char*"}) String inFPLibPath);

        public final native int FairPlaySAPExchange(int version, @Const FairPlayHWInfo hwInfo, @ByRef FPSAPContextRef session, @Cast({"const unsigned char*"}) byte[] input, int inputLength, @Cast({"unsigned char**"}) @ByPtrPtr BytePointer output, @Cast({"UInt32*"}) IntPointer outputLength, @Cast({"SInt8*"}) IntPointer returnCode);

        public final native int FairPlaySAPInit(@ByPtr FPSAPContextRef session, @ByPtr FairPlayHWInfo hwInfo);

        public final native int FairPlaySAPPrimeForAction(@ByRef FPSAPContextRef session, int action, @Cast({"const unsigned char*"}) byte[] msgBody, int msgBodySize, @Cast({"unsigned char**"}) @ByPtrPtr BytePointer mescalData, @Cast({"UInt32*"}) IntPointer mescalDataSize);

        public final native int FairPlaySAPSign(@ByRef FPSAPContextRef session, @Cast({"const unsigned char*"}) byte[] msgBody, int msgBodySize, @Cast({"unsigned char**"}) @ByPtrPtr BytePointer mescalData, @Cast({"UInt32*"}) IntPointer mescalDataSize);

        public final native int FairPlaySAPTeardown(@ByRef FPSAPContextRef session);

        public final native int FairPlaySetAndroidID(@Cast({"const unsigned char*"}) byte[] androidIDData, int androidIDSize);

        public final native int FairPlayStopSubscriptionLease(int contextID);

        private Companion() {
        }
    }
}
