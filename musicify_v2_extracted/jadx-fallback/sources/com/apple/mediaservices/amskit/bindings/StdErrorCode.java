package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Error Handling/Error.hpp", "AMSKit/Android/Java/JNIException.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("::std")
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"error_code"})
public final class StdErrorCode extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.StdErrorCode.Companion Companion = null;
    private static final p020ai.k<java.util.Map<java.lang.Integer, com.apple.mediaservices.amskit.bindings.StdErrorCode>> errorCodeLookup$delegate = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\t\u0010\bJ\u001a\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\n\u0010\bJ\u001a\u0010\u000b\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\u000b\u0010\bJ\u001a\u0010\f\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\f\u0010\bJ\u001a\u0010\r\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\r\u0010\bJ\u001a\u0010\u000e\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\u000e\u0010\bJ\u001a\u0010\u000f\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\u000f\u0010\bJ\u001a\u0010\u0010\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\u0010\u0010\bJ\u001a\u0010\u0011\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\u0011\u0010\bJ\u001a\u0010\u0012\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\u0012\u0010\bJ\u001a\u0010\u0013\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\u0013\u0010\bJ\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0014¢\u0006\u0004\b\u0007\u0010\u0015J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0016¢\u0006\u0004\b\u0007\u0010\u0017J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0018¢\u0006\u0004\b\u0007\u0010\u0019J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001a¢\u0006\u0004\b\u0007\u0010\u001bJ\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001c¢\u0006\u0004\b\u0007\u0010\u001dJ\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001e¢\u0006\u0004\b\u0007\u0010\u001fJ\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020 ¢\u0006\u0004\b\u0007\u0010!J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\"¢\u0006\u0004\b\u0007\u0010#J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020$¢\u0006\u0004\b\u0007\u0010%J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020&¢\u0006\u0004\b\u0007\u0010'J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020(¢\u0006\u0004\b\u0007\u0010)J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020*¢\u0006\u0004\b\u0007\u0010+J\u0015\u0010.\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/R'\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;", "", "<init>", "()V", "", "e", "Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "makeErrorCode", "(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "makeAccountsErrorCode", "makeBagErrorCode", "makeNetworkErrorCode", "makeMediaAPIErrorCode", "makeJNIErrorCode", "makeFairPlayErrorCode", "makeDialogErrorCode", "makeCompressionErrorCode", "makeDataErrorCode", "makeMetricsErrorCode", "makeAppleErrorCode", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;", "(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountsErrorCode;", "(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountsErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$BagErrorCode;", "(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$BagErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;", "(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MediaAPIErrorCode;", "(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MediaAPIErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$JNIErrorCode;", "(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$JNIErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$FairPlayErrorCode;", "(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$FairPlayErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;", "(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$CompressionErrorCode;", "(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$CompressionErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DataErrorCode;", "(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DataErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MetricsErrorCode;", "(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MetricsErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AppleErrorCode;", "(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AppleErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/AMSException;", "amsException", "fromAMSException", "(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "", "errorCodeLookup$delegate", "Lai/k;", "getErrorCodeLookup", "()Ljava/util/Map;", "errorCodeLookup", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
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

        private final java.util.Map<java.lang.Integer, com.apple.mediaservices.amskit.bindings.StdErrorCode> getErrorCodeLookup() {
                r0 = this;
                ai.k r0 = com.apple.mediaservices.amskit.bindings.StdErrorCode.access$getErrorCodeLookup$delegate$cp()
                java.lang.Object r0 = r0.getValue()
                java.util.Map r0 = (java.util.Map) r0
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"make_error_code"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        private final com.apple.mediaservices.amskit.bindings.StdErrorCode makeAccountsErrorCode(@org.bytedeco.javacpp.annotation.Cast({"::AMSCore::AccountsErrorCode"}) int r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = com.apple.mediaservices.amskit.bindings.StdErrorCode.access$makeAccountsErrorCode(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"make_error_code"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        private final com.apple.mediaservices.amskit.bindings.StdErrorCode makeAppleErrorCode(@org.bytedeco.javacpp.annotation.Cast({"::AMSCore::AppleErrorCode"}) int r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = com.apple.mediaservices.amskit.bindings.StdErrorCode.access$makeAppleErrorCode(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"make_error_code"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        private final com.apple.mediaservices.amskit.bindings.StdErrorCode makeBagErrorCode(@org.bytedeco.javacpp.annotation.Cast({"::AMSCore::BagErrorCode"}) int r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = com.apple.mediaservices.amskit.bindings.StdErrorCode.access$makeBagErrorCode(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"make_error_code"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        private final com.apple.mediaservices.amskit.bindings.StdErrorCode makeCompressionErrorCode(@org.bytedeco.javacpp.annotation.Cast({"::AMSCore::CompressionErrorCode"}) int r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = com.apple.mediaservices.amskit.bindings.StdErrorCode.access$makeCompressionErrorCode(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"make_error_code"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        private final com.apple.mediaservices.amskit.bindings.StdErrorCode makeDataErrorCode(@org.bytedeco.javacpp.annotation.Cast({"::AMSCore::DataErrorCode"}) int r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = com.apple.mediaservices.amskit.bindings.StdErrorCode.access$makeDataErrorCode(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"make_error_code"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        private final com.apple.mediaservices.amskit.bindings.StdErrorCode makeDialogErrorCode(@org.bytedeco.javacpp.annotation.Cast({"::AMSCore::DialogErrorCode"}) int r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = com.apple.mediaservices.amskit.bindings.StdErrorCode.access$makeDialogErrorCode(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"make_error_code"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        private final com.apple.mediaservices.amskit.bindings.StdErrorCode makeErrorCode(@org.bytedeco.javacpp.annotation.Cast({"::AMSCore::ErrorCode"}) int r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = com.apple.mediaservices.amskit.bindings.StdErrorCode.access$makeErrorCode(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"make_error_code"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        private final com.apple.mediaservices.amskit.bindings.StdErrorCode makeFairPlayErrorCode(@org.bytedeco.javacpp.annotation.Cast({"::AMSCore::FairPlayErrorCode"}) int r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = com.apple.mediaservices.amskit.bindings.StdErrorCode.access$makeFairPlayErrorCode(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"make_error_code"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        private final com.apple.mediaservices.amskit.bindings.StdErrorCode makeJNIErrorCode(@org.bytedeco.javacpp.annotation.Cast({"::AMSCore::JNIErrorCode"}) int r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = com.apple.mediaservices.amskit.bindings.StdErrorCode.access$makeJNIErrorCode(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"make_error_code"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        private final com.apple.mediaservices.amskit.bindings.StdErrorCode makeMediaAPIErrorCode(@org.bytedeco.javacpp.annotation.Cast({"::AMSCore::MediaAPIErrorCode"}) int r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = com.apple.mediaservices.amskit.bindings.StdErrorCode.access$makeMediaAPIErrorCode(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"make_error_code"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        private final com.apple.mediaservices.amskit.bindings.StdErrorCode makeMetricsErrorCode(@org.bytedeco.javacpp.annotation.Cast({"::AMSCore::MetricsErrorCode"}) int r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = com.apple.mediaservices.amskit.bindings.StdErrorCode.access$makeMetricsErrorCode(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"make_error_code"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        private final com.apple.mediaservices.amskit.bindings.StdErrorCode makeNetworkErrorCode(@org.bytedeco.javacpp.annotation.Cast({"::AMSCore::NetworkErrorCode"}) int r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = com.apple.mediaservices.amskit.bindings.StdErrorCode.access$makeNetworkErrorCode(r1)
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.StdErrorCode fromAMSException(com.apple.mediaservices.amskit.AMSException r3) {
                r2 = this;
                java.lang.String r0 = "amsException"
                kotlin.jvm.internal.l.g(r3, r0)
                java.util.Map r2 = r2.getErrorCodeLookup()
                long r0 = r3.errorCode
                int r3 = (int) r0
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                java.lang.Object r2 = r2.get(r3)
                if (r2 != 0) goto L1e
                com.apple.mediaservices.amskit.bindings.StdErrorCode$Companion r2 = com.apple.mediaservices.amskit.bindings.StdErrorCode.Companion
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r3 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.jniError
                com.apple.mediaservices.amskit.bindings.StdErrorCode r2 = r2.makeErrorCode(r3)
            L1e:
                com.apple.mediaservices.amskit.bindings.StdErrorCode r2 = (com.apple.mediaservices.amskit.bindings.StdErrorCode) r2
                return r2
        }

        public final com.apple.mediaservices.amskit.bindings.StdErrorCode makeErrorCode(com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode r2) {
                r1 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r2, r0)
                int r2 = r2.value
                com.apple.mediaservices.amskit.bindings.StdErrorCode r1 = r1.makeAccountsErrorCode(r2)
                return r1
        }

        public final com.apple.mediaservices.amskit.bindings.StdErrorCode makeErrorCode(com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AppleErrorCode r2) {
                r1 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r2, r0)
                int r2 = r2.value
                com.apple.mediaservices.amskit.bindings.StdErrorCode r1 = r1.makeAppleErrorCode(r2)
                return r1
        }

        public final com.apple.mediaservices.amskit.bindings.StdErrorCode makeErrorCode(com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode r2) {
                r1 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r2, r0)
                int r2 = r2.value
                com.apple.mediaservices.amskit.bindings.StdErrorCode r1 = r1.makeBagErrorCode(r2)
                return r1
        }

        public final com.apple.mediaservices.amskit.bindings.StdErrorCode makeErrorCode(com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.CompressionErrorCode r2) {
                r1 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r2, r0)
                int r2 = r2.value
                com.apple.mediaservices.amskit.bindings.StdErrorCode r1 = r1.makeCompressionErrorCode(r2)
                return r1
        }

        public final com.apple.mediaservices.amskit.bindings.StdErrorCode makeErrorCode(com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode r2) {
                r1 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r2, r0)
                int r2 = r2.value
                com.apple.mediaservices.amskit.bindings.StdErrorCode r1 = r1.makeDataErrorCode(r2)
                return r1
        }

        public final com.apple.mediaservices.amskit.bindings.StdErrorCode makeErrorCode(com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode r2) {
                r1 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r2, r0)
                int r2 = r2.value
                com.apple.mediaservices.amskit.bindings.StdErrorCode r1 = r1.makeDialogErrorCode(r2)
                return r1
        }

        public final com.apple.mediaservices.amskit.bindings.StdErrorCode makeErrorCode(com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode r2) {
                r1 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r2, r0)
                int r2 = r2.value
                com.apple.mediaservices.amskit.bindings.StdErrorCode r1 = r1.makeErrorCode(r2)
                return r1
        }

        public final com.apple.mediaservices.amskit.bindings.StdErrorCode makeErrorCode(com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode r2) {
                r1 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r2, r0)
                int r2 = r2.value
                com.apple.mediaservices.amskit.bindings.StdErrorCode r1 = r1.makeFairPlayErrorCode(r2)
                return r1
        }

        public final com.apple.mediaservices.amskit.bindings.StdErrorCode makeErrorCode(com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode r2) {
                r1 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r2, r0)
                int r2 = r2.value
                com.apple.mediaservices.amskit.bindings.StdErrorCode r1 = r1.makeJNIErrorCode(r2)
                return r1
        }

        public final com.apple.mediaservices.amskit.bindings.StdErrorCode makeErrorCode(com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode r2) {
                r1 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r2, r0)
                int r2 = r2.value
                com.apple.mediaservices.amskit.bindings.StdErrorCode r1 = r1.makeMediaAPIErrorCode(r2)
                return r1
        }

        public final com.apple.mediaservices.amskit.bindings.StdErrorCode makeErrorCode(com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode r2) {
                r1 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r2, r0)
                int r2 = r2.value
                com.apple.mediaservices.amskit.bindings.StdErrorCode r1 = r1.makeMetricsErrorCode(r2)
                return r1
        }

        public final com.apple.mediaservices.amskit.bindings.StdErrorCode makeErrorCode(com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode r2) {
                r1 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r2, r0)
                int r2 = r2.value
                com.apple.mediaservices.amskit.bindings.StdErrorCode r1 = r1.makeNetworkErrorCode(r2)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class EntriesMappings {
        public static final /* synthetic */ p169hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode> entries$0 = null;
        public static final /* synthetic */ p169hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode> entries$1 = null;
        public static final /* synthetic */ p169hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode> entries$10 = null;
        public static final /* synthetic */ p169hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AppleErrorCode> entries$11 = null;
        public static final /* synthetic */ p169hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode> entries$2 = null;
        public static final /* synthetic */ p169hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode> entries$3 = null;
        public static final /* synthetic */ p169hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode> entries$4 = null;
        public static final /* synthetic */ p169hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode> entries$5 = null;
        public static final /* synthetic */ p169hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode> entries$6 = null;
        public static final /* synthetic */ p169hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode> entries$7 = null;
        public static final /* synthetic */ p169hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.CompressionErrorCode> entries$8 = null;
        public static final /* synthetic */ p169hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode> entries$9 = null;

        static {
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode.values()
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.bindings.StdErrorCode.EntriesMappings.entries$0 = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode.values()
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.bindings.StdErrorCode.EntriesMappings.entries$1 = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode.values()
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.bindings.StdErrorCode.EntriesMappings.entries$2 = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode.values()
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.bindings.StdErrorCode.EntriesMappings.entries$3 = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode.values()
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.bindings.StdErrorCode.EntriesMappings.entries$4 = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode.values()
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.bindings.StdErrorCode.EntriesMappings.entries$5 = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode.values()
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.bindings.StdErrorCode.EntriesMappings.entries$6 = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode.values()
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.bindings.StdErrorCode.EntriesMappings.entries$7 = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$CompressionErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.CompressionErrorCode.values()
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.bindings.StdErrorCode.EntriesMappings.entries$8 = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DataErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode.values()
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.bindings.StdErrorCode.EntriesMappings.entries$9 = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode.values()
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.bindings.StdErrorCode.EntriesMappings.entries$10 = r0
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AppleErrorCode[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AppleErrorCode.values()
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.bindings.StdErrorCode.EntriesMappings.entries$11 = r0
                return
        }
    }

    static {
            com.apple.mediaservices.amskit.bindings.StdErrorCode$Companion r0 = new com.apple.mediaservices.amskit.bindings.StdErrorCode$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.bindings.StdErrorCode.Companion = r0
            Sa.G r0 = new Sa.G
            r1 = 7
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            com.apple.mediaservices.amskit.bindings.StdErrorCode.errorCodeLookup$delegate = r0
            return
    }

    public StdErrorCode() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ p020ai.k access$getErrorCodeLookup$delegate$cp() {
            ai.k<java.util.Map<java.lang.Integer, com.apple.mediaservices.amskit.bindings.StdErrorCode>> r0 = com.apple.mediaservices.amskit.bindings.StdErrorCode.errorCodeLookup$delegate
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.StdErrorCode access$makeAccountsErrorCode(int r0) {
            com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = makeAccountsErrorCode(r0)
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.StdErrorCode access$makeAppleErrorCode(int r0) {
            com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = makeAppleErrorCode(r0)
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.StdErrorCode access$makeBagErrorCode(int r0) {
            com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = makeBagErrorCode(r0)
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.StdErrorCode access$makeCompressionErrorCode(int r0) {
            com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = makeCompressionErrorCode(r0)
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.StdErrorCode access$makeDataErrorCode(int r0) {
            com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = makeDataErrorCode(r0)
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.StdErrorCode access$makeDialogErrorCode(int r0) {
            com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = makeDialogErrorCode(r0)
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.StdErrorCode access$makeErrorCode(int r0) {
            com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = makeErrorCode(r0)
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.StdErrorCode access$makeFairPlayErrorCode(int r0) {
            com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = makeFairPlayErrorCode(r0)
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.StdErrorCode access$makeJNIErrorCode(int r0) {
            com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = makeJNIErrorCode(r0)
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.StdErrorCode access$makeMediaAPIErrorCode(int r0) {
            com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = makeMediaAPIErrorCode(r0)
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.StdErrorCode access$makeMetricsErrorCode(int r0) {
            com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = makeMetricsErrorCode(r0)
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.StdErrorCode access$makeNetworkErrorCode(int r0) {
            com.apple.mediaservices.amskit.bindings.StdErrorCode r0 = makeNetworkErrorCode(r0)
            return r0
    }

    private static final java.util.Map errorCodeLookup_delegate$lambda$13() {
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode> r1 = com.apple.mediaservices.amskit.bindings.StdErrorCode.EntriesMappings.entries$0
            java.util.Iterator r1 = r1.iterator()
        Lb:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L25
            java.lang.Object r2 = r1.next()
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ErrorCode r2 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ErrorCode) r2
            int r3 = r2.value
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.apple.mediaservices.amskit.bindings.StdErrorCode r2 = com.apple.mediaservices.amskit.bindings.ExceptionUtilKt.toStdErrorCode(r2)
            r0.put(r3, r2)
            goto Lb
        L25:
            hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode> r1 = com.apple.mediaservices.amskit.bindings.StdErrorCode.EntriesMappings.entries$1
            java.util.Iterator r1 = r1.iterator()
        L2b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L45
            java.lang.Object r2 = r1.next()
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountsErrorCode r2 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountsErrorCode) r2
            int r3 = r2.value
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.apple.mediaservices.amskit.bindings.StdErrorCode r2 = com.apple.mediaservices.amskit.bindings.ExceptionUtilKt.toStdErrorCode(r2)
            r0.put(r3, r2)
            goto L2b
        L45:
            hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode> r1 = com.apple.mediaservices.amskit.bindings.StdErrorCode.EntriesMappings.entries$2
            java.util.Iterator r1 = r1.iterator()
        L4b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L65
            java.lang.Object r2 = r1.next()
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$BagErrorCode r2 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.BagErrorCode) r2
            int r3 = r2.value
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.apple.mediaservices.amskit.bindings.StdErrorCode r2 = com.apple.mediaservices.amskit.bindings.ExceptionUtilKt.toStdErrorCode(r2)
            r0.put(r3, r2)
            goto L4b
        L65:
            hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode> r1 = com.apple.mediaservices.amskit.bindings.StdErrorCode.EntriesMappings.entries$3
            java.util.Iterator r1 = r1.iterator()
        L6b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L85
            java.lang.Object r2 = r1.next()
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$NetworkErrorCode r2 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.NetworkErrorCode) r2
            int r3 = r2.value
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.apple.mediaservices.amskit.bindings.StdErrorCode r2 = com.apple.mediaservices.amskit.bindings.ExceptionUtilKt.toStdErrorCode(r2)
            r0.put(r3, r2)
            goto L6b
        L85:
            hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode> r1 = com.apple.mediaservices.amskit.bindings.StdErrorCode.EntriesMappings.entries$4
            java.util.Iterator r1 = r1.iterator()
        L8b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto La5
            java.lang.Object r2 = r1.next()
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MediaAPIErrorCode r2 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MediaAPIErrorCode) r2
            int r3 = r2.value
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.apple.mediaservices.amskit.bindings.StdErrorCode r2 = com.apple.mediaservices.amskit.bindings.ExceptionUtilKt.toStdErrorCode(r2)
            r0.put(r3, r2)
            goto L8b
        La5:
            hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode> r1 = com.apple.mediaservices.amskit.bindings.StdErrorCode.EntriesMappings.entries$5
            java.util.Iterator r1 = r1.iterator()
        Lab:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lc5
            java.lang.Object r2 = r1.next()
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$JNIErrorCode r2 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.JNIErrorCode) r2
            int r3 = r2.value
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.apple.mediaservices.amskit.bindings.StdErrorCode r2 = com.apple.mediaservices.amskit.bindings.ExceptionUtilKt.toStdErrorCode(r2)
            r0.put(r3, r2)
            goto Lab
        Lc5:
            hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode> r1 = com.apple.mediaservices.amskit.bindings.StdErrorCode.EntriesMappings.entries$6
            java.util.Iterator r1 = r1.iterator()
        Lcb:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Le5
            java.lang.Object r2 = r1.next()
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$FairPlayErrorCode r2 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.FairPlayErrorCode) r2
            int r3 = r2.value
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.apple.mediaservices.amskit.bindings.StdErrorCode r2 = com.apple.mediaservices.amskit.bindings.ExceptionUtilKt.toStdErrorCode(r2)
            r0.put(r3, r2)
            goto Lcb
        Le5:
            hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode> r1 = com.apple.mediaservices.amskit.bindings.StdErrorCode.EntriesMappings.entries$7
            java.util.Iterator r1 = r1.iterator()
        Leb:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L105
            java.lang.Object r2 = r1.next()
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DialogErrorCode r2 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DialogErrorCode) r2
            int r3 = r2.value
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.apple.mediaservices.amskit.bindings.StdErrorCode r2 = com.apple.mediaservices.amskit.bindings.ExceptionUtilKt.toStdErrorCode(r2)
            r0.put(r3, r2)
            goto Leb
        L105:
            hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$CompressionErrorCode> r1 = com.apple.mediaservices.amskit.bindings.StdErrorCode.EntriesMappings.entries$8
            java.util.Iterator r1 = r1.iterator()
        L10b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L125
            java.lang.Object r2 = r1.next()
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$CompressionErrorCode r2 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.CompressionErrorCode) r2
            int r3 = r2.value
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.apple.mediaservices.amskit.bindings.StdErrorCode r2 = com.apple.mediaservices.amskit.bindings.ExceptionUtilKt.toStdErrorCode(r2)
            r0.put(r3, r2)
            goto L10b
        L125:
            hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DataErrorCode> r1 = com.apple.mediaservices.amskit.bindings.StdErrorCode.EntriesMappings.entries$9
            java.util.Iterator r1 = r1.iterator()
        L12b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L145
            java.lang.Object r2 = r1.next()
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$DataErrorCode r2 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.DataErrorCode) r2
            int r3 = r2.value
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.apple.mediaservices.amskit.bindings.StdErrorCode r2 = com.apple.mediaservices.amskit.bindings.ExceptionUtilKt.toStdErrorCode(r2)
            r0.put(r3, r2)
            goto L12b
        L145:
            hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsErrorCode> r1 = com.apple.mediaservices.amskit.bindings.StdErrorCode.EntriesMappings.entries$10
            java.util.Iterator r1 = r1.iterator()
        L14b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L165
            java.lang.Object r2 = r1.next()
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MetricsErrorCode r2 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsErrorCode) r2
            int r3 = r2.value
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.apple.mediaservices.amskit.bindings.StdErrorCode r2 = com.apple.mediaservices.amskit.bindings.ExceptionUtilKt.toStdErrorCode(r2)
            r0.put(r3, r2)
            goto L14b
        L165:
            hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AppleErrorCode> r1 = com.apple.mediaservices.amskit.bindings.StdErrorCode.EntriesMappings.entries$11
            java.util.Iterator r1 = r1.iterator()
        L16b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L185
            java.lang.Object r2 = r1.next()
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AppleErrorCode r2 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AppleErrorCode) r2
            int r3 = r2.value
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.apple.mediaservices.amskit.bindings.StdErrorCode r2 = com.apple.mediaservices.amskit.bindings.ExceptionUtilKt.toStdErrorCode(r2)
            r0.put(r3, r2)
            goto L16b
        L185:
            return r0
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"make_error_code"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    private static final native com.apple.mediaservices.amskit.bindings.StdErrorCode makeAccountsErrorCode(@org.bytedeco.javacpp.annotation.Cast({"::AMSCore::AccountsErrorCode"}) int r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"make_error_code"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    private static final native com.apple.mediaservices.amskit.bindings.StdErrorCode makeAppleErrorCode(@org.bytedeco.javacpp.annotation.Cast({"::AMSCore::AppleErrorCode"}) int r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"make_error_code"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    private static final native com.apple.mediaservices.amskit.bindings.StdErrorCode makeBagErrorCode(@org.bytedeco.javacpp.annotation.Cast({"::AMSCore::BagErrorCode"}) int r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"make_error_code"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    private static final native com.apple.mediaservices.amskit.bindings.StdErrorCode makeCompressionErrorCode(@org.bytedeco.javacpp.annotation.Cast({"::AMSCore::CompressionErrorCode"}) int r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"make_error_code"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    private static final native com.apple.mediaservices.amskit.bindings.StdErrorCode makeDataErrorCode(@org.bytedeco.javacpp.annotation.Cast({"::AMSCore::DataErrorCode"}) int r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"make_error_code"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    private static final native com.apple.mediaservices.amskit.bindings.StdErrorCode makeDialogErrorCode(@org.bytedeco.javacpp.annotation.Cast({"::AMSCore::DialogErrorCode"}) int r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"make_error_code"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    private static final native com.apple.mediaservices.amskit.bindings.StdErrorCode makeErrorCode(@org.bytedeco.javacpp.annotation.Cast({"::AMSCore::ErrorCode"}) int r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"make_error_code"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    private static final native com.apple.mediaservices.amskit.bindings.StdErrorCode makeFairPlayErrorCode(@org.bytedeco.javacpp.annotation.Cast({"::AMSCore::FairPlayErrorCode"}) int r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"make_error_code"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    private static final native com.apple.mediaservices.amskit.bindings.StdErrorCode makeJNIErrorCode(@org.bytedeco.javacpp.annotation.Cast({"::AMSCore::JNIErrorCode"}) int r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"make_error_code"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    private static final native com.apple.mediaservices.amskit.bindings.StdErrorCode makeMediaAPIErrorCode(@org.bytedeco.javacpp.annotation.Cast({"::AMSCore::MediaAPIErrorCode"}) int r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"make_error_code"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    private static final native com.apple.mediaservices.amskit.bindings.StdErrorCode makeMetricsErrorCode(@org.bytedeco.javacpp.annotation.Cast({"::AMSCore::MetricsErrorCode"}) int r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"make_error_code"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    private static final native com.apple.mediaservices.amskit.bindings.StdErrorCode makeNetworkErrorCode(@org.bytedeco.javacpp.annotation.Cast({"::AMSCore::NetworkErrorCode"}) int r0);

    public static /* synthetic */ java.util.Map u() {
            java.util.Map r0 = errorCodeLookup_delegate$lambda$13()
            return r0
    }
}
