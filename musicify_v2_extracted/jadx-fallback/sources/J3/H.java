package J3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H implements C3.C1004w.a, Dh.c, com.google.android.exoplayer2.extractor.ExtractorsFactory {
    public static void a(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.io.PrintWriter r4) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r2)
            r0.append(r3)
            java.lang.String r1 = r0.toString()
            r4.println(r1)
            return
    }

    @Override // Dh.c
    public java.lang.Object apply(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            java.lang.Boolean r0 = com.apple.android.music.library.model.LibraryQueryHelper.a(r1, r2)
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public com.google.android.exoplayer2.extractor.Extractor[] mo2createExtractors() {
            r0 = this;
            com.google.android.exoplayer2.extractor.Extractor[] r0 = com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.a()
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
