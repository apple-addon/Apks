package hk;

import dk.InterfaceC18177e;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: hk.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19013s {

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f60933a = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: hk.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> {
    }

    /* JADX INFO: renamed from: a */
    public final <T> T m25247a(InterfaceC18177e descriptor, a<T> aVar) {
        C19981l.m26525g(descriptor, "descriptor");
        Map map = (Map) this.f60933a.get(descriptor);
        T t9 = map != null ? (T) map.get(aVar) : null;
        if (t9 == null) {
            return null;
        }
        return t9;
    }
}
