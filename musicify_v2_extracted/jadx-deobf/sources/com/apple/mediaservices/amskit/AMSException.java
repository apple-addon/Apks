package com.apple.mediaservices.amskit;

import ai.InterfaceC8527d;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.PlaybackSource;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.utils.EnumC15503K;
import com.apple.mediaservices.amskit.bindings.Error;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent;
import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u0000 \"2\u00060\u0001j\u0002`\u0002:\u0003 !\"B;\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rBE\b\u0012\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\u0011BE\b\u0017\u0012\u0006\u0010\u000e\u001a\u00020\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\u0013B;\b\u0017\u0012\u0006\u0010\u000e\u001a\u00020\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\u0014BE\b\u0017\u0012\u0006\u0010\u000e\u001a\u00020\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\u0016BC\b\u0017\u0012\u0006\u0010\u000e\u001a\u00020\u0017\u0012\u0006\u0010\u0012\u001a\u00020\u0018\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\u0019J\b\u0010\u001f\u001a\u00020\u0006H\u0016R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0012\u001a\u00020\u00068FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001d\u0010\u001e¨\u0006#"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "amsErrorCode", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "errorMessage", "", "errorChain", "cause", "", "userInfo", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "<init>", "(Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "errorCode", "intErrorCode", "", "(Lcom/apple/mediaservices/amskit/AMSErrorCode;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "category", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "getErrorCode$annotations", "()V", "getCategory$annotations", "getCategory", "()Ljava/lang/String;", "toString", "ErrorCode", "Category", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class AMSException extends RuntimeException {
    public static final String AndroidErrnoCode = "Errno";
    public static final String AppleNSErrorCode = "nsErrorCode";
    public static final String AppleNSErrorDomain = "nsErrorDomain";
    public static final String AppleNSErrorUserInfo = "nsErrorUserInfo";
    public static final String CryptoErrorCode = "cryptoErrorCode";
    public static final String EngagementPresented = "engagementPresented";
    public static final String ErrorDescription = "description";
    public static final String ErrorFailureReason = "failureReason";
    public static final String ErrorStatusCode = "statusCode";
    public static final String ErrorURL = "url";
    public static final String FairPlayErrorCCode = "CCode";
    public static final String HTTPResponseBody = "httpBody";
    public static final String HTTPResponseCode = "httpCode";
    public static final String IdMSServerResponseMessage = "idms_em";
    public static final String IdMSServerResponseStatusCode = "idms_ec";
    public static final String MediaAPIErrorDescriptionMap = "MediaAPIErrorDescriptionMap";
    public static final String ServerErrorCode = "serverErrorCode";
    public final AMSErrorCode amsErrorCode;
    public final String errorChain;
    public final long errorCode;
    public final AMSAnyMap userInfo;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Generic' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSException$Category;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Generic", "Bag", "Network", "Accounts", "MediaAPI", "Jni", "Fairplay", "Dialog", "Compression", "Data", "Metrics", "Apple", "Idms", "Purchase", "ChannelLink", MetricsLoggingEvent.Subsystems.WebContainer, "ICloud", "AgeAssurance", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Category {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ Category[] $VALUES;
        public static final Category Accounts;
        public static final Category AgeAssurance;
        public static final Category Apple;
        public static final Category Bag;
        public static final Category ChannelLink;
        public static final Category Compression;
        public static final Category Data;
        public static final Category Dialog;
        public static final Category Fairplay;
        public static final Category Generic;
        public static final Category ICloud;
        public static final Category Idms;
        public static final Category Jni;
        public static final Category MediaAPI;
        public static final Category Metrics;
        public static final Category Network;
        public static final Category Purchase;
        public static final Category WebContainer;
        public final String value;

        private static final /* synthetic */ Category[] $values() {
            return new Category[]{Generic, Bag, Network, Accounts, MediaAPI, Jni, Fairplay, Dialog, Compression, Data, Metrics, Apple, Idms, Purchase, ChannelLink, WebContainer, ICloud, AgeAssurance};
        }

        static {
            Error.Companion companion = Error.INSTANCE;
            Generic = new Category("Generic", 0, companion.generic());
            Bag = new Category("Bag", 1, companion.bag());
            Network = new Category("Network", 2, companion.network());
            Accounts = new Category("Accounts", 3, companion.accounts());
            MediaAPI = new Category("MediaAPI", 4, companion.mediaAPI());
            Jni = new Category("Jni", 5, companion.jni());
            Fairplay = new Category("Fairplay", 6, companion.fairplay());
            Dialog = new Category("Dialog", 7, companion.dialog());
            Compression = new Category("Compression", 8, companion.compression());
            Data = new Category("Data", 9, companion.data());
            Metrics = new Category("Metrics", 10, companion.metrics());
            Apple = new Category("Apple", 11, companion.apple());
            Idms = new Category("Idms", 12, companion.idms());
            Purchase = new Category("Purchase", 13, companion.purchase());
            ChannelLink = new Category("ChannelLink", 14, companion.channelLink());
            WebContainer = new Category(MetricsLoggingEvent.Subsystems.WebContainer, 15, companion.webContainer());
            ICloud = new Category("ICloud", 16, companion.icloud());
            AgeAssurance = new Category("AgeAssurance", 17, companion.ageAssurance());
            Category[] categoryArr$values = $values();
            $VALUES = categoryArr$values;
            $ENTRIES = C17167h0.m21477e(categoryArr$values);
        }

        private Category(String str, int i10, String str2) {
            super(str, i10);
            this.value = str2;
        }

        public static InterfaceC18961a<Category> getEntries() {
            return $ENTRIES;
        }

        public static Category valueOf(String str) {
            return (Category) Enum.valueOf(Category.class, str);
        }

        public static Category[] values() {
            return (Category[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001b\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0003\bÑ\u0001\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0015\u0010Ô\u0001\u001a\u00030Õ\u00018F¢\u0006\b\u001a\u0006\bÖ\u0001\u0010×\u0001j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bbj\u0002\bcj\u0002\bdj\u0002\bej\u0002\bfj\u0002\bgj\u0002\bhj\u0002\bij\u0002\bjj\u0002\bkj\u0002\blj\u0002\bmj\u0002\bnj\u0002\boj\u0002\bpj\u0002\bqj\u0002\brj\u0002\bsj\u0002\btj\u0002\buj\u0002\bvj\u0002\bwj\u0002\bxj\u0002\byj\u0002\bzj\u0002\b{j\u0002\b|j\u0002\b}j\u0002\b~j\u0002\b\u007fj\u0003\b\u0080\u0001j\u0003\b\u0081\u0001j\u0003\b\u0082\u0001j\u0003\b\u0083\u0001j\u0003\b\u0084\u0001j\u0003\b\u0085\u0001j\u0003\b\u0086\u0001j\u0003\b\u0087\u0001j\u0003\b\u0088\u0001j\u0003\b\u0089\u0001j\u0003\b\u008a\u0001j\u0003\b\u008b\u0001j\u0003\b\u008c\u0001j\u0003\b\u008d\u0001j\u0003\b\u008e\u0001j\u0003\b\u008f\u0001j\u0003\b\u0090\u0001j\u0003\b\u0091\u0001j\u0003\b\u0092\u0001j\u0003\b\u0093\u0001j\u0003\b\u0094\u0001j\u0003\b\u0095\u0001j\u0003\b\u0096\u0001j\u0003\b\u0097\u0001j\u0003\b\u0098\u0001j\u0003\b\u0099\u0001j\u0003\b\u009a\u0001j\u0003\b\u009b\u0001j\u0003\b\u009c\u0001j\u0003\b\u009d\u0001j\u0003\b\u009e\u0001j\u0003\b\u009f\u0001j\u0003\b \u0001j\u0003\b¡\u0001j\u0003\b¢\u0001j\u0003\b£\u0001j\u0003\b¤\u0001j\u0003\b¥\u0001j\u0003\b¦\u0001j\u0003\b§\u0001j\u0003\b¨\u0001j\u0003\b©\u0001j\u0003\bª\u0001j\u0003\b«\u0001j\u0003\b¬\u0001j\u0003\b\u00ad\u0001j\u0003\b®\u0001j\u0003\b¯\u0001j\u0003\b°\u0001j\u0003\b±\u0001j\u0003\b²\u0001j\u0003\b³\u0001j\u0003\b´\u0001j\u0003\bµ\u0001j\u0003\b¶\u0001j\u0003\b·\u0001j\u0003\b¸\u0001j\u0003\b¹\u0001j\u0003\bº\u0001j\u0003\b»\u0001j\u0003\b¼\u0001j\u0003\b½\u0001j\u0003\b¾\u0001j\u0003\b¿\u0001j\u0003\bÀ\u0001j\u0003\bÁ\u0001j\u0003\bÂ\u0001j\u0003\bÃ\u0001j\u0003\bÄ\u0001j\u0003\bÅ\u0001j\u0003\bÆ\u0001j\u0003\bÇ\u0001j\u0003\bÈ\u0001j\u0003\bÉ\u0001j\u0003\bÊ\u0001j\u0003\bË\u0001j\u0003\bÌ\u0001j\u0003\bÍ\u0001j\u0003\bÎ\u0001j\u0003\bÏ\u0001j\u0003\bÐ\u0001j\u0003\bÑ\u0001j\u0003\bÒ\u0001j\u0003\bÓ\u0001¨\u0006Ø\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "ok", PlaybackSource.UNKNOWN, "cancelled", "inconsistentState", "invalidArgument", "invalidType", "noBag", "noProvider", "notFound", "notSupported", "timeout", "userCancelled", "failedToGetDeviceId", "valueMissing", "outOfMemory", "busy", "exists", "ioError", "patternMatchingFailed", "permissionDenied", "fileSystemError", "playServicesUnavailable", "noAccount", "authenticationFailed", "saveAccountFailed", "fetchAccountImageFailed", "underlyingAppleError", "mismatchAccount", "unsupportedRegion", "acceptPrivacyFailed", "mismatchAccountIdentifier", "invalidAccountState", "mismatchAccountDSID", "commerceAuthenticationFailed", "logoutFailed", "accountRemoveFailed", "invalidValue", "keyValueTypeMismatch", "loadFailed", "bagValueMissing", "createBagSnapshotFailed", "storefrontMissing", "invalidRequest", "invalidResponse", "unknownContentType", "bodyNotObjectType", "financeError", "maxRetryCount", "notTrusted", "failedToConnect", "invalidBody", "missingSignedActionHeaders", "missingSignedActionField", "missingRedirectHeaderValue", "networkInitFailed", "tryAgainLater", "mediaTokenServiceDisabled", "mediaTokenExpired", "mediaTokenRequestThrottled", "mediaTokenInvalid", "mediaBuildURLFailed", "mediaResourceNotFound", "mediaTokenLoadFailed", "mediaTokenSaveFailed", "noStorefront", "parseTokenFailed", "mediaTokenFetchFailed", "jniError", "makeMediaTokenFailed", "unknownExceptionType", "androidErrnoException", "jniCallObjectMethodFailed", "jniCallVoidMethodFailed", "jniCallBooleanMethodFailed", "jniCallLongMethodFailed", "jniStaticObjectMethodFailed", "jniFindClassFailed", "jniGetFieldIdFailed", "jniGetStaticFieldFailed", "jniGetLongFieldFailed", "jniGetIntFieldFailed", "jniFindObjectFieldFailed", "jniFindStaticObjectFieldFailed", "jniFindStaticObjectFieldNullableFailed", "jniGetObjectFieldFailed", "jniGetStaticObjectFieldFailed", "jniGetObjectFieldNullableFailed", "jniGetMethodIdFailed", "jniGetObjectClass", "jniGetStaticMethodID", "jniNewObjectFailed", "jniGetStringArrayFieldFailed", "mescalInitFailed", "mescalPrepareExchangeFailed", "mescalExchangeFailed", "mescalSignFailed", "mescalFailed", "getHWInfoFailed", "mescalFetchCertificateFailed", "mescalResetFailed", "mescalSignPayloadFailed", "mescalSessionFailed", "anisetteNotSupported", "ADISynchronizeFailed", "anisetteSyncMachineFailed", "anisetteProvisioningErase", "anisetteProvisioningEnd", "anisetteDeviceSupportInfo", "anisetteOTPRequest", "anisetteProvisioningStart", "anisetteGetGUID", "anisetteProvisioning", "failedImportKeyBag", "failedKeyBagSyncData", "failedKeyBagInit", "failedKeyBagNotSupported", "failedFPDIAttrInit", "failedFPDIAttrSetAttestationMode", "failedFPDIAttrSetContextStashingPolicy", "failedFPDICreate", "failedFPDIInit", "failedFPDISetup", "failedFPDISign", "failedFPDIDestroyAllContexts", "failedFPDIConfigParse", "failedFPDIInitNetworkError", "failedFPDISetupNetworkError", "failedFPDILoad", "noUrlProvider", "noDefaultAction", "dialogInterrupt", "dialogActionNotFound", "dialogUnknown", "bufferTooSmall", "compressionUnknown", "saveValueFailed", "getValueFailed", "dataTypeMismatch", "databaseError", "enqueueEventFailed", "metricsDbError", "invalidMetricsIdentifier", "wrappedNsError", "configFailed", "srpInitFailed", "srpCompleteFailed", "m2Mismatch", "idmsResponseError", "idmsAccountLoginFailed", "fetchUserInfoFailed", "heartBeatFailed", "idmsUpgradeFailed", "secondaryAuthFailed", "configValueMissing", "idmsAccountCKLoginFailed", "canCreateProfileFailed", "idmsServiceError", "backoffInfoMissing", "backoffInfoMalformed", "bootstrapFailed", "upgradeTokenFailed", "backfillTokensFailed", "missingPETToken", "srpCompleteParseFailed", "srpInitParseFailed", "srpSPDDecodeFailed", "idmsBagValueMissing", "missingTokenHeaders", "signOutFailed", "purchaseFailed", "channelLinkFailed", "channelLinkParamsMissing", "productCodeMissing", "inlineAuthenticationFailed", "accountMissing", "channelLinkInvalidBody", "channelLinkServerError", "usePrimaryKeychainNotSupported", "includeAuthKitTokensNotSupported", "includeiCloudTokensNotSupported", "requiresCellularAccessNotSupported", "mescalNotSupported", "failedToGetJSAccount", "failedToGetAccountFromDSID", "failedToGetAccountFromContext", "featureNotSupported", "networkActionParseFailed", "networkActionRunFailed", "networkActionInvalidHeader", "networkActionInvalidMethod", "networkActionInvalidUrl", "networkActionExecuteFailed", "networkActionParseResultFailed", "metricsActionFailedToEnqueueMetrics", "invalidPageModel", "fetchMetricsIdentifierActionParseFailed", "fetchMetricsIdentifierActionRunFailed", "fetchMetricsIdentifierActionInvalidArgument", "fetchMetricsIdentifierActionMissingProvider", "dialogActionParseFailed", "resolveFailed", "icloudAuthenticationFailed", "checkAgeMismatchFailed", "getAgeSignalsFailed", "getAppleAgeSignalsFailed", "externalAgeSignalsProviderFailed", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC8527d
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
        playServicesUnavailable(20),
        noAccount(100),
        authenticationFailed(101),
        saveAccountFailed(102),
        fetchAccountImageFailed(103),
        underlyingAppleError(104),
        mismatchAccount(106),
        unsupportedRegion(107),
        acceptPrivacyFailed(108),
        mismatchAccountIdentifier(109),
        invalidAccountState(110),
        mismatchAccountDSID(111),
        commerceAuthenticationFailed(112),
        logoutFailed(113),
        accountRemoveFailed(114),
        invalidValue(200),
        keyValueTypeMismatch(C13449BR.isActionDisabled),
        loadFailed(C13449BR.isActionModeActive),
        bagValueMissing(C13449BR.isActivated),
        createBagSnapshotFailed(C13449BR.isAddMusicMode),
        storefrontMissing(C13449BR.isAvailable),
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
        tryAgainLater(316),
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
        mediaTokenFetchFailed(410),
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
        jniGetStringArrayFieldFailed(574),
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
        failedFPDILoad(681),
        noUrlProvider(700),
        noDefaultAction(701),
        dialogInterrupt(702),
        dialogActionNotFound(703),
        dialogUnknown(799),
        bufferTooSmall(800),
        compressionUnknown(899),
        saveValueFailed(900),
        getValueFailed(901),
        dataTypeMismatch(902),
        databaseError(903),
        enqueueEventFailed(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE),
        metricsDbError(1001),
        invalidMetricsIdentifier(1002),
        wrappedNsError(1100),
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
        idmsBagValueMissing(1223),
        missingTokenHeaders(1224),
        signOutFailed(1225),
        purchaseFailed(1300),
        channelLinkFailed(1400),
        channelLinkParamsMissing(1401),
        productCodeMissing(1402),
        inlineAuthenticationFailed(1403),
        accountMissing(1404),
        channelLinkInvalidBody(1405),
        channelLinkServerError(1406),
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
        resolveFailed(1524),
        icloudAuthenticationFailed(1600),
        checkAgeMismatchFailed(1700),
        getAgeSignalsFailed(1701),
        getAppleAgeSignalsFailed(1702),
        externalAgeSignalsProviderFailed(1703);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        public final int value;

        ErrorCode(int i10) {
            this.value = i10;
        }

        public static InterfaceC18961a<ErrorCode> getEntries() {
            return $ENTRIES;
        }

        public final Category getCategory() {
            int i10 = this.value;
            if (i10 == 999) {
                return Category.Generic;
            }
            if (i10 >= 0 && i10 < 100) {
                return Category.Generic;
            }
            if (100 <= i10 && i10 < 200) {
                return Category.Accounts;
            }
            if (200 <= i10 && i10 < 300) {
                return Category.Bag;
            }
            if (300 <= i10 && i10 < 400) {
                return Category.Network;
            }
            if (400 <= i10 && i10 < 500) {
                return Category.MediaAPI;
            }
            if (500 <= i10 && i10 < 600) {
                return Category.Jni;
            }
            if (600 <= i10 && i10 < 700) {
                return Category.Fairplay;
            }
            if (700 <= i10 && i10 < 800) {
                return Category.Dialog;
            }
            if (800 <= i10 && i10 < 900) {
                return Category.Compression;
            }
            if (900 <= i10 && i10 < 999) {
                return Category.Data;
            }
            if (1000 <= i10 && i10 < 1100) {
                return Category.Metrics;
            }
            if (1100 <= i10 && i10 < 1200) {
                return Category.Apple;
            }
            if (1200 <= i10 && i10 < 1300) {
                return Category.Idms;
            }
            if (1300 <= i10 && i10 < 1400) {
                return Category.Purchase;
            }
            if (1400 <= i10 && i10 < 1500) {
                return Category.ChannelLink;
            }
            if (1500 <= i10 && i10 < 1600) {
                return Category.WebContainer;
            }
            if (1600 > i10 || i10 >= 1700) {
                return (1700 > i10 || i10 >= 1800) ? Category.Generic : Category.AgeAssurance;
            }
            return Category.ICloud;
        }
    }

    public /* synthetic */ AMSException(AMSErrorCode aMSErrorCode, String str, String str2, Throwable th2, AMSAnyMap aMSAnyMap, int i10, C19976g c19976g) {
        this(aMSErrorCode, str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? null : th2, (i10 & 16) != 0 ? null : aMSAnyMap);
    }

    public final String getCategory() {
        return this.amsErrorCode.getCategory().value;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb2 = new StringBuilder("AMSException(");
        sb2.append("errorCode=" + this.amsErrorCode + '[' + this.amsErrorCode.getValue() + "], ");
        StringBuilder sb3 = new StringBuilder("category=");
        sb3.append(this.amsErrorCode.getCategory());
        sb3.append(", ");
        sb2.append(sb3.toString());
        sb2.append("message=" + getMessage());
        AMSAnyMap aMSAnyMap = this.userInfo;
        if (aMSAnyMap != null && !aMSAnyMap.isEmpty()) {
            sb2.append(", userInfo=" + this.userInfo);
        }
        if (this.errorChain.length() > 0) {
            sb2.append(", errorChain=" + this.errorChain);
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AMSException(AMSErrorCode amsErrorCode, String errorMessage, String errorChain, Throwable th2, AMSAnyMap aMSAnyMap) {
        super(errorMessage, th2);
        C19981l.m26525g(amsErrorCode, "amsErrorCode");
        C19981l.m26525g(errorMessage, "errorMessage");
        C19981l.m26525g(errorChain, "errorChain");
        this.amsErrorCode = amsErrorCode;
        this.userInfo = aMSAnyMap;
        this.errorChain = errorChain;
        this.errorCode = amsErrorCode.getValue();
    }

    public /* synthetic */ AMSException(AMSErrorCode aMSErrorCode, int i10, String str, String str2, Throwable th2, AMSAnyMap aMSAnyMap, int i11, C19976g c19976g) {
        this(aMSErrorCode, i10, str, (i11 & 8) != 0 ? "" : str2, (i11 & 16) != 0 ? null : th2, (i11 & 32) != 0 ? null : aMSAnyMap);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private AMSException(AMSErrorCode aMSErrorCode, int i10, String str, String str2, Throwable th2, AMSAnyMap aMSAnyMap) {
        AMSErrorCode aMSErrorCode2 = aMSErrorCode == null ? AMSErrorCode.JNI.JniError : aMSErrorCode;
        if (aMSErrorCode == null) {
            str = "Unknown error code " + i10 + ": " + str;
        }
        this(aMSErrorCode2, str, str2, th2, aMSAnyMap);
    }

    public /* synthetic */ AMSException(int i10, String str, String str2, String str3, Throwable th2, AMSAnyMap aMSAnyMap, int i11, C19976g c19976g) {
        this(i10, str, (i11 & 4) != 0 ? "" : str2, (i11 & 8) != 0 ? "" : str3, (i11 & 16) != 0 ? null : th2, (i11 & 32) != 0 ? null : aMSAnyMap);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @InterfaceC8527d
    public AMSException(int i10, String errorMessage, String category, String errorChain, Throwable th2, AMSAnyMap aMSAnyMap) {
        this(AMSErrorCode.INSTANCE.fromInt(i10), i10, errorMessage, errorChain, th2, aMSAnyMap);
        C19981l.m26525g(errorMessage, "errorMessage");
        C19981l.m26525g(category, "category");
        C19981l.m26525g(errorChain, "errorChain");
    }

    public /* synthetic */ AMSException(int i10, String str, String str2, Throwable th2, AMSAnyMap aMSAnyMap, int i11, C19976g c19976g) {
        this(i10, str, (i11 & 4) != 0 ? "" : str2, (i11 & 8) != 0 ? null : th2, (i11 & 16) != 0 ? null : aMSAnyMap);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @InterfaceC8527d
    public AMSException(int i10, String errorMessage, String errorChain, Throwable th2, AMSAnyMap aMSAnyMap) {
        this(i10, errorMessage, "", errorChain, th2, aMSAnyMap);
        C19981l.m26525g(errorMessage, "errorMessage");
        C19981l.m26525g(errorChain, "errorChain");
    }

    @InterfaceC8527d
    public static /* synthetic */ void getCategory$annotations() {
    }

    @InterfaceC8527d
    public static /* synthetic */ void getErrorCode$annotations() {
    }

    public /* synthetic */ AMSException(long j10, String str, String str2, String str3, Throwable th2, AMSAnyMap aMSAnyMap, int i10, C19976g c19976g) {
        this(j10, str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? null : th2, (i10 & 32) != 0 ? null : aMSAnyMap);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @InterfaceC8527d
    public AMSException(long j10, String errorMessage, String category, String errorChain, Throwable th2, AMSAnyMap aMSAnyMap) {
        this((int) j10, errorMessage, category, errorChain, th2, aMSAnyMap);
        C19981l.m26525g(errorMessage, "errorMessage");
        C19981l.m26525g(category, "category");
        C19981l.m26525g(errorChain, "errorChain");
    }

    public /* synthetic */ AMSException(ErrorCode errorCode, Category category, String str, String str2, Throwable th2, AMSAnyMap aMSAnyMap, int i10, C19976g c19976g) {
        this(errorCode, category, str, (i10 & 8) != 0 ? "" : str2, (i10 & 16) != 0 ? null : th2, (i10 & 32) != 0 ? null : aMSAnyMap);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @InterfaceC8527d
    public AMSException(ErrorCode errorCode, Category category, String errorMessage, String errorChain, Throwable th2, AMSAnyMap aMSAnyMap) {
        this(errorCode.value, errorMessage, category.value, errorChain, th2, aMSAnyMap);
        C19981l.m26525g(errorCode, "errorCode");
        C19981l.m26525g(category, "category");
        C19981l.m26525g(errorMessage, "errorMessage");
        C19981l.m26525g(errorChain, "errorChain");
    }
}
