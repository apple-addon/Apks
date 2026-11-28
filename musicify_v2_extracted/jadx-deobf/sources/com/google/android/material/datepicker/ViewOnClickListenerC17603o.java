package com.google.android.material.datepicker;

import android.view.View;

/* JADX INFO: renamed from: com.google.android.material.datepicker.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ViewOnClickListenerC17603o implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17598j f56146a;

    public ViewOnClickListenerC17603o(C17598j c17598j) {
        this.f56146a = c17598j;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C17598j c17598j = this.f56146a;
        C17598j.d dVar = c17598j.f56129g;
        C17598j.d dVar2 = C17598j.d.YEAR;
        if (dVar == dVar2) {
            c17598j.m22378f1(C17598j.d.DAY);
        } else if (dVar == C17598j.d.DAY) {
            c17598j.m22378f1(dVar2);
        }
    }
}
