package com.google.android.material.datepicker;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends androidx.recyclerview.widget.RecyclerView.f<com.google.android.material.datepicker.y.a> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.material.datepicker.C4843a f54749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.material.datepicker.InterfaceC4846d<?> f54750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.material.datepicker.AbstractC4848f f54751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.material.datepicker.j.c f54752g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f54753h;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends androidx.recyclerview.widget.RecyclerView.D {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final android.widget.TextView f54754u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final com.google.android.material.datepicker.MaterialCalendarGridView f54755v;

        public a(android.widget.LinearLayout r7, boolean r8) {
                r6 = this;
                r6.<init>(r7)
                r0 = 2131363757(0x7f0a07ad, float:1.8347332E38)
                android.view.View r0 = r7.findViewById(r0)
                android.widget.TextView r0 = (android.widget.TextView) r0
                r6.f54754u = r0
                java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
                x2.D r1 = new x2.D
                java.lang.Class<java.lang.Boolean> r2 = java.lang.Boolean.class
                r3 = 28
                r4 = 2131364512(0x7f0a0aa0, float:1.8348863E38)
                r5 = 0
                r1.<init>(r4, r2, r5, r3)
                java.lang.Boolean r2 = java.lang.Boolean.TRUE
                r1.c(r0, r2)
                r1 = 2131363752(0x7f0a07a8, float:1.8347322E38)
                android.view.View r7 = r7.findViewById(r1)
                com.google.android.material.datepicker.MaterialCalendarGridView r7 = (com.google.android.material.datepicker.MaterialCalendarGridView) r7
                r6.f54755v = r7
                if (r8 != 0) goto L34
                r6 = 8
                r0.setVisibility(r6)
            L34:
                return
        }
    }

    public y(android.view.ContextThemeWrapper r4, com.google.android.material.datepicker.InterfaceC4846d r5, com.google.android.material.datepicker.C4843a r6, com.google.android.material.datepicker.AbstractC4848f r7, com.google.android.material.datepicker.j.c r8) {
            r3 = this;
            r3.<init>()
            com.google.android.material.datepicker.v r0 = r6.f54636a
            com.google.android.material.datepicker.v r1 = r6.f54639d
            java.util.Calendar r0 = r0.f54732a
            java.util.Calendar r2 = r1.f54732a
            int r0 = r0.compareTo(r2)
            if (r0 > 0) goto L56
            java.util.Calendar r0 = r1.f54732a
            com.google.android.material.datepicker.v r1 = r6.f54637b
            java.util.Calendar r1 = r1.f54732a
            int r0 = r0.compareTo(r1)
            if (r0 > 0) goto L4e
            int r0 = com.google.android.material.datepicker.w.f54739g
            android.content.res.Resources r1 = r4.getResources()
            r2 = 2131166284(0x7f07044c, float:1.794681E38)
            int r1 = r1.getDimensionPixelSize(r2)
            int r1 = r1 * r0
            r0 = 16843277(0x101020d, float:2.369503E-38)
            boolean r0 = com.google.android.material.datepicker.r.f1(r4, r0)
            if (r0 == 0) goto L3d
            android.content.res.Resources r4 = r4.getResources()
            int r4 = r4.getDimensionPixelSize(r2)
            goto L3e
        L3d:
            r4 = 0
        L3e:
            int r1 = r1 + r4
            r3.f54753h = r1
            r3.f54749d = r6
            r3.f54750e = r5
            r3.f54751f = r7
            r3.f54752g = r8
            r4 = 1
            r3.u(r4)
            return
        L4e:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "currentPage cannot be after lastPage"
            r3.<init>(r4)
            throw r3
        L56:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "firstPage cannot be after currentPage"
            r3.<init>(r4)
            throw r3
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
            r0 = this;
            com.google.android.material.datepicker.a r0 = r0.f54749d
            int r0 = r0.f54642g
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final long e(int r3) {
            r2 = this;
            com.google.android.material.datepicker.a r2 = r2.f54749d
            com.google.android.material.datepicker.v r2 = r2.f54636a
            java.util.Calendar r2 = r2.f54732a
            java.util.Calendar r2 = com.google.android.material.datepicker.E.c(r2)
            r0 = 2
            r2.add(r0, r3)
            r3 = 5
            r1 = 1
            r2.set(r3, r1)
            java.util.Calendar r2 = com.google.android.material.datepicker.E.c(r2)
            r2.get(r0)
            r2.get(r1)
            r0 = 7
            r2.getMaximum(r0)
            r2.getActualMaximum(r3)
            r2.getTimeInMillis()
            long r2 = r2.getTimeInMillis()
            return r2
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(androidx.recyclerview.widget.RecyclerView.D r5, int r6) {
            r4 = this;
            com.google.android.material.datepicker.y$a r5 = (com.google.android.material.datepicker.y.a) r5
            com.google.android.material.datepicker.a r0 = r4.f54749d
            com.google.android.material.datepicker.v r1 = r0.f54636a
            java.util.Calendar r1 = r1.f54732a
            java.util.Calendar r1 = com.google.android.material.datepicker.E.c(r1)
            r2 = 2
            r1.add(r2, r6)
            com.google.android.material.datepicker.v r6 = new com.google.android.material.datepicker.v
            r6.<init>(r1)
            android.widget.TextView r1 = r5.f54754u
            java.lang.String r2 = r6.o()
            r1.setText(r2)
            com.google.android.material.datepicker.MaterialCalendarGridView r5 = r5.f54755v
            r1 = 2131363752(0x7f0a07a8, float:1.8347322E38)
            android.view.View r5 = r5.findViewById(r1)
            com.google.android.material.datepicker.MaterialCalendarGridView r5 = (com.google.android.material.datepicker.MaterialCalendarGridView) r5
            com.google.android.material.datepicker.w r1 = r5.a()
            if (r1 == 0) goto L83
            com.google.android.material.datepicker.w r1 = r5.a()
            com.google.android.material.datepicker.v r1 = r1.f54741a
            boolean r1 = r6.equals(r1)
            if (r1 == 0) goto L83
            r5.invalidate()
            com.google.android.material.datepicker.w r6 = r5.a()
            java.util.Collection<java.lang.Long> r0 = r6.f54743c
            java.util.Iterator r0 = r0.iterator()
        L48:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L5c
            java.lang.Object r1 = r0.next()
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            r6.f(r5, r1)
            goto L48
        L5c:
            com.google.android.material.datepicker.d<?> r0 = r6.f54742b
            if (r0 == 0) goto L94
            java.util.Collection r1 = r0.V()
            java.util.Iterator r1 = r1.iterator()
        L68:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L7c
            java.lang.Object r2 = r1.next()
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
            r6.f(r5, r2)
            goto L68
        L7c:
            java.util.Collection r0 = r0.V()
            r6.f54743c = r0
            goto L94
        L83:
            com.google.android.material.datepicker.w r1 = new com.google.android.material.datepicker.w
            com.google.android.material.datepicker.d<?> r2 = r4.f54750e
            com.google.android.material.datepicker.f r3 = r4.f54751f
            r1.<init>(r6, r2, r0, r3)
            int r6 = r6.f54735d
            r5.setNumColumns(r6)
            r5.setAdapter(r1)
        L94:
            com.google.android.material.datepicker.x r6 = new com.google.android.material.datepicker.x
            r6.<init>(r4, r5)
            r5.setOnItemClickListener(r6)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final androidx.recyclerview.widget.RecyclerView.D n(android.view.ViewGroup r3, int r4) {
            r2 = this;
            android.content.Context r4 = r3.getContext()
            android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r4)
            r0 = 2131559523(0x7f0d0463, float:1.8744392E38)
            r1 = 0
            android.view.View r4 = r4.inflate(r0, r3, r1)
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            android.content.Context r3 = r3.getContext()
            r0 = 16843277(0x101020d, float:2.369503E-38)
            boolean r3 = com.google.android.material.datepicker.r.f1(r3, r0)
            if (r3 == 0) goto L31
            androidx.recyclerview.widget.RecyclerView$o r3 = new androidx.recyclerview.widget.RecyclerView$o
            r0 = -1
            int r2 = r2.f54753h
            r3.<init>(r0, r2)
            r4.setLayoutParams(r3)
            com.google.android.material.datepicker.y$a r2 = new com.google.android.material.datepicker.y$a
            r3 = 1
            r2.<init>(r4, r3)
            return r2
        L31:
            com.google.android.material.datepicker.y$a r2 = new com.google.android.material.datepicker.y$a
            r2.<init>(r4, r1)
            return r2
    }
}
