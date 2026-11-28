package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¨\u0006\u0004"}, d2 = {"makeException", "Lcom/apple/mediaservices/amskit/AMSException;", "error", "Lcom/apple/mediaservices/amskit/bindings/Error;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ErrorKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final AMSException makeException(Error error) {
        Error errorCause = error.cause();
        return new AMSException(error.code(), error.what(), error.toErrorChainString(), errorCause != null ? makeException(errorCause) : null, new AMSAnyMap(error.getUserInfo()));
    }
}
