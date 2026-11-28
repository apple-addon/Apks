package p232kj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends Dj.a.b<Ei.InterfaceC1069b, Ei.InterfaceC1069b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<Ei.InterfaceC1069b> f62953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Ei.InterfaceC1069b, java.lang.Boolean> f62954b;

    public e(kotlin.jvm.internal.F<Ei.InterfaceC1069b> r1, p308oi.l<? super Ei.InterfaceC1069b, java.lang.Boolean> r2) {
            r0 = this;
            r0.<init>()
            r0.f62953a = r1
            r0.f62954b = r2
            return
    }

    @Override // Dj.a.d
    public final java.lang.Object a() {
            r0 = this;
            kotlin.jvm.internal.F<Ei.b> r0 = r0.f62953a
            T r0 = r0.f62969a
            Ei.b r0 = (Ei.InterfaceC1069b) r0
            return r0
    }

    @Override // Dj.a.b, Dj.a.d
    public final void b(java.lang.Object r3) {
            r2 = this;
            Ei.b r3 = (Ei.InterfaceC1069b) r3
            java.lang.String r0 = "current"
            kotlin.jvm.internal.l.g(r3, r0)
            kotlin.jvm.internal.F<Ei.b> r0 = r2.f62953a
            T r1 = r0.f62969a
            if (r1 != 0) goto L1d
            oi.l<Ei.b, java.lang.Boolean> r2 = r2.f62954b
            java.lang.Object r2 = r2.invoke(r3)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L1d
            r0.f62969a = r3
        L1d:
            return
    }

    @Override // Dj.a.d
    public final boolean c(java.lang.Object r2) {
            r1 = this;
            Ei.b r2 = (Ei.InterfaceC1069b) r2
            java.lang.String r0 = "current"
            kotlin.jvm.internal.l.g(r2, r0)
            kotlin.jvm.internal.F<Ei.b> r1 = r1.f62953a
            T r1 = r1.f62969a
            if (r1 != 0) goto Lf
            r1 = 1
            return r1
        Lf:
            r1 = 0
            return r1
    }
}
