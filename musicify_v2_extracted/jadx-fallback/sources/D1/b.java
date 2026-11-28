package D1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2495a;

    public /* synthetic */ b(int r1) {
            r0 = this;
            r0.f2495a = r1
            r0.<init>()
            return
    }

    public b(Uj.A r1) {
            r0 = this;
            r1 = 3
            r0.f2495a = r1
            r0.<init>()
            return
    }

    public static final D1.s b(android.graphics.Typeface r1) {
            E8.d r0 = new E8.d
            r0.<init>(r1)
            D1.s r1 = new D1.s
            r1.<init>(r0)
            return r1
    }

    public static final void c(int r2, java.lang.StringBuilder r3) {
            r0 = 0
        L1:
            if (r0 >= r2) goto L14
            java.lang.String r1 = "?"
            r3.append(r1)
            int r1 = r2 + (-1)
            if (r0 >= r1) goto L11
            java.lang.String r1 = ","
            r3.append(r1)
        L11:
            int r0 = r0 + 1
            goto L1
        L14:
            return
    }

    public static final p319p9.b d(com.apple.android.music.mediaapi.models.MediaEntity r8, int r9, java.lang.Long r10, com.apple.android.music.mediaapi.models.internals.Meta r11, java.util.Map r12) {
            java.lang.String r0 = "urlQueryParams"
            kotlin.jvm.internal.l.g(r12, r0)
            r0 = 0
            p9.b r1 = new p9.b     // Catch: java.lang.Exception -> Lc7
            r1.<init>()     // Catch: java.lang.Exception -> Lc7
            java.lang.String r2 = r8.getId()     // Catch: java.lang.Exception -> Lc7
            kotlin.jvm.internal.l.d(r2)     // Catch: java.lang.Exception -> Lc7
            r1.f68166a = r2     // Catch: java.lang.Exception -> Lc7
            java.lang.String r2 = r8.getType()     // Catch: java.lang.Exception -> Lc7
            kotlin.jvm.internal.l.d(r2)     // Catch: java.lang.Exception -> Lc7
            r1.f68167b = r2     // Catch: java.lang.Exception -> Lc7
            boolean r2 = r8 instanceof com.apple.android.music.mediaapi.models.Recommendation     // Catch: java.lang.Exception -> Lc7
            if (r2 == 0) goto L25
            r2 = r8
            com.apple.android.music.mediaapi.models.Recommendation r2 = (com.apple.android.music.mediaapi.models.Recommendation) r2     // Catch: java.lang.Exception -> Lc7
            goto L26
        L25:
            r2 = r0
        L26:
            if (r2 == 0) goto L2e
            java.lang.String r2 = r2.getParentId()     // Catch: java.lang.Exception -> Lc7
            if (r2 != 0) goto L30
        L2e:
            java.lang.String r2 = ""
        L30:
            r1.f68168c = r2     // Catch: java.lang.Exception -> Lc7
            r1.f68169d = r9     // Catch: java.lang.Exception -> Lc7
            int r9 = r12.hashCode()     // Catch: java.lang.Exception -> Lc7
            r1.f68170e = r9     // Catch: java.lang.Exception -> Lc7
            r9 = r8
            com.apple.android.music.mediaapi.models.Recommendation r9 = (com.apple.android.music.mediaapi.models.Recommendation) r9     // Catch: java.lang.Exception -> Lc7
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r9.getAttributes()     // Catch: java.lang.Exception -> Lc7
            if (r12 == 0) goto L48
            java.lang.String r12 = r12.getNextUpdateDate()     // Catch: java.lang.Exception -> Lc7
            goto L49
        L48:
            r12 = r0
        L49:
            r2 = 60
            if (r12 == 0) goto L70
            java.text.SimpleDateFormat r4 = new java.text.SimpleDateFormat     // Catch: java.text.ParseException -> L6c java.lang.Exception -> Lc7
            java.lang.String r5 = "yyyy-MM-dd'T'HH:mm:ss'Z'"
            r4.<init>(r5)     // Catch: java.text.ParseException -> L6c java.lang.Exception -> Lc7
            java.util.Date r12 = r4.parse(r12)     // Catch: java.text.ParseException -> L6c java.lang.Exception -> Lc7
            long r4 = r12.getTime()     // Catch: java.text.ParseException -> L6c java.lang.Exception -> Lc7
            r12 = 1000(0x3e8, float:1.401E-42)
            long r6 = (long) r12     // Catch: java.text.ParseException -> L6c java.lang.Exception -> Lc7
            long r4 = r4 / r6
            r9.getId()     // Catch: java.text.ParseException -> L6c java.lang.Exception -> Lc7
            C9.G.e()     // Catch: java.text.ParseException -> L6c java.lang.Exception -> Lc7
            long r6 = C9.G.e()     // Catch: java.text.ParseException -> L6c java.lang.Exception -> Lc7
            long r4 = r4 - r6
            goto L71
        L6c:
            r9 = move-exception
            r9.getMessage()     // Catch: java.lang.Exception -> Lc7
        L70:
            r4 = r2
        L71:
            long r6 = C9.G.e()     // Catch: java.lang.Exception -> Lc7
            long r4 = r4 + r6
            java.lang.Long r9 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Exception -> Lc7
            r1.f68171f = r9     // Catch: java.lang.Exception -> Lc7
            if (r10 == 0) goto L82
            long r2 = r10.longValue()     // Catch: java.lang.Exception -> Lc7
        L82:
            long r9 = C9.G.e()     // Catch: java.lang.Exception -> Lc7
            long r2 = r2 + r9
            java.lang.Long r9 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Exception -> Lc7
            r1.f68172g = r9     // Catch: java.lang.Exception -> Lc7
            gk.r r9 = p474x9.a2.f83369a     // Catch: java.lang.Exception -> Lc7
            r9.getClass()     // Catch: java.lang.Exception -> Lc7
            com.apple.android.music.mediaapi.models.internals.Meta$Companion r10 = com.apple.android.music.mediaapi.models.internals.Meta.Companion     // Catch: java.lang.Exception -> Lc7
            bk.c r10 = r10.serializer()     // Catch: java.lang.Exception -> Lc7
            bk.c r10 = p066ck.a.b(r10)     // Catch: java.lang.Exception -> Lc7
            java.lang.String r9 = r9.d(r10, r11)     // Catch: java.lang.Exception -> Lc7
            r1.f68173h = r9     // Catch: java.lang.Exception -> Lc7
            java.lang.String r8 = p474x9.a2.d(r8)     // Catch: java.lang.Exception -> Lc7
            r1.f68174i = r8     // Catch: java.lang.Exception -> Lc7
            int r8 = r8.length()     // Catch: java.lang.Exception -> Lc7
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Exception -> Lc7
            r1.f68175j = r8     // Catch: java.lang.Exception -> Lc7
            java.lang.String r8 = r1.f68166a     // Catch: java.lang.Exception -> Lc7
            if (r8 == 0) goto Lc1
            java.lang.String r8 = r1.f68167b     // Catch: java.lang.Exception -> Lc7
            if (r8 == 0) goto Lbb
            return r1
        Lbb:
            java.lang.String r8 = "type"
            kotlin.jvm.internal.l.m(r8)     // Catch: java.lang.Exception -> Lc7
            throw r0     // Catch: java.lang.Exception -> Lc7
        Lc1:
            java.lang.String r8 = "id"
            kotlin.jvm.internal.l.m(r8)     // Catch: java.lang.Exception -> Lc7
            throw r0     // Catch: java.lang.Exception -> Lc7
        Lc7:
            return r0
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f2495a
            switch(r2) {
                case 1: goto L17;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.h0()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L17:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            java.lang.String r2 = r2.q()
            return r2
    }
}
