package I3;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: I3.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1280b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1280b f7015b = new C1280b(new HashMap());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, Object> f7016a;

    public C1280b() {
        throw null;
    }

    public C1280b(HashMap map) {
        this.f7016a = Collections.unmodifiableMap(map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1280b) {
            return this.f7016a.equals(((C1280b) obj).f7016a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7016a.hashCode();
    }
}
