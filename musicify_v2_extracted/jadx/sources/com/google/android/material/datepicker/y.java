package com.google.android.material.datepicker;

import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.WeakHashMap;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends RecyclerView.f<a> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4843a f54749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC4846d<?> f54750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AbstractC4848f f54751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j.c f54752g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f54753h;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends RecyclerView.D {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final TextView f54754u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final MaterialCalendarGridView f54755v;

        public a(LinearLayout linearLayout, boolean z10) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
            this.f54754u = textView;
            WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
            new p468x2.D(R.id.tag_accessibility_heading, Boolean.class, 0, 28).c(textView, Boolean.TRUE);
            this.f54755v = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
            if (z10) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    public y(ContextThemeWrapper contextThemeWrapper, InterfaceC4846d interfaceC4846d, C4843a c4843a, AbstractC4848f abstractC4848f, j.c cVar) {
        v vVar = c4843a.f54636a;
        v vVar2 = c4843a.f54639d;
        if (vVar.f54732a.compareTo(vVar2.f54732a) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (vVar2.f54732a.compareTo(c4843a.f54637b.f54732a) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f54753h = (contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * w.f54739g) + (r.f1(contextThemeWrapper, android.R.attr.windowFullscreen) ? contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0);
        this.f54749d = c4843a;
        this.f54750e = interfaceC4846d;
        this.f54751f = abstractC4848f;
        this.f54752g = cVar;
        u(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
        return this.f54749d.f54642g;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final long e(int i10) {
        Calendar calendarC = E.c(this.f54749d.f54636a.f54732a);
        calendarC.add(2, i10);
        calendarC.set(5, 1);
        Calendar calendarC2 = E.c(calendarC);
        calendarC2.get(2);
        calendarC2.get(1);
        calendarC2.getMaximum(7);
        calendarC2.getActualMaximum(5);
        calendarC2.getTimeInMillis();
        return calendarC2.getTimeInMillis();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(RecyclerView.D d10, int i10) {
        a aVar = (a) d10;
        C4843a c4843a = this.f54749d;
        Calendar calendarC = E.c(c4843a.f54636a.f54732a);
        calendarC.add(2, i10);
        v vVar = new v(calendarC);
        aVar.f54754u.setText(vVar.o());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) aVar.f54755v.findViewById(R.id.month_grid);
        if (materialCalendarGridView.a() == null || !vVar.equals(materialCalendarGridView.a().f54741a)) {
            w wVar = new w(vVar, this.f54750e, c4843a, this.f54751f);
            materialCalendarGridView.setNumColumns(vVar.f54735d);
            materialCalendarGridView.setAdapter((ListAdapter) wVar);
        } else {
            materialCalendarGridView.invalidate();
            w wVarA = materialCalendarGridView.a();
            Iterator<Long> it = wVarA.f54743c.iterator();
            while (it.hasNext()) {
                wVarA.f(materialCalendarGridView, it.next().longValue());
            }
            InterfaceC4846d<?> interfaceC4846d = wVarA.f54742b;
            if (interfaceC4846d != null) {
                Iterator<Long> it2 = interfaceC4846d.V().iterator();
                while (it2.hasNext()) {
                    wVarA.f(materialCalendarGridView, it2.next().longValue());
                }
                wVarA.f54743c = interfaceC4846d.V();
            }
        }
        materialCalendarGridView.setOnItemClickListener(new x(this, materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final RecyclerView.D n(ViewGroup viewGroup, int i10) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!r.f1(viewGroup.getContext(), android.R.attr.windowFullscreen)) {
            return new a(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.o(-1, this.f54753h));
        return new a(linearLayout, true);
    }
}
