package p421uc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class z implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f76717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f76718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f76719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f76720d;

    public z(android.content.Context r1, java.util.ArrayList r2, p506z0.InterfaceC7000t0 r3, p506z0.InterfaceC7000t0 r4) {
            r0 = this;
            r0.<init>()
            r0.f76717a = r2
            r0.f76718b = r1
            r0.f76719c = r3
            r0.f76720d = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
            r12 = this;
            r4 = r13
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r14 = (java.lang.Number) r14
            int r13 = r14.intValue()
            r13 = r13 & 3
            r14 = 2
            if (r13 != r14) goto L1a
            boolean r13 = r4.j()
            if (r13 != 0) goto L15
            goto L1a
        L15:
            r4.I()
            goto Laf
        L1a:
            java.util.ArrayList r13 = r12.f76717a
            if (r13 == 0) goto Laf
            z0.t0 r14 = r12.f76719c
            java.lang.Object r14 = r14.getValue()
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 == 0) goto La5
            mc.E r5 = new mc.E
            z0.t0 r14 = r12.f76720d
            java.lang.Object r0 = r14.getValue()
            mc.O$d r0 = (mc.O.d) r0
            java.lang.String r0 = r0.f65286c
            if (r0 != 0) goto L4a
            java.lang.Object r0 = p042bi.v.d0(r13)
            mc.H r0 = (p263mc.H) r0
            if (r0 == 0) goto L45
            java.lang.String r0 = r0.f65231a
            goto L46
        L45:
            r0 = 0
        L46:
            if (r0 != 0) goto L4a
            java.lang.String r0 = ""
        L4a:
            r6 = r0
            java.lang.Object r0 = r14.getValue()
            mc.O$d r0 = (mc.O.d) r0
            java.lang.String r7 = r0.f65284a
            java.lang.Object r0 = r14.getValue()
            mc.O$d r0 = (mc.O.d) r0
            java.lang.String r8 = r0.f65288e
            java.lang.Object r0 = p042bi.v.b0(r13)
            mc.H r0 = (p263mc.H) r0
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r0.f65234d
            java.lang.Object r14 = r14.getValue()
            mc.O$d r14 = (mc.O.d) r14
            java.lang.String r10 = r14.f65285b
            android.content.Context r12 = r12.f76718b
            r14 = 2132017657(0x7f1401f9, float:1.9673599E38)
            java.lang.String r11 = r12.getString(r14)
            r5.<init>(r6, r7, r8, r9, r10, r11)
            java.util.List r12 = Bd.c.l(r5)
            java.util.Collection r12 = (java.util.Collection) r12
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.util.Iterator r13 = r13.iterator()
        L86:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto La1
            java.lang.Object r0 = r13.next()
            r1 = r0
            mc.H r1 = (p263mc.H) r1
            java.lang.String r1 = r1.f65231a
            java.lang.String r2 = r5.f65208a
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L86
            r14.add(r0)
            goto L86
        La1:
            java.util.ArrayList r13 = p042bi.v.u0(r14, r12)
        La5:
            r0 = r13
            H0.h r3 = p421uc.C6293a.f76580a
            r1 = 0
            r5 = 24576(0x6000, float:3.4438E-41)
            r2 = 0
            p322pc.c0.a(r0, r1, r2, r3, r4, r5)
        Laf:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
