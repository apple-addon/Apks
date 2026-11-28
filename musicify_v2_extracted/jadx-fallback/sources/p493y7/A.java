package p493y7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D7.t f84883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D7.n f84884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ D7.u f84885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Sb.C2332z5 f84886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f84887e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f84888f;

    public A(D7.t r1, D7.n r2, D7.u r3, Sb.C2332z5 r4, boolean r5, boolean r6) {
            r0 = this;
            r0.<init>()
            r0.f84883a = r1
            r0.f84884b = r2
            r0.f84885c = r3
            r0.f84886d = r4
            r0.f84887e = r5
            r0.f84888f = r6
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
            r9 = this;
            r7 = r10
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Number r11 = (java.lang.Number) r11
            int r10 = r11.intValue()
            r10 = r10 & 3
            r11 = 2
            if (r10 != r11) goto L19
            boolean r10 = r7.j()
            if (r10 != 0) goto L15
            goto L19
        L15:
            r7.I()
            goto L61
        L19:
            D7.t r1 = r9.f84883a
            boolean r10 = r1 instanceof D7.t.a
            D7.n r2 = r9.f84884b
            if (r10 == 0) goto L33
            r9 = 2090205514(0x7c96014a, float:6.2309654E36)
            r7.P(r9)
            D7.t$a r1 = (D7.t.a) r1
            r9 = 0
            int r10 = r2.f2715e
            p493y7.E.a(r10, r7, r9)
            r7.J()
            goto L61
        L33:
            boolean r10 = r1 instanceof D7.t.c
            if (r10 != 0) goto L4b
            boolean r10 = r1 instanceof D7.t.b
            if (r10 == 0) goto L3c
            goto L4b
        L3c:
            r9 = 2090204071(0x7c95fba7, float:6.230051E36)
            r7.P(r9)
            r7.J()
            ai.n r9 = new ai.n
            r9.<init>()
            throw r9
        L4b:
            r10 = 2090213420(0x7c96202c, float:6.2359764E36)
            r7.P(r10)
            boolean r5 = r9.f84887e
            boolean r6 = r9.f84888f
            r0 = 0
            D7.u r3 = r9.f84885c
            Sb.z5 r4 = r9.f84886d
            r8 = 0
            p493y7.E.c(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            r7.J()
        L61:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
