package com.apple.android.music.storeapi.stores.migrators;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a)\u0010\u0003\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0006"}, d2 = {"T", "Lkotlin/Function0;", "block", "nullifyException", "(Loi/a;)Ljava/lang/Object;", "logException", "StoreApi_musicRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CookieStoreMigratorKt {
    public static final <T> T logException(p308oi.a<? extends T> r3) {
            java.lang.String r0 = "block"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r3 = r3.invoke()     // Catch: java.lang.Exception -> La
            return r3
        La:
            r3 = move-exception
            com.apple.android.music.storeapi.stores.migrators.StoreApiLogException r0 = new com.apple.android.music.storeapi.stores.migrators.StoreApiLogException
            java.lang.String r1 = r3.getLocalizedMessage()
            java.lang.String r2 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.<init>(r1, r3)
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r0)
            throw r3
    }

    public static final <T> T nullifyException(p308oi.a<? extends T> r1) {
            java.lang.String r0 = "block"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.Object r1 = r1.invoke()     // Catch: java.lang.Exception -> La
            return r1
        La:
            r1 = 0
            return r1
    }
}
