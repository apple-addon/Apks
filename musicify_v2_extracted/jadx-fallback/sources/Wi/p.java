package Wi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements p388sj.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p249lj.b f25133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p249lj.b f25134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Wi.u f25135d;

    public p() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public p(Wi.u r5, Yi.k r6, p065cj.f r7, p388sj.n r8) {
            r4 = this;
            java.lang.String r0 = "kotlinClass"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "packageProto"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "abiStability"
            kotlin.jvm.internal.l.g(r8, r0)
            dj.b r8 = r5.e()
            lj.b r0 = new lj.b
            java.lang.String r8 = p249lj.b.e(r8)
            r0.<init>(r8)
            Xi.a r8 = r5.b()
            Xi.a$a r1 = r8.f26433a
            Xi.a$a r2 = Xi.a.EnumC0281a.MULTIFILE_CLASS_PART
            r3 = 0
            if (r1 != r2) goto L2f
            java.lang.String r8 = r8.f26438f
            goto L30
        L2f:
            r8 = r3
        L30:
            if (r8 == 0) goto L3c
            int r1 = r8.length()
            if (r1 <= 0) goto L3c
            lj.b r3 = p249lj.b.c(r8)
        L3c:
            r4.<init>()
            r4.f25133b = r0
            r4.f25134c = r3
            r4.f25135d = r5
            ej.h$f<Yi.k, java.lang.Integer> r4 = p043bj.a.f36272m
            java.lang.String r5 = "packageModuleName"
            kotlin.jvm.internal.l.f(r4, r5)
            java.lang.Object r4 = p021aj.e.a(r6, r4)
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 == 0) goto L5b
            int r4 = r4.intValue()
            r7.c(r4)
        L5b:
            return
    }

    public final p087dj.b b() {
            r6 = this;
            dj.b r0 = new dj.b
            lj.b r6 = r6.f25133b
            java.lang.String r1 = r6.f64547a
            java.lang.String r2 = "/"
            int r2 = r1.lastIndexOf(r2)
            r3 = -1
            r4 = 47
            if (r2 != r3) goto L1d
            dj.c r1 = p087dj.c.f56896c
            if (r1 == 0) goto L16
            goto L2e
        L16:
            r6 = 9
            p249lj.b.a(r6)
            r6 = 0
            throw r6
        L1d:
            dj.c r3 = new dj.c
            r5 = 0
            java.lang.String r1 = r1.substring(r5, r2)
            r2 = 46
            java.lang.String r1 = r1.replace(r4, r2)
            r3.<init>(r1)
            r1 = r3
        L2e:
            java.lang.String r6 = r6.d()
            java.lang.String r2 = "getInternalName(...)"
            kotlin.jvm.internal.l.f(r6, r2)
            java.lang.String r6 = Gj.A.f0(r4, r6, r6)
            dj.f r6 = p087dj.f.o(r6)
            r0.<init>(r1, r6)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class<Wi.p> r1 = Wi.p.class
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            java.lang.String r1 = ": "
            r0.append(r1)
            lj.b r2 = r2.f25133b
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
