package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x0 implements p044bk.c<p020ai.z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fk.x0 f58373a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fk.F f58374b = null;

    static {
            fk.x0 r0 = new fk.x0
            r0.<init>()
            fk.x0.f58373a = r0
            fk.S r0 = fk.S.f58280a
            java.lang.String r1 = "kotlin.ULong"
            fk.F r0 = com.google.android.gms.internal.measurement.C4625j2.b(r0, r1)
            fk.x0.f58374b = r0
            return
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r2) {
            r1 = this;
            java.lang.String r1 = "decoder"
            kotlin.jvm.internal.l.g(r2, r1)
            fk.F r1 = fk.x0.f58374b
            ek.c r1 = r2.s0(r1)
            long r1 = r1.I()
            ai.z r0 = new ai.z
            r0.<init>(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.F r0 = fk.x0.f58374b
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r3, java.lang.Object r4) {
            r2 = this;
            ai.z r4 = (p020ai.z) r4
            long r0 = r4.f29130a
            java.lang.String r2 = "encoder"
            kotlin.jvm.internal.l.g(r3, r2)
            fk.F r2 = fk.x0.f58374b
            ek.d r2 = r3.H(r2)
            r2.T(r0)
            return
    }
}
