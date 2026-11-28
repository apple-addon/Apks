package com.apple.android.music.storeapi.stores;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"reportThrowableToCrashlytics", "", "throwable", "", "StoreApi_musicRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BaseStoreKt {
    public static final void reportThrowableToCrashlytics(java.lang.Throwable r1) {
            java.lang.String r0 = "throwable"
            kotlin.jvm.internal.l.g(r1, r0)
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()     // Catch: java.lang.Exception -> L15
            if (r0 == 0) goto L15
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()     // Catch: java.lang.Exception -> L15
            r0.recordException(r1)     // Catch: java.lang.Exception -> L15
            r1.getLocalizedMessage()     // Catch: java.lang.Exception -> L15
        L15:
            return
    }
}
