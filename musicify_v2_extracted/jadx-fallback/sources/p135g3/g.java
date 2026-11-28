package p135g3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58563a;

    public /* synthetic */ g(int r1) {
            r0 = this;
            r0.f58563a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r2 = r2.f58563a
            switch(r2) {
                case 0: goto L24;
                default: goto L5;
            }
        L5:
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r2 = r4.intValue()
            r4 = r2 & 3
            r0 = 2
            r1 = 1
            if (r4 == r0) goto L15
            r4 = r1
            goto L16
        L15:
            r4 = 0
        L16:
            r2 = r2 & r1
            boolean r2 = r3.s(r2, r4)
            if (r2 == 0) goto L1e
            goto L21
        L1e:
            r3.I()
        L21:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L24:
            g3.o r3 = (p135g3.o) r3
            g3.a$b r4 = (p135g3.C4987a.b) r4
            int r2 = r4.f58555a
            r3.f58575e = r2
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
