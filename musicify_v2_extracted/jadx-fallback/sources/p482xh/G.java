package p482xh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G extends kotlin.jvm.internal.n implements p308oi.q<java.lang.Integer, java.lang.Object, java.lang.Boolean, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Integer, p482xh.Y<java.lang.Object>> f83940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p482xh.Q<java.lang.Object> f83941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Nj.G f83942c;

    public G(Nj.G r1, p308oi.l r2, p482xh.Q r3) {
            r0 = this;
            r0.f83940a = r2
            r0.f83941b = r3
            r0.f83942c = r1
            r1 = 3
            r0.<init>(r1)
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(java.lang.Integer r2, java.lang.Object r3, java.lang.Boolean r4) {
            r1 = this;
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            java.lang.String r0 = "targetValue"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            oi.l<java.lang.Integer, xh.Y<java.lang.Object>> r0 = r1.f83940a
            java.lang.Object r2 = r0.invoke(r2)
            xh.Y r2 = (p482xh.Y) r2
            xh.Q<java.lang.Object> r0 = r1.f83941b
            if (r4 == 0) goto L49
            xh.o<T> r4 = r0.f83967a
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            Nj.G r1 = r1.f83942c
            java.lang.String r0 = "newAnchors"
            kotlin.jvm.internal.l.g(r2, r0)
            xh.Y r0 = r4.e()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 != 0) goto L4e
            z0.C0 r0 = r4.f84077m
            r0.setValue(r2)
            xh.d r2 = new xh.d
            r0 = 0
            r2.<init>(r4, r3, r0)
            r3 = 3
            Nj.C1699g.c(r1, r0, r0, r2, r3)
            goto L4e
        L49:
            xh.o<T> r1 = r0.f83967a
            r1.j(r2, r3)
        L4e:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
