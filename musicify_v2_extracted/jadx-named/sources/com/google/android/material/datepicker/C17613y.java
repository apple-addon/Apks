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
import p943x2.C24860D;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: com.google.android.material.datepicker.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17613y extends RecyclerView.AbstractC9405f<a> {

    /* JADX INFO: renamed from: d */
    public final C17589a f56206d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC17592d<?> f56207e;

    /* JADX INFO: renamed from: f */
    public final AbstractC17594f f56208f;

    /* JADX INFO: renamed from: g */
    public final C17598j.c f56209g;

    /* JADX INFO: renamed from: h */
    public final int f56210h;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends RecyclerView.AbstractC9399D {

        /* JADX INFO: renamed from: u */
        public final TextView f56211u;

        /* JADX INFO: renamed from: v */
        public final MaterialCalendarGridView f56212v;

        public a(LinearLayout linearLayout, boolean z10) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
            this.f56211u = textView;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            new C24860D(R.id.tag_accessibility_heading, Boolean.class, 0, 28).m30929c(textView, Boolean.TRUE);
            this.f56212v = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
            if (z10) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    public C17613y(ContextThemeWrapper contextThemeWrapper, InterfaceC17592d interfaceC17592d, C17589a c17589a, AbstractC17594f abstractC17594f, C17598j.c cVar) {
        C17610v c17610v = c17589a.f56091a;
        C17610v c17610v2 = c17589a.f56094d;
        if (c17610v.f56189a.compareTo(c17610v2.f56189a) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (c17610v2.f56189a.compareTo(c17589a.f56092b.f56189a) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f56210h = (contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * C17611w.f56196g) + (C17606r.m22380f1(contextThemeWrapper, android.R.attr.windowFullscreen) ? contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0);
        this.f56206d = c17589a;
        this.f56207e = interfaceC17592d;
        this.f56208f = abstractC17594f;
        this.f56209g = cVar;
        m13539u(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: d */
    public final int mo8627d() {
        return this.f56206d.f56097g;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: e */
    public final long mo194e(int i10) {
        Calendar calendarM22360c = C17586E.m22360c(this.f56206d.f56091a.f56189a);
        calendarM22360c.add(2, i10);
        calendarM22360c.set(5, 1);
        Calendar calendarM22360c2 = C17586E.m22360c(calendarM22360c);
        calendarM22360c2.get(2);
        calendarM22360c2.get(1);
        calendarM22360c2.getMaximum(7);
        calendarM22360c2.getActualMaximum(5);
        calendarM22360c2.getTimeInMillis();
        return calendarM22360c2.getTimeInMillis();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: l */
    public final void mo196l(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
        a aVar = (a) abstractC9399D;
        C17589a c17589a = this.f56206d;
        Calendar calendarM22360c = C17586E.m22360c(c17589a.f56091a.f56189a);
        calendarM22360c.add(2, i10);
        C17610v c17610v = new C17610v(calendarM22360c);
        aVar.f56211u.setText(c17610v.m22388o());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) aVar.f56212v.findViewById(R.id.month_grid);
        if (materialCalendarGridView.m22363a() == null || !c17610v.equals(materialCalendarGridView.m22363a().f56198a)) {
            C17611w c17611w = new C17611w(c17610v, this.f56207e, c17589a, this.f56208f);
            materialCalendarGridView.setNumColumns(c17610v.f56192d);
            materialCalendarGridView.setAdapter((ListAdapter) c17611w);
        } else {
            materialCalendarGridView.invalidate();
            C17611w c17611wM22363a = materialCalendarGridView.m22363a();
            Iterator<Long> it = c17611wM22363a.f56200c.iterator();
            while (it.hasNext()) {
                c17611wM22363a.m22394f(materialCalendarGridView, it.next().longValue());
            }
            InterfaceC17592d<?> interfaceC17592d = c17611wM22363a.f56199b;
            if (interfaceC17592d != null) {
                Iterator<Long> it2 = interfaceC17592d.m22374V().iterator();
                while (it2.hasNext()) {
                    c17611wM22363a.m22394f(materialCalendarGridView, it2.next().longValue());
                }
                c17611wM22363a.f56200c = interfaceC17592d.m22374V();
            }
        }
        materialCalendarGridView.setOnItemClickListener(new C17612x(this, materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: n */
    public final RecyclerView.AbstractC9399D mo197n(ViewGroup viewGroup, int i10) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!C17606r.m22380f1(viewGroup.getContext(), android.R.attr.windowFullscreen)) {
            return new a(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.C9414o(-1, this.f56210h));
        return new a(linearLayout, true);
    }
}
