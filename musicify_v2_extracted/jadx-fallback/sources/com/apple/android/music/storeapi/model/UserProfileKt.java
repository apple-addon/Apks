package com.apple.android.music.storeapi.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a/\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u0002H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"valueForKey", "M", "", "", "key", "default", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "StoreApi_musicRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UserProfileKt {
    public static final <M> M valueForKey(java.util.Map<java.lang.String, ?> r1, java.lang.String r2, M r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1.containsKey(r2)
            if (r0 == 0) goto L1b
            java.lang.Object r1 = r1.get(r2)
            if (r1 != 0) goto L17
            r1 = 0
        L17:
            if (r1 != 0) goto L1a
            goto L1b
        L1a:
            return r1
        L1b:
            return r3
    }
}
