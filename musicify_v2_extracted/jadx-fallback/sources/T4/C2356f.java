package T4;

/* JADX INFO: renamed from: T4.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2356f<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1833h f20981a;

    /* JADX INFO: renamed from: T4.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.CachedPagingDataKt$cachedIn$$inlined$map$1$2", f = "CachedPagingData.kt", l = {223}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f20982a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f20983b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ T4.C2356f f20984c;

        public a(T4.C2356f r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f20984c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f20982a = r2
                int r2 = r1.f20983b
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f20983b = r2
                T4.f r2 = r1.f20984c
                r0 = 0
                java.lang.Object r1 = r2.emit(r0, r1)
                return r1
        }
    }

    public C2356f(Qj.InterfaceC1833h r1) {
            r0 = this;
            r0.<init>()
            r0.f20981a = r1
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            r7 = this;
            boolean r0 = r9 instanceof T4.C2356f.a
            if (r0 == 0) goto L13
            r0 = r9
            T4.f$a r0 = (T4.C2356f.a) r0
            int r1 = r0.f20983b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f20983b = r1
            goto L18
        L13:
            T4.f$a r0 = new T4.f$a
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f20982a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f20983b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r9)
            goto L68
        L27:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L2f:
            p020ai.r.b(r9)
            T4.G r8 = (T4.G) r8
            androidx.paging.W r9 = new androidx.paging.W
            androidx.paging.e<T> r2 = r8.f20850b
            Qj.m0 r2 = r2.f32714e
            T4.E r4 = new T4.E
            r5 = 0
            r4.<init>(r8, r5)
            Qj.y r6 = new Qj.y
            r6.<init>(r2, r4)
            T4.F r2 = new T4.F
            r2.<init>(r8, r5)
            Qj.v r4 = new Qj.v
            r4.<init>(r6, r2)
            androidx.paging.W<T> r2 = r8.f20849a
            androidx.paging.F$c r5 = r2.f32639b
            androidx.paging.z r6 = new androidx.paging.z
            r6.<init>(r8)
            androidx.paging.F$b r8 = r2.f32640c
            r9.<init>(r4, r5, r8, r6)
            r0.f20983b = r3
            Qj.h r7 = r7.f20981a
            java.lang.Object r7 = r7.emit(r9, r0)
            if (r7 != r1) goto L68
            return r1
        L68:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
