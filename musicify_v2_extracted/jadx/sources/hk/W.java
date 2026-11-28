package hk;

import fk.A0;
import fk.r0;
import fk.u0;
import fk.x0;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set<p088dk.e> f59326a = p042bi.n.q0(new p088dk.e[]{u0.f58359b, x0.f58374b, r0.f58349b, A0.f58259b});

    public static final boolean a(p088dk.e eVar) {
        kotlin.jvm.internal.l.g(eVar, "<this>");
        return eVar.isInline() && f59326a.contains(eVar);
    }
}
