package com.apple.android.music.commerce.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class X implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40204a;

    public /* synthetic */ X(int r1) {
            r0 = this;
            r0.f40204a = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r9) {
            r8 = this;
            int r8 = r8.f40204a
            switch(r8) {
                case 0: goto L9;
                default: goto L5;
            }
        L5:
            com.apple.android.music.download.controller.a.a()
            return
        L9:
            com.apple.android.music.utils.StoreListener$c r8 = new com.apple.android.music.utils.StoreListener$c
            r0 = 0
            r8.<init>(r0)
            com.apple.android.music.utils.StoreListener.c(r8)
            android.content.Context r1 = r9.getContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r4 = "SignIn"
            r5 = 0
            r6 = 0
            r7 = 0
            com.apple.android.music.metrics.b.t(r1, r2, r3, r4, r5, r6, r7)
            return
    }
}
