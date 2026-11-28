package p109ej;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends java.util.AbstractList<java.lang.String> implements java.util.RandomAccess, p109ej.n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p109ej.w f57400b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f57401a;

    static {
            ej.m r0 = new ej.m
            r0.<init>()
            ej.w r1 = new ej.w
            r1.<init>(r0)
            p109ej.m.f57400b = r1
            return
    }

    public m() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f57401a = r0
            return
    }

    public m(p109ej.n r3) {
            r2 = this;
            r2.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r3.size()
            r0.<init>(r1)
            r2.f57401a = r0
            r2.addAll(r3)
            return
    }

    @Override // p109ej.n
    public final void A0(p109ej.o r2) {
            r1 = this;
            java.util.ArrayList r0 = r1.f57401a
            r0.add(r2)
            int r2 = r1.modCount
            int r2 = r2 + 1
            r1.modCount = r2
            return
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r2, java.lang.Object r3) {
            r1 = this;
            java.lang.String r3 = (java.lang.String) r3
            java.util.ArrayList r0 = r1.f57401a
            r0.add(r2, r3)
            int r2 = r1.modCount
            int r2 = r2 + 1
            r1.modCount = r2
            return
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int r2, java.util.Collection<? extends java.lang.String> r3) {
            r1 = this;
            boolean r0 = r3 instanceof p109ej.n
            if (r0 == 0) goto La
            ej.n r3 = (p109ej.n) r3
            java.util.List r3 = r3.h()
        La:
            java.util.ArrayList r0 = r1.f57401a
            boolean r2 = r0.addAll(r2, r3)
            int r3 = r1.modCount
            int r3 = r3 + 1
            r1.modCount = r3
            return r2
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(java.util.Collection<? extends java.lang.String> r2) {
            r1 = this;
            java.util.ArrayList r0 = r1.f57401a
            int r0 = r0.size()
            boolean r1 = r1.addAll(r0, r2)
            return r1
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
            r1 = this;
            java.util.ArrayList r0 = r1.f57401a
            r0.clear()
            int r0 = r1.modCount
            int r0 = r0 + 1
            r1.modCount = r0
            return
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object get(int r5) {
            r4 = this;
            java.util.ArrayList r4 = r4.f57401a
            java.lang.Object r0 = r4.get(r5)
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Ld
            java.lang.String r0 = (java.lang.String) r0
            return r0
        Ld:
            boolean r1 = r0 instanceof p109ej.c
            if (r1 == 0) goto L21
            ej.c r0 = (p109ej.c) r0
            java.lang.String r1 = r0.E()
            boolean r0 = r0.r()
            if (r0 == 0) goto L20
            r4.set(r5, r1)
        L20:
            return r1
        L21:
            byte[] r0 = (byte[]) r0
            byte[] r1 = p109ej.i.f57395a
            java.lang.String r1 = new java.lang.String     // Catch: java.io.UnsupportedEncodingException -> L38
            java.lang.String r2 = "UTF-8"
            r1.<init>(r0, r2)     // Catch: java.io.UnsupportedEncodingException -> L38
            int r2 = r0.length
            r3 = 0
            int r0 = Oc.c.l(r0, r3, r2)
            if (r0 != 0) goto L37
            r4.set(r5, r1)
        L37:
            return r1
        L38:
            r4 = move-exception
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.String r0 = "UTF-8 not supported?"
            r5.<init>(r0, r4)
            throw r5
    }

    @Override // p109ej.n
    public final java.util.List<?> h() {
            r0 = this;
            java.util.ArrayList r0 = r0.f57401a
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            return r0
    }

    @Override // p109ej.n
    public final p109ej.w o() {
            r1 = this;
            ej.w r0 = new ej.w
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object remove(int r2) {
            r1 = this;
            java.util.ArrayList r0 = r1.f57401a
            java.lang.Object r2 = r0.remove(r2)
            int r0 = r1.modCount
            int r0 = r0 + 1
            r1.modCount = r0
            boolean r1 = r2 instanceof java.lang.String
            if (r1 == 0) goto L13
            java.lang.String r2 = (java.lang.String) r2
            return r2
        L13:
            boolean r1 = r2 instanceof p109ej.c
            if (r1 == 0) goto L1e
            ej.c r2 = (p109ej.c) r2
            java.lang.String r1 = r2.E()
            return r1
        L1e:
            byte[] r2 = (byte[]) r2
            byte[] r1 = p109ej.i.f57395a
            java.lang.String r1 = new java.lang.String     // Catch: java.io.UnsupportedEncodingException -> L2a
            java.lang.String r0 = "UTF-8"
            r1.<init>(r2, r0)     // Catch: java.io.UnsupportedEncodingException -> L2a
            return r1
        L2a:
            r1 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r0 = "UTF-8 not supported?"
            r2.<init>(r0, r1)
            throw r2
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object set(int r1, java.lang.Object r2) {
            r0 = this;
            java.lang.String r2 = (java.lang.String) r2
            java.util.ArrayList r0 = r0.f57401a
            java.lang.Object r0 = r0.set(r1, r2)
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            return r0
        Lf:
            boolean r1 = r0 instanceof p109ej.c
            if (r1 == 0) goto L1a
            ej.c r0 = (p109ej.c) r0
            java.lang.String r0 = r0.E()
            return r0
        L1a:
            byte[] r0 = (byte[]) r0
            byte[] r1 = p109ej.i.f57395a
            java.lang.String r1 = new java.lang.String     // Catch: java.io.UnsupportedEncodingException -> L26
            java.lang.String r2 = "UTF-8"
            r1.<init>(r0, r2)     // Catch: java.io.UnsupportedEncodingException -> L26
            return r1
        L26:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "UTF-8 not supported?"
            r1.<init>(r2, r0)
            throw r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            java.util.ArrayList r0 = r0.f57401a
            int r0 = r0.size()
            return r0
    }

    @Override // p109ej.n
    public final p109ej.c t(int r6) {
            r5 = this;
            java.util.ArrayList r5 = r5.f57401a
            java.lang.Object r0 = r5.get(r6)
            boolean r1 = r0 instanceof p109ej.c
            if (r1 == 0) goto Le
            r1 = r0
            ej.c r1 = (p109ej.c) r1
            goto L3e
        Le:
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L2d
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            ej.o r2 = p109ej.c.f57350a
            ej.o r2 = new ej.o     // Catch: java.io.UnsupportedEncodingException -> L24
            java.lang.String r3 = "UTF-8"
            byte[] r1 = r1.getBytes(r3)     // Catch: java.io.UnsupportedEncodingException -> L24
            r2.<init>(r1)     // Catch: java.io.UnsupportedEncodingException -> L24
            r1 = r2
            goto L3e
        L24:
            r5 = move-exception
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            java.lang.String r0 = "UTF-8 not supported?"
            r6.<init>(r0, r5)
            throw r6
        L2d:
            r1 = r0
            byte[] r1 = (byte[]) r1
            ej.o r2 = p109ej.c.f57350a
            int r2 = r1.length
            byte[] r3 = new byte[r2]
            r4 = 0
            java.lang.System.arraycopy(r1, r4, r3, r4, r2)
            ej.o r1 = new ej.o
            r1.<init>(r3)
        L3e:
            if (r1 == r0) goto L43
            r5.set(r6, r1)
        L43:
            return r1
    }
}
