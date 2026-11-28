package vj;

import p426uj.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static X a(boolean z10, e eVar, g.a aVar, int i10) {
        r rVar = r.f77928a;
        if ((i10 & 8) != 0) {
            eVar = e.a.f77904b;
        }
        e kotlinTypePreparator = eVar;
        if ((i10 & 16) != 0) {
            aVar = g.a.f77905a;
        }
        g.a kotlinTypeRefiner = aVar;
        kotlin.jvm.internal.l.g(kotlinTypePreparator, "kotlinTypePreparator");
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new X(z10, true, rVar, kotlinTypePreparator, kotlinTypeRefiner);
    }
}
