package com.android.billingclient.api;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.play_billing.D f37708a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.google.android.gms.internal.play_billing.D f37709a;

        public final com.android.billingclient.api.f a() {
                r1 = this;
                com.google.android.gms.internal.play_billing.D r0 = r1.f37709a
                if (r0 == 0) goto La
                com.android.billingclient.api.f r0 = new com.android.billingclient.api.f
                r0.<init>(r1)
                return r0
            La:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "Product list must be set to a non empty list."
                r1.<init>(r0)
                throw r1
        }

        public final void b(java.util.List r6) {
                r5 = this;
                boolean r0 = r6.isEmpty()
                if (r0 != 0) goto L43
                java.util.HashSet r0 = new java.util.HashSet
                r0.<init>()
                java.util.Iterator r1 = r6.iterator()
            Lf:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L2b
                java.lang.Object r2 = r1.next()
                com.android.billingclient.api.f$b r2 = (com.android.billingclient.api.f.b) r2
                java.lang.String r3 = r2.f37711b
                java.lang.String r4 = "play_pass_subs"
                boolean r3 = r4.equals(r3)
                if (r3 != 0) goto Lf
                java.lang.String r2 = r2.f37711b
                r0.add(r2)
                goto Lf
            L2b:
                int r0 = r0.size()
                r1 = 1
                if (r0 > r1) goto L3b
                java.util.List r6 = (java.util.List) r6
                com.google.android.gms.internal.play_billing.D r6 = com.google.android.gms.internal.play_billing.D.y(r6)
                r5.f37709a = r6
                return
            L3b:
                java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
                java.lang.String r6 = "All products should be of the same product type."
                r5.<init>(r6)
                throw r5
            L43:
                java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
                java.lang.String r6 = "Product list cannot be empty."
                r5.<init>(r6)
                throw r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f37710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f37711b;

        /* JADX INFO: compiled from: MusicApp */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public java.lang.String f37712a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public java.lang.String f37713b;

            public final com.android.billingclient.api.f.b a() {
                    r2 = this;
                    java.lang.String r0 = r2.f37713b
                    java.lang.String r1 = "first_party"
                    boolean r1 = r1.equals(r0)
                    if (r1 != 0) goto L26
                    java.lang.String r1 = r2.f37712a
                    if (r1 == 0) goto L1e
                    if (r0 == 0) goto L16
                    com.android.billingclient.api.f$b r0 = new com.android.billingclient.api.f$b
                    r0.<init>(r2)
                    return r0
                L16:
                    java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                    java.lang.String r0 = "Product type must be provided."
                    r2.<init>(r0)
                    throw r2
                L1e:
                    java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                    java.lang.String r0 = "Product id must be provided."
                    r2.<init>(r0)
                    throw r2
                L26:
                    java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                    java.lang.String r0 = "Serialized doc id must be provided for first party products."
                    r2.<init>(r0)
                    throw r2
            }
        }

        public /* synthetic */ b(com.android.billingclient.api.f.b.a r2) {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = r2.f37712a
                r1.f37710a = r0
                java.lang.String r2 = r2.f37713b
                r1.f37711b = r2
                return
        }
    }

    public /* synthetic */ f(com.android.billingclient.api.f.a r1) {
            r0 = this;
            r0.<init>()
            com.google.android.gms.internal.play_billing.D r1 = r1.f37709a
            r0.f37708a = r1
            return
    }
}
