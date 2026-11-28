package p178i6;

import java.util.Map;
import kotlin.jvm.internal.l;
import p042bi.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p f59664b = new p(y.f36259a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<Class<?>, Object> f59665a;

    public p(Map<Class<?>, ? extends Object> map) {
        this.f59665a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p) {
            return l.c(this.f59665a, ((p) obj).f59665a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f59665a.hashCode();
    }

    public final String toString() {
        return "Tags(tags=" + this.f59665a + ')';
    }
}
