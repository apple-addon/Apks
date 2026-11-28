package com.apple.android.music.library3;

/* JADX INFO: renamed from: com.apple.android.music.library3.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3711t implements p308oi.a<kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f44778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f44779c;

    public C3711t(com.apple.android.music.library3.LibraryComposeContentFragment r1, p506z0.InterfaceC7000t0 r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f44777a = r1
            r0.f44778b = r3
            r0.f44779c = r2
            return
    }

    @Override // p308oi.a
    public final kotlin.Unit invoke() {
            r2 = this;
            float r0 = com.apple.android.music.library3.librarypin.l.f44711a
            java.lang.String r0 = "library / pins"
            com.apple.android.music.library3.LibraryComposeContentFragment r1 = r2.f44777a
            r1.setPlayActivityFeatureName(r0)
            int r0 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            boolean r0 = r2.f44778b
            if (r0 != 0) goto L16
            z0.t0<java.lang.Boolean> r2 = r2.f44779c
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r2.setValue(r0)
        L16:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
