package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O implements Qj.InterfaceC1832g<T4.C2374y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.D f20875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f20876b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1833h f20877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f20878b;

        /* JADX INFO: renamed from: T4.O$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$lambda$5$$inlined$map$1$2", f = "PageFetcherSnapshot.kt", l = {223}, m = "emit")
        public static final class C0210a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f20879a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f20880b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ T4.O.a f20881c;

            public C0210a(T4.O.a r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    r0.f20881c = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f20879a = r2
                    int r2 = r1.f20880b
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f20880b = r2
                    T4.O$a r2 = r1.f20881c
                    r0 = 0
                    java.lang.Object r1 = r2.emit(r0, r1)
                    return r1
            }
        }

        public a(Qj.InterfaceC1833h r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f20877a = r1
                r0.f20878b = r2
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                r4 = this;
                boolean r0 = r6 instanceof T4.O.a.C0210a
                if (r0 == 0) goto L13
                r0 = r6
                T4.O$a$a r0 = (T4.O.a.C0210a) r0
                int r1 = r0.f20880b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f20880b = r1
                goto L18
            L13:
                T4.O$a$a r0 = new T4.O$a$a
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.f20879a
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f20880b
                r3 = 1
                if (r2 == 0) goto L2f
                if (r2 != r3) goto L27
                p020ai.r.b(r6)
                goto L46
            L27:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L2f:
                p020ai.r.b(r6)
                androidx.paging.o0 r5 = (androidx.paging.o0) r5
                T4.y r6 = new T4.y
                int r2 = r4.f20878b
                r6.<init>(r2, r5)
                r0.f20880b = r3
                Qj.h r4 = r4.f20877a
                java.lang.Object r4 = r4.emit(r6, r0)
                if (r4 != r1) goto L46
                return r1
            L46:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public O(Qj.D r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f20875a = r1
            r0.f20876b = r2
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super T4.C2374y> r3, kotlin.coroutines.Continuation r4) {
            r2 = this;
            T4.O$a r0 = new T4.O$a
            int r1 = r2.f20876b
            r0.<init>(r3, r1)
            Qj.D r2 = r2.f20875a
            java.lang.Object r2 = r2.collect(r0, r4)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L12
            return r2
        L12:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
