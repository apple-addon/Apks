package com.google.android.material.datepicker;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.datepicker.j f54690a;

    public o(com.google.android.material.datepicker.j r1) {
            r0 = this;
            r0.<init>()
            r0.f54690a = r1
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r3) {
            r2 = this;
            com.google.android.material.datepicker.j r2 = r2.f54690a
            com.google.android.material.datepicker.j$d r3 = r2.f54674g
            com.google.android.material.datepicker.j$d r0 = com.google.android.material.datepicker.j.d.YEAR
            if (r3 != r0) goto Le
            com.google.android.material.datepicker.j$d r3 = com.google.android.material.datepicker.j.d.DAY
            r2.f1(r3)
            return
        Le:
            com.google.android.material.datepicker.j$d r1 = com.google.android.material.datepicker.j.d.DAY
            if (r3 != r1) goto L15
            r2.f1(r0)
        L15:
            return
    }
}
