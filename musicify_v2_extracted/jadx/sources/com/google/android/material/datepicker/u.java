package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u<S> extends A<S> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f54728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC4846d<S> f54729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C4843a f54730d;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends z<S> {
        public a() {
        }

        @Override // com.google.android.material.datepicker.z
        public final void a(S s10) {
            Iterator<z<S>> it = u.this.f54628a.iterator();
            while (it.hasNext()) {
                it.next().a(s10);
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f54728b = bundle.getInt("THEME_RES_ID_KEY");
        this.f54729c = (InterfaceC4846d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f54730d = (C4843a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.f54728b));
        InterfaceC4846d<S> interfaceC4846d = this.f54729c;
        new a();
        return interfaceC4846d.M();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f54728b);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f54729c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f54730d);
    }
}
