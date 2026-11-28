package com.apple.mediaservices.amskit.bindings;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0003H\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0004H\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0005H\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0006H\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0007H\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\bH\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\tH\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\nH\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u000bH\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\fH\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\rH\u0000¨\u0006\u000e"}, m26487d2 = {"toStdErrorCode", "Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountsErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$BagErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MediaAPIErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$JNIErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$FairPlayErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$CompressionErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DataErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MetricsErrorCode;", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AppleErrorCode;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ExceptionUtilKt {
    public static final StdErrorCode toStdErrorCode(AppleMediaServicesCore.ErrorCode errorCode) {
        C19981l.m26525g(errorCode, "<this>");
        return StdErrorCode.INSTANCE.makeErrorCode(errorCode);
    }

    public static final StdErrorCode toStdErrorCode(AppleMediaServicesCore.AccountsErrorCode accountsErrorCode) {
        C19981l.m26525g(accountsErrorCode, "<this>");
        return StdErrorCode.INSTANCE.makeErrorCode(accountsErrorCode);
    }

    public static final StdErrorCode toStdErrorCode(AppleMediaServicesCore.BagErrorCode bagErrorCode) {
        C19981l.m26525g(bagErrorCode, "<this>");
        return StdErrorCode.INSTANCE.makeErrorCode(bagErrorCode);
    }

    public static final StdErrorCode toStdErrorCode(AppleMediaServicesCore.NetworkErrorCode networkErrorCode) {
        C19981l.m26525g(networkErrorCode, "<this>");
        return StdErrorCode.INSTANCE.makeErrorCode(networkErrorCode);
    }

    public static final StdErrorCode toStdErrorCode(AppleMediaServicesCore.MediaAPIErrorCode mediaAPIErrorCode) {
        C19981l.m26525g(mediaAPIErrorCode, "<this>");
        return StdErrorCode.INSTANCE.makeErrorCode(mediaAPIErrorCode);
    }

    public static final StdErrorCode toStdErrorCode(AppleMediaServicesCore.JNIErrorCode jNIErrorCode) {
        C19981l.m26525g(jNIErrorCode, "<this>");
        return StdErrorCode.INSTANCE.makeErrorCode(jNIErrorCode);
    }

    public static final StdErrorCode toStdErrorCode(AppleMediaServicesCore.FairPlayErrorCode fairPlayErrorCode) {
        C19981l.m26525g(fairPlayErrorCode, "<this>");
        return StdErrorCode.INSTANCE.makeErrorCode(fairPlayErrorCode);
    }

    public static final StdErrorCode toStdErrorCode(AppleMediaServicesCore.DialogErrorCode dialogErrorCode) {
        C19981l.m26525g(dialogErrorCode, "<this>");
        return StdErrorCode.INSTANCE.makeErrorCode(dialogErrorCode);
    }

    public static final StdErrorCode toStdErrorCode(AppleMediaServicesCore.CompressionErrorCode compressionErrorCode) {
        C19981l.m26525g(compressionErrorCode, "<this>");
        return StdErrorCode.INSTANCE.makeErrorCode(compressionErrorCode);
    }

    public static final StdErrorCode toStdErrorCode(AppleMediaServicesCore.DataErrorCode dataErrorCode) {
        C19981l.m26525g(dataErrorCode, "<this>");
        return StdErrorCode.INSTANCE.makeErrorCode(dataErrorCode);
    }

    public static final StdErrorCode toStdErrorCode(AppleMediaServicesCore.MetricsErrorCode metricsErrorCode) {
        C19981l.m26525g(metricsErrorCode, "<this>");
        return StdErrorCode.INSTANCE.makeErrorCode(metricsErrorCode);
    }

    public static final StdErrorCode toStdErrorCode(AppleMediaServicesCore.AppleErrorCode appleErrorCode) {
        C19981l.m26525g(appleErrorCode, "<this>");
        return StdErrorCode.INSTANCE.makeErrorCode(appleErrorCode);
    }
}
