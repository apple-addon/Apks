package fk;

/* JADX INFO: renamed from: fk.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4965h implements p044bk.c<java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fk.C4965h f58317a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fk.g0 f58318b = null;

    static {
            fk.h r0 = new fk.h
            r0.<init>()
            fk.C4965h.f58317a = r0
            fk.g0 r0 = new fk.g0
            java.lang.String r1 = "kotlin.Boolean"
            dk.d$a r2 = dk.d.a.f56952a
            r0.<init>(r1, r2)
            fk.C4965h.f58318b = r0
            return
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1.d0()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.g0 r0 = fk.C4965h.f58318b
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r0 = r2.booleanValue()
            java.lang.String r2 = "encoder"
            kotlin.jvm.internal.l.g(r1, r2)
            r1.h0(r0)
            return
    }
}
