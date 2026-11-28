package X5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "coil.RealImageLoader$executeMain$result$1", f = "RealImageLoader.kt", l = {187}, m = "invokeSuspend")
public final class l extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super p178i6.h>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p178i6.g f25828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ X5.n f25829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p198j6.g f25830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ X5.c f25831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ android.graphics.Bitmap f25832f;

    public l(p178i6.g r1, X5.n r2, p198j6.g r3, X5.c r4, android.graphics.Bitmap r5, kotlin.coroutines.Continuation<? super X5.l> r6) {
            r0 = this;
            r0.f25828b = r1
            r0.f25829c = r2
            r0.f25830d = r3
            r0.f25831e = r4
            r0.f25832f = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            X5.l r0 = new X5.l
            X5.c r4 = r7.f25831e
            android.graphics.Bitmap r5 = r7.f25832f
            i6.g r1 = r7.f25828b
            X5.n r2 = r7.f25829c
            j6.g r3 = r7.f25830d
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super p178i6.h> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            X5.l r0 = (X5.l) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f25827a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r12)
            return r12
        Ld:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L15:
            p020ai.r.b(r12)
            d6.k r3 = new d6.k
            X5.n r12 = r11.f25829c
            java.util.ArrayList r5 = r12.f25842i
            android.graphics.Bitmap r12 = r11.f25832f
            if (r12 == 0) goto L24
            r10 = r2
            goto L26
        L24:
            r12 = 0
            r10 = r12
        L26:
            i6.g r4 = r11.f25828b
            X5.c r9 = r11.f25831e
            r6 = 0
            j6.g r8 = r11.f25830d
            r7 = r4
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r11.f25827a = r2
            java.lang.Object r11 = r3.b(r4, r11)
            if (r11 != r0) goto L3a
            return r0
        L3a:
            return r11
    }
}
