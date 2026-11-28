package com.apple.android.music.storeapi.stores.migrators;

import com.apple.android.music.storeapi.stores.BaseStoreKt;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a)\u0010\u0003\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0006"}, d2 = {"T", "Lkotlin/Function0;", "block", "nullifyException", "(Loi/a;)Ljava/lang/Object;", "logException", "StoreApi_musicRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CookieStoreMigratorKt {
    public static final <T> T logException(a<? extends T> block) throws Exception {
        l.g(block, "block");
        try {
            return block.invoke();
        } catch (Exception e10) {
            String localizedMessage = e10.getLocalizedMessage();
            l.f(localizedMessage, "getLocalizedMessage(...)");
            BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
            throw e10;
        }
    }

    public static final <T> T nullifyException(a<? extends T> block) {
        l.g(block, "block");
        try {
            return block.invoke();
        } catch (Exception unused) {
            return null;
        }
    }
}
