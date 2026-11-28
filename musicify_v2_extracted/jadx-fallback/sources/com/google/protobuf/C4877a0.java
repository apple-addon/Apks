package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4877a0 implements com.google.protobuf.Z {
    public C4877a0() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.protobuf.Z
    public final java.lang.Object a(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            com.google.protobuf.X r4 = (com.google.protobuf.X) r4
            com.google.protobuf.X r5 = (com.google.protobuf.X) r5
            boolean r3 = r4.f55829a
            if (r3 != 0) goto L19
            com.google.protobuf.X r3 = new com.google.protobuf.X
            com.google.protobuf.X$c r0 = com.google.protobuf.X.c.MAP
            java.util.Map r1 = r4.e()
            java.util.LinkedHashMap r1 = com.google.protobuf.Y.c(r1)
            com.google.protobuf.X$a r2 = r4.f55833e
            r3.<init>(r2, r0, r1)
        L19:
            com.google.protobuf.X$b r3 = r4.g()
            java.util.Map r5 = r5.e()
            java.util.LinkedHashMap r5 = com.google.protobuf.Y.c(r5)
            r3.putAll(r5)
            return r4
    }

    @Override // com.google.protobuf.Z
    public final void b(java.lang.Object r1) {
            r0 = this;
            com.google.protobuf.V r1 = (com.google.protobuf.V) r1
            r1.getClass()
            return
    }

    @Override // com.google.protobuf.Z
    public final java.util.Map<?, ?> c(java.lang.Object r1) {
            r0 = this;
            com.google.protobuf.X r1 = (com.google.protobuf.X) r1
            com.google.protobuf.X$b r0 = r1.g()
            return r0
    }

    @Override // com.google.protobuf.Z
    public final java.util.Map<?, ?> d(java.lang.Object r1) {
            r0 = this;
            com.google.protobuf.X r1 = (com.google.protobuf.X) r1
            java.util.Map r0 = r1.e()
            return r0
    }

    @Override // com.google.protobuf.Z
    public final java.lang.Object e(java.lang.Object r2) {
            r1 = this;
            r1 = r2
            com.google.protobuf.X r1 = (com.google.protobuf.X) r1
            r0 = 0
            r1.f55829a = r0
            return r2
    }

    @Override // com.google.protobuf.Z
    public final void f(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            if (r1 != 0) goto L3
            goto L20
        L3:
            com.google.protobuf.X r1 = (com.google.protobuf.X) r1
            java.util.Map r0 = r1.e()
            com.google.protobuf.V r3 = (com.google.protobuf.V) r3
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L12
            goto L20
        L12:
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
            boolean r1 = r0.hasNext()
            if (r1 != 0) goto L21
        L20:
            return
        L21:
            java.lang.Object r0 = r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.util.logging.Logger r1 = com.google.protobuf.AbstractC4896k.f55893b
            r3.getClass()
            r0.getKey()
            r0.getValue()
            r0 = 0
            throw r0
    }

    @Override // com.google.protobuf.Z
    public final boolean g(java.lang.Object r1) {
            r0 = this;
            com.google.protobuf.X r1 = (com.google.protobuf.X) r1
            boolean r0 = r1.f55829a
            r0 = r0 ^ 1
            return r0
    }

    @Override // com.google.protobuf.Z
    public final java.lang.Object h(java.lang.Object r4) {
            r3 = this;
            com.google.protobuf.V r4 = (com.google.protobuf.V) r4
            com.google.protobuf.X r3 = new com.google.protobuf.X
            com.google.protobuf.X$c r0 = com.google.protobuf.X.c.MAP
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            com.google.protobuf.X$a r2 = new com.google.protobuf.X$a
            r2.<init>(r4)
            r3.<init>(r2, r0, r1)
            return r3
    }
}
