package Ii;

import Ei.p0;
import Ei.q0;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends q0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f7827d = new b("protected_and_package", true);

    @Override // Ei.q0
    public final Integer b(q0 visibility) {
        l.g(visibility, "visibility");
        if (equals(visibility)) {
            return 0;
        }
        if (visibility == p0.b.f3444d) {
            return null;
        }
        p064ci.c cVar = p0.f3442a;
        return visibility == p0.e.f3447d || visibility == p0.f.f3448d ? 1 : -1;
    }

    @Override // Ei.q0
    public final String s() {
        return "protected/*protected and package*/";
    }

    @Override // Ei.q0
    public final q0 u() {
        return p0.g.f3449d;
    }
}
