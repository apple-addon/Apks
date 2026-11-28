package p024b0;

import A1.D;
import com.apple.android.music.library3.Q0;
import java.util.ArrayList;
import p507z1.C7014b;
import p507z1.C7030s;
import p507z1.C7032u;
import p507z1.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N1 {
    public static final float a(Q q2, int i10) {
        if (i10 < 0 || q2.f86313a.f86303a.f86347b.length() == 0) {
            return 0.0f;
        }
        C7030s c7030s = q2.f86314b;
        int iMin = Math.min(c7030s.d(i10), Math.min(c7030s.f86398b - 1, c7030s.f86402f - 1));
        if (i10 > c7030s.c(iMin, false)) {
            return 0.0f;
        }
        c7030s.m(iMin);
        ArrayList arrayList = c7030s.f86404h;
        C7032u c7032u = (C7032u) arrayList.get(Q0.s(iMin, arrayList));
        C7014b c7014b = c7032u.f86410a;
        int i11 = iMin - c7032u.f86413d;
        D d10 = c7014b.f86340d;
        return d10.e(i11) - d10.g(i11);
    }
}
