package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.material.datepicker.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17612x implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MaterialCalendarGridView f56204a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17613y f56205b;

    public C17612x(C17613y c17613y, MaterialCalendarGridView materialCalendarGridView) {
        this.f56205b = c17613y;
        this.f56204a = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        MaterialCalendarGridView materialCalendarGridView = this.f56204a;
        C17611w c17611wM22363a = materialCalendarGridView.m22363a();
        if (i10 < c17611wM22363a.m22390b() || i10 > c17611wM22363a.m22392d()) {
            return;
        }
        C17598j.c cVar = this.f56205b.f56209g;
        long jLongValue = materialCalendarGridView.m22363a().getItem(i10).longValue();
        C17598j c17598j = C17598j.this;
        if (c17598j.f56126d.f56093c.mo22365H(jLongValue)) {
            c17598j.f56125c.m22376q();
            Iterator it = c17598j.f56083a.iterator();
            while (it.hasNext()) {
                ((AbstractC17614z) it.next()).mo22384a(c17598j.f56125c.m22375X());
            }
            c17598j.f56132k.getAdapter().m13533g();
            RecyclerView recyclerView = c17598j.f56131j;
            if (recyclerView != null) {
                recyclerView.getAdapter().m13533g();
            }
        }
    }
}
