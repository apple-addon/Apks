package p459wd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class l extends p440vd.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p440vd.b f82322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p303od.c f82323b;

    public l(p440vd.b r1, p303od.c r2) {
            r0 = this;
            r0.<init>()
            r0.f82322a = r1
            r0.f82323b = r2
            return
    }

    @Override // p440vd.d
    public java.lang.String b() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p440vd.d
    public final p264md.a e(com.fasterxml.jackson.core.f r6, p264md.a r7) throws java.io.IOException {
            r5 = this;
            java.lang.Object r0 = r7.f65461c
            if (r0 != 0) goto L17
            java.lang.Object r0 = r7.f65459a
            java.lang.Class<?> r1 = r7.f65460b
            vd.b r5 = r5.f82322a
            if (r1 != 0) goto L11
            java.lang.String r5 = r5.a(r0)
            goto L15
        L11:
            java.lang.String r5 = r5.b(r1, r0)
        L15:
            r7.f65461c = r5
        L17:
            r6.getClass()
            java.lang.Object r5 = r7.f65461c
            boolean r0 = r5 instanceof java.lang.String
            if (r0 == 0) goto L23
            java.lang.String r5 = (java.lang.String) r5
            goto L27
        L23:
            java.lang.String r5 = java.lang.String.valueOf(r5)
        L27:
            r0 = 1
            r7.f65465g = r0
            md.a$a r1 = r7.f65463e
            com.fasterxml.jackson.core.k r2 = com.fasterxml.jackson.core.k.START_OBJECT
            com.fasterxml.jackson.core.k r3 = r7.f65464f
            if (r3 == r2) goto L41
            r1.getClass()
            md.a$a r4 = p264md.a.EnumC0774a.METADATA_PROPERTY
            if (r1 == r4) goto L3d
            md.a$a r4 = p264md.a.EnumC0774a.PAYLOAD_PROPERTY
            if (r1 != r4) goto L41
        L3d:
            md.a$a r1 = p264md.a.EnumC0774a.WRAPPER_ARRAY
            r7.f65463e = r1
        L41:
            int[] r4 = com.fasterxml.jackson.core.f.a.f52472a
            int r1 = r1.ordinal()
            r1 = r4[r1]
            if (r1 == r0) goto L6d
            r0 = 2
            if (r1 == r0) goto L6d
            r0 = 3
            if (r1 == r0) goto L62
            r0 = 4
            if (r1 == r0) goto L5b
            r6.e0()
            r6.o0(r5)
            goto L6d
        L5b:
            r6.f0()
            r6.n(r5)
            goto L6d
        L62:
            java.lang.Object r0 = r7.f65459a
            r6.l0(r0)
            java.lang.String r0 = r7.f65462d
            r6.A0(r0, r5)
            return r7
        L6d:
            if (r3 != r2) goto L75
            java.lang.Object r5 = r7.f65459a
            r6.l0(r5)
            return r7
        L75:
            com.fasterxml.jackson.core.k r5 = com.fasterxml.jackson.core.k.START_ARRAY
            if (r3 != r5) goto L7c
            r6.e0()
        L7c:
            return r7
    }

    @Override // p440vd.d
    public final p264md.a f(com.fasterxml.jackson.core.f r2, p264md.a r3) throws java.io.IOException {
            r1 = this;
            r2.getClass()
            com.fasterxml.jackson.core.k r1 = r3.f65464f
            com.fasterxml.jackson.core.k r0 = com.fasterxml.jackson.core.k.START_OBJECT
            if (r1 != r0) goto Ld
            r2.m()
            goto L14
        Ld:
            com.fasterxml.jackson.core.k r0 = com.fasterxml.jackson.core.k.START_ARRAY
            if (r1 != r0) goto L14
            r2.l()
        L14:
            boolean r1 = r3.f65465g
            if (r1 == 0) goto L48
            int[] r1 = com.fasterxml.jackson.core.f.a.f52472a
            md.a$a r0 = r3.f65463e
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L36
            r0 = 2
            if (r1 == r0) goto L48
            r0 = 3
            if (r1 == r0) goto L48
            r0 = 5
            if (r1 == r0) goto L32
            r2.m()
            return r3
        L32:
            r2.l()
            return r3
        L36:
            java.lang.Object r1 = r3.f65461c
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L3f
            java.lang.String r1 = (java.lang.String) r1
            goto L43
        L3f:
            java.lang.String r1 = java.lang.String.valueOf(r1)
        L43:
            java.lang.String r0 = r3.f65462d
            r2.A0(r0, r1)
        L48:
            return r3
    }
}
