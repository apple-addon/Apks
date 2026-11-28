package com.apple.mediaservices.amsuikit.pageview.sheets;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4288h implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f52028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f52029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f52030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p020ai.InterfaceC2826f f52031e;

    public /* synthetic */ C4288h(java.lang.String r2, p308oi.a r3, p308oi.a r4, int r5) {
            r1 = this;
            r0 = 0
            r1.f52027a = r0
            r1.<init>()
            r1.f52029c = r2
            r1.f52030d = r3
            r1.f52031e = r4
            r1.f52028b = r5
            return
    }

    public /* synthetic */ C4288h(p446w0.i6 r2, p506z0.InterfaceC7000t0 r3, H0.h r4, int r5) {
            r1 = this;
            r0 = 1
            r1.f52027a = r0
            r1.<init>()
            r1.f52029c = r2
            r1.f52030d = r3
            r1.f52031e = r4
            r1.f52028b = r5
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r7, java.lang.Object r8) {
            r6 = this;
            int r0 = r6.f52027a
            switch(r0) {
                case 0: goto L26;
                default: goto L5;
            }
        L5:
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Integer r8 = (java.lang.Integer) r8
            r8.getClass()
            int r8 = r6.f52028b
            r8 = r8 | 1
            int r8 = com.apple.android.music.library3.librarypin.o.m(r8)
            ai.f r0 = r6.f52031e
            H0.h r0 = (H0.h) r0
            java.lang.Object r1 = r6.f52029c
            w0.i6 r1 = (p446w0.i6) r1
            java.lang.Object r6 = r6.f52030d
            z0.t0 r6 = (p506z0.InterfaceC7000t0) r6
            p466x0.K.c(r1, r6, r0, r7, r8)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L26:
            r4 = r7
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r5 = r8.intValue()
            java.lang.Object r7 = r6.f52029c
            r0 = r7
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r7 = r6.f52030d
            r1 = r7
            oi.a r1 = (p308oi.a) r1
            ai.f r7 = r6.f52031e
            r2 = r7
            oi.a r2 = (p308oi.a) r2
            int r3 = r6.f52028b
            kotlin.Unit r6 = com.apple.mediaservices.amsuikit.pageview.sheets.ErrorViewKt.e(r0, r1, r2, r3, r4, r5)
            return r6
    }
}
