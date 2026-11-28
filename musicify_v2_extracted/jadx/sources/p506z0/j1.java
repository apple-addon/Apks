package p506z0;

import kotlin.jvm.internal.l;
import p287ni.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@b
public final class j1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC6988n f86041a;

    public final boolean equals(Object obj) {
        if (obj instanceof j1) {
            return l.c(this.f86041a, ((j1) obj).f86041a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f86041a.hashCode();
    }

    public final String toString() {
        return "SkippableUpdater(composer=" + this.f86041a + ')';
    }
}
