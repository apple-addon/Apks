package p651g3;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: g3.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C18653m {

    /* JADX INFO: renamed from: a */
    public final int f60126a;

    /* JADX INFO: renamed from: a */
    public static String m24784a(int i10) {
        return "ContentScale(value=" + i10 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C18653m) {
            return this.f60126a == ((C18653m) obj).f60126a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f60126a);
    }

    public final String toString() {
        return m24784a(this.f60126a);
    }
}
