package p187Ig;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: Ig.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2398c {

    /* JADX INFO: renamed from: a */
    public final String f7712a;

    /* JADX INFO: renamed from: b */
    public final Map<Class<?>, Object> f7713b;

    public C2398c(String str, Map<Class<?>, Object> map) {
        this.f7712a = str;
        this.f7713b = map;
    }

    /* JADX INFO: renamed from: a */
    public static C2398c m3771a(String str) {
        return new C2398c(str, Collections.EMPTY_MAP);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2398c)) {
            return false;
        }
        C2398c c2398c = (C2398c) obj;
        return this.f7712a.equals(c2398c.f7712a) && this.f7713b.equals(c2398c.f7713b);
    }

    public final int hashCode() {
        return this.f7713b.hashCode() + (this.f7712a.hashCode() * 31);
    }

    public final String toString() {
        return "FieldDescriptor{name=" + this.f7712a + ", properties=" + this.f7713b.values() + "}";
    }
}
