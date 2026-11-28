package L0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11316a;

    public /* synthetic */ c(int r1) {
            r0 = this;
            r0.f11316a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r1 = r1.f11316a
            switch(r1) {
                case 0: goto Le;
                default: goto L5;
            }
        L5:
            l3.a r2 = (p236l3.a) r2
            X2.s r3 = (X2.s) r3
            r2.f63407d = r3
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        Le:
            L0.w r2 = (L0.w) r2
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            boolean r1 = r3 instanceof M0.o
            if (r1 == 0) goto L39
            M0.o r3 = (M0.o) r3
            java.lang.Object r1 = r3.getValue()
            L0.u r0 = E1.L.f3070d
            java.lang.Object r0 = r0.f11356a
            oi.p r0 = (p308oi.p) r0
            java.lang.Object r1 = r0.invoke(r2, r1)
            if (r1 == 0) goto L37
            z0.t1 r2 = r3.b()
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r2, r3)
            z0.C0 r3 = new z0.C0
            r3.<init>(r1, r2)
            goto L38
        L37:
            r3 = 0
        L38:
            return r3
        L39:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()"
            r1.<init>(r2)
            throw r1
    }
}
