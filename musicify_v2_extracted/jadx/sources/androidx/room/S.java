package androidx.room;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1", f = "InvalidationTracker.kt", l = {BR.networkBadgeUrl, BR.numberSongs}, m = "invokeSuspend")
public final class S extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f33704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I f33705c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1$1", f = "InvalidationTracker.kt", l = {BR.outOfSync, BR.outlineResource}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<F<Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public C2982p.a[] f33706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public I f33707b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public G f33708c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33709d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f33710e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f33711f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f33712g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ C2982p.a[] f33713h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ I f33714j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ G f33715k;

        /* JADX INFO: renamed from: androidx.room.S$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0399a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f33716a;

            static {
                int[] iArr = new int[C2982p.a.values().length];
                try {
                    iArr[C2982p.a.NO_OP.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[C2982p.a.ADD.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[C2982p.a.REMOVE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f33716a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2982p.a[] aVarArr, I i10, G g10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f33713h = aVarArr;
            this.f33714j = i10;
            this.f33715k = g10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f33713h, this.f33714j, this.f33715k, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(F<Unit> f10, Continuation<? super Unit> continuation) {
            return ((a) create(f10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0034  */
        /* JADX WARN: Code duplicated, block: B:26:0x007a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x007a -> B:27:0x007b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f33712g
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L24
                if (r1 == r2) goto Lc
                if (r1 != r3) goto L1c
            Lc:
                int r1 = r11.f33711f
                int r4 = r11.f33710e
                int r5 = r11.f33709d
                androidx.room.G r6 = r11.f33708c
                androidx.room.I r7 = r11.f33707b
                androidx.room.p$a[] r8 = r11.f33706a
                p020ai.r.b(r12)
                goto L5d
            L1c:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L24:
                p020ai.r.b(r12)
                androidx.room.p$a[] r12 = r11.f33713h
                int r1 = r12.length
                r4 = 0
                androidx.room.I r5 = r11.f33714j
                androidx.room.G r6 = r11.f33715k
                r8 = r12
                r12 = r4
                r7 = r5
            L32:
                if (r4 >= r1) goto L7d
                r5 = r8[r4]
                int r9 = r12 + 1
                int[] r10 = androidx.room.S.a.C0399a.f33716a
                int r5 = r5.ordinal()
                r5 = r10[r5]
                if (r5 == r2) goto L7a
                if (r5 == r3) goto L65
                r10 = 3
                if (r5 != r10) goto L5f
                r11.f33706a = r8
                r11.f33707b = r7
                r11.f33708c = r6
                r11.f33709d = r9
                r11.f33710e = r4
                r11.f33711f = r1
                r11.f33712g = r3
                java.lang.Object r12 = androidx.room.I.d(r7, r6, r12, r11)
                if (r12 != r0) goto L5c
                goto L79
            L5c:
                r5 = r9
            L5d:
                r12 = r5
                goto L7b
            L5f:
                ai.n r11 = new ai.n
                r11.<init>()
                throw r11
            L65:
                r11.f33706a = r8
                r11.f33707b = r7
                r11.f33708c = r6
                r11.f33709d = r9
                r11.f33710e = r4
                r11.f33711f = r1
                r11.f33712g = r2
                java.lang.Object r12 = androidx.room.I.c(r7, r6, r12, r11)
                if (r12 != r0) goto L5c
            L79:
                return r0
            L7a:
                r12 = r9
            L7b:
                int r4 = r4 + r2
                goto L32
            L7d:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.S.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(I i10, Continuation<? super S> continuation) {
        super(2, continuation);
        this.f33705c = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        S s10 = new S(this.f33705c, continuation);
        s10.f33704b = obj;
        return s10;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((S) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a1, code lost:
    
        if (r2.a(r3, r6, r19) == r1) goto L48;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            r19 = this;
            r0 = r19
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f33703a
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L25
            if (r2 == r3) goto L1b
            if (r2 != r4) goto L13
            p020ai.r.b(r20)
            goto La4
        L13:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L1b:
            java.lang.Object r2 = r0.f33704b
            androidx.room.G r2 = (androidx.room.G) r2
            p020ai.r.b(r20)
            r5 = r20
            goto L38
        L25:
            p020ai.r.b(r20)
            java.lang.Object r2 = r0.f33704b
            androidx.room.G r2 = (androidx.room.G) r2
            r0.f33704b = r2
            r0.f33703a = r3
            java.lang.Object r5 = r2.b(r0)
            if (r5 != r1) goto L38
            goto La3
        L38:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L43
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L43:
            androidx.room.I r5 = r0.f33705c
            androidx.room.p r6 = r5.f33629h
            long[] r7 = r6.f33794b
            java.util.concurrent.locks.ReentrantLock r8 = r6.f33793a
            r8.lock()
            boolean r9 = r6.f33796d     // Catch: java.lang.Throwable -> L7b
            r10 = 0
            if (r9 != 0) goto L58
            r8.unlock()
            r12 = r10
            goto L90
        L58:
            r9 = 0
            r6.f33796d = r9     // Catch: java.lang.Throwable -> L7b
            int r11 = r7.length     // Catch: java.lang.Throwable -> L7b
            androidx.room.p$a[] r12 = new androidx.room.C2982p.a[r11]     // Catch: java.lang.Throwable -> L7b
            r13 = r9
            r14 = r13
        L60:
            if (r13 >= r11) goto L89
            r15 = r7[r13]     // Catch: java.lang.Throwable -> L7b
            r17 = 0
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 <= 0) goto L6c
            r15 = r3
            goto L6d
        L6c:
            r15 = r9
        L6d:
            boolean[] r3 = r6.f33795c     // Catch: java.lang.Throwable -> L7b
            boolean r9 = r3[r13]     // Catch: java.lang.Throwable -> L7b
            if (r15 == r9) goto L80
            r3[r13] = r15     // Catch: java.lang.Throwable -> L7b
            if (r15 == 0) goto L7d
            androidx.room.p$a r3 = androidx.room.C2982p.a.ADD     // Catch: java.lang.Throwable -> L7b
        L79:
            r14 = 1
            goto L82
        L7b:
            r0 = move-exception
            goto La7
        L7d:
            androidx.room.p$a r3 = androidx.room.C2982p.a.REMOVE     // Catch: java.lang.Throwable -> L7b
            goto L79
        L80:
            androidx.room.p$a r3 = androidx.room.C2982p.a.NO_OP     // Catch: java.lang.Throwable -> L7b
        L82:
            r12[r13] = r3     // Catch: java.lang.Throwable -> L7b
            int r13 = r13 + 1
            r3 = 1
            r9 = 0
            goto L60
        L89:
            if (r14 == 0) goto L8c
            goto L8d
        L8c:
            r12 = r10
        L8d:
            r8.unlock()
        L90:
            if (r12 == 0) goto La4
            androidx.room.G$a r3 = androidx.room.G.a.IMMEDIATE
            androidx.room.S$a r6 = new androidx.room.S$a
            r6.<init>(r12, r5, r2, r10)
            r0.f33704b = r10
            r0.f33703a = r4
            java.lang.Object r0 = r2.a(r3, r6, r0)
            if (r0 != r1) goto La4
        La3:
            return r1
        La4:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        La7:
            r8.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.S.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
