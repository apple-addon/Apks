package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class A0 implements E1.E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p233l0.C5312w0 f62992a;

    public A0() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // E1.E
    public final void e() {
            r0 = this;
            l0.w0 r0 = r0.f62992a
            if (r0 == 0) goto Ld
            p1.a1 r0 = r0.r2()
            if (r0 == 0) goto Ld
            r0.b()
        Ld:
            return
    }

    @Override // E1.E
    public final void f() {
            r0 = this;
            l0.w0 r0 = r0.f62992a
            if (r0 == 0) goto Ld
            p1.a1 r0 = r0.r2()
            if (r0 == 0) goto Ld
            r0.a()
        Ld:
            return
    }

    public abstract void i();

    public final void j(p233l0.C5312w0 r3) {
            r2 = this;
            l0.w0 r0 = r2.f62992a
            if (r0 != r3) goto L5
            goto L20
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Expected textInputModifierNode to be "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = " but was "
            r0.append(r3)
            l0.w0 r3 = r2.f62992a
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            R.d.c(r3)
        L20:
            r3 = 0
            r2.f62992a = r3
            return
    }
}
