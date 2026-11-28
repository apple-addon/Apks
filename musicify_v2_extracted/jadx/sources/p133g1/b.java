package p133g1;

import android.view.KeyEvent;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KeyEvent f58485a;

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return l.c(this.f58485a, ((b) obj).f58485a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f58485a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.f58485a + ')';
    }
}
