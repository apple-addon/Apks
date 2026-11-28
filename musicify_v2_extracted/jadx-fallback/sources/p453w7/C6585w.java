package p453w7;

/* JADX INFO: renamed from: w7.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6585w implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f80566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.p f80567b;

    public /* synthetic */ C6585w(int r1, p308oi.p r2) {
            r0 = this;
            r0.f80566a = r1
            r0.f80567b = r2
            r0.<init>()
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3, java.lang.Object r4) {
            r1 = this;
            int r0 = r1.f80566a
            switch(r0) {
                case 0: goto L32;
                default: goto L5;
            }
        L5:
            U.d r2 = (U.InterfaceC2404d) r2
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.String r0 = "$this$item"
            kotlin.jvm.internal.l.g(r2, r0)
            r2 = r4 & 17
            r4 = 16
            if (r2 != r4) goto L25
            boolean r2 = r3.j()
            if (r2 != 0) goto L21
            goto L25
        L21:
            r3.I()
            goto L2f
        L25:
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            oi.p r1 = r1.f80567b
            r1.invoke(r3, r2)
        L2f:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L32:
            U.d r2 = (U.InterfaceC2404d) r2
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.String r0 = "$this$item"
            kotlin.jvm.internal.l.g(r2, r0)
            r2 = r4 & 17
            r4 = 16
            if (r2 != r4) goto L52
            boolean r2 = r3.j()
            if (r2 != 0) goto L4e
            goto L52
        L4e:
            r3.I()
            goto L5e
        L52:
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            oi.p r1 = r1.f80567b
            H0.h r1 = (H0.h) r1
            r1.invoke(r3, r2)
        L5e:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
