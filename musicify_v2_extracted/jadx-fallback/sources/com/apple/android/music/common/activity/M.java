package com.apple.android.music.common.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M implements android.view.ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.view.View f41230a;

    public M(android.view.View r1) {
            r0 = this;
            r0.<init>()
            r0.f41230a = r1
            return
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
            r2 = this;
            android.view.View r0 = r2.f41230a
            if (r0 == 0) goto L12
            r1 = 2131364031(0x7f0a08bf, float:1.8347888E38)
            android.view.View r0 = r0.findViewById(r1)
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            r0.removeOnGlobalLayoutListener(r2)
        L12:
            return
    }
}
