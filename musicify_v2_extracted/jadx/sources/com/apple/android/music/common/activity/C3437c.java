package com.apple.android.music.common.activity;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.ActivityC2871t;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.Unit;
import p468x2.Q;
import p468x2.V;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3437c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.C f41305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<Boolean, Unit> f41306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference<View> f41307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC3436b f41308d;

    /* JADX WARN: Code duplicated, block: B:8:0x0041  */
    public C3437c(androidx.lifecycle.C lifecycleOwner, ActivityC2871t activityC2871t, p308oi.l lVar) {
        boolean zQ;
        ViewTreeObserver viewTreeObserver;
        kotlin.jvm.internal.l.g(lifecycleOwner, "lifecycleOwner");
        this.f41305a = lifecycleOwner;
        this.f41306b = lVar;
        WeakReference<View> weakReference = new WeakReference<>(activityC2871t.getWindow().getDecorView());
        this.f41307c = weakReference;
        ViewTreeObserverOnGlobalLayoutListenerC3436b viewTreeObserverOnGlobalLayoutListenerC3436b = new ViewTreeObserverOnGlobalLayoutListenerC3436b(this);
        this.f41308d = viewTreeObserverOnGlobalLayoutListenerC3436b;
        C3435a c3435a = new C3435a(this);
        View view = weakReference.get();
        if (view != null) {
            WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
            V vA = x2.E.e.a(view);
            if (vA == null) {
                zQ = false;
            } else {
                zQ = vA.f82818a.q(8);
            }
        } else {
            zQ = false;
        }
        lVar.invoke(Boolean.valueOf(zQ));
        lifecycleOwner.getLifecycle().a(c3435a);
        View view2 = weakReference.get();
        if (view2 == null || (viewTreeObserver = view2.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC3436b);
    }
}
