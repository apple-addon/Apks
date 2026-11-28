package p482xh;

/* JADX INFO: renamed from: xh.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6876v extends kotlin.jvm.internal.n implements p308oi.l<java.lang.Integer, p482xh.Y<java.lang.Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f84097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O1.c f84098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p482xh.P<java.lang.Object> f84099c;

    public C6876v(int r1, O1.c r2, p482xh.P<java.lang.Object> r3) {
            r0 = this;
            r0.f84097a = r1
            r0.f84098b = r2
            r0.f84099c = r3
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final p482xh.Y<java.lang.Object> invoke(java.lang.Integer r4) {
            r3 = this;
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            xh.W r0 = new xh.W
            int r1 = r3.f84097a
            O1.c r2 = r3.f84098b
            r0.<init>(r1, r4, r2)
            xh.P<java.lang.Object> r3 = r3.f84099c
            xh.Q<T> r3 = r3.f83965a
            oi.l<xh.W<T>, kotlin.Unit> r3 = r3.f83968b
            r3.invoke(r0)
            java.util.LinkedHashMap r3 = r0.f83989d
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L35
            xh.u r3 = new xh.u
            r3.<init>(r0)
            xh.a0 r4 = new xh.a0
            xh.Z r0 = new xh.Z
            r0.<init>()
            r3.invoke(r0)
            java.util.LinkedHashMap r3 = r0.f83993a
            r4.<init>(r3)
            return r4
        L35:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "No bottom sheet values provided!"
            r3.<init>(r4)
            throw r3
    }
}
