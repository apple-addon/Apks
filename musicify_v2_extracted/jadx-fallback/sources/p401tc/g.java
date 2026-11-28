package p401tc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends p263mc.AbstractC5494m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p401tc.g f76238c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.String f76239d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f76240e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f76241f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.lang.Class<?> f76242g = null;

    static {
            tc.g r0 = new tc.g
            r0.<init>()
            p401tc.g.f76238c = r0
            java.lang.Class<tc.g> r0 = p401tc.g.class
            java.lang.String r0 = r0.getSimpleName()
            p401tc.g.f76239d = r0
            java.lang.String r0 = "radio-widget-cache"
            O2.e$a r0 = O2.h.d(r0)
            p401tc.g.f76240e = r0
            p401tc.g.f76241f = r0
            java.lang.Class<com.apple.android.music.widget.RadioWidgetReceiver> r0 = com.apple.android.music.widget.RadioWidgetReceiver.class
            p401tc.g.f76242g = r0
            return
    }

    public g() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p263mc.AbstractC5494m
    public final O2.e.a<java.lang.String> a() {
            r0 = this;
            O2.e$a<java.lang.String> r0 = p401tc.g.f76241f
            return r0
    }

    @Override // p263mc.AbstractC5494m
    public final java.lang.Class<?> b() {
            r0 = this;
            java.lang.Class<?> r0 = p401tc.g.f76242g
            return r0
    }

    @Override // p263mc.AbstractC5494m
    public final boolean c() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p263mc.AbstractC5494m
    public final java.lang.String d() {
            r0 = this;
            java.lang.String r0 = p401tc.g.f76239d
            return r0
    }

    @Override // p263mc.AbstractC5494m
    public final Z2.AbstractC2753f0 e() {
            r0 = this;
            tc.d r0 = p401tc.d.f76228c
            return r0
    }

    @Override // p263mc.AbstractC5494m
    public final java.lang.Object f(boolean r1, p263mc.C5490i r2) {
            r0 = this;
            java.lang.Object r0 = r0.j(r2)
            return r0
    }

    public final java.util.ArrayList i(java.util.List r12) {
            r11 = this;
            r11 = 0
            if (r12 == 0) goto L49
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r12 = r12.iterator()
        Le:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto L48
            java.lang.Object r1 = r12.next()
            r6 = r1
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            java.lang.String r3 = r6.getId()
            if (r3 != 0) goto L23
        L21:
            r2 = r11
            goto L42
        L23:
            java.lang.String r1 = r6.getTitle()
            if (r1 == 0) goto L21
            boolean r2 = Gj.A.Q(r1)
            if (r2 != 0) goto L31
            r4 = r1
            goto L32
        L31:
            r4 = r11
        L32:
            if (r4 != 0) goto L35
            goto L21
        L35:
            java.lang.String r5 = r6.getImageUrl()
            mc.G r2 = new mc.G
            r9 = 0
            r10 = 0
            r7 = 0
            r8 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
        L42:
            if (r2 == 0) goto Le
            r0.add(r2)
            goto Le
        L48:
            return r0
        L49:
            return r11
    }

    public final java.lang.Object j(p150gi.c r5) {
            r4 = this;
            boolean r0 = r5 instanceof p401tc.f
            if (r0 == 0) goto L13
            r0 = r5
            tc.f r0 = (p401tc.f) r0
            int r1 = r0.f76237c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f76237c = r1
            goto L18
        L13:
            tc.f r0 = new tc.f
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r4 = r0.f76235a
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f76237c
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r4)
            goto L50
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r4)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r1 = "filter[featured]"
            java.lang.String r3 = "apple-music-live-radio"
            r4.<init>(r1, r3)
            java.util.Map r4 = p042bi.G.o(r4)
            w9.a r1 = E.a.h()
            r0.f76237c = r2
            java.lang.String r2 = "stations"
            w9.Q r1 = (p455w9.Q) r1
            java.lang.Object r4 = r1.G(r2, r4, r0)
            if (r4 != r5) goto L50
            return r5
        L50:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r4
            if (r4 == 0) goto L5f
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getData()
            if (r4 == 0) goto L5f
            java.util.List r4 = p042bi.n.m0(r4)
            return r4
        L5f:
            r4 = 0
            return r4
    }
}
