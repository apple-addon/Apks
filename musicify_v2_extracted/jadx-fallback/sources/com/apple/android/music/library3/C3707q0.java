package com.apple.android.music.library3;

/* JADX INFO: renamed from: com.apple.android.music.library3.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3707q0 implements p252m1.InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f44755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.F f44756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U1.q f44757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f44758d;

    /* JADX INFO: renamed from: com.apple.android.music.library3.q0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ U1.F f44759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.util.List f44760b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.util.LinkedHashMap f44761c;

        public a(U1.F r1, java.util.List r2, java.util.LinkedHashMap r3) {
                r0 = this;
                r0.f44759a = r1
                r0.f44760b = r2
                r0.f44761c = r3
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(m1.y0.a r3) {
                r2 = this;
                m1.y0$a r3 = (m1.y0.a) r3
                java.util.LinkedHashMap r0 = r2.f44761c
                U1.F r1 = r2.f44759a
                java.util.List r2 = r2.f44760b
                r1.e(r3, r2, r0)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    public C3707q0(p506z0.InterfaceC7000t0 r1, U1.F r2, U1.q r3, p506z0.InterfaceC7000t0 r4) {
            r0 = this;
            r0.<init>()
            r0.f44755a = r1
            r0.f44756b = r2
            r0.f44757c = r3
            r0.f44758d = r4
            return
    }

    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r8, java.util.List<? extends p252m1.Z> r9, long r10) {
            r7 = this;
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            z0.t0 r0 = r7.f44755a
            r0.getValue()
            O1.n r3 = r8.getLayoutDirection()
            U1.q r4 = r7.f44757c
            U1.F r0 = r7.f44756b
            r5 = r9
            r1 = r10
            long r9 = r0.f(r1, r3, r4, r5, r6)
            z0.t0 r11 = r7.f44758d
            r11.getValue()
            r11 = 32
            long r0 = r9 >> r11
            int r11 = (int) r0
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r9 = r9 & r0
            int r9 = (int) r9
            com.apple.android.music.library3.q0$a r10 = new com.apple.android.music.library3.q0$a
            U1.F r7 = r7.f44756b
            r10.<init>(r7, r5, r6)
            bi.y r7 = p042bi.y.f36259a
            m1.b0 r7 = r8.G0(r11, r9, r7, r10)
            return r7
    }
}
