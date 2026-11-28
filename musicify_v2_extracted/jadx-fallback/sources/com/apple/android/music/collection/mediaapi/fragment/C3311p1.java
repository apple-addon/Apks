package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3311p1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f39257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.ui.modal.O0 f39258b;

    public C3311p1(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1, com.apple.android.music.ui.modal.O0 r2) {
            r0 = this;
            r0.<init>()
            r0.f39257a = r1
            r0.f39258b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
            r2 = this;
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r4 = r4 & 3
            r0 = 2
            if (r4 != r0) goto L18
            boolean r4 = r3.j()
            if (r4 != 0) goto L14
            goto L18
        L14:
            r3.I()
            goto L47
        L18:
            r4 = -1070704927(0xffffffffc02e56e1, float:-2.7240527)
            r3.P(r4)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r4 = r2.f39257a
            boolean r0 = r3.C(r4)
            com.apple.android.music.ui.modal.O0 r2 = r2.f39258b
            boolean r1 = r3.C(r2)
            r0 = r0 | r1
            java.lang.Object r1 = r3.A()
            if (r0 != 0) goto L35
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r0) goto L3e
        L35:
            com.apple.android.music.collection.mediaapi.fragment.o1 r1 = new com.apple.android.music.collection.mediaapi.fragment.o1
            r0 = 0
            r1.<init>(r4, r0, r2)
            r3.t(r1)
        L3e:
            oi.a r1 = (p308oi.a) r1
            r3.J()
            r2 = 0
            p453w7.I.b(r1, r3, r2)
        L47:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
