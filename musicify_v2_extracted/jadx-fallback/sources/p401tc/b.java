package p401tc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f76220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f76221b;

    public b(android.content.Context r1, java.util.List r2) {
            r0 = this;
            r0.<init>()
            r0.f76220a = r2
            r0.f76221b = r1
            return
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
            goto L13a
        L1f:
            tc.g r1 = p401tc.g.f76238c
            r1.getClass()
            O2.e$a<java.lang.String> r2 = p401tc.g.f76240e
            r3 = 1333953144(0x4f828278, float:4.379177E9)
            r4.z(r3)
            r3 = -534706435(0xffffffffe02106fd, float:-4.641296E19)
            r4.z(r3)
            z0.T r3 = X2.j.f25518c
            java.lang.Object r3 = r4.y(r3)
            if (r3 == 0) goto L13d
            O2.e r3 = (O2.e) r3
            r4.N()
            java.lang.Object r2 = r3.c(r2)
            r4.N()
            java.lang.String r2 = (java.lang.String) r2
            java.util.List r2 = p474x9.a2.c(r2)
            r3 = 0
            if (r2 == 0) goto L5d
            r5 = r2
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L59
            goto L5a
        L59:
            r2 = r3
        L5a:
            if (r2 == 0) goto L5d
            goto L5f
        L5d:
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r2 = r0.f76220a
        L5f:
            if (r2 == 0) goto L66
            java.util.ArrayList r1 = r1.i(r2)
            goto L67
        L66:
            r1 = r3
        L67:
            mc.O r2 = p263mc.O.f65263a
            r2.getClass()
            Qj.l0 r2 = p263mc.O.f65273k
            z0.t0 r2 = C4.f.c(r2, r4)
            z0.E1 r5 = X2.j.f25517b
            java.lang.Object r5 = r4.y(r5)
            android.content.Context r5 = (android.content.Context) r5
            r6 = 2132017652(0x7f1401f4, float:1.9673588E38)
            java.lang.String r5 = r5.getString(r6)
            java.lang.String r6 = "getString(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            r6 = 0
            if (r1 == 0) goto Lb1
            boolean r7 = r1.isEmpty()
            if (r7 == 0) goto L90
            goto Lb1
        L90:
            java.util.Iterator r7 = r1.iterator()
        L94:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto Lb1
            java.lang.Object r8 = r7.next()
            mc.G r8 = (p263mc.G) r8
            java.lang.String r8 = r8.f65223a
            java.lang.Object r9 = r2.getValue()
            mc.O$d r9 = (mc.O.d) r9
            java.lang.String r9 = r9.f65286c
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L94
            r6 = 1
        Lb1:
            if (r1 == 0) goto Lb9
            boolean r7 = r1.isEmpty()
            if (r7 == 0) goto Lbb
        Lb9:
            r1 = r5
            goto L113
        Lbb:
            r0 = -149339510(0xfffffffff719428a, float:-3.1084804E33)
            r4.P(r0)
            r0 = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = p042bi.p.A(r1, r3)
            r2.<init>(r3)
            java.util.Iterator r1 = r1.iterator()
        Ld1:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L106
            java.lang.Object r3 = r1.next()
            mc.G r3 = (p263mc.G) r3
            java.lang.String r7 = r3.f65223a
            java.lang.Object r8 = r0.getValue()
            mc.O$d r8 = (mc.O.d) r8
            java.lang.String r8 = r8.f65286c
            boolean r14 = r7.equals(r8)
            java.lang.String r10 = r3.f65223a
            com.apple.android.music.mediaapi.models.MediaEntity r13 = r3.f65226d
            mc.G r9 = new mc.G
            java.lang.String r7 = r3.f65229g
            java.lang.String r8 = r3.f65230h
            java.lang.String r11 = r3.f65224b
            java.lang.String r12 = r3.f65225c
            boolean r15 = r3.f65228f
            r16 = r7
            r17 = r8
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)
            r2.add(r9)
            goto Ld1
        L106:
            r3 = 0
            r1 = r5
            r5 = 0
            r0 = r6
            r6 = 8
            p322pc.E.a(r0, r1, r2, r3, r4, r5, r6)
            r4.J()
            goto L13a
        L113:
            r2 = -149004741(0xfffffffff71e5e3b, float:-3.2120864E33)
            r4.P(r2)
            gc.d r2 = p144gc.d.d()
            r2.getClass()
            android.content.Context r0 = r0.f76221b
            boolean r2 = p144gc.d.f(r0)
            if (r2 != 0) goto L12f
            r2 = 2132017672(0x7f140208, float:1.967363E38)
            java.lang.String r3 = r0.getString(r2)
        L12f:
            r2 = 0
            r5 = 384(0x180, float:5.38E-43)
            r0 = r6
            r6 = 0
            p322pc.E.a(r0, r1, r2, r3, r4, r5, r6)
            r4.J()
        L13a:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L13d:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type androidx.datastore.preferences.core.Preferences"
            r0.<init>(r1)
            throw r0
    }
}
