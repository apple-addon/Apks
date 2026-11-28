package Ie;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends Ie.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Ie.f f7620c;

    public d(Ie.f r1) {
            r0 = this;
            r0.<init>()
            r0.f7620c = r1
            return
    }

    @Override // Ie.f, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            Ie.f r0 = r0.f7620c
            boolean r0 = r0.contains(r1)
            return r0
    }

    @Override // java.util.List
    public final java.lang.Object get(int r2) {
            r1 = this;
            Ie.f r1 = r1.f7620c
            int r0 = r1.size()
            Ie.l.a(r2, r0)
            int r0 = r1.size()
            int r0 = r0 + (-1)
            int r0 = r0 - r2
            java.lang.Object r1 = r1.get(r0)
            return r1
    }

    @Override // Ie.f, java.util.List
    public final int indexOf(java.lang.Object r2) {
            r1 = this;
            Ie.f r1 = r1.f7620c
            int r2 = r1.lastIndexOf(r2)
            r0 = -1
            if (r2 < 0) goto L10
            int r1 = r1.size()
            int r1 = r1 + r0
            int r1 = r1 - r2
            return r1
        L10:
            return r0
    }

    @Override // Ie.f, java.util.List
    public final int lastIndexOf(java.lang.Object r2) {
            r1 = this;
            Ie.f r1 = r1.f7620c
            int r2 = r1.indexOf(r2)
            r0 = -1
            if (r2 < 0) goto L10
            int r1 = r1.size()
            int r1 = r1 + r0
            int r1 = r1 - r2
            return r1
        L10:
            return r0
    }

    @Override // Ie.f
    public final Ie.f n() {
            r0 = this;
            Ie.f r0 = r0.f7620c
            return r0
    }

    @Override // Ie.f
    public final Ie.f q(int r2, int r3) {
            r1 = this;
            Ie.f r1 = r1.f7620c
            int r0 = r1.size()
            Ie.l.b(r2, r3, r0)
            int r0 = r1.size()
            int r0 = r0 - r3
            int r3 = r1.size()
            int r3 = r3 - r2
            Ie.f r1 = r1.q(r0, r3)
            Ie.f r1 = r1.n()
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            Ie.f r0 = r0.f7620c
            int r0 = r0.size()
            return r0
    }

    @Override // Ie.f, java.util.List
    public final /* bridge */ /* synthetic */ java.util.List subList(int r1, int r2) {
            r0 = this;
            Ie.f r0 = r0.q(r1, r2)
            return r0
    }
}
