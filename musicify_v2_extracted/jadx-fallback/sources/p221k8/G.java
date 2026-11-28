package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.concerts.l f61970a;

    public G(com.apple.android.music.concerts.l r1) {
            r0 = this;
            r0.<init>()
            r0.f61970a = r1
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
            com.apple.android.music.concerts.l r7 = r7.f61970a
            com.apple.android.music.concerts.l$c r7 = (com.apple.android.music.concerts.l.c) r7
            com.apple.android.music.mediaapi.models.MediaEntity r8 = r7.f42884e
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
            com.apple.android.music.mediaapi.models.MediaEntity r8 = r7.f42884e
            java.lang.String r1 = r8.getImageUrl()
            java.time.LocalDateTime r3 = r7.f42881b
            java.lang.String r8 = r8.getTitle()
            if (r8 != 0) goto L4e
            java.lang.String r8 = r7.f42880a
        L4e:
            r4 = r8
            r0 = 0
            r6 = 0
            p221k8.C5235w.a(r0, r1, r2, r3, r4, r5, r6)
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
