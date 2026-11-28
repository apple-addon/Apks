package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f54664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f54665b;

    public h(j jVar, y yVar) {
        this.f54665b = jVar;
        this.f54664a = yVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        j jVar = this.f54665b;
        int iF1 = ((LinearLayoutManager) jVar.f54677k.getLayoutManager()).f1() - 1;
        if (iF1 >= 0) {
            Calendar calendarC = E.c(this.f54664a.f54749d.f54636a.f54732a);
            calendarC.add(2, iF1);
            jVar.e1(new v(calendarC));
        }
    }
}
