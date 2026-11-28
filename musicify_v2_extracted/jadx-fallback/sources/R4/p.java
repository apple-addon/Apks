package R4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p implements java.util.Iterator<O4.G>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ R4.q f16923c;

    public p(R4.q r1) {
            r0 = this;
            r0.<init>()
            r0.f16923c = r1
            r1 = -1
            r0.f16921a = r1
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r2 = this;
            int r0 = r2.f16921a
            r1 = 1
            int r0 = r0 + r1
            R4.q r2 = r2.f16923c
            F.c0<O4.G> r2 = r2.f16925b
            int r2 = r2.h()
            if (r0 >= r2) goto Lf
            return r1
        Lf:
            r2 = 0
            return r2
    }

    @Override // java.util.Iterator
    public final O4.G next() {
            r3 = this;
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L19
            r0 = 1
            r3.f16922b = r0
            R4.q r1 = r3.f16923c
            F.c0<O4.G> r1 = r1.f16925b
            int r2 = r3.f16921a
            int r2 = r2 + r0
            r3.f16921a = r2
            java.lang.Object r3 = r1.i(r2)
            O4.G r3 = (O4.G) r3
            return r3
        L19:
            java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
            r3.<init>()
            throw r3
    }

    @Override // java.util.Iterator
    public final void remove() {
            r5 = this;
            boolean r0 = r5.f16922b
            if (r0 == 0) goto L2a
            R4.q r0 = r5.f16923c
            F.c0<O4.G> r0 = r0.f16925b
            int r1 = r5.f16921a
            java.lang.Object r1 = r0.i(r1)
            O4.G r1 = (O4.G) r1
            r2 = 0
            r1.f14634c = r2
            int r1 = r5.f16921a
            java.lang.Object[] r2 = r0.f3597c
            r3 = r2[r1]
            java.lang.Object r4 = F.d0.f3610a
            if (r3 == r4) goto L22
            r2[r1] = r4
            r2 = 1
            r0.f3595a = r2
        L22:
            int r1 = r1 + (-1)
            r5.f16921a = r1
            r0 = 0
            r5.f16922b = r0
            return
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "You must call next() before you can remove an element"
            r5.<init>(r0)
            throw r5
    }
}
