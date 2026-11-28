package p439vc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f77613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f77614b;

    public e(android.content.Context r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r0 = this;
            r0.<init>()
            r0.f77613a = r2
            r0.f77614b = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r20, java.lang.Integer r21) {
            r19 = this;
            r0 = r19
            r4 = r20
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            r1 = r21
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
            goto L153
        L1f:
            vc.q r1 = p439vc.q.f77654c
            r1.getClass()
            O2.e$a<java.lang.String> r1 = p439vc.q.f77655d
            r2 = 1333953144(0x4f828278, float:4.379177E9)
            r4.z(r2)
            r2 = -534706435(0xffffffffe02106fd, float:-4.641296E19)
            r4.z(r2)
            z0.T r2 = X2.j.f25518c
            java.lang.Object r2 = r4.y(r2)
            if (r2 == 0) goto L156
            O2.e r2 = (O2.e) r2
            r4.N()
            java.lang.Object r1 = r2.c(r1)
            r4.N()
            java.lang.String r1 = (java.lang.String) r1
            com.apple.android.music.mediaapi.models.MediaEntity r1 = p474x9.a2.a(r1)
            if (r1 != 0) goto L50
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r0.f77613a
        L50:
            boolean r2 = r1 instanceof com.apple.android.music.mediaapi.models.Recommendation
            r3 = 0
            if (r2 == 0) goto L58
            com.apple.android.music.mediaapi.models.Recommendation r1 = (com.apple.android.music.mediaapi.models.Recommendation) r1
            goto L59
        L58:
            r1 = r3
        L59:
            if (r1 == 0) goto L61
            java.util.ArrayList r2 = p439vc.q.j(r1)
            if (r2 != 0) goto L63
        L61:
            bi.x r2 = p042bi.x.f36258a
        L63:
            mc.O r5 = p263mc.O.f65263a
            r5.getClass()
            Qj.l0 r5 = p263mc.O.f65273k
            z0.t0 r5 = C4.f.c(r5, r4)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            boolean r6 = r2 instanceof java.util.Collection
            r7 = 0
            if (r6 == 0) goto L7f
            r6 = r2
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L7f
            goto La0
        L7f:
            java.util.Iterator r6 = r2.iterator()
        L83:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto La0
            java.lang.Object r8 = r6.next()
            mc.I r8 = (p263mc.I) r8
            java.lang.String r8 = r8.f65237a
            java.lang.Object r9 = r5.getValue()
            mc.O$d r9 = (mc.O.d) r9
            java.lang.String r9 = r9.f65286c
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L83
            r7 = 1
        La0:
            if (r1 == 0) goto La8
            java.lang.String r6 = r1.getTitle()
            if (r6 != 0) goto Laa
        La8:
            java.lang.String r6 = ""
        Laa:
            if (r1 == 0) goto L108
            r0 = -1895383093(0xffffffff8f06bfcb, float:-6.643648E-30)
            r4.P(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r2, r1)
            r0.<init>(r1)
            java.util.Iterator r1 = r2.iterator()
        Lc1:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lfa
            java.lang.Object r2 = r1.next()
            mc.I r2 = (p263mc.I) r2
            java.lang.String r3 = r2.f65237a
            java.lang.Object r8 = r5.getValue()
            mc.O$d r8 = (mc.O.d) r8
            java.lang.String r8 = r8.f65286c
            boolean r14 = r3.equals(r8)
            java.lang.String r10 = r2.f65237a
            com.apple.android.music.mediaapi.models.MediaEntity r13 = r2.f65240d
            mc.I r9 = new mc.I
            java.lang.String r3 = r2.f65244h
            java.lang.String r8 = r2.f65245i
            java.lang.String r11 = r2.f65238b
            java.lang.String r12 = r2.f65239c
            boolean r15 = r2.f65242f
            java.lang.String r2 = r2.f65243g
            r16 = r2
            r17 = r3
            r18 = r8
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r0.add(r9)
            goto Lc1
        Lfa:
            r3 = 0
            r5 = 0
            r1 = r6
            r6 = 8
            r2 = r0
            r0 = r7
            p439vc.k.b(r0, r1, r2, r3, r4, r5, r6)
            r4.J()
            goto L153
        L108:
            r1 = -1895034188(0xffffffff8f0c12b4, float:-6.906135E-30)
            r4.P(r1)
            gc.d r1 = p144gc.d.d()
            r1.getClass()
            android.content.Context r0 = r0.f77614b
            boolean r1 = p144gc.d.f(r0)
            mc.O r2 = p263mc.O.f65263a
            r2.getClass()
            Qb.a r2 = Qb.a.f15781a
            r2.getClass()
            boolean r2 = Qb.a.h()
            if (r1 != 0) goto L133
            r1 = 2132017672(0x7f140208, float:1.967363E38)
            java.lang.String r3 = r0.getString(r1)
            goto L13c
        L133:
            if (r2 != 0) goto L13c
            r1 = 2132017671(0x7f140207, float:1.9673627E38)
            java.lang.String r3 = r0.getString(r1)
        L13c:
            r1 = 2132017654(0x7f1401f6, float:1.9673593E38)
            java.lang.String r1 = r0.getString(r1)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            r2 = 0
            r5 = 384(0x180, float:5.38E-43)
            r6 = 0
            r0 = r7
            p439vc.k.b(r0, r1, r2, r3, r4, r5, r6)
            r4.J()
        L153:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L156:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type androidx.datastore.preferences.core.Preferences"
            r0.<init>(r1)
            throw r0
    }
}
