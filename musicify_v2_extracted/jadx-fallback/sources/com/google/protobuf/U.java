package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.protobuf.U.a f55823b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.protobuf.U.b f55824a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements com.google.protobuf.InterfaceC4887f0 {
        @Override // com.google.protobuf.InterfaceC4887f0
        public final com.google.protobuf.InterfaceC4885e0 a(java.lang.Class<?> r1) {
                r0 = this;
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "This should never be called."
                r0.<init>(r1)
                throw r0
        }

        @Override // com.google.protobuf.InterfaceC4887f0
        public final boolean b(java.lang.Class<?> r1) {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements com.google.protobuf.InterfaceC4887f0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.google.protobuf.InterfaceC4887f0[] f55825a;

        @Override // com.google.protobuf.InterfaceC4887f0
        public final com.google.protobuf.InterfaceC4885e0 a(java.lang.Class<?> r5) {
                r4 = this;
                com.google.protobuf.f0[] r4 = r4.f55825a
                int r0 = r4.length
                r1 = 0
            L4:
                if (r1 >= r0) goto L16
                r2 = r4[r1]
                boolean r3 = r2.b(r5)
                if (r3 == 0) goto L13
                com.google.protobuf.e0 r4 = r2.a(r5)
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

        @Override // com.google.protobuf.InterfaceC4887f0
        public final boolean b(java.lang.Class<?> r5) {
                r4 = this;
                com.google.protobuf.f0[] r4 = r4.f55825a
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
            com.google.protobuf.U$a r0 = new com.google.protobuf.U$a
            r0.<init>()
            com.google.protobuf.U.f55823b = r0
            return
    }

    public U() {
            r5 = this;
            r0 = 0
            com.google.protobuf.U$b r1 = new com.google.protobuf.U$b
            java.lang.Class<com.google.protobuf.o> r2 = com.google.protobuf.C4904o.class
            java.util.HashSet r3 = com.google.protobuf.C4904o.f55933a     // Catch: java.lang.Exception -> L19
            java.lang.String r3 = "getInstance"
            java.lang.Class[] r4 = new java.lang.Class[r0]     // Catch: java.lang.Exception -> L19
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r3, r4)     // Catch: java.lang.Exception -> L19
            java.lang.Object[] r3 = new java.lang.Object[r0]     // Catch: java.lang.Exception -> L19
            r4 = 0
            java.lang.Object r2 = r2.invoke(r4, r3)     // Catch: java.lang.Exception -> L19
            com.google.protobuf.f0 r2 = (com.google.protobuf.InterfaceC4887f0) r2     // Catch: java.lang.Exception -> L19
            goto L1b
        L19:
            com.google.protobuf.U$a r2 = com.google.protobuf.U.f55823b
        L1b:
            r3 = 2
            com.google.protobuf.f0[] r3 = new com.google.protobuf.InterfaceC4887f0[r3]
            com.google.protobuf.G r4 = com.google.protobuf.G.f55685a
            r3[r0] = r4
            r0 = 1
            r3[r0] = r2
            r1.<init>()
            r1.f55825a = r3
            r5.<init>()
            java.nio.charset.Charset r0 = com.google.protobuf.K.f55772a
            r5.f55824a = r1
            return
    }
}
