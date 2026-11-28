package com.google.android.material.tabs;

import android.view.View;

/* JADX INFO: renamed from: com.google.android.material.tabs.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ViewOnLayoutChangeListenerC17680b implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f56642a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TabLayout.C17677i f56643b;

    public ViewOnLayoutChangeListenerC17680b(TabLayout.C17677i c17677i, View view) {
        this.f56643b = c17677i;
        this.f56642a = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        View view2 = this.f56642a;
        if (view2.getVisibility() == 0) {
            this.f56643b.m22528c(view2);
        }
    }
}
