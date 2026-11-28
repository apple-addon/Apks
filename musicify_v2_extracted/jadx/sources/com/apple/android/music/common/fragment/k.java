package com.apple.android.music.common.fragment;

import O4.H;
import android.content.Intent;
import android.view.MenuItem;
import android.view.ViewParent;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.G;
import com.apple.android.music.common.MainActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.navigation.NavigationView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements NavigationView.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MusicContentFragment f41562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H f41563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F7.p f41564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MainActivity f41565d;

    public /* synthetic */ k(MusicContentFragment musicContentFragment, H h3, F7.p pVar, MainActivity mainActivity) {
        this.f41562a = musicContentFragment;
        this.f41563b = h3;
        this.f41564c = pVar;
        this.f41565d = mainActivity;
    }

    public final void a(MenuItem item) {
        NavigationView navigationViewG1;
        BottomSheetBehavior<?> bottomSheetBehaviorA;
        NavigationView navigationViewG2;
        kotlin.jvm.internal.l.g(item, "item");
        Intent intent = item.getIntent();
        ViewParent parent = null;
        String action = intent != null ? intent.getAction() : null;
        MusicContentFragment musicContentFragment = this.f41562a;
        ComponentCallbacksC2867o componentCallbacksC2867o = musicContentFragment.getChildFragmentManager().f30903y;
        if (kotlin.jvm.internal.l.c(componentCallbacksC2867o != null ? componentCallbacksC2867o.getTag() : null, action)) {
            this.f41564c.invoke();
        } else {
            G childFragmentManager = musicContentFragment.getChildFragmentManager();
            kotlin.jvm.internal.l.f(childFragmentManager, "getChildFragmentManager(...)");
            C2853a c2853aL1 = musicContentFragment.l1(item, this.f41563b, childFragmentManager);
            c2853aL1.c(null);
            c2853aL1.h(false);
            musicContentFragment.getChildFragmentManager().B();
        }
        MainActivity mainActivity = this.f41565d;
        if (mainActivity != null && (navigationViewG2 = mainActivity.g1()) != null) {
            parent = navigationViewG2.getParent();
        }
        if (parent instanceof H2.c) {
            ((H2.c) parent).close();
        } else {
            if (mainActivity == null || (navigationViewG1 = mainActivity.g1()) == null || (bottomSheetBehaviorA = S4.b.a(navigationViewG1)) == null) {
                return;
            }
            bottomSheetBehaviorA.M(5);
        }
    }
}
