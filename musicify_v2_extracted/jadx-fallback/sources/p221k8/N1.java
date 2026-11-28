package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N1 implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p200j8.x, kotlin.Unit> f62104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.util.Set<p200j8.A>, kotlin.Unit> f62105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p200j8.C f62106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p200j8.x f62107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.util.Set<p200j8.A> f62108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity[] f62109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f62110g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f62111h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f62112j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f62113k;
    public final /* synthetic */ p506z0.InterfaceC7000t0<U0.d> l;

    public N1(p308oi.l<? super p200j8.x, kotlin.Unit> r1, p308oi.l<? super java.util.Set<p200j8.A>, kotlin.Unit> r2, p200j8.C r3, p200j8.x r4, java.util.Set<p200j8.A> r5, com.apple.android.music.mediaapi.models.MediaEntity[] r6, p506z0.InterfaceC7000t0<java.lang.Boolean> r7, p308oi.a<kotlin.Unit> r8, p308oi.a<kotlin.Unit> r9, p308oi.a<kotlin.Unit> r10, p506z0.InterfaceC7000t0<U0.d> r11) {
            r0 = this;
            r0.<init>()
            r0.f62104a = r1
            r0.f62105b = r2
            r0.f62106c = r3
            r0.f62107d = r4
            r0.f62108e = r5
            r0.f62109f = r6
            r0.f62110g = r7
            r0.f62111h = r8
            r0.f62112j = r9
            r0.f62113k = r10
            r0.l = r11
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r15, p506z0.InterfaceC6988n r16, java.lang.Integer r17) {
            r14 = this;
            r0 = r15
            U.d r0 = (U.InterfaceC2404d) r0
            r12 = r16
            z0.n r12 = (p506z0.InterfaceC6988n) r12
            r1 = r17
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.String r2 = "$this$item"
            kotlin.jvm.internal.l.g(r0, r2)
            r0 = r1 & 17
            r1 = 16
            if (r0 != r1) goto L25
            boolean r0 = r12.j()
            if (r0 != 0) goto L21
            goto L25
        L21:
            r12.I()
            goto L5c
        L25:
            r0 = 1540386893(0x5bd0704d, float:1.1734054E17)
            r12.P(r0)
            java.lang.Object r0 = r12.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L3e
            Vb.b0 r0 = new Vb.b0
            z0.t0<U0.d> r1 = r14.l
            r2 = 2
            r0.<init>(r1, r2)
            r12.t(r0)
        L3e:
            r11 = r0
            oi.l r11 = (p308oi.l) r11
            r12.J()
            oi.a<kotlin.Unit> r8 = r14.f62111h
            r13 = 0
            oi.l<j8.x, kotlin.Unit> r1 = r14.f62104a
            oi.l<java.util.Set<j8.A>, kotlin.Unit> r2 = r14.f62105b
            j8.C r3 = r14.f62106c
            j8.x r4 = r14.f62107d
            java.util.Set<j8.A> r5 = r14.f62108e
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r14.f62109f
            z0.t0<java.lang.Boolean> r7 = r14.f62110g
            oi.a<kotlin.Unit> r9 = r14.f62112j
            oi.a<kotlin.Unit> r10 = r14.f62113k
            p221k8.C5245z0.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
        L5c:
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
    }
}
