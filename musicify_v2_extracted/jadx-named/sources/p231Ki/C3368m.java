package p231Ki;

import dj.C18167f;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Ki.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3368m implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public static final C3368m f11378a = new C3368m();

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        String simpleName = ((Class) obj).getSimpleName();
        if (!C18167f.m24183p(simpleName)) {
            simpleName = null;
        }
        if (simpleName != null) {
            return C18167f.m24182o(simpleName);
        }
        return null;
    }
}
