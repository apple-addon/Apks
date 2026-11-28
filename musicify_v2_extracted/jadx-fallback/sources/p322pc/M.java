package p322pc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class M implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f68390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f68391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f68392d;

    public M(int r1, android.content.Context r2, boolean r3, p506z0.InterfaceC7000t0 r4) {
            r0 = this;
            r0.<init>()
            r0.f68389a = r1
            r0.f68390b = r2
            r0.f68391c = r3
            r0.f68392d = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r8 = this;
            r5 = r9
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r10 = (java.lang.Number) r10
            int r9 = r10.intValue()
            r9 = r9 & 3
            r10 = 2
            if (r9 != r10) goto L19
            boolean r9 = r5.j()
            if (r9 != 0) goto L15
            goto L19
        L15:
            r5.I()
            goto L62
        L19:
            X2.a r0 = new X2.a
            int r9 = r8.f68389a
            r0.<init>(r9)
            boolean r9 = r8.f68391c
            if (r9 == 0) goto L34
            z0.t0 r9 = r8.f68392d
            java.lang.Object r9 = r9.getValue()
            mc.O$d r9 = (mc.O.d) r9
            boolean r9 = r9.f65292i
            if (r9 == 0) goto L34
            r9 = 2132019127(0x7f1407b7, float:1.967658E38)
            goto L37
        L34:
            r9 = 2132019153(0x7f1407d1, float:1.9676633E38)
        L37:
            android.content.Context r8 = r8.f68390b
            java.lang.String r1 = r8.getString(r9)
            z0.E1 r8 = X2.j.f25520e
            java.lang.Object r8 = r5.y(r8)
            f3.a r8 = (p114f3.a) r8
            m3.a r8 = r8.f57849e
            X2.f r4 = new X2.f
            X2.F r9 = new X2.F
            r9.<init>(r8)
            r4.<init>(r9)
            X2.s$a r8 = X2.s.a.f25535a
            float r9 = p302oc.b.f67317M
            X2.s r2 = p135g3.B.e(r8, r9)
            r3 = 0
            r6 = 32768(0x8000, float:4.5918E-41)
            r7 = 8
            X2.D.a(r0, r1, r2, r3, r4, r5, r6, r7)
        L62:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
