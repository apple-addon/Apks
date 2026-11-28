package J4;

/* JADX INFO: renamed from: J4.t2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1466t2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9010c;

    public /* synthetic */ RunnableC1466t2(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f9008a = r2
            r0.f9009b = r1
            r0.f9010c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r19 = this;
            r0 = r19
            r1 = 1
            java.lang.Object r2 = r0.f9010c
            java.lang.Object r3 = r0.f9009b
            int r0 = r0.f9008a
            switch(r0) {
                case 0: goto Lb5;
                case 1: goto L18;
                default: goto Lc;
            }
        Lc:
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment$u r3 = (com.apple.android.music.player.fragment.PlayerLyricsViewFragment.u) r3
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r0 = r3.f46623z
            com.apple.android.music.player.i1 r0 = r0.f46570n0
            androidx.recyclerview.widget.RecyclerView$D r2 = (androidx.recyclerview.widget.RecyclerView.D) r2
            r0.H(r2)
            return
        L18:
            int r0 = J4.AbstractServiceC1423k3.f8673k
            J4.k3 r3 = (J4.AbstractServiceC1423k3) r3
            J4.o2 r5 = r3.c()
            java.util.HashMap r0 = r5.f8887h
            r8 = r2
            J4.q2 r8 = (J4.C1452q2) r8
            boolean r2 = r0.containsKey(r8)
            J4.G2 r10 = r8.f8937a
            if (r2 == 0) goto L2f
            goto Lad
        L2f:
            J4.o2$b r15 = new J4.o2$b
            J4.k3 r12 = r5.f8880a
            r15.<init>(r5, r12, r8)
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r4 = "androidx.media3.session.MediaNotificationManager"
            r2.putBoolean(r4, r1)
            J4.w4 r13 = r10.f8086j
            r12.getClass()
            r13.getClass()
            android.os.Bundle r4 = android.os.Bundle.EMPTY
            int r4 = C3.d0.f1720a
            android.os.Looper r4 = android.os.Looper.myLooper()
            if (r4 == 0) goto L53
            goto L56
        L53:
            android.os.Looper.getMainLooper()
        L56:
            android.os.Bundle r14 = new android.os.Bundle
            r14.<init>(r2)
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            r2.getClass()
            J4.D r6 = new J4.D
            r6.<init>(r2)
            J4.w4$a r4 = r13.f9097a
            boolean r4 = r4.B()
            if (r4 == 0) goto L81
            J4.e r4 = new J4.e
            F3.j$a r7 = new F3.j$a
            r7.<init>(r12)
            F3.j r9 = new F3.j
            r9.<init>(r7)
            r4.<init>(r9)
        L7e:
            r18 = r4
            goto L83
        L81:
            r4 = 0
            goto L7e
        L83:
            J4.B r11 = new J4.B
            r16 = r2
            r17 = r6
            r11.<init>(r12, r13, r14, r15, r16, r17, r18)
            android.os.Handler r4 = new android.os.Handler
            r4.<init>(r2)
            C3.e r2 = new C3.e
            r2.<init>(r6, r1, r11)
            C3.d0.S(r4, r2)
            J4.o2$a r1 = new J4.o2$a
            r1.<init>(r6)
            r0.put(r8, r1)
            J4.h2 r4 = new J4.h2
            r9 = 0
            r7 = r15
            r4.<init>(r5, r6, r7, r8, r9)
            J4.e2 r0 = r5.f8884e
            r6.o(r4, r0)
        Lad:
            J4.k3$a r0 = new J4.k3$a
            r0.<init>(r3)
            r10.w = r0
            return
        Lb5:
            J4.G2 r3 = (J4.G2) r3
            J4.i4 r0 = r3.f8083g
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            J4.q2$e r2 = (J4.C1452q2.e) r2
            r0.N3(r2, r1)
            return
    }
}
