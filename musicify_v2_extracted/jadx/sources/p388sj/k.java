package p388sj;

import Ei.b0;
import Hi.C1226z;
import p087dj.f;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j.c f75751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f75752b;

    public k(j.c cVar, j jVar) {
        this.f75751a = cVar;
        this.f75752b = jVar;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        f name = (f) obj;
        kotlin.jvm.internal.l.g(name, "name");
        j.c cVar = this.f75751a;
        Yi.f fVar = (Yi.f) cVar.f75747a.get(name);
        if (fVar == null) {
            return null;
        }
        j jVar = this.f75752b;
        return C1226z.U(jVar.f75739x.f74461a.f74441a, jVar, name, cVar.f75749c, new a(jVar.f75739x.f74461a.f74441a, new l(jVar, fVar)), b0.f3431a);
    }
}
