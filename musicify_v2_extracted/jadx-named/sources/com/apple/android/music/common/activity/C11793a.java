package com.apple.android.music.common.activity;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9170h;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11793a implements InterfaceC9170h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C11795c f42494a;

    public C11793a(C11795c c11795c) {
        this.f42494a = c11795c;
    }

    @Override // androidx.lifecycle.InterfaceC9170h
    public final void onPause(InterfaceC9131C interfaceC9131C) {
        ViewTreeObserver viewTreeObserver;
        C11795c c11795c = this.f42494a;
        View view = c11795c.f42499c.get();
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(c11795c.f42500d);
        }
        c11795c.f42497a.getLifecycle().mo12772d(this);
    }
}
