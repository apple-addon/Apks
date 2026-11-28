package com.apple.android.music.common.activity;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC3436b implements android.view.ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f41303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.activity.C3437c f41304b;

    public ViewTreeObserverOnGlobalLayoutListenerC3436b(com.apple.android.music.common.activity.C3437c r2) {
            r1 = this;
            r1.<init>()
            r1.f41304b = r2
            java.lang.ref.WeakReference<android.view.View> r2 = r2.f41307c
            java.lang.Object r2 = r2.get()
            android.view.View r2 = (android.view.View) r2
            if (r2 == 0) goto L21
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            x2.V r2 = x2.E.e.a(r2)
            if (r2 != 0) goto L18
            goto L21
        L18:
            x2.V$k r2 = r2.f82818a
            r0 = 8
            boolean r2 = r2.q(r0)
            goto L22
        L21:
            r2 = 0
        L22:
            r1.f41303a = r2
            return
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
            r3 = this;
            com.apple.android.music.common.activity.c r0 = r3.f41304b
            java.lang.ref.WeakReference<android.view.View> r1 = r0.f41307c
            java.lang.Object r1 = r1.get()
            android.view.View r1 = (android.view.View) r1
            if (r1 != 0) goto Ld
            goto L23
        Ld:
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            x2.V r1 = x2.E.e.a(r1)
            if (r1 != 0) goto L17
            r1 = 0
            goto L1f
        L17:
            x2.V$k r1 = r1.f82818a
            r2 = 8
            boolean r1 = r1.q(r2)
        L1f:
            boolean r2 = r3.f41303a
            if (r1 != r2) goto L24
        L23:
            return
        L24:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            oi.l<java.lang.Boolean, kotlin.Unit> r0 = r0.f41306b
            r0.invoke(r2)
            r3.f41303a = r1
            return
    }
}
