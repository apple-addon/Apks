package com.apple.android.music.storeapi.model.responses;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p883tb.C23314g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u0002H\u0001¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"throwOnFailedErrorNumber", "T", "Lcom/apple/android/music/storeapi/model/responses/ErrorBase;", "(Lcom/apple/android/music/storeapi/model/responses/ErrorBase;)Lcom/apple/android/music/storeapi/model/responses/ErrorBase;", "StoreApi_musicRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ErrorBaseKt {
    public static final <T extends ErrorBase> T throwOnFailedErrorNumber(T t9) {
        C19981l.m26525g(t9, "<this>");
        Error error = t9.getError();
        Integer errorNumber = error != null ? error.getErrorNumber() : null;
        if (errorNumber == null || errorNumber.intValue() != 0) {
            throw new C23314g(200, errorNumber, null, null, 12);
        }
        return t9;
    }
}
