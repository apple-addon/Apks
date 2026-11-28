package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L implements com.google.crypto.tink.shaded.protobuf.K {
    @Override // com.google.crypto.tink.shaded.protobuf.K
    public final com.google.crypto.tink.shaded.protobuf.J a(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.J r1 = (com.google.crypto.tink.shaded.protobuf.J) r1
            com.google.crypto.tink.shaded.protobuf.J r2 = (com.google.crypto.tink.shaded.protobuf.J) r2
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L30
            boolean r0 = r1.f55390a
            if (r0 != 0) goto L24
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L1b
            com.google.crypto.tink.shaded.protobuf.J r0 = new com.google.crypto.tink.shaded.protobuf.J
            r0.<init>()
        L19:
            r1 = r0
            goto L24
        L1b:
            com.google.crypto.tink.shaded.protobuf.J r0 = new com.google.crypto.tink.shaded.protobuf.J
            r0.<init>(r1)
            r1 = 1
            r0.f55390a = r1
            goto L19
        L24:
            r1.b()
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L30
            r1.putAll(r2)
        L30:
            return r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.K
    public final void b(java.lang.Object r1) {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.I r1 = (com.google.crypto.tink.shaded.protobuf.I) r1
            r1.getClass()
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.K
    public final com.google.crypto.tink.shaded.protobuf.J c(java.lang.Object r1) {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.J r1 = (com.google.crypto.tink.shaded.protobuf.J) r1
            return r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.K
    public final com.google.crypto.tink.shaded.protobuf.J d(java.lang.Object r1) {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.J r1 = (com.google.crypto.tink.shaded.protobuf.J) r1
            return r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.K
    public final java.lang.Object e(java.lang.Object r2) {
            r1 = this;
            r1 = r2
            com.google.crypto.tink.shaded.protobuf.J r1 = (com.google.crypto.tink.shaded.protobuf.J) r1
            r0 = 0
            r1.f55390a = r0
            return r2
    }

    @Override // com.google.crypto.tink.shaded.protobuf.K
    public final int f(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.J r1 = (com.google.crypto.tink.shaded.protobuf.J) r1
            com.google.crypto.tink.shaded.protobuf.I r3 = (com.google.crypto.tink.shaded.protobuf.I) r3
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto Lb
            goto L19
        Lb:
            java.util.Set r0 = r1.entrySet()
            java.util.Iterator r0 = r0.iterator()
            boolean r1 = r0.hasNext()
            if (r1 != 0) goto L1b
        L19:
            r0 = 0
            return r0
        L1b:
            java.lang.Object r0 = r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            r0.getKey()
            r0.getValue()
            r3.getClass()
            com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r2)
            r0 = 0
            throw r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.K
    public final boolean g(java.lang.Object r1) {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.J r1 = (com.google.crypto.tink.shaded.protobuf.J) r1
            boolean r0 = r1.f55390a
            r0 = r0 ^ 1
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.K
    public final com.google.crypto.tink.shaded.protobuf.J h() {
            r1 = this;
            com.google.crypto.tink.shaded.protobuf.J r1 = com.google.crypto.tink.shaded.protobuf.J.f55389b
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto Le
            com.google.crypto.tink.shaded.protobuf.J r1 = new com.google.crypto.tink.shaded.protobuf.J
            r1.<init>()
            return r1
        Le:
            com.google.crypto.tink.shaded.protobuf.J r0 = new com.google.crypto.tink.shaded.protobuf.J
            r0.<init>(r1)
            r1 = 1
            r0.f55390a = r1
            return r0
    }
}
