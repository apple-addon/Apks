package p317p6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.airbnb.epoxy.AbstractC3229f f68110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.LinkedHashMap f68111b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Class<? extends com.airbnb.epoxy.AbstractC3245w<?>> f68112a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f68113b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f68114c;

        public a(int r1, int r2, java.lang.Class r3) {
                r0 = this;
                r0.<init>()
                r0.f68112a = r3
                r0.f68113b = r1
                r0.f68114c = r2
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L24
            L3:
                boolean r0 = r3 instanceof p6.d.a
                if (r0 != 0) goto L8
                goto L22
            L8:
                p6.d$a r3 = (p6.d.a) r3
                java.lang.Class<? extends com.airbnb.epoxy.w<?>> r0 = r3.f68112a
                java.lang.Class<? extends com.airbnb.epoxy.w<?>> r1 = r2.f68112a
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L15
                goto L22
            L15:
                int r0 = r2.f68113b
                int r1 = r3.f68113b
                if (r0 == r1) goto L1c
                goto L22
            L1c:
                int r2 = r2.f68114c
                int r3 = r3.f68114c
                if (r2 == r3) goto L24
            L22:
                r2 = 0
                return r2
            L24:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r3 = this;
                java.lang.Class<? extends com.airbnb.epoxy.w<?>> r0 = r3.f68112a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                int r2 = r3.f68113b
                int r0 = I.W.a(r2, r0, r1)
                int r3 = r3.f68114c
                int r3 = I.W.a(r3, r0, r1)
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "CacheKey(epoxyModelClass="
                r0.<init>(r1)
                java.lang.Class<? extends com.airbnb.epoxy.w<?>> r1 = r2.f68112a
                r0.append(r1)
                java.lang.String r1 = ", spanSize="
                r0.append(r1)
                int r1 = r2.f68113b
                r0.append(r1)
                java.lang.String r1 = ", viewType="
                r0.append(r1)
                int r2 = r2.f68114c
                java.lang.String r1 = ", signature=null)"
                java.lang.String r2 = G8.m.b(r2, r1, r0)
                return r2
        }
    }

    public d(com.airbnb.epoxy.AbstractC3229f r3) {
            r2 = this;
            java.lang.String r0 = "adapter"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "errorHandler"
            r1 = 0
            kotlin.jvm.internal.l.g(r1, r0)
            r2.<init>()
            r2.f68110a = r3
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            r2.f68111b = r3
            return
    }

    public final <T extends com.airbnb.epoxy.AbstractC3245w<?>> p6.d.a a(p317p6.a<T, ?, ?> r2, T r3, int r4) {
            r1 = this;
            com.airbnb.epoxy.f r1 = r1.f68110a
            int r2 = r1.f37485d
            r0 = 1
            if (r2 <= r0) goto Lf
            int r1 = r1.d()
            int r0 = r3.z(r2, r4, r1)
        Lf:
            p6.d$a r1 = new p6.d$a
            java.lang.Class r2 = r3.getClass()
            int r3 = r3.n()
            r1.<init>(r0, r3, r2)
            return r1
    }
}
