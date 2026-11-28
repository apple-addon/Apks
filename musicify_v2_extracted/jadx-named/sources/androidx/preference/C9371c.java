package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.WeakHashMap;
import p041Bj.C0433a;
import p462W4.C7409b;
import p462W4.C7415h;
import p462W4.C7416i;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: androidx.preference.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9371c extends RecyclerView.AbstractC9405f<C7415h> {

    /* JADX INFO: renamed from: d */
    public final PreferenceGroup f33512d;

    /* JADX INFO: renamed from: e */
    public ArrayList f33513e;

    /* JADX INFO: renamed from: f */
    public ArrayList f33514f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f33515g;

    /* JADX INFO: renamed from: i */
    public final a f33517i = new a();

    /* JADX INFO: renamed from: h */
    public final Handler f33516h = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: androidx.preference.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C9371c.this.m13273z();
        }
    }

    /* JADX INFO: renamed from: androidx.preference.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final int f33519a;

        /* JADX INFO: renamed from: b */
        public final int f33520b;

        /* JADX INFO: renamed from: c */
        public final String f33521c;

        public b(Preference preference) {
            this.f33521c = preference.getClass().getName();
            this.f33519a = preference.f33434g0;
            this.f33520b = preference.f33436h0;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f33519a == bVar.f33519a && this.f33520b == bVar.f33520b && TextUtils.equals(this.f33521c, bVar.f33521c);
        }

        public final int hashCode() {
            return this.f33521c.hashCode() + ((((527 + this.f33519a) * 31) + this.f33520b) * 31);
        }
    }

    public C9371c(PreferenceGroup preferenceGroup) {
        this.f33512d = preferenceGroup;
        preferenceGroup.f33437i0 = this;
        this.f33513e = new ArrayList();
        this.f33514f = new ArrayList();
        this.f33515g = new ArrayList();
        if (preferenceGroup instanceof PreferenceScreen) {
            m13539u(((PreferenceScreen) preferenceGroup).f33458v0);
        } else {
            m13539u(true);
        }
        m13273z();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: d */
    public final int mo8627d() {
        return this.f33514f.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: e */
    public final long mo194e(int i10) {
        if (this.f33742b) {
            return m13272y(i10).mo9846n();
        }
        return -1L;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: f */
    public final int mo10768f(int i10) {
        b bVar = new b(m13272y(i10));
        ArrayList arrayList = this.f33515g;
        int iIndexOf = arrayList.indexOf(bVar);
        if (iIndexOf != -1) {
            return iIndexOf;
        }
        int size = arrayList.size();
        arrayList.add(bVar);
        return size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: l */
    public final void mo196l(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
        ColorStateList colorStateList;
        C7415h c7415h = (C7415h) abstractC9399D;
        Preference preferenceM13272y = m13272y(i10);
        View view = c7415h.f33718a;
        Drawable background = view.getBackground();
        Drawable drawable = c7415h.f25102u;
        if (background != drawable) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            view.setBackground(drawable);
        }
        TextView textView = (TextView) c7415h.m9857s(R.id.title);
        if (textView != null && (colorStateList = c7415h.f25103v) != null && !textView.getTextColors().equals(colorStateList)) {
            textView.setTextColor(colorStateList);
        }
        preferenceM13272y.mo9847v(c7415h);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: n */
    public final RecyclerView.AbstractC9399D mo197n(ViewGroup viewGroup, int i10) {
        b bVar = (b) this.f33515g.get(i10);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        TypedArray typedArrayObtainStyledAttributes = viewGroup.getContext().obtainStyledAttributes((AttributeSet) null, C7416i.f25107a);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        if (drawable == null) {
            drawable = C0433a.m810f(viewGroup.getContext(), R.drawable.list_selector_background);
        }
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = layoutInflaterFrom.inflate(bVar.f33519a, viewGroup, false);
        if (viewInflate.getBackground() == null) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            viewInflate.setBackground(drawable);
        }
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(R.id.widget_frame);
        if (viewGroup2 != null) {
            int i11 = bVar.f33520b;
            if (i11 != 0) {
                layoutInflaterFrom.inflate(i11, viewGroup2);
            } else {
                viewGroup2.setVisibility(8);
            }
        }
        return new C7415h(viewInflate);
    }

    /* JADX INFO: renamed from: w */
    public final ArrayList m13270w(PreferenceGroup preferenceGroup) {
        ArrayList arrayList = new ArrayList();
        ArrayList<Preference> arrayList2 = new ArrayList();
        int size = preferenceGroup.f33452q0.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Preference preferenceM13253I = preferenceGroup.m13253I(i11);
            if (preferenceM13253I.f33419Y) {
                int i12 = preferenceGroup.f33456u0;
                if (i12 == Integer.MAX_VALUE || i10 < i12) {
                    arrayList.add(preferenceM13253I);
                } else {
                    arrayList2.add(preferenceM13253I);
                }
                if (preferenceM13253I instanceof PreferenceGroup) {
                    PreferenceGroup preferenceGroup2 = (PreferenceGroup) preferenceM13253I;
                    if (preferenceGroup2 instanceof PreferenceScreen) {
                        continue;
                    } else {
                        if (preferenceGroup.f33456u0 != Integer.MAX_VALUE && preferenceGroup2.f33456u0 != Integer.MAX_VALUE) {
                            throw new IllegalStateException("Nesting an expandable group inside of another expandable group is not supported!");
                        }
                        for (Preference preference : m13270w(preferenceGroup2)) {
                            int i13 = preferenceGroup.f33456u0;
                            if (i13 == Integer.MAX_VALUE || i10 < i13) {
                                arrayList.add(preference);
                            } else {
                                arrayList2.add(preference);
                            }
                            i10++;
                        }
                    }
                } else {
                    i10++;
                }
            }
        }
        int i14 = preferenceGroup.f33456u0;
        if (i14 == Integer.MAX_VALUE || i10 <= i14) {
            return arrayList;
        }
        long j10 = preferenceGroup.f33425c;
        C7409b c7409b = new C7409b(preferenceGroup.f33421a);
        c7409b.f33434g0 = com.apple.android.music.R.layout.expand_button;
        Context context = c7409b.f33421a;
        Drawable drawableM810f = C0433a.m810f(context, com.apple.android.music.R.drawable.ic_arrow_down_24dp);
        if (c7409b.f33442l != drawableM810f) {
            c7409b.f33442l = drawableM810f;
            c7409b.f33440k = 0;
            c7409b.mo13226r();
        }
        c7409b.f33440k = com.apple.android.music.R.drawable.ic_arrow_down_24dp;
        String string = context.getString(com.apple.android.music.R.string.expand_button_title);
        if (!TextUtils.equals(string, c7409b.f33435h)) {
            c7409b.f33435h = string;
            c7409b.mo13226r();
        }
        if (999 != c7409b.f33433g) {
            c7409b.f33433g = 999;
            C9371c c9371c = c7409b.f33437i0;
            if (c9371c != null) {
                Handler handler = c9371c.f33516h;
                a aVar = c9371c.f33517i;
                handler.removeCallbacks(aVar);
                handler.post(aVar);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        CharSequence string2 = null;
        for (Preference preference2 : arrayList2) {
            CharSequence charSequence = preference2.f33435h;
            boolean z10 = preference2 instanceof PreferenceGroup;
            if (z10 && !TextUtils.isEmpty(charSequence)) {
                arrayList3.add((PreferenceGroup) preference2);
            }
            if (arrayList3.contains(preference2.f33441k0)) {
                if (z10) {
                    arrayList3.add((PreferenceGroup) preference2);
                }
            } else if (!TextUtils.isEmpty(charSequence)) {
                string2 = string2 == null ? charSequence : context.getString(com.apple.android.music.R.string.summary_collapsed_preference_list, string2, charSequence);
            }
        }
        if (c7409b.f33445n0 != null) {
            throw new IllegalStateException("Preference already has a SummaryProvider set.");
        }
        if (!TextUtils.equals(c7409b.f33438j, string2)) {
            c7409b.f33438j = string2;
            c7409b.mo13226r();
        }
        c7409b.f25072p0 = j10 + 1000000;
        c7409b.f33431f = new C9372d(this, preferenceGroup);
        arrayList.add(c7409b);
        return arrayList;
    }

    /* JADX INFO: renamed from: x */
    public final void m13271x(ArrayList arrayList, PreferenceGroup preferenceGroup) {
        synchronized (preferenceGroup) {
            Collections.sort(preferenceGroup.f33452q0);
        }
        int size = preferenceGroup.f33452q0.size();
        for (int i10 = 0; i10 < size; i10++) {
            Preference preferenceM13253I = preferenceGroup.m13253I(i10);
            arrayList.add(preferenceM13253I);
            b bVar = new b(preferenceM13253I);
            if (!this.f33515g.contains(bVar)) {
                this.f33515g.add(bVar);
            }
            if (preferenceM13253I instanceof PreferenceGroup) {
                PreferenceGroup preferenceGroup2 = (PreferenceGroup) preferenceM13253I;
                if (!(preferenceGroup2 instanceof PreferenceScreen)) {
                    m13271x(arrayList, preferenceGroup2);
                }
            }
            preferenceM13253I.f33437i0 = this;
        }
    }

    /* JADX INFO: renamed from: y */
    public final Preference m13272y(int i10) {
        if (i10 < 0 || i10 >= this.f33514f.size()) {
            return null;
        }
        return (Preference) this.f33514f.get(i10);
    }

    /* JADX INFO: renamed from: z */
    public final void m13273z() {
        Iterator it = this.f33513e.iterator();
        while (it.hasNext()) {
            ((Preference) it.next()).f33437i0 = null;
        }
        ArrayList arrayList = new ArrayList(this.f33513e.size());
        this.f33513e = arrayList;
        PreferenceGroup preferenceGroup = this.f33512d;
        m13271x(arrayList, preferenceGroup);
        this.f33514f = m13270w(preferenceGroup);
        m13533g();
        Iterator it2 = this.f33513e.iterator();
        while (it2.hasNext()) {
            ((Preference) it2.next()).getClass();
        }
    }
}
