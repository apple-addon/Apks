package com.google.android.material.datepicker;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends androidx.recyclerview.widget.RecyclerView.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.datepicker.y f54687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.button.MaterialButton f54688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.datepicker.j f54689c;

    public n(com.google.android.material.datepicker.j r1, com.google.android.material.datepicker.y r2, com.google.android.material.button.MaterialButton r3) {
            r0 = this;
            r0.f54689c = r1
            r0.f54687a = r2
            r0.f54688b = r3
            r0.<init>()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void a(androidx.recyclerview.widget.RecyclerView r1, int r2) {
            r0 = this;
            if (r2 != 0) goto Lb
            com.google.android.material.button.MaterialButton r0 = r0.f54688b
            java.lang.CharSequence r0 = r0.getText()
            r1.announceForAccessibility(r0)
        Lb:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void c(androidx.recyclerview.widget.RecyclerView r4, int r5, int r6) {
            r3 = this;
            com.google.android.material.datepicker.j r4 = r3.f54689c
            if (r5 >= 0) goto L11
            androidx.recyclerview.widget.RecyclerView r5 = r4.f54677k
            androidx.recyclerview.widget.RecyclerView$n r5 = r5.getLayoutManager()
            androidx.recyclerview.widget.LinearLayoutManager r5 = (androidx.recyclerview.widget.LinearLayoutManager) r5
            int r5 = r5.e1()
            goto L1d
        L11:
            androidx.recyclerview.widget.RecyclerView r5 = r4.f54677k
            androidx.recyclerview.widget.RecyclerView$n r5 = r5.getLayoutManager()
            androidx.recyclerview.widget.LinearLayoutManager r5 = (androidx.recyclerview.widget.LinearLayoutManager) r5
            int r5 = r5.f1()
        L1d:
            com.google.android.material.datepicker.y r6 = r3.f54687a
            com.google.android.material.datepicker.a r6 = r6.f54749d
            com.google.android.material.datepicker.v r0 = r6.f54636a
            java.util.Calendar r0 = r0.f54732a
            java.util.Calendar r0 = com.google.android.material.datepicker.E.c(r0)
            r1 = 2
            r0.add(r1, r5)
            com.google.android.material.datepicker.v r2 = new com.google.android.material.datepicker.v
            r2.<init>(r0)
            r4.f54673f = r2
            com.google.android.material.datepicker.v r4 = r6.f54636a
            java.util.Calendar r4 = r4.f54732a
            java.util.Calendar r4 = com.google.android.material.datepicker.E.c(r4)
            r4.add(r1, r5)
            r5 = 5
            r6 = 1
            r4.set(r5, r6)
            java.util.Calendar r4 = com.google.android.material.datepicker.E.c(r4)
            r4.get(r1)
            r4.get(r6)
            r6 = 7
            r4.getMaximum(r6)
            r4.getActualMaximum(r5)
            r4.getTimeInMillis()
            long r4 = r4.getTimeInMillis()
            java.util.Locale r6 = java.util.Locale.getDefault()
            java.lang.String r0 = "yMMMM"
            android.icu.text.DateFormat r6 = com.google.android.material.datepicker.E.b(r0, r6)
            java.util.Date r0 = new java.util.Date
            r0.<init>(r4)
            java.lang.String r4 = r6.format(r0)
            com.google.android.material.button.MaterialButton r3 = r3.f54688b
            r3.setText(r4)
            return
    }
}
