package com.apple.android.music.storeapi.model.responses;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u0002H\u0001¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"throwOnFailedErrorNumber", "T", "Lcom/apple/android/music/storeapi/model/responses/ErrorBase;", "(Lcom/apple/android/music/storeapi/model/responses/ErrorBase;)Lcom/apple/android/music/storeapi/model/responses/ErrorBase;", "StoreApi_musicRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ErrorBaseKt {
    public static final <T extends com.apple.android.music.storeapi.model.responses.ErrorBase> T throwOnFailedErrorNumber(T r7) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r7, r0)
            com.apple.android.music.storeapi.model.responses.Error r0 = r7.getError()
            if (r0 == 0) goto L11
            java.lang.Integer r0 = r0.getErrorNumber()
        Lf:
            r3 = r0
            goto L13
        L11:
            r0 = 0
            goto Lf
        L13:
            if (r3 == 0) goto L1c
            int r0 = r3.intValue()
            if (r0 != 0) goto L1c
            return r7
        L1c:
            tb.g r1 = new tb.g
            r4 = 0
            r5 = 0
            r2 = 200(0xc8, float:2.8E-43)
            r6 = 12
            r1.<init>(r2, r3, r4, r5, r6)
            throw r1
    }
}
