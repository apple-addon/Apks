package p263mc;

/* JADX INFO: renamed from: mc.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.widget.BaseListWidgetRepository$refreshDataSource$1", f = "BaseListWidgetRepository.kt", l = {93, 96}, m = "invokeSuspend")
public final class C5490i extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.List f65371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f65372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p263mc.AbstractC5494m f65373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f65374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f65375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f65376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p263mc.AbstractC5494m f65377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f65378h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int[] f65379j;

    public C5490i(p263mc.AbstractC5494m r1, boolean r2, int[] r3, kotlin.coroutines.Continuation<? super p263mc.C5490i> r4) {
            r0 = this;
            r0.f65377g = r1
            r0.f65378h = r2
            r0.f65379j = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            mc.i r3 = new mc.i
            boolean r0 = r2.f65378h
            int[] r1 = r2.f65379j
            mc.m r2 = r2.f65377g
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            mc.i r0 = (p263mc.C5490i) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f65376f
            r2 = 2
            r3 = 1
            mc.m r4 = r10.f65377g
            if (r1 == 0) goto L2c
            if (r1 == r3) goto L28
            if (r1 != r2) goto L20
            int r1 = r10.f65375e
            int r5 = r10.f65374d
            mc.m r6 = r10.f65373c
            int[] r7 = r10.f65372b
            java.util.List r8 = r10.f65371a
            java.util.List r8 = (java.util.List) r8
            p020ai.r.b(r11)     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            goto L6b
        L1e:
            r10 = move-exception
            goto L7b
        L20:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L28:
            p020ai.r.b(r11)     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            goto L3a
        L2c:
            p020ai.r.b(r11)
            boolean r11 = r10.f65378h     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            r10.f65376f = r3     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            java.lang.Object r11 = r4.f(r11, r10)     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            if (r11 != r0) goto L3a
            goto L6a
        L3a:
            java.util.List r11 = (java.util.List) r11     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            r1 = r11
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            if (r1 == 0) goto L6d
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            if (r1 == 0) goto L48
            goto L6d
        L48:
            int[] r1 = r10.f65379j     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            int r5 = r1.length     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            r6 = 0
            r8 = r11
            r7 = r1
            r1 = r5
            r5 = r6
            r6 = r4
        L51:
            if (r5 >= r1) goto L88
            r11 = r7[r5]     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            r9 = r8
            java.util.List r9 = (java.util.List) r9     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            r10.f65371a = r9     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            r10.f65372b = r7     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            r10.f65373c = r6     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            r10.f65374d = r5     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            r10.f65375e = r1     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            r10.f65376f = r2     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            java.lang.Object r11 = r6.h(r11, r10, r8)     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            if (r11 != r0) goto L6b
        L6a:
            return r0
        L6b:
            int r5 = r5 + r3
            goto L51
        L6d:
            java.lang.String r10 = r4.d()     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            java.lang.String r11 = "refresh() queryDataSource returned empty/null"
            int r10 = android.util.Log.w(r10, r11)     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            Nj.K.c(r10)     // Catch: java.lang.Exception -> L1e java.util.concurrent.CancellationException -> L8b
            goto L88
        L7b:
            java.lang.String r11 = r4.d()
            java.lang.String r0 = "refreshDataSource failed for widget"
            int r10 = android.util.Log.e(r11, r0, r10)
            Nj.K.c(r10)
        L88:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L8b:
            r10 = move-exception
            throw r10
    }
}
