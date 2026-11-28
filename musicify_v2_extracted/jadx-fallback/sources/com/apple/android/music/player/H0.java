package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class H0 implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45961a;

    public /* synthetic */ H0(int r1) {
            r0 = this;
            r0.f45961a = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r3) {
            r2 = this;
            int r2 = r2.f45961a
            switch(r2) {
                case 0: goto L6;
                default: goto L5;
            }
        L5:
            return
        L6:
            com.apple.android.music.player.L0 r2 = com.apple.android.music.player.L0.f45981a
            r2.getClass()
            J4.x r2 = p182ia.a.f59746f
            if (r2 == 0) goto L1b
            J4.r4 r3 = new J4.r4
            android.os.Bundle r0 = android.os.Bundle.EMPTY
            java.lang.String r1 = "com.apple.android.music.playback.action.ACTION_CLEAR_QUEUE_SECTION"
            r3.<init>(r1, r0)
            r2.q0(r3, r0)
        L1b:
            return
    }
}
