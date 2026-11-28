package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements com.google.protobuf.InterfaceC4887f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.protobuf.G f55685a = null;

    static {
            com.google.protobuf.G r0 = new com.google.protobuf.G
            r0.<init>()
            com.google.protobuf.G.f55685a = r0
            return
    }

    @Override // com.google.protobuf.InterfaceC4887f0
    public final com.google.protobuf.InterfaceC4885e0 a(java.lang.Class<?> r3) {
            r2 = this;
            java.lang.Class<com.google.protobuf.H> r2 = com.google.protobuf.H.class
            boolean r0 = r2.isAssignableFrom(r3)
            if (r0 == 0) goto L28
            java.lang.Class r2 = r3.asSubclass(r2)     // Catch: java.lang.Exception -> L17
            com.google.protobuf.H r2 = com.google.protobuf.H.b(r2)     // Catch: java.lang.Exception -> L17
            java.lang.Object r2 = r2.a()     // Catch: java.lang.Exception -> L17
            com.google.protobuf.e0 r2 = (com.google.protobuf.InterfaceC4885e0) r2     // Catch: java.lang.Exception -> L17
            return r2
        L17:
            r2 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r3 = r3.getName()
            java.lang.String r1 = "Unable to get message info for "
            java.lang.String r3 = r1.concat(r3)
            r0.<init>(r3, r2)
            throw r0
        L28:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.getName()
            java.lang.String r0 = "Unsupported message type: "
            java.lang.String r3 = r0.concat(r3)
            r2.<init>(r3)
            throw r2
    }

    @Override // com.google.protobuf.InterfaceC4887f0
    public final boolean b(java.lang.Class<?> r1) {
            r0 = this;
            java.lang.Class<com.google.protobuf.H> r0 = com.google.protobuf.H.class
            boolean r0 = r0.isAssignableFrom(r1)
            return r0
    }
}
