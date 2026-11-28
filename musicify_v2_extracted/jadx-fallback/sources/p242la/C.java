package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p242la.C5328d f63490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f63491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<U0.d> f63492c;

    public C(p242la.C5328d r1, java.lang.String r2, p506z0.InterfaceC7000t0<U0.d> r3) {
            r0 = this;
            r0.<init>()
            r0.f63490a = r1
            r0.f63491b = r2
            r0.f63492c = r3
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r21, java.lang.Integer r22) {
            r20 = this;
            r0 = r20
            r1 = 4
            r2 = 1
            r8 = r21
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            r3 = r22
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r3 = r3 & 3
            r4 = 2
            if (r3 != r4) goto L21
            boolean r3 = r8.j()
            if (r3 != 0) goto L1c
            goto L21
        L1c:
            r8.I()
            goto Lfe
        L21:
            Ba.C r3 = Ba.C.f988a
            r4 = 1327459479(0x4f1f6c97, float:2.674694E9)
            r8.P(r4)
            java.lang.Object r4 = r8.A()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r5) goto L3b
            com.apple.android.music.ui.modal.W r4 = new com.apple.android.music.ui.modal.W
            z0.t0<U0.d> r6 = r0.f63492c
            r4.<init>(r6, r2)
            r8.t(r4)
        L3b:
            oi.l r4 = (p308oi.l) r4
            r8.J()
            float r6 = p242la.I.f63563a
            r6 = 929153768(0x3761c2e8, float:1.3456425E-5)
            r8.P(r6)
            la.d r6 = r0.f63490a
            z0.t0 r7 = C4.f.j(r6, r8)
            z0.J r9 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
            java.lang.Object r9 = r8.y(r9)
            android.content.res.Resources r9 = (android.content.res.Resources) r9
            java.lang.String r0 = r0.f63491b
            if (r0 == 0) goto L5c
            r0 = r2
            goto L5d
        L5c:
            r0 = 0
        L5d:
            r10 = 534050202(0x1fd4f59a, float:9.0191806E-20)
            r8.P(r10)
            boolean r10 = r8.O(r9)
            boolean r11 = r8.c(r0)
            r10 = r10 | r11
            java.lang.Object r11 = r8.A()
            if (r10 != 0) goto L74
            if (r11 != r5) goto Lcc
        L74:
            ci.b r10 = Bd.c.i()
            java.lang.String r11 = "getString(...)"
            if (r0 == 0) goto La3
            Ba.C$d r12 = new Ba.C$d
            r0 = 2132019115(0x7f1407ab, float:1.9676556E38)
            java.lang.String r13 = r9.getString(r0)
            kotlin.jvm.internal.l.f(r13, r11)
            k8.b1 r0 = new k8.b1
            r0.<init>(r4, r2)
            Ck.D r2 = new Ck.D
            r4 = 6
            r2.<init>(r7, r4)
            r15 = 0
            r18 = 4
            r14 = 2131232226(0x7f0805e2, float:1.8080555E38)
            r16 = r0
            r17 = r2
            r12.<init>(r13, r14, r15, r16, r17, r18)
            r10.add(r12)
        La3:
            Ba.C$d r13 = new Ba.C$d
            r0 = 2132019620(0x7f1409a4, float:1.967758E38)
            java.lang.String r14 = r9.getString(r0)
            kotlin.jvm.internal.l.f(r14, r11)
            K.b r0 = new K.b
            r0.<init>(r7, r1)
            r15 = 2131231957(0x7f0804d5, float:1.808001E38)
            r19 = 12
            r16 = 0
            r17 = 0
            r18 = r0
            r13.<init>(r14, r15, r16, r17, r18, r19)
            r10.add(r13)
            ci.b r11 = Bd.c.d(r10)
            r8.t(r11)
        Lcc:
            r4 = r11
            java.util.List r4 = (java.util.List) r4
            r8.J()
            r8.J()
            r0 = 1327465313(0x4f1f8361, float:2.6761874E9)
            r8.P(r0)
            boolean r0 = r8.O(r6)
            java.lang.Object r2 = r8.A()
            if (r0 != 0) goto Le7
            if (r2 != r5) goto Lef
        Le7:
            bb.b r2 = new bb.b
            r2.<init>(r6, r1)
            r8.t(r2)
        Lef:
            r5 = r2
            oi.a r5 = (p308oi.a) r5
            r8.J()
            r9 = 24576(0x6000, float:3.4438E-41)
            r10 = 12
            r6 = 0
            r7 = 0
            r3.a(r4, r5, r6, r7, r8, r9, r10)
        Lfe:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
