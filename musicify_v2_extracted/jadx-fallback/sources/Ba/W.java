package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class W implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1059b;

    public /* synthetic */ W(X.Z r1, O.i1.a r2) {
            r0 = this;
            r2 = 4
            r0.f1058a = r2
            r0.<init>()
            r0.f1059b = r1
            return
    }

    public /* synthetic */ W(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f1058a = r2
            r0.f1059b = r1
            r0.<init>()
            return
    }

    public /* synthetic */ W(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f1058a = r2
            r0.f1059b = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r20) {
            r19 = this;
            r0 = r19
            r1 = 0
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            java.lang.String r5 = "it"
            r6 = 0
            r7 = 1
            java.lang.Object r8 = r0.f1059b
            int r0 = r0.f1058a
            switch(r0) {
                case 0: goto L3bc;
                case 1: goto L3ab;
                case 2: goto L39f;
                case 3: goto L156;
                case 4: goto L126;
                case 5: goto L103;
                case 6: goto Lf1;
                case 7: goto Ld7;
                case 8: goto Lc6;
                case 9: goto L76;
                case 10: goto L60;
                case 11: goto L4e;
                case 12: goto L3c;
                default: goto L13;
            }
        L13:
            r0 = r20
            android.content.Context r0 = (android.content.Context) r0
            java.lang.String r1 = "context"
            kotlin.jvm.internal.l.g(r0, r1)
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            r1 = 2131558511(0x7f0d006f, float:1.874234E38)
            android.view.View r0 = r0.inflate(r1, r6)
            r1 = 2131362046(0x7f0a00fe, float:1.8343862E38)
            android.view.View r1 = r0.findViewById(r1)
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            sc.k r8 = (p383sc.k) r8
            java.lang.Integer r2 = r8.f75621f
            int r2 = r2.intValue()
            r1.setImageResource(r2)
            return r0
        L3c:
            r0 = r20
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            int r1 = com.apple.android.music.profiles2.ArtistFragment.f47871f
            com.apple.android.music.profiles2.ArtistFragment r8 = (com.apple.android.music.profiles2.ArtistFragment) r8
            r8.setToolbarCollapseViewVisible(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L4e:
            r0 = r20
            z1.c r0 = (p507z1.C7015c) r0
            l0.t r8 = (p233l0.C5305t) r8
            b0.U0 r1 = r8.f63370U
            java.lang.String r0 = r0.f86347b
            boolean r2 = r8.f63371V
            p233l0.C5305t.u2(r1, r0, r2)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L60:
            r0 = r20
            m1.A r0 = (p252m1.A) r0
            kotlin.jvm.internal.l.g(r0, r5)
            long r0 = r0.a()
            long r0 = r0 & r3
            int r0 = (int) r0
            float r0 = (float) r0
            z0.q0 r8 = (p506z0.InterfaceC6995q0) r8
            r8.o(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L76:
            r0 = r20
            gk.l r0 = (gk.l) r0
            kotlin.jvm.internal.l.g(r0, r5)
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r0 = r8.getValue()
            gk.l r0 = (gk.l) r0
            boolean r1 = r0 instanceof gk.C5006d
            if (r1 == 0) goto L8c
            gk.d r0 = (gk.C5006d) r0
            goto L8d
        L8c:
            r0 = r6
        L8d:
            if (r0 == 0) goto Lc5
            java.util.List<gk.l> r0 = r0.f58903a
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L99
        L97:
            r2 = 0
            goto Lc1
        L99:
            java.util.Iterator r0 = r0.iterator()
        L9d:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L97
            java.lang.Object r1 = r0.next()
            gk.l r1 = (gk.l) r1
            java.lang.String r1 = p097e7.e.a(r1)
            if (r1 == 0) goto L9d
            e7.a$a r3 = p097e7.a.f57123b
            java.lang.String r3 = r3.getAccountClientIdentifier()
            java.lang.String r4 = "getAccountClientIdentifier(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            int r1 = r1.compareTo(r3)
            if (r1 != 0) goto L9d
            r2 = r7
        Lc1:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r2)
        Lc5:
            return r6
        Lc6:
            r0 = r20
            w1.L r0 = (p447w1.L) r0
            java.lang.String r1 = "$this$semantics"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.String r8 = (java.lang.String) r8
            p447w1.H.h(r8, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Ld7:
            r0 = r20
            com.apple.android.music.player.a r0 = (com.apple.android.music.player.C3882a) r0
            com.apple.android.music.room.BaseMediaApiRoomFragment r8 = (com.apple.android.music.room.BaseMediaApiRoomFragment) r8
            U extends com.airbnb.epoxy.r r1 = r8.f48555c
            boolean r2 = r1 instanceof ya.l
            if (r2 == 0) goto Le6
            r6 = r1
            ya.l r6 = (ya.l) r6
        Le6:
            if (r6 == 0) goto Lee
            kotlin.jvm.internal.l.d(r0)
            r6.setPlaybackState(r0)
        Lee:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Lf1:
            r0 = r20
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            if (r0 == 0) goto Lfb
            r0.toString()
            goto L100
        Lfb:
            com.apple.android.music.model.Song r8 = (com.apple.android.music.model.Song) r8
            r8.getTitle()
        L100:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L103:
            r0 = r20
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L10e
            java.util.HashMap<java.lang.String, java.lang.String> r1 = com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment.f38999x
            r0.size()
        L10e:
            com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r8 = (com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment) r8
            com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController r1 = r8.f39001b
            if (r1 == 0) goto L123
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r2 = r8.s1()
            androidx.lifecycle.H r2 = r2.getLibraryUserPlaylistWithAddToPlaylistItem()
            java.lang.Object r2 = r2.getValue()
            r1.setData(r6, r6, r0, r2)
        L123:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L126:
            r0 = r20
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            X.Z r8 = (X.Z) r8
            X.d r2 = r8.f25274b
            int r2 = r2.q()
            X.d r3 = r8.f25274b
            if (r2 == 0) goto L141
            int r1 = r3.q()
            float r1 = (float) r1
            float r1 = r0 / r1
        L141:
            int r0 = p347qi.a.b(r1)
            int r1 = r3.l()
            int r1 = r1 + r0
            int r0 = r3.k(r1)
            z0.A0 r1 = r3.f25249s
            r1.f(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L156:
            r0 = r20
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            float r0 = -r0
            int r5 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            V.Z r8 = (V.Z) r8
            if (r5 >= 0) goto L16b
            boolean r5 = r8.d()
            if (r5 == 0) goto L399
        L16b:
            int r5 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r5 <= 0) goto L177
            boolean r5 = r8.c()
            if (r5 != 0) goto L177
            goto L399
        L177:
            float r5 = r8.f23086g
            float r5 = java.lang.Math.abs(r5)
            r9 = 1056964608(0x3f000000, float:0.5)
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 > 0) goto L184
            goto L189
        L184:
            java.lang.String r5 = "entered drag with non-zero pending scroll"
            R.d.c(r5)
        L189:
            float r5 = r8.f23086g
            float r5 = r5 + r0
            r8.f23086g = r5
            float r5 = java.lang.Math.abs(r5)
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 <= 0) goto L387
            float r5 = r8.f23086g
            int r10 = p347qi.a.b(r5)
            z0.C0 r11 = r8.f23084e
            java.lang.Object r11 = r11.getValue()
            V.H r11 = (V.H) r11
            boolean r12 = r8.f23081b
            r12 = r12 ^ r7
            V.H r11 = r11.p(r10, r12)
            if (r11 == 0) goto L1b9
            V.H r12 = r8.f23082c
            if (r12 == 0) goto L1b9
            V.H r10 = r12.p(r10, r7)
            if (r10 == 0) goto L1ba
            r8.f23082c = r10
        L1b9:
            r6 = r11
        L1ba:
            r10 = 32
            V.W r11 = r8.f23094p
            V.a r12 = r8.f23080a
            if (r6 == 0) goto L2a7
            boolean r13 = r8.f23081b
            r8.f(r6, r13, r7)
            z0.t0<kotlin.Unit> r13 = r8.f23096r
            W.B0.b(r13)
            float r13 = r8.f23086g
            float r5 = r5 - r13
            boolean r13 = r8.f23088i
            if (r13 == 0) goto L387
            r12.getClass()
            java.util.List r13 = r6.h()
            java.util.Collection r13 = (java.util.Collection) r13
            boolean r13 = r13.isEmpty()
            if (r13 != 0) goto L2a3
            int r13 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r13 >= 0) goto L1e8
            r13 = r7
            goto L1e9
        L1e8:
            r13 = 0
        L1e9:
            int r14 = V.C2510a.b(r6, r13)
            int r15 = V.C2510a.a(r6, r13)
            if (r15 < 0) goto L2a3
            int r2 = r6.k()
            if (r15 >= r2) goto L2a3
            int r2 = r12.f23106a
            B0.c<W.f0$b> r15 = r12.f23107b
            if (r14 == r2) goto L22a
            if (r14 < 0) goto L22a
            boolean r2 = r12.f23108c
            if (r2 == r13) goto L217
            T[] r2 = r15.f755a
            r16 = r3
            int r3 = r15.f757c
            r4 = 0
        L20c:
            if (r4 >= r3) goto L219
            r18 = r2[r4]
            W.f0$b r18 = (W.C2640f0.b) r18
            r18.cancel()
            int r4 = r4 + r7
            goto L20c
        L217:
            r16 = r3
        L219:
            r12.f23108c = r13
            r12.f23106a = r14
            r15.o()
            java.util.ArrayList r2 = r11.a(r14)
            int r3 = r15.f757c
            r15.g(r3, r2)
            goto L22c
        L22a:
            r16 = r3
        L22c:
            if (r13 == 0) goto L277
            java.util.List r2 = r6.h()
            java.lang.Object r2 = p042bi.v.l0(r2)
            V.n r2 = (V.InterfaceC2523n) r2
            O.D0 r3 = r6.a()
            O.D0 r4 = O.D0.Vertical
            if (r3 != r4) goto L248
            long r3 = r2.a()
            long r3 = r3 & r16
        L246:
            int r3 = (int) r3
            goto L24e
        L248:
            long r3 = r2.a()
            long r3 = r3 >> r10
            goto L246
        L24e:
            int r4 = r6.l()
            O.D0 r10 = r6.a()
            int r2 = Ji.e.f(r2, r10)
            int r2 = r2 + r3
            int r2 = r2 + r4
            int r3 = r6.i()
            int r2 = r2 - r3
            float r2 = (float) r2
            float r3 = -r5
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 >= 0) goto L2a3
            T[] r2 = r15.f755a
            int r3 = r15.f757c
            r4 = 0
        L26c:
            if (r4 >= r3) goto L2a3
            r6 = r2[r4]
            W.f0$b r6 = (W.C2640f0.b) r6
            r6.c()
            int r4 = r4 + r7
            goto L26c
        L277:
            java.util.List r2 = r6.h()
            java.lang.Object r2 = p042bi.v.b0(r2)
            V.n r2 = (V.InterfaceC2523n) r2
            int r3 = r6.m()
            O.D0 r4 = r6.a()
            int r2 = Ji.e.f(r2, r4)
            int r3 = r3 - r2
            float r2 = (float) r3
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 >= 0) goto L2a3
            T[] r2 = r15.f755a
            int r3 = r15.f757c
            r4 = 0
        L298:
            if (r4 >= r3) goto L2a3
            r6 = r2[r4]
            W.f0$b r6 = (W.C2640f0.b) r6
            r6.c()
            int r4 = r4 + r7
            goto L298
        L2a3:
            r12.f23110e = r5
            goto L387
        L2a7:
            r16 = r3
            o1.E r2 = r8.f23089j
            if (r2 == 0) goto L2b0
            r2.f()
        L2b0:
            float r2 = r8.f23086g
            float r5 = r5 - r2
            V.E r2 = r8.i()
            boolean r3 = r8.f23088i
            if (r3 == 0) goto L387
            r12.getClass()
            java.util.List r3 = r2.h()
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L385
            int r3 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r3 >= 0) goto L2d0
            r3 = r7
            goto L2d1
        L2d0:
            r3 = 0
        L2d1:
            int r4 = V.C2510a.b(r2, r3)
            int r6 = V.C2510a.a(r2, r3)
            if (r6 < 0) goto L385
            int r13 = r2.k()
            if (r6 >= r13) goto L385
            int r6 = r12.f23106a
            B0.c<W.f0$b> r13 = r12.f23107b
            if (r4 == r6) goto L30d
            if (r4 < 0) goto L30d
            boolean r6 = r12.f23108c
            if (r6 == r3) goto L2fd
            T[] r6 = r13.f755a
            int r14 = r13.f757c
            r15 = 0
        L2f2:
            if (r15 >= r14) goto L2fd
            r18 = r6[r15]
            W.f0$b r18 = (W.C2640f0.b) r18
            r18.cancel()
            int r15 = r15 + r7
            goto L2f2
        L2fd:
            r12.f23108c = r3
            r12.f23106a = r4
            r13.o()
            java.util.ArrayList r4 = r11.a(r4)
            int r6 = r13.f757c
            r13.g(r6, r4)
        L30d:
            if (r3 == 0) goto L359
            java.util.List r3 = r2.h()
            java.lang.Object r3 = p042bi.v.l0(r3)
            V.n r3 = (V.InterfaceC2523n) r3
            O.D0 r4 = r2.a()
            O.D0 r6 = O.D0.Vertical
            if (r4 != r6) goto L329
            long r10 = r3.a()
            long r10 = r10 & r16
        L327:
            int r4 = (int) r10
            goto L330
        L329:
            long r14 = r3.a()
            long r10 = r14 >> r10
            goto L327
        L330:
            int r6 = r2.l()
            O.D0 r10 = r2.a()
            int r3 = Ji.e.f(r3, r10)
            int r3 = r3 + r4
            int r3 = r3 + r6
            int r2 = r2.i()
            int r3 = r3 - r2
            float r2 = (float) r3
            float r3 = -r5
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 >= 0) goto L385
            T[] r2 = r13.f755a
            int r3 = r13.f757c
            r4 = 0
        L34e:
            if (r4 >= r3) goto L385
            r6 = r2[r4]
            W.f0$b r6 = (W.C2640f0.b) r6
            r6.c()
            int r4 = r4 + r7
            goto L34e
        L359:
            java.util.List r3 = r2.h()
            java.lang.Object r3 = p042bi.v.b0(r3)
            V.n r3 = (V.InterfaceC2523n) r3
            int r4 = r2.m()
            O.D0 r2 = r2.a()
            int r2 = Ji.e.f(r3, r2)
            int r4 = r4 - r2
            float r2 = (float) r4
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 >= 0) goto L385
            T[] r2 = r13.f755a
            int r3 = r13.f757c
            r4 = 0
        L37a:
            if (r4 >= r3) goto L385
            r6 = r2[r4]
            W.f0$b r6 = (W.C2640f0.b) r6
            r6.c()
            int r4 = r4 + r7
            goto L37a
        L385:
            r12.f23110e = r5
        L387:
            float r2 = r8.f23086g
            float r2 = java.lang.Math.abs(r2)
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r2 > 0) goto L393
        L391:
            r1 = r0
            goto L399
        L393:
            float r2 = r8.f23086g
            float r0 = r0 - r2
            r8.f23086g = r1
            goto L391
        L399:
            float r0 = -r1
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
        L39f:
            r0 = r20
            H.q r0 = (H.InterfaceC1183q) r0
            java.lang.String r1 = "$this$AnimatedContent"
            kotlin.jvm.internal.l.g(r0, r1)
            H.b0 r8 = (H.C1154b0) r8
            return r8
        L3ab:
            r0 = r20
            Y5.b$b$b r0 = (Y5.b.AbstractC0289b.C0290b) r0
            kotlin.jvm.internal.l.g(r0, r5)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            z0.t0 r8 = (p506z0.InterfaceC7000t0) r8
            r8.setValue(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L3bc:
            r0 = r20
            V0.M r0 = (V0.M) r0
            java.lang.String r1 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r0, r1)
            z0.D1 r8 = (p506z0.D1) r8
            java.lang.Object r1 = r8.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            r0.r(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
