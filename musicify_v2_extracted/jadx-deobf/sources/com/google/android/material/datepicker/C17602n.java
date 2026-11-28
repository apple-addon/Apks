package com.google.android.material.datepicker;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.material.datepicker.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17602n extends RecyclerView.AbstractC9418s {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17613y f56143a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MaterialButton f56144b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17598j f56145c;

    public C17602n(C17598j c17598j, C17613y c17613y, MaterialButton materialButton) {
        this.f56145c = c17598j;
        this.f56143a = c17613y;
        this.f56144b = materialButton;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
    /* JADX INFO: renamed from: a */
    public final void mo13322a(RecyclerView recyclerView, int i10) {
        if (i10 == 0) {
            recyclerView.announceForAccessibility(this.f56144b.getText());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
    /* JADX INFO: renamed from: c */
    public final void mo13323c(RecyclerView recyclerView, int i10, int i11) {
        C17598j c17598j = this.f56145c;
        int iM13398e1 = i10 < 0 ? ((LinearLayoutManager) c17598j.f56132k.getLayoutManager()).m13398e1() : ((LinearLayoutManager) c17598j.f56132k.getLayoutManager()).m13400f1();
        C17589a c17589a = this.f56143a.f56206d;
        Calendar calendarM22360c = C17586E.m22360c(c17589a.f56091a.f56189a);
        calendarM22360c.add(2, iM13398e1);
        c17598j.f56128f = new C17610v(calendarM22360c);
        Calendar calendarM22360c2 = C17586E.m22360c(c17589a.f56091a.f56189a);
        calendarM22360c2.add(2, iM13398e1);
        calendarM22360c2.set(5, 1);
        Calendar calendarM22360c3 = C17586E.m22360c(calendarM22360c2);
        calendarM22360c3.get(2);
        calendarM22360c3.get(1);
        calendarM22360c3.getMaximum(7);
        calendarM22360c3.getActualMaximum(5);
        calendarM22360c3.getTimeInMillis();
        this.f56144b.setText(C17586E.m22359b("yMMMM", Locale.getDefault()).format(new Date(calendarM22360c3.getTimeInMillis())));
    }
}
