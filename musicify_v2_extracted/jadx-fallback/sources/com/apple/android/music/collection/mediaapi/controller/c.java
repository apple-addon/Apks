package com.apple.android.music.collection.mediaapi.controller;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p277n7.a.C0776a f38582a;

    public c(p277n7.a.C0776a r1) {
            r0 = this;
            r0.<init>()
            r0.f38582a = r1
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
            goto L23
        L18:
            n7.a$a r1 = r1.f38582a
            int r3 = p312p1.AbstractC5643a.f67873j
            r3 = 8
            p1.a r1 = r1.f65771h
            r1.a(r2, r3)
        L23:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
