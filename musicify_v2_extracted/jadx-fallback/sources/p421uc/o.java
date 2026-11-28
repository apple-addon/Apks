package p421uc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class o implements p308oi.q<p135g3.k, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.graphics.Bitmap f76653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f76654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f76655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f76656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f76657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f76658f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f76659g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Y2.e f76660h;

    public o(android.graphics.Bitmap r1, int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, boolean r7, Y2.e r8) {
            r0 = this;
            r0.<init>()
            r0.f76653a = r1
            r0.f76654b = r2
            r0.f76655c = r3
            r0.f76656d = r4
            r0.f76657e = r5
            r0.f76658f = r6
            r0.f76659g = r7
            r0.f76660h = r8
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p135g3.k r13, p506z0.InterfaceC6988n r14, java.lang.Integer r15) {
            r12 = this;
            g3.k r13 = (p135g3.k) r13
            r4 = r14
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r15 = (java.lang.Number) r15
            r15.intValue()
            java.lang.String r14 = "$this$Column"
            kotlin.jvm.internal.l.g(r13, r14)
            android.graphics.Bitmap r14 = r12.f76653a
            if (r14 == 0) goto L1a
            X2.e r15 = new X2.e
            r15.<init>(r14)
        L18:
            r0 = r15
            goto L22
        L1a:
            X2.a r15 = new X2.a
            int r14 = r12.f76654b
            r15.<init>(r14)
            goto L18
        L22:
            X2.s$a r14 = X2.s.a.f25535a
            X2.s r15 = p135g3.B.g(r14)
            X2.s r2 = r13.a(r15)
            java.lang.String r1 = r12.f76655c
            r6 = 0
            r7 = 16
            r3 = 1
            r5 = r4
            r4 = 0
            X2.D.a(r0, r1, r2, r3, r4, r5, r6, r7)
            float r13 = p302oc.b.f67328X
            X2.s r13 = p135g3.B.d(r14, r13)
            r15 = 0
            p135g3.D.a(r13, r5, r15)
            X2.s r0 = p135g3.B.g(r14)
            uc.n r6 = new uc.n
            Y2.e r11 = r12.f76660h
            java.lang.String r7 = r12.f76656d
            java.lang.String r8 = r12.f76657e
            java.lang.String r9 = r12.f76658f
            boolean r10 = r12.f76659g
            r6.<init>(r7, r8, r9, r10, r11)
            r12 = 1762653642(0x690ff5ca, float:1.0877319E25)
            r13 = 1
            H0.h r3 = H0.i.c(r12, r13, r6, r5)
            r4 = r5
            r5 = 3072(0xc00, float:4.305E-42)
            r6 = 2
            r1 = 0
            r2 = 1
            p135g3.j.a(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
