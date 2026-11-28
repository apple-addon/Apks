package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC3900d implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f46743b;

    public /* synthetic */ RunnableC3900d(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f46742a = r2
            r0.f46743b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            java.lang.Object r0 = r1.f46743b
            int r1 = r1.f46742a
            switch(r1) {
                case 0: goto Le;
                default: goto L7;
            }
        L7:
            r1 = 0
            ee.r r0 = (p104ee.r) r0
            r0.i(r1)
            return
        Le:
            com.apple.android.music.player.fragment.e r0 = (com.apple.android.music.player.fragment.AbstractC3902e) r0
            android.content.Context r1 = r0.getContext()
            if (r1 == 0) goto L22
            int r1 = com.apple.android.music.player.fragment.AbstractC3902e.f46745k0
            boolean r1 = r0.f46754h0
            if (r1 != 0) goto L22
            boolean r1 = r0.W1()
            r0.f46754h0 = r1
        L22:
            return
    }
}
