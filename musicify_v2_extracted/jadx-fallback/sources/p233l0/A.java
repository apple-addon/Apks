package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.input.internal.CursorAnchorInfoController$startOrStopMonitoring$1", f = "CursorAnchorInfoController.android.kt", l = {154}, m = "invokeSuspend", v = 1)
public final class A extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p233l0.B f62990b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p233l0.B f62991a;

        public a(p233l0.B r1) {
                r0 = this;
                r0.<init>()
                r0.f62991a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                android.view.inputmethod.CursorAnchorInfo r1 = (android.view.inputmethod.CursorAnchorInfo) r1
                l0.B r0 = r0.f62991a
                l0.p r0 = r0.f62995c
                r0.c(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public A(p233l0.B r1, kotlin.coroutines.Continuation<? super p233l0.A> r2) {
            r0 = this;
            r0.f62990b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            l0.A r1 = new l0.A
            l0.B r0 = r0.f62990b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            l0.A r0 = (p233l0.A) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f62989a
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
            N5.B r5 = new N5.B
            l0.B r1 = r4.f62990b
            r3 = 11
            r5.<init>(r1, r3)
            Qj.m0 r5 = C4.f.l(r5)
            Qj.D r5 = com.apple.android.music.library3.Q0.p(r5, r2)
            l0.A$a r3 = new l0.A$a
            r3.<init>(r1)
            r4.f62989a = r2
            Qj.a0$a r1 = new Qj.a0$a
            r1.<init>(r3)
            java.lang.Object r4 = r5.collect(r1, r4)
            if (r4 != r0) goto L3c
            goto L3e
        L3c:
            kotlin.Unit r4 = kotlin.Unit.f62964a
        L3e:
            if (r4 != r0) goto L41
            return r0
        L41:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
