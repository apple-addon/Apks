package F;

/* JADX INFO: renamed from: F.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1097e<T> implements java.util.Iterator<T>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3613c;

    public AbstractC1097e(int r1) {
            r0 = this;
            r0.<init>()
            r0.f3611a = r1
            return
    }

    public abstract T a(int r1);

    public abstract void b(int r1);

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            int r0 = r1.f3612b
            int r1 = r1.f3611a
            if (r0 >= r1) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    @Override // java.util.Iterator
    public final T next() {
            r3 = this;
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L15
            int r0 = r3.f3612b
            java.lang.Object r0 = r3.a(r0)
            int r1 = r3.f3612b
            r2 = 1
            int r1 = r1 + r2
            r3.f3612b = r1
            r3.f3613c = r2
            return r0
        L15:
            java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
            r3.<init>()
            throw r3
    }

    @Override // java.util.Iterator
    public final void remove() {
            r1 = this;
            boolean r0 = r1.f3613c
            if (r0 == 0) goto L17
            int r0 = r1.f3612b
            int r0 = r0 + (-1)
            r1.f3612b = r0
            r1.b(r0)
            int r0 = r1.f3611a
            int r0 = r0 + (-1)
            r1.f3611a = r0
            r0 = 0
            r1.f3613c = r0
            return
        L17:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Call next() before removing an element."
            r1.<init>(r0)
            throw r1
    }
}
