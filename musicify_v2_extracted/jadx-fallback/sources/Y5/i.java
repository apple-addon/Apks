package Y5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements Qj.InterfaceC1832g<p198j6.g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.y0 f26753a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1833h f26754a;

        /* JADX INFO: renamed from: Y5.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "coil.compose.ConstraintsSizeResolver$size$$inlined$mapNotNull$1$2", f = "ConstraintsSizeResolver.kt", l = {225}, m = "emit")
        public static final class C0294a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f26755a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f26756b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Y5.i.a f26757c;

            public C0294a(Y5.i.a r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    r0.f26757c = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f26755a = r2
                    int r2 = r1.f26756b
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f26756b = r2
                    Y5.i$a r2 = r1.f26757c
                    r0 = 0
                    java.lang.Object r1 = r2.emit(r0, r1)
                    return r1
            }
        }

        public a(Qj.InterfaceC1833h r1) {
                r0 = this;
                r0.<init>()
                r0.f26754a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                r7 = this;
                r0 = 1
                boolean r1 = r9 instanceof Y5.i.a.C0294a
                if (r1 == 0) goto L14
                r1 = r9
                Y5.i$a$a r1 = (Y5.i.a.C0294a) r1
                int r2 = r1.f26756b
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L14
                int r2 = r2 - r3
                r1.f26756b = r2
                goto L19
            L14:
                Y5.i$a$a r1 = new Y5.i$a$a
                r1.<init>(r7, r9)
            L19:
                java.lang.Object r9 = r1.f26755a
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                int r3 = r1.f26756b
                if (r3 == 0) goto L30
                if (r3 != r0) goto L28
                p020ai.r.b(r9)
                goto La3
            L28:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L30:
                p020ai.r.b(r9)
                O1.a r8 = (O1.a) r8
                long r8 = r8.f14391a
                j6.d r3 = Y5.w.f26788b
                r3 = 3
                long r3 = r3 & r8
                int r3 = (int) r3
                r4 = r3 & 1
                int r4 = r4 << r0
                r3 = r3 & 2
                int r3 = r3 >> r0
                int r3 = r3 * 3
                int r3 = r3 + r4
                r4 = 33
                long r4 = r8 >> r4
                int r4 = (int) r4
                int r5 = r3 + 13
                int r5 = r0 << r5
                int r5 = r5 - r0
                r4 = r4 & r5
                int r4 = r4 - r0
                int r5 = r3 + 46
                long r5 = r8 >> r5
                int r5 = (int) r5
                int r3 = 18 - r3
                int r3 = r0 << r3
                int r3 = r3 - r0
                r3 = r3 & r5
                int r3 = r3 - r0
                r5 = 0
                if (r4 != 0) goto L63
                r4 = r0
                goto L64
            L63:
                r4 = r5
            L64:
                if (r3 != 0) goto L67
                r5 = r0
            L67:
                r3 = r4 | r5
                if (r3 == 0) goto L6d
                r8 = 0
                goto L96
            L6d:
                boolean r3 = O1.a.d(r8)
                if (r3 == 0) goto L7d
                int r3 = O1.a.h(r8)
                j6.a$a r4 = new j6.a$a
                r4.<init>(r3)
                goto L7f
            L7d:
                j6.a$b r4 = j6.a.b.f60220a
            L7f:
                boolean r3 = O1.a.c(r8)
                if (r3 == 0) goto L8f
                int r8 = O1.a.g(r8)
                j6.a$a r9 = new j6.a$a
                r9.<init>(r8)
                goto L91
            L8f:
                j6.a$b r9 = j6.a.b.f60220a
            L91:
                j6.g r8 = new j6.g
                r8.<init>(r4, r9)
            L96:
                if (r8 == 0) goto La3
                r1.f26756b = r0
                Qj.h r7 = r7.f26754a
                java.lang.Object r7 = r7.emit(r8, r1)
                if (r7 != r2) goto La3
                return r2
            La3:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    public i(Qj.y0 r1) {
            r0 = this;
            r0.<init>()
            r0.f26753a = r1
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super p198j6.g> r2, kotlin.coroutines.Continuation r3) {
            r1 = this;
            Y5.i$a r0 = new Y5.i$a
            r0.<init>(r2)
            Qj.y0 r1 = r1.f26753a
            java.lang.Object r1 = r1.collect(r0, r3)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto L10
            return r1
        L10:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
