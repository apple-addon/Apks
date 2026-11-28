package T4;

/* JADX INFO: renamed from: T4.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.CachedPageEventFlow$job$1", f = "CachedPageEventFlow.kt", l = {76}, m = "invokeSuspend")
public final class C2354d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g<androidx.paging.C<java.lang.Object>> f20950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.C2932e<java.lang.Object> f20951c;

    /* JADX INFO: renamed from: T4.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.C2932e<T> f20952a;

        /* JADX INFO: renamed from: T4.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.paging.CachedPageEventFlow$job$1$1", f = "CachedPageEventFlow.kt", l = {77, 78}, m = "emit")
        public static final class C0211a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public T4.C2354d.a f20953a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public p042bi.A f20954b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f20955c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ T4.C2354d.a<T> f20956d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f20957e;

            public C0211a(T4.C2354d.a<? super T> r1, kotlin.coroutines.Continuation<? super T4.C2354d.a.C0211a> r2) {
                    r0 = this;
                    r0.f20956d = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f20955c = r2
                    int r2 = r1.f20957e
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f20957e = r2
                    T4.d$a<T> r2 = r1.f20956d
                    r0 = 0
                    java.lang.Object r1 = r2.c(r0, r1)
                    return r1
            }
        }

        public a(androidx.paging.C2932e<T> r1) {
                r0 = this;
                r0.<init>()
                r0.f20952a = r1
                return
        }

        public final java.lang.Object c(p042bi.A<? extends androidx.paging.C<T>> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                r5 = this;
                boolean r0 = r7 instanceof T4.C2354d.a.C0211a
                if (r0 == 0) goto L13
                r0 = r7
                T4.d$a$a r0 = (T4.C2354d.a.C0211a) r0
                int r1 = r0.f20957e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f20957e = r1
                goto L18
            L13:
                T4.d$a$a r0 = new T4.d$a$a
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.f20955c
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f20957e
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L3a
                if (r2 == r4) goto L32
                if (r2 != r3) goto L2a
                p020ai.r.b(r7)
                goto L60
            L2a:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L32:
                bi.A r6 = r0.f20954b
                T4.d$a r5 = r0.f20953a
                p020ai.r.b(r7)
                goto L4e
            L3a:
                p020ai.r.b(r7)
                androidx.paging.e<T> r7 = r5.f20952a
                Qj.o0 r7 = r7.f32711b
                r0.f20953a = r5
                r0.f20954b = r6
                r0.f20957e = r4
                java.lang.Object r7 = r7.emit(r6, r0)
                if (r7 != r1) goto L4e
                goto L5f
            L4e:
                androidx.paging.e<T> r5 = r5.f20952a
                androidx.paging.k<T> r5 = r5.f32710a
                r7 = 0
                r0.f20953a = r7
                r0.f20954b = r7
                r0.f20957e = r3
                java.lang.Object r5 = r5.b(r6, r0)
                if (r5 != r1) goto L60
            L5f:
                return r1
            L60:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }

        @Override // Qj.InterfaceC1833h
        public final /* bridge */ /* synthetic */ java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                bi.A r1 = (p042bi.A) r1
                java.lang.Object r0 = r0.c(r1, r2)
                return r0
        }
    }

    public C2354d(Qj.InterfaceC1832g<? extends androidx.paging.C<java.lang.Object>> r1, androidx.paging.C2932e<java.lang.Object> r2, kotlin.coroutines.Continuation<? super T4.C2354d> r3) {
            r0 = this;
            r0.f20950b = r1
            r0.f20951c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            T4.d r2 = new T4.d
            Qj.g<androidx.paging.C<java.lang.Object>> r0 = r1.f20950b
            androidx.paging.e<java.lang.Object> r1 = r1.f20951c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            T4.d r0 = (T4.C2354d) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f20949a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L39
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            T4.d$a r4 = new T4.d$a
            androidx.paging.e<java.lang.Object> r1 = r3.f20951c
            r4.<init>(r1)
            r3.f20949a = r2
            kotlin.jvm.internal.D r1 = new kotlin.jvm.internal.D
            r1.<init>()
            Qj.c0 r2 = new Qj.c0
            r2.<init>(r4, r1)
            Qj.g<androidx.paging.C<java.lang.Object>> r4 = r3.f20950b
            java.lang.Object r3 = r4.collect(r2, r3)
            if (r3 != r0) goto L34
            goto L36
        L34:
            kotlin.Unit r3 = kotlin.Unit.f62964a
        L36:
            if (r3 != r0) goto L39
            return r0
        L39:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
