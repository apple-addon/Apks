package p233l0;

/* JADX INFO: renamed from: l0.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2", f = "LegacyPlatformTextInputServiceAdapter.android.kt", l = {125}, m = "invokeSuspend", v = 1)
public final class C5270b extends p150gi.i implements p308oi.p<p312p1.U0, kotlin.coroutines.Continuation<?>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f63138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p233l0.C5268a f63139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p233l0.C5272c f63140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p233l0.C5312w0 f63141e;

    /* JADX INFO: renamed from: l0.b$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1", f = "LegacyPlatformTextInputServiceAdapter.android.kt", l = {149}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<?>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f63143b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p312p1.U0 f63144c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p233l0.C5268a f63145d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p233l0.C5272c f63146e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p233l0.C5312w0 f63147f;

        /* JADX INFO: renamed from: l0.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1", f = "LegacyPlatformTextInputServiceAdapter.android.kt", l = {140, 141}, m = "invokeSuspend", v = 1)
        public static final class C0747a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f63148a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p233l0.C5272c f63149b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ p233l0.C5306t0 f63150c;

            /* JADX INFO: renamed from: l0.b$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0748a<T> implements Qj.InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ p233l0.C5306t0 f63151a;

                public C0748a(p233l0.C5306t0 r1) {
                        r0 = this;
                        r0.<init>()
                        r0.f63151a = r1
                        return
                }

                @Override // Qj.InterfaceC1833h
                public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                        r0 = this;
                        kotlin.Unit r1 = (kotlin.Unit) r1
                        l0.t0 r0 = r0.f63151a
                        int r1 = android.os.Build.VERSION.SDK_INT
                        r2 = 34
                        if (r1 < r2) goto L13
                        android.view.inputmethod.InputMethodManager r1 = r0.a()
                        android.view.View r0 = r0.f63377a
                        p233l0.C5292m.a(r1, r0)
                    L13:
                        kotlin.Unit r0 = kotlin.Unit.f62964a
                        return r0
                }
            }

            public C0747a(p233l0.C5272c r1, p233l0.C5306t0 r2, kotlin.coroutines.Continuation r3) {
                    r0 = this;
                    r0.f63149b = r1
                    r0.f63150c = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    l0.b$a$a r2 = new l0.b$a$a
                    l0.t0 r0 = r1.f63150c
                    l0.c r1 = r1.f63149b
                    r2.<init>(r1, r0, r3)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    l0.b$a$a r0 = (p233l0.C5270b.a.C0747a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    r4 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r4.f63148a
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1c
                    if (r1 == r3) goto L18
                    if (r1 == r2) goto L14
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L14:
                    p020ai.r.b(r5)
                    goto L48
                L18:
                    p020ai.r.b(r5)
                    goto L2e
                L1c:
                    p020ai.r.b(r5)
                    com.apple.android.music.collection.mediaapi.fragment.h0 r5 = new com.apple.android.music.collection.mediaapi.fragment.h0
                    r1 = 2
                    r5.<init>(r1)
                    r4.f63148a = r3
                    java.lang.Object r5 = p506z0.C6987m0.b(r5, r4)
                    if (r5 != r0) goto L2e
                    goto L47
                L2e:
                    l0.c r5 = r4.f63149b
                    Qj.i0 r5 = r5.k()
                    if (r5 == 0) goto L4e
                    l0.b$a$a$a r1 = new l0.b$a$a$a
                    l0.t0 r3 = r4.f63150c
                    r1.<init>(r3)
                    r4.f63148a = r2
                    Qj.o0 r5 = (Qj.o0) r5
                    fi.a r4 = Qj.o0.l(r5, r1, r4)
                    if (r4 != r0) goto L48
                L47:
                    return r0
                L48:
                    ai.h r4 = new ai.h
                    r4.<init>()
                    throw r4
                L4e:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        /* JADX INFO: renamed from: l0.b$a$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final /* synthetic */ class C0749b extends kotlin.jvm.internal.C5267k implements p308oi.l<V0.T, kotlin.Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p233l0.C5312w0 f63152a;

            public C0749b(p233l0.C5312w0 r7) {
                    r6 = this;
                    r6.f63152a = r7
                    java.lang.Class<kotlin.jvm.internal.l$a> r2 = kotlin.jvm.internal.l.a.class
                    java.lang.String r3 = "localToScreen"
                    r1 = 1
                    java.lang.String r4 = "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V"
                    r5 = 0
                    r0 = r6
                    r0.<init>(r1, r2, r3, r4, r5)
                    return
            }

            @Override // p308oi.l
            public final kotlin.Unit invoke(V0.T r2) {
                    r1 = this;
                    V0.T r2 = (V0.T) r2
                    float[] r2 = r2.f23204a
                    l0.w0 r1 = r1.f63152a
                    z0.C0 r1 = r1.f63388T
                    java.lang.Object r1 = r1.getValue()
                    m1.A r1 = (p252m1.A) r1
                    if (r1 == 0) goto L1e
                    boolean r0 = r1.b()
                    if (r0 == 0) goto L17
                    goto L18
                L17:
                    r1 = 0
                L18:
                    if (r1 != 0) goto L1b
                    goto L1e
                L1b:
                    r1.u(r2)
                L1e:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public a(p312p1.U0 r1, p233l0.C5268a r2, p233l0.C5272c r3, p233l0.C5312w0 r4, kotlin.coroutines.Continuation r5) {
                r0 = this;
                r0.f63144c = r1
                r0.f63145d = r2
                r0.f63146e = r3
                r0.f63147f = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                l0.b$a r0 = new l0.b$a
                p1.U0 r1 = r6.f63144c
                l0.a r2 = r6.f63145d
                l0.c r3 = r6.f63146e
                l0.w0 r4 = r6.f63147f
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                r0.f63143b = r7
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                l0.b$a r0 = (p233l0.C5270b.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f63142a
                r2 = 0
                r3 = 1
                l0.c r4 = r10.f63146e
                if (r1 == 0) goto L1a
                if (r1 == r3) goto L14
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L14:
                p020ai.r.b(r11)     // Catch: java.lang.Throwable -> L18
                goto L60
            L18:
                r10 = move-exception
                goto L66
            L1a:
                p020ai.r.b(r11)
                java.lang.Object r11 = r10.f63143b
                Nj.G r11 = (Nj.G) r11
                l0.B0$a r1 = p233l0.B0.f63004a
                p1.U0 r5 = r10.f63144c
                android.view.View r6 = r5.getView()
                r1.getClass()
                l0.t0 r1 = new l0.t0
                r1.<init>(r6)
                l0.C0 r6 = new l0.C0
                android.view.View r7 = r5.getView()
                l0.b$a$b r8 = new l0.b$a$b
                l0.w0 r9 = r10.f63147f
                r8.<init>(r9)
                r6.<init>(r7, r8, r1)
                boolean r7 = p192j0.d.f59979a
                if (r7 == 0) goto L4e
                l0.b$a$a r7 = new l0.b$a$a
                r7.<init>(r4, r1, r2)
                r1 = 3
                Nj.C1699g.c(r11, r2, r2, r7, r1)
            L4e:
                l0.a r11 = r10.f63145d
                if (r11 == 0) goto L55
                r11.invoke(r6)
            L55:
                r4.f63190c = r6
                r10.f63142a = r3     // Catch: java.lang.Throwable -> L18
                fi.a r10 = r5.a(r6, r10)     // Catch: java.lang.Throwable -> L18
                if (r10 != r0) goto L60
                return r0
            L60:
                ai.h r10 = new ai.h     // Catch: java.lang.Throwable -> L18
                r10.<init>()     // Catch: java.lang.Throwable -> L18
                throw r10     // Catch: java.lang.Throwable -> L18
            L66:
                r4.f63190c = r2
                throw r10
        }
    }

    public C5270b(p233l0.C5268a r1, p233l0.C5272c r2, p233l0.C5312w0 r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f63139c = r1
            r0.f63140d = r2
            r0.f63141e = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            l0.b r0 = new l0.b
            l0.w0 r1 = r3.f63141e
            l0.a r2 = r3.f63139c
            l0.c r3 = r3.f63140d
            r0.<init>(r2, r3, r1, r5)
            r0.f63138b = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(p312p1.U0 r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            p1.U0 r1 = (p312p1.U0) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            l0.b r0 = (p233l0.C5270b) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f63137a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 == r2) goto L11
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L11:
            p020ai.r.b(r10)
            goto L32
        L15:
            p020ai.r.b(r10)
            java.lang.Object r10 = r9.f63138b
            r4 = r10
            p1.U0 r4 = (p312p1.U0) r4
            l0.b$a r3 = new l0.b$a
            l0.a r5 = r9.f63139c
            l0.c r6 = r9.f63140d
            l0.w0 r7 = r9.f63141e
            r8 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            r9.f63137a = r2
            java.lang.Object r9 = Nj.H.e(r3, r9)
            if (r9 != r0) goto L32
            return r0
        L32:
            ai.h r9 = new ai.h
            r9.<init>()
            throw r9
    }
}
