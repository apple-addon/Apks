package p763m7;

import com.apple.android.music.library3.librarypin.C13018p;
import com.apple.android.music.utils.C15493F;
import p902ui.C23530a;

/* JADX INFO: renamed from: m7.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20588g {
    /* JADX INFO: renamed from: a */
    public static int m27137a(int i10, boolean z10) {
        C15493F.f52463a.getClass();
        float fM16749l = C13018p.m16749l(C15493F.m19322b(i10), new C23530a(0.04f, 0.1f), AbstractC20590i.a.f66808a, false);
        if (!z10) {
            fM16749l = Math.max(0.0f, fM16749l - 0.025f);
        }
        return C15493F.m19325e(fM16749l, z10 ? -1 : -16777216);
    }
}
