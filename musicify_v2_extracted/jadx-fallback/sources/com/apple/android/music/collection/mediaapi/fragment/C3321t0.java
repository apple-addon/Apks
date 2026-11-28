package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3321t0 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment f39290a;

    public C3321t0(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f39290a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r8 = this;
            r5 = r9
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r10 = (java.lang.Number) r10
            int r9 = r10.intValue()
            r9 = r9 & 3
            r10 = 2
            if (r9 != r10) goto L19
            boolean r9 = r5.j()
            if (r9 != 0) goto L15
            goto L19
        L15:
            r5.I()
            goto L34
        L19:
            r9 = 2131231945(0x7f0804c9, float:1.8079985E38)
            r10 = 54
            b1.d r0 = p411u1.f.b(r9, r5, r10)
            long r3 = V0.C2558y.f23304b
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r8 = r8.f39290a
            r9 = 2132019199(0x7f1407ff, float:1.9676726E38)
            java.lang.String r1 = r8.getString(r9)
            r2 = 0
            r6 = 3072(0xc00, float:4.305E-42)
            r7 = 4
            p446w0.R1.c(r0, r1, r2, r3, r5, r6, r7)
        L34:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
