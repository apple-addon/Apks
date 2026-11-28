package com.google.android.material.datepicker;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.apple.android.music.R;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.material.datepicker.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4849g extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f54661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f54662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f54663c;

    public C4849g() {
        Calendar calendarE = E.e(null);
        this.f54661a = calendarE;
        this.f54662b = calendarE.getMaximum(7);
        this.f54663c = calendarE.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f54662b;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i10) {
        int i11 = this.f54662b;
        if (i10 >= i11) {
            return null;
        }
        int i12 = i10 + this.f54663c;
        if (i12 > i11) {
            i12 -= i11;
        }
        return Integer.valueOf(i12);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i10) {
        return 0L;
    }

    @Override // android.widget.Adapter
    @SuppressLint({"WrongConstant"})
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        int i11 = i10 + this.f54663c;
        int i12 = this.f54662b;
        if (i11 > i12) {
            i11 -= i12;
        }
        Calendar calendar = this.f54661a;
        calendar.set(7, i11);
        textView.setText(calendar.getDisplayName(7, 4, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R.string.mtrl_picker_day_of_week_column_header), calendar.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public C4849g(int i10) {
        Calendar calendarE = E.e(null);
        this.f54661a = calendarE;
        this.f54662b = calendarE.getMaximum(7);
        this.f54663c = i10;
    }
}
