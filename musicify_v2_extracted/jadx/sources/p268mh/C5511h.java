package p268mh;

import O0.i;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: renamed from: mh.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5511h {
    public static final i a(i iVar, C5525w c5525w, x style, l<? super InterfaceC5518o, Unit> lVar) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        kotlin.jvm.internal.l.g(style, "style");
        return iVar.d1(new C5515l(c5525w, style, lVar));
    }

    public static i b(i iVar, C5525w c5525w, x xVar, l lVar, int i10) {
        if ((i10 & 2) != 0) {
            xVar = x.f65612f;
        }
        if ((i10 & 4) != 0) {
            lVar = null;
        }
        return a(iVar, c5525w, xVar, lVar);
    }
}
