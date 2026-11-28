package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class S implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f44512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f44513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p020ai.InterfaceC2826f f44514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f44515e;

    public /* synthetic */ S(java.lang.Object r1, p020ai.InterfaceC2826f r2, p308oi.a r3, int r4, int r5) {
            r0 = this;
            r0.f44511a = r5
            r0.f44513c = r1
            r0.f44514d = r2
            r0.f44515e = r3
            r0.f44512b = r4
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.f44511a
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            switch(r0) {
                case 0: goto L24;
                default: goto L9;
            }
        L9:
            r4.intValue()
            int r4 = r2.f44512b
            r4 = r4 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            java.lang.Object r0 = r2.f44513c
            j8.c r0 = (p200j8.C5094c) r0
            ai.f r1 = r2.f44514d
            oi.a r1 = (p308oi.a) r1
            oi.a r2 = r2.f44515e
            p221k8.C5202k1.b(r0, r1, r2, r3, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L24:
            r4.getClass()
            int r4 = r2.f44512b
            r4 = r4 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            ai.f r0 = r2.f44514d
            U5.x r0 = (U5.C2449x) r0
            oi.a r1 = r2.f44515e
            X.g r1 = (X.C2680g) r1
            java.lang.Object r2 = r2.f44513c
            Q7.e r2 = (Q7.e) r2
            com.apple.android.music.library3.C3716v0.d(r2, r0, r1, r3, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
