package p116f5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Qj.InterfaceC1832g<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g f57932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.room.w f57933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I.e1 f57934c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1833h f57935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.room.w f57936b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ I.e1 f57937c;

        /* JADX INFO: renamed from: f5.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1$2", f = "FlowBuilder.kt", l = {224, 223}, m = "emit")
        public static final class C0681a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f57938a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f57939b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public Qj.InterfaceC1833h f57940c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ f5.f.a f57941d;

            public C0681a(f5.f.a r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    r0.f57941d = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f57938a = r2
                    int r2 = r1.f57939b
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f57939b = r2
                    f5.f$a r2 = r1.f57941d
                    r0 = 0
                    java.lang.Object r1 = r2.emit(r0, r1)
                    return r1
            }
        }

        public a(Qj.InterfaceC1833h r1, androidx.room.w r2, I.e1 r3) {
                r0 = this;
                r0.<init>()
                r0.f57935a = r1
                r0.f57936b = r2
                r0.f57937c = r3
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                r5 = this;
                boolean r0 = r7 instanceof f5.f.a.C0681a
                if (r0 == 0) goto L13
                r0 = r7
                f5.f$a$a r0 = (f5.f.a.C0681a) r0
                int r1 = r0.f57939b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f57939b = r1
                goto L18
            L13:
                f5.f$a$a r0 = new f5.f$a$a
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.f57938a
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f57939b
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L38
                if (r2 == r4) goto L32
                if (r2 != r3) goto L2a
                p020ai.r.b(r7)
                goto L5c
            L2a:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L32:
                Qj.h r5 = r0.f57940c
                p020ai.r.b(r7)
                goto L50
            L38:
                p020ai.r.b(r7)
                java.util.Set r6 = (java.util.Set) r6
                Qj.h r6 = r5.f57935a
                r0.f57940c = r6
                r0.f57939b = r4
                androidx.room.w r7 = r5.f57936b
                I.e1 r5 = r5.f57937c
                r2 = 0
                java.lang.Object r7 = p423ue.a.k(r7, r0, r5, r4, r2)
                if (r7 != r1) goto L4f
                goto L5b
            L4f:
                r5 = r6
            L50:
                r6 = 0
                r0.f57940c = r6
                r0.f57939b = r3
                java.lang.Object r5 = r5.emit(r7, r0)
                if (r5 != r1) goto L5c
            L5b:
                return r1
            L5c:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public f(Qj.InterfaceC1832g r1, androidx.room.w r2, I.e1 r3) {
            r0 = this;
            r0.<init>()
            r0.f57932a = r1
            r0.f57933b = r2
            r0.f57934c = r3
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.lang.Object> r4, kotlin.coroutines.Continuation r5) {
            r3 = this;
            f5.f$a r0 = new f5.f$a
            I.e1 r1 = r3.f57934c
            androidx.room.w r2 = r3.f57933b
            r0.<init>(r4, r2, r1)
            Qj.g r3 = r3.f57932a
            java.lang.Object r3 = r3.collect(r0, r5)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L14
            return r3
        L14:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
