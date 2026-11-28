package com.apple.android.music.common.activity;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.WeakHashMap;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24877V;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC11794b implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    public boolean f42495a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11795c f42496b;

    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    public ViewTreeObserverOnGlobalLayoutListenerC11794b(C11795c c11795c) {
        boolean zMo31004q;
        this.f42496b = c11795c;
        View view = c11795c.f42499c.get();
        if (view != null) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            C24877V c24877vM30948a = C24861E.e.m30948a(view);
            if (c24877vM30948a == null) {
                zMo31004q = false;
            } else {
                zMo31004q = c24877vM30948a.f84666a.mo31004q(8);
            }
        } else {
            zMo31004q = false;
        }
        this.f42495a = zMo31004q;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        C11795c c11795c = this.f42496b;
        View view = c11795c.f42499c.get();
        if (view == null) {
            return;
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24877V c24877vM30948a = C24861E.e.m30948a(view);
        boolean zMo31004q = c24877vM30948a == null ? false : c24877vM30948a.f84666a.mo31004q(8);
        if (zMo31004q == this.f42495a) {
            return;
        }
        c11795c.f42498b.invoke(Boolean.valueOf(zMo31004q));
        this.f42495a = zMo31004q;
    }
}
