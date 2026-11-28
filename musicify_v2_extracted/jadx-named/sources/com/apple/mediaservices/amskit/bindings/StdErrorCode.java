package com.apple.mediaservices.amskit.bindings;

import ai.C8535l;
import ai.InterfaceC8534k;
import com.apple.mediaservices.amskit.AMSException;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import p388Sa.C5770G;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Error Handling/Error.hpp", "AMSKit/Android/Java/JNIException.hpp"})
@Namespace("::std")
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"error_code"})
public final class StdErrorCode extends Pointer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC8534k<Map<Integer, StdErrorCode>> errorCodeLookup$delegate = C8535l.m11031b(new C5770G(7));

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\t\u0010\bJ\u001a\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\n\u0010\bJ\u001a\u0010\u000b\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\u000b\u0010\bJ\u001a\u0010\f\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\f\u0010\bJ\u001a\u0010\r\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\r\u0010\bJ\u001a\u0010\u000e\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\u000e\u0010\bJ\u001a\u0010\u000f\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\u000f\u0010\bJ\u001a\u0010\u0010\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\u0010\u0010\bJ\u001a\u0010\u0011\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\u0011\u0010\bJ\u001a\u0010\u0012\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\u0012\u0010\bJ\u001a\u0010\u0013\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\u0013\u0010\bJ\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0014¢\u0006\u0004\b\u0007\u0010\u0015J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0016¢\u0006\u0004\b\u0007\u0010\u0017J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0018¢\u0006\u0004\b\u0007\u0010\u0019J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001a¢\u0006\u0004\b\u0007\u0010\u001bJ\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001c¢\u0006\u0004\b\u0007\u0010\u001dJ\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001e¢\u0006\u0004\b\u0007\u0010\u001fJ\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020 ¢\u0006\u0004\b\u0007\u0010!J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\"¢\u0006\u0004\b\u0007\u0010#J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020$¢\u0006\u0004\b\u0007\u0010%J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020&¢\u0006\u0004\b\u0007\u0010'J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020(¢\u0006\u0004\b\u0007\u0010)J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020*¢\u0006\u0004\b\u0007\u0010+J\u0015\u0010.\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/R'\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00066"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;", "", "<init>", "()V", "", "e", "Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "makeErrorCode", "(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "makeAccountsErrorCode", "makeBagErrorCode", "makeNetworkErrorCode", "makeMediaAPIErrorCode", "makeJNIErrorCode", "makeFairPlayErrorCode", "makeDialogErrorCode", "makeCompressionErrorCode", "makeDataErrorCode", "makeMetricsErrorCode", "makeAppleErrorCode", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;", "(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountsErrorCode;", "(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountsErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$BagErrorCode;", "(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$BagErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;", "(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MediaAPIErrorCode;", "(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MediaAPIErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$JNIErrorCode;", "(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$JNIErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$FairPlayErrorCode;", "(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$FairPlayErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;", "(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$CompressionErrorCode;", "(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$CompressionErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DataErrorCode;", "(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DataErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MetricsErrorCode;", "(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MetricsErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AppleErrorCode;", "(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AppleErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/AMSException;", "amsException", "fromAMSException", "(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "", "errorCodeLookup$delegate", "Lai/k;", "getErrorCodeLookup", "()Ljava/util/Map;", "errorCodeLookup", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        private final Map<Integer, StdErrorCode> getErrorCodeLookup() {
            return (Map) StdErrorCode.errorCodeLookup$delegate.getValue();
        }

        @ByVal
        @Name({"make_error_code"})
        @Namespace("::AMSCore")
        private final StdErrorCode makeAccountsErrorCode(@Cast({"::AMSCore::AccountsErrorCode"}) int e10) {
            return StdErrorCode.makeAccountsErrorCode(e10);
        }

        @ByVal
        @Name({"make_error_code"})
        @Namespace("::AMSCore")
        private final StdErrorCode makeAppleErrorCode(@Cast({"::AMSCore::AppleErrorCode"}) int e10) {
            return StdErrorCode.makeAppleErrorCode(e10);
        }

        @ByVal
        @Name({"make_error_code"})
        @Namespace("::AMSCore")
        private final StdErrorCode makeBagErrorCode(@Cast({"::AMSCore::BagErrorCode"}) int e10) {
            return StdErrorCode.makeBagErrorCode(e10);
        }

        @ByVal
        @Name({"make_error_code"})
        @Namespace("::AMSCore")
        private final StdErrorCode makeCompressionErrorCode(@Cast({"::AMSCore::CompressionErrorCode"}) int e10) {
            return StdErrorCode.makeCompressionErrorCode(e10);
        }

        @ByVal
        @Name({"make_error_code"})
        @Namespace("::AMSCore")
        private final StdErrorCode makeDataErrorCode(@Cast({"::AMSCore::DataErrorCode"}) int e10) {
            return StdErrorCode.makeDataErrorCode(e10);
        }

        @ByVal
        @Name({"make_error_code"})
        @Namespace("::AMSCore")
        private final StdErrorCode makeDialogErrorCode(@Cast({"::AMSCore::DialogErrorCode"}) int e10) {
            return StdErrorCode.makeDialogErrorCode(e10);
        }

        @ByVal
        @Name({"make_error_code"})
        @Namespace("::AMSCore")
        private final StdErrorCode makeErrorCode(@Cast({"::AMSCore::ErrorCode"}) int e10) {
            return StdErrorCode.makeErrorCode(e10);
        }

        @ByVal
        @Name({"make_error_code"})
        @Namespace("::AMSCore")
        private final StdErrorCode makeFairPlayErrorCode(@Cast({"::AMSCore::FairPlayErrorCode"}) int e10) {
            return StdErrorCode.makeFairPlayErrorCode(e10);
        }

        @ByVal
        @Name({"make_error_code"})
        @Namespace("::AMSCore")
        private final StdErrorCode makeJNIErrorCode(@Cast({"::AMSCore::JNIErrorCode"}) int e10) {
            return StdErrorCode.makeJNIErrorCode(e10);
        }

        @ByVal
        @Name({"make_error_code"})
        @Namespace("::AMSCore")
        private final StdErrorCode makeMediaAPIErrorCode(@Cast({"::AMSCore::MediaAPIErrorCode"}) int e10) {
            return StdErrorCode.makeMediaAPIErrorCode(e10);
        }

        @ByVal
        @Name({"make_error_code"})
        @Namespace("::AMSCore")
        private final StdErrorCode makeMetricsErrorCode(@Cast({"::AMSCore::MetricsErrorCode"}) int e10) {
            return StdErrorCode.makeMetricsErrorCode(e10);
        }

        @ByVal
        @Name({"make_error_code"})
        @Namespace("::AMSCore")
        private final StdErrorCode makeNetworkErrorCode(@Cast({"::AMSCore::NetworkErrorCode"}) int e10) {
            return StdErrorCode.makeNetworkErrorCode(e10);
        }

        public final StdErrorCode fromAMSException(AMSException amsException) {
            C19981l.m26525g(amsException, "amsException");
            StdErrorCode stdErrorCodeMakeErrorCode = getErrorCodeLookup().get(Integer.valueOf((int) amsException.errorCode));
            if (stdErrorCodeMakeErrorCode == null) {
                stdErrorCodeMakeErrorCode = StdErrorCode.INSTANCE.makeErrorCode(AppleMediaServicesCore.JNIErrorCode.jniError);
            }
            return stdErrorCodeMakeErrorCode;
        }

        private Companion() {
        }

        public final StdErrorCode makeErrorCode(AppleMediaServicesCore.ErrorCode e10) {
            C19981l.m26525g(e10, "e");
            return makeErrorCode(e10.value);
        }

        public final StdErrorCode makeErrorCode(AppleMediaServicesCore.AccountsErrorCode e10) {
            C19981l.m26525g(e10, "e");
            return makeAccountsErrorCode(e10.value);
        }

        public final StdErrorCode makeErrorCode(AppleMediaServicesCore.BagErrorCode e10) {
            C19981l.m26525g(e10, "e");
            return makeBagErrorCode(e10.value);
        }

        public final StdErrorCode makeErrorCode(AppleMediaServicesCore.NetworkErrorCode e10) {
            C19981l.m26525g(e10, "e");
            return makeNetworkErrorCode(e10.value);
        }

        public final StdErrorCode makeErrorCode(AppleMediaServicesCore.MediaAPIErrorCode e10) {
            C19981l.m26525g(e10, "e");
            return makeMediaAPIErrorCode(e10.value);
        }

        public final StdErrorCode makeErrorCode(AppleMediaServicesCore.JNIErrorCode e10) {
            C19981l.m26525g(e10, "e");
            return makeJNIErrorCode(e10.value);
        }

        public final StdErrorCode makeErrorCode(AppleMediaServicesCore.FairPlayErrorCode e10) {
            C19981l.m26525g(e10, "e");
            return makeFairPlayErrorCode(e10.value);
        }

        public final StdErrorCode makeErrorCode(AppleMediaServicesCore.DialogErrorCode e10) {
            C19981l.m26525g(e10, "e");
            return makeDialogErrorCode(e10.value);
        }

        public final StdErrorCode makeErrorCode(AppleMediaServicesCore.CompressionErrorCode e10) {
            C19981l.m26525g(e10, "e");
            return makeCompressionErrorCode(e10.value);
        }

        public final StdErrorCode makeErrorCode(AppleMediaServicesCore.DataErrorCode e10) {
            C19981l.m26525g(e10, "e");
            return makeDataErrorCode(e10.value);
        }

        public final StdErrorCode makeErrorCode(AppleMediaServicesCore.MetricsErrorCode e10) {
            C19981l.m26525g(e10, "e");
            return makeMetricsErrorCode(e10.value);
        }

        public final StdErrorCode makeErrorCode(AppleMediaServicesCore.AppleErrorCode e10) {
            C19981l.m26525g(e10, "e");
            return makeAppleErrorCode(e10.value);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class EntriesMappings {
        public static final /* synthetic */ InterfaceC18961a<AppleMediaServicesCore.ErrorCode> entries$0 = C17167h0.m21477e(AppleMediaServicesCore.ErrorCode.values());
        public static final /* synthetic */ InterfaceC18961a<AppleMediaServicesCore.AccountsErrorCode> entries$1 = C17167h0.m21477e(AppleMediaServicesCore.AccountsErrorCode.values());
        public static final /* synthetic */ InterfaceC18961a<AppleMediaServicesCore.BagErrorCode> entries$2 = C17167h0.m21477e(AppleMediaServicesCore.BagErrorCode.values());
        public static final /* synthetic */ InterfaceC18961a<AppleMediaServicesCore.NetworkErrorCode> entries$3 = C17167h0.m21477e(AppleMediaServicesCore.NetworkErrorCode.values());
        public static final /* synthetic */ InterfaceC18961a<AppleMediaServicesCore.MediaAPIErrorCode> entries$4 = C17167h0.m21477e(AppleMediaServicesCore.MediaAPIErrorCode.values());
        public static final /* synthetic */ InterfaceC18961a<AppleMediaServicesCore.JNIErrorCode> entries$5 = C17167h0.m21477e(AppleMediaServicesCore.JNIErrorCode.values());
        public static final /* synthetic */ InterfaceC18961a<AppleMediaServicesCore.FairPlayErrorCode> entries$6 = C17167h0.m21477e(AppleMediaServicesCore.FairPlayErrorCode.values());
        public static final /* synthetic */ InterfaceC18961a<AppleMediaServicesCore.DialogErrorCode> entries$7 = C17167h0.m21477e(AppleMediaServicesCore.DialogErrorCode.values());
        public static final /* synthetic */ InterfaceC18961a<AppleMediaServicesCore.CompressionErrorCode> entries$8 = C17167h0.m21477e(AppleMediaServicesCore.CompressionErrorCode.values());
        public static final /* synthetic */ InterfaceC18961a<AppleMediaServicesCore.DataErrorCode> entries$9 = C17167h0.m21477e(AppleMediaServicesCore.DataErrorCode.values());
        public static final /* synthetic */ InterfaceC18961a<AppleMediaServicesCore.MetricsErrorCode> entries$10 = C17167h0.m21477e(AppleMediaServicesCore.MetricsErrorCode.values());
        public static final /* synthetic */ InterfaceC18961a<AppleMediaServicesCore.AppleErrorCode> entries$11 = C17167h0.m21477e(AppleMediaServicesCore.AppleErrorCode.values());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map errorCodeLookup_delegate$lambda$13() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (AppleMediaServicesCore.ErrorCode errorCode : EntriesMappings.entries$0) {
            linkedHashMap.put(Integer.valueOf(errorCode.value), ExceptionUtilKt.toStdErrorCode(errorCode));
        }
        for (AppleMediaServicesCore.AccountsErrorCode accountsErrorCode : EntriesMappings.entries$1) {
            linkedHashMap.put(Integer.valueOf(accountsErrorCode.value), ExceptionUtilKt.toStdErrorCode(accountsErrorCode));
        }
        for (AppleMediaServicesCore.BagErrorCode bagErrorCode : EntriesMappings.entries$2) {
            linkedHashMap.put(Integer.valueOf(bagErrorCode.value), ExceptionUtilKt.toStdErrorCode(bagErrorCode));
        }
        for (AppleMediaServicesCore.NetworkErrorCode networkErrorCode : EntriesMappings.entries$3) {
            linkedHashMap.put(Integer.valueOf(networkErrorCode.value), ExceptionUtilKt.toStdErrorCode(networkErrorCode));
        }
        for (AppleMediaServicesCore.MediaAPIErrorCode mediaAPIErrorCode : EntriesMappings.entries$4) {
            linkedHashMap.put(Integer.valueOf(mediaAPIErrorCode.value), ExceptionUtilKt.toStdErrorCode(mediaAPIErrorCode));
        }
        for (AppleMediaServicesCore.JNIErrorCode jNIErrorCode : EntriesMappings.entries$5) {
            linkedHashMap.put(Integer.valueOf(jNIErrorCode.value), ExceptionUtilKt.toStdErrorCode(jNIErrorCode));
        }
        for (AppleMediaServicesCore.FairPlayErrorCode fairPlayErrorCode : EntriesMappings.entries$6) {
            linkedHashMap.put(Integer.valueOf(fairPlayErrorCode.value), ExceptionUtilKt.toStdErrorCode(fairPlayErrorCode));
        }
        for (AppleMediaServicesCore.DialogErrorCode dialogErrorCode : EntriesMappings.entries$7) {
            linkedHashMap.put(Integer.valueOf(dialogErrorCode.value), ExceptionUtilKt.toStdErrorCode(dialogErrorCode));
        }
        for (AppleMediaServicesCore.CompressionErrorCode compressionErrorCode : EntriesMappings.entries$8) {
            linkedHashMap.put(Integer.valueOf(compressionErrorCode.value), ExceptionUtilKt.toStdErrorCode(compressionErrorCode));
        }
        for (AppleMediaServicesCore.DataErrorCode dataErrorCode : EntriesMappings.entries$9) {
            linkedHashMap.put(Integer.valueOf(dataErrorCode.value), ExceptionUtilKt.toStdErrorCode(dataErrorCode));
        }
        for (AppleMediaServicesCore.MetricsErrorCode metricsErrorCode : EntriesMappings.entries$10) {
            linkedHashMap.put(Integer.valueOf(metricsErrorCode.value), ExceptionUtilKt.toStdErrorCode(metricsErrorCode));
        }
        for (AppleMediaServicesCore.AppleErrorCode appleErrorCode : EntriesMappings.entries$11) {
            linkedHashMap.put(Integer.valueOf(appleErrorCode.value), ExceptionUtilKt.toStdErrorCode(appleErrorCode));
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ByVal
    @Name({"make_error_code"})
    @Namespace("::AMSCore")
    public static final native StdErrorCode makeAccountsErrorCode(@Cast({"::AMSCore::AccountsErrorCode"}) int i10);

    /* JADX INFO: Access modifiers changed from: private */
    @ByVal
    @Name({"make_error_code"})
    @Namespace("::AMSCore")
    public static final native StdErrorCode makeAppleErrorCode(@Cast({"::AMSCore::AppleErrorCode"}) int i10);

    /* JADX INFO: Access modifiers changed from: private */
    @ByVal
    @Name({"make_error_code"})
    @Namespace("::AMSCore")
    public static final native StdErrorCode makeBagErrorCode(@Cast({"::AMSCore::BagErrorCode"}) int i10);

    /* JADX INFO: Access modifiers changed from: private */
    @ByVal
    @Name({"make_error_code"})
    @Namespace("::AMSCore")
    public static final native StdErrorCode makeCompressionErrorCode(@Cast({"::AMSCore::CompressionErrorCode"}) int i10);

    /* JADX INFO: Access modifiers changed from: private */
    @ByVal
    @Name({"make_error_code"})
    @Namespace("::AMSCore")
    public static final native StdErrorCode makeDataErrorCode(@Cast({"::AMSCore::DataErrorCode"}) int i10);

    /* JADX INFO: Access modifiers changed from: private */
    @ByVal
    @Name({"make_error_code"})
    @Namespace("::AMSCore")
    public static final native StdErrorCode makeDialogErrorCode(@Cast({"::AMSCore::DialogErrorCode"}) int i10);

    /* JADX INFO: Access modifiers changed from: private */
    @ByVal
    @Name({"make_error_code"})
    @Namespace("::AMSCore")
    public static final native StdErrorCode makeErrorCode(@Cast({"::AMSCore::ErrorCode"}) int i10);

    /* JADX INFO: Access modifiers changed from: private */
    @ByVal
    @Name({"make_error_code"})
    @Namespace("::AMSCore")
    public static final native StdErrorCode makeFairPlayErrorCode(@Cast({"::AMSCore::FairPlayErrorCode"}) int i10);

    /* JADX INFO: Access modifiers changed from: private */
    @ByVal
    @Name({"make_error_code"})
    @Namespace("::AMSCore")
    public static final native StdErrorCode makeJNIErrorCode(@Cast({"::AMSCore::JNIErrorCode"}) int i10);

    /* JADX INFO: Access modifiers changed from: private */
    @ByVal
    @Name({"make_error_code"})
    @Namespace("::AMSCore")
    public static final native StdErrorCode makeMediaAPIErrorCode(@Cast({"::AMSCore::MediaAPIErrorCode"}) int i10);

    /* JADX INFO: Access modifiers changed from: private */
    @ByVal
    @Name({"make_error_code"})
    @Namespace("::AMSCore")
    public static final native StdErrorCode makeMetricsErrorCode(@Cast({"::AMSCore::MetricsErrorCode"}) int i10);

    /* JADX INFO: Access modifiers changed from: private */
    @ByVal
    @Name({"make_error_code"})
    @Namespace("::AMSCore")
    public static final native StdErrorCode makeNetworkErrorCode(@Cast({"::AMSCore::NetworkErrorCode"}) int i10);
}
