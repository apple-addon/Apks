package F5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h<T> extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f3896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f3897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F5.i f3898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F5.a f3899e;

    public h(java.lang.Object r2, F5.i r3, F5.a r4) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "verificationMode"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 2
            r1.<init>(r0)
            r1.f3896b = r2
            java.lang.String r2 = "e"
            r1.f3897c = r2
            r1.f3898d = r3
            r1.f3899e = r4
            return
    }

    @Override // p082de.AbstractC4927f
    public final T F0() {
            r0 = this;
            T r0 = r0.f3896b
            return r0
    }

    @Override // p082de.AbstractC4927f
    public final p082de.AbstractC4927f b1(java.lang.String r7, p308oi.l<? super T, java.lang.Boolean> r8) {
            r6 = this;
            T r1 = r6.f3896b
            java.lang.Object r8 = r8.invoke(r1)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto Lf
            return r6
        Lf:
            F5.g r0 = new F5.g
            java.lang.String r2 = r6.f3897c
            F5.a r4 = r6.f3899e
            F5.i r5 = r6.f3898d
            r3 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }
}
