package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u0 implements p044bk.c<p020ai.x> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fk.u0 f58358a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fk.F f58359b = null;

    static {
            fk.u0 r0 = new fk.u0
            r0.<init>()
            fk.u0.f58358a = r0
            fk.J r0 = fk.J.f58272a
            java.lang.String r1 = "kotlin.UInt"
            fk.F r0 = com.google.android.gms.internal.measurement.C4625j2.b(r0, r1)
            fk.u0.f58359b = r0
            return
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r1, r0)
            fk.F r0 = fk.u0.f58359b
            ek.c r0 = r1.s0(r0)
            int r0 = r0.B()
            ai.x r1 = new ai.x
            r1.<init>(r0)
            return r1
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.F r0 = fk.u0.f58359b
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            ai.x r2 = (p020ai.x) r2
            int r0 = r2.f29126a
            java.lang.String r2 = "encoder"
            kotlin.jvm.internal.l.g(r1, r2)
            fk.F r2 = fk.u0.f58359b
            ek.d r1 = r1.H(r2)
            r1.x0(r0)
            return
    }
}
