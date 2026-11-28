package com.google.android.material.datepicker;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f54690a;

    public o(j jVar) {
        this.f54690a = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        j jVar = this.f54690a;
        j.d dVar = jVar.f54674g;
        j.d dVar2 = j.d.YEAR;
        if (dVar == dVar2) {
            jVar.f1(j.d.DAY);
        } else if (dVar == j.d.DAY) {
            jVar.f1(dVar2);
        }
    }
}
