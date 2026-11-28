package p042bi;

/* JADX INFO: renamed from: bi.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3149m extends p042bi.AbstractC3139c<java.lang.Integer> implements java.util.RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int[] f36251a;

    public C3149m(int[] r1) {
            r0 = this;
            r0.<init>()
            r0.f36251a = r1
            return
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final boolean contains(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.lang.Integer
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            int[] r1 = r1.f36251a
            boolean r1 = p042bi.n.M(r2, r1)
            return r1
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
            r0 = this;
            int[] r0 = r0.f36251a
            int r0 = r0.length
            return r0
    }

    @Override // java.util.List
    public final java.lang.Object get(int r1) {
            r0 = this;
            int[] r0 = r0.f36251a
            r0 = r0[r1]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final int indexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.lang.Integer
            if (r0 != 0) goto L6
            r1 = -1
            return r1
        L6:
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            int[] r1 = r1.f36251a
            int r1 = p042bi.n.X(r2, r1)
            return r1
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection
    public final boolean isEmpty() {
            r0 = this;
            int[] r0 = r0.f36251a
            int r0 = r0.length
            if (r0 != 0) goto L7
            r0 = 1
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final int lastIndexOf(java.lang.Object r5) {
            r4 = this;
            boolean r0 = r5 instanceof java.lang.Integer
            r1 = -1
            if (r0 != 0) goto L6
            return r1
        L6:
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            int[] r4 = r4.f36251a
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r4.length
            int r0 = r0 + r1
            if (r0 < 0) goto L23
        L17:
            int r2 = r0 + (-1)
            r3 = r4[r0]
            if (r5 != r3) goto L1e
            return r0
        L1e:
            if (r2 >= 0) goto L21
            goto L23
        L21:
            r0 = r2
            goto L17
        L23:
            return r1
    }
}
