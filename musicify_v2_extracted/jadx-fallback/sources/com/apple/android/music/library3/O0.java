package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O0 implements p308oi.q<V.InterfaceC2530v, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Q7.e f44492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U5.C2449x f44493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.U0 f44494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ X.C2680g f44495d;

    public O0(Q7.e r1, U5.C2449x r2, com.apple.android.music.collection.mediaapi.fragment.U0 r3, X.C2680g r4) {
            r0 = this;
            r0.<init>()
            r0.f44492a = r1
            r0.f44493b = r2
            r0.f44494c = r3
            r0.f44495d = r4
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(V.InterfaceC2530v r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r6 = this;
            V.v r7 = (V.InterfaceC2530v) r7
            r4 = r8
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            java.lang.String r9 = "$this$item"
            kotlin.jvm.internal.l.g(r7, r9)
            r7 = r8 & 17
            r8 = 16
            if (r7 != r8) goto L21
            boolean r7 = r4.j()
            if (r7 != 0) goto L1d
            goto L21
        L1d:
            r4.I()
            goto L2d
        L21:
            X.g r3 = r6.f44495d
            U5.x r1 = r6.f44493b
            com.apple.android.music.collection.mediaapi.fragment.U0 r2 = r6.f44494c
            Q7.e r0 = r6.f44492a
            r5 = 0
            com.apple.android.music.library3.C3716v0.b(r0, r1, r2, r3, r4, r5)
        L2d:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
