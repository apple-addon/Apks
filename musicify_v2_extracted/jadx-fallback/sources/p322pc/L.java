package p322pc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class L implements p308oi.q<p135g3.k, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f68385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p263mc.InterfaceC5482a f68386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f68387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f68388d;

    public L(java.lang.String r1, p263mc.InterfaceC5482a r2, java.lang.String r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.f68385a = r1
            r0.f68386b = r2
            r0.f68387c = r3
            r0.f68388d = r4
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p135g3.k r11, p506z0.InterfaceC6988n r12, java.lang.Integer r13) {
            r10 = this;
            g3.k r11 = (p135g3.k) r11
            r4 = r12
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r13 = (java.lang.Number) r13
            r13.intValue()
            java.lang.String r12 = "$this$Column"
            kotlin.jvm.internal.l.g(r11, r12)
            r11 = 1598820952(0x5f4c1258, float:1.4704912E19)
            r4.P(r11)
            z0.E1 r11 = X2.j.f25517b
            java.lang.Object r11 = r4.y(r11)
            android.content.Context r11 = (android.content.Context) r11
            android.content.res.Resources r11 = r11.getResources()
            android.content.res.Configuration r11 = r11.getConfiguration()
            float r11 = r11.fontScale
            double r11 = (double) r11
            r0 = 4608083138725491507(0x3ff3333333333333, double:1.2)
            int r11 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            r12 = 4
            if (r11 > 0) goto L4f
            java.lang.String r0 = r10.f68385a
            if (r0 != 0) goto L37
            goto L4f
        L37:
            l3.f r11 = p302oc.c.f67363h
            z0.E1 r13 = X2.j.f25520e
            java.lang.Object r13 = r4.y(r13)
            f3.a r13 = (p114f3.a) r13
            m3.a r13 = r13.f57849e
            l3.f r2 = p302oc.c.a(r11, r13, r4, r12)
            r5 = 3072(0xc00, float:4.305E-42)
            r6 = 2
            r1 = 0
            r3 = 1
            p236l3.e.a(r0, r1, r2, r3, r4, r5, r6)
        L4f:
            r4.J()
            mc.a r11 = r10.f68386b
            boolean r13 = r11.isExplicit()
            java.lang.String r0 = ""
            if (r13 == 0) goto L7d
            mc.O r13 = p263mc.O.f65263a
            java.lang.String r1 = r11.getTitle()
            r13.getClass()
            android.text.SpannableString r13 = p263mc.O.b(r1)
            if (r13 == 0) goto L74
            java.lang.String r13 = r13.toString()
            if (r13 != 0) goto L72
            goto L74
        L72:
            r0 = r13
            goto L83
        L74:
            java.lang.String r11 = r11.getTitle()
            if (r11 != 0) goto L7b
            goto L83
        L7b:
            r0 = r11
            goto L83
        L7d:
            java.lang.String r11 = r11.getTitle()
            if (r11 != 0) goto L7b
        L83:
            l3.f r11 = p302oc.c.f67358c
            z0.E1 r13 = X2.j.f25520e
            java.lang.Object r1 = r4.y(r13)
            f3.a r1 = (p114f3.a) r1
            m3.a r1 = r1.f57863t
            l3.f r2 = p302oc.c.a(r11, r1, r4, r12)
            r7 = 4609434218613702656(0x3ff8000000000000, double:1.5)
            float r11 = r10.f68388d
            java.lang.String r9 = r10.f68387c
            if (r9 == 0) goto La1
            boolean r1 = Gj.A.Q(r9)
            if (r1 == 0) goto La9
        La1:
            double r5 = (double) r11
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 >= 0) goto La9
            r1 = 2
        La7:
            r3 = r1
            goto Lab
        La9:
            r1 = 1
            goto La7
        Lab:
            r1 = 0
            r5 = 0
            r6 = 2
            p236l3.e.a(r0, r1, r2, r3, r4, r5, r6)
            if (r9 == 0) goto Ld7
            boolean r0 = Gj.A.Q(r9)
            if (r0 == 0) goto Lba
            goto Ld7
        Lba:
            double r0 = (double) r11
            int r11 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r11 >= 0) goto Ld7
            l3.f r11 = p302oc.c.f67359d
            java.lang.Object r13 = r4.y(r13)
            f3.a r13 = (p114f3.a) r13
            m3.a r13 = r13.f57849e
            l3.f r2 = p302oc.c.a(r11, r13, r4, r12)
            r5 = 3072(0xc00, float:4.305E-42)
            r6 = 2
            java.lang.String r0 = r10.f68387c
            r1 = 0
            r3 = 1
            p236l3.e.a(r0, r1, r2, r3, r4, r5, r6)
        Ld7:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
