package Hi;

/* JADX INFO: renamed from: Hi.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1223w implements p308oi.l<p087dj.f, java.util.Collection<? extends Ei.U>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Hi.C1226z.a f6538a;

    public C1223w(Hi.C1226z.a r1) {
            r0 = this;
            r0.<init>()
            r0.f6538a = r1
            return
    }

    @Override // p308oi.l
    public final java.util.Collection<? extends Ei.U> invoke(p087dj.f r3) {
            r2 = this;
            dj.f r3 = (p087dj.f) r3
            Hi.z$a r2 = r2.f6538a
            if (r3 == 0) goto L15
            nj.l r0 = r2.i()
            Mi.c r1 = Mi.c.FOR_NON_TRACKED_SCOPE
            java.util.Collection r0 = r0.b(r3, r1)
            java.util.LinkedHashSet r2 = r2.j(r3, r0)
            return r2
        L15:
            r2.getClass()
            r2 = 4
            Hi.C1226z.a.h(r2)
            r2 = 0
            throw r2
    }
}
