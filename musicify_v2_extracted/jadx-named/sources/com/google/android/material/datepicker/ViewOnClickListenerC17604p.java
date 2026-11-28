package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* JADX INFO: renamed from: com.google.android.material.datepicker.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ViewOnClickListenerC17604p implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17613y f56147a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17598j f56148b;

    public ViewOnClickListenerC17604p(C17598j c17598j, C17613y c17613y) {
        this.f56148b = c17598j;
        this.f56147a = c17613y;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C17598j c17598j = this.f56148b;
        int iM13398e1 = ((LinearLayoutManager) c17598j.f56132k.getLayoutManager()).m13398e1() + 1;
        if (iM13398e1 < c17598j.f56132k.getAdapter().mo8627d()) {
            Calendar calendarM22360c = C17586E.m22360c(this.f56147a.f56206d.f56091a.f56189a);
            calendarM22360c.add(2, iM13398e1);
            c17598j.m22377e1(new C17610v(calendarM22360c));
        }
    }
}
