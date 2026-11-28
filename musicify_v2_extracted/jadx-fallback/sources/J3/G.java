package J3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G implements C3.C1004w.a, C3.InterfaceC0997o, androidx.media3.exoplayer.drm.k.b, Dh.c, com.airbnb.epoxy.g0, com.google.android.exoplayer2.metadata.id3.Id3Decoder.FramePredicate, Ve.InterfaceC2603f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7868a;

    public /* synthetic */ G(int r1) {
            r0 = this;
            r0.f7868a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ G(J3.InterfaceC1328b.a r1, long r2) {
            r0 = this;
            r1 = 0
            r0.f7868a = r1
            r0.<init>()
            return
    }

    public static long a(long r0, long r2, long r4, long r6) {
            long r0 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r0, r2)
            long r0 = r0 * r4
            long r0 = r0 + r6
            return r0
    }

    public static java.lang.String b(java.io.File r1, java.lang.String r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public static java.lang.StringBuilder c(java.lang.String r1, int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r3)
            r0.append(r4)
            r0.append(r2)
            r0.append(r5)
            return r0
    }

    @Override // C3.InterfaceC0997o
    public void accept(java.lang.Object r1) {
            r0 = this;
            J4.n4 r1 = (J4.n4) r1
            r1.seekToDefaultPosition()
            return
    }

    @Override // Dh.c
    public java.lang.Object apply(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            java.lang.Boolean r0 = com.apple.android.music.library.model.LibraryQueryHelper.b(r1, r2)
            return r0
    }

    @Override // com.airbnb.epoxy.g0
    public void d(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.A1 r1 = (com.apple.android.music.A1) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            androidx.databinding.ViewDataBinding r0 = r2.f37500a
            boolean r1 = r0 instanceof p338q8.We
            if (r1 == 0) goto Ld
            q8.We r0 = (p338q8.We) r0
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 == 0) goto L2f
            java.lang.String r1 = "getRoot(...)"
            android.view.View r0 = r0.f30564d
            kotlin.jvm.internal.l.f(r0, r1)
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            if (r1 == 0) goto L27
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            r2 = 0
            r1.setMarginStart(r2)
            r0.setLayoutParams(r1)
            return
        L27:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            r0.<init>(r1)
            throw r0
        L2f:
            return
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Decoder.FramePredicate
    public boolean evaluate(int r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            boolean r0 = com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.b(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f7868a
            switch(r0) {
                case 0: goto Lb;
                default: goto L5;
            }
        L5:
            K3.i$e r1 = (K3.InterfaceC1606i.e) r1
            r1.a()
            return
        Lb:
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(java.lang.Exception r1) {
            r0 = this;
            com.apple.android.music.concerts.ConcertHubLocationViewModel.f(r1)
            return
    }

    @Override // androidx.media3.exoplayer.drm.k.b
    public void release() {
            r0 = this;
            return
    }
}
