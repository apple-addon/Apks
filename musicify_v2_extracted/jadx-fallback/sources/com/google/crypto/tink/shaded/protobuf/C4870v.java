package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4870v implements com.google.crypto.tink.shaded.protobuf.O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.crypto.tink.shaded.protobuf.C4870v f55532a = null;

    static {
            com.google.crypto.tink.shaded.protobuf.v r0 = new com.google.crypto.tink.shaded.protobuf.v
            r0.<init>()
            com.google.crypto.tink.shaded.protobuf.C4870v.f55532a = r0
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.O
    public final com.google.crypto.tink.shaded.protobuf.N a(java.lang.Class<?> r3) {
            r2 = this;
            java.lang.Class<com.google.crypto.tink.shaded.protobuf.w> r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.class
            boolean r0 = r2.isAssignableFrom(r3)
            if (r0 == 0) goto L2a
            java.lang.Class r2 = r3.asSubclass(r2)     // Catch: java.lang.Exception -> L19
            com.google.crypto.tink.shaded.protobuf.w r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.j(r2)     // Catch: java.lang.Exception -> L19
            com.google.crypto.tink.shaded.protobuf.w$f r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.BUILD_MESSAGE_INFO     // Catch: java.lang.Exception -> L19
            java.lang.Object r2 = r2.i(r0)     // Catch: java.lang.Exception -> L19
            com.google.crypto.tink.shaded.protobuf.N r2 = (com.google.crypto.tink.shaded.protobuf.N) r2     // Catch: java.lang.Exception -> L19
            return r2
        L19:
            r2 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r3 = r3.getName()
            java.lang.String r1 = "Unable to get message info for "
            java.lang.String r3 = r1.concat(r3)
            r0.<init>(r3, r2)
            throw r0
        L2a:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.getName()
            java.lang.String r0 = "Unsupported message type: "
            java.lang.String r3 = r0.concat(r3)
            r2.<init>(r3)
            throw r2
    }

    @Override // com.google.crypto.tink.shaded.protobuf.O
    public final boolean b(java.lang.Class<?> r1) {
            r0 = this;
            java.lang.Class<com.google.crypto.tink.shaded.protobuf.w> r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.class
            boolean r0 = r0.isAssignableFrom(r1)
            return r0
    }
}
