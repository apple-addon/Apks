package p457wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements p308oi.l<p496yb.d, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p457wb.r f82279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f82280b;

    public q(p457wb.r r1, Nj.C1709l r2) {
            r0 = this;
            r0.<init>()
            r0.f82279a = r1
            r0.f82280b = r2
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(p496yb.d r2) {
            r1 = this;
            yb.d r2 = (p496yb.d) r2
            java.lang.String r0 = "result"
            kotlin.jvm.internal.l.g(r2, r0)
            wb.r r0 = r1.f82279a
            java.lang.String r0 = r0.f82282b
            Nj.l r1 = r1.f82280b
            boolean r0 = r1.w()
            if (r0 != 0) goto L29
            boolean r2 = r2.f85202c
            if (r2 == 0) goto L24
            wb.t r2 = new wb.t
            r2.<init>()
            ai.q$a r2 = p020ai.r.a(r2)
            r1.resumeWith(r2)
            goto L29
        L24:
            xb.d$a r2 = xb.d.a.ReExecute
            r1.resumeWith(r2)
        L29:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
