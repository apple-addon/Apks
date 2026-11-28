package p984z0;

import kotlin.jvm.internal.C19981l;
import ni.InterfaceC20884b;

/* JADX INFO: renamed from: z0.j1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C25594j1<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC25604n f87950a;

    public final boolean equals(Object obj) {
        if (obj instanceof C25594j1) {
            return C19981l.m26521c(this.f87950a, ((C25594j1) obj).f87950a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f87950a.hashCode();
    }

    public final String toString() {
        return "SkippableUpdater(composer=" + this.f87950a + ')';
    }
}
