package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.c1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3272c1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f39096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ T0.InterfaceC2347o f39097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f39098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f39099d;

    public C3272c1(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1, T0.InterfaceC2347o r2, p506z0.InterfaceC7000t0 r3, p506z0.InterfaceC7000t0 r4) {
            r0 = this;
            r0.<init>()
            r0.f39096a = r1
            r0.f39097b = r2
            r0.f39098c = r3
            r0.f39099d = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r7 = this;
            r0 = 3
            r5 = r8
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            r8 = r8 & r0
            r9 = 2
            if (r8 != r9) goto L19
            boolean r8 = r5.j()
            if (r8 != 0) goto L15
            goto L19
        L15:
            r5.I()
            goto L69
        L19:
            z0.t0 r8 = r7.f39098c
            java.util.HashMap<java.lang.String, java.lang.String> r9 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            java.lang.Object r8 = r8.getValue()
            java.lang.Number r8 = (java.lang.Number) r8
            int r4 = r8.intValue()
            z0.t0<java.lang.Boolean> r8 = r7.f39099d
            java.lang.Object r8 = r8.getValue()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r2 = r8.booleanValue()
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r8 = r7.f39096a
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r9 = r8.A1()
            boolean r3 = r9.isAnthemEnabled()
            r9 = -1448992749(0xffffffffa9a22013, float:-7.199809E-14)
            r5.P(r9)
            T0.o r7 = r7.f39097b
            boolean r9 = r5.C(r7)
            boolean r1 = r5.C(r8)
            r9 = r9 | r1
            java.lang.Object r1 = r5.A()
            if (r9 != 0) goto L58
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r9) goto L60
        L58:
            b9.N r1 = new b9.N
            r1.<init>(r7, r0, r8)
            r5.t(r1)
        L60:
            oi.a r1 = (p308oi.a) r1
            r5.J()
            r6 = 0
            p453w7.C.b(r1, r2, r3, r4, r5, r6)
        L69:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
