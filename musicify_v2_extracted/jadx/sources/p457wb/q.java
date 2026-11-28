package p457wb;

import Nj.C1709l;
import kotlin.Unit;
import p020ai.r;
import p308oi.l;
import p496yb.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements l<d, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f82279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1709l f82280b;

    public q(r rVar, C1709l c1709l) {
        this.f82279a = rVar;
        this.f82280b = c1709l;
    }

    @Override // p308oi.l
    public final Unit invoke(d dVar) {
        d result = dVar;
        kotlin.jvm.internal.l.g(result, "result");
        String str = this.f82279a.f82282b;
        C1709l c1709l = this.f82280b;
        if (!c1709l.w()) {
            if (result.f85202c) {
                c1709l.resumeWith(r.a(new t()));
            } else {
                c1709l.resumeWith(xb.d.a.ReExecute);
            }
        }
        return Unit.f62964a;
    }
}
