package com.apple.android.music.library3;

/* JADX INFO: renamed from: com.apple.android.music.library3.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3690i implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f44640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f44641c;

    public /* synthetic */ C3690i(com.apple.android.music.library3.LibraryComposeContentFragment r2, p506z0.InterfaceC7000t0 r3) {
            r1 = this;
            r0 = 0
            r1.f44639a = r0
            r1.<init>()
            r1.f44640b = r2
            r1.f44641c = r3
            return
    }

    public /* synthetic */ C3690i(java.lang.Object r1, p020ai.InterfaceC2826f r2, int r3, int r4) {
            r0 = this;
            r0.f44639a = r4
            r0.f44640b = r1
            r0.f44641c = r2
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            java.lang.Object r0 = r3.f44640b
            java.lang.Object r1 = r3.f44641c
            int r3 = r3.f44639a
            switch(r3) {
                case 0: goto L36;
                case 1: goto L20;
                default: goto L9;
            }
        L9:
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.getClass()
            r3 = 49
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            H0.h r1 = (H0.h) r1
            O0.i r0 = (O0.i) r0
            p311p0.c0.a(r0, r1, r4, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L20:
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.getClass()
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            com.apple.android.music.ui.modal.V r0 = (com.apple.android.music.ui.modal.V) r0
            oi.a r1 = (p308oi.a) r1
            com.apple.android.music.ui.modal.U.a(r0, r1, r4, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L36:
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r3 = r5.intValue()
            int r5 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            java.lang.String r5 = "mediaEntity"
            kotlin.jvm.internal.l.g(r4, r5)
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            java.lang.Object r5 = r1.getValue()
            com.apple.android.music.library.model.LibraryState r5 = (com.apple.android.music.library.model.LibraryState) r5
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_PINS
            com.apple.android.music.library3.LibraryComposeContentFragment r0 = (com.apple.android.music.library3.LibraryComposeContentFragment) r0
            if (r5 != r1) goto L6f
            com.apple.android.music.library2.LibraryViewModel r5 = r0.getLibraryViewModel()
            com.apple.android.music.library.model.LibraryState r5 = r5.getCurrentLibraryState()
            if (r5 != r1) goto L6f
            com.apple.android.music.library2.LibraryViewModel r5 = r0.getLibraryViewModel()
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.NORMAL
            com.apple.android.music.library.model.LibraryStateInterpretor$State r1 = com.apple.android.music.library.model.LibraryStateInterpretor.generateState(r1)
            java.lang.String r2 = "generateState(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r5.notifyModeChanged(r1)
        L6f:
            java.lang.String r5 = "library / recently_added"
            r0.setPlayActivityFeatureName(r5)
            com.apple.android.music.common.t0 r5 = r0.f44384M
            if (r5 == 0) goto L85
            android.view.View r0 = r0.requireView()
            java.lang.String r1 = "requireView(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r1 = 0
            r5.j(r4, r0, r3, r1)
        L85:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
