package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.HTTPException;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.network.HTTPMetrics;
import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/URL Handling/HTTPError.hpp"})
@Name({"AMSCore::HTTPError"})
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0007H\u0087 J\b\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/HTTPError;", "Lcom/apple/mediaservices/amskit/bindings/Error;", "pointer", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "(Lorg/bytedeco/javacpp/Pointer;)V", "getMetrics", "Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;", "toException", "Lcom/apple/mediaservices/amskit/AMSException;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class HTTPError extends Error {
    private HTTPError(Pointer pointer) {
        super(pointer);
    }

    @ByRef
    @Const
    public final native HTTPTransactionMetrics getMetrics();

    @Override // com.apple.mediaservices.amskit.bindings.Error
    public AMSException toException() {
        int iCode = code();
        String strWhat = what();
        String strCategory = category();
        String errorChainString = toErrorChainString();
        Error errorCause = cause();
        return new HTTPException(iCode, strWhat, strCategory, errorChainString, errorCause != null ? errorCause.toException() : null, new AMSAnyMap(getUserInfo()), HTTPMetrics.INSTANCE.fromNative$AMSKit_fullRelease(getMetrics()));
    }
}
