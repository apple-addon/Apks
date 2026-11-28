package p341qc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements p308oi.q<p135g3.k, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f74194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f74195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f74196c;

    public h(java.lang.String r1, java.lang.String r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f74194a = r3
            r0.f74195b = r1
            r0.f74196c = r2
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p135g3.k r21, p506z0.InterfaceC6988n r22, java.lang.Integer r23) {
            r20 = this;
            r0 = r20
            r1 = r21
            g3.k r1 = (p135g3.k) r1
            r6 = r22
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            r2 = r23
            java.lang.Number r2 = (java.lang.Number) r2
            r2.intValue()
            java.lang.String r2 = "$this$Column"
            kotlin.jvm.internal.l.g(r1, r2)
            l3.f r4 = new l3.f
            z0.E1 r1 = X2.j.f25520e
            java.lang.Object r2 = r6.y(r1)
            f3.a r2 = (p114f3.a) r2
            m3.a r8 = r2.f57863t
            boolean r13 = r0.f74194a
            if (r13 == 0) goto L29
            long r2 = p341qc.s.f74260f
            goto L2b
        L29:
            long r2 = p341qc.s.f74259e
        L2b:
            O1.p r9 = new O1.p
            r9.<init>(r2)
            r11 = 0
            r12 = 124(0x7c, float:1.74E-43)
            r10 = 0
            r7 = r4
            r7.<init>(r8, r9, r10, r11, r12)
            X2.s$a r9 = X2.s.a.f25535a
            X2.s r3 = p135g3.B.c(r9)
            java.lang.String r2 = r0.f74195b
            r7 = 3072(0xc00, float:4.305E-42)
            r8 = 0
            r5 = 1
            p236l3.e.a(r2, r3, r4, r5, r6, r7, r8)
            java.lang.String r2 = r0.f74196c
            if (r2 == 0) goto Lf3
            boolean r2 = Gj.A.Q(r2)
            if (r2 == 0) goto L53
            goto Lf3
        L53:
            z0.E1 r2 = X2.j.f25517b
            java.lang.Object r2 = r6.y(r2)
            android.content.Context r2 = (android.content.Context) r2
            android.content.res.Resources r2 = r2.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
            float r2 = r2.fontScale
            z0.E1 r3 = X2.j.f25516a
            java.lang.Object r4 = r6.y(r3)
            O1.h r4 = (O1.h) r4
            long r4 = r4.f14399a
            float r4 = O1.h.b(r4)
            java.lang.Object r3 = r6.y(r3)
            O1.h r3 = (O1.h) r3
            long r7 = r3.f14399a
            float r3 = O1.h.c(r7)
            float r5 = p302oc.b.f67340i
            int r3 = O1.f.a(r3, r5)
            r5 = 1
            r7 = 0
            if (r3 >= 0) goto L8b
            r3 = r5
            goto L8c
        L8b:
            r3 = r7
        L8c:
            float r8 = p341qc.s.l
            float r8 = r8 * r2
            int r8 = O1.f.a(r4, r8)
            if (r8 < 0) goto L97
            r8 = r5
            goto L98
        L97:
            r8 = r7
        L98:
            float r10 = p341qc.s.f74266m
            int r4 = O1.f.a(r4, r10)
            r10 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            if (r4 >= 0) goto La9
            double r14 = (double) r2
            int r4 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            if (r4 <= 0) goto La9
            r4 = r5
            goto Laa
        La9:
            r4 = r7
        Laa:
            if (r3 == 0) goto Lb2
            double r2 = (double) r2
            int r2 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r2 <= 0) goto Lb2
            goto Lb3
        Lb2:
            r5 = r7
        Lb3:
            if (r13 == 0) goto Lb8
            if (r4 != 0) goto Lf3
            goto Lbc
        Lb8:
            if (r8 == 0) goto Lf3
            if (r5 != 0) goto Lf3
        Lbc:
            l3.f r14 = new l3.f
            java.lang.Object r1 = r6.y(r1)
            f3.a r1 = (p114f3.a) r1
            m3.a r15 = r1.f57849e
            if (r13 == 0) goto Lcb
            long r1 = p341qc.s.f74260f
            goto Lcd
        Lcb:
            long r1 = p341qc.s.f74259e
        Lcd:
            O1.p r3 = new O1.p
            r3.<init>(r1)
            r18 = 0
            r19 = 124(0x7c, float:1.74E-43)
            r17 = 0
            r16 = r3
            r14.<init>(r15, r16, r17, r18, r19)
            r7 = r9
            float r9 = p341qc.s.f74261g
            r8 = 0
            r12 = 13
            r10 = 0
            r11 = 0
            X2.s r3 = p135g3.t.d(r7, r8, r9, r10, r11, r12)
            r7 = 3072(0xc00, float:4.305E-42)
            r8 = 0
            java.lang.String r2 = r0.f74196c
            r5 = 1
            r4 = r14
            p236l3.e.a(r2, r3, r4, r5, r6, r7, r8)
        Lf3:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
