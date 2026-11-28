package p322pc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class T implements p308oi.q<p135g3.z, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<java.lang.Object> f68431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f68432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H0.h f68433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f68434d;

    public T(java.util.List r1, int r2, H0.h r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.f68431a = r1
            r0.f68432b = r2
            r0.f68433c = r3
            r0.f68434d = r4
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p135g3.z r4, p506z0.InterfaceC6988n r5, java.lang.Integer r6) {
            r3 = this;
            g3.z r4 = (p135g3.z) r4
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r6 = (java.lang.Number) r6
            r6.intValue()
            java.lang.String r6 = "$this$Row"
            kotlin.jvm.internal.l.g(r4, r6)
            r4 = 2014529372(0x7813475c, float:1.1948672E34)
            r5.P(r4)
            java.util.List<java.lang.Object> r4 = r3.f68431a
            r6 = r4
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L1d:
            boolean r0 = r6.hasNext()
            r1 = 0
            if (r0 == 0) goto L32
            java.lang.Object r0 = r6.next()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            H0.h r2 = r3.f68433c
            r2.invoke(r0, r5, r1)
            goto L1d
        L32:
            r5.J()
            int r6 = r3.f68432b
            int r4 = r4.size()
            int r6 = r6 - r4
            r4 = r1
        L3d:
            if (r4 >= r6) goto L4d
            X2.s$a r0 = X2.s.a.f25535a
            float r2 = r3.f68434d
            X2.s r0 = p135g3.B.f(r0, r2)
            p135g3.D.a(r0, r5, r1)
            int r4 = r4 + 1
            goto L3d
        L4d:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
