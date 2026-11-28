package Ii;

import Ei.p0;
import Ei.q0;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends q0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f7826d = new a("package", false);

    @Override // Ei.q0
    public final Integer b(q0 visibility) {
        l.g(visibility, "visibility");
        if (this == visibility) {
            return 0;
        }
        p064ci.c cVar = p0.f3442a;
        return (visibility == p0.e.f3447d || visibility == p0.f.f3448d) ? 1 : -1;
    }

    @Override // Ei.q0
    public final String s() {
        return "public/*package*/";
    }

    @Override // Ei.q0
    public final q0 u() {
        return p0.g.f3449d;
    }
}
