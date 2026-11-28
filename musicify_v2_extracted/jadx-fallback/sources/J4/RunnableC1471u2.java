package J4;

/* JADX INFO: renamed from: J4.u2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1471u2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9037c;

    public /* synthetic */ RunnableC1471u2(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f9035a = r2
            r0.f9036b = r1
            r0.f9037c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            r0 = 1
            java.lang.Object r1 = r4.f9037c
            java.lang.Object r2 = r4.f9036b
            int r4 = r4.f9035a
            switch(r4) {
                case 0: goto L2f;
                case 1: goto L27;
                default: goto La;
            }
        La:
            java.lang.String r4 = com.apple.android.music.player.fragment.PlayerMainFragment.f46629g0
            com.apple.android.music.player.fragment.PlayerMainFragment r2 = (com.apple.android.music.player.fragment.PlayerMainFragment) r2
            r2.getClass()
            Nj.G r1 = (Nj.G) r1
            boolean r4 = Nj.H.g(r1)
            if (r4 == 0) goto L24
            boolean r4 = r2.isStateSaved()
            if (r4 != 0) goto L24
            r4 = 0
            r2.j1(r4)
            goto L26
        L24:
            r2.f46647b = r0
        L26:
            return
        L27:
            Q0.a r2 = (Q0.a) r2
            android.util.LongSparseArray r1 = (android.util.LongSparseArray) r1
            Q0.a.b.a(r2, r1)
            return
        L2f:
            J4.G2 r2 = (J4.G2) r2
            J4.i4 r4 = r2.f8083g
            J4.q2$e r1 = (J4.C1452q2.e) r1
            J3.v r2 = new J3.v
            r2.<init>(r0)
            D9.o r0 = J4.i4.R3(r2)
            r2 = 7
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4.P3(r1, r3, r2, r0)
            return
    }
}
