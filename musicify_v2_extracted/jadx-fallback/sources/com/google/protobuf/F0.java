package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F0 implements com.google.protobuf.InterfaceC4885e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.protobuf.EnumC4916u0 f55674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f55675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f55676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.protobuf.C[] f55677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.protobuf.InterfaceC4889g0 f55678e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f55679a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.google.protobuf.EnumC4916u0 f55680b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f55681c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f55682d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int[] f55683e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public com.google.protobuf.InterfaceC4883d0 f55684f;

        public a(int r2) {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.f55683e = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>(r2)
                r1.f55679a = r0
                return
        }

        public final com.google.protobuf.F0 a() {
                r7 = this;
                boolean r0 = r7.f55681c
                if (r0 != 0) goto L30
                com.google.protobuf.u0 r0 = r7.f55680b
                if (r0 == 0) goto L28
                r0 = 1
                r7.f55681c = r0
                java.util.ArrayList r0 = r7.f55679a
                java.util.Collections.sort(r0)
                com.google.protobuf.F0 r1 = new com.google.protobuf.F0
                com.google.protobuf.u0 r2 = r7.f55680b
                boolean r3 = r7.f55682d
                int[] r4 = r7.f55683e
                r5 = 0
                com.google.protobuf.C[] r5 = new com.google.protobuf.C[r5]
                java.lang.Object[] r0 = r0.toArray(r5)
                r5 = r0
                com.google.protobuf.C[] r5 = (com.google.protobuf.C[]) r5
                com.google.protobuf.d0 r6 = r7.f55684f
                r1.<init>(r2, r3, r4, r5, r6)
                return r1
            L28:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "Must specify a proto syntax"
                r7.<init>(r0)
                throw r7
            L30:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "Builder can only build once"
                r7.<init>(r0)
                throw r7
        }

        public final void b(com.google.protobuf.C r2) {
                r1 = this;
                boolean r0 = r1.f55681c
                if (r0 != 0) goto La
                java.util.ArrayList r1 = r1.f55679a
                r1.add(r2)
                return
            La:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "Builder can only build once"
                r1.<init>(r2)
                throw r1
        }
    }

    public F0(com.google.protobuf.EnumC4916u0 r1, boolean r2, int[] r3, com.google.protobuf.C[] r4, com.google.protobuf.InterfaceC4883d0 r5) {
            r0 = this;
            r0.<init>()
            r0.f55674a = r1
            r0.f55675b = r2
            r0.f55676c = r3
            r0.f55677d = r4
            java.lang.String r1 = "defaultInstance"
            com.google.protobuf.K.a(r5, r1)
            r0.f55678e = r5
            return
    }

    @Override // com.google.protobuf.InterfaceC4885e0
    public final boolean a() {
            r0 = this;
            boolean r0 = r0.f55675b
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4885e0
    public final com.google.protobuf.InterfaceC4889g0 b() {
            r0 = this;
            com.google.protobuf.g0 r0 = r0.f55678e
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4885e0
    public final com.google.protobuf.EnumC4916u0 c() {
            r0 = this;
            com.google.protobuf.u0 r0 = r0.f55674a
            return r0
    }
}
