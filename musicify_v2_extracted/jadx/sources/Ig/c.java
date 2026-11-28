package Ig;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<Class<?>, Object> f7632b;

    public c(String str, Map<Class<?>, Object> map) {
        this.f7631a = str;
        this.f7632b = map;
    }

    public static c a(String str) {
        return new c(str, Collections.EMPTY_MAP);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f7631a.equals(cVar.f7631a) && this.f7632b.equals(cVar.f7632b);
    }

    public final int hashCode() {
        return this.f7632b.hashCode() + (this.f7631a.hashCode() * 31);
    }

    public final String toString() {
        return "FieldDescriptor{name=" + this.f7631a + ", properties=" + this.f7632b.values() + "}";
    }
}
