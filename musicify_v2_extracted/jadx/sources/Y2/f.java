package Y2;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f26606a;

    public f(LinkedHashMap linkedHashMap) {
        this.f26606a = linkedHashMap;
    }

    @Override // Y2.c
    public final Map<c.a<? extends Object>, Object> a() {
        return Collections.unmodifiableMap(this.f26606a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return l.c(this.f26606a, ((f) obj).f26606a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f26606a.hashCode();
    }

    public final String toString() {
        return this.f26606a.toString();
    }

    public f() {
        this(new LinkedHashMap());
    }
}
