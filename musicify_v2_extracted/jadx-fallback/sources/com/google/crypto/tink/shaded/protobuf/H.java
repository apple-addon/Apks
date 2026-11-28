package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.crypto.tink.shaded.protobuf.H.a f55386b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.crypto.tink.shaded.protobuf.H.b f55387a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements com.google.crypto.tink.shaded.protobuf.O {
        @Override // com.google.crypto.tink.shaded.protobuf.O
        public final com.google.crypto.tink.shaded.protobuf.N a(java.lang.Class<?> r1) {
                r0 = this;
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "This should never be called."
                r0.<init>(r1)
                throw r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.O
        public final boolean b(java.lang.Class<?> r1) {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements com.google.crypto.tink.shaded.protobuf.O {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.google.crypto.tink.shaded.protobuf.O[] f55388a;

        @Override // com.google.crypto.tink.shaded.protobuf.O
        public final com.google.crypto.tink.shaded.protobuf.N a(java.lang.Class<?> r5) {
                r4 = this;
                com.google.crypto.tink.shaded.protobuf.O[] r4 = r4.f55388a
                int r0 = r4.length
                r1 = 0
            L4:
                if (r1 >= r0) goto L16
                r2 = r4[r1]
                boolean r3 = r2.b(r5)
                if (r3 == 0) goto L13
                com.google.crypto.tink.shaded.protobuf.N r4 = r2.a(r5)
                return r4
            L13:
                int r1 = r1 + 1
                goto L4
            L16:
                java.lang.UnsupportedOperationException r4 = new java.lang.UnsupportedOperationException
                java.lang.String r5 = r5.getName()
                java.lang.String r0 = "No factory is available for message type: "
                java.lang.String r5 = r0.concat(r5)
                r4.<init>(r5)
                throw r4
        }

        @Override // com.google.crypto.tink.shaded.protobuf.O
        public final boolean b(java.lang.Class<?> r5) {
                r4 = this;
                com.google.crypto.tink.shaded.protobuf.O[] r4 = r4.f55388a
                int r0 = r4.length
                r1 = 0
                r2 = r1
            L5:
                if (r2 >= r0) goto L14
                r3 = r4[r2]
                boolean r3 = r3.b(r5)
                if (r3 == 0) goto L11
                r4 = 1
                return r4
            L11:
                int r2 = r2 + 1
                goto L5
            L14:
                return r1
        }
    }

    static {
            com.google.crypto.tink.shaded.protobuf.H$a r0 = new com.google.crypto.tink.shaded.protobuf.H$a
            r0.<init>()
            com.google.crypto.tink.shaded.protobuf.H.f55386b = r0
            return
    }

    public H() {
            r5 = this;
            r0 = 0
            com.google.crypto.tink.shaded.protobuf.H$b r1 = new com.google.crypto.tink.shaded.protobuf.H$b
            java.lang.String r2 = "com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch: java.lang.Exception -> L1b
            java.lang.String r3 = "getInstance"
            java.lang.Class[] r4 = new java.lang.Class[r0]     // Catch: java.lang.Exception -> L1b
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r3, r4)     // Catch: java.lang.Exception -> L1b
            java.lang.Object[] r3 = new java.lang.Object[r0]     // Catch: java.lang.Exception -> L1b
            r4 = 0
            java.lang.Object r2 = r2.invoke(r4, r3)     // Catch: java.lang.Exception -> L1b
            com.google.crypto.tink.shaded.protobuf.O r2 = (com.google.crypto.tink.shaded.protobuf.O) r2     // Catch: java.lang.Exception -> L1b
            goto L1d
        L1b:
            com.google.crypto.tink.shaded.protobuf.H$a r2 = com.google.crypto.tink.shaded.protobuf.H.f55386b
        L1d:
            r3 = 2
            com.google.crypto.tink.shaded.protobuf.O[] r3 = new com.google.crypto.tink.shaded.protobuf.O[r3]
            com.google.crypto.tink.shaded.protobuf.v r4 = com.google.crypto.tink.shaded.protobuf.C4870v.f55532a
            r3[r0] = r4
            r0 = 1
            r3[r0] = r2
            r1.<init>()
            r1.f55388a = r3
            r5.<init>()
            java.nio.charset.Charset r0 = com.google.crypto.tink.shaded.protobuf.C4873y.f55538a
            r5.f55387a = r1
            return
    }
}
