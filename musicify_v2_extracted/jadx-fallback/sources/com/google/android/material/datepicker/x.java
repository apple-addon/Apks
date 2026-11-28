package com.google.android.material.datepicker;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x implements android.widget.AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.datepicker.MaterialCalendarGridView f54747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.datepicker.y f54748b;

    public x(com.google.android.material.datepicker.y r1, com.google.android.material.datepicker.MaterialCalendarGridView r2) {
            r0 = this;
            r0.<init>()
            r0.f54748b = r1
            r0.f54747a = r2
            return
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(android.widget.AdapterView<?> r1, android.view.View r2, int r3, long r4) {
            r0 = this;
            com.google.android.material.datepicker.MaterialCalendarGridView r1 = r0.f54747a
            com.google.android.material.datepicker.w r2 = r1.a()
            int r4 = r2.b()
            if (r3 < r4) goto L63
            int r2 = r2.d()
            if (r3 > r2) goto L63
            com.google.android.material.datepicker.y r0 = r0.f54748b
            com.google.android.material.datepicker.j$c r0 = r0.f54752g
            com.google.android.material.datepicker.w r1 = r1.a()
            java.lang.Long r1 = r1.c(r3)
            long r1 = r1.longValue()
            com.google.android.material.datepicker.j r0 = r0.f54682a
            com.google.android.material.datepicker.a r3 = r0.f54671d
            com.google.android.material.datepicker.a$c r3 = r3.f54638c
            boolean r1 = r3.H(r1)
            if (r1 == 0) goto L63
            com.google.android.material.datepicker.d<S> r1 = r0.f54670c
            r1.q()
            java.util.LinkedHashSet<com.google.android.material.datepicker.z<S>> r1 = r0.f54628a
            java.util.Iterator r1 = r1.iterator()
        L39:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L4f
            java.lang.Object r2 = r1.next()
            com.google.android.material.datepicker.z r2 = (com.google.android.material.datepicker.z) r2
            com.google.android.material.datepicker.d<S> r3 = r0.f54670c
            java.lang.Object r3 = r3.X()
            r2.a(r3)
            goto L39
        L4f:
            androidx.recyclerview.widget.RecyclerView r1 = r0.f54677k
            androidx.recyclerview.widget.RecyclerView$f r1 = r1.getAdapter()
            r1.g()
            androidx.recyclerview.widget.RecyclerView r0 = r0.f54676j
            if (r0 == 0) goto L63
            androidx.recyclerview.widget.RecyclerView$f r0 = r0.getAdapter()
            r0.g()
        L63:
            return
    }
}
