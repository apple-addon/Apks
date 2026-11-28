package p232kj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Dj.a.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p232kj.a f62949a = null;

    static {
            kj.a r0 = new kj.a
            r0.<init>()
            p232kj.a.f62949a = r0
            return
    }

    @Override // Dj.a.c
    public final java.lang.Iterable d(java.lang.Object r2) {
            r1 = this;
            Ei.n0 r2 = (Ei.n0) r2
            int r1 = p232kj.d.f62951a
            java.util.Collection r1 = r2.k()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = p042bi.p.A(r1, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L19:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L2d
            java.lang.Object r0 = r1.next()
            Ei.n0 r0 = (Ei.n0) r0
            Ei.n0 r0 = r0.a()
            r2.add(r0)
            goto L19
        L2d:
            return r2
    }
}
