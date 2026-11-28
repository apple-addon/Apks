package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38826b;

    public /* synthetic */ O(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f38825a = r2
            r0.f38826b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r3) {
            r2 = this;
            java.lang.Object r0 = r2.f38826b
            int r2 = r2.f38825a
            switch(r2) {
                case 0: goto L12;
                default: goto L7;
            }
        L7:
            androidx.fragment.app.t r0 = (androidx.fragment.app.ActivityC2871t) r0
            r2 = 2131364290(0x7f0a09c2, float:1.8348413E38)
            r3 = 4
            r1 = 0
            M9.p.d(r0, r2, r1, r3)
            return
        L12:
            com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r0 = (com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController) r0
            com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController.l(r0, r3)
            return
    }
}
