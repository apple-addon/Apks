package p190ij;

/* JADX INFO: renamed from: ij.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C5079b extends p190ij.g<java.util.List<? extends p190ij.g<?>>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<Ei.D, p426uj.AbstractC6333z> f59902b;

    public C5079b(java.util.List<? extends p190ij.g<?>> r1, p308oi.l<? super Ei.D, ? extends p426uj.AbstractC6333z> r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f59902b = r2
            return
    }

    @Override // p190ij.g
    public final p426uj.AbstractC6333z a(Ei.D r2) {
            r1 = this;
            java.lang.String r0 = "module"
            kotlin.jvm.internal.l.g(r2, r0)
            oi.l<Ei.D, uj.z> r1 = r1.f59902b
            java.lang.Object r1 = r1.invoke(r2)
            uj.z r1 = (p426uj.AbstractC6333z) r1
            boolean r2 = Bi.m.z(r1)
            if (r2 != 0) goto L3e
            boolean r2 = Bi.m.G(r1)
            if (r2 != 0) goto L3e
            dj.c r2 = Bi.s.a.f1515W
            dj.d r2 = r2.f56897a
            boolean r2 = Bi.m.C(r1, r2)
            if (r2 != 0) goto L3e
            dj.c r2 = Bi.s.a.f1516X
            dj.d r2 = r2.f56897a
            boolean r2 = Bi.m.C(r1, r2)
            if (r2 != 0) goto L3e
            dj.c r2 = Bi.s.a.f1517Y
            dj.d r2 = r2.f56897a
            boolean r2 = Bi.m.C(r1, r2)
            if (r2 != 0) goto L3e
            dj.c r2 = Bi.s.a.f1518Z
            dj.d r2 = r2.f56897a
            Bi.m.C(r1, r2)
        L3e:
            return r1
    }
}
