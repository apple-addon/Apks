package A6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements C3.C1004w.a, C3.InterfaceC0997o, Tf.e, com.airbnb.epoxy.i0, p468x2.InterfaceC6773q, com.google.android.exoplayer2.extractor.ExtractorsFactory, com.airbnb.epoxy.g0 {
    public static Mh.h a(java.lang.String r1) {
            A6.b r0 = new A6.b
            r0.<init>(r1)
            Mh.h r1 = p522zh.m.e(r0)
            return r1
    }

    public static java.lang.StringBuilder b(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r2)
            r0.append(r3)
            r0.append(r4)
            r0.append(r5)
            return r0
    }

    @Override // C3.InterfaceC0997o
    public void accept(java.lang.Object r1) {
            r0 = this;
            J4.n4 r1 = (J4.n4) r1
            r1.stop()
            return
    }

    @Override // Tf.e
    public java.lang.Object apply(java.lang.Object r1) {
            r0 = this;
            z3.N r1 = (p509z3.N) r1
            int r0 = r1.f86552c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public com.google.android.exoplayer2.extractor.Extractor[] mo2createExtractors() {
            r0 = this;
            com.google.android.exoplayer2.extractor.Extractor[] r0 = com.google.android.exoplayer2.extractor.flv.FlvExtractor.a()
            return r0
    }

    @Override // com.airbnb.epoxy.g0
    public void d(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.i1 r1 = (com.apple.android.music.C3608i1) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController.b(r1, r2)
            return
    }

    @Override // p468x2.InterfaceC6773q
    public p468x2.V f(android.view.View r1, p468x2.V r2) {
            r0 = this;
            java.lang.String r0 = "v"
            kotlin.jvm.internal.l.g(r1, r0)
            p468x2.E.g(r1, r2)
            return r2
    }

    @Override // com.airbnb.epoxy.i0
    public void g(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            c8.a r1 = (p054c8.a) r1
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
