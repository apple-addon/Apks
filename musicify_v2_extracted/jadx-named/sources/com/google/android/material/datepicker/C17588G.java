package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.material.datepicker.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17588G extends RecyclerView.AbstractC9405f<a> {

    /* JADX INFO: renamed from: d */
    public final C17598j<?> f56087d;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.G$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends RecyclerView.AbstractC9399D {

        /* JADX INFO: renamed from: u */
        public final TextView f56088u;

        public a(TextView textView) {
            super(textView);
            this.f56088u = textView;
        }
    }

    public C17588G(C17598j<?> c17598j) {
        this.f56087d = c17598j;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: d */
    public final int mo8627d() {
        return this.f56087d.f56126d.f56096f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: l */
    public final void mo196l(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
        C17598j<?> c17598j = this.f56087d;
        int i11 = c17598j.f56126d.f56091a.f56191c + i10;
        String str = String.format(Locale.getDefault(), "%d", Integer.valueOf(i11));
        TextView textView = ((a) abstractC9399D).f56088u;
        textView.setText(str);
        Context context = textView.getContext();
        textView.setContentDescription(C17586E.m22361d().get(1) == i11 ? String.format(context.getString(R.string.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i11)) : String.format(context.getString(R.string.mtrl_picker_navigate_to_year_description), Integer.valueOf(i11)));
        C17591c c17591c = c17598j.f56130h;
        Calendar calendarM22361d = C17586E.m22361d();
        C17590b c17590b = calendarM22361d.get(1) == i11 ? c17591c.f56112f : c17591c.f56110d;
        Iterator<Long> it = c17598j.f56125c.m22374V().iterator();
        while (it.hasNext()) {
            calendarM22361d.setTimeInMillis(it.next().longValue());
            if (calendarM22361d.get(1) == i11) {
                c17590b = c17591c.f56111e;
            }
        }
        c17590b.m22367b(textView);
        textView.setOnClickListener(new ViewOnClickListenerC17587F(this, i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: n */
    public final RecyclerView.AbstractC9399D mo197n(ViewGroup viewGroup, int i10) {
        return new a((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }
}
