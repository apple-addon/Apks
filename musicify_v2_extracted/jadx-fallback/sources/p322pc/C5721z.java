package p322pc;

/* JADX INFO: renamed from: pc.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5721z implements p308oi.q<p135g3.k, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f68546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f68547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p263mc.InterfaceC5482a f68548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f68549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Integer f68550e;

    public C5721z(float r1, boolean r2, p263mc.InterfaceC5482a r3, float r4, java.lang.Integer r5) {
            r0 = this;
            r0.<init>()
            r0.f68546a = r1
            r0.f68547b = r2
            r0.f68548c = r3
            r0.f68549d = r4
            r0.f68550e = r5
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p135g3.k r8, p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r7 = this;
            g3.k r8 = (p135g3.k) r8
            r3 = r9
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r10 = (java.lang.Number) r10
            r10.intValue()
            java.lang.String r9 = "$this$Column"
            kotlin.jvm.internal.l.g(r8, r9)
            X2.s$a r8 = X2.s.a.f25535a
            float r9 = r7.f68546a
            X2.s r0 = p135g3.B.e(r8, r9)
            g3.a r1 = p135g3.C4987a.f58551h
            pc.y r10 = new pc.y
            mc.a r6 = r7.f68548c
            java.lang.Integer r2 = r7.f68550e
            r10.<init>(r9, r6, r2)
            r9 = -1261189320(0xffffffffb4d3c738, float:-3.9446763E-7)
            r2 = 1
            H0.h r2 = H0.i.c(r9, r2, r10, r3)
            r4 = 384(0x180, float:5.38E-43)
            r5 = 0
            p135g3.f.a(r0, r1, r2, r3, r4, r5)
            boolean r9 = r7.f68547b
            if (r9 == 0) goto L98
            float r9 = p302oc.b.f67352v
            X2.s r9 = p135g3.B.d(r8, r9)
            r10 = 0
            p135g3.D.a(r9, r3, r10)
            l3.f r9 = p302oc.c.f67361f
            z0.E1 r0 = X2.j.f25520e
            java.lang.Object r0 = r3.y(r0)
            f3.a r0 = (p114f3.a) r0
            m3.a r0 = r0.f57863t
            l3.f r2 = p302oc.c.a(r9, r0, r3, r10)
            boolean r9 = r6.isExplicit()
            java.lang.String r10 = ""
            if (r9 == 0) goto L76
            mc.O r9 = p263mc.O.f65263a
            java.lang.String r0 = r6.getTitle()
            r9.getClass()
            android.text.SpannableString r9 = p263mc.O.b(r0)
            if (r9 == 0) goto L6e
            java.lang.String r9 = r9.toString()
            if (r9 != 0) goto L6c
            goto L6e
        L6c:
            r0 = r9
            goto L7d
        L6e:
            java.lang.String r9 = r6.getTitle()
            if (r9 != 0) goto L6c
        L74:
            r0 = r10
            goto L7d
        L76:
            java.lang.String r9 = r6.getTitle()
            if (r9 != 0) goto L6c
            goto L74
        L7d:
            X2.s r8 = p135g3.B.c(r8)
            X2.s r1 = p135g3.B.g(r8)
            float r7 = r7.f68549d
            double r7 = (double) r7
            r9 = 4609434218613702656(0x3ff8000000000000, double:1.5)
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 <= 0) goto L90
            r7 = 3
            goto L91
        L90:
            r7 = 2
        L91:
            r5 = 0
            r6 = 0
            r4 = r3
            r3 = r7
            p236l3.e.a(r0, r1, r2, r3, r4, r5, r6)
        L98:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
