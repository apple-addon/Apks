package p504yj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p504yj.b f85815a = null;

    static {
            yj.b r0 = new yj.b
            r0.<init>()
            p504yj.b.f85815a = r0
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r1) {
            r0 = this;
            uj.o0 r1 = (p426uj.o0) r1
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            uj.Y r0 = r1.n0()
            Ei.h r0 = r0.d()
            if (r0 == 0) goto L1b
            boolean r1 = r0 instanceof Ei.f0
            if (r1 != 0) goto L19
            boolean r0 = r0 instanceof Ei.g0
            if (r0 == 0) goto L1b
        L19:
            r0 = 1
            goto L1c
        L1b:
            r0 = 0
        L1c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }
}
