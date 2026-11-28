package com.google.android.material.datepicker;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.datepicker.y f54664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.datepicker.j f54665b;

    public h(com.google.android.material.datepicker.j r1, com.google.android.material.datepicker.y r2) {
            r0 = this;
            r0.<init>()
            r0.f54665b = r1
            r0.f54664a = r2
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r3) {
            r2 = this;
            com.google.android.material.datepicker.j r3 = r2.f54665b
            androidx.recyclerview.widget.RecyclerView r0 = r3.f54677k
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
            androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0
            int r0 = r0.f1()
            int r0 = r0 + (-1)
            if (r0 < 0) goto L2a
            com.google.android.material.datepicker.y r2 = r2.f54664a
            com.google.android.material.datepicker.a r2 = r2.f54749d
            com.google.android.material.datepicker.v r2 = r2.f54636a
            java.util.Calendar r2 = r2.f54732a
            java.util.Calendar r2 = com.google.android.material.datepicker.E.c(r2)
            r1 = 2
            r2.add(r1, r0)
            com.google.android.material.datepicker.v r0 = new com.google.android.material.datepicker.v
            r0.<init>(r2)
            r3.e1(r0)
        L2a:
            return
    }
}
