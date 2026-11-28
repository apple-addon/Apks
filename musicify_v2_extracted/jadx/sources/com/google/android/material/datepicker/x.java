package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f54747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f54748b;

    public x(y yVar, MaterialCalendarGridView materialCalendarGridView) {
        this.f54748b = yVar;
        this.f54747a = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        MaterialCalendarGridView materialCalendarGridView = this.f54747a;
        w wVarA = materialCalendarGridView.a();
        if (i10 < wVarA.b() || i10 > wVarA.d()) {
            return;
        }
        j.c cVar = this.f54748b.f54752g;
        long jLongValue = materialCalendarGridView.a().getItem(i10).longValue();
        j jVar = j.this;
        if (jVar.f54671d.f54638c.H(jLongValue)) {
            jVar.f54670c.q();
            Iterator it = jVar.f54628a.iterator();
            while (it.hasNext()) {
                ((z) it.next()).a(jVar.f54670c.X());
            }
            jVar.f54677k.getAdapter().g();
            RecyclerView recyclerView = jVar.f54676j;
            if (recyclerView != null) {
                recyclerView.getAdapter().g();
            }
        }
    }
}
