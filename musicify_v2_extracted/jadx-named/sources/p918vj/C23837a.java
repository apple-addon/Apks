package p918vj;

import kotlin.jvm.internal.C19981l;
import p903uj.C23562X;

/* JADX INFO: renamed from: vj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23837a {
    /* JADX INFO: renamed from: a */
    public static C23562X m30184a(boolean z10, AbstractC23841e abstractC23841e, AbstractC23843g.a aVar, int i10) {
        C23854r c23854r = C23854r.f79693a;
        if ((i10 & 8) != 0) {
            abstractC23841e = AbstractC23841e.a.f79669b;
        }
        AbstractC23841e kotlinTypePreparator = abstractC23841e;
        if ((i10 & 16) != 0) {
            aVar = AbstractC23843g.a.f79670a;
        }
        AbstractC23843g.a kotlinTypeRefiner = aVar;
        C19981l.m26525g(kotlinTypePreparator, "kotlinTypePreparator");
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C23562X(z10, true, c23854r, kotlinTypePreparator, kotlinTypeRefiner);
    }
}
