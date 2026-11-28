package androidx.paging;

import Nj.C1699g;
import Qj.C1825c;
import Qj.InterfaceC1833h;
import T4.C2367q;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1", f = "PageFetcherSnapshot.kt", l = {646, BR.hideDescription, 657}, m = "invokeSuspend")
public final class I extends p150gi.i implements p308oi.p<T4.p0<C<Object>>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f32526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f32527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Zj.c f32528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f32530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ H<Object, Object> f32531f;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2", f = "PageFetcherSnapshot.kt", l = {91}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f32532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ H<Object, Object> f32533b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ T4.p0<C<Object>> f32534c;

        /* JADX INFO: renamed from: androidx.paging.I$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0383a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ T4.p0<C<Object>> f32535a;

            /* JADX INFO: renamed from: androidx.paging.I$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2$1", f = "PageFetcherSnapshot.kt", l = {95}, m = "emit")
            public static final class C0384a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f32536a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C0383a<T> f32537b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public int f32538c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0384a(C0383a<? super T> c0383a, Continuation<? super C0384a> continuation) {
                    super(continuation);
                    this.f32537b = c0383a;
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    this.f32536a = obj;
                    this.f32538c |= Integer.MIN_VALUE;
                    return this.f32537b.emit(null, this);
                }
            }

            public C0383a(T4.p0<C<Object>> p0Var) {
                this.f32535a = p0Var;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // Qj.InterfaceC1833h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(C<Object> c10, Continuation<? super Unit> continuation) {
                C0384a c0384a;
                if (continuation instanceof C0384a) {
                    c0384a = (C0384a) continuation;
                    int i10 = c0384a.f32538c;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0384a.f32538c = i10 - Integer.MIN_VALUE;
                    } else {
                        c0384a = new C0384a(this, continuation);
                    }
                } else {
                    c0384a = new C0384a(this, continuation);
                }
                Object obj = c0384a.f32536a;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i11 = c0384a.f32538c;
                try {
                    if (i11 == 0) {
                        p020ai.r.b(obj);
                        T4.p0<C<Object>> p0Var = this.f32535a;
                        c0384a.f32538c = 1;
                        if (p0Var.I(c10, c0384a) == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p020ai.r.b(obj);
                    }
                } catch (Pj.p unused) {
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(H<Object, Object> h3, T4.p0<C<Object>> p0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f32533b = h3;
            this.f32534c = p0Var;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f32533b, this.f32534c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f32532a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                C1825c c1825cM = Q0.m(this.f32533b.f32521g);
                C0383a c0383a = new C0383a(this.f32534c);
                this.f32532a = 1;
                if (c1825cM.collect(c0383a, this) == aVar) {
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
    @p150gi.e(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$3", f = "PageFetcherSnapshot.kt", l = {105}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f32539a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ H<Object, Object> f32540b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Pj.c f32541c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Pj.c f32542a;

            public a(Pj.c cVar) {
                this.f32542a = cVar;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                this.f32542a.e((Unit) obj);
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Pj.c cVar, H h3, Continuation continuation) {
            super(2, continuation);
            this.f32540b = h3;
            this.f32541c = cVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f32541c, this.f32540b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f32539a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                C2367q c2367q = this.f32540b.f32518d;
                a aVar2 = new a(this.f32541c);
                this.f32539a = 1;
                if (c2367q.collect(aVar2, this) == aVar) {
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
    @p150gi.e(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$4", f = "PageFetcherSnapshot.kt", l = {110}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f32543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f32544b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Pj.c f32545c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ H<Object, Object> f32546d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ H<Object, Object> f32547a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Nj.G f32548b;

            /* JADX INFO: renamed from: androidx.paging.I$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C0385a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f32549a;

                static {
                    int[] iArr = new int[T4.D.values().length];
                    try {
                        iArr[T4.D.REFRESH.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    f32549a = iArr;
                }
            }

            public a(H<Object, Object> h3, Nj.G g10) {
                this.f32547a = h3;
                this.f32548b = g10;
            }

            /* JADX WARN: Code duplicated, block: B:101:0x034c  */
            /* JADX WARN: Code duplicated, block: B:104:0x035a  */
            /* JADX WARN: Code duplicated, block: B:105:0x035e  */
            /* JADX WARN: Code duplicated, block: B:108:0x037e  */
            /* JADX WARN: Code duplicated, block: B:114:0x03ae  */
            /* JADX WARN: Code duplicated, block: B:117:0x03b6  */
            /* JADX WARN: Code duplicated, block: B:124:0x03e4 A[PHI: r5 r6 r7
              0x03e4: PHI (r5v55 Nj.G) = (r5v49 Nj.G), (r5v57 Nj.G), (r5v57 Nj.G) binds: [B:116:0x03b4, B:122:0x03df, B:123:0x03e1] A[DONT_GENERATE, DONT_INLINE]
              0x03e4: PHI (r6v52 androidx.paging.H<java.lang.Object, java.lang.Object>) = 
              (r6v46 androidx.paging.H<java.lang.Object, java.lang.Object>)
              (r6v54 androidx.paging.H<java.lang.Object, java.lang.Object>)
              (r6v54 androidx.paging.H<java.lang.Object, java.lang.Object>)
             binds: [B:116:0x03b4, B:122:0x03df, B:123:0x03e1] A[DONT_GENERATE, DONT_INLINE]
              0x03e4: PHI (r7v38 androidx.paging.y) = (r7v33 androidx.paging.y), (r7v39 androidx.paging.y), (r7v39 androidx.paging.y) binds: [B:116:0x03b4, B:122:0x03df, B:123:0x03e1] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:131:0x03f3 A[PHI: r5 r6 r12
              0x03f3: PHI (r5v53 androidx.paging.H<java.lang.Object, java.lang.Object>) = 
              (r5v26 androidx.paging.H<java.lang.Object, java.lang.Object>)
              (r5v56 androidx.paging.H<java.lang.Object, java.lang.Object>)
             binds: [B:86:0x02fd, B:124:0x03e4] A[DONT_GENERATE, DONT_INLINE]
              0x03f3: PHI (r6v50 Nj.G) = (r6v24 Nj.G), (r6v53 Nj.G) binds: [B:86:0x02fd, B:124:0x03e4] A[DONT_GENERATE, DONT_INLINE]
              0x03f3: PHI (r12v55 androidx.paging.y) = (r12v28 androidx.paging.y), (r12v62 androidx.paging.y) binds: [B:86:0x02fd, B:124:0x03e4] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:133:0x03fb  */
            /* JADX WARN: Code duplicated, block: B:135:0x03ff  */
            /* JADX WARN: Code duplicated, block: B:138:0x0419  */
            /* JADX WARN: Code duplicated, block: B:141:0x0432  */
            /* JADX WARN: Code duplicated, block: B:142:0x0434  */
            /* JADX WARN: Code duplicated, block: B:147:0x0441  */
            /* JADX WARN: Code duplicated, block: B:150:0x044e  */
            /* JADX WARN: Code duplicated, block: B:151:0x0452  */
            /* JADX WARN: Code duplicated, block: B:154:0x046f  */
            /* JADX WARN: Code duplicated, block: B:160:0x049c  */
            /* JADX WARN: Code duplicated, block: B:163:0x04a3  */
            /* JADX WARN: Code duplicated, block: B:166:0x04ba  */
            /* JADX WARN: Code duplicated, block: B:170:0x04ce  */
            /* JADX WARN: Code duplicated, block: B:55:0x0253  */
            /* JADX WARN: Code duplicated, block: B:58:0x0261  */
            /* JADX WARN: Code duplicated, block: B:59:0x0265  */
            /* JADX WARN: Code duplicated, block: B:62:0x0284  */
            /* JADX WARN: Code duplicated, block: B:68:0x02b3  */
            /* JADX WARN: Code duplicated, block: B:71:0x02bb  */
            /* JADX WARN: Code duplicated, block: B:78:0x02e8 A[PHI: r5 r6 r7
              0x02e8: PHI (r5v28 Nj.G) = (r5v22 Nj.G), (r5v30 Nj.G), (r5v30 Nj.G) binds: [B:70:0x02b9, B:76:0x02e3, B:77:0x02e5] A[DONT_GENERATE, DONT_INLINE]
              0x02e8: PHI (r6v26 androidx.paging.H<java.lang.Object, java.lang.Object>) = 
              (r6v20 androidx.paging.H<java.lang.Object, java.lang.Object>)
              (r6v28 androidx.paging.H<java.lang.Object, java.lang.Object>)
              (r6v28 androidx.paging.H<java.lang.Object, java.lang.Object>)
             binds: [B:70:0x02b9, B:76:0x02e3, B:77:0x02e5] A[DONT_GENERATE, DONT_INLINE]
              0x02e8: PHI (r7v16 androidx.paging.y) = (r7v12 androidx.paging.y), (r7v17 androidx.paging.y), (r7v17 androidx.paging.y) binds: [B:70:0x02b9, B:76:0x02e3, B:77:0x02e5] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code duplicated, block: B:85:0x02f7 A[PHI: r5 r6 r12
              0x02f7: PHI (r5v26 androidx.paging.H<java.lang.Object, java.lang.Object>) = 
              (r5v4 androidx.paging.H<java.lang.Object, java.lang.Object>)
              (r5v29 androidx.paging.H<java.lang.Object, java.lang.Object>)
             binds: [B:54:0x0251, B:78:0x02e8] A[DONT_GENERATE, DONT_INLINE]
              0x02f7: PHI (r6v24 Nj.G) = (r6v3 Nj.G), (r6v27 Nj.G) binds: [B:54:0x0251, B:78:0x02e8] A[DONT_GENERATE, DONT_INLINE]
              0x02f7: PHI (r12v28 androidx.paging.y) = (r12v7 androidx.paging.y), (r12v32 androidx.paging.y) binds: [B:54:0x0251, B:78:0x02e8] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:87:0x02ff  */
            /* JADX WARN: Code duplicated, block: B:89:0x0303  */
            /* JADX WARN: Code duplicated, block: B:92:0x031e  */
            /* JADX WARN: Code duplicated, block: B:95:0x033c  */
            /* JADX WARN: Code duplicated, block: B:96:0x033e  */
            /* JADX WARN: Code restructure failed: missing block: B:118:0x03cc, code lost:
            
                if (r12.a(r0) == r1) goto L165;
             */
            /* JADX WARN: Code restructure failed: missing block: B:72:0x02d0, code lost:
            
                if (r12.a(r0) == r1) goto L165;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r12v0, types: [androidx.paging.I$c$a, androidx.paging.I$c$a<T>, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r12v1, types: [Zj.a] */
            /* JADX WARN: Type inference failed for: r12v100 */
            /* JADX WARN: Type inference failed for: r12v103 */
            /* JADX WARN: Type inference failed for: r12v104 */
            /* JADX WARN: Type inference failed for: r12v106 */
            /* JADX WARN: Type inference failed for: r12v107 */
            /* JADX WARN: Type inference failed for: r12v14, types: [Zj.a] */
            /* JADX WARN: Type inference failed for: r12v2, types: [Zj.a] */
            /* JADX WARN: Type inference failed for: r12v3, types: [Zj.a] */
            /* JADX WARN: Type inference failed for: r12v41, types: [Zj.a] */
            /* JADX WARN: Type inference failed for: r12v71, types: [Zj.a] */
            /* JADX WARN: Type inference failed for: r12v99 */
            /* JADX WARN: Type inference failed for: r6v1 */
            /* JADX WARN: Type inference failed for: r6v2, types: [androidx.paging.I$c$a] */
            /* JADX WARN: Type inference failed for: r6v69 */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object c(kotlin.coroutines.Continuation r13) {
                /*
                    Method dump skipped, instruction units count: 1290
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.paging.I.c.a.c(kotlin.coroutines.Continuation):java.lang.Object");
            }

            @Override // Qj.InterfaceC1833h
            public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return c(continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Pj.c cVar, H h3, Continuation continuation) {
            super(2, continuation);
            this.f32545c = cVar;
            this.f32546d = h3;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f32545c, this.f32546d, continuation);
            cVar.f32544b = obj;
            return cVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f32543a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Nj.G g10 = (Nj.G) this.f32544b;
                C1825c c1825cM = Q0.m(this.f32545c);
                a aVar2 = new a(this.f32546d, g10);
                this.f32543a = 1;
                if (c1825cM.collect(aVar2, this) == aVar) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(H<Object, Object> h3, Continuation<? super I> continuation) {
        super(2, continuation);
        this.f32531f = h3;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        I i10 = new I(this.f32531f, continuation);
        i10.f32530e = obj;
        return i10;
    }

    @Override // p308oi.p
    public final Object invoke(T4.p0<C<Object>> p0Var, Continuation<? super Unit> continuation) {
        return ((I) create(p0Var, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bd  */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        T4.p0 p0Var;
        T4.p0 p0Var2;
        N.a<Object, Object> aVar;
        Zj.c cVar;
        T4.p0 p0Var3;
        Zj.a aVar2;
        N.a<Object, Object> aVar3;
        AbstractC2950x abstractC2950xA;
        p129fi.a aVar4 = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f32529d;
        H<Object, Object> h3 = this.f32531f;
        if (i10 != 0) {
            if (i10 == 1) {
                Zj.c cVar2 = this.f32528c;
                N.a aVar5 = (N.a) this.f32527b;
                T4.j0 j0Var = (T4.j0) this.f32526a;
                p0Var = (T4.p0) this.f32530e;
                p020ai.r.b(obj);
                try {
                    d0 d0VarA = aVar5.f32593b.a(null);
                    cVar2.b(null);
                    j0Var.a(d0VarA);
                } catch (Throwable th2) {
                    cVar2.b(null);
                    throw th2;
                }
            } else {
                if (i10 == 2) {
                    p0Var2 = (T4.p0) this.f32530e;
                    p020ai.r.b(obj);
                    aVar = h3.f32522h;
                    cVar = aVar.f32592a;
                    this.f32530e = p0Var2;
                    this.f32526a = aVar;
                    this.f32527b = cVar;
                    this.f32529d = 3;
                    if (cVar.a(this) != aVar4) {
                        p0Var3 = p0Var2;
                        aVar2 = cVar;
                        aVar3 = aVar;
                    }
                    return aVar4;
                }
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (Zj.a) this.f32527b;
                aVar3 = (N.a) this.f32526a;
                p0Var3 = (T4.p0) this.f32530e;
                p020ai.r.b(obj);
            }
            try {
                abstractC2950xA = aVar3.f32593b.l.a(T4.D.REFRESH);
                aVar2.b(null);
                if (!(abstractC2950xA instanceof AbstractC2950x.a)) {
                    H.d(h3, p0Var3);
                }
                return Unit.f62964a;
            } catch (Throwable th3) {
                aVar2.b(null);
                throw th3;
            }
        }
        p020ai.r.b(obj);
        p0Var = (T4.p0) this.f32530e;
        if (!h3.f32520f.compareAndSet(false, true)) {
            throw new IllegalStateException("Attempt to collect twice from pageEventFlow, which is an illegal operation. Did you forget to call Flow<PagingData<*>>.cachedIn(coroutineScope)?");
        }
        C1699g.c(p0Var, null, null, new a(h3, p0Var, null), 3);
        Pj.c cVarA = Pj.k.a(0, 6, null);
        C1699g.c(p0Var, null, null, new b(cVarA, h3, null), 3);
        C1699g.c(p0Var, null, null, new c(cVarA, h3, null), 3);
        this.f32530e = p0Var;
        this.f32526a = null;
        this.f32527b = null;
        this.f32528c = null;
        this.f32529d = 2;
        if (h3.f(this) != aVar4) {
            p0Var2 = p0Var;
            aVar = h3.f32522h;
            cVar = aVar.f32592a;
            this.f32530e = p0Var2;
            this.f32526a = aVar;
            this.f32527b = cVar;
            this.f32529d = 3;
            if (cVar.a(this) != aVar4) {
                p0Var3 = p0Var2;
                aVar2 = cVar;
                aVar3 = aVar;
                abstractC2950xA = aVar3.f32593b.l.a(T4.D.REFRESH);
                aVar2.b(null);
                if (!(abstractC2950xA instanceof AbstractC2950x.a)) {
                    H.d(h3, p0Var3);
                }
                return Unit.f62964a;
            }
        }
        return aVar4;
    }
}
