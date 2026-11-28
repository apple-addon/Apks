package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class Y<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p108ei.e f32658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.paging.F.b f32659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T4.z0 f32660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.paging.S<T> f32661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.paging.A f32662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList<p308oi.a<kotlin.Unit>> f32663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final T4.r0 f32664g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f32665h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile int f32666i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Qj.y0 f32667j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Qj.l0 f32668k;
    public final Qj.o0 l;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.Y<T> f32669a;

        public a(androidx.paging.Y<T> r1) {
                r0 = this;
                r0.f32669a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r1 = this;
                androidx.paging.Y<T> r1 = r1.f32669a
                Qj.o0 r1 = r1.l
                kotlin.Unit r0 = kotlin.Unit.f62964a
                r1.a(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements T4.z0 {
        public b() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    public Y(p108ei.e r3, androidx.paging.W<T> r4) {
            r2 = this;
            java.lang.String r0 = "mainContext"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            r2.f32658a = r3
            androidx.paging.Y$b r3 = new androidx.paging.Y$b
            r3.<init>()
            r2.f32660c = r3
            androidx.paging.S<java.lang.Object> r3 = androidx.paging.S.f32598e
            if (r4 == 0) goto L1e
            oi.a<androidx.paging.C$b<T>> r3 = r4.f32641d
            java.lang.Object r3 = r3.invoke()
            androidx.paging.C$b r3 = (androidx.paging.C.b) r3
            goto L1f
        L1e:
            r3 = 0
        L1f:
            if (r3 == 0) goto L27
            androidx.paging.S r0 = new androidx.paging.S
            r0.<init>(r3)
            goto L2e
        L27:
            androidx.paging.S<java.lang.Object> r0 = androidx.paging.S.f32598e
            java.lang.String r3 = "null cannot be cast to non-null type androidx.paging.PageStore<T of androidx.paging.PageStore.Companion.initial>"
            kotlin.jvm.internal.l.e(r0, r3)
        L2e:
            r2.f32661d = r0
            androidx.paging.A r3 = new androidx.paging.A
            r3.<init>()
            if (r4 == 0) goto L48
            oi.a<androidx.paging.C$b<T>> r4 = r4.f32641d
            java.lang.Object r4 = r4.invoke()
            androidx.paging.C$b r4 = (androidx.paging.C.b) r4
            if (r4 == 0) goto L48
            androidx.paging.y r0 = r4.f32463e
            androidx.paging.y r4 = r4.f32464f
            r3.d(r0, r4)
        L48:
            r2.f32662e = r3
            java.util.concurrent.CopyOnWriteArrayList r4 = new java.util.concurrent.CopyOnWriteArrayList
            r4.<init>()
            r2.f32663f = r4
            T4.r0 r0 = new T4.r0
            r1 = 0
            r0.<init>(r1)
            r2.f32664g = r0
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            Qj.y0 r0 = Qj.z0.a(r0)
            r2.f32667j = r0
            Qj.l0 r3 = r3.f32445c
            r2.f32668k = r3
            r3 = 64
            Pj.a r0 = Pj.a.DROP_OLDEST
            Qj.o0 r3 = Qj.q0.a(r1, r3, r0)
            r2.l = r3
            androidx.paging.Y$a r3 = new androidx.paging.Y$a
            r3.<init>(r2)
            r4.add(r3)
            return
    }

    public static final java.lang.Object a(androidx.paging.Y r5, java.util.List r6, int r7, int r8, boolean r9, androidx.paging.C2951y r10, androidx.paging.C2951y r11, androidx.paging.F.b r12, p150gi.c r13) {
            r5.getClass()
            boolean r0 = r13 instanceof T4.d0
            if (r0 == 0) goto L16
            r0 = r13
            T4.d0 r0 = (T4.d0) r0
            int r1 = r0.f20968x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f20968x = r1
            goto L1b
        L16:
            T4.d0 r0 = new T4.d0
            r0.<init>(r5, r13)
        L1b:
            java.lang.Object r13 = r0.f20967k
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f20968x
            r3 = 1
            if (r2 == 0) goto L48
            if (r2 != r3) goto L40
            boolean r9 = r0.f20966j
            int r8 = r0.f20965h
            int r7 = r0.f20964g
            androidx.paging.S r5 = r0.f20963f
            T4.z r12 = r0.f20962e
            androidx.paging.y r11 = r0.f20961d
            androidx.paging.y r10 = r0.f20960c
            java.util.List r6 = r0.f20959b
            java.util.List r6 = (java.util.List) r6
            androidx.paging.Y r0 = r0.f20958a
            p020ai.r.b(r13)
            r13 = r5
            r5 = r0
            goto L8e
        L40:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L48:
            p020ai.r.b(r13)
            if (r9 == 0) goto L58
            if (r10 == 0) goto L50
            goto L58
        L50:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Cannot dispatch LoadStates in PagingDataPresenter without source LoadStates set."
            r5.<init>(r6)
            throw r5
        L58:
            r13 = 0
            r5.f32665h = r13
            androidx.paging.S r13 = new androidx.paging.S
            r13.<init>(r6, r7, r8)
            androidx.paging.S<T> r2 = r5.f32661d
            java.lang.String r4 = "null cannot be cast to non-null type androidx.paging.PlaceholderPaddedList<T of androidx.paging.PagingDataPresenter>"
            kotlin.jvm.internal.l.e(r2, r4)
            r5.f32661d = r13
            r5.f32659b = r12
            androidx.paging.X$e r4 = new androidx.paging.X$e
            r4.<init>(r13, r2)
            r0.f20958a = r5
            r2 = r6
            java.util.List r2 = (java.util.List) r2
            r0.f20959b = r2
            r0.f20960c = r10
            r0.f20961d = r11
            r0.f20962e = r12
            r0.f20963f = r13
            r0.f20964g = r7
            r0.f20965h = r8
            r0.f20966j = r9
            r0.f20968x = r3
            kotlin.Unit r0 = r5.b()
            if (r0 != r1) goto L8e
            return r1
        L8e:
            java.lang.String r0 = android.os.Build.ID
            if (r0 == 0) goto L12e
            java.lang.String r0 = "Paging"
            r1 = 3
            boolean r0 = android.util.Log.isLoggable(r0, r1)
            if (r0 == 0) goto L12e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Presenting data (\n                            |   first item: "
            r0.<init>(r1)
            java.lang.Object r1 = p042bi.v.d0(r6)
            androidx.paging.n0 r1 = (androidx.paging.n0) r1
            r2 = 0
            if (r1 == 0) goto Lb4
            java.util.List<T> r1 = r1.f32827b
            if (r1 == 0) goto Lb4
            java.lang.Object r1 = p042bi.v.d0(r1)
            goto Lb5
        Lb4:
            r1 = r2
        Lb5:
            r0.append(r1)
            java.lang.String r1 = "\n                            |   last item: "
            r0.append(r1)
            java.lang.Object r6 = p042bi.v.m0(r6)
            androidx.paging.n0 r6 = (androidx.paging.n0) r6
            if (r6 == 0) goto Lcd
            java.util.List<T> r6 = r6.f32827b
            if (r6 == 0) goto Lcd
            java.lang.Object r2 = p042bi.v.m0(r6)
        Lcd:
            r0.append(r2)
            java.lang.String r6 = "\n                            |   placeholdersBefore: "
            r0.append(r6)
            r0.append(r7)
            java.lang.String r6 = "\n                            |   placeholdersAfter: "
            r0.append(r6)
            r0.append(r8)
            java.lang.String r6 = "\n                            |   hintReceiver: "
            r0.append(r6)
            r0.append(r12)
            java.lang.String r6 = "\n                            |   sourceLoadStates: "
            r0.append(r6)
            r0.append(r10)
            java.lang.String r6 = "\n                        "
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            if (r11 == 0) goto L114
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r6)
            java.lang.String r6 = "|   mediatorLoadStates: "
            r7.append(r6)
            r7.append(r11)
            r6 = 10
            r7.append(r6)
            java.lang.String r6 = r7.toString()
        L114:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r6)
            java.lang.String r6 = "|)"
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            java.lang.String r6 = Gj.s.m(r6)
            java.lang.String r7 = "message"
            kotlin.jvm.internal.l.g(r6, r7)
        L12e:
            if (r9 == 0) goto L138
            androidx.paging.A r6 = r5.f32662e
            kotlin.jvm.internal.l.d(r10)
            r6.d(r10, r11)
        L138:
            int r6 = r13.getSize()
            if (r6 != 0) goto L156
            androidx.paging.F$b r5 = r5.f32659b
            if (r5 == 0) goto L156
            int r6 = r13.f32600b
            androidx.paging.o0$b r7 = new androidx.paging.o0$b
            int r6 = r6 / 2
            int r8 = r13.b()
            int r9 = r13.c()
            r7.<init>(r6, r6, r8, r9)
            r5.a(r7)
        L156:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }

    public abstract kotlin.Unit b();

    public final T4.B<T> c() {
            r4 = this;
            androidx.paging.S<T> r4 = r4.f32661d
            int r0 = r4.f32601c
            int r1 = r4.f32602d
            java.util.ArrayList r4 = r4.f32599a
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r4 = r4.iterator()
        L11:
            boolean r3 = r4.hasNext()
            if (r3 == 0) goto L25
            java.lang.Object r3 = r4.next()
            androidx.paging.n0 r3 = (androidx.paging.n0) r3
            java.util.List<T> r3 = r3.f32827b
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            p042bi.s.D(r3, r2)
            goto L11
        L25:
            T4.B r4 = new T4.B
            r4.<init>(r2, r0, r1)
            return r4
    }
}
