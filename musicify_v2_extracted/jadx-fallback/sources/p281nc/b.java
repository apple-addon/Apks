package p281nc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f65809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f65810b;

    public b(android.content.Context r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r0 = this;
            r0.<init>()
            r0.f65809a = r2
            r0.f65810b = r1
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
            goto L137
        L1f:
            nc.m r1 = p281nc.m.f65847c
            r1.getClass()
            O2.e$a<java.lang.String> r1 = p281nc.m.f65848d
            r2 = 1333953144(0x4f828278, float:4.379177E9)
            r4.z(r2)
            r2 = -534706435(0xffffffffe02106fd, float:-4.641296E19)
            r4.z(r2)
            z0.T r2 = X2.j.f25518c
            java.lang.Object r2 = r4.y(r2)
            if (r2 == 0) goto L13a
            O2.e r2 = (O2.e) r2
            r4.N()
            java.lang.Object r1 = r2.c(r1)
            r4.N()
            java.lang.String r1 = (java.lang.String) r1
            com.apple.android.music.mediaapi.models.MediaEntity r1 = p474x9.a2.a(r1)
            if (r1 != 0) goto L50
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r0.f65809a
        L50:
            if (r1 == 0) goto L58
            java.util.ArrayList r2 = p281nc.m.l(r1)
            if (r2 != 0) goto L5a
        L58:
            bi.x r2 = p042bi.x.f36258a
        L5a:
            mc.O r3 = p263mc.O.f65263a
            r3.getClass()
            Qj.l0 r3 = p263mc.O.f65273k
            z0.t0 r3 = C4.f.c(r3, r4)
            r5 = r2
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            boolean r6 = r5 instanceof java.util.Collection
            r7 = 0
            if (r6 == 0) goto L77
            r6 = r5
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L77
            goto L98
        L77:
            java.util.Iterator r6 = r5.iterator()
        L7b:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L98
            java.lang.Object r8 = r6.next()
            mc.o r8 = (p263mc.C5496o) r8
            java.lang.String r8 = r8.f65398a
            java.lang.Object r9 = r3.getValue()
            mc.O$d r9 = (mc.O.d) r9
            java.lang.String r9 = r9.f65287d
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L7b
            r7 = 1
        L98:
            if (r1 == 0) goto La0
            java.lang.String r6 = r1.getTitle()
            if (r6 != 0) goto La2
        La0:
            java.lang.String r6 = ""
        La2:
            if (r1 == 0) goto L100
            r0 = -1853669240(0xffffffff91834088, float:-2.0707926E-28)
            r4.P(r0)
            nc.d r0 = p281nc.d.f65817c
            r2.size()
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = p042bi.p.A(r5, r0)
            r2.<init>(r0)
            java.util.Iterator r0 = r5.iterator()
        Lbe:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lf3
            java.lang.Object r1 = r0.next()
            mc.o r1 = (p263mc.C5496o) r1
            java.lang.String r5 = r1.f65398a
            java.lang.Object r8 = r3.getValue()
            mc.O$d r8 = (mc.O.d) r8
            java.lang.String r8 = r8.f65287d
            boolean r14 = r5.equals(r8)
            java.lang.String r10 = r1.f65398a
            com.apple.android.music.mediaapi.models.MediaEntity r13 = r1.f65401d
            mc.o r9 = new mc.o
            java.lang.String r5 = r1.f65404g
            java.lang.Integer r8 = r1.f65405h
            java.lang.String r11 = r1.f65399b
            java.lang.String r12 = r1.f65400c
            boolean r15 = r1.f65403f
            r16 = r5
            r17 = r8
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)
            r2.add(r9)
            goto Lbe
        Lf3:
            r3 = 0
            r5 = 0
            r1 = r6
            r6 = 8
            r0 = r7
            p281nc.j.a(r0, r1, r2, r3, r4, r5, r6)
            r4.J()
            goto L137
        L100:
            r1 = -1853275168(0xffffffff918943e0, float:-2.165662E-28)
            r4.P(r1)
            gc.d r1 = p144gc.d.d()
            r1.getClass()
            android.content.Context r0 = r0.f65810b
            boolean r1 = p144gc.d.f(r0)
            if (r1 != 0) goto L11e
            r1 = 2132017672(0x7f140208, float:1.967363E38)
            java.lang.String r1 = r0.getString(r1)
        L11c:
            r3 = r1
            goto L120
        L11e:
            r1 = 0
            goto L11c
        L120:
            r1 = 2132017649(0x7f1401f1, float:1.9673582E38)
            java.lang.String r1 = r0.getString(r1)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            r2 = 0
            r5 = 384(0x180, float:5.38E-43)
            r6 = 0
            r0 = r7
            p281nc.j.a(r0, r1, r2, r3, r4, r5, r6)
            r4.J()
        L137:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L13a:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type androidx.datastore.preferences.core.Preferences"
            r0.<init>(r1)
            throw r0
    }
}
