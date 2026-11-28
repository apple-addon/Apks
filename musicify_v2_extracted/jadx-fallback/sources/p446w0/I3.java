package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I3 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f78281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H0.h f78282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H0.h f78283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H0.h f78284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p466x0.C6739i0 f78285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ H0.h f78286g;

    public I3(int r1, H0.h r2, H0.h r3, H0.h r4, H0.h r5, p466x0.C6739i0 r6, H0.h r7) {
            r0 = this;
            r0.<init>()
            r0.f78280a = r1
            r0.f78281b = r2
            r0.f78282c = r3
            r0.f78283d = r4
            r0.f78284e = r5
            r0.f78285f = r6
            r0.f78286g = r7
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
            r9 = this;
            r7 = r10
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Number r11 = (java.lang.Number) r11
            int r10 = r11.intValue()
            r11 = r10 & 3
            r0 = 2
            r1 = 1
            if (r11 == r0) goto L11
            r11 = r1
            goto L12
        L11:
            r11 = 0
        L12:
            r10 = r10 & r1
            boolean r10 = r7.s(r10, r11)
            if (r10 == 0) goto L2c
            H0.h r2 = r9.f78282c
            H0.h r4 = r9.f78284e
            x0.i0 r5 = r9.f78285f
            int r0 = r9.f78280a
            H0.h r1 = r9.f78281b
            H0.h r3 = r9.f78283d
            H0.h r6 = r9.f78286g
            r8 = 0
            p446w0.P3.b(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            goto L2f
        L2c:
            r7.I()
        L2f:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
