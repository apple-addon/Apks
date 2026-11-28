package U4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.n implements p308oi.l<java.lang.Integer, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O.C1769p0 f22058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U4.e<java.lang.Object> f22059b;

    public b(O.C1769p0 r1, U4.e r2) {
            r0 = this;
            r0.f22058a = r1
            r0.f22059b = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Integer r2) {
            r1 = this;
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            O.p0 r0 = r1.f22058a
            U4.e<java.lang.Object> r1 = r1.f22059b
            z0.C0 r1 = r1.f22067d
            java.lang.Object r1 = r1.getValue()
            T4.B r1 = (T4.B) r1
            java.lang.Object r1 = r1.get(r2)
            if (r1 != 0) goto L1e
            U4.j r1 = new U4.j
            r1.<init>(r2)
            return r1
        L1e:
            java.lang.Object r1 = r0.invoke(r1)
            return r1
    }
}
