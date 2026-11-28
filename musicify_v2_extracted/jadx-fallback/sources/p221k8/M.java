package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.concerts.l f62069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.s<java.lang.String, java.time.LocalDateTime, java.time.LocalDateTime, java.time.ZoneId, java.lang.String, kotlin.Unit> f62070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N8.q f62071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> f62072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.String, kotlin.Unit> f62073e;

    public M(com.apple.android.music.concerts.l r1, p308oi.s<? super java.lang.String, ? super java.time.LocalDateTime, ? super java.time.LocalDateTime, ? super java.time.ZoneId, ? super java.lang.String, kotlin.Unit> r2, N8.q r3, p308oi.l<? super com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r4, p308oi.l<? super java.lang.String, kotlin.Unit> r5) {
            r0 = this;
            r0.<init>()
            r0.f62069a = r1
            r0.f62070b = r2
            r0.f62071c = r3
            r0.f62072d = r4
            r0.f62073e = r5
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r10, p506z0.InterfaceC6988n r11, java.lang.Integer r12) {
            r9 = this;
            U.d r10 = (U.InterfaceC2404d) r10
            r7 = r11
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Number r12 = (java.lang.Number) r12
            int r11 = r12.intValue()
            java.lang.String r12 = "$this$item"
            kotlin.jvm.internal.l.g(r10, r12)
            r10 = r11 & 17
            r11 = 16
            if (r10 != r11) goto L22
            boolean r10 = r7.j()
            if (r10 != 0) goto L1d
            goto L22
        L1d:
            r7.I()
            goto L9e
        L22:
            com.apple.android.music.concerts.l r10 = r9.f62069a
            r11 = r10
            com.apple.android.music.concerts.l$c r11 = (com.apple.android.music.concerts.l.c) r11
            java.time.LocalDateTime r1 = r11.f42881b
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r11.f42885f
            r12 = 798587510(0x2f997a76, float:2.7917552E-10)
            r7.P(r12)
            oi.s<java.lang.String, java.time.LocalDateTime, java.time.LocalDateTime, java.time.ZoneId, java.lang.String, kotlin.Unit> r12 = r9.f62070b
            boolean r0 = r7.O(r12)
            boolean r3 = r7.C(r10)
            r0 = r0 | r3
            N8.q r3 = r9.f62071c
            boolean r4 = r7.C(r3)
            r0 = r0 | r4
            java.lang.Object r4 = r7.A()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != 0) goto L4d
            if (r4 != r5) goto L56
        L4d:
            androidx.navigation.fragment.f r4 = new androidx.navigation.fragment.f
            r0 = 2
            r4.<init>(r12, r10, r3, r0)
            r7.t(r4)
        L56:
            oi.a r4 = (p308oi.a) r4
            r7.J()
            r10 = 798617292(0x2f99eecc, float:2.8000213E-10)
            r7.P(r10)
            oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r10 = r9.f62072d
            boolean r12 = r7.O(r10)
            boolean r0 = r7.C(r3)
            r12 = r12 | r0
            java.lang.Object r0 = r7.A()
            if (r12 != 0) goto L74
            if (r0 != r5) goto L7c
        L74:
            k8.L r0 = new k8.L
            r0.<init>(r10, r3)
            r7.t(r0)
        L7c:
            r5 = r0
            oi.l r5 = (p308oi.l) r5
            r7.J()
            oi.l<java.lang.String, kotlin.Unit> r6 = r9.f62073e
            r8 = 0
            r0 = 0
            com.apple.android.music.mediaapi.models.DataProvider r3 = r11.f42889j
            p221k8.B.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            O0.i$a r9 = O0.i.a.f14365a
            z0.E1 r10 = Rb.n.f17008c
            java.lang.Object r10 = r7.y(r10)
            bc.l r10 = (p036bc.l) r10
            float r10 = r10.f35823h
            O0.i r9 = S.C2062f1.f(r9, r10)
            E1.M.c(r9, r7)
        L9e:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
