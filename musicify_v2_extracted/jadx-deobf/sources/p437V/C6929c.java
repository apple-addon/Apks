package p437V;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: V.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C6929c {

    /* JADX INFO: renamed from: a */
    public final long f23412a;

    public final boolean equals(Object obj) {
        if (obj instanceof C6929c) {
            return this.f23412a == ((C6929c) obj).f23412a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f23412a);
    }

    public final String toString() {
        return "GridItemSpan(packedValue=" + this.f23412a + ')';
    }
}
