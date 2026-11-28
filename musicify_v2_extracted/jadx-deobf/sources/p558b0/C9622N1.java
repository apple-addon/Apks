package p558b0;

import com.apple.android.music.library3.C12947Q0;
import java.util.ArrayList;
import p002A1.C0017D;
import p985z1.C25659Q;
import p985z1.C25670b;
import p985z1.C25688s;
import p985z1.C25690u;

/* JADX INFO: renamed from: b0.N1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9622N1 {
    /* JADX INFO: renamed from: a */
    public static final float m13981a(C25659Q c25659q, int i10) {
        if (i10 < 0 || c25659q.f88231a.f88221a.f88265b.length() == 0) {
            return 0.0f;
        }
        C25688s c25688s = c25659q.f88232b;
        int iMin = Math.min(c25688s.m32039d(i10), Math.min(c25688s.f88316b - 1, c25688s.f88320f - 1));
        if (i10 > c25688s.m32038c(iMin, false)) {
            return 0.0f;
        }
        c25688s.m32046m(iMin);
        ArrayList arrayList = c25688s.f88322h;
        C25690u c25690u = (C25690u) arrayList.get(C12947Q0.m16689s(iMin, arrayList));
        C25670b c25670b = c25690u.f88328a;
        int i11 = iMin - c25690u.f88331d;
        C0017D c0017d = c25670b.f88258d;
        return c0017d.m62e(i11) - c0017d.m64g(i11);
    }
}
