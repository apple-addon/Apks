package Wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsContainerKt$SwipeActionsContainer$1$1", f = "SwipeActionsContainer.kt", l = {61}, m = "invokeSuspend")
public final class m extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Wb.s f24922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f24923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Wb.A f24924d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f24925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Wb.A f24926b;

        public a(int r1, Wb.A r2) {
                r0 = this;
                r0.<init>()
                r0.f24925a = r1
                r0.f24926b = r2
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
                r1 = this;
                java.lang.Integer r2 = (java.lang.Integer) r2
                if (r2 != 0) goto L5
                goto Ld
            L5:
                int r2 = r2.intValue()
                int r0 = r1.f24925a
                if (r2 == r0) goto L27
            Ld:
                Wb.A r1 = r1.f24926b
                z0.z0 r2 = r1.f24848e
                float r2 = r2.a()
                r0 = 0
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 != 0) goto L1b
                goto L27
            L1b:
                java.lang.Object r1 = r1.h(r3)
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                if (r1 != r2) goto L24
                return r1
            L24:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
            L27:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public m(int r1, Wb.s r2, Wb.A r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f24922b = r2
            r0.f24923c = r1
            r0.f24924d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            Wb.m r3 = new Wb.m
            int r0 = r2.f24923c
            Wb.A r1 = r2.f24924d
            Wb.s r2 = r2.f24922b
            r3.<init>(r0, r2, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Wb.m r0 = (Wb.m) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f24921a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L36
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            Ba.O r6 = new Ba.O
            Wb.s r1 = r5.f24922b
            r3 = 1
            r6.<init>(r1, r3)
            Qj.m0 r6 = C4.f.l(r6)
            Wb.m$a r1 = new Wb.m$a
            int r3 = r5.f24923c
            Wb.A r4 = r5.f24924d
            r1.<init>(r3, r4)
            r5.f24921a = r2
            java.lang.Object r5 = r6.collect(r1, r5)
            if (r5 != r0) goto L36
            return r0
        L36:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
