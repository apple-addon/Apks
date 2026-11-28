package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material3.DateInputKt$DateInputTextField$5$1", f = "DateInput.kt", l = {}, m = "invokeSuspend")
public final class C0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Long f78014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p466x0.M f78015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p466x0.T f78016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.Locale f78017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<E1.L> f78018e;

    public C0(java.lang.Long r1, p466x0.M r2, p466x0.T r3, java.util.Locale r4, p506z0.InterfaceC7000t0<E1.L> r5, kotlin.coroutines.Continuation<? super p446w0.C0> r6) {
            r0 = this;
            r0.f78014a = r1
            r0.f78015b = r2
            r0.f78016c = r3
            r0.f78017d = r4
            r0.f78018e = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            w0.C0 r0 = new w0.C0
            java.util.Locale r4 = r7.f78017d
            z0.t0<E1.L> r5 = r7.f78018e
            java.lang.Long r1 = r7.f78014a
            x0.M r2 = r7.f78015b
            x0.T r3 = r7.f78016c
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            w0.C0 r0 = (p446w0.C0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r5)
            java.lang.Long r5 = r4.f78014a
            if (r5 == 0) goto L3b
            long r0 = r5.longValue()
            x0.T r5 = r4.f78016c
            x0.M r2 = r4.f78015b
            java.util.Locale r3 = r4.f78017d
            java.lang.String r5 = r5.f82562c
            java.lang.String r5 = r2.a(r0, r5, r3)
            E1.L r0 = new E1.L
            int r1 = r5.length()
            if (r1 != 0) goto L24
            long r1 = p507z1.W.f86327b
            goto L30
        L24:
            int r1 = r5.length()
            int r2 = r5.length()
            long r1 = Nj.C1727u0.d(r1, r2)
        L30:
            r3 = 4
            r0.<init>(r3, r1, r5)
            S.T0 r5 = p446w0.D0.f78046a
            z0.t0<E1.L> r4 = r4.f78018e
            r4.setValue(r0)
        L3b:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
