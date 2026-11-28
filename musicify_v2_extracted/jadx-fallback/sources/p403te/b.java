package p403te;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements java.util.concurrent.ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f76248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.ThreadFactory f76249b;

    public b(java.lang.String r2) {
            r1 = this;
            r1.<init>()
            java.util.concurrent.ThreadFactory r0 = java.util.concurrent.Executors.defaultThreadFactory()
            r1.f76249b = r0
            java.lang.String r0 = "Name must not be null"
            p283ne.C5538m.i(r2, r0)
            r1.f76248a = r2
            return
    }

    @Override // java.util.concurrent.ThreadFactory
    public final java.lang.Thread newThread(java.lang.Runnable r3) {
            r2 = this;
            Oa.k r0 = new Oa.k
            r1 = 1
            r0.<init>(r3, r1)
            java.util.concurrent.ThreadFactory r3 = r2.f76249b
            java.lang.Thread r3 = r3.newThread(r0)
            java.lang.String r2 = r2.f76248a
            r3.setName(r2)
            return r3
    }
}
