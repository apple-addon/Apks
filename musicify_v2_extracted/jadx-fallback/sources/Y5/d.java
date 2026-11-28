package Y5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Qj.InterfaceC1832g<p198j6.g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.y0 f26741a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1833h f26742a;

        /* JADX INFO: renamed from: Y5.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "coil.compose.AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2", f = "AsyncImagePainter.kt", l = {225}, m = "emit")
        public static final class C0293a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f26743a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f26744b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Y5.d.a f26745c;

            public C0293a(Y5.d.a r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    r0.f26745c = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f26743a = r2
                    int r2 = r1.f26744b
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f26744b = r2
                    Y5.d$a r2 = r1.f26745c
                    r0 = 0
                    java.lang.Object r1 = r2.emit(r0, r1)
                    return r1
            }
        }

        public a(Qj.InterfaceC1833h r1) {
                r0 = this;
                r0.<init>()
                r0.f26742a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
                r8 = this;
                boolean r0 = r10 instanceof Y5.d.a.C0293a
                if (r0 == 0) goto L13
                r0 = r10
                Y5.d$a$a r0 = (Y5.d.a.C0293a) r0
                int r1 = r0.f26744b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f26744b = r1
                goto L18
            L13:
                Y5.d$a$a r0 = new Y5.d$a$a
                r0.<init>(r8, r10)
            L18:
                java.lang.Object r10 = r0.f26743a
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f26744b
                r3 = 1
                if (r2 == 0) goto L30
                if (r2 != r3) goto L28
                p020ai.r.b(r10)
                goto Lae
            L28:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L30:
                p020ai.r.b(r10)
                U0.f r9 = (U0.f) r9
                long r9 = r9.f21757a
                r4 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
                int r2 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
                if (r2 != 0) goto L43
                j6.g r9 = p198j6.g.f60224c
                goto La1
            L43:
                j6.d r2 = Y5.w.f26788b
                float r2 = U0.f.d(r9)
                double r4 = (double) r2
                r6 = 4602678819172646912(0x3fe0000000000000, double:0.5)
                int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r2 < 0) goto La0
                float r2 = U0.f.b(r9)
                double r4 = (double) r2
                int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r2 < 0) goto La0
                j6.g r2 = new j6.g
                float r4 = U0.f.d(r9)
                boolean r5 = java.lang.Float.isInfinite(r4)
                if (r5 != 0) goto L79
                boolean r4 = java.lang.Float.isNaN(r4)
                if (r4 != 0) goto L79
                float r4 = U0.f.d(r9)
                int r4 = p347qi.a.b(r4)
                j6.a$a r5 = new j6.a$a
                r5.<init>(r4)
                goto L7b
            L79:
                j6.a$b r5 = j6.a.b.f60220a
            L7b:
                float r4 = U0.f.b(r9)
                boolean r6 = java.lang.Float.isInfinite(r4)
                if (r6 != 0) goto L99
                boolean r4 = java.lang.Float.isNaN(r4)
                if (r4 != 0) goto L99
                float r9 = U0.f.b(r9)
                int r9 = p347qi.a.b(r9)
                j6.a$a r10 = new j6.a$a
                r10.<init>(r9)
                goto L9b
            L99:
                j6.a$b r10 = j6.a.b.f60220a
            L9b:
                r2.<init>(r5, r10)
                r9 = r2
                goto La1
            La0:
                r9 = 0
            La1:
                if (r9 == 0) goto Lae
                r0.f26744b = r3
                Qj.h r8 = r8.f26742a
                java.lang.Object r8 = r8.emit(r9, r0)
                if (r8 != r1) goto Lae
                return r1
            Lae:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    public d(Qj.y0 r1) {
            r0 = this;
            r0.<init>()
            r0.f26741a = r1
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super p198j6.g> r2, kotlin.coroutines.Continuation r3) {
            r1 = this;
            Y5.d$a r0 = new Y5.d$a
            r0.<init>(r2)
            Qj.y0 r1 = r1.f26741a
            java.lang.Object r1 = r1.collect(r0, r3)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto L10
            return r1
        L10:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
