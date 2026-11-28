package p322pc;

/* JADX INFO: renamed from: pc.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5704h implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f68493a;

    public C5704h(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f68493a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r7 = this;
            r4 = r8
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            r8 = r8 & 3
            r9 = 2
            if (r8 != r9) goto L19
            boolean r8 = r4.j()
            if (r8 != 0) goto L15
            goto L19
        L15:
            r4.I()
            goto L54
        L19:
            z0.E1 r8 = X2.j.f25516a
            java.lang.Object r8 = r4.y(r8)
            O1.h r8 = (O1.h) r8
            long r8 = r8.f14399a
            float r8 = O1.h.b(r8)
            float r9 = p302oc.b.f67309E
            int r8 = O1.f.a(r8, r9)
            if (r8 >= 0) goto L32
            float r8 = p302oc.b.f67341j
            goto L34
        L32:
            float r8 = p302oc.b.f67310F
        L34:
            X2.s$a r9 = X2.s.a.f25535a
            X2.s r1 = p135g3.t.b(r9, r8)
            l3.f r8 = p302oc.c.f67358c
            z0.E1 r9 = X2.j.f25520e
            java.lang.Object r9 = r4.y(r9)
            f3.a r9 = (p114f3.a) r9
            m3.a r9 = r9.f57849e
            r0 = 0
            l3.f r2 = p302oc.c.a(r8, r9, r4, r0)
            r5 = 3072(0xc00, float:4.305E-42)
            r6 = 0
            java.lang.String r0 = r7.f68493a
            r3 = 2
            p236l3.e.a(r0, r1, r2, r3, r4, r5, r6)
        L54:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
