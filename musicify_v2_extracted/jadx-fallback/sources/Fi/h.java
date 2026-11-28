package Fi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements Fi.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<Fi.b> f4449a;

    public h(java.util.List<? extends Fi.b> r1) {
            r0 = this;
            r0.<init>()
            r0.f4449a = r1
            return
    }

    @Override // Fi.g
    public final boolean c0(p087dj.c r1) {
            r0 = this;
            boolean r0 = Fi.g.b.b(r0, r1)
            return r0
    }

    @Override // Fi.g
    public final boolean isEmpty() {
            r0 = this;
            java.util.List<Fi.b> r0 = r0.f4449a
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<Fi.b> iterator() {
            r0 = this;
            java.util.List<Fi.b> r0 = r0.f4449a
            java.util.Iterator r0 = r0.iterator()
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.util.List<Fi.b> r0 = r0.f4449a
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // Fi.g
    public final Fi.b x(p087dj.c r1) {
            r0 = this;
            Fi.b r0 = Fi.g.b.a(r0, r1)
            return r0
    }
}
