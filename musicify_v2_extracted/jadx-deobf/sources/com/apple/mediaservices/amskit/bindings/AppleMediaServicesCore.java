package com.apple.mediaservices.amskit.bindings;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.utils.EnumC15503K;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.datastorage.AMSAnyImpl;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl;
import com.apple.mediaservices.amskit.fairplay.NativeAnisetteProviderAdaptor;
import com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor;
import com.apple.mediaservices.amskit.network.IHandlerAdaptor;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdMove;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class AppleMediaServicesCore extends NativeLibraryConfig {
    public static final String AMSKIT_PACKAGE_ROOT = "com/apple/mediaservices/amskit";
    public static final int AMS_COMPILE_TIME_LOG_LEVEL = 0;
    public static final int AMS_LOG_LEVEL_DEBUG = 1;
    public static final int AMS_LOG_LEVEL_ERROR = 4;
    public static final int AMS_LOG_LEVEL_FATAL = 5;
    public static final int AMS_LOG_LEVEL_INFO = 2;
    public static final int AMS_LOG_LEVEL_NONE = 6;
    public static final int AMS_LOG_LEVEL_VERBOSE = 0;
    public static final int AMS_LOG_LEVEL_WARNING = 3;
    public static final byte BiometricRatchetStateChanged = 7;
    public static final byte ExternalClient = 6;
    public static final byte OSUpdate = 3;
    public static final byte PasscodeRemoved = 4;
    public static final byte PostSignIn = 5;
    public static final byte PushTokenChange = 2;
    public static final byte Scheduled = 1;
    public static final byte Unknown = 0;
    public static final byte attemptApp = 1;
    public static final byte backgroundUpdate = 0;
    public static final byte buy = 1;
    public static final byte bypassUniversalLink = 3;
    public static final byte center = 2;
    public static final int connect = 0;
    public static final byte coverVertical = 0;
    public static final byte crossDissolve = 1;
    public static final int defaultPlatformBackground = 0;
    public static final int del = 1;
    public static final byte download = 2;
    public static final byte formSheet = 0;
    public static final byte fullScreen = 1;
    public static final int get = 2;
    public static final int head = 3;
    public static final byte inApp = 3;
    public static final byte json = 1;
    public static final byte justified = 4;
    public static final byte left = 1;
    public static final byte natural = 0;
    public static final int options = 4;
    public static final int patch = 5;
    public static final byte percent = 2;
    public static final byte plist = 3;
    public static final int post = 6;
    public static final int put = 7;
    public static final byte raw = 0;
    public static final byte right = 3;
    public static final int secondarySystemBackground = 5;
    public static final int secondarySystemGroupedBackground = 6;
    public static final byte standard = 0;
    public static final int systemBackground = 1;
    public static final int systemBlue = 2;
    public static final int systemClear = 3;
    public static final int systemGroupedBackground = 4;
    public static final int tertiarySystemBackground = 7;
    public static final int tertiarySystemGroupedBackground = 8;
    public static final int trace = 8;
    public static final byte universalLink = 2;
    public static final byte update = 4;
    public static final byte utf8String = 4;
    public static final byte volumeStoreDownload = 5;

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public enum AccountSaveOption {
        Update((byte) 1),
        Create((byte) 2);

        public final byte value;

        AccountSaveOption(byte b10) {
            this.value = b10;
        }

        public AccountSaveOption intern() {
            for (AccountSaveOption accountSaveOption : values()) {
                if (accountSaveOption.value == this.value) {
                    return accountSaveOption;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        AccountSaveOption(AccountSaveOption accountSaveOption) {
            this.value = accountSaveOption.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public enum AccountsErrorCode {
        noAccount(100),
        authenticationFailed(101),
        saveAccountFailed(102),
        fetchAccountImageFailed(103),
        underlyingAppleError(104),
        acceptPrivacyFailed(108),
        mismatchAccount(106),
        unsupportedRegion(107),
        mismatchAccountIdentifier(109),
        invalidAccountState(110),
        mismatchAccountDSID(111),
        commerceAuthenticationFailed(112),
        logoutFailed(113),
        accountRemoveFailed(114);

        public final int value;

        AccountsErrorCode(int i10) {
            this.value = i10;
        }

        public AccountsErrorCode intern() {
            for (AccountsErrorCode accountsErrorCode : values()) {
                if (accountsErrorCode.value == this.value) {
                    return accountsErrorCode;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        AccountsErrorCode(AccountsErrorCode accountsErrorCode) {
            this.value = accountsErrorCode.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public enum AgeAssuranceErrorCode {
        checkAgeMismatchFailed(1700),
        getAgeSignalsFailed(1701),
        getAppleAgeSignalsFailed(1702),
        externalAgeSignalsProviderFailed(1703);

        public final int value;

        AgeAssuranceErrorCode(int i10) {
            this.value = i10;
        }

        public AgeAssuranceErrorCode intern() {
            for (AgeAssuranceErrorCode ageAssuranceErrorCode : values()) {
                if (ageAssuranceErrorCode.value == this.value) {
                    return ageAssuranceErrorCode;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        AgeAssuranceErrorCode(AgeAssuranceErrorCode ageAssuranceErrorCode) {
            this.value = ageAssuranceErrorCode.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore::GetAgeSignalsTask")
    public enum AgeCategory {
        child((byte) 0),
        teen((byte) 1),
        adult((byte) 2);

        public final byte value;

        AgeCategory(byte b10) {
            this.value = b10;
        }

        public AgeCategory intern() {
            for (AgeCategory ageCategory : values()) {
                if (ageCategory.value == this.value) {
                    return ageCategory;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        AgeCategory(AgeCategory ageCategory) {
            this.value = ageCategory.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public enum AgeGroupContentPolicyMediaType {
        Video((byte) 0);

        public final byte value;

        AgeGroupContentPolicyMediaType(byte b10) {
            this.value = b10;
        }

        public AgeGroupContentPolicyMediaType intern() {
            for (AgeGroupContentPolicyMediaType ageGroupContentPolicyMediaType : values()) {
                if (ageGroupContentPolicyMediaType.value == this.value) {
                    return ageGroupContentPolicyMediaType;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        AgeGroupContentPolicyMediaType(AgeGroupContentPolicyMediaType ageGroupContentPolicyMediaType) {
            this.value = ageGroupContentPolicyMediaType.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public enum AppleErrorCode {
        wrappedNsError(1100);

        public final int value;

        AppleErrorCode(int i10) {
            this.value = i10;
        }

        public AppleErrorCode intern() {
            for (AppleErrorCode appleErrorCode : values()) {
                if (appleErrorCode.value == this.value) {
                    return appleErrorCode;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        AppleErrorCode(AppleErrorCode appleErrorCode) {
            this.value = appleErrorCode.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public enum BagErrorCode {
        invalidValue(200),
        keyValueTypeMismatch(C13449BR.isActionDisabled),
        loadFailed(C13449BR.isActionModeActive),
        valueMissing(C13449BR.isActivated),
        createBagSnapshotFailed(C13449BR.isAddMusicMode),
        storefrontMissing(C13449BR.isAvailable);

        public final int value;

        BagErrorCode(int i10) {
            this.value = i10;
        }

        public BagErrorCode intern() {
            for (BagErrorCode bagErrorCode : values()) {
                if (bagErrorCode.value == this.value) {
                    return bagErrorCode;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        BagErrorCode(BagErrorCode bagErrorCode) {
            this.value = bagErrorCode.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public enum ChannelLinkErrorCode {
        channelLinkFailed(1400),
        channelLinkParamsMissing(1401),
        productCodeMissing(1402),
        inlineAuthenticationFailed(1403),
        accountMissing(1404),
        channelLinkInvalidBody(1405),
        channelLinkServerError(1406);

        public final int value;

        ChannelLinkErrorCode(int i10) {
            this.value = i10;
        }

        public ChannelLinkErrorCode intern() {
            for (ChannelLinkErrorCode channelLinkErrorCode : values()) {
                if (channelLinkErrorCode.value == this.value) {
                    return channelLinkErrorCode;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        ChannelLinkErrorCode(ChannelLinkErrorCode channelLinkErrorCode) {
            this.value = channelLinkErrorCode.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public enum CompressionErrorCode {
        bufferTooSmall(800),
        unknown(899);

        public final int value;

        CompressionErrorCode(int i10) {
            this.value = i10;
        }

        public CompressionErrorCode intern() {
            for (CompressionErrorCode compressionErrorCode : values()) {
                if (compressionErrorCode.value == this.value) {
                    return compressionErrorCode;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        CompressionErrorCode(CompressionErrorCode compressionErrorCode) {
            this.value = compressionErrorCode.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public enum DataErrorCode {
        saveValueFailed(900),
        getValueFailed(901),
        dataTypeMismatch(902),
        databaseError(903);

        public final int value;

        DataErrorCode(int i10) {
            this.value = i10;
        }

        public DataErrorCode intern() {
            for (DataErrorCode dataErrorCode : values()) {
                if (dataErrorCode.value == this.value) {
                    return dataErrorCode;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        DataErrorCode(DataErrorCode dataErrorCode) {
            this.value = dataErrorCode.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public enum DialogErrorCode {
        noUrlProvider(700),
        noDefaultAction(701),
        dialogInterrupt(702),
        dialogActionNotFound(703),
        unknown(799);

        public final int value;

        DialogErrorCode(int i10) {
            this.value = i10;
        }

        public DialogErrorCode intern() {
            for (DialogErrorCode dialogErrorCode : values()) {
                if (dialogErrorCode.value == this.value) {
                    return dialogErrorCode;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        DialogErrorCode(DialogErrorCode dialogErrorCode) {
            this.value = dialogErrorCode.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore::JsonData")
    public enum EncodeOptions {
        None((byte) 0),
        EncodeTimeAsEpochSeconds((byte) 1);

        public final byte value;

        EncodeOptions(byte b10) {
            this.value = b10;
        }

        public EncodeOptions intern() {
            for (EncodeOptions encodeOptions : values()) {
                if (encodeOptions.value == this.value) {
                    return encodeOptions;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        EncodeOptions(EncodeOptions encodeOptions) {
            this.value = encodeOptions.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore::IdMS")
    public enum Environment {
        Production((byte) 0),
        QA1((byte) 1),
        QA2((byte) 2);

        public final byte value;

        Environment(byte b10) {
            this.value = b10;
        }

        public Environment intern() {
            for (Environment environment : values()) {
                if (environment.value == this.value) {
                    return environment;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        Environment(Environment environment) {
            this.value = environment.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public enum ErrorCode {
        ok(0),
        unknown(999),
        cancelled(1),
        inconsistentState(2),
        invalidArgument(3),
        invalidType(4),
        noBag(5),
        noProvider(6),
        notFound(7),
        notSupported(8),
        timeout(9),
        userCancelled(10),
        failedToGetDeviceId(11),
        valueMissing(12),
        outOfMemory(13),
        busy(14),
        exists(15),
        ioError(16),
        patternMatchingFailed(17),
        permissionDenied(18),
        fileSystemError(19),
        playServicesUnavailable(20);

        public final int value;

        ErrorCode(int i10) {
            this.value = i10;
        }

        public ErrorCode intern() {
            for (ErrorCode errorCode : values()) {
                if (errorCode.value == this.value) {
                    return errorCode;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        ErrorCode(ErrorCode errorCode) {
            this.value = errorCode.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public enum FairPlayErrorCode {
        mescalInitFailed(EnumC15503K.SMALLEST_WIDTH_TABLET),
        mescalPrepareExchangeFailed(601),
        mescalExchangeFailed(602),
        mescalSignFailed(603),
        mescalFailed(604),
        getHWInfoFailed(605),
        mescalFetchCertificateFailed(606),
        mescalResetFailed(607),
        mescalSignPayloadFailed(608),
        mescalSessionFailed(609),
        anisetteNotSupported(650),
        ADISynchronizeFailed(651),
        anisetteSyncMachineFailed(652),
        anisetteProvisioningErase(653),
        anisetteProvisioningEnd(654),
        anisetteDeviceSupportInfo(655),
        anisetteOTPRequest(656),
        anisetteProvisioningStart(657),
        anisetteGetGUID(658),
        anisetteProvisioning(659),
        failedImportKeyBag(660),
        failedKeyBagSyncData(661),
        failedKeyBagInit(662),
        failedKeyBagNotSupported(663),
        failedFPDIAttrInit(670),
        failedFPDIAttrSetAttestationMode(671),
        failedFPDIAttrSetContextStashingPolicy(672),
        failedFPDICreate(673),
        failedFPDIInit(674),
        failedFPDISetup(675),
        failedFPDISign(676),
        failedFPDIDestroyAllContexts(677),
        failedFPDIConfigParse(678),
        failedFPDIInitNetworkError(679),
        failedFPDISetupNetworkError(680),
        failedFPDILoad(681);

        public final int value;

        FairPlayErrorCode(int i10) {
            this.value = i10;
        }

        public FairPlayErrorCode intern() {
            for (FairPlayErrorCode fairPlayErrorCode : values()) {
                if (fairPlayErrorCode.value == this.value) {
                    return fairPlayErrorCode;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        FairPlayErrorCode(FairPlayErrorCode fairPlayErrorCode) {
            this.value = fairPlayErrorCode.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public enum ICloudErrorCode {
        authenticationFailed(1600);

        public final int value;

        ICloudErrorCode(int i10) {
            this.value = i10;
        }

        public ICloudErrorCode intern() {
            for (ICloudErrorCode iCloudErrorCode : values()) {
                if (iCloudErrorCode.value == this.value) {
                    return iCloudErrorCode;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        ICloudErrorCode(ICloudErrorCode iCloudErrorCode) {
            this.value = iCloudErrorCode.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public enum IdMSErrorCode {
        configFailed(1200),
        srpInitFailed(1201),
        srpCompleteFailed(1202),
        m2Mismatch(1203),
        idmsResponseError(1204),
        idmsAccountLoginFailed(1205),
        fetchUserInfoFailed(1206),
        heartBeatFailed(1207),
        idmsUpgradeFailed(1208),
        secondaryAuthFailed(1209),
        configValueMissing(1210),
        idmsAccountCKLoginFailed(1211),
        canCreateProfileFailed(1212),
        idmsServiceError(1213),
        backoffInfoMissing(1214),
        backoffInfoMalformed(1215),
        bootstrapFailed(1216),
        upgradeTokenFailed(1217),
        backfillTokensFailed(1218),
        missingPETToken(1219),
        srpCompleteParseFailed(1220),
        srpInitParseFailed(1221),
        srpSPDDecodeFailed(1222),
        valueMissing(1223),
        missingTokenHeaders(1224),
        signOutFailed(1225);

        public final int value;

        IdMSErrorCode(int i10) {
            this.value = i10;
        }

        public IdMSErrorCode intern() {
            for (IdMSErrorCode idMSErrorCode : values()) {
                if (idMSErrorCode.value == this.value) {
                    return idMSErrorCode;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        IdMSErrorCode(IdMSErrorCode idMSErrorCode) {
            this.value = idMSErrorCode.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public enum JNIErrorCode {
        jniError(500),
        makeMediaTokenFailed(501),
        unknownExceptionType(502),
        androidErrnoException(503),
        jniCallObjectMethodFailed(554),
        jniCallVoidMethodFailed(555),
        jniCallBooleanMethodFailed(556),
        jniCallLongMethodFailed(557),
        jniStaticObjectMethodFailed(558),
        jniFindClassFailed(559),
        jniGetFieldIdFailed(560),
        jniGetStaticFieldFailed(561),
        jniGetLongFieldFailed(562),
        jniGetIntFieldFailed(563),
        jniFindObjectFieldFailed(564),
        jniFindStaticObjectFieldFailed(565),
        jniFindStaticObjectFieldNullableFailed(566),
        jniGetObjectFieldFailed(567),
        jniGetStaticObjectFieldFailed(568),
        jniGetObjectFieldNullableFailed(569),
        jniGetMethodIdFailed(570),
        jniGetObjectClass(571),
        jniGetStaticMethodID(572),
        jniNewObjectFailed(573),
        jniGetStringArrayFieldFailed(574);

        public final int value;

        JNIErrorCode(int i10) {
            this.value = i10;
        }

        public JNIErrorCode intern() {
            for (JNIErrorCode jNIErrorCode : values()) {
                if (jNIErrorCode.value == this.value) {
                    return jNIErrorCode;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        JNIErrorCode(JNIErrorCode jNIErrorCode) {
            this.value = jNIErrorCode.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore::Log")
    public enum Level {
        verbose((byte) 0),
        debug((byte) 1),
        info((byte) 2),
        warn((byte) 3),
        error((byte) 4),
        fatal((byte) 5);

        public final byte value;

        Level(byte b10) {
            this.value = b10;
        }

        public Level intern() {
            for (Level level : values()) {
                if (level.value == this.value) {
                    return level;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        Level(Level level) {
            this.value = level.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public enum MediaAPIErrorCode {
        mediaTokenServiceDisabled(C13449BR.sidePadding),
        mediaTokenExpired(401),
        mediaTokenRequestThrottled(402),
        mediaTokenInvalid(C13449BR.skipTopPadding),
        mediaBuildURLFailed(404),
        mediaResourceNotFound(405),
        mediaTokenLoadFailed(C13449BR.softKeyboardHeight),
        mediaTokenSaveFailed(407),
        noStorefront(C13449BR.sortOrdering),
        parseTokenFailed(C13449BR.sourceData),
        mediaTokenFetchFailed(410);

        public final int value;

        MediaAPIErrorCode(int i10) {
            this.value = i10;
        }

        public MediaAPIErrorCode intern() {
            for (MediaAPIErrorCode mediaAPIErrorCode : values()) {
                if (mediaAPIErrorCode.value == this.value) {
                    return mediaAPIErrorCode;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        MediaAPIErrorCode(MediaAPIErrorCode mediaAPIErrorCode) {
            this.value = mediaAPIErrorCode.value;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'bothMissing' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore::AcceptPrivacyTask")
    public static final class MergeResult {
        private static final /* synthetic */ MergeResult[] $VALUES;
        public static final MergeResult bothMissing;
        public static final MergeResult localMissing;
        public static final MergeResult remoteMissing;
        public static final MergeResult same = new MergeResult("same", 0, 0);
        public final int value;

        private static /* synthetic */ MergeResult[] $values() {
            return new MergeResult[]{same, localMissing, remoteMissing, bothMissing};
        }

        static {
            MergeResult mergeResult = new MergeResult("localMissing", 1, 1);
            localMissing = mergeResult;
            MergeResult mergeResult2 = new MergeResult("remoteMissing", 2, 2);
            remoteMissing = mergeResult2;
            bothMissing = new MergeResult("bothMissing", 3, mergeResult.value | mergeResult2.value);
            $VALUES = $values();
        }

        private MergeResult(String str, int i10, int i11) {
            super(str, i10);
            this.value = i11;
        }

        public static MergeResult valueOf(String str) {
            return (MergeResult) Enum.valueOf(MergeResult.class, str);
        }

        public static MergeResult[] values() {
            return (MergeResult[]) $VALUES.clone();
        }

        public MergeResult intern() {
            for (MergeResult mergeResult : values()) {
                if (mergeResult.value == this.value) {
                    return mergeResult;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        private MergeResult(String str, int i10, MergeResult mergeResult) {
            super(str, i10);
            this.value = mergeResult.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public enum MetricsErrorCode {
        enqueueEventFailed(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE),
        metricsDbError(1001),
        invalidMetricsIdentifier(1002);

        public final int value;

        MetricsErrorCode(int i10) {
            this.value = i10;
        }

        public MetricsErrorCode intern() {
            for (MetricsErrorCode metricsErrorCode : values()) {
                if (metricsErrorCode.value == this.value) {
                    return metricsErrorCode;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        MetricsErrorCode(MetricsErrorCode metricsErrorCode) {
            this.value = metricsErrorCode.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public enum MetricsLogLevel {
        debug((byte) 0),
        error((byte) 1),
        info((byte) 2);

        public final byte value;

        MetricsLogLevel(byte b10) {
            this.value = b10;
        }

        public MetricsLogLevel intern() {
            for (MetricsLogLevel metricsLogLevel : values()) {
                if (metricsLogLevel.value == this.value) {
                    return metricsLogLevel;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        MetricsLogLevel(MetricsLogLevel metricsLogLevel) {
            this.value = metricsLogLevel.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public enum NetworkErrorCode {
        invalidRequest(C13449BR.negativeOptionDrawable),
        invalidResponse(C13449BR.networkBadgeUrl),
        unknownContentType(C13449BR.networkBadgeVisible),
        bodyNotObjectType(C13449BR.nonProfileFollowButtonText),
        financeError(C13449BR.notes),
        maxRetryCount(C13449BR.nrPlayShareParticipants),
        notTrusted(C13449BR.numberSongs),
        failedToConnect(C13449BR.offline),
        invalidBody(C13449BR.onClickListener),
        missingSignedActionHeaders(C13449BR.onHeaderClickListener),
        missingSignedActionField(C13449BR.outOfSync),
        missingRedirectHeaderValue(C13449BR.outlineResource),
        networkInitFailed(315),
        tryAgainLater(316);

        public final int value;

        NetworkErrorCode(int i10) {
            this.value = i10;
        }

        public NetworkErrorCode intern() {
            for (NetworkErrorCode networkErrorCode : values()) {
                if (networkErrorCode.value == this.value) {
                    return networkErrorCode;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        NetworkErrorCode(NetworkErrorCode networkErrorCode) {
            this.value = networkErrorCode.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public enum PurchaseErrorCode {
        purchaseFailed(1300);

        public final int value;

        PurchaseErrorCode(int i10) {
            this.value = i10;
        }

        public PurchaseErrorCode intern() {
            for (PurchaseErrorCode purchaseErrorCode : values()) {
                if (purchaseErrorCode.value == this.value) {
                    return purchaseErrorCode;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        PurchaseErrorCode(PurchaseErrorCode purchaseErrorCode) {
            this.value = purchaseErrorCode.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public enum RatingsInfoMediaType {
        All((byte) 0),
        Apps((byte) 1),
        Books((byte) 2),
        Music((byte) 3),
        Podcasts((byte) 4),
        Video((byte) 5);

        public final byte value;

        RatingsInfoMediaType(byte b10) {
            this.value = b10;
        }

        public RatingsInfoMediaType intern() {
            for (RatingsInfoMediaType ratingsInfoMediaType : values()) {
                if (ratingsInfoMediaType.value == this.value) {
                    return ratingsInfoMediaType;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        RatingsInfoMediaType(RatingsInfoMediaType ratingsInfoMediaType) {
            this.value = ratingsInfoMediaType.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public enum RatingsUseCase {
        None((byte) 0),
        ScreenTime((byte) 1);

        public final byte value;

        RatingsUseCase(byte b10) {
            this.value = b10;
        }

        public RatingsUseCase intern() {
            for (RatingsUseCase ratingsUseCase : values()) {
                if (ratingsUseCase.value == this.value) {
                    return ratingsUseCase;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        RatingsUseCase(RatingsUseCase ratingsUseCase) {
            this.value = ratingsUseCase.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore::AcceptPrivacyTask")
    public enum Status {
        none(0),
        acceptedCurrent(1),
        acceptedPrevious(2),
        rejected(3);

        public final int value;

        Status(int i10) {
            this.value = i10;
        }

        public Status intern() {
            for (Status status : values()) {
                if (status.value == this.value) {
                    return status;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        Status(Status status) {
            this.value = status.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore::URLPatternMatcher")
    public enum Type {
        dynamic((byte) 0),
        web((byte) 1),
        webLegacy((byte) 2);

        public final byte value;

        Type(byte b10) {
            this.value = b10;
        }

        public Type intern() {
            for (Type type : values()) {
                if (type.value == this.value) {
                    return type;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        Type(Type type) {
            this.value = type.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public enum UserInterfaceStyle {
        unspecified((byte) 0),
        light((byte) 1),
        dark((byte) 2);

        public final byte value;

        UserInterfaceStyle(byte b10) {
            this.value = b10;
        }

        public UserInterfaceStyle intern() {
            for (UserInterfaceStyle userInterfaceStyle : values()) {
                if (userInterfaceStyle.value == this.value) {
                    return userInterfaceStyle;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        UserInterfaceStyle(UserInterfaceStyle userInterfaceStyle) {
            this.value = userInterfaceStyle.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public enum ViewAnimation {
        none((byte) 0),
        push((byte) 1),
        pop((byte) 2);

        public final byte value;

        ViewAnimation(byte b10) {
            this.value = b10;
        }

        public ViewAnimation intern() {
            for (ViewAnimation viewAnimation : values()) {
                if (viewAnimation.value == this.value) {
                    return viewAnimation;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        ViewAnimation(ViewAnimation viewAnimation) {
            this.value = viewAnimation.value;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'all' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public static final class ViewRectEdges {
        private static final /* synthetic */ ViewRectEdges[] $VALUES;
        public static final ViewRectEdges all;
        public static final ViewRectEdges bottom;
        public static final ViewRectEdges left;
        public static final ViewRectEdges none = new ViewRectEdges("none", 0, (byte) 0);
        public static final ViewRectEdges right;
        public static final ViewRectEdges top;
        public final byte value;

        private static /* synthetic */ ViewRectEdges[] $values() {
            return new ViewRectEdges[]{none, top, left, bottom, right, all};
        }

        static {
            ViewRectEdges viewRectEdges = new ViewRectEdges("top", 1, (byte) 1);
            top = viewRectEdges;
            ViewRectEdges viewRectEdges2 = new ViewRectEdges(TtmlNode.LEFT, 2, (byte) 2);
            left = viewRectEdges2;
            ViewRectEdges viewRectEdges3 = new ViewRectEdges("bottom", 3, (byte) 4);
            bottom = viewRectEdges3;
            ViewRectEdges viewRectEdges4 = new ViewRectEdges(TtmlNode.RIGHT, 4, (byte) 8);
            right = viewRectEdges4;
            all = new ViewRectEdges("all", 5, (byte) (viewRectEdges.value | viewRectEdges2.value | viewRectEdges3.value | viewRectEdges4.value));
            $VALUES = $values();
        }

        private ViewRectEdges(String str, int i10, byte b10) {
            super(str, i10);
            this.value = b10;
        }

        public static ViewRectEdges valueOf(String str) {
            return (ViewRectEdges) Enum.valueOf(ViewRectEdges.class, str);
        }

        public static ViewRectEdges[] values() {
            return (ViewRectEdges[]) $VALUES.clone();
        }

        public ViewRectEdges intern() {
            for (ViewRectEdges viewRectEdges : values()) {
                if (viewRectEdges.value == this.value) {
                    return viewRectEdges;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        private ViewRectEdges(String str, int i10, ViewRectEdges viewRectEdges) {
            super(str, i10);
            this.value = viewRectEdges.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("AMSCore")
    public enum WebContainerErrorCode {
        usePrimaryKeychainNotSupported(1500),
        includeAuthKitTokensNotSupported(1501),
        includeiCloudTokensNotSupported(1502),
        requiresCellularAccessNotSupported(1503),
        mescalNotSupported(1504),
        failedToGetJSAccount(1505),
        failedToGetAccountFromDSID(1506),
        failedToGetAccountFromContext(1507),
        featureNotSupported(1508),
        networkActionParseFailed(1510),
        networkActionRunFailed(1511),
        networkActionInvalidHeader(1512),
        networkActionInvalidMethod(1513),
        networkActionInvalidUrl(1514),
        networkActionExecuteFailed(1515),
        networkActionParseResultFailed(1516),
        metricsActionFailedToEnqueueMetrics(1517),
        invalidPageModel(1518),
        fetchMetricsIdentifierActionParseFailed(1519),
        fetchMetricsIdentifierActionRunFailed(1520),
        fetchMetricsIdentifierActionInvalidArgument(1521),
        fetchMetricsIdentifierActionMissingProvider(1522),
        dialogActionParseFailed(1523),
        resolveFailed(1524);

        public final int value;

        WebContainerErrorCode(int i10) {
            this.value = i10;
        }

        public WebContainerErrorCode intern() {
            for (WebContainerErrorCode webContainerErrorCode : values()) {
                if (webContainerErrorCode.value == this.value) {
                    return webContainerErrorCode;
                }
            }
            return this;
        }

        @Override // java.lang.Enum
        public String toString() {
            return intern().name();
        }

        WebContainerErrorCode(WebContainerErrorCode webContainerErrorCode) {
            this.value = webContainerErrorCode.value;
        }
    }

    static {
        Loader.load();
    }

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer Accept();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer AcceptLanguage();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::WebJSEvents")
    @Cast({"const AMSCore::WebJSEvent*"})
    public static native StringView AccessibilityChange();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::WebJSEvents")
    @Cast({"const AMSCore::WebJSEvent*"})
    public static native StringView AccountChange();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::WebJSAccountParameters")
    @Const
    public static native BytePointer AccountFlags();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String AccountFlagsURL();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String AccountFlowURLPatterns();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String AccountImageTTL();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String AccountImageURL();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::Log::Categories")
    @Cast({"const AMSCore::Log::Category*"})
    public static native StringView Accounts();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::WebJSAccountParameters")
    @Const
    public static native BytePointer Active();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::Log::Categories")
    @Cast({"const AMSCore::Log::Category*"})
    public static native StringView AgeAssurance();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String AgeGroupContentPolicyVideoURLKey();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String AgeSignalResolutionEnabled();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer AltDSID();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore")
    public static native BytePointer AndroidErrnoCode();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String AnisetteAMDDomains();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String AnisetteAMDFinishProvisioning();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String AnisetteAMDMachineSyncURL();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String AnisetteMDDomains();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String AnisetteMDFinishProvisioning();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String AnisetteMDMachineSyncURL();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer AppContext();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String AppleAgeData();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String AppleAgeSignal();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer AppleTimingApp();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer ApsRelayDidFallback();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemProperties")
    @Const
    public static native StringView Attributes();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String AuthenticateBasicURL();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer Authorization();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String BackgroundUpdateProduct();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemProperties")
    @Const
    public static native StringView Badge();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::Log::Categories")
    @Cast({"const AMSCore::Log::Category*"})
    public static native StringView Bag();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String BatchMarketingItemsMediaAPIHost();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String BootstrapUpgradeToken();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemActionProperties")
    @Const
    public static native StringView Buy();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::WebJSEvents")
    @Cast({"const AMSCore::WebJSEvent*"})
    public static native StringView BuyConfirmed();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemActionProperties")
    @Const
    public static native StringView BuyParams();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String BuyProduct();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String BuyProductOverrideAddOn();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String BuyProductOverrideAppSalableBundle();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String BuyProductOverrideApplication();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String BuyProductOverrideBooklet();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String BuyProductOverridePiece();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String BuyProductOverridePlayList();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String BuyProductOverridePublication();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String BuyProductOverridePublicationChapter();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String BuyProductOverrideSeasonPass();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String BuyProductOverrideSoftware();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String BuyProductOverrideSong();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String BuyProductOverrideVideo();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer CacheControl();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer CachePolicy();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemActionProperties")
    @Const
    public static native StringView CallToActionLabel();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::Log::Categories")
    @Cast({"const AMSCore::Log::Category*"})
    public static native StringView CampaignAttribution();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String CampaignEndpointV2();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemProperties")
    @Const
    public static native StringView CampaignIdentifier();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String CampaignIgnoreMarketingQueryParam();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String CampaignOnDeviceCleanupDisabled();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String CampaignQueryParamsGatingServerCall();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String CampaignQueryParamsToBeIgnored();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String CampaignQueryParamsToBeRemoved();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemActionProperties")
    @Const
    public static native StringView CarrierLink();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::Log::Categories")
    @Cast({"const AMSCore::Log::Category*"})
    public static native StringView ChannelLink();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer ClientApplication();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer ClientCorrelationKey();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String CommerceBuyURLs();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys::CommerceUIURLsKeys")
    @Const
    public static native String CommerceUIURLPatterns();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String CommerceUIURLs();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer ContentEncoding();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer ContentType();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemProperties")
    @Const
    public static native StringView Contents();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer Cookie();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String CountryCode();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::WebJSAccountParameters")
    @Const
    public static native BytePointer Credits();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore")
    public static native BytePointer CryptoErrorCode();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer DSID();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::Log::Categories")
    @Cast({"const AMSCore::Log::Category*"})
    public static native StringView Data();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys::MetricsProperty")
    @Const
    public static native String DeResFields();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::Log::Categories")
    @Cast({"const AMSCore::Log::Category*"})
    public static native StringView Default();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys::MetricsProperty")
    @Const
    public static native String DeniedEvents();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys::MetricsProperty")
    @Const
    public static native String DeniedFields();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemActionProperties")
    @Const
    public static native StringView Details();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::Log::Categories")
    @Cast({"const AMSCore::Log::Category*"})
    public static native StringView Dialog();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::WebJSEvents")
    @Cast({"const AMSCore::WebJSEvent*"})
    public static native StringView DidAppear();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::WebJSEvents")
    @Cast({"const AMSCore::WebJSEvent*"})
    public static native StringView DidDisappear();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys::MetricsProperty")
    @Const
    public static native String Disabled();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemActionProperties")
    @Const
    public static native StringView DisclaimerText();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemProperties")
    @Const
    public static native StringView Display();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String DownloadProduct();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsLoggingSubsystems")
    @Const
    @StdString
    public static native String DynamicUI();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys::CommerceUIURLsKeys")
    @Const
    public static native String DynamicURLPatterns();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsLoggingSubsystems")
    @Const
    @StdString
    public static native String Engagement();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore")
    public static native BytePointer EngagementPresented();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore")
    public static native BytePointer ErrorDescription();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore")
    public static native BytePointer ErrorFailureReason();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore")
    public static native BytePointer ErrorStatusCode();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore")
    public static native BytePointer ErrorURL();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer Etag();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer Expires();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String ExternalAppIntegrityHeaders();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String ExternalAppIntegrityPaths();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsLoggingSubsystems")
    @Const
    @StdString
    public static native String FPDI();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::Log::Categories")
    @Cast({"const AMSCore::Log::Category*"})
    public static native StringView FairPlay();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys::MetricsProperty::DeResFieldProperties")
    @Const
    public static native String FieldName();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore")
    public static native BytePointer FinanceErrorCode();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore")
    public static native BytePointer FinanceErrorFailureType();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::WebJSAccountParameters")
    @Const
    public static native BytePointer FirstName();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer GSTokenIdentifier();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String GUIDHeaderRegexes();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String GUIDRegexes();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String GUIDSchemes();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::ContentEncodings")
    public static native BytePointer Gzip();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::Log::Categories")
    @Cast({"const AMSCore::Log::Category*"})
    public static native StringView HAR();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore")
    public static native BytePointer HTTPResponseBody();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer HeaderDate();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::Log::Categories")
    @Cast({"const AMSCore::Log::Category*"})
    public static native StringView ITFE();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::WebJSAccountParameters")
    @Const
    public static native BytePointer IdMSServerProvidedData();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore")
    public static native BytePointer IdMSServerResponseMessage();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore")
    public static native BytePointer IdMSServerResponseStatusCode();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemProperties")
    @Const
    public static native StringView Identifier();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String InAppBuy();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemActionProperties")
    @Const
    public static native StringView InAppPurchaseOfferName();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemActionProperties")
    @Const
    public static native StringView Info();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemActionProperties")
    @Const
    public static native StringView IsActiveSubscription();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemActionProperties")
    @Const
    public static native StringView IsDefault();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemActionProperties")
    @Const
    public static native StringView IsFamily();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemActionProperties")
    @Const
    public static native StringView IsRecommended();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer IssuingProcess();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::ContentTypes")
    public static native BytePointer Json();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemActionProperties")
    @Const
    public static native StringView Kind();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String LanguageTag();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::WebJSAccountParameters")
    @Const
    public static native BytePointer LastName();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemActionProperties")
    @Const
    public static native StringView Link();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemActionProperties")
    @Const
    public static native StringView LinkParams();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemActionProperties")
    @Const
    public static native StringView LinkURL();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer Location();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String LogOut();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::AllowedAuthTypeHeaderValues")
    public static native BytePointer Loud();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer MMeDeviceID();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys::MetricsProperty::DeResFieldProperties")
    @Const
    public static native String Magnitude();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::WebJSAccountParameters")
    @Const
    public static native BytePointer ManagedAppleID();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys::CommerceUIURLsKeys")
    @Const
    public static native String MappedURLs();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemProperties")
    @Const
    public static native StringView MarketingArtwork();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String MarketingItemMediaAPIPath();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String MarketingItemMediaAPIRealmMappings();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::Log::Categories")
    @Cast({"const AMSCore::Log::Category*"})
    public static native StringView MediaAPI();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::WebJSEvents")
    @Cast({"const AMSCore::WebJSEvent*"})
    public static native StringView MediaQueryResultsChange();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String MescalSignSAPRequests();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String MescalSignSAPSetUp();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String MescalSignSAPSetUpCertificate();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String MescalSignedActions();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String Metrics();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String MetricsAutoDecorateConfigAccountSpecificField();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String MetricsAutoDecorateConfigDeviceSpecificField();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String MetricsAutoDecorateConfigFieldName();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String MetricsAutoDecorateConfigRotationInterval();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String MetricsAutoDecorateConfigs();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String MetricsAutoDecorateTopics();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"ActionType"})
    public static native String MetricsEventKeysActionType();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"Anonymous"})
    public static native String MetricsEventKeysAnonymous();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"BaseVersion"})
    public static native String MetricsEventKeysBaseVersion();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"BundleIdentifier"})
    public static native String MetricsEventKeysBundleIdentifier();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"BundleVersion"})
    public static native String MetricsEventKeysBundleVersion();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"CanaryIdentifier"})
    public static native String MetricsEventKeysCanaryIdentifier();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"ClientBuildType"})
    public static native String MetricsEventKeysClientBuildType();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"ClientIdentifier"})
    public static native String MetricsEventKeysClientIdentifier();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"EngagementMetrics"})
    public static native String MetricsEventKeysEngagementMetrics();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"HardwareBrand"})
    public static native String MetricsEventKeysHardwareBrand();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"HardwareFamily"})
    public static native String MetricsEventKeysHardwareFamily();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"HardwareModel"})
    public static native String MetricsEventKeysHardwareModel();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"Identifier"})
    public static native String MetricsEventKeysIdentifier();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"OperatingSystemBuildNumber"})
    public static native String MetricsEventKeysOperatingSystemBuildNumber();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"OperatingSystemName"})
    public static native String MetricsEventKeysOperatingSystemName();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"PageContext"})
    public static native String MetricsEventKeysPageContext();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"PageDetails"})
    public static native String MetricsEventKeysPageDetails();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"PageIdentifier"})
    public static native String MetricsEventKeysPageIdentifier();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"PageType"})
    public static native String MetricsEventKeysPageType();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"PageUrl"})
    public static native String MetricsEventKeysPageUrl();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"Platform"})
    public static native String MetricsEventKeysPlatform();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"PlatformVersion"})
    public static native String MetricsEventKeysPlatformVersion();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"StorefrontHeader"})
    public static native String MetricsEventKeysStorefrontHeader();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"TargetIdentifier"})
    public static native String MetricsEventKeysTargetIdentifier();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"TargetType"})
    public static native String MetricsEventKeysTargetType();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"TimePoint"})
    public static native String MetricsEventKeysTimePoint();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"TimezoneOffset"})
    public static native String MetricsEventKeysTimezoneOffset();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"Topic"})
    public static native String MetricsEventKeysTopic();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"Type"})
    public static native String MetricsEventKeysType();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    @Name({"Version"})
    public static native String MetricsEventKeysVersion();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String MetricsPerformanceCachedResponseSamplingRate();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String MetricsPerformanceLoadURLTopic();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String MetricsPerformanceSamplingRate();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String MetricsPerformanceSessionDuration();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys::MetricsProperty")
    @Const
    public static native String MetricsURL();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String MetricsUnregister();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::Log::Categories")
    @Cast({"const AMSCore::Log::Category*"})
    public static native StringView Network();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::WebJSEvents")
    @Cast({"const AMSCore::WebJSEvent*"})
    public static native StringView OTPReceived();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemActionProperties")
    @Const
    public static native StringView OfferName();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemProperties")
    @Const
    public static native StringView Offers();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MetricsEventKeys")
    @Const
    public static native String OperatingSystemBuildVersion();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::ContentTypes")
    public static native BytePointer Percent();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemProperties")
    @Const
    public static native StringView Placement();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::ContentTypes")
    public static native BytePointer Plist();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys::MetricsProperty")
    @Const
    public static native String PostFrequency();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemActionProperties")
    @Const
    public static native StringView PriceDifferenceForDisplay();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemActionProperties")
    @Const
    public static native StringView PriceForDisplay();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::Log::Categories")
    @Cast({"const AMSCore::Log::Category*"})
    public static native StringView Privacy();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String PrivacyAcknowledgementURL();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemActionProperties")
    @Const
    public static native StringView ProductCode();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::Log::Categories")
    @Cast({"const AMSCore::Log::Category*"})
    public static native StringView Purchase();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::Log::Categories")
    @Cast({"const AMSCore::Log::Category*"})
    public static native StringView Push();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::Log::Categories")
    @Cast({"const AMSCore::Log::Category*"})
    public static native StringView Ratings();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String RatingsProviderAppsAllURLKey();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String RatingsProviderAppsURLKey();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String RatingsProviderBooksAllURLKey();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String RatingsProviderBooksURLKey();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String RatingsProviderMediaAllURLKey();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String RatingsProviderMediaURLKey();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String RatingsProviderMusicAllURLKey();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String RatingsProviderMusicURLKey();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String RatingsProviderPodcastsAllURLKey();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String RatingsProviderPodcastsURLKey();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String RatingsProviderVideoAllURLKey();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String RatingsProviderVideoURLKey();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemProperties")
    @Const
    public static native StringView Relationships();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer RequestStorefront();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer RequestingProcess();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::Log::Categories")
    @Cast({"const AMSCore::Log::Category*"})
    public static native StringView ReviewGating();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String ReviewGatingEnabled();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String ReviewGatingGatingGroups();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String ReviewGatingGatingGroupsBundleIds();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String ReviewGatingGatingGroupsMinPromptInterval();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String ReviewGatingPromptInterval();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String ReviewGatingSessionCount();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String ReviewGatingSessionInterval();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::WebJSEvents")
    @Cast({"const AMSCore::WebJSEvent*"})
    public static native StringView RouteResolve();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::WebJSEvents")
    @Cast({"const AMSCore::WebJSEvent*"})
    public static native StringView SafariCallback();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::WebJSEvents")
    @Cast({"const AMSCore::WebJSEvent*"})
    public static native StringView SafeAreaInsetsDidChange();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys::MetricsProperty")
    @Const
    public static native String SamplingDuration();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys::MetricsProperty")
    @Const
    public static native String SamplingPercentage();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::Log::Categories")
    @Cast({"const AMSCore::Log::Category*"})
    public static native StringView Scheduling();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String SecondaryDeviceCreate();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String SecondaryDeviceStatus();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys::MetricsProperty")
    @Const
    public static native String SendDisabled();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore")
    public static native BytePointer ServerErrorCode();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemActionProperties")
    @Const
    public static native StringView ServiceTitle();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemProperties")
    @Const
    public static native StringView ServiceType();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemActionProperties")
    @Const
    public static native StringView ServiceTypes();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String ServiceTypesUsingGetUpsellAPI();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer SetCookie();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer SetStorefront();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys::MetricsProperty::DeResFieldProperties")
    @Const
    public static native String SignificantDigits();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::AllowedAuthTypeHeaderValues")
    public static native BytePointer Silent();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer Storefront();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String StorefrontSuffix();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::WebJSEvents")
    @Cast({"const AMSCore::WebJSEvent*"})
    public static native StringView SubscriptionChanged();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::Log")
    @Const
    public static native StringView Subsystem();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemProperties")
    @Const
    public static native StringView Subtitle();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemActionProperties")
    @Const
    public static native StringView SuccessAction();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::WebJSEvents")
    @Cast({"const AMSCore::WebJSEvent*"})
    public static native StringView TelephonyChange();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemProperties")
    @Const
    public static native StringView Template();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemProperties")
    @Const
    public static native StringView TemplateParameters();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer Timestamp();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer TimezoneOffset();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemProperties")
    @Const
    public static native StringView Title();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String TokenBackoffInterval();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String TokenBackoffMax();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String TokenRefreshPercentage();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String TokenRefreshTime();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String TokenServiceEnabled();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys::MetricsUnregisterProperty")
    @Const
    public static native String Topic();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String TrustedDomains();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemProperties")
    @Const
    public static native StringView Type();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::ContentTypes")
    public static native BytePointer UTF8String();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String UpdateProduct();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer UserAgent();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::WebJSAccountParameters")
    @Const
    public static native BytePointer Username();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::MarketingItemActionProperties")
    @Const
    public static native StringView ValueProposition();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::WebJSEvents")
    @Cast({"const AMSCore::WebJSEvent*"})
    public static native StringView VideoAuthorizationDenied();

    @Cast({"const AMSCore::ViewIndex"})
    @MemberGetter
    @Namespace("AMSCore")
    public static native long ViewIndexNotFound();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String VolumeStoreDownloadProduct();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    /* JADX INFO: renamed from: WT */
    public static native BytePointer m19694WT();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String WebAccountSummary();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys")
    @Const
    public static native String WebAuth();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::Log::Categories")
    @Cast({"const AMSCore::Log::Category*"})
    public static native StringView WebContainer();

    @ByRef
    @MemberGetter
    @Namespace("AMSCore::BagKeys::CommerceUIURLsKeys")
    @Const
    public static native String WebURLPatterns();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleAMD();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleAMDAction();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleAMDData();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleAMDM();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleActionSignature();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleAllowAuthTypes();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleAlternateId();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleApplicationSite();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleAuthServices();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleClientAppVerification();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleDSID();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleFPDISignature();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleGSToken();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleHBToken();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleIAppProvidedContext();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleIAppleID();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleICK();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleICKGen();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleIClientBundleId();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleIDDeviceUdid();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleIMD();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleIMDData();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleIMDM();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleIMDRInfo();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleIProxiedBundleId();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleIStableId();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleIdMSInternal();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleIdentityToken();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleIgnoreAccountConversion();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleInvokeAuth();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleJETT();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleMD();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleMDAction();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleMDData();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleMDM();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleOriginalURL();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XApplePEToken();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleRedirectURL();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleSBackoff();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleSBackoffServerInfo();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleSetCookie();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleSetUserCookie();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleUserAgent();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XAppleVersionNumber();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XCache();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XGuid();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XMMeClientInfo();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XMmeDeviceId();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::ContentTypes")
    public static native BytePointer XPlist();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XToken();

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer XXDC();

    @ByVal
    @Namespace("AMSCore::IdMS")
    @SharedPtr
    public static native IdMSBagService createEmptyIdMSBagService(@ByRef @Const Session session);

    @ByVal
    @Namespace("AMSCore::IdMS")
    @SharedPtr
    public static native IdMSBagService createEmptyIdMSBagService(@ByRef @Const Session session, @Cast({"AMSCore::IdMS::Environment"}) byte b10);

    @ByVal
    @Namespace("AMSCore::IdMS")
    @SharedPtr
    public static native IdMSBagService createFakeIdMSBagService(@ByRef @Const Session session, @ByVal StringStringMap stringStringMap);

    @ByVal
    @Namespace("AMSCore::IdMS")
    @SharedPtr
    public static native IdMSBagService createFakeIdMSBagService(@ByRef @Const Session session, @ByVal StringStringMap stringStringMap, @Cast({"AMSCore::IdMS::Environment"}) byte b10);

    @ByVal
    @Namespace("AMSCore::IdMS")
    @SharedPtr
    public static native IdMSBagService createIdMSBagService(@ByRef @Const Session session);

    @ByVal
    @Namespace("AMSCore::IdMS")
    @SharedPtr
    public static native IdMSBagService createIdMSBagService(@ByRef @Const Session session, @Cast({"AMSCore::IdMS::Environment"}) byte b10);

    @ByVal
    @Namespace("AMSCore::IdMS")
    public static native LoadURLMetricsEventConfig defaultUrlMetricsConfig();

    @ByVal
    @Namespace("AMSCore::JsonData")
    public static native DataBuffer encode(@ByRef @Const AMSAnyImpl aMSAnyImpl);

    @ByVal
    @Namespace("AMSCore::JsonData")
    public static native DataBuffer encode(@ByRef @Const AMSAnyImpl aMSAnyImpl, @Cast({"AMSCore::JsonData::EncodeOptions"}) byte b10);

    @ByVal
    @Namespace("AMSCore::JsonData")
    public static native DataBuffer encode(@ByRef @Const AMSAnyMapImpl aMSAnyMapImpl);

    @ByVal
    @Namespace("AMSCore::JsonData")
    public static native DataBuffer encode(@ByRef @Const AMSAnyMapImpl aMSAnyMapImpl, @Cast({"AMSCore::JsonData::EncodeOptions"}) byte b10);

    @ByVal
    @Namespace("AMSCore::JsonData")
    public static native DataBuffer encode(@ByRef @Const AMSAnyVectorImpl aMSAnyVectorImpl);

    @ByVal
    @Namespace("AMSCore::JsonData")
    public static native DataBuffer encode(@ByRef @Const AMSAnyVectorImpl aMSAnyVectorImpl, @Cast({"AMSCore::JsonData::EncodeOptions"}) byte b10);

    @ByRef
    @Cast({"std::ostream*"})
    @Namespace("AMSCore::JsonData")
    public static native Pointer encode(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @Cast({"AMSCore::AgeGroupContentPolicyMediaType"}) byte b10);

    @ByRef
    @Cast({"std::ostream*"})
    @Namespace("AMSCore::JsonData")
    public static native Pointer encode(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @ByRef @Const AMSURL amsurl);

    @ByRef
    @Cast({"std::ostream*"})
    @Namespace("AMSCore::JsonData")
    public static native Pointer encode(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @ByRef @Const AgeGroupContentPolicy ageGroupContentPolicy);

    @ByRef
    @Cast({"std::ostream*"})
    @Namespace("AMSCore::JsonData")
    public static native Pointer encode(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @ByRef @Const ContentRating contentRating);

    @ByRef
    @Cast({"std::ostream*"})
    @Namespace("AMSCore::JsonData")
    public static native Pointer encode(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @ByRef @Const Error error);

    @ByRef
    @Cast({"std::ostream*"})
    @Namespace("AMSCore::JsonData")
    public static native Pointer encode(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @ByRef @Const ExecuteHTTPRequestBindings.Options options2);

    @ByRef
    @Cast({"std::ostream*"})
    @Namespace("AMSCore::JsonData")
    public static native Pointer encode(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @ByRef @Const HTTPRequest hTTPRequest);

    @ByRef
    @Cast({"std::ostream*"})
    @Namespace("AMSCore::JsonData")
    public static native Pointer encode(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @ByRef @Const HTTPResponse hTTPResponse);

    @ByRef
    @Cast({"std::ostream*"})
    @Namespace("AMSCore::JsonData")
    public static native Pointer encode(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @ByRef @Const IdMSStaticBag idMSStaticBag);

    @ByRef
    @Cast({"std::ostream*"})
    @Namespace("AMSCore::JsonData")
    public static native Pointer encode(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @ByRef @Const RatingSystem ratingSystem);

    @ByRef
    @Cast({"std::ostream*"})
    @Namespace("AMSCore::JsonData")
    public static native Pointer encode(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @ByRef @Const RatingsStorefront ratingsStorefront);

    @ByRef
    @Cast({"std::ostream*"})
    @Namespace("AMSCore::JsonData")
    public static native Pointer encode(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @ByRef @Const WebClientContext webClientContext);

    @ByRef
    @Cast({"std::ostream*"})
    @Namespace("AMSCore::JsonData")
    public static native Pointer encode(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @ByRef @Const AMSAnyImpl aMSAnyImpl);

    @ByRef
    @Cast({"std::ostream*"})
    @Namespace("AMSCore::JsonData")
    public static native Pointer encode(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @ByRef @Const AMSAnyMapImpl aMSAnyMapImpl);

    @ByRef
    @Cast({"std::ostream*"})
    @Namespace("AMSCore::JsonData")
    public static native Pointer encode(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @ByRef @Const AMSAnyVectorImpl aMSAnyVectorImpl);

    @Cast({"bool"})
    @Name({"operator =="})
    @Namespace("AMSCore")
    public static native boolean equals(@ByRef @Const AccountChangedMetadata accountChangedMetadata, @ByRef @Const AccountChangedMetadata accountChangedMetadata2);

    @Cast({"bool"})
    @Name({"operator =="})
    @Namespace("AMSCore")
    public static native boolean equals(@ByRef @Const Error error, @ByRef @Const Error error2);

    @Cast({"AMSCore::JsonData::EncodeOptions"})
    @Namespace("AMSCore::JsonData")
    public static native byte getEncodeOptions(@ByRef @Cast({"std::ostream*"}) Pointer pointer);

    @Namespace("AMSCore")
    @StdString
    public static native BytePointer getHTTPParameterAction();

    @Namespace("AMSCore")
    @StdString
    public static native BytePointer getHTTPParameterAppleAccount();

    @Namespace("AMSCore")
    @StdString
    public static native BytePointer getHTTPParameterCacheBuster();

    @Namespace("AMSCore")
    @StdString
    public static native BytePointer getHTTPParameterCreateSession();

    @Namespace("AMSCore")
    @StdString
    public static native BytePointer getHTTPParameterDSID();

    @Namespace("AMSCore")
    @StdString
    public static native BytePointer getHTTPParameterDeviceGUID();

    @Namespace("AMSCore")
    @StdString
    public static native BytePointer getHTTPParameterPassword();

    @Namespace("AMSCore")
    @StdString
    public static native BytePointer getHTTPParameterRememberMyPassword();

    @Namespace("AMSCore")
    @StdString
    public static native BytePointer getHTTPParameterURL();

    @Namespace("AMSCore")
    @StdString
    public static native BytePointer getHTTPParameterUsername();

    @ByVal
    @Namespace("AMSCore")
    @SharedPtr
    public static native FinanceRequestHandlerAdaptor getIHandlerAsFinanceHandler(@ByRef @Const @SharedPtr IHandlerAdaptor iHandlerAdaptor);

    @Cast({"const char*"})
    @MemberGetter
    @Namespace("AMSCore::HTTPHeaders")
    public static native BytePointer iCloudDSID();

    @Namespace("AMSCore")
    public static native void logCurrentException();

    @Namespace("AMSCore")
    public static native void makeAnisetteV3Provider(@ByVal Session session, @ByVal @SharedPtr NativeAnisetteProviderAdaptor nativeAnisetteProviderAdaptor);

    @ByVal
    @Name({"make"})
    @Namespace("AMSCore::WebActions::Buy")
    public static native ExpectedIWebAction makeBuyAction(@ByRef @Const AMSAnyMapImpl aMSAnyMapImpl, @ByVal @Cast({"", "std::shared_ptr<AMSCore::WebClientContext>"}) @SharedPtr WebClientContext webClientContext);

    @ByVal
    @Namespace("AMSCore")
    public static native ExpectedIFairPlayDeviceIdentityProvider makeDlopenNativeFairPlayDeviceIdentityProvider(@ByRef @Const Session session, @StdString String str);

    @ByVal
    @Namespace("AMSCore")
    public static native ExpectedIFairPlayDeviceIdentityProvider makeDlopenNativeFairPlayDeviceIdentityProvider(@ByRef @Const Session session, @StdString BytePointer bytePointer);

    @ByVal
    @Namespace("AMSCore::URLPatternMatcher")
    public static native ExpectedAMSURL map(@ByVal AMSURL amsurl, @ByRef IBag iBag);

    @ByVal
    @ExpectedEnumAdapter
    @Namespace("AMSCore::URLPatternMatcher")
    public static native ExpectedByte match(@ByVal AMSURL amsurl, @ByRef IBag iBag);

    @Cast({"bool"})
    @Name({"operator !="})
    @Namespace("AMSCore")
    public static native boolean notEquals(@ByRef @Const Error error, @ByRef @Const Error error2);

    @ByVal
    @Name({"parseBuyParams"})
    @Namespace("AMSCore::PurchaseTask")
    public static native ExpectedAMSAnyMapImpl parseBuyParams(@StdString String str);

    @ByVal
    @Namespace("AMSCore::IdMSBackfillAuthenticationTask")
    public static native AuthenticateResultTask perform(@ByVal Session session, @ByVal BagService bagService, @ByVal @SharedPtr IdMSBagService idMSBagService, @ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor);

    @ByVal
    @Namespace("AMSCore::CredentialsAuthenticateTask")
    public static native AuthenticateResultTask perform(@ByVal Session session, @ByRef(true) CredentialsAuthenticateTaskOptions credentialsAuthenticateTaskOptions);

    @ByVal
    @Namespace("AMSCore::ChannelLinkTask")
    public static native ChannelLinkResultTask perform(@ByVal Session session, @ByVal ChannelLinkTaskOptions channelLinkTaskOptions);

    @ByVal
    @StdMove
    @Namespace("AMSCore::HandleDialogResultTask")
    public static native UnitTask perform(@ByVal Session session, @ByVal DialogResult dialogResult, @ByVal @Cast({"const AMSCore::IBundleInfo*"}) @SharedPtr BundleInfoWrapper bundleInfoWrapper);

    @ByVal
    @StdMove
    @Namespace("AMSCore::IdMS::HeartbeatTask")
    public static native UnitTask perform(@ByVal Session session, @ByVal @SharedPtr IdMSBagService idMSBagService, @ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor, @Cast({"AMSCore::IdMS::HeartbeatTask::LivenessReason"}) byte b10);

    @StdMove("AMSCore::Task<>")
    @Name({"perform"})
    @Namespace("AMSCore::CheckAgeMismatchTask")
    public static native UnitTask performCheckAgeMismatchTask(@ByVal Session session, @ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor, @ByVal BagService bagService, @ByVal @SharedPtr("AMSCore::ExecuteHTTPRequestTask::IHandler") @Cast({"", "std::shared_ptr<AMSCore::ExecuteHTTPRequestTask::IHandler>"}) @ByPtr IHandlerAdaptor iHandlerAdaptor, @ByVal ExternalAgeSignalsOptional externalAgeSignalsOptional);

    @ByVal
    @Name({"perform"})
    @Namespace("AMSCore::GetAgeSignalsTask")
    public static native AgeSignalsOptionalTask performGetAgeSignalsTask(@ByVal Session session, @ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor, @ByVal BagService bagService, @ByVal ExternalAgeSignalsOptional externalAgeSignalsOptional);

    @ByVal
    @Namespace("AMSCore")
    public static native HTTPResponseTask performICloudAuthentication(@ByVal Session session, @ByVal @SharedPtr IdMSBagService idMSBagService, @ByVal AMSURL amsurl, @StdString String str);

    @ByVal
    @Namespace("AMSCore")
    public static native HTTPResponseTask performICloudAuthentication(@ByVal Session session, @ByVal @SharedPtr IdMSBagService idMSBagService, @ByVal AMSURL amsurl, @StdString BytePointer bytePointer);

    @ByVal
    @Name({"perform"})
    @Namespace("AMSCore::PurchaseTask")
    public static native PurchaseTaskResultTask performPurchaseTask(@ByVal Session session, @ByRef(true) PurchaseTaskOptions purchaseTaskOptions);

    @ByVal
    @Namespace("AMSCore::IdMS::HeartbeatTask")
    public static native TimePointTask performScheduled(@ByVal Session session, @ByVal @SharedPtr IdMSBagService idMSBagService, @ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor);

    @ByVal
    @Namespace("AMSCore::IdMS::HeartbeatTask")
    public static native TimePointTask performScheduled(@ByVal Session session, @ByVal @SharedPtr IdMSBagService idMSBagService, @ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor, @Cast({"bool"}) boolean z10, @ByVal(nullValue = "AMSCore::TimePoint(AMSCore::Clock::now())") Chrono.TimePoint timePoint);

    @ByVal
    @StdMove
    @Namespace("AMSCore::SignOutTask")
    public static native UnitTask performSignOut(@ByVal Session session, @ByVal BagService bagService, @ByVal @SharedPtr IdMSBagService idMSBagService, @ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor);

    @ByRef
    @Cast({"std::ostream*"})
    @Namespace("AMSCore::Log")
    public static native Pointer setRedaction(@ByRef @Cast({"std::ostream*"}) Pointer pointer);

    @ByRef
    @Cast({"std::ostream*"})
    @Namespace("AMSCore::Log")
    public static native Pointer setRedaction(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @Cast({"bool"}) boolean z10);

    @ByRef
    @Namespace("AMSCore::IData")
    @Cast({"std::ostream*"})
    @Name({"operator <<"})
    public static native Pointer shiftLeft(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @ByVal @Cast({"AMSCore::IData::Encoding"}) byte b10);

    @ByRef
    @Namespace("AMSCore")
    @Cast({"std::ostream*"})
    @Name({"operator <<"})
    public static native Pointer shiftLeft(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @ByRef @Cast({"AMSCore::INativeAnisetteProvider::AnisetteType"}) @Const int i10);

    @ByRef
    @Namespace("AMSCore")
    @Cast({"std::ostream*"})
    @Name({"operator <<"})
    public static native Pointer shiftLeft(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @ByRef @Const AgeGroupContentPolicy ageGroupContentPolicy);

    @ByRef
    @Namespace("AMSCore::AcceptPrivacyTask")
    @Cast({"std::ostream*"})
    @Name({"operator <<"})
    public static native Pointer shiftLeft(@ByRef @Cast({"std::ostream*"}) Pointer pointer, Status status);

    @ByRef
    @Namespace("AMSCore")
    @Cast({"std::ostream*"})
    @Name({"operator <<"})
    public static native Pointer shiftLeft(@ByRef @Cast({"std::ostream*"}) Pointer pointer, Type type);

    @ByRef
    @Namespace("AMSCore")
    @Cast({"std::ostream*"})
    @Name({"operator <<"})
    public static native Pointer shiftLeft(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @ByRef @Const BagService bagService);

    @ByRef
    @Namespace("AMSCore")
    @Cast({"std::ostream*"})
    @Name({"operator <<"})
    public static native Pointer shiftLeft(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @ByRef @Const ContentRating contentRating);

    @ByRef
    @Namespace("AMSCore")
    @Cast({"std::ostream*"})
    @Name({"operator <<"})
    public static native Pointer shiftLeft(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @ByRef @Const INativeAnisetteProvider.OTPResponse oTPResponse);

    @ByRef
    @Namespace("AMSCore")
    @Cast({"std::ostream*"})
    @Name({"operator <<"})
    public static native Pointer shiftLeft(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @ByRef @Const MarketingItem marketingItem);

    @ByRef
    @Namespace("AMSCore")
    @Cast({"std::ostream*"})
    @Name({"operator <<"})
    public static native Pointer shiftLeft(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @ByRef @Const RatingSystem ratingSystem);

    @ByRef
    @Namespace("AMSCore")
    @Cast({"std::ostream*"})
    @Name({"operator <<"})
    public static native Pointer shiftLeft(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @ByRef @Const RatingsStorefront ratingsStorefront);

    @Cast({"bool"})
    @Namespace("AMSCore::Log")
    public static native boolean shouldRedact();

    @Cast({"bool"})
    @Namespace("AMSCore::Log")
    public static native boolean shouldRedact(@ByRef @Cast({"std::ostream*"}) Pointer pointer);

    @Cast({"AMSCore::IHTTPMethod"})
    @Namespace("AMSCore")
    public static native int toHTTPMethod(@ByVal StringView stringView);

    @ByVal
    @Namespace("AMSCore")
    public static native StringView toString(@Cast({"AMSCore::Log::Level"}) byte b10);

    @Namespace("AMSCore")
    @StdString
    public static native BytePointer toString(@ByVal @Cast({"AMSCore::IMescalProvider::MescalType"}) int i10);

    @ByVal
    @Namespace("AMSCore")
    @SharedPtr
    public static native FinanceRequestHandlerAdaptor wrapFinanceRequestHandlerWithDefaultAuthContext(@ByRef @Const Session session, @ByVal @SharedPtr FinanceRequestHandlerAdaptor financeRequestHandlerAdaptor, @ByVal AuthContext authContext);
}
