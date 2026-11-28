package com.airbnb.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class Carousel extends com.airbnb.epoxy.EpoxyRecyclerView {

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public static com.airbnb.epoxy.Carousel.c f37369w1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public static int f37370x1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public float f37371v1;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends com.airbnb.epoxy.Carousel.c {
        @Override // com.airbnb.epoxy.Carousel.c
        public final androidx.recyclerview.widget.G a() {
                r0 = this;
                androidx.recyclerview.widget.u r0 = new androidx.recyclerview.widget.u
                r0.<init>()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f37372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f37373b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f37374c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f37375d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f37376e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final com.airbnb.epoxy.Carousel.b.a f37377f;

        /* JADX INFO: compiled from: MusicApp */
        public static final enum a extends java.lang.Enum<com.airbnb.epoxy.Carousel.b.a> {
            private static final /* synthetic */ com.airbnb.epoxy.Carousel.b.a[] $VALUES = null;
            public static final com.airbnb.epoxy.Carousel.b.a DP = null;
            public static final com.airbnb.epoxy.Carousel.b.a PX = null;
            public static final com.airbnb.epoxy.Carousel.b.a RESOURCE = null;

            static {
                    com.airbnb.epoxy.Carousel$b$a r0 = new com.airbnb.epoxy.Carousel$b$a
                    java.lang.String r1 = "PX"
                    r2 = 0
                    r0.<init>(r1, r2)
                    com.airbnb.epoxy.Carousel.b.a.PX = r0
                    com.airbnb.epoxy.Carousel$b$a r1 = new com.airbnb.epoxy.Carousel$b$a
                    java.lang.String r2 = "DP"
                    r3 = 1
                    r1.<init>(r2, r3)
                    com.airbnb.epoxy.Carousel.b.a.DP = r1
                    com.airbnb.epoxy.Carousel$b$a r2 = new com.airbnb.epoxy.Carousel$b$a
                    java.lang.String r3 = "RESOURCE"
                    r4 = 2
                    r2.<init>(r3, r4)
                    com.airbnb.epoxy.Carousel.b.a.RESOURCE = r2
                    com.airbnb.epoxy.Carousel$b$a[] r0 = new com.airbnb.epoxy.Carousel.b.a[]{r0, r1, r2}
                    com.airbnb.epoxy.Carousel.b.a.$VALUES = r0
                    return
            }

            public a() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            public static com.airbnb.epoxy.Carousel.b.a valueOf(java.lang.String r1) {
                    java.lang.Class<com.airbnb.epoxy.Carousel$b$a> r0 = com.airbnb.epoxy.Carousel.b.a.class
                    java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                    com.airbnb.epoxy.Carousel$b$a r1 = (com.airbnb.epoxy.Carousel.b.a) r1
                    return r1
            }

            public static com.airbnb.epoxy.Carousel.b.a[] values() {
                    com.airbnb.epoxy.Carousel$b$a[] r0 = com.airbnb.epoxy.Carousel.b.a.$VALUES
                    java.lang.Object r0 = r0.clone()
                    com.airbnb.epoxy.Carousel$b$a[] r0 = (com.airbnb.epoxy.Carousel.b.a[]) r0
                    return r0
            }
        }

        public b(int r2, int r3, int r4, int r5, int r6) {
                r1 = this;
                com.airbnb.epoxy.Carousel$b$a r0 = com.airbnb.epoxy.Carousel.b.a.PX
                r1.<init>()
                r1.f37372a = r2
                r1.f37373b = r3
                r1.f37374c = r4
                r1.f37375d = r5
                r1.f37376e = r6
                r1.f37377f = r0
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                r1 = 0
                if (r5 == 0) goto L35
                java.lang.Class r2 = r5.getClass()
                java.lang.Class<com.airbnb.epoxy.Carousel$b> r3 = com.airbnb.epoxy.Carousel.b.class
                if (r3 == r2) goto L10
                goto L35
            L10:
                com.airbnb.epoxy.Carousel$b r5 = (com.airbnb.epoxy.Carousel.b) r5
                int r2 = r4.f37372a
                int r3 = r5.f37372a
                if (r2 == r3) goto L19
                return r1
            L19:
                int r2 = r4.f37373b
                int r3 = r5.f37373b
                if (r2 == r3) goto L20
                return r1
            L20:
                int r2 = r4.f37374c
                int r3 = r5.f37374c
                if (r2 == r3) goto L27
                return r1
            L27:
                int r2 = r4.f37375d
                int r3 = r5.f37375d
                if (r2 == r3) goto L2e
                return r1
            L2e:
                int r4 = r4.f37376e
                int r5 = r5.f37376e
                if (r4 != r5) goto L35
                return r0
            L35:
                return r1
        }

        public final int hashCode() {
                r2 = this;
                int r0 = r2.f37372a
                int r0 = r0 * 31
                int r1 = r2.f37373b
                int r0 = r0 + r1
                int r0 = r0 * 31
                int r1 = r2.f37374c
                int r0 = r0 + r1
                int r0 = r0 * 31
                int r1 = r2.f37375d
                int r0 = r0 + r1
                int r0 = r0 * 31
                int r2 = r2.f37376e
                int r0 = r0 + r2
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {
        public c() {
                r0 = this;
                r0.<init>()
                return
        }

        public abstract androidx.recyclerview.widget.G a();
    }

    static {
            com.airbnb.epoxy.Carousel$a r0 = new com.airbnb.epoxy.Carousel$a
            r0.<init>()
            com.airbnb.epoxy.Carousel.f37369w1 = r0
            r0 = 8
            com.airbnb.epoxy.Carousel.f37370x1 = r0
            return
    }

    public Carousel(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public Carousel(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public Carousel(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    public static void setDefaultGlobalSnapHelperFactory(com.airbnb.epoxy.Carousel.c r0) {
            com.airbnb.epoxy.Carousel.f37369w1 = r0
            return
    }

    public static void setDefaultItemSpacingDp(int r0) {
            com.airbnb.epoxy.Carousel.f37370x1 = r0
            return
    }

    @Override // com.airbnb.epoxy.EpoxyRecyclerView
    public final void D0() {
            r2 = this;
            super.D0()
            int r0 = r2.getDefaultSpacingBetweenItemsDp()
            if (r0 < 0) goto L27
            r2.setItemSpacingDp(r0)
            int r1 = r2.getPaddingLeft()
            if (r1 != 0) goto L27
            int r1 = r2.getPaddingRight()
            if (r1 != 0) goto L27
            int r1 = r2.getPaddingTop()
            if (r1 != 0) goto L27
            int r1 = r2.getPaddingBottom()
            if (r1 != 0) goto L27
            r2.setPaddingDp(r0)
        L27:
            com.airbnb.epoxy.Carousel$c r0 = r2.getSnapHelperFactory()
            if (r0 == 0) goto L37
            r2.getContext()
            androidx.recyclerview.widget.G r0 = r0.a()
            r0.b(r2)
        L37:
            r0 = 0
            r2.setRemoveAdapterWhenDetachedFromWindow(r0)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void X(android.view.View r6) {
            r5 = this;
            float r0 = r5.f37371v1
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto La7
            android.view.ViewGroup$LayoutParams r0 = r6.getLayoutParams()
            int r1 = r0.width
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 2131362660(0x7f0a0364, float:1.8345107E38)
            r6.setTag(r2, r1)
            com.airbnb.epoxy.v r6 = r5.getSpacingDecorator()
            int r6 = r6.f37581a
            r1 = 0
            if (r6 <= 0) goto L26
            float r6 = (float) r6
            float r2 = r5.f37371v1
            float r6 = r6 * r2
            int r6 = (int) r6
            goto L27
        L26:
            r6 = r1
        L27:
            androidx.recyclerview.widget.RecyclerView$n r2 = r5.getLayoutManager()
            boolean r2 = r2.r()
            if (r2 == 0) goto L66
            int r3 = r5.getWidth()
            if (r3 <= 0) goto L3c
            int r3 = r5.getWidth()
            goto L55
        L3c:
            int r3 = r5.getMeasuredWidth()
            if (r3 <= 0) goto L47
            int r3 = r5.getMeasuredWidth()
            goto L55
        L47:
            android.content.Context r3 = r5.getContext()
            android.content.res.Resources r3 = r3.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            int r3 = r3.widthPixels
        L55:
            int r4 = r5.getPaddingLeft()
            int r3 = r3 - r4
            boolean r4 = r5.getClipToPadding()
            if (r4 == 0) goto L64
            int r1 = r5.getPaddingRight()
        L64:
            int r3 = r3 - r1
            goto L9a
        L66:
            int r3 = r5.getHeight()
            if (r3 <= 0) goto L71
            int r3 = r5.getHeight()
            goto L8a
        L71:
            int r3 = r5.getMeasuredHeight()
            if (r3 <= 0) goto L7c
            int r3 = r5.getMeasuredHeight()
            goto L8a
        L7c:
            android.content.Context r3 = r5.getContext()
            android.content.res.Resources r3 = r3.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            int r3 = r3.heightPixels
        L8a:
            int r4 = r5.getPaddingTop()
            int r3 = r3 - r4
            boolean r4 = r5.getClipToPadding()
            if (r4 == 0) goto L64
            int r1 = r5.getPaddingBottom()
            goto L64
        L9a:
            int r3 = r3 - r6
            float r6 = (float) r3
            float r5 = r5.f37371v1
            float r6 = r6 / r5
            int r5 = (int) r6
            if (r2 == 0) goto La5
            r0.width = r5
            return
        La5:
            r0.height = r5
        La7:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void Y(android.view.View r3) {
            r2 = this;
            r2 = 2131362660(0x7f0a0364, float:1.8345107E38)
            java.lang.Object r0 = r3.getTag(r2)
            boolean r1 = r0 instanceof java.lang.Integer
            if (r1 == 0) goto L1b
            android.view.ViewGroup$LayoutParams r1 = r3.getLayoutParams()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r1.width = r0
            r0 = 0
            r3.setTag(r2, r0)
        L1b:
            return
    }

    public int getDefaultSpacingBetweenItemsDp() {
            r0 = this;
            int r0 = com.airbnb.epoxy.Carousel.f37370x1
            return r0
    }

    public float getNumViewsToShowOnScreen() {
            r0 = this;
            float r0 = r0.f37371v1
            return r0
    }

    public com.airbnb.epoxy.Carousel.c getSnapHelperFactory() {
            r0 = this;
            com.airbnb.epoxy.Carousel$c r0 = com.airbnb.epoxy.Carousel.f37369w1
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setHasFixedSize(boolean r1) {
            r0 = this;
            super.setHasFixedSize(r1)
            return
    }

    public void setInitialPrefetchItemCount(int r2) {
            r1 = this;
            if (r2 < 0) goto L12
            if (r2 != 0) goto L5
            r2 = 2
        L5:
            androidx.recyclerview.widget.RecyclerView$n r1 = r1.getLayoutManager()
            boolean r0 = r1 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r0 == 0) goto L11
            androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
            r1.f33099f0 = r2
        L11:
            return
        L12:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "numItemsToPrefetch must be greater than 0"
            r1.<init>(r2)
            throw r1
    }

    @Override // com.airbnb.epoxy.EpoxyRecyclerView
    public void setModels(java.util.List<? extends com.airbnb.epoxy.AbstractC3245w<?>> r1) {
            r0 = this;
            super.setModels(r1)
            return
    }

    public void setNumViewsToShowOnScreen(float r3) {
            r2 = this;
            r2.f37371v1 = r3
            double r0 = (double) r3
            double r0 = java.lang.Math.ceil(r0)
            int r3 = (int) r0
            r2.setInitialPrefetchItemCount(r3)
            return
    }

    public void setPadding(com.airbnb.epoxy.Carousel.b r7) {
            r6 = this;
            if (r7 != 0) goto L7
            r7 = 0
            r6.setPaddingDp(r7)
            return
        L7:
            com.airbnb.epoxy.Carousel$b$a r0 = com.airbnb.epoxy.Carousel.b.a.PX
            int r1 = r7.f37376e
            int r2 = r7.f37375d
            int r3 = r7.f37374c
            int r4 = r7.f37373b
            int r5 = r7.f37372a
            com.airbnb.epoxy.Carousel$b$a r7 = r7.f37377f
            if (r7 != r0) goto L1e
            r6.setPadding(r5, r4, r3, r2)
            r6.setItemSpacingPx(r1)
            return
        L1e:
            com.airbnb.epoxy.Carousel$b$a r0 = com.airbnb.epoxy.Carousel.b.a.DP
            if (r7 != r0) goto L3d
            int r7 = r6.C0(r5)
            int r0 = r6.C0(r4)
            int r3 = r6.C0(r3)
            int r2 = r6.C0(r2)
            r6.setPadding(r7, r0, r3, r2)
            int r7 = r6.C0(r1)
            r6.setItemSpacingPx(r7)
            return
        L3d:
            com.airbnb.epoxy.Carousel$b$a r0 = com.airbnb.epoxy.Carousel.b.a.RESOURCE
            if (r7 != r0) goto L5b
            int r7 = r6.E0(r5)
            int r0 = r6.E0(r4)
            int r3 = r6.E0(r3)
            int r2 = r6.E0(r2)
            r6.setPadding(r7, r0, r3, r2)
            int r7 = r6.E0(r1)
            r6.setItemSpacingPx(r7)
        L5b:
            return
    }

    public void setPaddingDp(int r2) {
            r1 = this;
            r0 = -1
            if (r2 == r0) goto L4
            goto L8
        L4:
            int r2 = r1.getDefaultSpacingBetweenItemsDp()
        L8:
            int r2 = r1.C0(r2)
            r1.setPadding(r2, r2, r2, r2)
            r1.setItemSpacingPx(r2)
            return
    }

    public void setPaddingRes(int r1) {
            r0 = this;
            int r1 = r0.E0(r1)
            r0.setPadding(r1, r1, r1, r1)
            r0.setItemSpacingPx(r1)
            return
    }
}
