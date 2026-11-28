package com.apple.android.music.common;

/* JADX INFO: renamed from: com.apple.android.music.common.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p044bk.h
public final class C3569y {
    public static final com.apple.android.music.common.C3569y.b Companion = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p044bk.c<java.lang.Object>[] f42695c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.common.EnumC3570z f42696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f42697b;

    /* JADX INFO: renamed from: com.apple.android.music.common.y$a */
    /* JADX INFO: compiled from: MusicApp */
    @p020ai.InterfaceC2824d
    public /* synthetic */ class a implements fk.C<com.apple.android.music.common.C3569y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.common.C3569y.a f42698a = null;
        private static final p088dk.e descriptor = null;

        static {
                com.apple.android.music.common.y$a r0 = new com.apple.android.music.common.y$a
                r0.<init>()
                com.apple.android.music.common.C3569y.a.f42698a = r0
                fk.b0 r1 = new fk.b0
                java.lang.String r2 = "com.apple.android.music.common.BottomNavigationTab"
                r3 = 2
                r1.<init>(r2, r0, r3)
                java.lang.String r0 = "tabId"
                r2 = 0
                r1.j(r0, r2)
                java.lang.String r0 = "url"
                r1.j(r0, r2)
                com.apple.android.music.common.C3569y.a.descriptor = r1
                return
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
                r3 = this;
                r3 = 0
                bk.c<java.lang.Object>[] r0 = com.apple.android.music.common.C3569y.f42695c
                r0 = r0[r3]
                bk.c r0 = p066ck.a.b(r0)
                fk.o0 r1 = fk.o0.f58340a
                bk.c r1 = p066ck.a.b(r1)
                r2 = 2
                bk.c[] r2 = new p044bk.c[r2]
                r2[r3] = r0
                r3 = 1
                r2[r3] = r1
                return r2
        }

        @Override // p044bk.b
        public final java.lang.Object deserialize(ek.c r10) {
                r9 = this;
                java.lang.String r9 = "decoder"
                kotlin.jvm.internal.l.g(r10, r9)
                dk.e r9 = com.apple.android.music.common.C3569y.a.descriptor
                ek.a r10 = r10.e(r9)
                bk.c<java.lang.Object>[] r0 = com.apple.android.music.common.C3569y.f42695c
                r1 = 1
                r2 = 0
                r3 = 0
                r5 = r1
                r6 = r2
                r4 = r3
            L13:
                if (r5 == 0) goto L3e
                int r7 = r10.v0(r9)
                r8 = -1
                if (r7 == r8) goto L3c
                if (r7 == 0) goto L31
                if (r7 != r1) goto L2b
                fk.o0 r7 = fk.o0.f58340a
                java.lang.Object r4 = r10.z0(r9, r1, r7, r4)
                java.lang.String r4 = (java.lang.String) r4
                r6 = r6 | 2
                goto L13
            L2b:
                bk.k r9 = new bk.k
                r9.<init>(r7)
                throw r9
            L31:
                r7 = r0[r2]
                java.lang.Object r3 = r10.z0(r9, r2, r7, r3)
                com.apple.android.music.common.z r3 = (com.apple.android.music.common.EnumC3570z) r3
                r6 = r6 | 1
                goto L13
            L3c:
                r5 = r2
                goto L13
            L3e:
                r10.c(r9)
                com.apple.android.music.common.y r9 = new com.apple.android.music.common.y
                r9.<init>(r6, r3, r4)
                return r9
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
                r0 = this;
                dk.e r0 = com.apple.android.music.common.C3569y.a.descriptor
                return r0
        }

        @Override // p044bk.j
        public final void serialize(ek.d r4, java.lang.Object r5) {
                r3 = this;
                com.apple.android.music.common.y r5 = (com.apple.android.music.common.C3569y) r5
                java.lang.String r3 = "encoder"
                kotlin.jvm.internal.l.g(r4, r3)
                java.lang.String r3 = "value"
                kotlin.jvm.internal.l.g(r5, r3)
                dk.e r3 = com.apple.android.music.common.C3569y.a.descriptor
                ek.b r4 = r4.mo562e(r3)
                bk.c<java.lang.Object>[] r0 = com.apple.android.music.common.C3569y.f42695c
                r1 = 0
                r0 = r0[r1]
                com.apple.android.music.common.z r2 = r5.f42696a
                r4.Z(r3, r1, r0, r2)
                fk.o0 r0 = fk.o0.f58340a
                java.lang.String r5 = r5.f42697b
                r1 = 1
                r4.Z(r3, r1, r0, r5)
                r4.c(r3)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.y$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public b() {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.common.C3569y> serializer() {
                r0 = this;
                com.apple.android.music.common.y$a r0 = com.apple.android.music.common.C3569y.a.f42698a
                return r0
        }
    }

    static {
            com.apple.android.music.common.y$b r0 = new com.apple.android.music.common.y$b
            r0.<init>()
            com.apple.android.music.common.C3569y.Companion = r0
            java.lang.String r0 = "com.apple.android.music.common.BottomTab"
            com.apple.android.music.common.z[] r1 = com.apple.android.music.common.EnumC3570z.values()
            fk.y r0 = L0.a.k(r0, r1)
            r1 = 2
            bk.c[] r1 = new p044bk.c[r1]
            r2 = 0
            r1[r2] = r0
            r0 = 0
            r2 = 1
            r1[r2] = r0
            com.apple.android.music.common.C3569y.f42695c = r1
            return
    }

    public /* synthetic */ C3569y(int r3, com.apple.android.music.common.EnumC3570z r4, java.lang.String r5) {
            r2 = this;
            r0 = r3 & 3
            r1 = 3
            if (r1 != r0) goto Ld
            r2.<init>()
            r2.f42696a = r4
            r2.f42697b = r5
            return
        Ld:
            com.apple.android.music.common.y$a r2 = com.apple.android.music.common.C3569y.a.f42698a
            dk.e r2 = r2.getDescriptor()
            Ji.e.h(r3, r1, r2)
            r2 = 0
            throw r2
    }

    public C3569y(com.apple.android.music.common.EnumC3570z r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f42696a = r1
            r0.f42697b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.common.C3569y
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.common.y r5 = (com.apple.android.music.common.C3569y) r5
            com.apple.android.music.common.z r1 = r5.f42696a
            com.apple.android.music.common.z r3 = r4.f42696a
            if (r3 == r1) goto L13
            return r2
        L13:
            java.lang.String r4 = r4.f42697b
            java.lang.String r5 = r5.f42697b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L1e
            return r2
        L1e:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            r0 = 0
            com.apple.android.music.common.z r1 = r2.f42696a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            java.lang.String r2 = r2.f42697b
            if (r2 != 0) goto L12
            goto L16
        L12:
            int r0 = r2.hashCode()
        L16:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BottomNavigationTab(tabId="
            r0.<init>(r1)
            com.apple.android.music.common.z r1 = r2.f42696a
            r0.append(r1)
            java.lang.String r1 = ", url="
            r0.append(r1)
            java.lang.String r2 = r2.f42697b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
