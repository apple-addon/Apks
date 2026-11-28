package com.google.android.material.datepicker;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.datepicker.j f54667b;

    public i(com.google.android.material.datepicker.j r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f54667b = r1
            r0.f54666a = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            com.google.android.material.datepicker.j r0 = r1.f54667b
            androidx.recyclerview.widget.RecyclerView r0 = r0.f54677k
            int r1 = r1.f54666a
            r0.u0(r1)
            return
    }
}
