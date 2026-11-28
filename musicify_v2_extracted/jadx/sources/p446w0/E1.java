package p446w0;

import H0.h;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N4 f78096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f78097b;

    public E1(N4 n10, h hVar) {
        this.f78096a = n10;
        this.f78097b = hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E1)) {
            return false;
        }
        E1 e10 = (E1) obj;
        return l.c(this.f78096a, e10.f78096a) && this.f78097b.equals(e10.f78097b);
    }

    public final int hashCode() {
        N4 n10 = this.f78096a;
        return this.f78097b.hashCode() + ((n10 == null ? 0 : n10.hashCode()) * 31);
    }

    public final String toString() {
        return "FadeInFadeOutAnimationItem(key=" + this.f78096a + ", transition=" + this.f78097b + ')';
    }
}
