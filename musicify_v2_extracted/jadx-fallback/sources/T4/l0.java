package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l0 implements Qj.InterfaceC1832g<androidx.paging.C<java.lang.Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g f21010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.i0 f21011b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1833h f21012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.i0 f21013b;

        /* JADX INFO: renamed from: T4.l0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.paging.SeparatorsKt$insertEventSeparators$$inlined$map$1$2", f = "Separators.kt", l = {224, 223}, m = "emit")
        public static final class C0213a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f21014a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f21015b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public Qj.InterfaceC1833h f21016c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ T4.l0.a f21017d;

            public C0213a(T4.l0.a r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    r0.f21017d = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f21014a = r2
                    int r2 = r1.f21015b
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f21015b = r2
                    T4.l0$a r2 = r1.f21017d
                    r0 = 0
                    java.lang.Object r1 = r2.emit(r0, r1)
                    return r1
            }
        }

        public a(Qj.InterfaceC1833h r1, androidx.paging.i0 r2) {
                r0 = this;
                r0.<init>()
                r0.f21012a = r1
                r0.f21013b = r2
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                r6 = this;
                boolean r0 = r8 instanceof T4.l0.a.C0213a
                if (r0 == 0) goto L13
                r0 = r8
                T4.l0$a$a r0 = (T4.l0.a.C0213a) r0
                int r1 = r0.f21015b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f21015b = r1
                goto L18
            L13:
                T4.l0$a$a r0 = new T4.l0$a$a
                r0.<init>(r6, r8)
            L18:
                java.lang.Object r8 = r0.f21014a
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f21015b
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L38
                if (r2 == r4) goto L32
                if (r2 != r3) goto L2a
                p020ai.r.b(r8)
                goto L5b
            L2a:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L32:
                Qj.h r6 = r0.f21016c
                p020ai.r.b(r8)
                goto L4f
            L38:
                p020ai.r.b(r8)
                androidx.paging.C r7 = (androidx.paging.C) r7
                Qj.h r8 = r6.f21012a
                r0.f21016c = r8
                r0.f21015b = r4
                androidx.paging.i0 r6 = r6.f21013b
                java.lang.Object r6 = r6.a(r7, r0)
                if (r6 != r1) goto L4c
                goto L5a
            L4c:
                r5 = r8
                r8 = r6
                r6 = r5
            L4f:
                r7 = 0
                r0.f21016c = r7
                r0.f21015b = r3
                java.lang.Object r6 = r6.emit(r8, r0)
                if (r6 != r1) goto L5b
            L5a:
                return r1
            L5b:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    public l0(Qj.InterfaceC1832g r1, androidx.paging.i0 r2) {
            r0 = this;
            r0.<init>()
            r0.f21010a = r1
            r0.f21011b = r2
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super androidx.paging.C<java.lang.Object>> r3, kotlin.coroutines.Continuation r4) {
            r2 = this;
            T4.l0$a r0 = new T4.l0$a
            androidx.paging.i0 r1 = r2.f21011b
            r0.<init>(r3, r1)
            Qj.g r2 = r2.f21010a
            java.lang.Object r2 = r2.collect(r0, r4)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L12
            return r2
        L12:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
