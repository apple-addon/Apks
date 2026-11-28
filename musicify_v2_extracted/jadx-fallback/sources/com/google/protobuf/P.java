package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P extends com.google.protobuf.AbstractC4882d<java.lang.String> implements com.google.protobuf.Q, java.util.RandomAccess {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.protobuf.P f55801c = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f55802b;

    static {
            com.google.protobuf.P r0 = new com.google.protobuf.P
            r0.<init>()
            r1 = 0
            r0.f55848a = r1
            com.google.protobuf.P.f55801c = r0
            return
    }

    public P() {
            r1 = this;
            r0 = 10
            r1.<init>(r0)
            return
    }

    public P(int r2) {
            r1 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r2)
            r1.<init>(r0)
            return
    }

    public P(com.google.protobuf.Q r3) {
            r2 = this;
            r2.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r3.size()
            r0.<init>(r1)
            r2.f55802b = r0
            r2.addAll(r3)
            return
    }

    public P(java.util.ArrayList<java.lang.Object> r1) {
            r0 = this;
            r0.<init>()
            r0.f55802b = r1
            return
    }

    @Override // com.google.protobuf.Q
    public final java.lang.Object C(int r1) {
            r0 = this;
            java.util.ArrayList r0 = r0.f55802b
            java.lang.Object r0 = r0.get(r1)
            return r0
    }

    @Override // com.google.protobuf.Q
    public final void G(com.google.protobuf.AbstractC4890h r2) {
            r1 = this;
            r1.d()
            java.util.ArrayList r0 = r1.f55802b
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
            java.util.ArrayList r0 = r1.f55802b
            r0.add(r2, r3)
            int r2 = r1.modCount
            int r2 = r2 + 1
            r1.modCount = r2
            return
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.List
    public final boolean addAll(int r2, java.util.Collection<? extends java.lang.String> r3) {
            r1 = this;
            r1.d()
            boolean r0 = r3 instanceof com.google.protobuf.Q
            if (r0 == 0) goto Ld
            com.google.protobuf.Q r3 = (com.google.protobuf.Q) r3
            java.util.List r3 = r3.h()
        Ld:
            java.util.ArrayList r0 = r1.f55802b
            boolean r2 = r0.addAll(r2, r3)
            int r3 = r1.modCount
            int r3 = r3 + 1
            r1.modCount = r3
            return r2
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(java.util.Collection<? extends java.lang.String> r2) {
            r1 = this;
            java.util.ArrayList r0 = r1.f55802b
            int r0 = r0.size()
            boolean r1 = r1.addAll(r0, r2)
            return r1
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
            r1 = this;
            r1.d()
            java.util.ArrayList r0 = r1.f55802b
            r0.clear()
            int r0 = r1.modCount
            int r0 = r0 + 1
            r1.modCount = r0
            return
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object get(int r6) {
            r5 = this;
            java.util.ArrayList r5 = r5.f55802b
            java.lang.Object r0 = r5.get(r6)
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Ld
            java.lang.String r0 = (java.lang.String) r0
            return r0
        Ld:
            boolean r1 = r0 instanceof com.google.protobuf.AbstractC4890h
            if (r1 == 0) goto L26
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L25
            r5.set(r6, r1)
        L25:
            return r1
        L26:
            byte[] r0 = (byte[]) r0
            java.lang.String r1 = new java.lang.String
            java.nio.charset.Charset r2 = com.google.protobuf.K.f55772a
            r1.<init>(r0, r2)
            com.google.protobuf.S0$b r2 = com.google.protobuf.S0.f55818a
            int r2 = r0.length
            com.google.protobuf.S0$b r3 = com.google.protobuf.S0.f55818a
            r4 = 0
            boolean r0 = r3.e(r0, r4, r2)
            if (r0 == 0) goto L3e
            r5.set(r6, r1)
        L3e:
            return r1
    }

    @Override // com.google.protobuf.Q
    public final java.util.List<?> h() {
            r0 = this;
            java.util.ArrayList r0 = r0.f55802b
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            return r0
    }

    @Override // com.google.protobuf.K.j
    public final com.google.protobuf.K.j k(int r2) {
            r1 = this;
            java.util.ArrayList r1 = r1.f55802b
            int r0 = r1.size()
            if (r2 < r0) goto L16
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r2)
            r0.addAll(r1)
            com.google.protobuf.P r1 = new com.google.protobuf.P
            r1.<init>(r0)
            return r1
        L16:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>()
            throw r1
    }

    @Override // com.google.protobuf.Q
    public final com.google.protobuf.Q o() {
            r1 = this;
            boolean r0 = r1.f55848a
            if (r0 == 0) goto La
            com.google.protobuf.Q0 r0 = new com.google.protobuf.Q0
            r0.<init>(r1)
            return r0
        La:
            return r1
    }

    @Override // com.google.protobuf.AbstractC4882d, java.util.AbstractList, java.util.List
    public final java.lang.Object remove(int r2) {
            r1 = this;
            r1.d()
            java.util.ArrayList r0 = r1.f55802b
            java.lang.Object r2 = r0.remove(r2)
            int r0 = r1.modCount
            int r0 = r0 + 1
            r1.modCount = r0
            boolean r1 = r2 instanceof java.lang.String
            if (r1 == 0) goto L16
            java.lang.String r2 = (java.lang.String) r2
            return r2
        L16:
            boolean r1 = r2 instanceof com.google.protobuf.AbstractC4890h
            if (r1 == 0) goto L26
            com.google.protobuf.h r2 = (com.google.protobuf.AbstractC4890h) r2
            r2.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r2.B(r1)
            return r1
        L26:
            byte[] r2 = (byte[]) r2
            java.lang.String r1 = new java.lang.String
            java.nio.charset.Charset r0 = com.google.protobuf.K.f55772a
            r1.<init>(r2, r0)
            return r1
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object set(int r1, java.lang.Object r2) {
            r0 = this;
            java.lang.String r2 = (java.lang.String) r2
            r0.d()
            java.util.ArrayList r0 = r0.f55802b
            java.lang.Object r0 = r0.set(r1, r2)
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L12
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L12:
            boolean r1 = r0 instanceof com.google.protobuf.AbstractC4890h
            if (r1 == 0) goto L22
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r0 = r0.B(r1)
            return r0
        L22:
            byte[] r0 = (byte[]) r0
            java.lang.String r1 = new java.lang.String
            java.nio.charset.Charset r2 = com.google.protobuf.K.f55772a
            r1.<init>(r0, r2)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            java.util.ArrayList r0 = r0.f55802b
            int r0 = r0.size()
            return r0
    }

    @Override // com.google.protobuf.Q
    public final com.google.protobuf.AbstractC4890h t(int r5) {
            r4 = this;
            java.util.ArrayList r4 = r4.f55802b
            java.lang.Object r0 = r4.get(r5)
            boolean r1 = r0 instanceof com.google.protobuf.AbstractC4890h
            if (r1 == 0) goto Le
            r1 = r0
            com.google.protobuf.h r1 = (com.google.protobuf.AbstractC4890h) r1
            goto L25
        Le:
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L1a
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            com.google.protobuf.h$h r1 = com.google.protobuf.AbstractC4890h.g(r1)
            goto L25
        L1a:
            r1 = r0
            byte[] r1 = (byte[]) r1
            com.google.protobuf.h$h r2 = com.google.protobuf.AbstractC4890h.f55854b
            int r2 = r1.length
            r3 = 0
            com.google.protobuf.h$h r1 = com.google.protobuf.AbstractC4890h.f(r1, r3, r2)
        L25:
            if (r1 == r0) goto L2a
            r4.set(r5, r1)
        L2a:
            return r1
    }
}
