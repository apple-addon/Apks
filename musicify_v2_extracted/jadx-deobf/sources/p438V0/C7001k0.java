package p438V0;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: V0.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C7001k0 {
    /* JADX INFO: renamed from: a */
    public static String m9444a(int i10) {
        if (i10 == 0) {
            return "Clamp";
        }
        if (i10 == 1) {
            return "Repeated";
        }
        if (i10 == 2) {
            return "Mirror";
        }
        return i10 == 3 ? "Decal" : "Unknown";
    }
}
