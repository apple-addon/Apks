package com.apple.android.music.common.fragment;

import android.content.Intent;
import android.view.MenuItem;
import android.view.ViewParent;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.common.MainActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.navigation.NavigationView;
import kotlin.jvm.internal.C19981l;
import p116F7.C1333p;
import p153H2.InterfaceC1883c;
import p298O4.C4351H;
import p382S4.C5733b;

/* JADX INFO: renamed from: com.apple.android.music.common.fragment.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11893k implements NavigationView.InterfaceC17638c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MusicContentFragment f42755a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4351H f42756b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1333p f42757c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ MainActivity f42758d;

    public /* synthetic */ C11893k(MusicContentFragment musicContentFragment, C4351H c4351h, C1333p c1333p, MainActivity mainActivity) {
        this.f42755a = musicContentFragment;
        this.f42756b = c4351h;
        this.f42757c = c1333p;
        this.f42758d = mainActivity;
    }

    /* JADX INFO: renamed from: a */
    public final void m16046a(MenuItem item) {
        NavigationView navigationViewM15795g1;
        BottomSheetBehavior<?> bottomSheetBehaviorM8293a;
        NavigationView navigationViewM15795g2;
        C19981l.m26525g(item, "item");
        Intent intent = item.getIntent();
        ViewParent parent = null;
        String action = intent != null ? intent.getAction() : null;
        MusicContentFragment musicContentFragment = this.f42755a;
        ComponentCallbacksC9028o componentCallbacksC9028o = musicContentFragment.getChildFragmentManager().f31362y;
        if (C19981l.m26521c(componentCallbacksC9028o != null ? componentCallbacksC9028o.getTag() : null, action)) {
            this.f42757c.invoke();
        } else {
            AbstractC8989G childFragmentManager = musicContentFragment.getChildFragmentManager();
            C19981l.m26524f(childFragmentManager, "getChildFragmentManager(...)");
            C9008a c9008aM16024l1 = musicContentFragment.m16024l1(item, this.f42756b, childFragmentManager);
            c9008aM16024l1.m12267c(null);
            c9008aM16024l1.m12297h(false);
            musicContentFragment.getChildFragmentManager().m12155B();
        }
        MainActivity mainActivity = this.f42758d;
        if (mainActivity != null && (navigationViewM15795g2 = mainActivity.m15795g1()) != null) {
            parent = navigationViewM15795g2.getParent();
        }
        if (parent instanceof InterfaceC1883c) {
            ((InterfaceC1883c) parent).close();
        } else {
            if (mainActivity == null || (navigationViewM15795g1 = mainActivity.m15795g1()) == null || (bottomSheetBehaviorM8293a = C5733b.m8293a(navigationViewM15795g1)) == null) {
                return;
            }
            bottomSheetBehaviorM8293a.m22239M(5);
        }
    }
}
