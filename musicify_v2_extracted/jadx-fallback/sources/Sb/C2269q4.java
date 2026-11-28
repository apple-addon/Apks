package Sb;

/* JADX INFO: renamed from: Sb.q4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.SwipeToRevealKt$SwipeToReveal$1$1", f = "SwipeToReveal.kt", l = {104}, m = "invokeSuspend")
public final class C2269q4 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O.C1768p<Sb.C4> f20410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f20411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f20412d;

    public C2269q4(O.C1768p<Sb.C4> r1, p506z0.InterfaceC7000t0<java.lang.Boolean> r2, p506z0.InterfaceC7000t0<java.lang.Boolean> r3, kotlin.coroutines.Continuation<? super Sb.C2269q4> r4) {
            r0 = this;
            r0.f20410b = r1
            r0.f20411c = r2
            r0.f20412d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            Sb.q4 r3 = new Sb.q4
            z0.t0<java.lang.Boolean> r0 = r2.f20411c
            z0.t0<java.lang.Boolean> r1 = r2.f20412d
            O.p<Sb.C4> r2 = r2.f20410b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Sb.q4 r0 = (Sb.C2269q4) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f20409a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L41
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            z0.t0<java.lang.Boolean> r5 = r4.f20411c
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L48
            Sb.C4 r5 = Sb.C4.Neutral
            r4.f20409a = r2
            O.j r1 = new O.j
            r2 = 4
            r3 = 0
            r1.<init>(r2, r3)
            K.O0 r2 = K.O0.Default
            O.p<Sb.C4> r3 = r4.f20410b
            java.lang.Object r5 = r3.a(r5, r2, r1, r4)
            if (r5 != r0) goto L3c
            goto L3e
        L3c:
            kotlin.Unit r5 = kotlin.Unit.f62964a
        L3e:
            if (r5 != r0) goto L41
            return r0
        L41:
            z0.t0<java.lang.Boolean> r4 = r4.f20412d
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r4.setValue(r5)
        L48:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
