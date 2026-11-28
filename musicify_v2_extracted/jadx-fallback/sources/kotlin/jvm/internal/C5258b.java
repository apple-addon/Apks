package kotlin.jvm.internal;

/* JADX INFO: renamed from: kotlin.jvm.internal.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5258b<T> implements java.util.Iterator<T>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T[] f62980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f62981b;

    public C5258b(T[] r2) {
            r1 = this;
            java.lang.String r0 = "array"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f62980a = r2
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            int r0 = r1.f62981b
            T[] r1 = r1.f62980a
            int r1 = r1.length
            if (r0 >= r1) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // java.util.Iterator
    public final T next() {
            r3 = this;
            T[] r0 = r3.f62980a     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Lb
            int r1 = r3.f62981b     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Lb
            int r2 = r1 + 1
            r3.f62981b = r2     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Lb
            r3 = r0[r1]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Lb
            return r3
        Lb:
            r0 = move-exception
            int r1 = r3.f62981b
            int r1 = r1 + (-1)
            r3.f62981b = r1
            java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
            java.lang.String r0 = r0.getMessage()
            r3.<init>(r0)
            throw r3
    }

    @Override // java.util.Iterator
    public final void remove() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r1.<init>(r0)
            throw r1
    }
}
