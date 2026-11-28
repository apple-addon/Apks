package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.time.LocalDateTime f61897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f61898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f61899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> f61900d;

    public A(java.time.LocalDateTime r1, p308oi.a<kotlin.Unit> r2, com.apple.android.music.mediaapi.models.MediaEntity r3, p308oi.l<? super com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r4) {
            r0 = this;
            r0.<init>()
            r0.f61897a = r1
            r0.f61898b = r2
            r0.f61899c = r3
            r0.f61900d = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r8 = this;
            r6 = r9
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Number r10 = (java.lang.Number) r10
            int r9 = r10.intValue()
            r9 = r9 & 3
            r10 = 2
            if (r9 != r10) goto L1a
            boolean r9 = r6.j()
            if (r9 != 0) goto L15
            goto L1a
        L15:
            r6.I()
            goto L16e
        L1a:
            java.time.LocalDateTime r9 = r8.f61897a
            java.time.DayOfWeek r0 = r9.getDayOfWeek()
            java.time.format.TextStyle r1 = java.time.format.TextStyle.FULL_STANDALONE
            java.util.Locale r2 = java.util.Locale.getDefault()
            java.lang.String r0 = r0.getDisplayName(r1, r2)
            com.apple.android.music.utils.i r1 = com.apple.android.music.utils.C4153i.f51285a
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r2 = "MMMM d, yyyy"
            java.lang.String r1 = android.text.format.DateFormat.getBestDateTimePattern(r1, r2)
            java.time.format.DateTimeFormatter r1 = java.time.format.DateTimeFormatter.ofPattern(r1)
            java.util.Locale r2 = java.util.Locale.getDefault()
            java.time.format.DecimalStyle r2 = java.time.format.DecimalStyle.of(r2)
            java.time.format.DateTimeFormatter r1 = r1.withDecimalStyle(r2)
            java.lang.String r1 = r9.format(r1)
            java.lang.String r2 = "format(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.String r2 = " • "
            java.lang.String r0 = J3.C1334e.a(r1, r2, r0)
            z0.E1 r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r1 = r6.y(r1)
            android.content.Context r1 = (android.content.Context) r1
            r2 = 0
            java.lang.String r1 = com.apple.android.music.utils.C4153i.o(r1, r9, r2)
            r9 = 2132018027(0x7f14036b, float:1.967435E38)
            java.lang.String r4 = O1.q.s(r6, r9)
            oi.a<kotlin.Unit> r3 = r8.f61898b
            java.lang.String r5 = "concert_add_to_calendar_button"
            r2 = 2131231664(0x7f0803b0, float:1.8079415E38)
            r7 = 196992(0x30180, float:2.76045E-40)
            p221k8.B.b(r0, r1, r2, r3, r4, r5, r6, r7)
            O0.i$a r9 = O0.i.a.f14365a
            float r0 = p221k8.C.f61912a
            r1 = 0
            O0.i r9 = S.O0.h(r9, r0, r1, r10)
            java.lang.String r10 = "concert_details_divider"
            O0.i r0 = com.apple.android.music.utils.ExtensionsKt.b(r9, r10, r6)
            r9 = 2131165680(0x7f0701f0, float:1.7945584E38)
            float r1 = E1.M.f(r6, r9)
            z0.E1 r9 = Rb.n.f17009d
            java.lang.Object r9 = r6.y(r9)
            bc.a r9 = (p036bc.a) r9
            long r2 = r9.f35622I
            r5 = 0
            r4 = r6
            r6 = 0
            p446w0.C1.a(r0, r1, r2, r4, r5, r6)
            r6 = r4
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r8.f61899c
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r9.getAttributes()
            r0 = 0
            if (r10 == 0) goto Lab
            com.apple.android.music.mediaapi.models.internals.StructuredAddress r10 = r10.getStructuredAddress()
            goto Lac
        Lab:
            r10 = r0
        Lac:
            if (r10 == 0) goto Lb3
            java.lang.String r1 = r10.getAddress()
            goto Lb4
        Lb3:
            r1 = r0
        Lb4:
            if (r10 == 0) goto Lbb
            java.lang.String r2 = r10.getCity()
            goto Lbc
        Lbb:
            r2 = r0
        Lbc:
            if (r10 == 0) goto Lc2
            java.lang.String r0 = r10.getRegion()
        Lc2:
            if (r1 == 0) goto Lf7
            int r10 = r1.length()
            if (r10 != 0) goto Lcb
            goto Lf7
        Lcb:
            if (r2 == 0) goto Lf7
            int r10 = r2.length()
            if (r10 != 0) goto Ld4
            goto Lf7
        Ld4:
            if (r0 == 0) goto Lf7
            int r10 = r0.length()
            if (r10 != 0) goto Ldd
            goto Lf7
        Ldd:
            r10 = -955806335(0xffffffffc7078d81, float:-34701.504)
            r6.P(r10)
            r10 = 2132018550(0x7f140576, float:1.967541E38)
            java.lang.Object[] r0 = new java.lang.Object[]{r1, r2, r0}
            java.lang.String r10 = O1.q.r(r10, r0, r6)
            java.lang.String r2 = com.apple.android.music.utils.ExtensionsKt.c(r10)
            r6.J()
        Lf5:
            r1 = r2
            goto L12e
        Lf7:
            if (r2 == 0) goto L122
            int r10 = r2.length()
            if (r10 != 0) goto L100
            goto L122
        L100:
            if (r0 == 0) goto L122
            int r10 = r0.length()
            if (r10 != 0) goto L109
            goto L122
        L109:
            r10 = -955611438(0xffffffffc70a86d2, float:-35462.82)
            r6.P(r10)
            r10 = 2132018551(0x7f140577, float:1.9675412E38)
            java.lang.Object[] r0 = new java.lang.Object[]{r2, r0}
            java.lang.String r10 = O1.q.r(r10, r0, r6)
            java.lang.String r2 = com.apple.android.music.utils.ExtensionsKt.c(r10)
            r6.J()
            goto Lf5
        L122:
            r10 = -955488244(0xffffffffc70c680c, float:-35944.047)
            r6.P(r10)
            r6.J()
            if (r2 != 0) goto Lf5
            r1 = r0
        L12e:
            java.lang.String r0 = r9.getTitle()
            r10 = -585002139(0xffffffffdd219365, float:-7.276725E17)
            r6.P(r10)
            oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r8 = r8.f61900d
            boolean r10 = r6.O(r8)
            boolean r2 = r6.C(r9)
            r10 = r10 | r2
            java.lang.Object r2 = r6.A()
            if (r10 != 0) goto L14d
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r10) goto L156
        L14d:
            c9.b r2 = new c9.b
            r10 = 1
            r2.<init>(r8, r10, r9)
            r6.t(r2)
        L156:
            r3 = r2
            oi.a r3 = (p308oi.a) r3
            r6.J()
            r8 = 2132018029(0x7f14036d, float:1.9674353E38)
            java.lang.String r4 = O1.q.s(r6, r8)
            r2 = 2131231665(0x7f0803b1, float:1.8079417E38)
            java.lang.String r5 = "concert_venue_location_button"
            r7 = 196992(0x30180, float:2.76045E-40)
            p221k8.B.b(r0, r1, r2, r3, r4, r5, r6, r7)
        L16e:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
