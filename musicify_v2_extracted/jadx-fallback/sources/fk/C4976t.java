package fk;

/* JADX INFO: renamed from: fk.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4976t implements p044bk.c<java.lang.Double> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fk.C4976t f58353a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fk.g0 f58354b = null;

    static {
            fk.t r0 = new fk.t
            r0.<init>()
            fk.C4976t.f58353a = r0
            fk.g0 r0 = new fk.g0
            java.lang.String r1 = "kotlin.Double"
            dk.d$d r2 = p088dk.d.C0663d.f56955a
            r0.<init>(r1, r2)
            fk.C4976t.f58354b = r0
            return
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r1, r0)
            double r0 = r1.X()
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.g0 r0 = fk.C4976t.f58354b
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r3, java.lang.Object r4) {
            r2 = this;
            java.lang.Number r4 = (java.lang.Number) r4
            double r0 = r4.doubleValue()
            java.lang.String r2 = "encoder"
            kotlin.jvm.internal.l.g(r3, r2)
            r3.r(r0)
            return
    }
}
