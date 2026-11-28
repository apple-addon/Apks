package fk;

/* JADX INFO: renamed from: fk.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4972o implements p044bk.c<java.lang.Character> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fk.C4972o f58338a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fk.g0 f58339b = null;

    static {
            fk.o r0 = new fk.o
            r0.<init>()
            fk.C4972o.f58338a = r0
            fk.g0 r0 = new fk.g0
            java.lang.String r1 = "kotlin.Char"
            dk.d$c r2 = dk.d.c.f56954a
            r0.<init>(r1, r2)
            fk.C4972o.f58339b = r0
            return
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r1, r0)
            char r0 = r1.e0()
            java.lang.Character r0 = java.lang.Character.valueOf(r0)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.g0 r0 = fk.C4972o.f58339b
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Character r2 = (java.lang.Character) r2
            char r0 = r2.charValue()
            java.lang.String r2 = "encoder"
            kotlin.jvm.internal.l.g(r1, r2)
            r1.l0(r0)
            return
    }
}
