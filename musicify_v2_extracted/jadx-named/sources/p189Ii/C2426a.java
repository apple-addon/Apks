package p189Ii;

import ci.C10360c;
import kotlin.jvm.internal.C19981l;
import p106Ei.AbstractC1163q0;
import p106Ei.C1161p0;

/* JADX INFO: renamed from: Ii.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2426a extends AbstractC1163q0 {

    /* JADX INFO: renamed from: d */
    public static final C2426a f7915d = new C2426a("package", false);

    @Override // p106Ei.AbstractC1163q0
    /* JADX INFO: renamed from: b */
    public final Integer mo1938b(AbstractC1163q0 visibility) {
        C19981l.m26525g(visibility, "visibility");
        if (this == visibility) {
            return 0;
        }
        C10360c c10360c = C1161p0.f3450a;
        return (visibility == C1161p0.e.f3455d || visibility == C1161p0.f.f3456d) ? 1 : -1;
    }

    @Override // p106Ei.AbstractC1163q0
    /* JADX INFO: renamed from: s */
    public final String mo1915s() {
        return "public/*package*/";
    }

    @Override // p106Ei.AbstractC1163q0
    /* JADX INFO: renamed from: u */
    public final AbstractC1163q0 mo1960u() {
        return C1161p0.g.f3457d;
    }
}
