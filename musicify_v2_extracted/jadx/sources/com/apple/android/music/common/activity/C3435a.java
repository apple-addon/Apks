package com.apple.android.music.common.activity;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.lifecycle.InterfaceC2910h;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3435a implements InterfaceC2910h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3437c f41302a;

    public C3435a(C3437c c3437c) {
        this.f41302a = c3437c;
    }

    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onPause(androidx.lifecycle.C c10) {
        ViewTreeObserver viewTreeObserver;
        C3437c c3437c = this.f41302a;
        View view = c3437c.f41307c.get();
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(c3437c.f41308d);
        }
        c3437c.f41305a.getLifecycle().d(this);
    }
}
