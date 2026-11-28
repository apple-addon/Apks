package p376Rj;

import ai.C8541r;
import bi.C10049A;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p152H1.C1865a;
import p292Nj.InterfaceC4052G;
import p334Pj.C4677c;
import p334Pj.InterfaceC4682h;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Rj.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5499n {

    /* JADX INFO: renamed from: Rj.n$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", m24904f = "Combine.kt", m24905l = {51, 73, 76}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC4682h f18745a;

        /* JADX INFO: renamed from: b */
        public byte[] f18746b;

        /* JADX INFO: renamed from: c */
        public int f18747c;

        /* JADX INFO: renamed from: d */
        public int f18748d;

        /* JADX INFO: renamed from: e */
        public int f18749e;

        /* JADX INFO: renamed from: f */
        public /* synthetic */ Object f18750f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC4864g<Object>[] f18751g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ InterfaceC21222a<Object[]> f18752h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AbstractC18781i f18753j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC4866h<Object> f18754k;

        /* JADX INFO: renamed from: Rj.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1", m24904f = "Combine.kt", m24905l = {28}, m24906m = "invokeSuspend")
        public static final class C26019a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f18755a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC4864g<Object>[] f18756b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ int f18757c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ AtomicInteger f18758d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C4677c f18759e;

            /* JADX INFO: renamed from: Rj.n$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C26020a<T> implements InterfaceC4866h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ C4677c f18760a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ int f18761b;

                /* JADX INFO: renamed from: Rj.n$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1", m24904f = "Combine.kt", m24905l = {29, 30}, m24906m = "emit")
                public static final class C26021a extends AbstractC18775c {

                    /* JADX INFO: renamed from: a */
                    public /* synthetic */ Object f18762a;

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ C26020a<T> f18763b;

                    /* JADX INFO: renamed from: c */
                    public int f18764c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C26021a(C26020a<? super T> c26020a, Continuation<? super C26021a> continuation) {
                        super(continuation);
                        this.f18763b = c26020a;
                    }

                    @Override // gi.AbstractC18773a
                    public final Object invokeSuspend(Object obj) {
                        this.f18762a = obj;
                        this.f18764c |= Integer.MIN_VALUE;
                        return this.f18763b.emit(null, this);
                    }
                }

                public C26020a(C4677c c4677c, int i10) {
                    this.f18760a = c4677c;
                    this.f18761b = i10;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
                
                    if (p731k8.C19754V.m26293f(r0) == r1) goto L21;
                 */
                @Override // p355Qj.InterfaceC4866h
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(T t9, Continuation<? super Unit> continuation) {
                    C26021a c26021a;
                    if (continuation instanceof C26021a) {
                        c26021a = (C26021a) continuation;
                        int i10 = c26021a.f18764c;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c26021a.f18764c = i10 - Integer.MIN_VALUE;
                        } else {
                            c26021a = new C26021a(this, continuation);
                        }
                    } else {
                        c26021a = new C26021a(this, continuation);
                    }
                    Object obj = c26021a.f18762a;
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i11 = c26021a.f18764c;
                    if (i11 == 0) {
                        C8541r.m11034b(obj);
                        C10049A c10049a = new C10049A(this.f18761b, t9);
                        c26021a.f18764c = 1;
                        if (this.f18760a.mo6942I(c10049a, c26021a) != enumC18475a) {
                        }
                        return enumC18475a;
                    }
                    if (i11 == 1) {
                        C8541r.m11034b(obj);
                    } else {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                    }
                    return Unit.f64582a;
                    c26021a.f18764c = 2;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26019a(InterfaceC4864g[] interfaceC4864gArr, int i10, AtomicInteger atomicInteger, C4677c c4677c, Continuation continuation) {
                super(2, continuation);
                this.f18756b = interfaceC4864gArr;
                this.f18757c = i10;
                this.f18758d = atomicInteger;
                this.f18759e = c4677c;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C26019a(this.f18756b, this.f18757c, this.f18758d, this.f18759e, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((C26019a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f18755a;
                AtomicInteger atomicInteger = this.f18758d;
                C4677c c4677c = this.f18759e;
                try {
                    if (i10 == 0) {
                        C8541r.m11034b(obj);
                        InterfaceC4864g<Object>[] interfaceC4864gArr = this.f18756b;
                        int i11 = this.f18757c;
                        InterfaceC4864g<Object> interfaceC4864g = interfaceC4864gArr[i11];
                        C26020a c26020a = new C26020a(c4677c, i11);
                        this.f18755a = 1;
                        if (interfaceC4864g.collect(c26020a, this) == enumC18475a) {
                            return enumC18475a;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                    }
                    if (atomicInteger.decrementAndGet() == 0) {
                        c4677c.mo6941H(null);
                    }
                    return Unit.f64582a;
                } catch (Throwable th2) {
                    if (atomicInteger.decrementAndGet() == 0) {
                        c4677c.mo6941H(null);
                    }
                    throw th2;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC4866h interfaceC4866h, Continuation continuation, InterfaceC21222a interfaceC21222a, InterfaceC21238q interfaceC21238q, InterfaceC4864g[] interfaceC4864gArr) {
            super(2, continuation);
            this.f18751g = interfaceC4864gArr;
            this.f18752h = interfaceC21222a;
            this.f18753j = (AbstractC18781i) interfaceC21238q;
            this.f18754k = interfaceC4866h;
        }

        /* JADX WARN: Type inference failed for: r4v0, types: [gi.i, oi.q] */
        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            ?? r10 = this.f18753j;
            a aVar = new a(this.f18754k, continuation, this.f18752h, r10, this.f18751g);
            aVar.f18750f = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00af  */
        /* JADX WARN: Code duplicated, block: B:32:0x00b5  */
        /* JADX WARN: Code duplicated, block: B:34:0x00c4 A[DONT_INVERT, EDGE_INSN: B:34:0x00c4->B:20:0x0085 BREAK  A[LOOP:0: B:27:0x00a5->B:45:?]] */
        /* JADX WARN: Code duplicated, block: B:35:0x00c6  */
        /* JADX WARN: Code duplicated, block: B:37:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:40:0x00e7  */
        /* JADX WARN: Code duplicated, block: B:44:0x00c4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:27:0x00a5->B:45:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r13v2, types: [gi.i, oi.q] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00e4 -> B:20:0x0085). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00fc -> B:20:0x0085). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:34:0x00c4
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 255
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p376Rj.C5499n.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Object m8118a(InterfaceC4866h interfaceC4866h, Continuation continuation, InterfaceC21222a interfaceC21222a, InterfaceC21238q interfaceC21238q, InterfaceC4864g[] interfaceC4864gArr) {
        a aVar = new a(interfaceC4866h, null, interfaceC21222a, interfaceC21238q, interfaceC4864gArr);
        C5501p c5501p = new C5501p(continuation, continuation.getContext());
        Object objM3096l = C1865a.m3096l(c5501p, true, c5501p, aVar);
        return objM3096l == EnumC18475a.COROUTINE_SUSPENDED ? objM3096l : Unit.f64582a;
    }
}
