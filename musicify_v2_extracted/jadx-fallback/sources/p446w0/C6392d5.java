package p446w0;

/* JADX INFO: renamed from: w0.d5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6392d5 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.h f79063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f79064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H0.h f79065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p507z1.X f79066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f79067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f79068f;

    public C6392d5(H0.h r1, H0.h r2, H0.h r3, p507z1.X r4, long r5, long r7) {
            r0 = this;
            r0.<init>()
            r0.f79063a = r1
            r0.f79064b = r2
            r0.f79065c = r3
            r0.f79066d = r4
            r0.f79067e = r5
            r0.f79068f = r7
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r11, java.lang.Integer r12) {
            r10 = this;
            r8 = r11
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            java.lang.Number r12 = (java.lang.Number) r12
            int r11 = r12.intValue()
            r12 = r11 & 3
            r0 = 2
            r1 = 1
            if (r12 == r0) goto L11
            r12 = r1
            goto L12
        L11:
            r12 = 0
        L12:
            r11 = r11 & r1
            boolean r11 = r8.s(r11, r12)
            if (r11 == 0) goto L33
            r11 = -168976609(0xfffffffff5ed9f1f, float:-6.0244224E32)
            r8.P(r11)
            H0.h r0 = r10.f79064b
            z1.X r3 = r10.f79066d
            long r4 = r10.f79067e
            H0.h r1 = r10.f79063a
            H0.h r2 = r10.f79065c
            long r6 = r10.f79068f
            r9 = 0
            p446w0.C6427i5.a(r0, r1, r2, r3, r4, r6, r8, r9)
            r8.J()
            goto L36
        L33:
            r8.I()
        L36:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
