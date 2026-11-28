package p348qj;

/* JADX INFO: renamed from: qj.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6242e extends p348qj.AbstractC6238a<Fi.b> implements p348qj.InterfaceC6241d<Fi.b, p190ij.g<?>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p348qj.C6243f f74427b;

    public C6242e(Ei.D r2, Ei.H r3, p369rj.a r4) {
            r1 = this;
            java.lang.String r0 = "module"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "protocol"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>(r4)
            qj.f r4 = new qj.f
            r4.<init>(r2, r3)
            r1.f74427b = r4
            return
    }

    @Override // p348qj.InterfaceC6241d
    public final p190ij.g<?> e(p348qj.H r1, Yi.m r2, p426uj.AbstractC6333z r3) {
            r0 = this;
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            return r0
    }

    @Override // p348qj.InterfaceC6241d
    public final p190ij.g<?> g(p348qj.H r2, Yi.m r3, p426uj.AbstractC6333z r4) {
            r1 = this;
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r3, r0)
            rj.a r0 = r1.f74420a
            ej.h$f<Yi.m, Yi.a$b$c> r0 = r0.f68623i
            java.lang.Object r3 = p021aj.e.a(r3, r0)
            Yi.a$b$c r3 = (Yi.a.b.c) r3
            if (r3 != 0) goto L13
            r1 = 0
            return r1
        L13:
            qj.f r1 = r1.f74427b
            aj.c r2 = r2.f74392a
            ij.g r1 = r1.c(r4, r3, r2)
            return r1
    }

    public final Fi.c l(Yi.a r2, p021aj.c r3) {
            r1 = this;
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.l.g(r3, r0)
            qj.f r1 = r1.f74427b
            Fi.c r1 = r1.a(r2, r3)
            return r1
    }
}
