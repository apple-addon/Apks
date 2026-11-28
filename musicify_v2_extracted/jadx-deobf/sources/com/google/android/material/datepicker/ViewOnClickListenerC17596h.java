package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* JADX INFO: renamed from: com.google.android.material.datepicker.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ViewOnClickListenerC17596h implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17613y f56119a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17598j f56120b;

    public ViewOnClickListenerC17596h(C17598j c17598j, C17613y c17613y) {
        this.f56120b = c17598j;
        this.f56119a = c17613y;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C17598j c17598j = this.f56120b;
        int iM13400f1 = ((LinearLayoutManager) c17598j.f56132k.getLayoutManager()).m13400f1() - 1;
        if (iM13400f1 >= 0) {
            Calendar calendarM22360c = C17586E.m22360c(this.f56119a.f56206d.f56091a.f56189a);
            calendarM22360c.add(2, iM13400f1);
            c17598j.m22377e1(new C17610v(calendarM22360c));
        }
    }
}
