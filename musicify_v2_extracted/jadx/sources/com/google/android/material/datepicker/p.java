package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f54691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f54692b;

    public p(j jVar, y yVar) {
        this.f54692b = jVar;
        this.f54691a = yVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        j jVar = this.f54692b;
        int iE1 = ((LinearLayoutManager) jVar.f54677k.getLayoutManager()).e1() + 1;
        if (iE1 < jVar.f54677k.getAdapter().d()) {
            Calendar calendarC = E.c(this.f54691a.f54749d.f54636a.f54732a);
            calendarC.add(2, iE1);
            jVar.e1(new v(calendarC));
        }
    }
}
