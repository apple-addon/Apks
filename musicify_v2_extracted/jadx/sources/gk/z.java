package gk;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f58944a = new LinkedHashMap();

    public final y a() {
        return new y(this.f58944a);
    }

    public final l b(l element, String key) {
        kotlin.jvm.internal.l.g(key, "key");
        kotlin.jvm.internal.l.g(element, "element");
        return (l) this.f58944a.put(key, element);
    }
}
