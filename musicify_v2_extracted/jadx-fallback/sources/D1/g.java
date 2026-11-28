package D1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2502b;

    public /* synthetic */ g(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2501a = r2
            r0.f2502b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r33) {
            r32 = this;
            r0 = r32
            r1 = 0
            r2 = 0
            java.lang.Object r3 = r0.f2502b
            int r0 = r0.f2501a
            switch(r0) {
                case 0: goto L111;
                case 1: goto L105;
                case 2: goto Le6;
                case 3: goto Lda;
                case 4: goto Lce;
                case 5: goto Lb8;
                case 6: goto La6;
                default: goto Lb;
            }
        Lb:
            r0 = r33
            java.util.List r0 = (java.util.List) r0
            o0.q r3 = (p290o0.q) r3
            o0.f r4 = r3.r2()
            z1.X r5 = r3.f66429M
            V0.C r3 = r3.f66435X
            if (r3 == 0) goto L20
            long r6 = r3.a()
            goto L22
        L20:
            long r6 = V0.C2558y.f23311i
        L22:
            r16 = 0
            r17 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r19 = 16777214(0xfffffe, float:2.3509884E-38)
            z1.X r22 = p507z1.X.e(r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19)
            O1.n r3 = r4.f66352o
            if (r3 != 0) goto L3b
        L39:
            r7 = r2
            goto L98
        L3b:
            m1.v r5 = r4.f66347i
            if (r5 != 0) goto L40
            goto L39
        L40:
            z1.c r6 = new z1.c
            java.lang.String r7 = r4.f66339a
            r6.<init>(r7)
            z1.b r7 = r4.f66348j
            if (r7 != 0) goto L4c
            goto L39
        L4c:
            z1.w r7 = r4.f66351n
            if (r7 != 0) goto L51
            goto L39
        L51:
            long r7 = r4.f66353p
            r9 = -8589934589(0xfffffffe00000003, double:NaN)
            long r30 = r7 & r9
            z1.Q r7 = new z1.Q
            z1.P r20 = new z1.P
            bi.x r23 = p042bi.x.f36258a
            int r8 = r4.f66344f
            boolean r9 = r4.f66343e
            int r10 = r4.f66342d
            D1.f$a r11 = r4.f66341c
            r28 = r3
            r27 = r5
            r21 = r6
            r24 = r8
            r25 = r9
            r26 = r10
            r29 = r11
            r20.<init>(r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r3 = r20
            r24 = r27
            r25 = r29
            z1.s r11 = new z1.s
            z1.t r20 = new z1.t
            r20.<init>(r21, r22, r23, r24, r25)
            int r15 = r4.f66344f
            int r5 = r4.f66342d
            r16 = r5
            r12 = r20
            r13 = r30
            r11.<init>(r12, r13, r15, r16)
            long r4 = r4.l
            r7.<init>(r3, r11, r4)
        L98:
            if (r7 == 0) goto L9e
            r0.add(r7)
            r2 = r7
        L9e:
            if (r2 == 0) goto La1
            r1 = 1
        La1:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        La6:
            r0 = r33
            android.view.View r0 = (android.view.View) r0
            com.apple.android.music.common.MainActivity r3 = (com.apple.android.music.common.MainActivity) r3
            androidx.drawerlayout.widget.DrawerLayout r0 = r3.f1()
            if (r0 == 0) goto Lb5
            r0.close()
        Lb5:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Lb8:
            r0 = r33
            z0.S r0 = (p506z0.S) r0
            java.util.HashMap<java.lang.String, java.lang.String> r1 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            java.lang.String r1 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r0, r1)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r3 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r3
            com.apple.android.music.metrics.c.i(r3, r2)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$f r0 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$f
            r0.<init>()
            return r0
        Lce:
            r0 = r33
            z0.S r0 = (p506z0.S) r0
            W.d0 r0 = new W.d0
            W.b0 r3 = (W.C2632b0) r3
            r0.<init>(r3, r1)
            return r0
        Lda:
            r0 = r33
            Rb.q r0 = (Rb.q) r0
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            r3.setValue(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Le6:
            r0 = r33
            o1.L0 r0 = (p291o1.L0) r0
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.foundation.layout.InsetsConsumingModifierNode"
            kotlin.jvm.internal.l.e(r0, r1)
            S.h0 r0 = (S.AbstractC2067h0) r0
            S.h0 r3 = (S.AbstractC2067h0) r3
            S.t1 r1 = r3.f18778M
            S.t1 r2 = r0.f18777L
            boolean r2 = kotlin.jvm.internal.l.c(r2, r1)
            if (r2 != 0) goto L102
            r0.f18777L = r1
            r0.s2()
        L102:
            o1.K0 r0 = p291o1.K0.SkipSubtreeAndContinueTraversal
            return r0
        L105:
            r0 = r33
            z0.S r0 = (p506z0.S) r0
            I.P0$a r0 = new I.P0$a
            I.C0 r3 = (I.C0) r3
            r0.<init>(r3)
            return r0
        L111:
            r0 = r33
            D1.x r0 = (D1.x) r0
            D1.p r6 = r0.f2530b
            D1.x r4 = new D1.x
            r5 = 0
            int r7 = r0.f2531c
            int r8 = r0.f2532d
            java.lang.Object r9 = r0.f2533e
            r4.<init>(r5, r6, r7, r8, r9)
            D1.i r3 = (D1.i) r3
            D1.A r0 = r3.b(r4)
            java.lang.Object r0 = r0.getValue()
            return r0
    }
}
