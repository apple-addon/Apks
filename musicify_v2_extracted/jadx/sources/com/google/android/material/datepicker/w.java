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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w extends BaseAdapter {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f54739g = E.e(null).getMaximum(4);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f54740h = (E.e(null).getMaximum(7) + E.e(null).getMaximum(5)) - 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f54741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC4846d<?> f54742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Collection<Long> f54743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C4845c f54744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4843a f54745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AbstractC4848f f54746f;

    public w(v vVar, InterfaceC4846d<?> interfaceC4846d, C4843a c4843a, AbstractC4848f abstractC4848f) {
        this.f54741a = vVar;
        this.f54742b = interfaceC4846d;
        this.f54745e = c4843a;
        this.f54746f = abstractC4848f;
        this.f54743c = interfaceC4846d.V();
    }

    public final int b() {
        int firstDayOfWeek = this.f54745e.f54640e;
        v vVar = this.f54741a;
        Calendar calendar = vVar.f54732a;
        int i10 = calendar.get(7);
        if (firstDayOfWeek <= 0) {
            firstDayOfWeek = calendar.getFirstDayOfWeek();
        }
        int i11 = i10 - firstDayOfWeek;
        return i11 < 0 ? i11 + vVar.f54735d : i11;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i10) {
        if (i10 < b() || i10 > d()) {
            return null;
        }
        int iB = (i10 - b()) + 1;
        Calendar calendarC = E.c(this.f54741a.f54732a);
        calendarC.set(5, iB);
        return Long.valueOf(calendarC.getTimeInMillis());
    }

    public final int d() {
        return (b() + this.f54741a.f54736e) - 1;
    }

    public final void e(TextView textView, long j10, int i10) {
        boolean z10;
        boolean z11;
        C4844b c4844b;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        boolean z12 = false;
        boolean z13 = E.d().getTimeInMillis() == j10;
        InterfaceC4846d<?> interfaceC4846d = this.f54742b;
        Iterator<p448w2.b<Long, Long>> it = interfaceC4846d.P().iterator();
        while (true) {
            if (!it.hasNext()) {
                z10 = false;
                break;
            }
            Long l = it.next().f80194a;
            if (l != null && l.longValue() == j10) {
                z10 = true;
                break;
            }
        }
        Iterator<p448w2.b<Long, Long>> it2 = interfaceC4846d.P().iterator();
        while (true) {
            if (!it2.hasNext()) {
                z11 = false;
                break;
            }
            Long l10 = it2.next().f80195b;
            if (l10 != null && l10.longValue() == j10) {
                z11 = true;
                break;
            }
        }
        Calendar calendarD = E.d();
        Calendar calendarE = E.e(null);
        calendarE.setTimeInMillis(j10);
        String str = calendarD.get(1) == calendarE.get(1) ? E.b("MMMMEEEEd", Locale.getDefault()).format(new Date(j10)) : E.b("yMMMMEEEEd", Locale.getDefault()).format(new Date(j10));
        if (z13) {
            str = String.format(context.getString(R.string.mtrl_picker_today_description), str);
        }
        if (z10) {
            str = String.format(context.getString(R.string.mtrl_picker_start_date_description), str);
        } else if (z11) {
            str = String.format(context.getString(R.string.mtrl_picker_end_date_description), str);
        }
        textView.setContentDescription(str);
        if (this.f54745e.f54638c.H(j10)) {
            textView.setEnabled(true);
            Iterator<Long> it3 = interfaceC4846d.V().iterator();
            while (it3.hasNext()) {
                if (E.a(j10) == E.a(it3.next().longValue())) {
                    z12 = true;
                    break;
                }
            }
            textView.setSelected(z12);
            if (z12) {
                c4844b = this.f54744d.f54653b;
            } else {
                c4844b = E.d().getTimeInMillis() == j10 ? this.f54744d.f54654c : this.f54744d.f54652a;
            }
        } else {
            textView.setEnabled(false);
            c4844b = this.f54744d.f54658g;
        }
        if (this.f54746f == null || i10 == -1) {
            c4844b.b(textView);
            return;
        }
        int i11 = this.f54741a.f54734c;
        c4844b.b(textView);
        textView.setCompoundDrawables(null, null, null, null);
        textView.setContentDescription(str);
    }

    public final void f(MaterialCalendarGridView materialCalendarGridView, long j10) {
        v vVarN = v.n(j10);
        v vVar = this.f54741a;
        if (vVarN.equals(vVar)) {
            Calendar calendarC = E.c(vVar.f54732a);
            calendarC.setTimeInMillis(j10);
            int i10 = calendarC.get(5);
            e((TextView) materialCalendarGridView.getChildAt((materialCalendarGridView.a().b() + (i10 - 1)) - materialCalendarGridView.getFirstVisiblePosition()), j10, i10);
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return f54740h;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i10) {
        return i10 / this.f54741a.f54735d;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d  */
    @Override // android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        int i11;
        Context context = viewGroup.getContext();
        if (this.f54744d == null) {
            this.f54744d = new C4845c(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int iB = i10 - b();
        if (iB >= 0) {
            v vVar = this.f54741a;
            if (iB >= vVar.f54736e) {
                textView.setVisibility(8);
                textView.setEnabled(false);
                i11 = -1;
            } else {
                i11 = iB + 1;
                textView.setTag(vVar);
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
        e(textView, item.longValue(), i11);
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
