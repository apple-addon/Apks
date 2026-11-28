package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PagingDataPresenter$collectFrom$2", f = "PagingDataPresenter.kt", l = {121}, m = "invokeSuspend")
public final class a0 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.Y<java.lang.Object> f32686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.W<java.lang.Object> f32687c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.Y<T> f32688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.W<T> f32689b;

        public a(androidx.paging.Y<T> r1, androidx.paging.W<T> r2) {
                r0 = this;
                r0.<init>()
                r0.f32688a = r1
                r0.f32689b = r2
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                r4 = this;
                androidx.paging.C r5 = (androidx.paging.C) r5
                java.lang.String r0 = android.os.Build.ID
                if (r0 == 0) goto L22
                java.lang.String r0 = "Paging"
                r1 = 2
                boolean r0 = android.util.Log.isLoggable(r0, r1)
                if (r0 == 0) goto L22
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Collected "
                r0.<init>(r1)
                r0.append(r5)
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "message"
                kotlin.jvm.internal.l.g(r0, r1)
            L22:
                androidx.paging.Y<T> r0 = r4.f32688a
                ei.e r1 = r0.f32658a
                androidx.paging.Z r2 = new androidx.paging.Z
                androidx.paging.W<T> r4 = r4.f32689b
                r3 = 0
                r2.<init>(r5, r0, r4, r3)
                java.lang.Object r4 = Nj.C1699g.f(r1, r2, r6)
                fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
                if (r4 != r5) goto L37
                return r4
            L37:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public a0(androidx.paging.Y<java.lang.Object> r1, androidx.paging.W<java.lang.Object> r2, kotlin.coroutines.Continuation<? super androidx.paging.a0> r3) {
            r0 = this;
            r0.f32686b = r1
            r0.f32687c = r2
            r1 = 1
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
            r2 = this;
            androidx.paging.a0 r0 = new androidx.paging.a0
            androidx.paging.Y<java.lang.Object> r1 = r2.f32686b
            androidx.paging.W<java.lang.Object> r2 = r2.f32687c
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            androidx.paging.a0 r0 = (androidx.paging.a0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f32685a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L3b
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            androidx.paging.W<java.lang.Object> r6 = r5.f32687c
            androidx.paging.F$c r1 = r6.f32639b
            androidx.paging.Y<java.lang.Object> r3 = r5.f32686b
            T4.z0 r4 = r3.f32660c
            r3.f32660c = r1
            boolean r1 = r4 instanceof androidx.paging.Y.b
            if (r1 == 0) goto L2b
            androidx.paging.Y$b r4 = (androidx.paging.Y.b) r4
            r4.getClass()
        L2b:
            androidx.paging.a0$a r1 = new androidx.paging.a0$a
            r1.<init>(r3, r6)
            r5.f32685a = r2
            Qj.g<androidx.paging.C<T>> r6 = r6.f32638a
            java.lang.Object r5 = r6.collect(r1, r5)
            if (r5 != r0) goto L3b
            return r0
        L3b:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
