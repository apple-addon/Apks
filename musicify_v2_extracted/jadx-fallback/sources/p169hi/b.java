package p169hi;

import java.lang.Enum;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b<T extends java.lang.Enum<T>> extends p042bi.AbstractC3139c<T> implements p169hi.a<T>, java.io.Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T[] f59252a;

    public b(T[] r2) {
            r1 = this;
            java.lang.String r0 = "entries"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f59252a = r2
            return
    }

    private final java.lang.Object writeReplace() {
            r1 = this;
            hi.c r0 = new hi.c
            T extends java.lang.Enum<T>[] r1 = r1.f59252a
            r0.<init>(r1)
            return r0
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final boolean contains(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof java.lang.Enum
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            java.lang.Enum r3 = (java.lang.Enum) r3
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r3, r0)
            T extends java.lang.Enum<T>[] r2 = r2.f59252a
            int r0 = r3.ordinal()
            java.lang.Object r2 = p042bi.n.W(r0, r2)
            java.lang.Enum r2 = (java.lang.Enum) r2
            if (r2 != r3) goto L1d
            r2 = 1
            return r2
        L1d:
            return r1
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
            r0 = this;
            T extends java.lang.Enum<T>[] r0 = r0.f59252a
            int r0 = r0.length
            return r0
    }

    @Override // java.util.List
    public final java.lang.Object get(int r4) {
            r3 = this;
            T extends java.lang.Enum<T>[] r3 = r3.f59252a
            int r0 = r3.length
            if (r4 < 0) goto La
            if (r4 >= r0) goto La
            r3 = r3[r4]
            return r3
        La:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "index: "
            java.lang.String r2 = ", size: "
            java.lang.String r4 = J3.r.d(r4, r0, r1, r2)
            r3.<init>(r4)
            throw r3
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final int indexOf(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof java.lang.Enum
            r1 = -1
            if (r0 != 0) goto L6
            return r1
        L6:
            java.lang.Enum r3 = (java.lang.Enum) r3
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r3.ordinal()
            T extends java.lang.Enum<T>[] r2 = r2.f59252a
            java.lang.Object r2 = p042bi.n.W(r0, r2)
            java.lang.Enum r2 = (java.lang.Enum) r2
            if (r2 != r3) goto L1c
            return r0
        L1c:
            return r1
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final int lastIndexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.lang.Enum
            if (r0 != 0) goto L6
            r1 = -1
            return r1
        L6:
            java.lang.Enum r2 = (java.lang.Enum) r2
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r2, r0)
            int r1 = r1.indexOf(r2)
            return r1
    }
}
