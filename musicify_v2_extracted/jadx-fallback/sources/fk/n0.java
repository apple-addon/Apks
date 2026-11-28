package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n0 implements p044bk.c<java.lang.Short> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fk.n0 f58336a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fk.g0 f58337b = null;

    static {
            fk.n0 r0 = new fk.n0
            r0.<init>()
            fk.n0.f58336a = r0
            fk.g0 r0 = new fk.g0
            java.lang.String r1 = "kotlin.Short"
            dk.d$h r2 = dk.d.h.f56959a
            r0.<init>(r1, r2)
            fk.n0.f58337b = r0
            return
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r1, r0)
            short r0 = r1.U()
            java.lang.Short r0 = java.lang.Short.valueOf(r0)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.g0 r0 = fk.n0.f58337b
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Number r2 = (java.lang.Number) r2
            short r0 = r2.shortValue()
            java.lang.String r2 = "encoder"
            kotlin.jvm.internal.l.g(r1, r2)
            r1.f0(r0)
            return
    }
}
