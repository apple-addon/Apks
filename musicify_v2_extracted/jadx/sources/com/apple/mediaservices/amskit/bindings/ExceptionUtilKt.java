package com.apple.mediaservices.amskit.bindings;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0003H\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0004H\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0005H\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0006H\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0007H\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\bH\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\tH\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\nH\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u000bH\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\fH\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\rH\u0000¨\u0006\u000e"}, d2 = {"toStdErrorCode", "Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountsErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$BagErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MediaAPIErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$JNIErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$FairPlayErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$CompressionErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DataErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MetricsErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AppleErrorCode;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ExceptionUtilKt {
    public static final StdErrorCode toStdErrorCode(AppleMediaServicesCore.ErrorCode errorCode) {
        l.g(errorCode, "<this>");
        return StdErrorCode.INSTANCE.makeErrorCode(errorCode);
    }

    public static final StdErrorCode toStdErrorCode(AppleMediaServicesCore.AccountsErrorCode accountsErrorCode) {
        l.g(accountsErrorCode, "<this>");
        return StdErrorCode.INSTANCE.makeErrorCode(accountsErrorCode);
    }

    public static final StdErrorCode toStdErrorCode(AppleMediaServicesCore.BagErrorCode bagErrorCode) {
        l.g(bagErrorCode, "<this>");
        return StdErrorCode.INSTANCE.makeErrorCode(bagErrorCode);
    }

    public static final StdErrorCode toStdErrorCode(AppleMediaServicesCore.NetworkErrorCode networkErrorCode) {
        l.g(networkErrorCode, "<this>");
        return StdErrorCode.INSTANCE.makeErrorCode(networkErrorCode);
    }

    public static final StdErrorCode toStdErrorCode(AppleMediaServicesCore.MediaAPIErrorCode mediaAPIErrorCode) {
        l.g(mediaAPIErrorCode, "<this>");
        return StdErrorCode.INSTANCE.makeErrorCode(mediaAPIErrorCode);
    }

    public static final StdErrorCode toStdErrorCode(AppleMediaServicesCore.JNIErrorCode jNIErrorCode) {
        l.g(jNIErrorCode, "<this>");
        return StdErrorCode.INSTANCE.makeErrorCode(jNIErrorCode);
    }

    public static final StdErrorCode toStdErrorCode(AppleMediaServicesCore.FairPlayErrorCode fairPlayErrorCode) {
        l.g(fairPlayErrorCode, "<this>");
        return StdErrorCode.INSTANCE.makeErrorCode(fairPlayErrorCode);
    }

    public static final StdErrorCode toStdErrorCode(AppleMediaServicesCore.DialogErrorCode dialogErrorCode) {
        l.g(dialogErrorCode, "<this>");
        return StdErrorCode.INSTANCE.makeErrorCode(dialogErrorCode);
    }

    public static final StdErrorCode toStdErrorCode(AppleMediaServicesCore.CompressionErrorCode compressionErrorCode) {
        l.g(compressionErrorCode, "<this>");
        return StdErrorCode.INSTANCE.makeErrorCode(compressionErrorCode);
    }

    public static final StdErrorCode toStdErrorCode(AppleMediaServicesCore.DataErrorCode dataErrorCode) {
        l.g(dataErrorCode, "<this>");
        return StdErrorCode.INSTANCE.makeErrorCode(dataErrorCode);
    }

    public static final StdErrorCode toStdErrorCode(AppleMediaServicesCore.MetricsErrorCode metricsErrorCode) {
        l.g(metricsErrorCode, "<this>");
        return StdErrorCode.INSTANCE.makeErrorCode(metricsErrorCode);
    }

    public static final StdErrorCode toStdErrorCode(AppleMediaServicesCore.AppleErrorCode appleErrorCode) {
        l.g(appleErrorCode, "<this>");
        return StdErrorCode.INSTANCE.makeErrorCode(appleErrorCode);
    }
}
