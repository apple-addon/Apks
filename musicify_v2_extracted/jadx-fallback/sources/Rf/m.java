package Rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class m extends Rf.i implements java.util.Set {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f18281c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient Rf.l f18282b;

    public m() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L2d
        L3:
            boolean r0 = r3 instanceof Rf.m
            if (r0 == 0) goto L13
            r0 = r3
            Rf.m r0 = (Rf.m) r0
            r0.q()
            int r0 = r3.hashCode()
            if (r0 != 0) goto L2f
        L13:
            if (r3 != r2) goto L16
            goto L2d
        L16:
            boolean r0 = r3 instanceof java.util.Set
            if (r0 == 0) goto L2f
            java.util.Set r3 = (java.util.Set) r3
            int r0 = r2.size()     // Catch: java.lang.Throwable -> L2f
            int r1 = r3.size()     // Catch: java.lang.Throwable -> L2f
            if (r0 != r1) goto L2f
            boolean r2 = r2.containsAll(r3)     // Catch: java.lang.Throwable -> L2f
            if (r2 != 0) goto L2d
            goto L2f
        L2d:
            r2 = 1
            return r2
        L2f:
            r2 = 0
            return r2
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
            r3 = this;
            java.util.Iterator r3 = r3.iterator()
            r0 = 0
            r1 = r0
        L6:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L1a
            java.lang.Object r2 = r3.next()
            if (r2 == 0) goto L17
            int r2 = r2.hashCode()
            goto L18
        L17:
            r2 = r0
        L18:
            int r1 = r1 + r2
            goto L6
        L1a:
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ java.util.Iterator iterator() {
            r0 = this;
            Rf.j r0 = r0.n()
            return r0
    }

    public abstract Rf.j n();

    public void q() {
            r0 = this;
            r0 = 0
            throw r0
    }
}
