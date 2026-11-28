package com.google.android.material.datepicker;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w extends android.widget.BaseAdapter {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f54739g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f54740h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.material.datepicker.v f54741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.material.datepicker.InterfaceC4846d<?> f54742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.Collection<java.lang.Long> f54743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.material.datepicker.C4845c f54744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.material.datepicker.C4843a f54745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.material.datepicker.AbstractC4848f f54746f;

    static {
            r0 = 0
            java.util.Calendar r1 = com.google.android.material.datepicker.E.e(r0)
            r2 = 4
            int r1 = r1.getMaximum(r2)
            com.google.android.material.datepicker.w.f54739g = r1
            java.util.Calendar r1 = com.google.android.material.datepicker.E.e(r0)
            r2 = 5
            int r1 = r1.getMaximum(r2)
            java.util.Calendar r0 = com.google.android.material.datepicker.E.e(r0)
            r2 = 7
            int r0 = r0.getMaximum(r2)
            int r0 = r0 + r1
            int r0 = r0 + (-1)
            com.google.android.material.datepicker.w.f54740h = r0
            return
    }

    public w(com.google.android.material.datepicker.v r1, com.google.android.material.datepicker.InterfaceC4846d<?> r2, com.google.android.material.datepicker.C4843a r3, com.google.android.material.datepicker.AbstractC4848f r4) {
            r0 = this;
            r0.<init>()
            r0.f54741a = r1
            r0.f54742b = r2
            r0.f54745e = r3
            r0.f54746f = r4
            java.util.Collection r1 = r2.V()
            r0.f54743c = r1
            return
    }

    public final int b() {
            r3 = this;
            com.google.android.material.datepicker.a r0 = r3.f54745e
            int r0 = r0.f54640e
            com.google.android.material.datepicker.v r3 = r3.f54741a
            java.util.Calendar r1 = r3.f54732a
            r2 = 7
            int r2 = r1.get(r2)
            if (r0 <= 0) goto L10
            goto L14
        L10:
            int r0 = r1.getFirstDayOfWeek()
        L14:
            int r2 = r2 - r0
            if (r2 >= 0) goto L1a
            int r3 = r3.f54735d
            int r2 = r2 + r3
        L1a:
            return r2
    }

    public final java.lang.Long c(int r2) {
            r1 = this;
            int r0 = r1.b()
            if (r2 < r0) goto L29
            int r0 = r1.d()
            if (r2 <= r0) goto Ld
            goto L29
        Ld:
            int r0 = r1.b()
            int r2 = r2 - r0
            int r2 = r2 + 1
            com.google.android.material.datepicker.v r1 = r1.f54741a
            java.util.Calendar r1 = r1.f54732a
            java.util.Calendar r1 = com.google.android.material.datepicker.E.c(r1)
            r0 = 5
            r1.set(r0, r2)
            long r1 = r1.getTimeInMillis()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            return r1
        L29:
            r1 = 0
            return r1
    }

    public final int d() {
            r1 = this;
            int r0 = r1.b()
            com.google.android.material.datepicker.v r1 = r1.f54741a
            int r1 = r1.f54736e
            int r0 = r0 + r1
            int r0 = r0 + (-1)
            return r0
    }

    public final void e(android.widget.TextView r12, long r13, int r15) {
            r11 = this;
            if (r12 != 0) goto L3
            return
        L3:
            android.content.Context r0 = r12.getContext()
            java.util.Calendar r1 = com.google.android.material.datepicker.E.d()
            long r1 = r1.getTimeInMillis()
            int r1 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L17
            r1 = r3
            goto L18
        L17:
            r1 = r2
        L18:
            com.google.android.material.datepicker.d<?> r4 = r11.f54742b
            java.util.Collection r5 = r4.P()
            java.util.Iterator r5 = r5.iterator()
        L22:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L3e
            java.lang.Object r6 = r5.next()
            w2.b r6 = (p448w2.b) r6
            F r6 = r6.f80194a
            if (r6 == 0) goto L22
            java.lang.Long r6 = (java.lang.Long) r6
            long r6 = r6.longValue()
            int r6 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            if (r6 != 0) goto L22
            r5 = r3
            goto L3f
        L3e:
            r5 = r2
        L3f:
            java.util.Collection r6 = r4.P()
            java.util.Iterator r6 = r6.iterator()
        L47:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L63
            java.lang.Object r7 = r6.next()
            w2.b r7 = (p448w2.b) r7
            S r7 = r7.f80195b
            if (r7 == 0) goto L47
            java.lang.Long r7 = (java.lang.Long) r7
            long r7 = r7.longValue()
            int r7 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
            if (r7 != 0) goto L47
            r6 = r3
            goto L64
        L63:
            r6 = r2
        L64:
            java.util.Calendar r7 = com.google.android.material.datepicker.E.d()
            r8 = 0
            java.util.Calendar r9 = com.google.android.material.datepicker.E.e(r8)
            r9.setTimeInMillis(r13)
            int r7 = r7.get(r3)
            int r9 = r9.get(r3)
            if (r7 != r9) goto L8e
            java.util.Locale r7 = java.util.Locale.getDefault()
            java.lang.String r9 = "MMMMEEEEd"
            android.icu.text.DateFormat r7 = com.google.android.material.datepicker.E.b(r9, r7)
            java.util.Date r9 = new java.util.Date
            r9.<init>(r13)
            java.lang.String r7 = r7.format(r9)
            goto La1
        L8e:
            java.util.Locale r7 = java.util.Locale.getDefault()
            java.lang.String r9 = "yMMMMEEEEd"
            android.icu.text.DateFormat r7 = com.google.android.material.datepicker.E.b(r9, r7)
            java.util.Date r9 = new java.util.Date
            r9.<init>(r13)
            java.lang.String r7 = r7.format(r9)
        La1:
            if (r1 == 0) goto Lb2
            r1 = 2132019035(0x7f14075b, float:1.9676394E38)
            java.lang.String r1 = r0.getString(r1)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r7 = java.lang.String.format(r1, r7)
        Lb2:
            if (r5 == 0) goto Lc4
            r1 = 2132019028(0x7f140754, float:1.967638E38)
            java.lang.String r0 = r0.getString(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r7}
            java.lang.String r7 = java.lang.String.format(r0, r1)
            goto Ld5
        Lc4:
            if (r6 == 0) goto Ld5
            r1 = 2132019014(0x7f140746, float:1.967635E38)
            java.lang.String r0 = r0.getString(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r7}
            java.lang.String r7 = java.lang.String.format(r0, r1)
        Ld5:
            r12.setContentDescription(r7)
            com.google.android.material.datepicker.a r0 = r11.f54745e
            com.google.android.material.datepicker.a$c r0 = r0.f54638c
            boolean r0 = r0.H(r13)
            if (r0 == 0) goto L12a
            r12.setEnabled(r3)
            java.util.Collection r0 = r4.V()
            java.util.Iterator r0 = r0.iterator()
        Led:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L10a
            java.lang.Object r1 = r0.next()
            java.lang.Long r1 = (java.lang.Long) r1
            long r4 = r1.longValue()
            long r9 = com.google.android.material.datepicker.E.a(r13)
            long r4 = com.google.android.material.datepicker.E.a(r4)
            int r1 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r1 != 0) goto Led
            r2 = r3
        L10a:
            r12.setSelected(r2)
            if (r2 == 0) goto L114
            com.google.android.material.datepicker.c r13 = r11.f54744d
            com.google.android.material.datepicker.b r13 = r13.f54653b
            goto L131
        L114:
            java.util.Calendar r0 = com.google.android.material.datepicker.E.d()
            long r0 = r0.getTimeInMillis()
            int r13 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r13 != 0) goto L125
            com.google.android.material.datepicker.c r13 = r11.f54744d
            com.google.android.material.datepicker.b r13 = r13.f54654c
            goto L131
        L125:
            com.google.android.material.datepicker.c r13 = r11.f54744d
            com.google.android.material.datepicker.b r13 = r13.f54652a
            goto L131
        L12a:
            r12.setEnabled(r2)
            com.google.android.material.datepicker.c r13 = r11.f54744d
            com.google.android.material.datepicker.b r13 = r13.f54658g
        L131:
            com.google.android.material.datepicker.f r14 = r11.f54746f
            if (r14 == 0) goto L146
            r14 = -1
            if (r15 == r14) goto L146
            com.google.android.material.datepicker.v r11 = r11.f54741a
            int r11 = r11.f54734c
            r13.b(r12)
            r12.setCompoundDrawables(r8, r8, r8, r8)
            r12.setContentDescription(r7)
            return
        L146:
            r13.b(r12)
            return
    }

    public final void f(com.google.android.material.datepicker.MaterialCalendarGridView r4, long r5) {
            r3 = this;
            com.google.android.material.datepicker.v r0 = com.google.android.material.datepicker.v.n(r5)
            com.google.android.material.datepicker.v r1 = r3.f54741a
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L33
            java.util.Calendar r0 = r1.f54732a
            java.util.Calendar r0 = com.google.android.material.datepicker.E.c(r0)
            r0.setTimeInMillis(r5)
            r1 = 5
            int r0 = r0.get(r1)
            com.google.android.material.datepicker.w r1 = r4.a()
            int r2 = r0 + (-1)
            int r1 = r1.b()
            int r1 = r1 + r2
            int r2 = r4.getFirstVisiblePosition()
            int r1 = r1 - r2
            android.view.View r4 = r4.getChildAt(r1)
            android.widget.TextView r4 = (android.widget.TextView) r4
            r3.e(r4, r5, r0)
        L33:
            return
    }

    @Override // android.widget.Adapter
    public final int getCount() {
            r0 = this;
            int r0 = com.google.android.material.datepicker.w.f54740h
            return r0
    }

    @Override // android.widget.Adapter
    public final /* bridge */ /* synthetic */ java.lang.Object getItem(int r1) {
            r0 = this;
            java.lang.Long r0 = r0.c(r1)
            return r0
    }

    @Override // android.widget.Adapter
    public final long getItemId(int r1) {
            r0 = this;
            com.google.android.material.datepicker.v r0 = r0.f54741a
            int r0 = r0.f54735d
            int r1 = r1 / r0
            long r0 = (long) r1
            return r0
    }

    @Override // android.widget.Adapter
    public final android.view.View getView(int r6, android.view.View r7, android.view.ViewGroup r8) {
            r5 = this;
            android.content.Context r0 = r8.getContext()
            com.google.android.material.datepicker.c r1 = r5.f54744d
            if (r1 != 0) goto Lf
            com.google.android.material.datepicker.c r1 = new com.google.android.material.datepicker.c
            r1.<init>(r0)
            r5.f54744d = r1
        Lf:
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1 = 0
            if (r7 != 0) goto L27
            android.content.Context r7 = r8.getContext()
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r7)
            r0 = 2131559518(0x7f0d045e, float:1.8744382E38)
            android.view.View r7 = r7.inflate(r0, r8, r1)
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
        L27:
            int r7 = r5.b()
            int r7 = r6 - r7
            if (r7 < 0) goto L5d
            com.google.android.material.datepicker.v r8 = r5.f54741a
            int r2 = r8.f54736e
            if (r7 < r2) goto L36
            goto L5d
        L36:
            r2 = 1
            int r7 = r7 + r2
            r0.setTag(r8)
            android.content.res.Resources r8 = r0.getResources()
            android.content.res.Configuration r8 = r8.getConfiguration()
            java.util.Locale r8 = r8.locale
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "%d"
            java.lang.String r8 = java.lang.String.format(r8, r4, r3)
            r0.setText(r8)
            r0.setVisibility(r1)
            r0.setEnabled(r2)
            goto L66
        L5d:
            r7 = 8
            r0.setVisibility(r7)
            r0.setEnabled(r1)
            r7 = -1
        L66:
            java.lang.Long r6 = r5.c(r6)
            if (r6 != 0) goto L6d
            return r0
        L6d:
            long r1 = r6.longValue()
            r5.e(r0, r1, r7)
            return r0
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
            r0 = this;
            r0 = 1
            return r0
    }
}
