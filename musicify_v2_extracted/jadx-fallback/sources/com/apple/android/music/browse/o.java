package com.apple.android.music.browse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class o implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38391c;

    public /* synthetic */ o(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f38389a = r2
            r0.f38390b = r1
            r0.f38391c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r28, java.lang.Object r29) {
            r27 = this;
            r0 = r27
            int r1 = r0.f38389a
            switch(r1) {
                case 0: goto L8a;
                default: goto L7;
            }
        L7:
            r1 = r28
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r2 = r29
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r2 = r2 & 3
            r3 = 2
            if (r2 != r3) goto L23
            boolean r2 = r1.j()
            if (r2 != 0) goto L1f
            goto L23
        L1f:
            r1.I()
            goto L87
        L23:
            java.lang.Object r2 = r0.f38390b
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r2 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r2
            r3 = 0
            boolean r2 = r2.isEmptyState(r1, r3)
            java.lang.Object r0 = r0.f38391c
            android.content.Context r0 = (android.content.Context) r0
            if (r2 == 0) goto L3b
            r2 = 2132017596(0x7f1401bc, float:1.9673475E38)
            java.lang.String r0 = r0.getString(r2)
        L39:
            r2 = r0
            goto L43
        L3b:
            r2 = 2132017599(0x7f1401bf, float:1.967348E38)
            java.lang.String r0 = r0.getString(r2)
            goto L39
        L43:
            kotlin.jvm.internal.l.d(r2)
            z0.E1 r0 = Rb.n.f17010e
            java.lang.Object r0 = r1.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.l
            z1.X r22 = r0.d(r1)
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r1.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r3 = r0.l
            r0 = 1060320051(0x3f333333, float:0.7)
            long r4 = V0.C2558y.b(r3, r0)
            r25 = 0
            r26 = 131066(0x1fffa, float:1.83663E-40)
            r3 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r24 = 0
            r23 = r1
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
        L87:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L8a:
            r1 = r28
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r2 = r29
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r2 = r2 & 3
            r3 = 2
            if (r2 != r3) goto La6
            boolean r2 = r1.j()
            if (r2 != 0) goto La2
            goto La6
        La2:
            r1.I()
            goto Le4
        La6:
            z0.E1 r2 = Rb.n.f17006a
            java.lang.Object r3 = r0.f38390b
            eightbitlab.com.blurview.BlurTarget r3 = (eightbitlab.com.blurview.BlurTarget) r3
            z0.P0 r2 = r2.b(r3)
            H0.h r3 = com.apple.android.music.browse.b.f38361a
            r4 = 56
            p506z0.F.a(r2, r3, r1, r4)
            com.apple.android.music.browse.m r2 = com.apple.android.music.browse.m.f38382a
            r3 = 1593042004(0x5ef3e454, float:8.787132E18)
            r1.P(r3)
            java.lang.Object r0 = r0.f38391c
            com.apple.android.music.browse.TopChartsFragment r0 = (com.apple.android.music.browse.TopChartsFragment) r0
            boolean r3 = r1.C(r0)
            java.lang.Object r4 = r1.A()
            if (r3 != 0) goto Ld1
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r3) goto Lda
        Ld1:
            Ba.X r4 = new Ba.X
            r3 = 3
            r4.<init>(r0, r3)
            r1.t(r4)
        Lda:
            oi.l r4 = (p308oi.l) r4
            r1.J()
            r0 = 48
            r2.a(r4, r1, r0)
        Le4:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
