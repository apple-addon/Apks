package androidx.room;

/* JADX INFO: renamed from: androidx.room.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2980n implements Qj.InterfaceC1832g<java.util.Set<? extends java.lang.String>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.o0 f33768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String[] f33769b;

    /* JADX INFO: renamed from: androidx.room.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1833h f33770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String[] f33771b;

        /* JADX INFO: renamed from: androidx.room.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2", f = "MultiInstanceInvalidationClient.android.kt", l = {239}, m = "emit")
        public static final class C0403a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f33772a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f33773b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ androidx.room.C2980n.a f33774c;

            public C0403a(androidx.room.C2980n.a r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    r0.f33774c = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f33772a = r2
                    int r2 = r1.f33773b
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f33773b = r2
                    androidx.room.n$a r2 = r1.f33774c
                    r0 = 0
                    java.lang.Object r1 = r2.emit(r0, r1)
                    return r1
            }
        }

        public a(Qj.InterfaceC1833h r1, java.lang.String[] r2) {
                r0 = this;
                r0.<init>()
                r0.f33770a = r1
                r0.f33771b = r2
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
                r9 = this;
                boolean r0 = r11 instanceof androidx.room.C2980n.a.C0403a
                if (r0 == 0) goto L13
                r0 = r11
                androidx.room.n$a$a r0 = (androidx.room.C2980n.a.C0403a) r0
                int r1 = r0.f33773b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f33773b = r1
                goto L18
            L13:
                androidx.room.n$a$a r0 = new androidx.room.n$a$a
                r0.<init>(r9, r11)
            L18:
                java.lang.Object r11 = r0.f33772a
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f33773b
                r3 = 1
                if (r2 == 0) goto L2f
                if (r2 != r3) goto L27
                p020ai.r.b(r11)
                goto L7b
            L27:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L2f:
                p020ai.r.b(r11)
                java.util.Set r10 = (java.util.Set) r10
                ci.i r11 = new ci.i
                r11.<init>()
                java.lang.String[] r2 = r9.f33771b
                int r4 = r2.length
                r5 = 0
            L3d:
                if (r5 >= r4) goto L61
                r6 = r2[r5]
                r7 = r10
                java.lang.Iterable r7 = (java.lang.Iterable) r7
                java.util.Iterator r7 = r7.iterator()
            L48:
                boolean r8 = r7.hasNext()
                if (r8 == 0) goto L5e
                java.lang.Object r8 = r7.next()
                java.lang.String r8 = (java.lang.String) r8
                boolean r8 = Gj.w.y(r6, r8, r3)
                if (r8 == 0) goto L48
                r11.add(r6)
                goto L48
            L5e:
                int r5 = r5 + 1
                goto L3d
            L61:
                ci.i r10 = G.b.e(r11)
                ci.c<E, ?> r11 = r10.f37345a
                boolean r11 = r11.isEmpty()
                if (r11 == 0) goto L6e
                r10 = 0
            L6e:
                if (r10 == 0) goto L7b
                r0.f33773b = r3
                Qj.h r9 = r9.f33770a
                java.lang.Object r9 = r9.emit(r10, r0)
                if (r9 != r1) goto L7b
                return r1
            L7b:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    public C2980n(Qj.o0 r1, java.lang.String[] r2) {
            r0 = this;
            r0.<init>()
            r0.f33768a = r1
            r0.f33769b = r2
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.util.Set<? extends java.lang.String>> r3, kotlin.coroutines.Continuation r4) {
            r2 = this;
            androidx.room.n$a r0 = new androidx.room.n$a
            java.lang.String[] r1 = r2.f33769b
            r0.<init>(r3, r1)
            Qj.o0 r2 = r2.f33768a
            r2.getClass()
            fi.a r2 = Qj.o0.l(r2, r0, r4)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L15
            return r2
        L15:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
