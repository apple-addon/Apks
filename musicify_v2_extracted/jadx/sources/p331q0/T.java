package p331q0;

import H0.h;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E0 f69023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f69024b;

    public T(E0 e10, h hVar) {
        this.f69023a = e10;
        this.f69024b = hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T)) {
            return false;
        }
        T t9 = (T) obj;
        return l.c(this.f69023a, t9.f69023a) && this.f69024b.equals(t9.f69024b);
    }

    public final int hashCode() {
        E0 e10 = this.f69023a;
        return this.f69024b.hashCode() + ((e10 == null ? 0 : e10.hashCode()) * 31);
    }

    public final String toString() {
        return "FadeInFadeOutAnimationItem(key=" + this.f69023a + ", transition=" + this.f69024b + ')';
    }
}
