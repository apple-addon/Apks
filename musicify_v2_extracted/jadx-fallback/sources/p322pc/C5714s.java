package p322pc;

/* JADX INFO: renamed from: pc.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5714s implements p308oi.q<p135g3.k, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p263mc.InterfaceC5482a f68528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f68529b;

    public C5714s(float r1, p263mc.InterfaceC5482a r2) {
            r0 = this;
            r0.<init>()
            r0.f68528a = r2
            r0.f68529b = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p135g3.k r8, p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r7 = this;
            g3.k r8 = (p135g3.k) r8
            r4 = r9
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r10 = (java.lang.Number) r10
            r10.intValue()
            java.lang.String r9 = "$this$Column"
            kotlin.jvm.internal.l.g(r8, r9)
            mc.a r8 = r7.f68528a
            boolean r9 = r8.isExplicit()
            java.lang.String r10 = ""
            if (r9 == 0) goto L3b
            mc.O r9 = p263mc.O.f65263a
            java.lang.String r0 = r8.getTitle()
            r9.getClass()
            android.text.SpannableString r9 = p263mc.O.b(r0)
            if (r9 == 0) goto L31
            java.lang.String r9 = r9.toString()
            if (r9 != 0) goto L2f
            goto L31
        L2f:
            r0 = r9
            goto L42
        L31:
            java.lang.String r8 = r8.getTitle()
            if (r8 != 0) goto L39
        L37:
            r0 = r10
            goto L42
        L39:
            r0 = r8
            goto L42
        L3b:
            java.lang.String r8 = r8.getTitle()
            if (r8 != 0) goto L39
            goto L37
        L42:
            l3.f r8 = p302oc.c.f67358c
            z0.E1 r9 = X2.j.f25520e
            java.lang.Object r9 = r4.y(r9)
            f3.a r9 = (p114f3.a) r9
            m3.a r9 = r9.f57863t
            r10 = 4
            l3.f r2 = p302oc.c.a(r8, r9, r4, r10)
            float r7 = r7.f68529b
            double r7 = (double) r7
            r9 = 4609434218613702656(0x3ff8000000000000, double:1.5)
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 >= 0) goto L5f
            r7 = 2
        L5d:
            r3 = r7
            goto L61
        L5f:
            r7 = 1
            goto L5d
        L61:
            r1 = 0
            r5 = 0
            r6 = 2
            p236l3.e.a(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
