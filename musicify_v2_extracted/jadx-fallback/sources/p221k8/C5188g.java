package p221k8;

/* JADX INFO: renamed from: k8.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5188g implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.concerts.c f62363a;

    public C5188g(com.apple.android.music.concerts.c r1) {
            r0 = this;
            r0.<init>()
            r0.f62363a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r8, p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r7 = this;
            U.d r8 = (U.InterfaceC2404d) r8
            r5 = r9
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r10 = (java.lang.Number) r10
            int r9 = r10.intValue()
            java.lang.String r10 = "$this$item"
            kotlin.jvm.internal.l.g(r8, r10)
            r8 = r9 & 17
            r9 = 16
            if (r8 != r9) goto L21
            boolean r8 = r5.j()
            if (r8 != 0) goto L1d
            goto L21
        L1d:
            r5.I()
            goto L67
        L21:
            com.apple.android.music.concerts.c r7 = r7.f62363a
            com.apple.android.music.concerts.c$c r7 = (com.apple.android.music.concerts.c.C0512c) r7
            com.apple.android.music.mediaapi.models.MediaEntity r8 = r7.f42877a
            java.lang.String r8 = r8.getArtworkBGColor()
            if (r8 == 0) goto L3c
            int r8 = com.apple.android.music.utils.F.o(r8)
            long r8 = F3.m.c(r8)
            V0.y r10 = new V0.y
            r10.<init>(r8)
        L3a:
            r2 = r10
            goto L3e
        L3c:
            r10 = 0
            goto L3a
        L3e:
            r8 = 2132020102(0x7f140b86, float:1.9678558E38)
            java.lang.String r3 = O1.q.s(r5, r8)
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r7.f42877a
            java.lang.String r1 = r7.getImageUrl()
            java.lang.String r4 = r7.getTitle()
            r0 = 0
            r6 = 0
            p221k8.C5173b.a(r0, r1, r2, r3, r4, r5, r6)
            O0.i$a r7 = O0.i.a.f14365a
            z0.E1 r8 = Rb.n.f17008c
            java.lang.Object r8 = r5.y(r8)
            bc.l r8 = (p036bc.l) r8
            float r8 = r8.f35823h
            O0.i r7 = S.C2062f1.f(r7, r8)
            E1.M.c(r7, r5)
        L67:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
