package com.apple.mediaservices.amsuikit.pageview.sheets;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4287g implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f52021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O0.i f52022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f52023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f52024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f52025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f52026g;

    public /* synthetic */ C4287g(java.lang.String r2, java.lang.String r3, O0.i r4, p308oi.a r5, int r6, int r7) {
            r1 = this;
            r0 = 0
            r1.f52020a = r0
            r1.<init>()
            r1.f52025f = r2
            r1.f52026g = r3
            r1.f52022c = r4
            r1.f52021b = r5
            r1.f52023d = r6
            r1.f52024e = r7
            return
    }

    public /* synthetic */ C4287g(p308oi.a r2, O0.i r3, S1.H r4, H0.h r5, int r6, int r7) {
            r1 = this;
            r0 = 1
            r1.f52020a = r0
            r1.<init>()
            r1.f52021b = r2
            r1.f52022c = r3
            r1.f52025f = r4
            r1.f52026g = r5
            r1.f52023d = r6
            r1.f52024e = r7
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10) {
            r8 = this;
            int r0 = r8.f52020a
            switch(r0) {
                case 0: goto L2b;
                default: goto L5;
            }
        L5:
            r5 = r9
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r10 = (java.lang.Integer) r10
            r10.getClass()
            int r9 = r8.f52023d
            r9 = r9 | 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r9)
            java.lang.Object r9 = r8.f52026g
            r4 = r9
            H0.h r4 = (H0.h) r4
            int r7 = r8.f52024e
            oi.a r1 = r8.f52021b
            O0.i r2 = r8.f52022c
            java.lang.Object r8 = r8.f52025f
            r3 = r8
            S1.H r3 = (S1.H) r3
            p446w0.C6442l.d(r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L2b:
            r6 = r9
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r7 = r10.intValue()
            java.lang.Object r9 = r8.f52025f
            r0 = r9
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r9 = r8.f52026g
            r1 = r9
            java.lang.String r1 = (java.lang.String) r1
            oi.a r3 = r8.f52021b
            int r4 = r8.f52023d
            int r5 = r8.f52024e
            O0.i r2 = r8.f52022c
            kotlin.Unit r8 = com.apple.mediaservices.amsuikit.pageview.sheets.ErrorViewKt.b(r0, r1, r2, r3, r4, r5, r6, r7)
            return r8
    }
}
