package fk;

/* JADX INFO: renamed from: fk.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4968k implements p044bk.c<java.lang.Byte> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fk.C4968k f58328a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fk.g0 f58329b = null;

    static {
            fk.k r0 = new fk.k
            r0.<init>()
            fk.C4968k.f58328a = r0
            fk.g0 r0 = new fk.g0
            java.lang.String r1 = "kotlin.Byte"
            dk.d$b r2 = dk.d.b.f56953a
            r0.<init>(r1, r2)
            fk.C4968k.f58329b = r0
            return
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r1, r0)
            byte r0 = r1.A0()
            java.lang.Byte r0 = java.lang.Byte.valueOf(r0)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.g0 r0 = fk.C4968k.f58329b
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Number r2 = (java.lang.Number) r2
            byte r0 = r2.byteValue()
            java.lang.String r2 = "encoder"
            kotlin.jvm.internal.l.g(r1, r2)
            r1.w(r0)
            return
    }
}
