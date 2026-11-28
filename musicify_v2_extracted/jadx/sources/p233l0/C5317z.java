package p233l0;

import U0.d;
import android.view.inputmethod.CursorAnchorInfo;
import p425ui.j;
import p507z1.C7030s;
import p507z1.Q;

/* JADX INFO: renamed from: l0.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5317z {
    public static final void a(CursorAnchorInfo.Builder builder, Q q2, d dVar) {
        if (dVar.h()) {
            return;
        }
        C7030s c7030s = q2.f86314b;
        int i10 = c7030s.f86402f - 1;
        if (i10 < 0) {
            i10 = 0;
        }
        int iH = j.h(c7030s.e(dVar.f21746b), 0, i10);
        C7030s c7030s2 = q2.f86314b;
        int iH2 = j.h(c7030s2.e(dVar.f21748d), 0, i10);
        if (iH > iH2) {
            return;
        }
        while (true) {
            builder.addVisibleLineBounds(q2.f(iH), c7030s2.f(iH), q2.g(iH), c7030s2.b(iH));
            if (iH == iH2) {
                return;
            } else {
                iH++;
            }
        }
    }
}
