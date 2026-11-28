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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G extends RecyclerView.f<a> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j<?> f54632d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends RecyclerView.D {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final TextView f54633u;

        public a(TextView textView) {
            super(textView);
            this.f54633u = textView;
        }
    }

    public G(j<?> jVar) {
        this.f54632d = jVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
        return this.f54632d.f54671d.f54641f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(RecyclerView.D d10, int i10) {
        j<?> jVar = this.f54632d;
        int i11 = jVar.f54671d.f54636a.f54734c + i10;
        String str = String.format(Locale.getDefault(), "%d", Integer.valueOf(i11));
        TextView textView = ((a) d10).f54633u;
        textView.setText(str);
        Context context = textView.getContext();
        textView.setContentDescription(E.d().get(1) == i11 ? String.format(context.getString(R.string.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i11)) : String.format(context.getString(R.string.mtrl_picker_navigate_to_year_description), Integer.valueOf(i11)));
        C4845c c4845c = jVar.f54675h;
        Calendar calendarD = E.d();
        C4844b c4844b = calendarD.get(1) == i11 ? c4845c.f54657f : c4845c.f54655d;
        Iterator<Long> it = jVar.f54670c.V().iterator();
        while (it.hasNext()) {
            calendarD.setTimeInMillis(it.next().longValue());
            if (calendarD.get(1) == i11) {
                c4844b = c4845c.f54656e;
            }
        }
        c4844b.b(textView);
        textView.setOnClickListener(new F(this, i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final RecyclerView.D n(ViewGroup viewGroup, int i10) {
        return new a((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }
}
