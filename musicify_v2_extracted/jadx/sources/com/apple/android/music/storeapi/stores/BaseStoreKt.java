package com.apple.android.music.storeapi.stores;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"reportThrowableToCrashlytics", "", "throwable", "", "StoreApi_musicRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BaseStoreKt {
    public static final void reportThrowableToCrashlytics(Throwable throwable) {
        l.g(throwable, "throwable");
        try {
            if (FirebaseCrashlytics.getInstance() != null) {
                FirebaseCrashlytics.getInstance().recordException(throwable);
                throwable.getLocalizedMessage();
            }
        } catch (Exception unused) {
        }
    }
}
