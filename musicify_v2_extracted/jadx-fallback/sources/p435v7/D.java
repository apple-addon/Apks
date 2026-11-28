package p435v7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D implements p308oi.q<S.InterfaceC2095v, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f77428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p435v7.I f77429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f77430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Aa.f f77431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f77432e;

    public D(java.lang.String r1, p435v7.I r2, boolean r3, Aa.f r4, long r5) {
            r0 = this;
            r0.<init>()
            r0.f77428a = r1
            r0.f77429b = r2
            r0.f77430c = r3
            r0.f77431d = r4
            r0.f77432e = r5
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.InterfaceC2095v r28, p506z0.InterfaceC6988n r29, java.lang.Integer r30) {
            r27 = this;
            r0 = r27
            r1 = r28
            S.v r1 = (S.InterfaceC2095v) r1
            r2 = r29
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            r3 = r30
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.String r4 = "$this$BoxWithConstraints"
            kotlin.jvm.internal.l.g(r1, r4)
            r4 = r3 & 6
            if (r4 != 0) goto L25
            boolean r4 = r2.O(r1)
            if (r4 == 0) goto L23
            r4 = 4
            goto L24
        L23:
            r4 = 2
        L24:
            r3 = r3 | r4
        L25:
            r3 = r3 & 19
            r4 = 18
            if (r3 != r4) goto L37
            boolean r3 = r2.j()
            if (r3 != 0) goto L32
            goto L37
        L32:
            r2.I()
            goto Lfc
        L37:
            r3 = -1626093855(0xffffffff9f13c6e1, float:-3.129297E-20)
            r2.P(r3)
            v7.I r3 = r0.f77429b
            r4 = 1
            z1.X r7 = P0.o.o(r3, r4, r2)
            z1.T r5 = p507z1.U.a(r2)
            long r8 = r1.c()
            int r6 = O1.a.h(r8)
            r8 = 2118291533(0x7e42904d, float:6.465487E37)
            r2.P(r8)
            java.lang.String r8 = r0.f77428a
            boolean r9 = r2.O(r8)
            boolean r10 = r2.O(r3)
            r9 = r9 | r10
            boolean r6 = r2.e(r6)
            r6 = r6 | r9
            boolean r9 = r2.O(r5)
            r6 = r6 | r9
            java.lang.Object r9 = r2.A()
            r12 = 0
            if (r6 != 0) goto L79
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r9 != r6) goto L77
            goto L79
        L77:
            r6 = r8
            goto L9e
        L79:
            long r9 = r1.c()
            int r1 = O1.a.h(r9)
            r6 = 13
            long r9 = O1.b.b(r1, r12, r6)
            r6 = r8
            r8 = 0
            r11 = 984(0x3d8, float:1.379E-42)
            z1.Q r1 = p507z1.T.a(r5, r6, r7, r8, r9, r11)
            z1.s r1 = r1.f86314b
            int r1 = r1.f86402f
            if (r1 != r4) goto L96
            goto L97
        L96:
            r4 = r12
        L97:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r4)
            r2.t(r9)
        L9e:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r1 = r9.booleanValue()
            r2.J()
            if (r1 == 0) goto Lac
        La9:
            r22 = r7
            goto Lb1
        Lac:
            z1.X r7 = P0.o.o(r3, r12, r2)
            goto La9
        Lb1:
            r2.J()
            O0.i$a r7 = O0.i.a.f14365a
            java.lang.String r1 = "com.apple.android.music:id/artist_name"
            O0.i r1 = com.apple.android.music.utils.ExtensionsKt.b(r7, r1, r2)
            boolean r3 = r0.f77430c
            if (r3 == 0) goto Lc6
            O0.i r4 = p435v7.E.f77433a
            O0.i r1 = r1.d1(r4)
        Lc6:
            if (r3 == 0) goto Lc9
            goto Ld4
        Lc9:
            Aa.f r11 = r0.f77431d
            r10 = 0
            r12 = 15
            r8 = 0
            r9 = 0
            O0.i r7 = K.U.c(r7, r8, r9, r10, r11, r12)
        Ld4:
            O0.i r3 = r1.d1(r7)
            r25 = 384(0x180, float:5.38E-43)
            r26 = 110584(0x1aff8, float:1.54961E-40)
            long r4 = r0.f77432e
            r23 = r2
            r2 = r6
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 2
            r18 = 0
            r19 = 3
            r20 = 0
            r21 = 0
            r24 = 0
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
        Lfc:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
