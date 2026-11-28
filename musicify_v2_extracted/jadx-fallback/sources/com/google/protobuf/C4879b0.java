package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4879b0 implements com.google.protobuf.Z {
    @Override // com.google.protobuf.Z
    public final java.lang.Object a(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            com.google.protobuf.Y r1 = (com.google.protobuf.Y) r1
            com.google.protobuf.Y r2 = (com.google.protobuf.Y) r2
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L30
            boolean r0 = r1.f55844a
            if (r0 != 0) goto L24
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L1b
            com.google.protobuf.Y r0 = new com.google.protobuf.Y
            r0.<init>()
        L19:
            r1 = r0
            goto L24
        L1b:
            com.google.protobuf.Y r0 = new com.google.protobuf.Y
            r0.<init>(r1)
            r1 = 1
            r0.f55844a = r1
            goto L19
        L24:
            r1.f()
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L30
            r1.putAll(r2)
        L30:
            return r1
    }

    @Override // com.google.protobuf.Z
    public final void b(java.lang.Object r1) {
            r0 = this;
            com.google.protobuf.W r1 = (com.google.protobuf.W) r1
            r1.getClass()
            return
    }

    @Override // com.google.protobuf.Z
    public final java.util.Map<?, ?> c(java.lang.Object r1) {
            r0 = this;
            com.google.protobuf.Y r1 = (com.google.protobuf.Y) r1
            return r1
    }

    @Override // com.google.protobuf.Z
    public final java.util.Map<?, ?> d(java.lang.Object r1) {
            r0 = this;
            com.google.protobuf.Y r1 = (com.google.protobuf.Y) r1
            return r1
    }

    @Override // com.google.protobuf.Z
    public final java.lang.Object e(java.lang.Object r2) {
            r1 = this;
            r1 = r2
            com.google.protobuf.Y r1 = (com.google.protobuf.Y) r1
            r0 = 0
            r1.f55844a = r0
            return r2
    }

    @Override // com.google.protobuf.Z
    public final void f(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            com.google.protobuf.Y r1 = (com.google.protobuf.Y) r1
            com.google.protobuf.W r3 = (com.google.protobuf.W) r3
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto Lb
            goto L19
        Lb:
            java.util.Set r0 = r1.entrySet()
            java.util.Iterator r0 = r0.iterator()
            boolean r1 = r0.hasNext()
            if (r1 != 0) goto L1a
        L19:
            return
        L1a:
            java.lang.Object r0 = r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            r0.getKey()
            r0.getValue()
            r3.getClass()
            java.util.logging.Logger r0 = com.google.protobuf.AbstractC4896k.f55893b
            r0 = 0
            throw r0
    }

    @Override // com.google.protobuf.Z
    public final boolean g(java.lang.Object r1) {
            r0 = this;
            com.google.protobuf.Y r1 = (com.google.protobuf.Y) r1
            boolean r0 = r1.f55844a
            r0 = r0 ^ 1
            return r0
    }

    @Override // com.google.protobuf.Z
    public final java.lang.Object h(java.lang.Object r1) {
            r0 = this;
            com.google.protobuf.Y<?, ?> r0 = com.google.protobuf.Y.f55843b
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Le
            com.google.protobuf.Y r0 = new com.google.protobuf.Y
            r0.<init>()
            return r0
        Le:
            com.google.protobuf.Y r1 = new com.google.protobuf.Y
            r1.<init>(r0)
            r0 = 1
            r1.f55844a = r0
            return r1
    }
}
