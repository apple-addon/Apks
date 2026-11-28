package Sb;

/* JADX INFO: renamed from: Sb.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2250o implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20348b;

    public /* synthetic */ C2250o(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f20347a = r2
            r0.f20348b = r3
            r0.<init>()
            return
    }

    public /* synthetic */ C2250o(com.apple.android.music.library3.LibraryComposeContentFragment r2) {
            r1 = this;
            r0 = 2
            r1.f20347a = r0
            r1.<init>()
            r1.f20348b = r2
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            java.lang.Object r0 = r2.f20348b
            int r2 = r2.f20347a
            switch(r2) {
                case 0: goto L57;
                case 1: goto L43;
                default: goto L7;
            }
        L7:
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r2 = r4.intValue()
            int r4 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            java.lang.String r4 = "mediaEntity"
            kotlin.jvm.internal.l.g(r3, r4)
            com.apple.android.music.library3.LibraryComposeContentFragment r0 = (com.apple.android.music.library3.LibraryComposeContentFragment) r0
            java.lang.String r4 = "library / recently_added"
            r0.setPlayActivityFeatureName(r4)
            com.apple.android.music.library2.LibraryViewModel r4 = r0.getLibraryViewModel()
            com.apple.android.music.library.model.LibraryState r4 = r4.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryStateInterpretor$State r4 = com.apple.android.music.library.model.LibraryStateInterpretor.generateState(r4)
            boolean r4 = r4.isAddMusicMode()
            if (r4 != 0) goto L40
            com.apple.android.music.common.t0 r4 = r0.f44384M
            if (r4 == 0) goto L40
            android.view.View r0 = r0.requireView()
            java.lang.String r1 = "requireView(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r1 = 0
            r4.q(r3, r0, r2, r1)
        L40:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L43:
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            r2 = 1
            int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
            java.lang.String r0 = (java.lang.String) r0
            p057cb.C3153b0.f(r0, r3, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L57:
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            r2 = 7
            int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
            Sb.v r0 = (Sb.C2298v) r0
            r0.a(r3, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
