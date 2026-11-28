package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.material.datepicker.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17609u<S> extends AbstractC17582A<S> {

    /* JADX INFO: renamed from: b */
    public int f56185b;

    /* JADX INFO: renamed from: c */
    public InterfaceC17592d<S> f56186c;

    /* JADX INFO: renamed from: d */
    public C17589a f56187d;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC17614z<S> {
        public a() {
        }

        @Override // com.google.android.material.datepicker.AbstractC17614z
        /* JADX INFO: renamed from: a */
        public final void mo22384a(S s10) {
            Iterator<AbstractC17614z<S>> it = C17609u.this.f56083a.iterator();
            while (it.hasNext()) {
                it.next().mo22384a(s10);
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f56185b = bundle.getInt("THEME_RES_ID_KEY");
        this.f56186c = (InterfaceC17592d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f56187d = (C17589a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.f56185b));
        InterfaceC17592d<S> interfaceC17592d = this.f56186c;
        new a();
        return interfaceC17592d.m22370M();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f56185b);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f56186c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f56187d);
    }
}
