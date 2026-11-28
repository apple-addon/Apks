package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.apple.android.music.R;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import p922w2.C24287b;

/* JADX INFO: renamed from: com.google.android.material.datepicker.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17611w extends BaseAdapter {

    /* JADX INFO: renamed from: g */
    public static final int f56196g = C17586E.m22362e(null).getMaximum(4);

    /* JADX INFO: renamed from: h */
    public static final int f56197h = (C17586E.m22362e(null).getMaximum(7) + C17586E.m22362e(null).getMaximum(5)) - 1;

    /* JADX INFO: renamed from: a */
    public final C17610v f56198a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC17592d<?> f56199b;

    /* JADX INFO: renamed from: c */
    public Collection<Long> f56200c;

    /* JADX INFO: renamed from: d */
    public C17591c f56201d;

    /* JADX INFO: renamed from: e */
    public final C17589a f56202e;

    /* JADX INFO: renamed from: f */
    public final AbstractC17594f f56203f;

    public C17611w(C17610v c17610v, InterfaceC17592d<?> interfaceC17592d, C17589a c17589a, AbstractC17594f abstractC17594f) {
        this.f56198a = c17610v;
        this.f56199b = interfaceC17592d;
        this.f56202e = c17589a;
        this.f56203f = abstractC17594f;
        this.f56200c = interfaceC17592d.m22374V();
    }

    /* JADX INFO: renamed from: b */
    public final int m22390b() {
        int firstDayOfWeek = this.f56202e.f56095e;
        C17610v c17610v = this.f56198a;
        Calendar calendar = c17610v.f56189a;
        int i10 = calendar.get(7);
        if (firstDayOfWeek <= 0) {
            firstDayOfWeek = calendar.getFirstDayOfWeek();
        }
        int i11 = i10 - firstDayOfWeek;
        return i11 < 0 ? i11 + c17610v.f56192d : i11;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i10) {
        if (i10 < m22390b() || i10 > m22392d()) {
            return null;
        }
        int iM22390b = (i10 - m22390b()) + 1;
        Calendar calendarM22360c = C17586E.m22360c(this.f56198a.f56189a);
        calendarM22360c.set(5, iM22390b);
        return Long.valueOf(calendarM22360c.getTimeInMillis());
    }

    /* JADX INFO: renamed from: d */
    public final int m22392d() {
        return (m22390b() + this.f56198a.f56193e) - 1;
    }

    /* JADX INFO: renamed from: e */
    public final void m22393e(TextView textView, long j10, int i10) {
        boolean z10;
        boolean z11;
        C17590b c17590b;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        boolean z12 = false;
        boolean z13 = C17586E.m22361d().getTimeInMillis() == j10;
        InterfaceC17592d<?> interfaceC17592d = this.f56199b;
        Iterator<C24287b<Long, Long>> it = interfaceC17592d.m22372P().iterator();
        while (true) {
            if (!it.hasNext()) {
                z10 = false;
                break;
            }
            Long l = it.next().f82021a;
            if (l != null && l.longValue() == j10) {
                z10 = true;
                break;
            }
        }
        Iterator<C24287b<Long, Long>> it2 = interfaceC17592d.m22372P().iterator();
        while (true) {
            if (!it2.hasNext()) {
                z11 = false;
                break;
            }
            Long l10 = it2.next().f82022b;
            if (l10 != null && l10.longValue() == j10) {
                z11 = true;
                break;
            }
        }
        Calendar calendarM22361d = C17586E.m22361d();
        Calendar calendarM22362e = C17586E.m22362e(null);
        calendarM22362e.setTimeInMillis(j10);
        String str = calendarM22361d.get(1) == calendarM22362e.get(1) ? C17586E.m22359b("MMMMEEEEd", Locale.getDefault()).format(new Date(j10)) : C17586E.m22359b("yMMMMEEEEd", Locale.getDefault()).format(new Date(j10));
        if (z13) {
            str = String.format(context.getString(R.string.mtrl_picker_today_description), str);
        }
        if (z10) {
            str = String.format(context.getString(R.string.mtrl_picker_start_date_description), str);
        } else if (z11) {
            str = String.format(context.getString(R.string.mtrl_picker_end_date_description), str);
        }
        textView.setContentDescription(str);
        if (this.f56202e.f56093c.mo22365H(j10)) {
            textView.setEnabled(true);
            Iterator<Long> it3 = interfaceC17592d.m22374V().iterator();
            while (it3.hasNext()) {
                if (C17586E.m22358a(j10) == C17586E.m22358a(it3.next().longValue())) {
                    z12 = true;
                    break;
                }
            }
            textView.setSelected(z12);
            if (z12) {
                c17590b = this.f56201d.f56108b;
            } else {
                c17590b = C17586E.m22361d().getTimeInMillis() == j10 ? this.f56201d.f56109c : this.f56201d.f56107a;
            }
        } else {
            textView.setEnabled(false);
            c17590b = this.f56201d.f56113g;
        }
        if (this.f56203f == null || i10 == -1) {
            c17590b.m22367b(textView);
            return;
        }
        int i11 = this.f56198a.f56191c;
        c17590b.m22367b(textView);
        textView.setCompoundDrawables(null, null, null, null);
        textView.setContentDescription(str);
    }

    /* JADX INFO: renamed from: f */
    public final void m22394f(MaterialCalendarGridView materialCalendarGridView, long j10) {
        C17610v c17610vM22387n = C17610v.m22387n(j10);
        C17610v c17610v = this.f56198a;
        if (c17610vM22387n.equals(c17610v)) {
            Calendar calendarM22360c = C17586E.m22360c(c17610v.f56189a);
            calendarM22360c.setTimeInMillis(j10);
            int i10 = calendarM22360c.get(5);
            m22393e((TextView) materialCalendarGridView.getChildAt((materialCalendarGridView.m22363a().m22390b() + (i10 - 1)) - materialCalendarGridView.getFirstVisiblePosition()), j10, i10);
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return f56197h;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i10) {
        return i10 / this.f56198a.f56192d;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d  */
    @Override // android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        int i11;
        Context context = viewGroup.getContext();
        if (this.f56201d == null) {
            this.f56201d = new C17591c(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int iM22390b = i10 - m22390b();
        if (iM22390b >= 0) {
            C17610v c17610v = this.f56198a;
            if (iM22390b >= c17610v.f56193e) {
                textView.setVisibility(8);
                textView.setEnabled(false);
                i11 = -1;
            } else {
                i11 = iM22390b + 1;
                textView.setTag(c17610v);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i11)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
            i11 = -1;
        }
        Long item = getItem(i10);
        if (item == null) {
            return textView;
        }
        m22393e(textView, item.longValue(), i11);
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
