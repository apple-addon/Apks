package hk;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: hk.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5036s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f59371a = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: hk.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> {
    }

    public final <T> T a(p088dk.e descriptor, a<T> aVar) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        Map map = (Map) this.f59371a.get(descriptor);
        T t9 = map != null ? (T) map.get(aVar) : null;
        if (t9 == null) {
            return null;
        }
        return t9;
    }
}
