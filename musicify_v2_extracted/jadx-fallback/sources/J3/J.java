package J3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J implements C3.C1004w.a, com.google.android.exoplayer2.extractor.ExtractorsFactory, p507z1.O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7870a;

    public /* synthetic */ J(int r1) {
            r0 = this;
            r0.f7870a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ J(J3.InterfaceC1328b.a r1, z3.F.a r2) {
            r0 = this;
            r1 = 0
            r0.f7870a = r1
            r0.<init>()
            return
    }

    public static int b(int r0, int r1, int r2, int r3) {
            int r0 = r0 / r1
            int r0 = r0 * r2
            int r0 = r0 + r3
            return r0
    }

    public static java.lang.String c(char r1, java.lang.String r2, java.lang.String r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            r0.append(r3)
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public static void d(java.lang.StringBuilder r0, java.lang.String r1, java.lang.String r2, java.io.PrintWriter r3) {
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r3.println(r0)
            return
    }

    @Override // p507z1.O
    public boolean a(U0.d r1, U0.d r2) {
            r0 = this;
            boolean r0 = r1.i(r2)
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public com.google.android.exoplayer2.extractor.Extractor[] mo2createExtractors() {
            r0 = this;
            int r0 = r0.f7870a
            switch(r0) {
                case 1: goto La;
                default: goto L5;
            }
        L5:
            com.google.android.exoplayer2.extractor.Extractor[] r0 = com.google.android.exoplayer2.extractor.ogg.OggExtractor.a()
            return r0
        La:
            com.google.android.exoplayer2.extractor.Extractor[] r0 = com.google.android.exoplayer2.extractor.amr.AmrExtractor.a()
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
