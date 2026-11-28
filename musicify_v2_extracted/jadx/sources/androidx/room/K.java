package androidx.room;

import Qj.InterfaceC1833h;
import com.apple.android.music.playback.BR;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1", f = "InvalidationTracker.kt", l = {BR.isItemSelected, BR.isItemSelected, BR.isLoading}, m = "invokeSuspend")
public final class K extends p150gi.i implements p308oi.p<InterfaceC1833h<? super Set<? extends String>>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f33638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I f33639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int[] f33640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String[] f33641e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1", f = "InvalidationTracker.kt", l = {BR.isItemSelected}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ I f33643b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(I i10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f33643b = i10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f33643b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f33642a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f33642a = 1;
                if (this.f33643b.f(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<int[]> f33644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1833h<Set<String>> f33645b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String[] f33646c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int[] f33647d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2", f = "InvalidationTracker.kt", l = {BR.isPageHeader, BR.isSeeAllInvisible}, m = "emit")
        public static final class a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public b f33648a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int[] f33649b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ Object f33650c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ b<T> f33651d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f33652e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(b<? super T> bVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f33651d = bVar;
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f33650c = obj;
                this.f33652e |= Integer.MIN_VALUE;
                return this.f33651d.emit(null, this);
            }
        }

        public b(kotlin.jvm.internal.F f10, InterfaceC1833h interfaceC1833h, String[] strArr, int[] iArr) {
            this.f33644a = f10;
            this.f33645b = interfaceC1833h;
            this.f33646c = strArr;
            this.f33647d = iArr;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
        
            if (r6.emit(r15, r0) == r1) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0096, code lost:
        
            if (r6.emit(r15, r0) == r1) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0098, code lost:
        
            return r1;
         */
        @Override // Qj.InterfaceC1833h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(int[] r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
            /*
                r13 = this;
                boolean r0 = r15 instanceof androidx.room.K.b.a
                if (r0 == 0) goto L13
                r0 = r15
                androidx.room.K$b$a r0 = (androidx.room.K.b.a) r0
                int r1 = r0.f33652e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f33652e = r1
                goto L18
            L13:
                androidx.room.K$b$a r0 = new androidx.room.K$b$a
                r0.<init>(r13, r15)
            L18:
                java.lang.Object r15 = r0.f33650c
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f33652e
                r3 = 1
                r4 = 2
                if (r2 == 0) goto L37
                if (r2 == r3) goto L2f
                if (r2 != r4) goto L27
                goto L2f
            L27:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L2f:
                int[] r14 = r0.f33649b
                androidx.room.K$b r13 = r0.f33648a
                p020ai.r.b(r15)
                goto L99
            L37:
                p020ai.r.b(r15)
                kotlin.jvm.internal.F<int[]> r15 = r13.f33644a
                T r2 = r15.f62969a
                java.lang.String[] r5 = r13.f33646c
                Qj.h<java.util.Set<java.lang.String>> r6 = r13.f33645b
                if (r2 != 0) goto L55
                java.util.Set r15 = p042bi.n.q0(r5)
                r0.f33648a = r13
                r0.f33649b = r14
                r0.f33652e = r3
                java.lang.Object r15 = r6.emit(r15, r0)
                if (r15 != r1) goto L99
                goto L98
            L55:
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                int r3 = r5.length
                r7 = 0
                r8 = r7
            L5d:
                if (r7 >= r3) goto L82
                r9 = r5[r7]
                int r10 = r8 + 1
                T r11 = r15.f62969a
                if (r11 == 0) goto L7a
                int[] r11 = (int[]) r11
                int[] r12 = r13.f33647d
                r8 = r12[r8]
                r11 = r11[r8]
                r8 = r14[r8]
                if (r11 == r8) goto L76
                r2.add(r9)
            L76:
                int r7 = r7 + 1
                r8 = r10
                goto L5d
            L7a:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "Required value was null."
                r13.<init>(r14)
                throw r13
            L82:
                boolean r15 = r2.isEmpty()
                if (r15 != 0) goto L99
                java.util.Set r15 = p042bi.v.R0(r2)
                r0.f33648a = r13
                r0.f33649b = r14
                r0.f33652e = r4
                java.lang.Object r15 = r6.emit(r15, r0)
                if (r15 != r1) goto L99
            L98:
                return r1
            L99:
                kotlin.jvm.internal.F<int[]> r13 = r13.f33644a
                r13.f62969a = r14
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.K.b.emit(int[], kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(I i10, int[] iArr, String[] strArr, Continuation continuation) {
        super(2, continuation);
        this.f33639c = i10;
        this.f33640d = iArr;
        this.f33641e = strArr;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        String[] strArr = this.f33641e;
        K k10 = new K(this.f33639c, this.f33640d, strArr, continuation);
        k10.f33638b = obj;
        return k10;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC1833h<? super Set<? extends String>> interfaceC1833h, Continuation<? super Unit> continuation) {
        return ((K) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
    
        if (Nj.C1699g.f((p108ei.e) r11, r6, r10) == r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
    
        if (r5.f(r6, r10) == r0) goto L27;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f33637a
            int[] r2 = r10.f33640d
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            androidx.room.I r7 = r10.f33639c
            if (r1 == 0) goto L32
            if (r1 == r6) goto L2a
            if (r1 == r5) goto L22
            if (r1 == r4) goto L1c
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1c:
            p020ai.r.b(r11)     // Catch: java.lang.Throwable -> L20
            goto L7e
        L20:
            r10 = move-exception
            goto L84
        L22:
            java.lang.Object r1 = r10.f33638b
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            p020ai.r.b(r11)
            goto L64
        L2a:
            java.lang.Object r1 = r10.f33638b
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            p020ai.r.b(r11)
            goto L52
        L32:
            p020ai.r.b(r11)
            java.lang.Object r11 = r10.f33638b
            Qj.h r11 = (Qj.InterfaceC1833h) r11
            androidx.room.p r1 = r7.f33629h
            boolean r1 = r1.a(r2)
            if (r1 == 0) goto L65
            androidx.room.w r1 = r7.f33622a
            r10.f33638b = r11
            r10.f33637a = r6
            r6 = 0
            ei.e r1 = p423ue.a.h(r1, r6, r10)
            if (r1 != r0) goto L4f
            goto L7d
        L4f:
            r9 = r1
            r1 = r11
            r11 = r9
        L52:
            ei.e r11 = (p108ei.e) r11
            androidx.room.K$a r6 = new androidx.room.K$a
            r6.<init>(r7, r3)
            r10.f33638b = r1
            r10.f33637a = r5
            java.lang.Object r11 = Nj.C1699g.f(r11, r6, r10)
            if (r11 != r0) goto L64
            goto L7d
        L64:
            r11 = r1
        L65:
            kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F     // Catch: java.lang.Throwable -> L20
            r1.<init>()     // Catch: java.lang.Throwable -> L20
            Dg.i r5 = r7.f33630i     // Catch: java.lang.Throwable -> L20
            androidx.room.K$b r6 = new androidx.room.K$b     // Catch: java.lang.Throwable -> L20
            java.lang.String[] r8 = r10.f33641e     // Catch: java.lang.Throwable -> L20
            r6.<init>(r1, r11, r8, r2)     // Catch: java.lang.Throwable -> L20
            r10.f33638b = r3     // Catch: java.lang.Throwable -> L20
            r10.f33637a = r4     // Catch: java.lang.Throwable -> L20
            fi.a r10 = r5.f(r6, r10)     // Catch: java.lang.Throwable -> L20
            if (r10 != r0) goto L7e
        L7d:
            return r0
        L7e:
            ai.h r10 = new ai.h     // Catch: java.lang.Throwable -> L20
            r10.<init>()     // Catch: java.lang.Throwable -> L20
            throw r10     // Catch: java.lang.Throwable -> L20
        L84:
            androidx.room.p r11 = r7.f33629h
            r11.b(r2)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.K.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
