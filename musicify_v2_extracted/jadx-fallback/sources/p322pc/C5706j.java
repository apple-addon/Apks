package p322pc;

/* JADX INFO: renamed from: pc.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5706j implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X2.s f68502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f68503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f68504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f68505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f68506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f68507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f68508g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ H0.h f68509h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f68510j;

    public C5706j(X2.s r1, boolean r2, android.content.Context r3, java.lang.String r4, float r5, boolean r6, java.lang.String r7, H0.h r8, p506z0.InterfaceC7000t0 r9) {
            r0 = this;
            r0.<init>()
            r0.f68502a = r1
            r0.f68503b = r2
            r0.f68504c = r3
            r0.f68505d = r4
            r0.f68506e = r5
            r0.f68507f = r6
            r0.f68508g = r7
            r0.f68509h = r8
            r0.f68510j = r9
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r14, java.lang.Integer r15) {
            r13 = this;
            r3 = r14
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r15 = (java.lang.Number) r15
            int r14 = r15.intValue()
            r14 = r14 & 3
            r15 = 2
            if (r14 != r15) goto L19
            boolean r14 = r3.j()
            if (r14 != 0) goto L15
            goto L19
        L15:
            r3.I()
            goto L72
        L19:
            z0.E1 r14 = X2.j.f25516a
            java.lang.Object r14 = r3.y(r14)
            O1.h r14 = (O1.h) r14
            long r14 = r14.f14399a
            float r14 = O1.h.c(r14)
            float r15 = p302oc.b.f67338g
            int r14 = O1.f.a(r14, r15)
            X2.s$a r0 = X2.s.a.f25535a
            if (r14 < 0) goto L3a
            X2.s r14 = p135g3.B.f(r0, r15)
            X2.s r14 = p135g3.B.g(r14)
            goto L42
        L3a:
            X2.s r14 = p135g3.B.c(r0)
            X2.s r14 = p135g3.B.g(r14)
        L42:
            X2.s r15 = r13.f68502a
            X2.s r14 = r15.d(r14)
            Z2.h r15 = Z2.C2756h.f27761a
            X2.s r0 = r14.d(r15)
            pc.i r4 = new pc.i
            H0.h r11 = r13.f68509h
            z0.t0 r12 = r13.f68510j
            boolean r5 = r13.f68503b
            android.content.Context r6 = r13.f68504c
            java.lang.String r7 = r13.f68505d
            float r8 = r13.f68506e
            boolean r9 = r13.f68507f
            java.lang.String r10 = r13.f68508g
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            r13 = -261539911(0xfffffffff06937b9, float:-2.8870949E29)
            r14 = 1
            H0.h r2 = H0.i.c(r13, r14, r4, r3)
            r1 = 0
            r4 = 384(0x180, float:5.38E-43)
            r5 = 2
            p135g3.f.a(r0, r1, r2, r3, r4, r5)
        L72:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }
}
