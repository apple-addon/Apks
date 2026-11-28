package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f32489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T4.b0 f32490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E8.h f32491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final E8.h f32492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Qj.InterfaceC1832g<androidx.paging.W<Value>> f32493e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<Key, Value> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.paging.H<Key, Value> f32494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.paging.d0<Key, Value> f32495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Nj.C1725t0 f32496c;

        public a(androidx.paging.H r1, androidx.paging.d0 r2, Nj.C1725t0 r3) {
                r0 = this;
                r0.<init>()
                r0.f32494a = r1
                r0.f32495b = r2
                r0.f32496c = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b<Key, Value> implements T4.InterfaceC2375z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.paging.H<Key, Value> f32497a;

        public b(androidx.paging.H r1) {
                r0 = this;
                r0.<init>()
                r0.f32497a = r1
                return
        }

        public final void a(androidx.paging.o0 r3) {
                r2 = this;
                androidx.paging.H<Key, Value> r2 = r2.f32497a
                androidx.paging.m r2 = r2.f32519e
                r2.getClass()
                boolean r0 = r3 instanceof androidx.paging.o0.a
                if (r0 == 0) goto Lf
                r0 = r3
                androidx.paging.o0$a r0 = (androidx.paging.o0.a) r0
                goto L10
            Lf:
                r0 = 0
            L10:
                androidx.paging.o r1 = new androidx.paging.o
                r1.<init>(r3)
                androidx.paging.m$b r2 = r2.f32813a
                r2.a(r0, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c implements T4.z0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final E8.h f32498a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.F<Key, Value> f32499b;

        public c(androidx.paging.F r2, E8.h r3) {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = "retryEventBus"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.f32499b = r2
                r1.f32498a = r3
                return
        }
    }

    public F(p308oi.l r1, T4.b0 r2) {
            r0 = this;
            r0.<init>()
            r0.f32489a = r1
            r0.f32490b = r2
            E8.h r1 = new E8.h
            r2 = 0
            r1.<init>(r2)
            r0.f32491c = r1
            E8.h r1 = new E8.h
            r1.<init>(r2)
            r0.f32492d = r1
            androidx.paging.G r1 = new androidx.paging.G
            r2 = 0
            r1.<init>(r0, r2)
            Qj.g r1 = T4.o0.a(r1)
            r0.f32493e = r1
            return
    }

    public static final java.lang.Object a(androidx.paging.F r9, androidx.paging.b0 r10, p150gi.c r11) {
            r9.getClass()
            boolean r0 = r11 instanceof T4.I
            if (r0 == 0) goto L16
            r0 = r11
            T4.I r0 = (T4.I) r0
            int r1 = r0.f20862e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f20862e = r1
            goto L1b
        L16:
            T4.I r0 = new T4.I
            r0.<init>(r9, r11)
        L1b:
            java.lang.Object r11 = r0.f20860c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f20862e
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            androidx.paging.b0 r10 = r0.f20859b
            androidx.paging.F r9 = r0.f20858a
            p020ai.r.b(r11)
        L2d:
            r4 = r9
            goto L49
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            p020ai.r.b(r11)
            r0.f20858a = r9
            r0.f20859b = r10
            r0.f20862e = r3
            java.lang.Object r11 = r9.f32489a
            java.lang.Object r11 = r11.invoke(r0)
            if (r11 != r1) goto L2d
            return r1
        L49:
            androidx.paging.b0 r11 = (androidx.paging.b0) r11
            boolean r9 = r11 instanceof T4.InterfaceC2365o
            if (r9 == 0) goto L59
            r9 = r11
            T4.o r9 = (T4.InterfaceC2365o) r9
            T4.b0 r0 = r4.f32490b
            int r0 = r0.f20932a
            r9.a(r0)
        L59:
            if (r11 == r10) goto Laa
            T4.J r2 = new T4.J
            java.lang.String r7 = "invalidate()V"
            r8 = 0
            r3 = 0
            java.lang.Class<androidx.paging.F> r5 = androidx.paging.F.class
            java.lang.String r6 = "invalidate"
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r11.getClass()
            T4.A<oi.a<kotlin.Unit>> r9 = r11.f32690a
            r9.b(r2)
            if (r10 == 0) goto L84
            T4.K r2 = new T4.K
            java.lang.String r7 = "invalidate()V"
            r8 = 0
            r3 = 0
            java.lang.Class<androidx.paging.F> r5 = androidx.paging.F.class
            java.lang.String r6 = "invalidate"
            r2.<init>(r3, r4, r5, r6, r7, r8)
            T4.A<oi.a<kotlin.Unit>> r9 = r10.f32690a
            r9.c(r2)
        L84:
            if (r10 == 0) goto L89
            r10.c()
        L89:
            java.lang.String r9 = android.os.Build.ID
            if (r9 == 0) goto La9
            java.lang.String r9 = "Paging"
            r10 = 3
            boolean r9 = android.util.Log.isLoggable(r9, r10)
            if (r9 == 0) goto La9
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Generated new PagingSource "
            r9.<init>(r10)
            r9.append(r11)
            java.lang.String r9 = r9.toString()
            java.lang.String r10 = "message"
            kotlin.jvm.internal.l.g(r9, r10)
        La9:
            return r11
        Laa:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "An instance of PagingSource was re-used when Pager expected to create a new\ninstance. Ensure that the pagingSourceFactory passed to Pager always returns a\nnew instance of PagingSource."
            r9.<init>(r10)
            throw r9
    }
}
