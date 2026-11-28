package p457wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C implements p308oi.l<p496yb.d, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p457wb.A f82218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.InterfaceC1721r0 f82219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p476xb.a f82220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f82221d;

    public C(p457wb.A r1, Nj.InterfaceC1721r0 r2, p476xb.a r3, Nj.C1709l r4) {
            r0 = this;
            r0.<init>()
            r0.f82218a = r1
            r0.f82219b = r2
            r0.f82220c = r3
            r0.f82221d = r4
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(p496yb.d r8) {
            r7 = this;
            r1 = r8
            yb.d r1 = (p496yb.d) r1
            java.lang.String r8 = "it"
            kotlin.jvm.internal.l.g(r1, r8)
            wb.A r8 = r7.f82218a
            java.lang.String r0 = r8.f82211b
            yb.c r8 = r8.f82210a
            yb.c$b r8 = r8.f85191a
            if (r8 != 0) goto L14
            yb.c$b r8 = yb.c.b.Unknown
        L14:
            java.util.Objects.toString(r8)
            Nj.t0 r5 = new Nj.t0
            Nj.r0 r8 = r7.f82219b
            r5.<init>(r8)
            Xj.c r8 = Nj.Y.f13596a
            Xj.b r8 = Xj.b.f26480b
            ei.e r8 = r8.plus(r5)
            Uj.d r8 = Nj.H.a(r8)
            wb.B r0 = new wb.B
            Nj.l r3 = r7.f82221d
            wb.A r4 = r7.f82218a
            r6 = 0
            xb.a r2 = r7.f82220c
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7 = 3
            r1 = 0
            Nj.C1699g.c(r8, r1, r1, r0, r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
