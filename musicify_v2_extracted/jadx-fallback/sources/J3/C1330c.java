package J3;

/* JADX INFO: renamed from: J3.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1330c implements C3.C1004w.a, Tf.e, com.google.android.exoplayer2.extractor.ExtractorsFactory, p507z1.O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7961a;

    public /* synthetic */ C1330c(int r1) {
            r0 = this;
            r0.f7961a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ C1330c(J3.InterfaceC1328b.a r1, int r2) {
            r0 = this;
            r1 = 1
            r0.f7961a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ C1330c(J3.InterfaceC1328b.a r1, p509z3.E r2) {
            r0 = this;
            r1 = 0
            r0.f7961a = r1
            r0.<init>()
            return
    }

    public static java.lang.Object b(int r1, java.util.ArrayList r2) {
            int r0 = r2.size()
            int r0 = r0 - r1
            java.lang.Object r1 = r2.get(r0)
            return r1
    }

    public static java.lang.String c(kotlin.jvm.internal.H r0, java.lang.Class r1, java.lang.StringBuilder r2) {
            vi.d r0 = r0.b(r1)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            return r0
    }

    public static kotlin.Pair d(int r1, Z2.F r2) {
            Z2.E r0 = new Z2.E
            r0.<init>(r1)
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r2, r0)
            return r1
    }

    @Override // p507z1.O
    public boolean a(U0.d r1, U0.d r2) {
            r0 = this;
            long r0 = r1.d()
            boolean r0 = r2.a(r0)
            return r0
    }

    @Override // Tf.e
    public java.lang.Object apply(java.lang.Object r1) {
            r0 = this;
            java.lang.Void r1 = (java.lang.Void) r1
            int r0 = J4.AbstractServiceC1423k3.f8673k
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public com.google.android.exoplayer2.extractor.Extractor[] mo2createExtractors() {
            r0 = this;
            com.google.android.exoplayer2.extractor.Extractor[] r0 = com.google.android.exoplayer2.extractor.ts.Ac3Extractor.a()
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f7961a
            J3.b r1 = (J3.InterfaceC1328b) r1
            switch(r0) {
                case 0: goto Lb;
                default: goto L7;
            }
        L7:
            r1.getClass()
            return
        Lb:
            r1.getClass()
            return
    }
}
