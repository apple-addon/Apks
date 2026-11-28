package I;

/* JADX INFO: renamed from: I.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1256o0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.p f6813b;

    public /* synthetic */ C1256o0(int r1, p308oi.p r2) {
            r0 = this;
            r0.f6812a = r1
            r0.f6813b = r2
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f6812a
            switch(r0) {
                case 0: goto L1c;
                default: goto L5;
            }
        L5:
            i1.x r4 = (p173i1.x) r4
            r0 = 0
            long r0 = Oc.c.m(r4, r0)
            U0.c r2 = new U0.c
            r2.<init>(r0)
            oi.p r3 = r3.f6813b
            r3.invoke(r4, r2)
            r4.a()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L1c:
            I.k r4 = (I.C1247k) r4
            z0.C0 r0 = r4.f6784e
            java.lang.Object r0 = r0.getValue()
            I.T0 r1 = I.i1.f6768a
            V extends I.s r4 = r4.f6785f
            oi.l<V extends I.s, T> r1 = r1.f6680b
            java.lang.Object r4 = r1.invoke(r4)
            oi.p r3 = r3.f6813b
            r3.invoke(r0, r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
