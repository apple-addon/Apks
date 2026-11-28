package p482xh;

/* JADX INFO: renamed from: xh.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6880z extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<java.lang.Float> f84130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f84131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p252m1.y0 f84132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p252m1.y0 f84133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f84134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p252m1.y0 f84135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p252m1.y0 f84136g;

    public C6880z(p308oi.a<java.lang.Float> r1, int r2, p252m1.y0 r3, p252m1.y0 r4, int r5, p252m1.y0 r6, p252m1.y0 r7) {
            r0 = this;
            r0.f84130a = r1
            r0.f84131b = r2
            r0.f84132c = r3
            r0.f84133d = r4
            r0.f84134e = r5
            r0.f84135f = r6
            r0.f84136g = r7
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(m1.y0.a r11) {
            r10 = this;
            m1.y0$a r11 = (m1.y0.a) r11
            java.lang.String r0 = "$this$layout"
            kotlin.jvm.internal.l.g(r11, r0)
            oi.a<java.lang.Float> r0 = r10.f84130a
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = p347qi.a.b(r0)
            m1.y0 r1 = r10.f84132c
            int r2 = r1.f65019a
            int r3 = r10.f84131b
            int r2 = r3 - r2
            int r2 = r2 / 2
            r4 = 0
            int r2 = java.lang.Integer.max(r4, r2)
            m1.y0 r5 = r10.f84133d
            int r6 = r5.f65019a
            int r3 = r3 - r6
            int r3 = r3 / 2
            int r6 = r5.f65020b
            float r6 = (float) r6
            r7 = 1073741824(0x40000000, float:2.0)
            float r6 = r6 * r7
            int r7 = r10.f84134e
            float r8 = (float) r7
            r9 = 1050253722(0x3e99999a, float:0.3)
            float r8 = r8 * r9
            float r6 = java.lang.Math.min(r6, r8)
            int r8 = r7 - r0
            float r8 = (float) r8
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 >= 0) goto L4a
            int r6 = r5.f65020b
            int r6 = r0 - r6
            goto L4e
        L4a:
            int r6 = r5.f65020b
            int r6 = r7 - r6
        L4e:
            m1.y0 r7 = r10.f84135f
            m1.y0.a.k(r11, r7, r4, r4)
            m1.y0 r10 = r10.f84136g
            if (r10 == 0) goto L5a
            m1.y0.a.k(r11, r10, r4, r4)
        L5a:
            m1.y0.a.k(r11, r1, r2, r0)
            m1.y0.a.k(r11, r5, r3, r6)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
