package N4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<N4.y.c> f12964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12965b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static android.media.RouteListingPreference a(N4.y r6) {
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.List<N4.y$c> r1 = r6.f12964a
                java.util.Iterator r1 = r1.iterator()
            Lb:
                boolean r2 = r1.hasNext()
                r3 = 0
                if (r2 == 0) goto L3a
                java.lang.Object r2 = r1.next()
                N4.y$c r2 = (N4.y.c) r2
                android.media.RouteListingPreference$Item$Builder r4 = new android.media.RouteListingPreference$Item$Builder
                java.lang.String r5 = r2.f12968a
                r4.<init>(r5)
                r5 = 0
                android.media.RouteListingPreference$Item$Builder r4 = r4.setFlags(r5)
                android.media.RouteListingPreference$Item$Builder r4 = r4.setSubText(r5)
                android.media.RouteListingPreference$Item$Builder r3 = r4.setCustomSubtextMessage(r3)
                int r2 = r2.f12969b
                android.media.RouteListingPreference$Item$Builder r2 = r3.setSelectionBehavior(r2)
                android.media.RouteListingPreference$Item r2 = r2.build()
                r0.add(r2)
                goto Lb
            L3a:
                android.media.RouteListingPreference$Builder r1 = new android.media.RouteListingPreference$Builder
                r1.<init>()
                android.media.RouteListingPreference$Builder r0 = r1.setItems(r0)
                android.media.RouteListingPreference$Builder r0 = r0.setLinkedItemComponentName(r3)
                boolean r6 = r6.f12965b
                android.media.RouteListingPreference$Builder r6 = r0.setUseSystemOrdering(r6)
                android.media.RouteListingPreference r6 = r6.build()
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.List<N4.y.c> f12966a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f12967b;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f12968a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f12969b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.lang.String f12970a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f12971b;

            public a(java.lang.String r2) {
                    r1 = this;
                    r1.<init>()
                    boolean r0 = android.text.TextUtils.isEmpty(r2)
                    if (r0 != 0) goto Lf
                    r1.f12970a = r2
                    r2 = 1
                    r1.f12971b = r2
                    return
                Lf:
                    java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                    r1.<init>()
                    throw r1
            }
        }

        public c(N4.y.c.a r2) {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = r2.f12970a
                r1.f12968a = r0
                int r2 = r2.f12971b
                r1.f12969b = r2
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L21
            L3:
                boolean r0 = r3 instanceof N4.y.c
                if (r0 != 0) goto L8
                goto L23
            L8:
                N4.y$c r3 = (N4.y.c) r3
                java.lang.String r0 = r3.f12968a
                java.lang.String r1 = r2.f12968a
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto L23
                int r2 = r2.f12969b
                int r3 = r3.f12969b
                if (r2 != r3) goto L23
                r2 = 0
                boolean r2 = android.text.TextUtils.equals(r2, r2)
                if (r2 == 0) goto L23
            L21:
                r2 = 1
                return r2
            L23:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r3 = this;
                int r0 = r3.f12969b
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                r1 = 0
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                r2 = 0
                java.lang.String r3 = r3.f12968a
                java.lang.Object[] r3 = new java.lang.Object[]{r3, r0, r1, r1, r2}
                int r3 = java.util.Objects.hash(r3)
                return r3
        }
    }

    public y(N4.y.b r2) {
            r1 = this;
            r1.<init>()
            java.util.List<N4.y$c> r0 = r2.f12966a
            r1.f12964a = r0
            boolean r2 = r2.f12967b
            r1.f12965b = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L1a
        L3:
            boolean r0 = r3 instanceof N4.y
            if (r0 != 0) goto L8
            goto L1c
        L8:
            N4.y r3 = (N4.y) r3
            java.util.List<N4.y$c> r0 = r3.f12964a
            java.util.List<N4.y$c> r1 = r2.f12964a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1c
            boolean r2 = r2.f12965b
            boolean r3 = r3.f12965b
            if (r2 != r3) goto L1c
        L1a:
            r2 = 1
            return r2
        L1c:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r2 = this;
            boolean r0 = r2.f12965b
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 0
            java.util.List<N4.y$c> r2 = r2.f12964a
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r0, r1}
            int r2 = java.util.Objects.hash(r2)
            return r2
    }
}
