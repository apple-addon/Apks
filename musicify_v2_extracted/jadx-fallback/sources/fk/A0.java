package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A0 implements p044bk.c<p020ai.C> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fk.A0 f58258a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fk.F f58259b = null;

    static {
            fk.A0 r0 = new fk.A0
            r0.<init>()
            fk.A0.f58258a = r0
            fk.n0 r0 = fk.n0.f58336a
            java.lang.String r1 = "kotlin.UShort"
            fk.F r0 = com.google.android.gms.internal.measurement.C4625j2.b(r0, r1)
            fk.A0.f58259b = r0
            return
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r1, r0)
            fk.F r0 = fk.A0.f58259b
            ek.c r0 = r1.s0(r0)
            short r0 = r0.U()
            ai.C r1 = new ai.C
            r1.<init>(r0)
            return r1
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.F r0 = fk.A0.f58259b
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            ai.C r2 = (p020ai.C) r2
            short r0 = r2.f29093a
            java.lang.String r2 = "encoder"
            kotlin.jvm.internal.l.g(r1, r2)
            fk.F r2 = fk.A0.f58259b
            ek.d r1 = r1.H(r2)
            r1.f0(r0)
            return
    }
}
