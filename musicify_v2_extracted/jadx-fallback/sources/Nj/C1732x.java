package Nj;

/* JADX INFO: renamed from: Nj.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1732x implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13665a;

    public /* synthetic */ C1732x(int r1) {
            r0 = this;
            r0.f13665a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r20, java.lang.Object r21) {
            r19 = this;
            r0 = r19
            int r0 = r0.f13665a
            switch(r0) {
                case 0: goto Ldb;
                case 1: goto Lce;
                case 2: goto L9d;
                default: goto L7;
            }
        L7:
            r0 = r20
            L0.w r0 = (L0.w) r0
            r1 = r21
            z1.L r1 = (p507z1.L) r1
            K1.k r2 = r1.f86281a
            long r2 = r2.a()
            V0.y r4 = new V0.y
            r4.<init>(r2)
            z1.I r2 = p507z1.H.f86263r
            java.lang.Object r5 = p507z1.H.a(r4, r2, r0)
            O1.p r3 = new O1.p
            long r6 = r1.f86282b
            r3.<init>(r6)
            z1.I r4 = p507z1.H.f86268x
            java.lang.Object r6 = p507z1.H.a(r3, r4, r0)
            D1.p r3 = D1.p.f2515b
            L0.u r3 = p507z1.H.f86259n
            D1.p r7 = r1.f86283c
            java.lang.Object r7 = p507z1.H.a(r7, r3, r0)
            L0.u r3 = p507z1.H.f86267v
            D1.n r8 = r1.f86284d
            java.lang.Object r8 = p507z1.H.a(r8, r3, r0)
            L0.u r3 = p507z1.H.w
            D1.o r9 = r1.f86285e
            java.lang.Object r9 = p507z1.H.a(r9, r3, r0)
            r3 = -1
            java.lang.Integer r10 = java.lang.Integer.valueOf(r3)
            O1.p r3 = new O1.p
            long r11 = r1.f86288h
            r3.<init>(r11)
            java.lang.Object r12 = p507z1.H.a(r3, r4, r0)
            L0.u r3 = p507z1.H.f86260o
            K1.a r4 = r1.f86289i
            java.lang.Object r13 = p507z1.H.a(r4, r3, r0)
            L0.u r3 = p507z1.H.l
            K1.l r4 = r1.f86290j
            java.lang.Object r14 = p507z1.H.a(r4, r3, r0)
            G1.c r3 = G1.c.f4537c
            L0.u r3 = p507z1.H.f86241A
            G1.c r4 = r1.f86291k
            java.lang.Object r15 = p507z1.H.a(r4, r3, r0)
            V0.y r3 = new V0.y
            r19 = r5
            long r4 = r1.l
            r3.<init>(r4)
            java.lang.Object r16 = p507z1.H.a(r3, r2, r0)
            L0.u r2 = p507z1.H.f86257k
            K1.i r3 = r1.f86292m
            java.lang.Object r17 = p507z1.H.a(r3, r2, r0)
            V0.e0 r2 = V0.e0.f23245d
            L0.u r2 = p507z1.H.f86262q
            V0.e0 r3 = r1.f86293n
            java.lang.Object r18 = p507z1.H.a(r3, r2, r0)
            java.lang.String r11 = r1.f86287g
            r5 = r19
            java.lang.Object[] r0 = new java.lang.Object[]{r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18}
            java.util.ArrayList r0 = p042bi.o.p(r0)
            return r0
        L9d:
            r0 = r20
            java.lang.Integer r0 = (java.lang.Integer) r0
            r0.intValue()
            r0 = r21
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            int r1 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            java.lang.String r1 = "mediaEntity"
            kotlin.jvm.internal.l.g(r0, r1)
            int r1 = r0.getContentType()
            java.lang.Long r0 = r0.getPersistentId()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "library-pin_item-key-type:"
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = "-pid:"
            r2.append(r1)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            return r0
        Lce:
            r0 = r20
            Z2.L r0 = (Z2.L) r0
            r1 = r21
            android.widget.RemoteViews r1 = (android.widget.RemoteViews) r1
            r0.f27660f = r1
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Ldb:
            r0 = r20
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = r21
            ei.e$a r1 = (ei.e.a) r1
            if (r0 != 0) goto Lf0
            boolean r0 = r1 instanceof Nj.InterfaceC1730w
            if (r0 == 0) goto Lee
            goto Lf0
        Lee:
            r0 = 0
            goto Lf1
        Lf0:
            r0 = 1
        Lf1:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }
}
