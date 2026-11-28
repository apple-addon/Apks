package p740l0;

import android.view.inputmethod.CursorAnchorInfo;
import p419U0.C6544d;
import p902ui.C23539j;
import p985z1.C25659Q;
import p985z1.C25688s;

/* JADX INFO: renamed from: l0.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20113z {
    /* JADX INFO: renamed from: a */
    public static final void m26654a(CursorAnchorInfo.Builder builder, C25659Q c25659q, C6544d c6544d) {
        if (c6544d.m8826h()) {
            return;
        }
        C25688s c25688s = c25659q.f88232b;
        int i10 = c25688s.f88320f - 1;
        if (i10 < 0) {
            i10 = 0;
        }
        int iM29860h = C23539j.m29860h(c25688s.m32040e(c6544d.f22022b), 0, i10);
        C25688s c25688s2 = c25659q.f88232b;
        int iM29860h2 = C23539j.m29860h(c25688s2.m32040e(c6544d.f22024d), 0, i10);
        if (iM29860h > iM29860h2) {
            return;
        }
        while (true) {
            builder.addVisibleLineBounds(c25659q.m31975f(iM29860h), c25688s2.m32041f(iM29860h), c25659q.m31976g(iM29860h), c25688s2.m32037b(iM29860h));
            if (iM29860h == iM29860h2) {
                return;
            } else {
                iM29860h++;
            }
        }
    }
}
