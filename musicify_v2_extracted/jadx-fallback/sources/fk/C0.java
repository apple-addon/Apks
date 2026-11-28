package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0 implements p044bk.c<Ij.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fk.C0 f58264a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fk.g0 f58265b = null;

    static {
            fk.C0 r0 = new fk.C0
            r0.<init>()
            fk.C0.f58264a = r0
            fk.g0 r0 = new fk.g0
            java.lang.String r1 = "kotlin.uuid.Uuid"
            dk.d$i r2 = dk.d.i.f56960a
            r0.<init>(r1, r2)
            fk.C0.f58265b = r0
            return
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r18) {
            r17 = this;
            java.lang.String r0 = "decoder"
            r1 = r18
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = r1.p0()
            java.lang.String r1 = "uuidString"
            kotlin.jvm.internal.l.g(r0, r1)
            int r1 = r0.length()
            Ij.a r2 = Ij.a.f7829c
            r3 = 32
            r4 = 16
            r5 = 0
            r6 = 0
            if (r1 == r3) goto La6
            r8 = 36
            if (r1 == r8) goto L5c
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \""
            r2.<init>(r3)
            int r3 = r0.length()
            r4 = 64
            if (r3 > r4) goto L36
            r3 = r0
            goto L45
        L36:
            java.lang.String r3 = r0.substring(r5, r4)
            java.lang.String r4 = "substring(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            java.lang.String r4 = "..."
            java.lang.String r3 = r3.concat(r4)
        L45:
            r2.append(r3)
            java.lang.String r3 = "\" of length "
            r2.append(r3)
            int r0 = r0.length()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L5c:
            r1 = 8
            long r9 = Gj.d.d(r5, r1, r0)
            Ij.b.d(r1, r0)
            r1 = 9
            r5 = 13
            long r11 = Gj.d.d(r1, r5, r0)
            Ij.b.d(r5, r0)
            r1 = 14
            r5 = 18
            long r13 = Gj.d.d(r1, r5, r0)
            Ij.b.d(r5, r0)
            r1 = 19
            r5 = 23
            long r15 = Gj.d.d(r1, r5, r0)
            Ij.b.d(r5, r0)
            r1 = 24
            long r0 = Gj.d.d(r1, r8, r0)
            long r8 = r9 << r3
            long r3 = r11 << r4
            long r3 = r3 | r8
            long r3 = r3 | r13
            r5 = 48
            long r8 = r15 << r5
            long r0 = r0 | r8
            int r5 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r5 != 0) goto La0
            int r5 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r5 != 0) goto La0
            goto Lb6
        La0:
            Ij.a r2 = new Ij.a
            r2.<init>(r3, r0)
            return r2
        La6:
            long r8 = Gj.d.d(r5, r4, r0)
            long r0 = Gj.d.d(r4, r3, r0)
            int r3 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r3 != 0) goto Lb7
            int r3 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r3 != 0) goto Lb7
        Lb6:
            return r2
        Lb7:
            Ij.a r2 = new Ij.a
            r2.<init>(r8, r0)
            return r2
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.g0 r0 = fk.C0.f58265b
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            Ij.a r2 = (Ij.a) r2
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = r2.toString()
            r1.D0(r0)
            return
    }
}
