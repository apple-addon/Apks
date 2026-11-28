package com.google.android.material.datepicker;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends RecyclerView.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f54687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialButton f54688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f54689c;

    public n(j jVar, y yVar, MaterialButton materialButton) {
        this.f54689c = jVar;
        this.f54687a = yVar;
        this.f54688b = materialButton;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void a(RecyclerView recyclerView, int i10) {
        if (i10 == 0) {
            recyclerView.announceForAccessibility(this.f54688b.getText());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void c(RecyclerView recyclerView, int i10, int i11) {
        j jVar = this.f54689c;
        int iE1 = i10 < 0 ? ((LinearLayoutManager) jVar.f54677k.getLayoutManager()).e1() : ((LinearLayoutManager) jVar.f54677k.getLayoutManager()).f1();
        C4843a c4843a = this.f54687a.f54749d;
        Calendar calendarC = E.c(c4843a.f54636a.f54732a);
        calendarC.add(2, iE1);
        jVar.f54673f = new v(calendarC);
        Calendar calendarC2 = E.c(c4843a.f54636a.f54732a);
        calendarC2.add(2, iE1);
        calendarC2.set(5, 1);
        Calendar calendarC3 = E.c(calendarC2);
        calendarC3.get(2);
        calendarC3.get(1);
        calendarC3.getMaximum(7);
        calendarC3.getActualMaximum(5);
        calendarC3.getTimeInMillis();
        this.f54688b.setText(E.b("yMMMM", Locale.getDefault()).format(new Date(calendarC3.getTimeInMillis())));
    }
}
