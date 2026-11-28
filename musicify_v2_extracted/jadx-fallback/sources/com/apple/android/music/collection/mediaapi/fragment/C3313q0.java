package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3313q0 implements p308oi.r<X.K, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment f39261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X.C2677d f39262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f39263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f39264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.String, kotlin.Unit> f39265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f39266f;

    public C3313q0(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r1, X.C2677d r2, boolean r3, int r4, p308oi.l r5, p506z0.InterfaceC7000t0 r6) {
            r0 = this;
            r0.<init>()
            r0.f39261a = r1
            r0.f39262b = r2
            r0.f39263c = r3
            r0.f39264d = r4
            r0.f39265e = r5
            r0.f39266f = r6
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(X.K r9, java.lang.Integer r10, p506z0.InterfaceC6988n r11, java.lang.Integer r12) {
            r8 = this;
            X.K r9 = (X.K) r9
            java.lang.Number r10 = (java.lang.Number) r10
            int r2 = r10.intValue()
            r6 = r11
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Number r12 = (java.lang.Number) r12
            int r10 = r12.intValue()
            java.lang.String r11 = "$this$HorizontalPager"
            kotlin.jvm.internal.l.g(r9, r11)
            java.util.HashMap<java.lang.String, java.lang.String> r9 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            z0.t0 r9 = r8.f39266f
            java.lang.Object r9 = r9.getValue()
            java.util.List r9 = (java.util.List) r9
            if (r9 == 0) goto L2a
            java.lang.Object r9 = p042bi.v.e0(r2, r9)
            n7.a$a r9 = (p277n7.a.C0776a) r9
        L28:
            r1 = r9
            goto L2c
        L2a:
            r9 = 0
            goto L28
        L2c:
            if (r1 == 0) goto L46
            boolean r9 = r8.f39263c
            if (r9 == 0) goto L39
            int r9 = r8.f39264d
            if (r2 != r9) goto L39
            r9 = 1
        L37:
            r4 = r9
            goto L3b
        L39:
            r9 = 0
            goto L37
        L3b:
            r7 = r10 & 112(0x70, float:1.57E-43)
            oi.l<java.lang.String, kotlin.Unit> r5 = r8.f39265e
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r0 = r8.f39261a
            X.d r3 = r8.f39262b
            r0.s1(r1, r2, r3, r4, r5, r6, r7)
        L46:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
