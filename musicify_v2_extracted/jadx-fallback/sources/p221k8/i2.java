package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i2 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f62384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f62385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f62386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p020ai.InterfaceC2826f f62387e;

    public /* synthetic */ i2(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, p020ai.InterfaceC2826f r4, int r5, int r6) {
            r0 = this;
            r0.f62383a = r6
            r0.f62384b = r1
            r0.f62385c = r2
            r0.f62386d = r3
            r0.f62387e = r4
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
            r7 = this;
            int r0 = r7.f62383a
            switch(r0) {
                case 0: goto L2d;
                default: goto L5;
            }
        L5:
            r5 = r8
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r9 = (java.lang.Integer) r9
            r9.getClass()
            r8 = 3121(0xc31, float:4.373E-42)
            int r6 = com.apple.android.music.library3.librarypin.o.m(r8)
            java.lang.Object r8 = r7.f62384b
            r1 = r8
            v7.F r1 = (p435v7.F) r1
            java.lang.Object r8 = r7.f62386d
            r3 = r8
            B7.f r3 = (B7.f) r3
            ai.f r8 = r7.f62387e
            r4 = r8
            H0.h r4 = (H0.h) r4
            java.lang.Object r7 = r7.f62385c
            r2 = r7
            B7.c r2 = (B7.c) r2
            p435v7.E.d(r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L2d:
            r4 = r8
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r9 = (java.lang.Integer) r9
            r9.getClass()
            r8 = 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r8)
            java.lang.Object r8 = r7.f62386d
            r2 = r8
            oi.l r2 = (p308oi.l) r2
            ai.f r8 = r7.f62387e
            r3 = r8
            oi.l r3 = (p308oi.l) r3
            java.lang.Object r8 = r7.f62384b
            r0 = r8
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r7 = r7.f62385c
            r1 = r7
            com.apple.android.music.mediaapi.models.DataProvider r1 = (com.apple.android.music.mediaapi.models.DataProvider) r1
            p221k8.j2.a(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
