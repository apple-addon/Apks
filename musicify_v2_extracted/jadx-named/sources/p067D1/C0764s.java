package p067D1;

import p096E8.C1033d;

/* JADX INFO: renamed from: D1.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0764s extends AbstractC0751f {

    /* JADX INFO: renamed from: f */
    public final C1033d f2524f;

    public C0764s(C1033d c1033d) {
        this.f2524f = c1033d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0764s) {
            return this.f2524f.equals(((C0764s) obj).f2524f);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2524f.hashCode();
    }

    public final String toString() {
        return "LoadedFontFamily(typeface=" + this.f2524f + ')';
    }
}
