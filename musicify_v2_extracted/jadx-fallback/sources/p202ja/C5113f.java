package p202ja;

/* JADX INFO: renamed from: ja.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.preferences.AppStatePreferencesManager$clearAllPreferencesInternal$2", f = "AppStatePreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class C5113f extends p150gi.i implements p308oi.p<O2.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f60805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f60806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f60807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f60808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f60809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f60810f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f60811g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f60812h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f60813j;

    public C5113f(long r1, boolean r3, boolean r4, boolean r5, boolean r6, boolean r7, java.lang.String r8, int r9, kotlin.coroutines.Continuation<? super p202ja.C5113f> r10) {
            r0 = this;
            r0.f60806b = r1
            r0.f60807c = r3
            r0.f60808d = r4
            r0.f60809e = r5
            r0.f60810f = r6
            r0.f60811g = r7
            r0.f60812h = r8
            r0.f60813j = r9
            r1 = 2
            r0.<init>(r1, r10)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r12, kotlin.coroutines.Continuation<?> r13) {
            r11 = this;
            ja.f r0 = new ja.f
            java.lang.String r8 = r11.f60812h
            int r9 = r11.f60813j
            long r1 = r11.f60806b
            boolean r3 = r11.f60807c
            boolean r4 = r11.f60808d
            boolean r5 = r11.f60809e
            boolean r6 = r11.f60810f
            boolean r7 = r11.f60811g
            r10 = r13
            r0.<init>(r1, r3, r4, r5, r6, r7, r8, r9, r10)
            r0.f60805a = r12
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O2.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            O2.a r1 = (O2.a) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            ja.f r0 = (p202ja.C5113f) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r5)
            java.lang.Object r5 = r4.f60805a
            O2.a r5 = (O2.a) r5
            r5.f()
            java.util.LinkedHashMap r0 = r5.f14414a
            r0.clear()
            O2.e$a<java.lang.Long> r0 = p202ja.C5107c.f60745h
            java.lang.Long r1 = new java.lang.Long
            long r2 = r4.f60806b
            r1.<init>(r2)
            r5.h(r0, r1)
            O2.e$a<java.lang.Boolean> r0 = p202ja.C5107c.f60715K
            boolean r1 = r4.f60807c
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r5.h(r0, r1)
            O2.e$a<java.lang.Boolean> r0 = p202ja.C5107c.f60761y
            boolean r1 = r4.f60808d
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r5.h(r0, r1)
            O2.e$a<java.lang.Boolean> r0 = p202ja.C5107c.f60716L
            boolean r1 = r4.f60809e
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r5.h(r0, r1)
            ja.c r0 = p202ja.C5107c.f60731a
            r0.getClass()
            O2.e$a<java.lang.Boolean> r0 = p202ja.C5107c.f60714J
            boolean r1 = r4.f60810f
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r5.h(r0, r1)
            O2.e$a<java.lang.Boolean> r0 = p202ja.C5107c.f60757t
            boolean r1 = r4.f60811g
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r5.h(r0, r1)
            O2.e$a<java.lang.String> r0 = p202ja.C5107c.f60748j
            java.lang.String r1 = r4.f60812h
            r5.h(r0, r1)
            ja.Y r0 = p202ja.Y.f60604a
            r0.getClass()
            int r4 = r4.f60813j
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            O2.e$a<java.lang.Integer> r0 = p202ja.Y.f60594F
            r5.h(r0, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
