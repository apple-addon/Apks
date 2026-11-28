package p082de;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P extends android.util.LruCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p082de.C4925d f56760a;

    public P(p082de.C4925d r1) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f56760a = r1
            r1 = 20
            r0.<init>(r1)
            return
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            java.lang.Integer r2 = (java.lang.Integer) r2
            be.n r3 = (p038be.C3125n) r3
            be.n r4 = (p038be.C3125n) r4
            if (r1 != 0) goto L9
            return
        L9:
            de.d r0 = r0.f56760a
            java.util.ArrayList r0 = r0.f56785g
            p283ne.C5538m.h(r0)
            r0.add(r2)
            return
    }
}
