package Kc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z implements com.bumptech.glide.load.data.d.a<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Oc.r.a f10959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Kc.A f10960b;

    public z(Kc.A r1, Oc.r.a r2) {
            r0 = this;
            r0.<init>()
            r0.f10960b = r1
            r0.f10959a = r2
            return
    }

    @Override // com.bumptech.glide.load.data.d.a
    public final void c(java.lang.Exception r4) {
            r3 = this;
            Kc.A r0 = r3.f10960b
            Oc.r$a r1 = r3.f10959a
            Oc.r$a<?> r0 = r0.f10757f
            if (r0 == 0) goto L1b
            if (r0 != r1) goto L1b
            Kc.A r0 = r3.f10960b
            Oc.r$a r3 = r3.f10959a
            Kc.j r1 = r0.f10753b
            Kc.f r0 = r0.f10758g
            com.bumptech.glide.load.data.d<Data> r3 = r3.f14975c
            Ic.a r2 = r3.d()
            r1.g(r0, r4, r3, r2)
        L1b:
            return
    }

    @Override // com.bumptech.glide.load.data.d.a
    public final void f(java.lang.Object r7) {
            r6 = this;
            Kc.A r0 = r6.f10960b
            Oc.r$a r1 = r6.f10959a
            Oc.r$a<?> r0 = r0.f10757f
            if (r0 == 0) goto L3c
            if (r0 != r1) goto L3c
            Kc.A r0 = r6.f10960b
            Oc.r$a r6 = r6.f10959a
            Kc.i<?> r1 = r0.f10752a
            Kc.l r1 = r1.f10797p
            if (r7 == 0) goto L2a
            com.bumptech.glide.load.data.d<Data> r2 = r6.f14975c
            Ic.a r2 = r2.d()
            boolean r1 = r1.c(r2)
            if (r1 == 0) goto L2a
            r0.f10756e = r7
            Kc.j r6 = r0.f10753b
            Kc.j$e r7 = Kc.j.e.SWITCH_TO_SOURCE_SERVICE
            r6.u(r7)
            return
        L2a:
            r1 = r0
            Kc.j r0 = r1.f10753b
            r2 = r1
            Ic.f r1 = r6.f14973a
            com.bumptech.glide.load.data.d<Data> r3 = r6.f14975c
            Ic.a r4 = r3.d()
            Kc.f r5 = r2.f10758g
            r2 = r7
            r0.a(r1, r2, r3, r4, r5)
        L3c:
            return
    }
}
