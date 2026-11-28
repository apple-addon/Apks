package U5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f22112c;

    public /* synthetic */ P(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f22110a = r2
            r0.f22111b = r3
            r0.f22112c = r1
            r0.<init>()
            return
    }

    public /* synthetic */ P(int r2, java.lang.String r3) {
            r1 = this;
            r0 = 0
            r1.f22110a = r0
            r1.<init>()
            r1.f22112c = r2
            r1.f22111b = r3
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r12) {
            r11 = this;
            r0 = 1
            r1 = 0
            int r2 = r11.f22112c
            java.lang.Object r3 = r11.f22111b
            int r11 = r11.f22110a
            switch(r11) {
                case 0: goto La3;
                case 1: goto L58;
                default: goto Lb;
            }
        Lb:
            I.X$b r12 = (I.X.b) r12
            java.lang.String r11 = "$this$keyframes"
            kotlin.jvm.internal.l.g(r12, r11)
            com.apple.android.music.common.views.Z r3 = (com.apple.android.music.common.views.Z) r3
            com.apple.android.music.common.EmojiModel r11 = r3.f42545k
            int r11 = r11.getMScaleDurationMillis()
            r12.f6689a = r11
            com.apple.android.music.common.EmojiModel r11 = r3.f42545k
            java.util.List r0 = r11.getMDelayMillis()
            java.lang.Object r0 = r0.get(r2)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r12.f6690b = r0
            r0 = 0
            java.lang.Float r2 = java.lang.Float.valueOf(r0)
            r12.b(r1, r2)
            r1 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r2 = java.lang.Float.valueOf(r1)
            int r11 = r11.getMScaleInDurationMillis()
            r12.b(r11, r2)
            java.lang.Float r11 = java.lang.Float.valueOf(r1)
            r1 = 760(0x2f8, float:1.065E-42)
            r12.b(r1, r11)
            java.lang.Float r11 = java.lang.Float.valueOf(r0)
            r0 = 930(0x3a2, float:1.303E-42)
            r12.b(r0, r11)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L58:
            k0.a r12 = (p213k0.a) r12
            z1.W r11 = r12.f61733e
            java.lang.String r3 = (java.lang.String) r3
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r6 = 32
            if (r11 == 0) goto L72
            long r7 = r11.f86329a
            long r9 = r7 >> r6
            int r11 = (int) r9
            long r4 = r4 & r7
            int r4 = (int) r4
            p233l0.C5302r0.b(r12, r11, r4, r3)
            goto L7e
        L72:
            long r7 = r12.f61732d
            int r11 = p507z1.W.f86328c
            long r9 = r7 >> r6
            int r11 = (int) r9
            long r4 = r4 & r7
            int r4 = (int) r4
            p233l0.C5302r0.b(r12, r11, r4, r3)
        L7e:
            long r4 = r12.f61732d
            int r11 = p507z1.W.f86328c
            long r4 = r4 >> r6
            int r11 = (int) r4
            if (r2 <= 0) goto L89
            int r11 = r11 + r2
            int r11 = r11 - r0
            goto L8f
        L89:
            int r11 = r11 + r2
            int r0 = r3.length()
            int r11 = r11 - r0
        L8f:
            l0.E0 r0 = r12.f61730b
            int r0 = r0.length()
            int r11 = p425ui.j.h(r11, r1, r0)
            long r0 = Nj.C1727u0.d(r11, r11)
            r12.f(r0)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        La3:
            java.lang.String r3 = (java.lang.String) r3
            o5.a r12 = (p295o5.a) r12
            java.lang.String r11 = "_connection"
            kotlin.jvm.internal.l.g(r12, r11)
            java.lang.String r11 = "UPDATE workspec SET stop_reason=? WHERE id=?"
            o5.c r11 = r12.J0(r11)
            long r1 = (long) r2
            r11.y(r0, r1)     // Catch: java.lang.Throwable -> Lc3
            r12 = 2
            r11.J(r12, r3)     // Catch: java.lang.Throwable -> Lc3
            r11.H0()     // Catch: java.lang.Throwable -> Lc3
            r11.close()
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Lc3:
            r12 = move-exception
            r11.close()
            throw r12
    }
}
