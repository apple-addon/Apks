package com.apple.android.music.library3;

/* JADX INFO: renamed from: com.apple.android.music.library3.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3698m implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f44728b;

    public C3698m(com.apple.android.music.library3.LibraryComposeContentFragment r1, p506z0.InterfaceC7000t0 r2) {
            r0 = this;
            r0.<init>()
            r0.f44727a = r1
            r0.f44728b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
            r1 = this;
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r3 = r3 & 3
            r0 = 2
            if (r3 != r0) goto L18
            boolean r3 = r2.j()
            if (r3 != 0) goto L14
            goto L18
        L14:
            r2.I()
            goto L28
        L18:
            int r3 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            z0.t0 r3 = r1.f44728b
            java.lang.Object r3 = r3.getValue()
            java.util.List r3 = (java.util.List) r3
            com.apple.android.music.library3.LibraryComposeContentFragment r1 = r1.f44727a
            r0 = 0
            r1.v1(r3, r2, r0)
        L28:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
