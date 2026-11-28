package com.apple.android.music.common.activity;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.InterfaceC9131C;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24877V;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11795c {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9131C f42497a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<Boolean, Unit> f42498b;

    /* JADX INFO: renamed from: c */
    public final WeakReference<View> f42499c;

    /* JADX INFO: renamed from: d */
    public final ViewTreeObserverOnGlobalLayoutListenerC11794b f42500d;

    /* JADX WARN: Code duplicated, block: B:8:0x0041  */
    public C11795c(InterfaceC9131C lifecycleOwner, ActivityC9033t activityC9033t, InterfaceC21233l interfaceC21233l) {
        boolean zMo31004q;
        ViewTreeObserver viewTreeObserver;
        C19981l.m26525g(lifecycleOwner, "lifecycleOwner");
        this.f42497a = lifecycleOwner;
        this.f42498b = interfaceC21233l;
        WeakReference<View> weakReference = new WeakReference<>(activityC9033t.getWindow().getDecorView());
        this.f42499c = weakReference;
        ViewTreeObserverOnGlobalLayoutListenerC11794b viewTreeObserverOnGlobalLayoutListenerC11794b = new ViewTreeObserverOnGlobalLayoutListenerC11794b(this);
        this.f42500d = viewTreeObserverOnGlobalLayoutListenerC11794b;
        C11793a c11793a = new C11793a(this);
        View view = weakReference.get();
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
        interfaceC21233l.invoke(Boolean.valueOf(zMo31004q));
        lifecycleOwner.getLifecycle().mo12769a(c11793a);
        View view2 = weakReference.get();
        if (view2 == null || (viewTreeObserver = view2.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC11794b);
    }
}
