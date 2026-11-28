package Ta;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i0 implements p308oi.q<java.lang.String, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f21308a;

    public i0(boolean r1) {
            r0 = this;
            r0.<init>()
            r0.f21308a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(java.lang.String r12, p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
            r11 = this;
            r1 = r12
            java.lang.String r1 = (java.lang.String) r1
            r8 = r13
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            java.lang.Number r14 = (java.lang.Number) r14
            int r12 = r14.intValue()
            java.lang.String r13 = "message"
            kotlin.jvm.internal.l.g(r1, r13)
            r13 = r12 & 6
            r14 = 4
            if (r13 != 0) goto L20
            boolean r13 = r8.O(r1)
            if (r13 == 0) goto L1e
            r13 = r14
            goto L1f
        L1e:
            r13 = 2
        L1f:
            r12 = r12 | r13
        L20:
            r13 = r12 & 19
            r0 = 18
            if (r13 != r0) goto L31
            boolean r13 = r8.j()
            if (r13 != 0) goto L2d
            goto L31
        L2d:
            r8.I()
            goto L7f
        L31:
            boolean r5 = r11.f21308a
            if (r5 == 0) goto L39
            Ub.a r11 = Ub.a.REVEAL
        L37:
            r4 = r11
            goto L3c
        L39:
            Ub.a r11 = Ub.a.STATIC
            goto L37
        L3c:
            b0.L0 r11 = p378s7.G.b(r8)
            kotlin.Pair r13 = new kotlin.Pair
            java.lang.String r0 = "inline_music_sparkle"
            r13.<init>(r0, r11)
            java.util.Map r6 = p042bi.G.o(r13)
            r11 = 1258720009(0x4b068b09, float:8817417.0)
            r8.P(r11)
            r11 = r12 & 14
            if (r11 != r14) goto L57
            r11 = 1
            goto L58
        L57:
            r11 = 0
        L58:
            java.lang.Object r13 = r8.A()
            if (r11 != 0) goto L62
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            if (r13 != r11) goto L6b
        L62:
            Sa.s r13 = new Sa.s
            r11 = 1
            r13.<init>(r1, r11)
            r8.t(r13)
        L6b:
            r7 = r13
            oi.a r7 = (p308oi.a) r7
            r8.J()
            int r11 = r12 << 3
            r11 = r11 & 112(0x70, float:1.57E-43)
            r9 = r11 | 3072(0xc00, float:4.305E-42)
            r2 = 5
            r10 = 129(0x81, float:1.81E-43)
            r0 = 0
            r3 = 1
            p378s7.G.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L7f:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
