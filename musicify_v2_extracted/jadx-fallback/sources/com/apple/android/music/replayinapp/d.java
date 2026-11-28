package com.apple.android.music.replayinapp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.replayinapp.s.d f48510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> f48511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f48512c;

    public d(com.apple.android.music.replayinapp.s.d r1, p308oi.l<? super com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r2, p506z0.InterfaceC7000t0<java.lang.Boolean> r3) {
            r0 = this;
            r0.<init>()
            r0.f48510a = r1
            r0.f48511b = r2
            r0.f48512c = r3
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.A r11, p506z0.InterfaceC6988n r12, java.lang.Integer r13) {
            r10 = this;
            S.A r11 = (S.A) r11
            r7 = r12
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Number r13 = (java.lang.Number) r13
            int r12 = r13.intValue()
            java.lang.String r13 = "$this$DropdownMenu"
            kotlin.jvm.internal.l.g(r11, r13)
            r11 = r12 & 17
            r12 = 16
            if (r11 != r12) goto L21
            boolean r11 = r7.j()
            if (r11 != 0) goto L1d
            goto L21
        L1d:
            r7.I()
            goto L89
        L21:
            z0.E1 r11 = Rb.n.f17014i
            java.lang.Object r11 = r7.y(r11)
            N8.q r11 = (N8.q) r11
            com.apple.android.music.replayinapp.s$d r12 = r10.f48510a
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r12 = r12.f48551a
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
        L33:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L89
            java.lang.Object r13 = r12.next()
            com.apple.android.music.mediaapi.models.MediaEntity r13 = (com.apple.android.music.mediaapi.models.MediaEntity) r13
            w0.M3 r0 = new w0.M3
            r1 = 1
            r0.<init>(r13, r1)
            r1 = 2136283387(0x7f5518fb, float:2.8325527E38)
            r2 = 1
            H0.h r0 = H0.i.c(r1, r2, r0, r7)
            r1 = -333247974(0xffffffffec230a1a, float:-7.8841045E26)
            r7.P(r1)
            boolean r1 = r7.C(r13)
            oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r2 = r10.f48511b
            boolean r3 = r7.O(r2)
            r1 = r1 | r3
            boolean r3 = r7.C(r11)
            r1 = r1 | r3
            java.lang.Object r3 = r7.A()
            if (r1 != 0) goto L6d
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r1) goto L77
        L6d:
            wa.O r3 = new wa.O
            z0.t0<java.lang.Boolean> r1 = r10.f48512c
            r3.<init>(r13, r2, r11, r1)
            r7.t(r3)
        L77:
            r1 = r3
            oi.a r1 = (p308oi.a) r1
            r7.J()
            r8 = 6
            r9 = 508(0x1fc, float:7.12E-43)
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            p446w0.r.b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            goto L33
        L89:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
