package p421uc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetLayoutKt$loadHeaderArtwork$1$1", f = "RecentlyPlayedWidgetLayout.kt", l = {116, 127}, m = "invokeSuspend")
public final class F extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p506z0.InterfaceC7000t0 f76563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f76564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f76565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f76566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f76567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f76568f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f76569g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<android.graphics.Bitmap> f76570h;

    public F(java.lang.String r1, android.content.Context r2, float r3, float r4, int r5, p506z0.InterfaceC7000t0<android.graphics.Bitmap> r6, kotlin.coroutines.Continuation<? super p421uc.F> r7) {
            r0 = this;
            r0.f76565c = r1
            r0.f76566d = r2
            r0.f76567e = r3
            r0.f76568f = r4
            r0.f76569g = r5
            r0.f76570h = r6
            r1 = 2
            r0.<init>(r1, r7)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
            r8 = this;
            uc.F r0 = new uc.F
            int r5 = r8.f76569g
            z0.t0<android.graphics.Bitmap> r6 = r8.f76570h
            java.lang.String r1 = r8.f76565c
            android.content.Context r2 = r8.f76566d
            float r3 = r8.f76567e
            float r4 = r8.f76568f
            r7 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            uc.F r0 = (p421uc.F) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f76564b
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            z0.t0 r11 = r11.f76563a
            p020ai.r.b(r12)
            goto L62
        L12:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L1a:
            p020ai.r.b(r12)
            r9 = r11
            goto L44
        L1f:
            p020ai.r.b(r12)
            java.lang.String r12 = r11.f76565c
            if (r12 == 0) goto L2c
            int r12 = r12.length()
            if (r12 != 0) goto L2e
        L2c:
            r9 = r11
            goto L47
        L2e:
            mc.O r4 = p263mc.O.f65263a
            r11.f76564b = r3
            float r8 = r11.f76568f
            r9 = 1
            android.content.Context r5 = r11.f76566d
            float r6 = r11.f76567e
            java.lang.String r7 = r11.f76565c
            r10 = r11
            java.lang.Object r12 = r4.m(r5, r6, r7, r8, r9, r10)
            r9 = r10
            if (r12 != r0) goto L44
            goto L61
        L44:
            android.graphics.Bitmap r12 = (android.graphics.Bitmap) r12
            goto L48
        L47:
            r12 = 0
        L48:
            z0.t0<android.graphics.Bitmap> r11 = r9.f76570h
            if (r12 != 0) goto L64
            mc.O r3 = p263mc.O.f65263a
            r9.f76563a = r11
            r9.f76564b = r2
            float r7 = r9.f76568f
            r8 = 1
            android.content.Context r4 = r9.f76566d
            float r5 = r9.f76567e
            int r6 = r9.f76569g
            java.lang.Object r12 = r3.o(r4, r5, r6, r7, r8, r9)
            if (r12 != r0) goto L62
        L61:
            return r0
        L62:
            android.graphics.Bitmap r12 = (android.graphics.Bitmap) r12
        L64:
            r11.setValue(r12)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
