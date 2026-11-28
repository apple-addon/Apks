package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ba.l0 f1132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f1133b;

    public /* synthetic */ h0(Ba.l0 r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.f1132a = r1
            r0.f1133b = r2
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r13) {
            r12 = this;
            r0 = r13
            X0.e r0 = (X0.e) r0
            java.lang.String r13 = "$this$drawBehind"
            kotlin.jvm.internal.l.g(r0, r13)
            Ba.l0 r13 = r12.f1132a
            oi.a<java.lang.Integer> r1 = r13.f1162b
            java.lang.Object r1 = r1.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            long r1 = F3.m.c(r1)
            boolean r13 = r13.f1161a
            if (r13 == 0) goto L21
            float r13 = Ba.j0.f1145c
            goto L23
        L21:
            float r13 = Ba.j0.f1144b
        L23:
            long r1 = V0.C2558y.b(r1, r13)
            float[] r13 = V0.A.a()
            r3 = 1074580685(0x400ccccd, float:2.2)
            V0.A.b(r3, r13)
            V0.B r10 = new V0.B
            r10.<init>(r13)
            long r7 = r12.f1133b
            r9 = 0
            r3 = 0
            r5 = 0
            r11 = 182(0xb6, float:2.55E-43)
            X0.e.f0(r0, r1, r3, r5, r7, r9, r10, r11)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
