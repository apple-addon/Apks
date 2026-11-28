package p362rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f74903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f74904b;

    public b(android.content.Context r1, java.util.List r2) {
            r0 = this;
            r0.<init>()
            r0.f74903a = r2
            r0.f74904b = r1
            return
    }

    public static final boolean a(p506z0.InterfaceC7000t0 r3, p263mc.F r4) {
            java.lang.Object r0 = r3.getValue()
            mc.O$d r0 = (mc.O.d) r0
            java.lang.String r0 = r0.f65286c
            java.lang.Object r3 = r3.getValue()
            mc.O$d r3 = (mc.O.d) r3
            java.lang.String r3 = r3.f65287d
            java.lang.String r1 = r4.f65220g
            java.lang.String r4 = r4.f65214a
            boolean r2 = r4.equals(r0)
            if (r2 != 0) goto L31
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto L31
            if (r1 == 0) goto L2f
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L31
            boolean r3 = r1.equals(r0)
            if (r3 == 0) goto L2f
            goto L31
        L2f:
            r3 = 0
            return r3
        L31:
            r3 = 1
            return r3
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r19, java.lang.Integer r20) {
            r18 = this;
            r0 = r18
            r4 = r19
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            r1 = r20
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r1 = r1 & 3
            r2 = 2
            if (r1 != r2) goto L1f
            boolean r1 = r4.j()
            if (r1 != 0) goto L1a
            goto L1f
        L1a:
            r4.I()
            goto L138
        L1f:
            rc.k r1 = p362rc.k.f74939c
            r1.getClass()
            O2.e$a<java.lang.String> r2 = p362rc.k.f74941e
            r3 = 1333953144(0x4f828278, float:4.379177E9)
            r4.z(r3)
            r3 = -534706435(0xffffffffe02106fd, float:-4.641296E19)
            r4.z(r3)
            z0.T r3 = X2.j.f25518c
            java.lang.Object r3 = r4.y(r3)
            if (r3 == 0) goto L13b
            O2.e r3 = (O2.e) r3
            r4.N()
            java.lang.Object r2 = r3.c(r2)
            r4.N()
            java.lang.String r2 = (java.lang.String) r2
            java.util.List r2 = p474x9.a2.c(r2)
            if (r2 == 0) goto L5c
            r3 = r2
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L58
            goto L59
        L58:
            r2 = 0
        L59:
            if (r2 == 0) goto L5c
            goto L5e
        L5c:
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r2 = r0.f74903a
        L5e:
            java.util.ArrayList r1 = r1.j(r2)
            mc.O r2 = p263mc.O.f65263a
            r2.getClass()
            Qj.l0 r2 = p263mc.O.f65273k
            z0.t0 r2 = C4.f.c(r2, r4)
            z0.E1 r3 = X2.j.f25517b
            java.lang.Object r3 = r4.y(r3)
            android.content.Context r3 = (android.content.Context) r3
            r5 = 2132017651(0x7f1401f3, float:1.9673586E38)
            java.lang.String r3 = r3.getString(r5)
            java.lang.String r5 = "getString(...)"
            kotlin.jvm.internal.l.f(r3, r5)
            r5 = 0
            if (r1 == 0) goto La2
            boolean r6 = r1.isEmpty()
            if (r6 == 0) goto L8b
            goto La2
        L8b:
            java.util.Iterator r6 = r1.iterator()
        L8f:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto La2
            java.lang.Object r7 = r6.next()
            mc.F r7 = (p263mc.F) r7
            boolean r7 = a(r2, r7)
            if (r7 == 0) goto L8f
            r5 = 1
        La2:
            if (r1 == 0) goto Laa
            boolean r6 = r1.isEmpty()
            if (r6 == 0) goto Lac
        Laa:
            r1 = r3
            goto Lfe
        Lac:
            r0 = 1196475404(0x4750c40c, float:53444.047)
            r4.P(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r6 = 10
            int r6 = p042bi.p.A(r1, r6)
            r0.<init>(r6)
            java.util.Iterator r1 = r1.iterator()
        Lc1:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto Lec
            java.lang.Object r6 = r1.next()
            mc.F r6 = (p263mc.F) r6
            boolean r12 = a(r2, r6)
            java.lang.String r8 = r6.f65214a
            com.apple.android.music.mediaapi.models.MediaEntity r11 = r6.f65217d
            mc.F r7 = new mc.F
            java.lang.Integer r15 = r6.f65221h
            java.lang.String r9 = r6.f65222i
            r16 = r9
            java.lang.String r9 = r6.f65215b
            java.lang.String r10 = r6.f65216c
            boolean r13 = r6.f65219f
            java.lang.String r14 = r6.f65220g
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r0.add(r7)
            goto Lc1
        Lec:
            r1 = 0
            r2 = r0
            r0 = r5
            r5 = 0
            r6 = 8
            r17 = r3
            r3 = r1
            r1 = r17
            p322pc.E.a(r0, r1, r2, r3, r4, r5, r6)
            r4.J()
            goto L138
        Lfe:
            r2 = 1196805678(0x4755ce2e, float:54734.18)
            r4.P(r2)
            mc.O r2 = p263mc.O.f65263a
            r2.getClass()
            Qb.a r2 = Qb.a.f15781a
            r2.getClass()
            boolean r2 = Qb.a.h()
            android.content.Context r0 = r0.f74904b
            if (r2 != 0) goto L122
            r2 = 2132017671(0x7f140207, float:1.9673627E38)
            java.lang.String r0 = r0.getString(r2)
            kotlin.jvm.internal.l.d(r0)
        L120:
            r3 = r0
            goto L12d
        L122:
            r2 = 2132017669(0x7f140205, float:1.9673623E38)
            java.lang.String r0 = r0.getString(r2)
            kotlin.jvm.internal.l.d(r0)
            goto L120
        L12d:
            r2 = 0
            r0 = r5
            r5 = 384(0x180, float:5.38E-43)
            r6 = 0
            p322pc.E.a(r0, r1, r2, r3, r4, r5, r6)
            r4.J()
        L138:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L13b:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type androidx.datastore.preferences.core.Preferences"
            r0.<init>(r1)
            throw r0
    }
}
