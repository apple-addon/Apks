package p258m7;

import com.apple.android.music.library3.librarypin.p;
import com.apple.android.music.utils.F;
import p425ui.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g {
    public static int a(int i10, boolean z10) {
        F.f51085a.getClass();
        float fL = p.l(F.b(i10), new a(0.04f, 0.1f), i.a.f65156a, false);
        if (!z10) {
            fL = Math.max(0.0f, fL - 0.025f);
        }
        return F.e(fL, z10 ? -1 : -16777216);
    }
}
