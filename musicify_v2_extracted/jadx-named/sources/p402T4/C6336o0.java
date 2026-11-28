package p402T4;

import ai.C8541r;
import com.apple.android.music.library3.C12947Q0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p334Pj.C4677c;
import p334Pj.InterfaceC4684j;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: T4.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6336o0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: T4.o0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1", m24904f = "SimpleChannelFlow.kt", m24905l = {49}, m24906m = "invokeSuspend")
    public static final class a<T> extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f21302a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f21303b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC18781i f21304c;

        /* JADX INFO: renamed from: T4.o0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1$1", m24904f = "SimpleChannelFlow.kt", m24905l = {67, 68}, m24906m = "invokeSuspend")
        public static final class C26031a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public InterfaceC4684j f21305a;

            /* JADX INFO: renamed from: b */
            public int f21306b;

            /* JADX INFO: renamed from: c */
            public /* synthetic */ Object f21307c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ InterfaceC4866h<T> f21308d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AbstractC18781i f21309e;

            /* JADX INFO: renamed from: T4.o0$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1$1$producer$1", m24904f = "SimpleChannelFlow.kt", m24905l = {55}, m24906m = "invokeSuspend")
            public static final class C26032a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a */
                public int f21310a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C4677c f21311b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ AbstractC18781i f21312c;

                /* JADX INFO: renamed from: T4.o0$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @InterfaceC18777e(m24903c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1$1$producer$1$1", m24904f = "SimpleChannelFlow.kt", m24905l = {60}, m24906m = "invokeSuspend")
                public static final class C26033a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: a */
                    public int f21313a;

                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ Object f21314b;

                    /* JADX INFO: renamed from: c */
                    public final /* synthetic */ C4677c f21315c;

                    /* JADX INFO: renamed from: d */
                    public final /* synthetic */ AbstractC18781i f21316d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C26033a(C4677c c4677c, InterfaceC21237p interfaceC21237p, Continuation continuation) {
                        super(2, continuation);
                        this.f21315c = c4677c;
                        this.f21316d = (AbstractC18781i) interfaceC21237p;
                    }

                    /* JADX WARN: Type inference failed for: r2v1, types: [gi.i, oi.p] */
                    @Override // gi.AbstractC18773a
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C26033a c26033a = new C26033a(this.f21315c, this.f21316d, continuation);
                        c26033a.f21314b = obj;
                        return c26033a;
                    }

                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                        return ((C26033a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
                    }

                    /* JADX WARN: Type inference failed for: r5v3, types: [gi.i, oi.p] */
                    @Override // gi.AbstractC18773a
                    public final Object invokeSuspend(Object obj) {
                        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                        int i10 = this.f21313a;
                        if (i10 == 0) {
                            C8541r.m11034b(obj);
                            C6340q0 c6340q0 = new C6340q0((InterfaceC4052G) this.f21314b, this.f21315c);
                            this.f21313a = 1;
                            if (this.f21316d.invoke(c6340q0, this) == enumC18475a) {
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

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C26032a(C4677c c4677c, InterfaceC21237p interfaceC21237p, Continuation continuation) {
                    super(2, continuation);
                    this.f21311b = c4677c;
                    this.f21312c = (AbstractC18781i) interfaceC21237p;
                }

                /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
                @Override // gi.AbstractC18773a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C26032a(this.f21311b, this.f21312c, continuation);
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                    return ((C26032a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
                }

                /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i10 = this.f21310a;
                    C4677c c4677c = this.f21311b;
                    try {
                        if (i10 == 0) {
                            C8541r.m11034b(obj);
                            C26033a c26033a = new C26033a(c4677c, this.f21312c, null);
                            this.f21310a = 1;
                            if (C4054H.m6146e(c26033a, this) == enumC18475a) {
                                return enumC18475a;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            C8541r.m11034b(obj);
                        }
                        c4677c.mo6941H(null);
                    } catch (Throwable th2) {
                        c4677c.m6952h(th2, false);
                    }
                    return Unit.f64582a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C26031a(InterfaceC4866h<? super T> interfaceC4866h, InterfaceC21237p<? super InterfaceC6338p0<T>, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super C26031a> continuation) {
                super(2, continuation);
                this.f21308d = interfaceC4866h;
                this.f21309e = (AbstractC18781i) interfaceC21237p;
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.p] */
            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C26031a c26031a = new C26031a(this.f21308d, this.f21309e, continuation);
                c26031a.f21307c = obj;
                return c26031a;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((C26031a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0072 -> B:7:0x0016). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to T4.o0$a$a for r8v3 'this'  kotlin.coroutines.Continuation
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // gi.AbstractC18773a
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    r8 = this;
                    fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
                    int r1 = r8.f21306b
                    r2 = 0
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L2b
                    if (r1 == r4) goto L21
                    if (r1 != r3) goto L19
                    Pj.j r1 = r8.f21305a
                    java.lang.Object r5 = r8.f21307c
                    Nj.r0 r5 = (p292Nj.InterfaceC4124r0) r5
                    ai.C8541r.m11034b(r9)
                L16:
                    r9 = r5
                    r5 = r1
                    goto L49
                L19:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L21:
                    Pj.j r1 = r8.f21305a
                    java.lang.Object r5 = r8.f21307c
                    Nj.r0 r5 = (p292Nj.InterfaceC4124r0) r5
                    ai.C8541r.m11034b(r9)
                    goto L5a
                L2b:
                    ai.C8541r.m11034b(r9)
                    java.lang.Object r9 = r8.f21307c
                    Nj.G r9 = (p292Nj.InterfaceC4052G) r9
                    r1 = 0
                    r5 = 6
                    Pj.c r1 = p334Pj.C4685k.m6971a(r1, r5, r2)
                    T4.o0$a$a$a r5 = new T4.o0$a$a$a
                    gi.i r6 = r8.f21309e
                    r5.<init>(r1, r6, r2)
                    r6 = 3
                    Nj.J0 r9 = p292Nj.C4101g.m6221c(r9, r2, r2, r5, r6)
                    Pj.c$a r5 = new Pj.c$a
                    r5.<init>()
                L49:
                    r8.f21307c = r9
                    r8.f21305a = r5
                    r8.f21306b = r4
                    java.lang.Object r1 = r5.mo6969a(r8)
                    if (r1 != r0) goto L56
                    goto L74
                L56:
                    r7 = r5
                    r5 = r9
                    r9 = r1
                    r1 = r7
                L5a:
                    java.lang.Boolean r9 = (java.lang.Boolean) r9
                    boolean r9 = r9.booleanValue()
                    if (r9 == 0) goto L75
                    java.lang.Object r9 = r1.next()
                    r8.f21307c = r5
                    r8.f21305a = r1
                    r8.f21306b = r3
                    Qj.h<T> r6 = r8.f21308d
                    java.lang.Object r9 = r6.emit(r9, r8)
                    if (r9 != r0) goto L16
                L74:
                    return r0
                L75:
                    r5.mo6132a(r2)
                    kotlin.Unit r8 = kotlin.Unit.f64582a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: p402T4.C6336o0.a.C26031a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC21237p<? super InterfaceC6338p0<T>, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f21304c = (AbstractC18781i) interfaceC21237p;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f21304c, continuation);
            aVar.f21303b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((a) create((InterfaceC4866h) obj, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Type inference failed for: r3v0, types: [gi.i, oi.p] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f21302a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C26031a c26031a = new C26031a((InterfaceC4866h) this.f21303b, this.f21304c, null);
                this.f21302a = 1;
                if (C4054H.m6146e(c26031a, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: a */
    public static final <T> InterfaceC4864g<T> m8641a(InterfaceC21237p<? super InterfaceC6338p0<T>, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p) {
        return C12947Q0.m16677g(new C4877m0(new a(interfaceC21237p, null)), -2);
    }
}
