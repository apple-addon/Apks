package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r0 implements p044bk.c<p020ai.v> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fk.r0 f58348a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fk.F f58349b = null;

    static {
            fk.r0 r0 = new fk.r0
            r0.<init>()
            fk.r0.f58348a = r0
            fk.k r0 = fk.C4968k.f58328a
            java.lang.String r1 = "kotlin.UByte"
            fk.F r0 = com.google.android.gms.internal.measurement.C4625j2.b(r0, r1)
            fk.r0.f58349b = r0
            return
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r1, r0)
            fk.F r0 = fk.r0.f58349b
            ek.c r0 = r1.s0(r0)
            byte r0 = r0.A0()
            ai.v r1 = new ai.v
            r1.<init>(r0)
            return r1
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.F r0 = fk.r0.f58349b
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            ai.v r2 = (p020ai.v) r2
            byte r0 = r2.f29122a
            java.lang.String r2 = "encoder"
            kotlin.jvm.internal.l.g(r1, r2)
            fk.F r2 = fk.r0.f58349b
            ek.d r1 = r1.H(r2)
            r1.w(r0)
            return
    }
}
