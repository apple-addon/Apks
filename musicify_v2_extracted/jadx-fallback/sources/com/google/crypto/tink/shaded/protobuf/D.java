package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D extends com.google.crypto.tink.shaded.protobuf.AbstractC4852c<java.lang.String> implements com.google.crypto.tink.shaded.protobuf.E, java.util.RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f55380b;

    static {
            com.google.crypto.tink.shaded.protobuf.D r0 = new com.google.crypto.tink.shaded.protobuf.D
            r1 = 10
            r0.<init>(r1)
            r1 = 0
            r0.f55419a = r1
            return
    }

    public D(int r2) {
            r1 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r2)
            r1.<init>(r0)
            return
    }

    public D(java.util.ArrayList<java.lang.Object> r1) {
            r0 = this;
            r0.<init>()
            r0.f55380b = r1
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.E
    public final java.lang.Object C(int r1) {
            r0 = this;
            java.util.ArrayList r0 = r0.f55380b
            java.lang.Object r0 = r0.get(r1)
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.E
    public final void D0(com.google.crypto.tink.shaded.protobuf.AbstractC4857h r2) {
            r1 = this;
            r1.d()
            java.util.ArrayList r0 = r1.f55380b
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
            r1.d()
            java.util.ArrayList r0 = r1.f55380b
            r0.add(r2, r3)
            int r2 = r1.modCount
            int r2 = r2 + 1
            r1.modCount = r2
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractList, java.util.List
    public final boolean addAll(int r2, java.util.Collection<? extends java.lang.String> r3) {
            r1 = this;
            r1.d()
            boolean r0 = r3 instanceof com.google.crypto.tink.shaded.protobuf.E
            if (r0 == 0) goto Ld
            com.google.crypto.tink.shaded.protobuf.E r3 = (com.google.crypto.tink.shaded.protobuf.E) r3
            java.util.List r3 = r3.h()
        Ld:
            java.util.ArrayList r0 = r1.f55380b
            boolean r2 = r0.addAll(r2, r3)
            int r3 = r1.modCount
            int r3 = r3 + 1
            r1.modCount = r3
            return r2
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(java.util.Collection<? extends java.lang.String> r2) {
            r1 = this;
            java.util.ArrayList r0 = r1.f55380b
            int r0 = r0.size()
            boolean r1 = r1.addAll(r0, r2)
            return r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4852c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
            r1 = this;
            r1.d()
            java.util.ArrayList r0 = r1.f55380b
            r0.clear()
            int r0 = r1.modCount
            int r0 = r0 + 1
            r1.modCount = r0
            return
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object get(int r6) {
            r5 = this;
            java.util.ArrayList r5 = r5.f55380b
            java.lang.Object r0 = r5.get(r6)
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Ld
            java.lang.String r0 = (java.lang.String) r0
            return r0
        Ld:
            boolean r1 = r0 instanceof com.google.crypto.tink.shaded.protobuf.AbstractC4857h
            if (r1 == 0) goto L2f
            com.google.crypto.tink.shaded.protobuf.h r0 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.crypto.tink.shaded.protobuf.C4873y.f55538a
            int r2 = r0.size()
            if (r2 != 0) goto L21
            java.lang.String r1 = ""
            goto L25
        L21:
            java.lang.String r1 = r0.A(r1)
        L25:
            boolean r0 = r0.q()
            if (r0 == 0) goto L2e
            r5.set(r6, r1)
        L2e:
            return r1
        L2f:
            byte[] r0 = (byte[]) r0
            java.lang.String r1 = new java.lang.String
            java.nio.charset.Charset r2 = com.google.crypto.tink.shaded.protobuf.C4873y.f55538a
            r1.<init>(r0, r2)
            com.google.crypto.tink.shaded.protobuf.q0$b r2 = com.google.crypto.tink.shaded.protobuf.q0.f55518a
            int r2 = r0.length
            com.google.crypto.tink.shaded.protobuf.q0$b r3 = com.google.crypto.tink.shaded.protobuf.q0.f55518a
            r4 = 0
            boolean r0 = r3.c(r0, r4, r2)
            if (r0 == 0) goto L47
            r5.set(r6, r1)
        L47:
            return r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.E
    public final java.util.List<?> h() {
            r0 = this;
            java.util.ArrayList r0 = r0.f55380b
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C4873y.d
    public final com.google.crypto.tink.shaded.protobuf.C4873y.d k(int r2) {
            r1 = this;
            java.util.ArrayList r1 = r1.f55380b
            int r0 = r1.size()
            if (r2 < r0) goto L16
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r2)
            r0.addAll(r1)
            com.google.crypto.tink.shaded.protobuf.D r1 = new com.google.crypto.tink.shaded.protobuf.D
            r1.<init>(r0)
            return r1
        L16:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>()
            throw r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.E
    public final com.google.crypto.tink.shaded.protobuf.E o() {
            r1 = this;
            boolean r0 = r1.f55419a
            if (r0 == 0) goto La
            com.google.crypto.tink.shaded.protobuf.o0 r0 = new com.google.crypto.tink.shaded.protobuf.o0
            r0.<init>(r1)
            return r0
        La:
            return r1
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object remove(int r2) {
            r1 = this;
            r1.d()
            java.util.ArrayList r0 = r1.f55380b
            java.lang.Object r2 = r0.remove(r2)
            int r0 = r1.modCount
            int r0 = r0 + 1
            r1.modCount = r0
            boolean r1 = r2 instanceof java.lang.String
            if (r1 == 0) goto L16
            java.lang.String r2 = (java.lang.String) r2
            return r2
        L16:
            boolean r1 = r2 instanceof com.google.crypto.tink.shaded.protobuf.AbstractC4857h
            if (r1 == 0) goto L2f
            com.google.crypto.tink.shaded.protobuf.h r2 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r2
            r2.getClass()
            java.nio.charset.Charset r1 = com.google.crypto.tink.shaded.protobuf.C4873y.f55538a
            int r0 = r2.size()
            if (r0 != 0) goto L2a
            java.lang.String r1 = ""
            return r1
        L2a:
            java.lang.String r1 = r2.A(r1)
            return r1
        L2f:
            byte[] r2 = (byte[]) r2
            java.lang.String r1 = new java.lang.String
            java.nio.charset.Charset r0 = com.google.crypto.tink.shaded.protobuf.C4873y.f55538a
            r1.<init>(r2, r0)
            return r1
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object set(int r1, java.lang.Object r2) {
            r0 = this;
            java.lang.String r2 = (java.lang.String) r2
            r0.d()
            java.util.ArrayList r0 = r0.f55380b
            java.lang.Object r0 = r0.set(r1, r2)
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L12
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L12:
            boolean r1 = r0 instanceof com.google.crypto.tink.shaded.protobuf.AbstractC4857h
            if (r1 == 0) goto L2b
            com.google.crypto.tink.shaded.protobuf.h r0 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.crypto.tink.shaded.protobuf.C4873y.f55538a
            int r2 = r0.size()
            if (r2 != 0) goto L26
            java.lang.String r0 = ""
            return r0
        L26:
            java.lang.String r0 = r0.A(r1)
            return r0
        L2b:
            byte[] r0 = (byte[]) r0
            java.lang.String r1 = new java.lang.String
            java.nio.charset.Charset r2 = com.google.crypto.tink.shaded.protobuf.C4873y.f55538a
            r1.<init>(r0, r2)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            java.util.ArrayList r0 = r0.f55380b
            int r0 = r0.size()
            return r0
    }
}
