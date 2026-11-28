package p378s7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.C3348b f75428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f75429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p378s7.C6283b f75430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f75431d;

    public r(com.apple.android.music.collection.mediaapi.viewmodel.C3348b r1, O0.i r2, p378s7.C6283b r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f75428a = r1
            r0.f75429b = r2
            r0.f75430c = r3
            r0.f75431d = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
            r12 = this;
            r5 = r13
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r14 = (java.lang.Number) r14
            int r13 = r14.intValue()
            r14 = 3
            r13 = r13 & r14
            r0 = 2
            if (r13 != r0) goto L19
            boolean r13 = r5.j()
            if (r13 != 0) goto L15
            goto L19
        L15:
            r5.I()
            goto L7d
        L19:
            com.apple.android.music.collection.mediaapi.viewmodel.b r13 = r12.f75428a
            com.apple.android.music.collection.mediaapi.viewmodel.a r0 = r13.f39611a
            com.apple.android.music.collection.mediaapi.viewmodel.a r1 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.LOADING
            s7.b r2 = r12.f75430c
            if (r0 == r1) goto L48
            com.apple.android.music.collection.mediaapi.viewmodel.a r1 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.DOWNLOADING
            if (r0 != r1) goto L28
            goto L48
        L28:
            r14 = -1602926160(0xffffffffa07549b0, float:-2.0776688E-19)
            r5.P(r14)
            int r14 = r12.f75431d
            r0 = 6
            b1.d r0 = p411u1.f.b(r14, r5, r0)
            int r13 = r13.f39612b
            java.lang.String r1 = O1.q.s(r5, r13)
            long r3 = r2.f75352e
            O0.i r2 = r12.f75429b
            r6 = 0
            r7 = 0
            p446w0.R1.c(r0, r1, r2, r3, r5, r6, r7)
            r5.J()
            goto L7d
        L48:
            r13 = -1603227418(0xffffffffa070b0e6, float:-2.0387322E-19)
            r5.P(r13)
            r13 = 9
            float r13 = (float) r13
            O0.i r12 = r12.f75429b
            O0.i r12 = S.O0.f(r12, r13)
            r13 = 1065353216(0x3f800000, float:1.0)
            O0.i r0 = S.C2062f1.d(r12, r13)
            r12 = r2
            long r1 = r12.f75353f
            X0.j r6 = new X0.j
            float r13 = (float) r14
            float r9 = com.apple.android.music.utils.ExtensionsKt.B(r13, r5)
            r7 = 0
            r11 = 30
            r10 = 0
            r8 = 0
            r6.<init>(r7, r8, r9, r10, r11)
            long r3 = r12.f75352e
            r9 = 4096(0x1000, float:5.74E-42)
            r8 = r5
            r5 = r6
            r6 = 0
            Tb.c.a(r0, r1, r3, r5, r6, r7, r8, r9)
            r5 = r8
            r5.J()
        L7d:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
