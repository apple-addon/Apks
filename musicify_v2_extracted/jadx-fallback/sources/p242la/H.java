package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f63553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f63554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p242la.m2 f63555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f63556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f63557e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f63558f;

    public H(boolean r1, com.apple.android.music.mediaapi.models.MediaEntity r2, p242la.m2 r3, java.lang.String r4, float r5, boolean r6) {
            r0 = this;
            r0.<init>()
            r0.f63553a = r1
            r0.f63554b = r2
            r0.f63555c = r3
            r0.f63556d = r4
            r0.f63557e = r5
            r0.f63558f = r6
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r7 = this;
            r6 = r8
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            r8 = r8 & 3
            r9 = 2
            if (r8 != r9) goto L19
            boolean r8 = r6.j()
            if (r8 != 0) goto L15
            goto L19
        L15:
            r6.I()
            goto L67
        L19:
            boolean r8 = r7.f63553a
            la.m2 r5 = r7.f63555c
            if (r8 == 0) goto L36
            r8 = 441284600(0x1a4d77f8, float:4.2489916E-23)
            r6.P(r8)
            la.i2 r4 = p242la.i2.Landscape
            java.lang.String r3 = r7.f63556d
            float r0 = r7.f63557e
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r7.f63554b
            r1 = 3072(0xc00, float:4.305E-42)
            p242la.I.g(r0, r1, r2, r3, r4, r5, r6)
            r6.J()
            goto L67
        L36:
            boolean r8 = r7.f63558f
            if (r8 == 0) goto L51
            r8 = 441289335(0x1a4d8a77, float:4.2504857E-23)
            r6.P(r8)
            la.i2 r4 = p242la.i2.Portrait
            java.lang.String r3 = r7.f63556d
            float r0 = r7.f63557e
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r7.f63554b
            r1 = 3072(0xc00, float:4.305E-42)
            p242la.I.g(r0, r1, r2, r3, r4, r5, r6)
            r6.J()
            goto L67
        L51:
            r8 = 441293118(0x1a4d993e, float:4.2516794E-23)
            r6.P(r8)
            java.lang.String r2 = r7.f63556d
            float r3 = r7.f63557e
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r7.f63554b
            java.lang.String r1 = r5.f64076a
            r5 = 0
            r4 = r6
            p242la.I.e(r0, r1, r2, r3, r4, r5)
            r6.J()
        L67:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
