package p493y7;

/* JADX INFO: renamed from: y7.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6909f implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D7.n f84972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Sb.C2332z5 f84973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f84974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Sb.B5.a f84975d;

    public C6909f(D7.n r1, Sb.C2332z5 r2, boolean r3, Sb.B5.a r4) {
            r0 = this;
            r0.<init>()
            r0.f84972a = r1
            r0.f84973b = r2
            r0.f84974c = r3
            r0.f84975d = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r20, java.lang.Integer r21) {
            r19 = this;
            r0 = r19
            r9 = r20
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            r1 = r21
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r1 = r1 & 3
            r2 = 2
            if (r1 != r2) goto L1e
            boolean r1 = r9.j()
            if (r1 != 0) goto L1a
            goto L1e
        L1a:
            r9.I()
            goto L70
        L1e:
            Sb.X5 r2 = new Sb.X5
            D7.n r1 = r0.f84972a
            java.lang.String r3 = r1.f2713c
            Sb.z5 r8 = r0.f84973b
            bc.s r4 = r8.f20611a
            boolean r10 = r0.f84974c
            long r4 = r4.a(r10)
            Sb.B5$a r11 = r0.f84975d
            z1.X r6 = r11.f19362a
            r7 = 2147483647(0x7fffffff, float:NaN)
            r2.<init>(r3, r4, r6, r7)
            java.lang.String r13 = r1.f2714d
            if (r13 == 0) goto L50
            Sb.X5 r12 = new Sb.X5
            bc.s r3 = r8.f20612b
            long r14 = r3.a(r10)
            z1.X r3 = r11.f19363b
            r17 = 2147483647(0x7fffffff, float:NaN)
            r16 = r3
            r12.<init>(r13, r14, r16, r17)
        L4e:
            r4 = r12
            goto L52
        L50:
            r12 = 0
            goto L4e
        L52:
            bc.s r3 = r8.f20614d
            long r6 = r3.a(r10)
            r10 = 0
            r11 = 35
            r3 = 0
            r5 = 0
            Sb.B5$a r0 = r0.f84975d
            r8 = r5
            boolean r1 = r1.f2718h
            r18 = r2
            r2 = r0
            r0 = r3
            r3 = r18
            r18 = r8
            r8 = r1
            r1 = r18
            Sb.W5.e(r0, r1, r2, r3, r4, r5, r6, r8, r9, r10, r11)
        L70:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
