package Wi;

import p426uj.AbstractC6333z;
import p426uj.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements p348qj.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f25132a = new o();

    @Override // p348qj.s
    public final AbstractC6333z a(Yi.p proto, String flexibleId, H lowerBound, H upperBound) {
        kotlin.jvm.internal.l.g(proto, "proto");
        kotlin.jvm.internal.l.g(flexibleId, "flexibleId");
        kotlin.jvm.internal.l.g(lowerBound, "lowerBound");
        kotlin.jvm.internal.l.g(upperBound, "upperBound");
        if (flexibleId.equals("kotlin.jvm.PlatformType")) {
            return proto.g(p043bj.a.f36267g) ? new Si.i(lowerBound, upperBound) : p426uj.C.a(lowerBound, upperBound);
        }
        return wj.l.c(wj.k.ERROR_FLEXIBLE_TYPE, flexibleId, lowerBound.toString(), upperBound.toString());
    }
}
