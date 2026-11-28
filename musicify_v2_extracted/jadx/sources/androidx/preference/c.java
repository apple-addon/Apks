package androidx.preference;

import W4.h;
import W4.i;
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
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends RecyclerView.f<h> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PreferenceGroup f33011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f33012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f33013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f33014g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f33016i = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f33015h = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            c.this.z();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f33018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f33019b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f33020c;

        public b(Preference preference) {
            this.f33020c = preference.getClass().getName();
            this.f33018a = preference.f32934g0;
            this.f33019b = preference.f32936h0;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f33018a == bVar.f33018a && this.f33019b == bVar.f33019b && TextUtils.equals(this.f33020c, bVar.f33020c);
        }

        public final int hashCode() {
            return this.f33020c.hashCode() + ((((527 + this.f33018a) * 31) + this.f33019b) * 31);
        }
    }

    public c(PreferenceGroup preferenceGroup) {
        this.f33011d = preferenceGroup;
        preferenceGroup.f32937i0 = this;
        this.f33012e = new ArrayList();
        this.f33013f = new ArrayList();
        this.f33014g = new ArrayList();
        if (preferenceGroup instanceof PreferenceScreen) {
            u(((PreferenceScreen) preferenceGroup).f32957v0);
        } else {
            u(true);
        }
        z();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
        return this.f33013f.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final long e(int i10) {
        if (this.f33238b) {
            return y(i10).n();
        }
        return -1L;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int f(int i10) {
        b bVar = new b(y(i10));
        ArrayList arrayList = this.f33014g;
        int iIndexOf = arrayList.indexOf(bVar);
        if (iIndexOf != -1) {
            return iIndexOf;
        }
        int size = arrayList.size();
        arrayList.add(bVar);
        return size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(RecyclerView.D d10, int i10) {
        ColorStateList colorStateList;
        h hVar = (h) d10;
        Preference preferenceY = y(i10);
        View view = hVar.f33215a;
        Drawable background = view.getBackground();
        Drawable drawable = hVar.f24774u;
        if (background != drawable) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            view.setBackground(drawable);
        }
        TextView textView = (TextView) hVar.s(R.id.title);
        if (textView != null && (colorStateList = hVar.f24775v) != null && !textView.getTextColors().equals(colorStateList)) {
            textView.setTextColor(colorStateList);
        }
        preferenceY.v(hVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final RecyclerView.D n(ViewGroup viewGroup, int i10) {
        b bVar = (b) this.f33014g.get(i10);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        TypedArray typedArrayObtainStyledAttributes = viewGroup.getContext().obtainStyledAttributes((AttributeSet) null, i.f24778a);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        if (drawable == null) {
            drawable = Bj.a.f(viewGroup.getContext(), R.drawable.list_selector_background);
        }
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = layoutInflaterFrom.inflate(bVar.f33018a, viewGroup, false);
        if (viewInflate.getBackground() == null) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            viewInflate.setBackground(drawable);
        }
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(R.id.widget_frame);
        if (viewGroup2 != null) {
            int i11 = bVar.f33019b;
            if (i11 != 0) {
                layoutInflaterFrom.inflate(i11, viewGroup2);
            } else {
                viewGroup2.setVisibility(8);
            }
        }
        return new h(viewInflate);
    }

    public final ArrayList w(PreferenceGroup preferenceGroup) {
        ArrayList arrayList = new ArrayList();
        ArrayList<Preference> arrayList2 = new ArrayList();
        int size = preferenceGroup.f32951q0.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Preference preferenceI = preferenceGroup.I(i11);
            if (preferenceI.f32919Y) {
                int i12 = preferenceGroup.f32955u0;
                if (i12 == Integer.MAX_VALUE || i10 < i12) {
                    arrayList.add(preferenceI);
                } else {
                    arrayList2.add(preferenceI);
                }
                if (preferenceI instanceof PreferenceGroup) {
                    PreferenceGroup preferenceGroup2 = (PreferenceGroup) preferenceI;
                    if (preferenceGroup2 instanceof PreferenceScreen) {
                        continue;
                    } else {
                        if (preferenceGroup.f32955u0 != Integer.MAX_VALUE && preferenceGroup2.f32955u0 != Integer.MAX_VALUE) {
                            throw new IllegalStateException("Nesting an expandable group inside of another expandable group is not supported!");
                        }
                        for (Preference preference : w(preferenceGroup2)) {
                            int i13 = preferenceGroup.f32955u0;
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
        int i14 = preferenceGroup.f32955u0;
        if (i14 == Integer.MAX_VALUE || i10 <= i14) {
            return arrayList;
        }
        long j10 = preferenceGroup.f32925c;
        W4.b bVar = new W4.b(preferenceGroup.f32921a);
        bVar.f32934g0 = com.apple.android.music.R.layout.expand_button;
        Context context = bVar.f32921a;
        Drawable drawableF = Bj.a.f(context, com.apple.android.music.R.drawable.ic_arrow_down_24dp);
        if (bVar.l != drawableF) {
            bVar.l = drawableF;
            bVar.f32940k = 0;
            bVar.r();
        }
        bVar.f32940k = com.apple.android.music.R.drawable.ic_arrow_down_24dp;
        String string = context.getString(com.apple.android.music.R.string.expand_button_title);
        if (!TextUtils.equals(string, bVar.f32935h)) {
            bVar.f32935h = string;
            bVar.r();
        }
        if (999 != bVar.f32933g) {
            bVar.f32933g = 999;
            c cVar = bVar.f32937i0;
            if (cVar != null) {
                Handler handler = cVar.f33015h;
                a aVar = cVar.f33016i;
                handler.removeCallbacks(aVar);
                handler.post(aVar);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        CharSequence string2 = null;
        for (Preference preference2 : arrayList2) {
            CharSequence charSequence = preference2.f32935h;
            boolean z10 = preference2 instanceof PreferenceGroup;
            if (z10 && !TextUtils.isEmpty(charSequence)) {
                arrayList3.add((PreferenceGroup) preference2);
            }
            if (arrayList3.contains(preference2.f32941k0)) {
                if (z10) {
                    arrayList3.add((PreferenceGroup) preference2);
                }
            } else if (!TextUtils.isEmpty(charSequence)) {
                string2 = string2 == null ? charSequence : context.getString(com.apple.android.music.R.string.summary_collapsed_preference_list, string2, charSequence);
            }
        }
        if (bVar.f32944n0 != null) {
            throw new IllegalStateException("Preference already has a SummaryProvider set.");
        }
        if (!TextUtils.equals(bVar.f32938j, string2)) {
            bVar.f32938j = string2;
            bVar.r();
        }
        bVar.f24746p0 = j10 + 1000000;
        bVar.f32931f = new d(this, preferenceGroup);
        arrayList.add(bVar);
        return arrayList;
    }

    public final void x(ArrayList arrayList, PreferenceGroup preferenceGroup) {
        synchronized (preferenceGroup) {
            Collections.sort(preferenceGroup.f32951q0);
        }
        int size = preferenceGroup.f32951q0.size();
        for (int i10 = 0; i10 < size; i10++) {
            Preference preferenceI = preferenceGroup.I(i10);
            arrayList.add(preferenceI);
            b bVar = new b(preferenceI);
            if (!this.f33014g.contains(bVar)) {
                this.f33014g.add(bVar);
            }
            if (preferenceI instanceof PreferenceGroup) {
                PreferenceGroup preferenceGroup2 = (PreferenceGroup) preferenceI;
                if (!(preferenceGroup2 instanceof PreferenceScreen)) {
                    x(arrayList, preferenceGroup2);
                }
            }
            preferenceI.f32937i0 = this;
        }
    }

    public final Preference y(int i10) {
        if (i10 < 0 || i10 >= this.f33013f.size()) {
            return null;
        }
        return (Preference) this.f33013f.get(i10);
    }

    public final void z() {
        Iterator it = this.f33012e.iterator();
        while (it.hasNext()) {
            ((Preference) it.next()).f32937i0 = null;
        }
        ArrayList arrayList = new ArrayList(this.f33012e.size());
        this.f33012e = arrayList;
        PreferenceGroup preferenceGroup = this.f33011d;
        x(arrayList, preferenceGroup);
        this.f33013f = w(preferenceGroup);
        g();
        Iterator it2 = this.f33012e.iterator();
        while (it2.hasNext()) {
            ((Preference) it2.next()).getClass();
        }
    }
}
