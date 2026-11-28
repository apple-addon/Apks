package com.apple.android.music.foothill.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"FairPlayPublicJSSign.h", "FairPlayStructuresPublic.h", "FairPlayInterfacePublic.h", "PlatformTypes.h"}, link = {"storeapi"})
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/foothill/javanative/FootHillPublic;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FootHillPublic extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.android.music.foothill.javanative.FootHillPublic.Companion Companion = null;
    private static final int kFPJSKeyStorePlatformAndroid = 0;
    private static final int kFPJSKeyStorePlatformMac = 0;
    private static final int kFPJSKeyStorePlatformWin = 0;
    private static int kFPSAPComplete;
    private static int kFPSAPFailure;
    private static int kFPSAPMSGNegotiating;
    private static int kFPSAP_REMOTE;
    private static int kFPSAP_STORE;
    private static int kFPSAP_STORE_PRIME;
    private static int kFPSAP_UNSET;
    private static int kFPSAP_V1;
    private static int kFPSAP_V2;
    private static int kFPSAP_V2_5;

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Platform(include = {"FairPlayStructuresPublic.h", "FairPlayInterfacePublic.h", "PlatformTypes.h"}, link = {"storeapi"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    @kotlin.Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\b\u001a\u00020\u00062\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\f\u001a\u00020\u00062\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0086 ¢\u0006\u0004\b\f\u0010\rJ(\u0010\u0010\u001a\u00020\u00062\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0086 ¢\u0006\u0004\b\u0010\u0010\u0011J\u001c\u0010\u0012\u001a\u00020\u00062\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0086 ¢\u0006\u0004\b\u0012\u0010\u0013Jh\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u00062\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u0019H\u0086 ¢\u0006\u0004\b\u001c\u0010\u001dJP\u0010#\u001a\u00020\u00062\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001e\u001a\u00020\u00062\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0006\u0010 \u001a\u00020\u00062\n\b\u0001\u0010!\u001a\u0004\u0018\u00010\u00172\n\b\u0001\u0010\"\u001a\u0004\u0018\u00010\u0019H\u0086 ¢\u0006\u0004\b#\u0010$JH\u0010%\u001a\u00020\u00062\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0006\u0010 \u001a\u00020\u00062\n\b\u0001\u0010!\u001a\u0004\u0018\u00010\u00172\n\b\u0001\u0010\"\u001a\u0004\u0018\u00010\u0019H\u0086 ¢\u0006\u0004\b%\u0010&J(\u0010)\u001a\u00020\u00062\n\b\u0001\u0010'\u001a\u0004\u0018\u00010\u00192\n\b\u0001\u0010(\u001a\u0004\u0018\u00010\u0019H\u0086 ¢\u0006\u0004\b)\u0010*J \u0010.\u001a\u00020\u00062\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b.\u0010/J\u001a\u00102\u001a\u00020\u00062\b\b\u0001\u00101\u001a\u000200H\u0086 ¢\u0006\u0004\b2\u00103J:\u00107\u001a\u00020\u00062\n\b\u0001\u00104\u001a\u0004\u0018\u00010\n2\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u00105\u001a\u0002002\b\b\u0001\u00106\u001a\u00020\u0019H\u0086 ¢\u0006\u0004\b7\u00108J\u0018\u00109\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b9\u0010:J>\u0010@\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00062\b\b\u0001\u0010;\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\u00062\b\b\u0001\u0010>\u001a\u00020=2\b\b\u0001\u0010?\u001a\u00020\u0019H\u0086 ¢\u0006\u0004\b@\u0010AJD\u0010H\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00062\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020\u00062\u0006\u0010E\u001a\u00020\u00062\b\b\u0001\u0010F\u001a\u00020\u00172\b\b\u0001\u0010G\u001a\u00020\u0019H\u0086 ¢\u0006\u0004\bH\u0010IJN\u0010N\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00062\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020\u00062\b\b\u0001\u0010J\u001a\u00020\u00042\u0006\u0010K\u001a\u00020\u00062\b\b\u0001\u0010L\u001a\u00020\u00172\b\b\u0001\u0010M\u001a\u00020\u0019H\u0086 ¢\u0006\u0004\bN\u0010OJ|\u0010V\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00062\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020\u00062\n\b\u0001\u0010P\u001a\u0004\u0018\u00010\u00042\u0006\u0010Q\u001a\u00020\u00062\n\b\u0001\u0010R\u001a\u0004\u0018\u00010\u00042\u0006\u0010S\u001a\u00020\u00062\n\b\u0001\u0010T\u001a\u0004\u0018\u00010\u00172\n\b\u0001\u0010U\u001a\u0004\u0018\u00010\u00192\b\b\u0001\u0010L\u001a\u00020\u00172\b\b\u0001\u0010M\u001a\u00020\u0019H\u0086 ¢\u0006\u0004\bV\u0010WJ\"\u0010Z\u001a\u00020\u00062\u0006\u0010X\u001a\u00020\u00062\b\b\u0001\u0010Y\u001a\u00020\u0017H\u0086 ¢\u0006\u0004\bZ\u0010[J\u0018\u0010^\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\\H\u0086 ¢\u0006\u0004\b^\u0010_J,\u0010b\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00062\b\b\u0001\u0010>\u001a\u00020`2\b\b\u0001\u0010a\u001a\u00020\u0019H\u0086 ¢\u0006\u0004\bb\u0010cJ>\u0010g\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00062\b\b\u0001\u0010d\u001a\u00020\u00042\u0006\u0010e\u001a\u00020\u00062\b\b\u0001\u0010f\u001a\u00020`2\b\b\u0001\u0010a\u001a\u00020\u0019H\u0086 ¢\u0006\u0004\bg\u0010hJ\u0018\u0010i\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\bi\u0010:¨\u0006j"}, d2 = {"Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;", "", "<init>", "()V", "", "androidIDData", "", "androidIDSize", "FairPlaySetAndroidID", "([BI)I", "Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;", "hwInfo", "FairPlayGetGUID", "(Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;)I", "Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;", "session", "FairPlaySAPInit", "(Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;)I", "FairPlaySAPTeardown", "(Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;)I", "version", "input", "inputLength", "Lorg/bytedeco/javacpp/BytePointer;", "output", "Lorg/bytedeco/javacpp/IntPointer;", "outputLength", "returnCode", "FairPlaySAPExchange", "(ILcom/apple/android/music/foothill/javanative/FairPlayHWInfo;Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/IntPointer;)I", "action", "msgBody", "msgBodySize", "mescalData", "mescalDataSize", "FairPlaySAPPrimeForAction", "(Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;I[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I", "FairPlaySAPSign", "(Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I", "deviceType", "keybagSupportVersion", "FairPlayGetDeviceSupportInfo", "(Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/IntPointer;)I", "Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;", "androidHwInfo", "numHwInfoFields", "FairPlayGetAndroidGUIDFields", "(Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;I)I", "", "inFPLibPath", "FairPlayLoadLibraryWithPath", "(Ljava/lang/String;)I", "oldHwInfo", "folderPath", "contextID", "FairPlayInitContext", "(Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;Ljava/lang/String;Lorg/bytedeco/javacpp/IntPointer;)I", "FairPlayIsValidContext", "(I)I", "data", "dataLength", "Lcom/apple/android/music/foothill/javanative/FPDeleteContentInfo;", "contentInfoList", "contentInfoListLength", "FairPlayImportKeybagWithContentDeletion", "(I[BILcom/apple/android/music/foothill/javanative/FPDeleteContentInfo;Lorg/bytedeco/javacpp/IntPointer;)I", "", "accountID", "qtPlayerVer", "transactionType", "infoMessage", "msgSize", "FairPlayGenerateKeybagRequestWithTransactionType", "(IJIILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I", "machineID", "machineIDSize", "requestData", "requestSize", "FairPlayGenerateSubscriptionBagRequest", "(IJI[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I", "certData", "certSize", "assetID", "assetIDSize", "leaseReqData", "leaseReqSize", "FairPlayGenerateSubscriptionLeaseRequest", "(IJI[BI[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I", "keyID", "toSign", "FairPlayJSSign", "(ILorg/bytedeco/javacpp/BytePointer;)I", "Lorg/bytedeco/javacpp/Pointer;", "p", "FairPlayDisposeStorage", "(Lorg/bytedeco/javacpp/Pointer;)I", "Lcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;", "subscriptionInfoListLength", "FairPlayGetSubscriptionStatus", "(ILcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;Lorg/bytedeco/javacpp/IntPointer;)I", "responseData", "responseSize", "subscriptionInfoList", "FairPlayImportSubscriptionBag", "(I[BILcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;Lorg/bytedeco/javacpp/IntPointer;)I", "FairPlayStopSubscriptionLease", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(int r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final native int FairPlayDisposeStorage(org.bytedeco.javacpp.Pointer r1);

        public final native int FairPlayGenerateKeybagRequestWithTransactionType(int r1, long r2, int r4, int r5, @org.bytedeco.javacpp.annotation.Cast({"unsigned char**"}) @org.bytedeco.javacpp.annotation.ByPtrPtr org.bytedeco.javacpp.BytePointer r6, @org.bytedeco.javacpp.annotation.Cast({"UInt32 *"}) org.bytedeco.javacpp.IntPointer r7);

        public final native int FairPlayGenerateSubscriptionBagRequest(int r1, long r2, int r4, @org.bytedeco.javacpp.annotation.Cast({"unsigned char*"}) @org.bytedeco.javacpp.annotation.Const byte[] r5, int r6, @org.bytedeco.javacpp.annotation.Cast({"unsigned char**"}) @org.bytedeco.javacpp.annotation.ByPtrPtr org.bytedeco.javacpp.BytePointer r7, @org.bytedeco.javacpp.annotation.Cast({"UInt32 *"}) org.bytedeco.javacpp.IntPointer r8);

        public final native int FairPlayGenerateSubscriptionLeaseRequest(int r1, long r2, int r4, @org.bytedeco.javacpp.annotation.Cast({"unsigned char*"}) @org.bytedeco.javacpp.annotation.Const byte[] r5, int r6, @org.bytedeco.javacpp.annotation.Cast({"unsigned char*"}) @org.bytedeco.javacpp.annotation.Const byte[] r7, int r8, @org.bytedeco.javacpp.annotation.Cast({"unsigned char**"}) @org.bytedeco.javacpp.annotation.ByPtrPtr org.bytedeco.javacpp.BytePointer r9, @org.bytedeco.javacpp.annotation.Cast({"UInt32 *"}) org.bytedeco.javacpp.IntPointer r10, @org.bytedeco.javacpp.annotation.Cast({"unsigned char**"}) @org.bytedeco.javacpp.annotation.ByPtrPtr org.bytedeco.javacpp.BytePointer r11, @org.bytedeco.javacpp.annotation.Cast({"UInt32 *"}) org.bytedeco.javacpp.IntPointer r12);

        public final native int FairPlayGetAndroidGUIDFields(com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo r1, int r2);

        public final native int FairPlayGetDeviceSupportInfo(@org.bytedeco.javacpp.annotation.Cast({"UInt32*"}) org.bytedeco.javacpp.IntPointer r1, @org.bytedeco.javacpp.annotation.Cast({"UInt32*"}) org.bytedeco.javacpp.IntPointer r2);

        public final native int FairPlayGetGUID(@org.bytedeco.javacpp.annotation.ByPtr com.apple.android.music.foothill.javanative.FairPlayHWInfo r1);

        public final native int FairPlayGetSubscriptionStatus(int r1, @org.bytedeco.javacpp.annotation.ByPtrPtr com.apple.android.music.foothill.javanative.FPSubscriptionInfo r2, @org.bytedeco.javacpp.annotation.Cast({"UInt32 *"}) org.bytedeco.javacpp.IntPointer r3);

        public final native int FairPlayImportKeybagWithContentDeletion(int r1, @org.bytedeco.javacpp.annotation.Cast({"unsigned char*"}) @org.bytedeco.javacpp.annotation.Const byte[] r2, int r3, @org.bytedeco.javacpp.annotation.ByPtrPtr com.apple.android.music.foothill.javanative.FPDeleteContentInfo r4, @org.bytedeco.javacpp.annotation.Cast({"UInt32 *"}) org.bytedeco.javacpp.IntPointer r5);

        public final native int FairPlayImportSubscriptionBag(int r1, @org.bytedeco.javacpp.annotation.Cast({"unsigned char*"}) @org.bytedeco.javacpp.annotation.Const byte[] r2, int r3, @org.bytedeco.javacpp.annotation.ByPtrPtr com.apple.android.music.foothill.javanative.FPSubscriptionInfo r4, @org.bytedeco.javacpp.annotation.Cast({"UInt32 *"}) org.bytedeco.javacpp.IntPointer r5);

        public final native int FairPlayInitContext(@org.bytedeco.javacpp.annotation.Const com.apple.android.music.foothill.javanative.FairPlayHWInfo r1, @org.bytedeco.javacpp.annotation.Const com.apple.android.music.foothill.javanative.FairPlayHWInfo r2, @org.bytedeco.javacpp.annotation.Cast({"char*"}) @org.bytedeco.javacpp.annotation.Const java.lang.String r3, @org.bytedeco.javacpp.annotation.Cast({"UInt32 *"}) @org.bytedeco.javacpp.annotation.ByPtr org.bytedeco.javacpp.IntPointer r4);

        public final native int FairPlayIsValidContext(int r1);

        public final native int FairPlayJSSign(int r1, @org.bytedeco.javacpp.annotation.Cast({"UInt8 *"}) org.bytedeco.javacpp.BytePointer r2);

        public final native int FairPlayLoadLibraryWithPath(@org.bytedeco.javacpp.annotation.Cast({"char*"}) java.lang.String r1);

        public final native int FairPlaySAPExchange(int r1, @org.bytedeco.javacpp.annotation.Const com.apple.android.music.foothill.javanative.FairPlayHWInfo r2, @org.bytedeco.javacpp.annotation.ByRef com.apple.android.music.foothill.javanative.FPSAPContextRef r3, @org.bytedeco.javacpp.annotation.Cast({"const unsigned char*"}) byte[] r4, int r5, @org.bytedeco.javacpp.annotation.Cast({"unsigned char**"}) @org.bytedeco.javacpp.annotation.ByPtrPtr org.bytedeco.javacpp.BytePointer r6, @org.bytedeco.javacpp.annotation.Cast({"UInt32*"}) org.bytedeco.javacpp.IntPointer r7, @org.bytedeco.javacpp.annotation.Cast({"SInt8*"}) org.bytedeco.javacpp.IntPointer r8);

        public final native int FairPlaySAPInit(@org.bytedeco.javacpp.annotation.ByPtr com.apple.android.music.foothill.javanative.FPSAPContextRef r1, @org.bytedeco.javacpp.annotation.ByPtr com.apple.android.music.foothill.javanative.FairPlayHWInfo r2);

        public final native int FairPlaySAPPrimeForAction(@org.bytedeco.javacpp.annotation.ByRef com.apple.android.music.foothill.javanative.FPSAPContextRef r1, int r2, @org.bytedeco.javacpp.annotation.Cast({"const unsigned char*"}) byte[] r3, int r4, @org.bytedeco.javacpp.annotation.Cast({"unsigned char**"}) @org.bytedeco.javacpp.annotation.ByPtrPtr org.bytedeco.javacpp.BytePointer r5, @org.bytedeco.javacpp.annotation.Cast({"UInt32*"}) org.bytedeco.javacpp.IntPointer r6);

        public final native int FairPlaySAPSign(@org.bytedeco.javacpp.annotation.ByRef com.apple.android.music.foothill.javanative.FPSAPContextRef r1, @org.bytedeco.javacpp.annotation.Cast({"const unsigned char*"}) byte[] r2, int r3, @org.bytedeco.javacpp.annotation.Cast({"unsigned char**"}) @org.bytedeco.javacpp.annotation.ByPtrPtr org.bytedeco.javacpp.BytePointer r4, @org.bytedeco.javacpp.annotation.Cast({"UInt32*"}) org.bytedeco.javacpp.IntPointer r5);

        public final native int FairPlaySAPTeardown(@org.bytedeco.javacpp.annotation.ByRef com.apple.android.music.foothill.javanative.FPSAPContextRef r1);

        public final native int FairPlaySetAndroidID(@org.bytedeco.javacpp.annotation.Cast({"const unsigned char*"}) byte[] r1, int r2);

        public final native int FairPlayStopSubscriptionLease(int r1);
    }

    static {
            com.apple.android.music.foothill.javanative.FootHillPublic$Companion r0 = new com.apple.android.music.foothill.javanative.FootHillPublic$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.foothill.javanative.FootHillPublic.Companion = r0
            r0 = 1
            com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAP_V1 = r0
            r1 = 2
            com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAP_V2 = r1
            r2 = 3
            com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAP_V2_5 = r2
            r2 = 100
            com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAP_REMOTE = r2
            r2 = 200(0xc8, float:2.8E-43)
            com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAP_STORE = r2
            r2 = 210(0xd2, float:2.94E-43)
            com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAP_STORE_PRIME = r2
            com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAPMSGNegotiating = r0
            r2 = -1
            com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAPFailure = r2
            com.apple.android.music.foothill.javanative.FootHillPublic.kFPJSKeyStorePlatformMac = r0
            com.apple.android.music.foothill.javanative.FootHillPublic.kFPJSKeyStorePlatformWin = r1
            r0 = 5
            com.apple.android.music.foothill.javanative.FootHillPublic.kFPJSKeyStorePlatformAndroid = r0
            return
    }

    public FootHillPublic() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ int access$getKFPJSKeyStorePlatformAndroid$cp() {
            int r0 = com.apple.android.music.foothill.javanative.FootHillPublic.kFPJSKeyStorePlatformAndroid
            return r0
    }

    public static final /* synthetic */ int access$getKFPJSKeyStorePlatformMac$cp() {
            int r0 = com.apple.android.music.foothill.javanative.FootHillPublic.kFPJSKeyStorePlatformMac
            return r0
    }

    public static final /* synthetic */ int access$getKFPJSKeyStorePlatformWin$cp() {
            int r0 = com.apple.android.music.foothill.javanative.FootHillPublic.kFPJSKeyStorePlatformWin
            return r0
    }

    public static final /* synthetic */ int access$getKFPSAPComplete$cp() {
            int r0 = com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAPComplete
            return r0
    }

    public static final /* synthetic */ int access$getKFPSAPFailure$cp() {
            int r0 = com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAPFailure
            return r0
    }

    public static final /* synthetic */ int access$getKFPSAPMSGNegotiating$cp() {
            int r0 = com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAPMSGNegotiating
            return r0
    }

    public static final /* synthetic */ int access$getKFPSAP_REMOTE$cp() {
            int r0 = com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAP_REMOTE
            return r0
    }

    public static final /* synthetic */ int access$getKFPSAP_STORE$cp() {
            int r0 = com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAP_STORE
            return r0
    }

    public static final /* synthetic */ int access$getKFPSAP_STORE_PRIME$cp() {
            int r0 = com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAP_STORE_PRIME
            return r0
    }

    public static final /* synthetic */ int access$getKFPSAP_UNSET$cp() {
            int r0 = com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAP_UNSET
            return r0
    }

    public static final /* synthetic */ int access$getKFPSAP_V1$cp() {
            int r0 = com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAP_V1
            return r0
    }

    public static final /* synthetic */ int access$getKFPSAP_V2$cp() {
            int r0 = com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAP_V2
            return r0
    }

    public static final /* synthetic */ int access$getKFPSAP_V2_5$cp() {
            int r0 = com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAP_V2_5
            return r0
    }

    public static final /* synthetic */ void access$setKFPSAPComplete$cp(int r0) {
            com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAPComplete = r0
            return
    }

    public static final /* synthetic */ void access$setKFPSAPFailure$cp(int r0) {
            com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAPFailure = r0
            return
    }

    public static final /* synthetic */ void access$setKFPSAPMSGNegotiating$cp(int r0) {
            com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAPMSGNegotiating = r0
            return
    }

    public static final /* synthetic */ void access$setKFPSAP_REMOTE$cp(int r0) {
            com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAP_REMOTE = r0
            return
    }

    public static final /* synthetic */ void access$setKFPSAP_STORE$cp(int r0) {
            com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAP_STORE = r0
            return
    }

    public static final /* synthetic */ void access$setKFPSAP_STORE_PRIME$cp(int r0) {
            com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAP_STORE_PRIME = r0
            return
    }

    public static final /* synthetic */ void access$setKFPSAP_UNSET$cp(int r0) {
            com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAP_UNSET = r0
            return
    }

    public static final /* synthetic */ void access$setKFPSAP_V1$cp(int r0) {
            com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAP_V1 = r0
            return
    }

    public static final /* synthetic */ void access$setKFPSAP_V2$cp(int r0) {
            com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAP_V2 = r0
            return
    }

    public static final /* synthetic */ void access$setKFPSAP_V2_5$cp(int r0) {
            com.apple.android.music.foothill.javanative.FootHillPublic.kFPSAP_V2_5 = r0
            return
    }
}
