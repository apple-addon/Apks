package com.google.android.material.datepicker;

import android.view.View;
import java.util.Calendar;

/* JADX INFO: renamed from: com.google.android.material.datepicker.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ViewOnClickListenerC17587F implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f56085a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17588G f56086b;

    public ViewOnClickListenerC17587F(C17588G c17588g, int i10) {
        this.f56086b = c17588g;
        this.f56085a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C17588G c17588g = this.f56086b;
        C17610v c17610vM22386a = C17610v.m22386a(this.f56085a, c17588g.f56087d.f56128f.f56190b);
        C17598j<?> c17598j = c17588g.f56087d;
        C17589a c17589a = c17598j.f56126d;
        C17610v c17610v = c17589a.f56091a;
        Calendar calendar = c17610v.f56189a;
        Calendar calendar2 = c17610vM22386a.f56189a;
        if (calendar2.compareTo(calendar) < 0) {
            c17610vM22386a = c17610v;
        } else {
            C17610v c17610v2 = c17589a.f56092b;
            if (calendar2.compareTo(c17610v2.f56189a) > 0) {
                c17610vM22386a = c17610v2;
            }
        }
        c17598j.m22377e1(c17610vM22386a);
        c17598j.m22378f1(C17598j.d.DAY);
    }
}
