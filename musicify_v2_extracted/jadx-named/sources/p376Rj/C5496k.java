package p376Rj;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import p292Nj.C4054H;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p334Pj.EnumC4675a;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Rj.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5496k<T, R> extends AbstractC5494i<T, R> {

    /* JADX INFO: renamed from: e */
    public final AbstractC18781i f18722e;

    /* JADX INFO: renamed from: Rj.k$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3", m24904f = "Merge.kt", m24905l = {23}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f18723a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f18724b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C5496k<T, R> f18725c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC4866h<R> f18726d;

        /* JADX INFO: renamed from: Rj.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26017a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C19964F<InterfaceC4124r0> f18727a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC4052G f18728b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C5496k<T, R> f18729c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ InterfaceC4866h<R> f18730d;

            /* JADX INFO: renamed from: Rj.k$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2", m24904f = "Merge.kt", m24905l = {30}, m24906m = "invokeSuspend")
            public static final class C26018a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a */
                public int f18731a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C5496k<T, R> f18732b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC4866h<R> f18733c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ T f18734d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C26018a(C5496k<T, R> c5496k, InterfaceC4866h<? super R> interfaceC4866h, T t9, Continuation<? super C26018a> continuation) {
                    super(2, continuation);
                    this.f18732b = c5496k;
                    this.f18733c = interfaceC4866h;
                    this.f18734d = t9;
                }

                @Override // gi.AbstractC18773a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C26018a(this.f18732b, this.f18733c, this.f18734d, continuation);
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                    return ((C26018a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
                }

                /* JADX WARN: Type inference failed for: r4v2, types: [gi.i, oi.q] */
                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i10 = this.f18731a;
                    if (i10 == 0) {
                        C8541r.m11034b(obj);
                        ?? r10 = this.f18732b.f18722e;
                        this.f18731a = 1;
                        if (r10.invoke(this.f18733c, this.f18734d, this) == enumC18475a) {
                            return enumC18475a;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                    }
                    return Unit.f64582a;
                }
            }

            /* JADX INFO: renamed from: Rj.k$a$a$b */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1", m24904f = "Merge.kt", m24905l = {26}, m24906m = "emit")
            public static final class b extends AbstractC18775c {

                /* JADX INFO: renamed from: a */
                public C26017a f18735a;

                /* JADX INFO: renamed from: b */
                public Object f18736b;

                /* JADX INFO: renamed from: c */
                public InterfaceC4124r0 f18737c;

                /* JADX INFO: renamed from: d */
                public /* synthetic */ Object f18738d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C26017a<T> f18739e;

                /* JADX INFO: renamed from: f */
                public int f18740f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(C26017a<? super T> c26017a, Continuation<? super b> continuation) {
                    super(continuation);
                    this.f18739e = c26017a;
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    this.f18738d = obj;
                    this.f18740f |= Integer.MIN_VALUE;
                    return this.f18739e.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C26017a(C19964F<InterfaceC4124r0> c19964f, InterfaceC4052G interfaceC4052G, C5496k<T, R> c5496k, InterfaceC4866h<? super R> interfaceC4866h) {
                this.f18727a = c19964f;
                this.f18728b = interfaceC4052G;
                this.f18729c = c5496k;
                this.f18730d = interfaceC4866h;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p355Qj.InterfaceC4866h
            public final Object emit(T t9, Continuation<? super Unit> continuation) {
                b bVar;
                if (continuation instanceof b) {
                    bVar = (b) continuation;
                    int i10 = bVar.f18740f;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        bVar.f18740f = i10 - Integer.MIN_VALUE;
                    } else {
                        bVar = new b(this, continuation);
                    }
                } else {
                    bVar = new b(this, continuation);
                }
                Object obj = bVar.f18738d;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = bVar.f18740f;
                if (i11 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4124r0 interfaceC4124r0 = this.f18727a.f64587a;
                    if (interfaceC4124r0 != null) {
                        interfaceC4124r0.mo6132a(new C5498m());
                        bVar.f18735a = this;
                        bVar.f18736b = t9;
                        bVar.f18737c = interfaceC4124r0;
                        bVar.f18740f = 1;
                        if (interfaceC4124r0.mo6130L(bVar) == enumC18475a) {
                            return enumC18475a;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    t9 = (T) bVar.f18736b;
                    this = bVar.f18735a;
                    C8541r.m11034b(obj);
                }
                this.f18727a.f64587a = (T) C4101g.m6221c(this.f18728b, null, EnumC4056I.UNDISPATCHED, new C26018a(this.f18729c, this.f18730d, t9, null), 1);
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C5496k<T, R> c5496k, InterfaceC4866h<? super R> interfaceC4866h, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f18725c = c5496k;
            this.f18726d = interfaceC4866h;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f18725c, this.f18726d, continuation);
            aVar.f18724b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to Rj.k$a for r7v4 'this'  kotlin.coroutines.Continuation
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
                int r1 = r7.f18723a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                ai.C8541r.m11034b(r8)
                goto L35
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L15:
                ai.C8541r.m11034b(r8)
                java.lang.Object r8 = r7.f18724b
                Nj.G r8 = (p292Nj.InterfaceC4052G) r8
                kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
                r1.<init>()
                Rj.k<T, R> r3 = r7.f18725c
                Qj.g<S> r4 = r3.f18721d
                Rj.k$a$a r5 = new Rj.k$a$a
                Qj.h<R> r6 = r7.f18726d
                r5.<init>(r1, r8, r3, r6)
                r7.f18723a = r2
                java.lang.Object r7 = r4.collect(r5, r7)
                if (r7 != r0) goto L35
                return r0
            L35:
                kotlin.Unit r7 = kotlin.Unit.f64582a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: p376Rj.C5496k.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C5496k(InterfaceC21238q<? super InterfaceC4866h<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> interfaceC21238q, InterfaceC4864g<? extends T> interfaceC4864g, InterfaceC18310e interfaceC18310e, int i10, EnumC4675a enumC4675a) {
        super(i10, enumC4675a, interfaceC4864g, interfaceC18310e);
        this.f18722e = (AbstractC18781i) interfaceC21238q;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.q] */
    @Override // p376Rj.AbstractC5492g
    /* JADX INFO: renamed from: g */
    public final AbstractC5492g<R> mo7100g(InterfaceC18310e interfaceC18310e, int i10, EnumC4675a enumC4675a) {
        return new C5496k(this.f18722e, this.f18721d, interfaceC18310e, i10, enumC4675a);
    }

    @Override // p376Rj.AbstractC5494i
    /* JADX INFO: renamed from: k */
    public final Object mo8117k(InterfaceC4866h<? super R> interfaceC4866h, Continuation<? super Unit> continuation) {
        Object objM6146e = C4054H.m6146e(new a(this, interfaceC4866h, null), continuation);
        return objM6146e == EnumC18475a.COROUTINE_SUSPENDED ? objM6146e : Unit.f64582a;
    }
}
