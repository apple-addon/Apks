package p300oa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class w implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.EditorialElement f67235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Zb.g f67236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Zb.g f67237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Integer f67238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f67239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f67240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p300oa.q f67241g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> f67242h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> f67243j;

    public w(com.apple.android.music.mediaapi.models.EditorialElement r1, Zb.g r2, Zb.g r3, java.lang.Integer r4, com.apple.android.music.mediaapi.models.MediaEntity r5, java.util.List r6, p300oa.q r7, p308oi.q r8, p308oi.q r9) {
            r0 = this;
            r0.<init>()
            r0.f67235a = r1
            r0.f67236b = r2
            r0.f67237c = r3
            r0.f67238d = r4
            r0.f67239e = r5
            r0.f67240f = r6
            r0.f67241g = r7
            r0.f67242h = r8
            r0.f67243j = r9
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r9, p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
            r8 = this;
            U.d r9 = (U.InterfaceC2404d) r9
            z0.n r10 = (p506z0.InterfaceC6988n) r10
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            java.lang.String r0 = "$this$item"
            kotlin.jvm.internal.l.g(r9, r0)
            r9 = r11 & 17
            r11 = 16
            if (r9 != r11) goto L20
            boolean r9 = r10.j()
            if (r9 != 0) goto L1c
            goto L20
        L1c:
            r10.I()
            goto L5c
        L20:
            com.apple.android.music.mediaapi.models.EditorialElement r1 = r8.f67235a
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r1.getAttributes()
            if (r9 == 0) goto L30
            java.lang.String[] r9 = r9.getResourceTypes()
            if (r9 == 0) goto L30
            int r9 = r9.length
            goto L31
        L30:
            r9 = 0
        L31:
            r11 = 1
            if (r9 <= r11) goto L37
            Zb.g r9 = r8.f67236b
            goto L39
        L37:
            Zb.g r9 = r8.f67237c
        L39:
            z0.E1 r0 = Rb.n.f17013h
            z0.P0 r9 = r0.b(r9)
            oa.v r0 = new oa.v
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r8.f67239e
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> r6 = r8.f67242h
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> r7 = r8.f67243j
            java.lang.Integer r2 = r8.f67238d
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r4 = r8.f67240f
            oa.q r5 = r8.f67241g
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8 = 1904830177(0x718966e1, float:1.3607622E30)
            H0.h r8 = H0.i.c(r8, r11, r0, r10)
            r11 = 56
            p506z0.F.a(r9, r8, r10, r11)
        L5c:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
