package p540a1;

import android.graphics.BlurMaskFilter;
import p438V0.C7017y;
import p438V0.InterfaceC6976W;

/* JADX INFO: renamed from: a1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8367b {
    /* JADX INFO: renamed from: a */
    public static void m10891a(InterfaceC6976W interfaceC6976W, int i10, BlurMaskFilter blurMaskFilter, int i11) {
        long j10 = C7017y.f23605b;
        if ((i11 & 2) != 0) {
            i10 = 3;
        }
        if ((i11 & 4) != 0) {
            blurMaskFilter = null;
        }
        int i12 = (i11 & 8) != 0 ? 0 : 1;
        interfaceC6976W.mo9375c(j10);
        interfaceC6976W.mo9377e(i10);
        interfaceC6976W.mo9381i(i12);
        interfaceC6976W.mo9376d().setMaskFilter(blurMaskFilter);
    }
}
