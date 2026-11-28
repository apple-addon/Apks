package com.apple.android.music.storeapi.model;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a/\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u0002H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, m26487d2 = {"valueForKey", "M", "", "", "key", "default", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "StoreApi_musicRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UserProfileKt {
    public static final <M> M valueForKey(Map<String, ?> map, String key, M m10) {
        C19981l.m26525g(map, "<this>");
        C19981l.m26525g(key, "key");
        if (map.containsKey(key)) {
            M m11 = (M) map.get(key);
            if (m11 == null) {
                m11 = null;
            }
            if (m11 != null) {
                return m11;
            }
        }
        return m10;
    }
}
