package com.apple.android.music.common.activity;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3437c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.C f41305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<java.lang.Boolean, kotlin.Unit> f41306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.ref.WeakReference<android.view.View> f41307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.apple.android.music.common.activity.ViewTreeObserverOnGlobalLayoutListenerC3436b f41308d;

    public C3437c(androidx.lifecycle.C r4, androidx.fragment.app.ActivityC2871t r5, p308oi.l r6) {
            r3 = this;
            java.lang.String r0 = "lifecycleOwner"
            kotlin.jvm.internal.l.g(r4, r0)
            r3.<init>()
            r3.f41305a = r4
            r3.f41306b = r6
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            android.view.Window r5 = r5.getWindow()
            android.view.View r5 = r5.getDecorView()
            r0.<init>(r5)
            r3.f41307c = r0
            com.apple.android.music.common.activity.b r5 = new com.apple.android.music.common.activity.b
            r5.<init>(r3)
            r3.f41308d = r5
            com.apple.android.music.common.activity.a r1 = new com.apple.android.music.common.activity.a
            r1.<init>(r3)
            java.lang.Object r3 = r0.get()
            android.view.View r3 = (android.view.View) r3
            if (r3 == 0) goto L41
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            x2.V r3 = x2.E.e.a(r3)
            if (r3 != 0) goto L38
            goto L41
        L38:
            x2.V$k r3 = r3.f82818a
            r2 = 8
            boolean r3 = r3.q(r2)
            goto L42
        L41:
            r3 = 0
        L42:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r6.invoke(r3)
            androidx.lifecycle.u r3 = r4.getLifecycle()
            r3.a(r1)
            java.lang.Object r3 = r0.get()
            android.view.View r3 = (android.view.View) r3
            if (r3 == 0) goto L61
            android.view.ViewTreeObserver r3 = r3.getViewTreeObserver()
            if (r3 == 0) goto L61
            r3.addOnGlobalLayoutListener(r5)
        L61:
            return
    }
}
