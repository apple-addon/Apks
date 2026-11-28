package p162hb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f59152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<ib.b.c, java.lang.Integer, kotlin.Unit> f59153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<ib.b.c, java.lang.Integer, kotlin.Unit> f59154c;

    public i(java.util.ArrayList r1, p308oi.p r2, p308oi.p r3) {
            r0 = this;
            r0.<init>()
            r0.f59152a = r1
            r0.f59153b = r2
            r0.f59154c = r3
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
            r2 = this;
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r4 = r4 & 3
            r0 = 2
            if (r4 != r0) goto L18
            boolean r4 = r3.j()
            if (r4 != 0) goto L14
            goto L18
        L14:
            r3.I()
            goto L22
        L18:
            java.util.ArrayList r4 = r2.f59152a
            oi.p<ib.b$c, java.lang.Integer, kotlin.Unit> r0 = r2.f59153b
            oi.p<ib.b$c, java.lang.Integer, kotlin.Unit> r2 = r2.f59154c
            r1 = 0
            p162hb.j.c(r4, r0, r2, r3, r1)
        L22:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
