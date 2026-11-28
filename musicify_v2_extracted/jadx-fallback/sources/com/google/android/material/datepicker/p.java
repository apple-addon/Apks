package com.google.android.material.datepicker;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.datepicker.y f54691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.datepicker.j f54692b;

    public p(com.google.android.material.datepicker.j r1, com.google.android.material.datepicker.y r2) {
            r0 = this;
            r0.<init>()
            r0.f54692b = r1
            r0.f54691a = r2
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r3) {
            r2 = this;
            com.google.android.material.datepicker.j r3 = r2.f54692b
            androidx.recyclerview.widget.RecyclerView r0 = r3.f54677k
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
            androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0
            int r0 = r0.e1()
            int r0 = r0 + 1
            androidx.recyclerview.widget.RecyclerView r1 = r3.f54677k
            androidx.recyclerview.widget.RecyclerView$f r1 = r1.getAdapter()
            int r1 = r1.d()
            if (r0 >= r1) goto L34
            com.google.android.material.datepicker.y r2 = r2.f54691a
            com.google.android.material.datepicker.a r2 = r2.f54749d
            com.google.android.material.datepicker.v r2 = r2.f54636a
            java.util.Calendar r2 = r2.f54732a
            java.util.Calendar r2 = com.google.android.material.datepicker.E.c(r2)
            r1 = 2
            r2.add(r1, r0)
            com.google.android.material.datepicker.v r0 = new com.google.android.material.datepicker.v
            r0.<init>(r2)
            r3.e1(r0)
        L34:
            return
    }
}
