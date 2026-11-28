package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class K0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f62036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f62037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f62038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f62039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p020ai.InterfaceC2826f f62040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f62041g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p020ai.InterfaceC2826f f62042h;

    public /* synthetic */ K0(int r1, H0.h r2, H0.h r3, H0.h r4, H0.h r5, S.t1 r6, H0.h r7, int r8) {
            r0 = this;
            r8 = 1
            r0.f62035a = r8
            r0.<init>()
            r0.f62036b = r1
            r0.f62037c = r2
            r0.f62038d = r3
            r0.f62039e = r4
            r0.f62040f = r5
            r0.f62041g = r6
            r0.f62042h = r7
            return
    }

    public /* synthetic */ K0(N8.q r2, java.util.Set r3, com.apple.android.music.mediaapi.models.MediaEntity[] r4, p308oi.l r5, p308oi.a r6, p308oi.a r7, int r8) {
            r1 = this;
            r0 = 0
            r1.f62035a = r0
            r1.<init>()
            r1.f62037c = r2
            r1.f62038d = r3
            r1.f62039e = r4
            r1.f62040f = r5
            r1.f62041g = r6
            r1.f62042h = r7
            r1.f62036b = r8
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r11, java.lang.Object r12) {
            r10 = this;
            int r0 = r10.f62035a
            switch(r0) {
                case 0: goto L39;
                default: goto L5;
            }
        L5:
            r8 = r11
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            java.lang.Integer r12 = (java.lang.Integer) r12
            r12.getClass()
            r11 = 24577(0x6001, float:3.444E-41)
            int r9 = com.apple.android.music.library3.librarypin.o.m(r11)
            java.lang.Object r11 = r10.f62038d
            r3 = r11
            H0.h r3 = (H0.h) r3
            java.lang.Object r11 = r10.f62039e
            r4 = r11
            H0.h r4 = (H0.h) r4
            ai.f r11 = r10.f62040f
            r5 = r11
            H0.h r5 = (H0.h) r5
            java.lang.Object r11 = r10.f62041g
            r6 = r11
            S.t1 r6 = (S.t1) r6
            ai.f r11 = r10.f62042h
            r7 = r11
            H0.h r7 = (H0.h) r7
            int r1 = r10.f62036b
            java.lang.Object r10 = r10.f62037c
            r2 = r10
            H0.h r2 = (H0.h) r2
            p331q0.C5797z0.c(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L39:
            r6 = r11
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Integer r12 = (java.lang.Integer) r12
            r12.intValue()
            int r11 = r10.f62036b
            r11 = r11 | 1
            int r7 = com.apple.android.music.library3.librarypin.o.m(r11)
            java.lang.Object r11 = r10.f62037c
            r0 = r11
            N8.q r0 = (N8.q) r0
            java.lang.Object r11 = r10.f62038d
            r1 = r11
            java.util.Set r1 = (java.util.Set) r1
            java.lang.Object r11 = r10.f62039e
            r2 = r11
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r2
            ai.f r11 = r10.f62040f
            r3 = r11
            oi.l r3 = (p308oi.l) r3
            java.lang.Object r11 = r10.f62041g
            r4 = r11
            oi.a r4 = (p308oi.a) r4
            ai.f r10 = r10.f62042h
            r5 = r10
            oi.a r5 = (p308oi.a) r5
            p221k8.M0.b(r0, r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
