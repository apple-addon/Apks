package p649g1;

import android.view.KeyEvent;
import kotlin.jvm.internal.C19981l;
import ni.InterfaceC20884b;

/* JADX INFO: renamed from: g1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C18622b {

    /* JADX INFO: renamed from: a */
    public final KeyEvent f60038a;

    public final boolean equals(Object obj) {
        if (obj instanceof C18622b) {
            return C19981l.m26521c(this.f60038a, ((C18622b) obj).f60038a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f60038a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.f60038a + ')';
    }
}
