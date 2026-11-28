package Ji;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements Wi.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.ClassLoader f9414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p369rj.d f9415b;

    public g(java.lang.ClassLoader r1) {
            r0 = this;
            r0.<init>()
            r0.f9414a = r1
            rj.d r1 = new rj.d
            r1.<init>()
            r0.f9415b = r1
            return
    }

    @Override // Wi.s
    public final Wi.s.a.b a(p087dj.b r3, p065cj.e r4) {
            r2 = this;
            java.lang.String r0 = "classId"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "jvmMetadataVersion"
            kotlin.jvm.internal.l.g(r4, r0)
            dj.c r4 = r3.f56894b
            dj.d r4 = r4.f56897a
            java.lang.String r4 = r4.f56900a
            r0 = 36
            r1 = 46
            java.lang.String r4 = Gj.w.C(r4, r1, r0)
            dj.c r3 = r3.f56893a
            dj.d r0 = r3.f56897a
            boolean r0 = r0.c()
            if (r0 == 0) goto L23
            goto L35
        L23:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r3)
            r0.append(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
        L35:
            java.lang.ClassLoader r2 = r2.f9414a
            java.lang.Class r2 = Ji.e.i(r2, r4)
            if (r2 == 0) goto L49
            Ji.f r2 = Ji.f.a.a(r2)
            if (r2 == 0) goto L49
            Wi.s$a$b r3 = new Wi.s$a$b
            r3.<init>(r2)
            return r3
        L49:
            r2 = 0
            return r2
    }

    public final Wi.s.a.b b(Ui.g r2, p065cj.e r3) {
            r1 = this;
            java.lang.String r0 = "javaClass"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "jvmMetadataVersion"
            kotlin.jvm.internal.l.g(r3, r0)
            dj.c r2 = r2.c()
            r3 = 0
            if (r2 == 0) goto L2c
            dj.d r2 = r2.f56897a
            java.lang.String r2 = r2.f56900a
            if (r2 != 0) goto L18
            goto L2c
        L18:
            java.lang.ClassLoader r1 = r1.f9414a
            java.lang.Class r1 = Ji.e.i(r1, r2)
            if (r1 == 0) goto L2c
            Ji.f r1 = Ji.f.a.a(r1)
            if (r1 == 0) goto L2c
            Wi.s$a$b r2 = new Wi.s$a$b
            r2.<init>(r1)
            return r2
        L2c:
            return r3
    }
}
