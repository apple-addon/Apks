package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class P0 extends com.google.protobuf.L0<com.google.protobuf.M0, com.google.protobuf.M0.a> {
    @Override // com.google.protobuf.L0
    public final void a(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            com.google.protobuf.M0$a r5 = (com.google.protobuf.M0.a) r5
            int r2 = com.google.protobuf.M0.b.f55782f
            com.google.protobuf.M0$b$a r2 = new com.google.protobuf.M0$b$a
            r2.<init>()
            com.google.protobuf.M0$b r0 = r2.f55788a
            java.util.List<java.lang.Integer> r1 = r0.f55784b
            if (r1 != 0) goto L16
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f55784b = r1
        L16:
            com.google.protobuf.M0$b r0 = r2.f55788a
            java.util.List<java.lang.Integer> r0 = r0.f55784b
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r0.add(r4)
            com.google.protobuf.M0$b r2 = r2.c()
            r5.c(r3, r2)
            return
    }

    @Override // com.google.protobuf.L0
    public final void b(int r3, long r4, java.lang.Object r6) {
            r2 = this;
            com.google.protobuf.M0$a r6 = (com.google.protobuf.M0.a) r6
            int r2 = com.google.protobuf.M0.b.f55782f
            com.google.protobuf.M0$b$a r2 = new com.google.protobuf.M0$b$a
            r2.<init>()
            com.google.protobuf.M0$b r0 = r2.f55788a
            java.util.List<java.lang.Long> r1 = r0.f55785c
            if (r1 != 0) goto L16
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f55785c = r1
        L16:
            com.google.protobuf.M0$b r0 = r2.f55788a
            java.util.List<java.lang.Long> r0 = r0.f55785c
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r0.add(r4)
            com.google.protobuf.M0$b r2 = r2.c()
            r6.c(r3, r2)
            return
    }

    @Override // com.google.protobuf.L0
    public final void c(com.google.protobuf.M0.a r3, int r4, com.google.protobuf.M0 r5) {
            r2 = this;
            com.google.protobuf.M0$a r3 = (com.google.protobuf.M0.a) r3
            com.google.protobuf.M0 r5 = (com.google.protobuf.M0) r5
            int r2 = com.google.protobuf.M0.b.f55782f
            com.google.protobuf.M0$b$a r2 = new com.google.protobuf.M0$b$a
            r2.<init>()
            com.google.protobuf.M0$b r0 = r2.f55788a
            java.util.List<com.google.protobuf.M0> r1 = r0.f55787e
            if (r1 != 0) goto L18
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f55787e = r1
        L18:
            com.google.protobuf.M0$b r0 = r2.f55788a
            java.util.List<com.google.protobuf.M0> r0 = r0.f55787e
            r0.add(r5)
            com.google.protobuf.M0$b r2 = r2.c()
            r3.c(r4, r2)
            return
    }

    @Override // com.google.protobuf.L0
    public final void d(com.google.protobuf.M0.a r1, int r2, com.google.protobuf.AbstractC4890h r3) {
            r0 = this;
            com.google.protobuf.M0$a r1 = (com.google.protobuf.M0.a) r1
            int r0 = com.google.protobuf.M0.b.f55782f
            com.google.protobuf.M0$b$a r0 = new com.google.protobuf.M0$b$a
            r0.<init>()
            r0.a(r3)
            com.google.protobuf.M0$b r0 = r0.c()
            r1.c(r2, r0)
            return
    }

    @Override // com.google.protobuf.L0
    public final void e(int r1, long r2, java.lang.Object r4) {
            r0 = this;
            com.google.protobuf.M0$a r4 = (com.google.protobuf.M0.a) r4
            int r0 = com.google.protobuf.M0.b.f55782f
            com.google.protobuf.M0$b$a r0 = new com.google.protobuf.M0$b$a
            r0.<init>()
            r0.b(r2)
            com.google.protobuf.M0$b r0 = r0.c()
            r4.c(r1, r0)
            return
    }

    @Override // com.google.protobuf.L0
    public final com.google.protobuf.M0.a f(java.lang.Object r1) {
            r0 = this;
            com.google.protobuf.I r1 = (com.google.protobuf.I) r1
            com.google.protobuf.M0 r0 = r1.unknownFields
            r0.getClass()
            com.google.protobuf.M0$a r1 = new com.google.protobuf.M0$a
            r1.<init>()
            r1.g(r0)
            return r1
    }

    @Override // com.google.protobuf.L0
    public final com.google.protobuf.M0 g(java.lang.Object r1) {
            r0 = this;
            com.google.protobuf.I r1 = (com.google.protobuf.I) r1
            com.google.protobuf.M0 r0 = r1.unknownFields
            return r0
    }

    @Override // com.google.protobuf.L0
    public final int h(com.google.protobuf.M0 r1) {
            r0 = this;
            com.google.protobuf.M0 r1 = (com.google.protobuf.M0) r1
            int r0 = r1.getSerializedSize()
            return r0
    }

    @Override // com.google.protobuf.L0
    public final int i(com.google.protobuf.M0 r1) {
            r0 = this;
            com.google.protobuf.M0 r1 = (com.google.protobuf.M0) r1
            int r0 = r1.a()
            return r0
    }

    @Override // com.google.protobuf.L0
    public final void j(java.lang.Object r1) {
            r0 = this;
            return
    }

    @Override // com.google.protobuf.L0
    public final com.google.protobuf.M0 k(com.google.protobuf.M0 r1, com.google.protobuf.M0 r2) {
            r0 = this;
            com.google.protobuf.M0 r1 = (com.google.protobuf.M0) r1
            com.google.protobuf.M0 r2 = (com.google.protobuf.M0) r2
            r1.getClass()
            com.google.protobuf.M0$a r0 = new com.google.protobuf.M0$a
            r0.<init>()
            r0.g(r1)
            r0.g(r2)
            com.google.protobuf.M0 r0 = r0.a()
            return r0
    }

    @Override // com.google.protobuf.L0
    public final com.google.protobuf.M0.a m() {
            r0 = this;
            com.google.protobuf.M0 r0 = com.google.protobuf.M0.f55778b
            com.google.protobuf.M0$a r0 = new com.google.protobuf.M0$a
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.L0
    public final void n(java.lang.Object r1, com.google.protobuf.M0.a r2) {
            r0 = this;
            com.google.protobuf.M0$a r2 = (com.google.protobuf.M0.a) r2
            com.google.protobuf.I r1 = (com.google.protobuf.I) r1
            com.google.protobuf.M0 r0 = r2.a()
            r1.unknownFields = r0
            return
    }

    @Override // com.google.protobuf.L0
    public final void o(java.lang.Object r1, com.google.protobuf.M0 r2) {
            r0 = this;
            com.google.protobuf.M0 r2 = (com.google.protobuf.M0) r2
            com.google.protobuf.I r1 = (com.google.protobuf.I) r1
            r1.unknownFields = r2
            return
    }

    @Override // com.google.protobuf.L0
    public final boolean p(com.google.protobuf.y0 r1) {
            r0 = this;
            r1.N()
            r0 = 0
            return r0
    }

    @Override // com.google.protobuf.L0
    public final com.google.protobuf.M0 q(com.google.protobuf.M0.a r1) {
            r0 = this;
            com.google.protobuf.M0$a r1 = (com.google.protobuf.M0.a) r1
            com.google.protobuf.M0 r0 = r1.a()
            return r0
    }

    @Override // com.google.protobuf.L0
    public final void r(com.google.protobuf.M0 r2, com.google.protobuf.U0 r3) throws java.io.IOException {
            r1 = this;
            com.google.protobuf.M0 r2 = (com.google.protobuf.M0) r2
            r2.getClass()
            r1 = r3
            com.google.protobuf.l r1 = (com.google.protobuf.C4898l) r1
            r1.getClass()
            com.google.protobuf.U0$a r1 = com.google.protobuf.U0.a.ASCENDING
            com.google.protobuf.U0$a r0 = com.google.protobuf.U0.a.DESCENDING
            java.util.TreeMap<java.lang.Integer, com.google.protobuf.M0$b> r2 = r2.f55780a
            if (r1 != r0) goto L3f
            java.util.NavigableMap r1 = r2.descendingMap()
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L1f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L67
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r0 = r2.getValue()
            com.google.protobuf.M0$b r0 = (com.google.protobuf.M0.b) r0
            java.lang.Object r2 = r2.getKey()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            com.google.protobuf.M0.b.a(r0, r2, r3)
            goto L1f
        L3f:
            java.util.Set r1 = r2.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L47:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L67
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r0 = r2.getValue()
            com.google.protobuf.M0$b r0 = (com.google.protobuf.M0.b) r0
            java.lang.Object r2 = r2.getKey()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            com.google.protobuf.M0.b.a(r0, r2, r3)
            goto L47
        L67:
            return
    }

    @Override // com.google.protobuf.L0
    public final void s(com.google.protobuf.M0 r1, com.google.protobuf.U0 r2) throws java.io.IOException {
            r0 = this;
            com.google.protobuf.M0 r1 = (com.google.protobuf.M0) r1
            r1.c(r2)
            return
    }
}
