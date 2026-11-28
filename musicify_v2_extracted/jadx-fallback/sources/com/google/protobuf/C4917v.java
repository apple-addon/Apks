package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4917v extends com.google.protobuf.C4919x {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.google.protobuf.C4917v f56468h = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.Map<java.lang.String, com.google.protobuf.C4917v.b> f56469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.Map<java.lang.String, com.google.protobuf.C4917v.b> f56470e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.Map<com.google.protobuf.C4917v.a, com.google.protobuf.C4917v.b> f56471f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.Map<com.google.protobuf.C4917v.a, com.google.protobuf.C4917v.b> f56472g;

    /* JADX INFO: renamed from: com.google.protobuf.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.protobuf.C4908q.b f56473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f56474b;

        public a(com.google.protobuf.C4908q.b r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f56473a = r1
                r0.f56474b = r2
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                boolean r0 = r4 instanceof com.google.protobuf.C4917v.a
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                com.google.protobuf.v$a r4 = (com.google.protobuf.C4917v.a) r4
                com.google.protobuf.q$b r0 = r4.f56473a
                com.google.protobuf.q$b r2 = r3.f56473a
                if (r2 != r0) goto L16
                int r3 = r3.f56474b
                int r4 = r4.f56474b
                if (r3 != r4) goto L16
                r3 = 1
                return r3
            L16:
                return r1
        }

        public final int hashCode() {
                r2 = this;
                com.google.protobuf.q$b r0 = r2.f56473a
                int r0 = r0.hashCode()
                r1 = 65535(0xffff, float:9.1834E-41)
                int r0 = r0 * r1
                int r2 = r2.f56474b
                int r0 = r0 + r2
                return r0
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    static {
            com.google.protobuf.v r0 = new com.google.protobuf.v
            r1 = 0
            r0.<init>(r1)
            com.google.protobuf.C4917v.f56468h = r0
            return
    }

    public C4917v() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f56471f = r0
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            return
    }

    public C4917v(int r1) {
            r0 = this;
            com.google.protobuf.x r1 = com.google.protobuf.C4919x.f56480c
            r0.<init>(r1)
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            r0.f56469d = r1
            r0.f56470e = r1
            r0.f56471f = r1
            r0.f56472g = r1
            return
    }

    public final com.google.protobuf.C4917v.b b(com.google.protobuf.C4908q.b r2, int r3) {
            r1 = this;
            com.google.protobuf.v$a r0 = new com.google.protobuf.v$a
            r0.<init>(r2, r3)
            java.util.Map<com.google.protobuf.v$a, com.google.protobuf.v$b> r1 = r1.f56471f
            java.lang.Object r1 = r1.get(r0)
            com.google.protobuf.v$b r1 = (com.google.protobuf.C4917v.b) r1
            return r1
    }
}
