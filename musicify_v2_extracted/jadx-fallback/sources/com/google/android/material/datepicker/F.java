package com.google.android.material.datepicker;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.datepicker.G f54631b;

    public F(com.google.android.material.datepicker.G r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f54631b = r1
            r0.f54630a = r2
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r5) {
            r4 = this;
            com.google.android.material.datepicker.G r5 = r4.f54631b
            com.google.android.material.datepicker.j<?> r0 = r5.f54632d
            com.google.android.material.datepicker.v r0 = r0.f54673f
            int r0 = r0.f54733b
            int r4 = r4.f54630a
            com.google.android.material.datepicker.v r4 = com.google.android.material.datepicker.v.a(r4, r0)
            com.google.android.material.datepicker.j<?> r5 = r5.f54632d
            com.google.android.material.datepicker.a r0 = r5.f54671d
            com.google.android.material.datepicker.v r1 = r0.f54636a
            java.util.Calendar r2 = r1.f54732a
            java.util.Calendar r3 = r4.f54732a
            int r2 = r3.compareTo(r2)
            if (r2 >= 0) goto L20
            r4 = r1
            goto L2b
        L20:
            com.google.android.material.datepicker.v r0 = r0.f54637b
            java.util.Calendar r1 = r0.f54732a
            int r1 = r3.compareTo(r1)
            if (r1 <= 0) goto L2b
            r4 = r0
        L2b:
            r5.e1(r4)
            com.google.android.material.datepicker.j$d r4 = com.google.android.material.datepicker.j.d.DAY
            r5.f1(r4)
            return
    }
}
