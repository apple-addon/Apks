package p429Ua;

import ai.C8541r;
import bi.C10075n;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p170I.C2047D;
import p170I.C2065M;
import p170I.C2098c;
import p170I.C2104e;
import p170I.C2128m;
import p170I.C2134o;
import p170I.EnumC2114h0;
import p195J3.C2448C;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p377S.C5589f1;
import p377S.C5605l;
import p378S0.C5656f;
import p378S0.C5662l;
import p408Ta.C6390T;
import p408Ta.C6397a;
import p408Ta.C6398a0;
import p408Ta.C6421m;
import p408Ta.C6422m0;
import p408Ta.C6427q;
import p408Ta.C6429s;
import p408Ta.EnumC6401c;
import p408Ta.EnumC6405e;
import p438V0.AbstractC7014v;
import p438V0.C6966L;
import p438V0.C6981a0;
import p438V0.C7004m;
import p438V0.C7006n;
import p438V0.C7017y;
import p438V0.InterfaceC6967M;
import p438V0.InterfaceC6977X;
import p478X0.C7573j;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p478X0.InterfaceC7570g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ua.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6677B {

    /* JADX INFO: renamed from: Ua.B$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderGenerationBackground$1$1", m24904f = "MetalShaderBackground.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f22529a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f22530b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C2098c<Float, C2134o> f22531c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C2098c<Float, C2134o> f22532d;

        /* JADX INFO: renamed from: Ua.B$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderGenerationBackground$1$1$1", m24904f = "MetalShaderBackground.kt", m24905l = {C13449BR.extendGradientColor, 140, 141}, m24906m = "invokeSuspend")
        public static final class C26039a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f22533a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C2098c<Float, C2134o> f22534b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26039a(C2098c<Float, C2134o> c2098c, Continuation<? super C26039a> continuation) {
                super(2, continuation);
                this.f22534b = c2098c;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C26039a(this.f22534b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((C26039a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x0065, code lost:
            
                if (p170I.C2098c.m3480c(r10.f22534b, r5, r6, null, r10, 12) == r0) goto L20;
             */
            @Override // gi.AbstractC18773a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f22533a;
                C2098c<Float, C2134o> c2098c = this.f22534b;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.f22533a = 1;
                    if (c2098c.m3483f(this) != enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else if (i10 == 2) {
                    C8541r.m11034b(obj);
                    Float f10 = new Float(1.05f);
                    C2065M c2065mM3504a = C2128m.m3504a(C2128m.m3509f(3000, 0, null, 6), EnumC2114h0.Reverse, 4);
                    this.f22533a = 3;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
                Float f11 = new Float(1.0f);
                this.f22533a = 2;
                if (c2098c.m3482e(f11, this) != enumC18475a) {
                    Float f12 = new Float(1.05f);
                    C2065M c2065mM3504a2 = C2128m.m3504a(C2128m.m3509f(3000, 0, null, 6), EnumC2114h0.Reverse, 4);
                    this.f22533a = 3;
                }
                return enumC18475a;
            }
        }

        /* JADX INFO: renamed from: Ua.B$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderGenerationBackground$1$1$2", m24904f = "MetalShaderBackground.kt", m24905l = {C13449BR.fullName, C13449BR.genre, C13449BR.gradientColorOverride}, m24906m = "invokeSuspend")
        public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f22535a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C2098c<Float, C2134o> f22536b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C2098c<Float, C2134o> c2098c, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f22536b = c2098c;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f22536b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
            
                if (p170I.C2098c.m3480c(r10.f22536b, r5, r6, null, r10, 12) == r0) goto L20;
             */
            @Override // gi.AbstractC18773a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f22535a;
                C2098c<Float, C2134o> c2098c = this.f22536b;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.f22535a = 1;
                    if (c2098c.m3483f(this) != enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else if (i10 == 2) {
                    C8541r.m11034b(obj);
                    ArrayList arrayList = C6707d.f22714a;
                    Float f10 = new Float(6);
                    C2065M c2065mM3504a = C2128m.m3504a(C2128m.m3509f(3000, 0, null, 6), EnumC2114h0.Reverse, 4);
                    this.f22535a = 3;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
                Float f11 = new Float(0.0f);
                this.f22535a = 2;
                if (c2098c.m3482e(f11, this) != enumC18475a) {
                    ArrayList arrayList2 = C6707d.f22714a;
                    Float f12 = new Float(6);
                    C2065M c2065mM3504a2 = C2128m.m3504a(C2128m.m3509f(3000, 0, null, 6), EnumC2114h0.Reverse, 4);
                    this.f22535a = 3;
                }
                return enumC18475a;
            }
        }

        /* JADX INFO: renamed from: Ua.B$a$c */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderGenerationBackground$1$1$3", m24904f = "MetalShaderBackground.kt", m24905l = {C13449BR.heroBGColor}, m24906m = "invokeSuspend")
        public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f22537a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C2098c<Float, C2134o> f22538b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C2098c<Float, C2134o> c2098c, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f22538b = c2098c;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f22538b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f22537a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C2098c<Float, C2134o> c2098c = this.f22538b;
                    Float fM3481d = c2098c.m3481d();
                    this.f22537a = 1;
                    if (c2098c.m3482e(fM3481d, this) == enumC18475a) {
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

        /* JADX INFO: renamed from: Ua.B$a$d */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderGenerationBackground$1$1$4", m24904f = "MetalShaderBackground.kt", m24905l = {C13449BR.heroImageUrl}, m24906m = "invokeSuspend")
        public static final class d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f22539a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C2098c<Float, C2134o> f22540b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C2098c<Float, C2134o> c2098c, Continuation<? super d> continuation) {
                super(2, continuation);
                this.f22540b = c2098c;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new d(this.f22540b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f22539a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C2098c<Float, C2134o> c2098c = this.f22540b;
                    Float fM3481d = c2098c.m3481d();
                    this.f22539a = 1;
                    if (c2098c.m3482e(fM3481d, this) == enumC18475a) {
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
        public a(boolean z10, C2098c<Float, C2134o> c2098c, C2098c<Float, C2134o> c2098c2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f22530b = z10;
            this.f22531c = c2098c;
            this.f22532d = c2098c2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f22530b, this.f22531c, this.f22532d, continuation);
            aVar.f22529a = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f22529a;
            boolean z10 = this.f22530b;
            C2098c<Float, C2134o> c2098c = this.f22532d;
            C2098c<Float, C2134o> c2098c2 = this.f22531c;
            if (z10) {
                C4101g.m6221c(interfaceC4052G, null, null, new C26039a(c2098c2, null), 3);
                C4101g.m6221c(interfaceC4052G, null, null, new b(c2098c, null), 3);
            } else {
                C4101g.m6221c(interfaceC4052G, null, null, new c(c2098c2, null), 3);
                C4101g.m6221c(interfaceC4052G, null, null, new d(c2098c, null), 3);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Ua.B$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderIdleBackground$1$1", m24904f = "MetalShaderBackground.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f22541a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f22542b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C2098c<Float, C2134o> f22543c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C6427q f22544d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C2098c<Float, C2134o> f22545e;

        /* JADX INFO: renamed from: Ua.B$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderIdleBackground$1$1$1", m24904f = "MetalShaderBackground.kt", m24905l = {71, 72, 73}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f22546a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C2098c<Float, C2134o> f22547b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C6427q f22548c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2098c<Float, C2134o> c2098c, C6427q c6427q, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f22547b = c2098c;
                this.f22548c = c6427q;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f22547b, this.f22548c, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x0068, code lost:
            
                if (p170I.C2098c.m3480c(r13.f22547b, r8, r9, null, r13, 12) == r0) goto L20;
             */
            @Override // gi.AbstractC18773a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f22546a;
                C6427q c6427q = this.f22548c;
                C2098c<Float, C2134o> c2098c = this.f22547b;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.f22546a = 1;
                    if (c2098c.m3483f(this) != enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else if (i10 == 2) {
                    C8541r.m11034b(obj);
                    Float fValueOf = Float.valueOf(c6427q.f21635a.f78731b);
                    C2065M c2065mM3504a = C2128m.m3504a(C2128m.m3509f(5500, 0, C2047D.f6662d, 2), EnumC2114h0.Reverse, 4);
                    this.f22546a = 3;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
                Float fValueOf2 = Float.valueOf(c6427q.f21635a.f78730a);
                this.f22546a = 2;
                if (c2098c.m3482e(fValueOf2, this) != enumC18475a) {
                    Float fValueOf3 = Float.valueOf(c6427q.f21635a.f78731b);
                    C2065M c2065mM3504a2 = C2128m.m3504a(C2128m.m3509f(5500, 0, C2047D.f6662d, 2), EnumC2114h0.Reverse, 4);
                    this.f22546a = 3;
                }
                return enumC18475a;
            }
        }

        /* JADX INFO: renamed from: Ua.B$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderIdleBackground$1$1$2", m24904f = "MetalShaderBackground.kt", m24905l = {84, 85, 86}, m24906m = "invokeSuspend")
        public static final class C26040b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f22549a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C2098c<Float, C2134o> f22550b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26040b(C2098c<Float, C2134o> c2098c, Continuation<? super C26040b> continuation) {
                super(2, continuation);
                this.f22550b = c2098c;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C26040b(this.f22550b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((C26040b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
            
                if (p170I.C2098c.m3480c(r12.f22550b, r7, r8, null, r12, 12) == r0) goto L20;
             */
            @Override // gi.AbstractC18773a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f22549a;
                C2098c<Float, C2134o> c2098c = this.f22550b;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.f22549a = 1;
                    if (c2098c.m3483f(this) != enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else if (i10 == 2) {
                    C8541r.m11034b(obj);
                    Float f10 = new Float(6.2831855f);
                    C2065M c2065mM3504a = C2128m.m3504a(C2128m.m3509f(5500, 0, C2047D.f6662d, 2), EnumC2114h0.Restart, 4);
                    this.f22549a = 3;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
                Float f11 = new Float(0.0f);
                this.f22549a = 2;
                if (c2098c.m3482e(f11, this) != enumC18475a) {
                    Float f12 = new Float(6.2831855f);
                    C2065M c2065mM3504a2 = C2128m.m3504a(C2128m.m3509f(5500, 0, C2047D.f6662d, 2), EnumC2114h0.Restart, 4);
                    this.f22549a = 3;
                }
                return enumC18475a;
            }
        }

        /* JADX INFO: renamed from: Ua.B$b$c */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderIdleBackground$1$1$3", m24904f = "MetalShaderBackground.kt", m24905l = {96}, m24906m = "invokeSuspend")
        public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f22551a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C2098c<Float, C2134o> f22552b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C6427q f22553c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C2098c<Float, C2134o> c2098c, C6427q c6427q, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f22552b = c2098c;
                this.f22553c = c6427q;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f22552b, this.f22553c, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f22551a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    Float fValueOf = Float.valueOf(this.f22553c.f21635a.f78730a);
                    this.f22551a = 1;
                    if (this.f22552b.m3482e(fValueOf, this) == enumC18475a) {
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

        /* JADX INFO: renamed from: Ua.B$b$d */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderIdleBackground$1$1$4", m24904f = "MetalShaderBackground.kt", m24905l = {97}, m24906m = "invokeSuspend")
        public static final class d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f22554a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C2098c<Float, C2134o> f22555b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C2098c<Float, C2134o> c2098c, Continuation<? super d> continuation) {
                super(2, continuation);
                this.f22555b = c2098c;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new d(this.f22555b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f22554a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    Float f10 = new Float(0.0f);
                    this.f22554a = 1;
                    if (this.f22555b.m3482e(f10, this) == enumC18475a) {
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
        public b(boolean z10, C2098c<Float, C2134o> c2098c, C6427q c6427q, C2098c<Float, C2134o> c2098c2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f22542b = z10;
            this.f22543c = c2098c;
            this.f22544d = c6427q;
            this.f22545e = c2098c2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f22542b, this.f22543c, this.f22544d, this.f22545e, continuation);
            bVar.f22541a = obj;
            return bVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f22541a;
            boolean z10 = this.f22542b;
            C2098c<Float, C2134o> c2098c = this.f22545e;
            C6427q c6427q = this.f22544d;
            C2098c<Float, C2134o> c2098c2 = this.f22543c;
            if (z10) {
                C4101g.m6221c(interfaceC4052G, null, null, new a(c2098c2, c6427q, null), 3);
                C4101g.m6221c(interfaceC4052G, null, null, new C26040b(c2098c, null), 3);
            } else {
                C4101g.m6221c(interfaceC4052G, null, null, new c(c2098c2, c6427q, null), 3);
                C4101g.m6221c(interfaceC4052G, null, null, new d(c2098c, null), 3);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m9040a(final Pair pair, final C7006n c7006n, final C2098c scale, final C2098c rotation, float f10, InterfaceC25604n interfaceC25604n, final int i10) {
        final float f11;
        C19981l.m26525g(scale, "scale");
        C19981l.m26525g(rotation, "rotation");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1485463149);
        int i11 = i10 | (c25613qMo31819i.mo31809O(pair) ? 4 : 2) | (c25613qMo31819i.mo31809O(c7006n) ? 32 : 16) | (c25613qMo31819i.mo31797C(scale) ? 256 : 128) | (c25613qMo31819i.mo31797C(rotation) ? 2048 : 1024) | 24576;
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            f11 = f10;
        } else {
            final C6422m0 c6422m0 = (C6422m0) c25613qMo31819i.mo31835y(C6390T.f21501a);
            c25613qMo31819i.mo31810P(-942138145);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C6676A(pair);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            final C6676A c6676a = (C6676A) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            final float f12 = 1.0f;
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f);
            c25613qMo31819i.mo31810P(-942116816);
            boolean z10 = true;
            boolean z11 = ((i11 & 112) == 32) | ((i11 & 896) == 256 || c25613qMo31819i.mo31797C(scale));
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z11 || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21233l() { // from class: Ua.m
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                        C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                        graphicsLayer.mo9339B1(C6981a0.f23513a);
                        graphicsLayer.mo9342L(c7006n);
                        C2098c c2098c = scale;
                        graphicsLayer.mo9355r0(((Number) c2098c.m3481d()).floatValue() * 1.2f);
                        graphicsLayer.mo9351f1(((Number) c2098c.m3481d()).floatValue() * 1.2f);
                        graphicsLayer.mo9354r(f12);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM8193d, (InterfaceC21233l) objMo31795A2);
            c25613qMo31819i.mo31810P(-942101371);
            boolean zMo31809O = c25613qMo31819i.mo31809O(c6422m0);
            if ((i11 & 7168) != 2048 && !c25613qMo31819i.mo31797C(rotation)) {
                z10 = false;
            }
            boolean zMo31797C = zMo31809O | z10 | c25613qMo31819i.mo31797C(c6676a);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A3 == c26305a) {
                objMo31795A3 = new InterfaceC21233l() { // from class: Ua.n
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        C5656f drawWithCache = (C5656f) obj;
                        C19981l.m26525g(drawWithCache, "$this$drawWithCache");
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawWithCache.f19163a.mo8250c() & 4294967295L));
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (drawWithCache.f19163a.mo8250c() >> 32));
                        final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2 / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat / 2.0f)) & 4294967295L);
                        float f13 = (-0.07f) * fIntBitsToFloat2;
                        float f14 = (-0.3f) * fIntBitsToFloat;
                        final Pair pair2 = new Pair(Float.valueOf(f13), Float.valueOf(f14));
                        final Pair pair3 = new Pair(Float.valueOf(f13), Float.valueOf(f14));
                        final Pair pair4 = new Pair(Float.valueOf((-0.11f) * fIntBitsToFloat2), Float.valueOf((-0.42f) * fIntBitsToFloat));
                        float f15 = 0.01f * fIntBitsToFloat2;
                        final Pair pair5 = new Pair(Float.valueOf(f15), Float.valueOf((-0.46f) * fIntBitsToFloat));
                        final Pair pair6 = new Pair(Float.valueOf(f15), Float.valueOf((-0.45f) * fIntBitsToFloat));
                        final Pair pair7 = new Pair(Float.valueOf(0.018f * fIntBitsToFloat2), Float.valueOf((-0.41f) * fIntBitsToFloat));
                        float f16 = (-1.35f) * fIntBitsToFloat2;
                        final Pair pair8 = new Pair(Float.valueOf(f16), Float.valueOf(0.0f));
                        final Pair pair9 = new Pair(Float.valueOf(f16), Float.valueOf(0.0f));
                        final Pair pair10 = new Pair(Float.valueOf(0.4f * fIntBitsToFloat2), Float.valueOf((-0.56f) * fIntBitsToFloat));
                        final Pair pair11 = new Pair(Float.valueOf((-0.4f) * fIntBitsToFloat2), Float.valueOf((-0.7f) * fIntBitsToFloat));
                        final Pair pair12 = new Pair(Float.valueOf(fIntBitsToFloat2 * 0.95f), Float.valueOf((-1.0f) * fIntBitsToFloat));
                        final C6676A c6676a2 = c6676a;
                        final C2098c c2098c = rotation;
                        final C6422m0 c6422m1 = c6422m0;
                        return drawWithCache.m8254d(new InterfaceC21233l() { // from class: Ua.r
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj2) throws Throwable {
                                InterfaceC7566c onDrawWithContent = (InterfaceC7566c) obj2;
                                C19981l.m26525g(onDrawWithContent, "$this$onDrawWithContent");
                                C6422m0 c6422m2 = c6422m1;
                                long j10 = c6422m2.f21607g;
                                final Pair pair13 = pair2;
                                final C2098c c2098c2 = c2098c;
                                final long j11 = jFloatToRawIntBits;
                                C6398a0.m8655b(onDrawWithContent, j10, 0.0f, 0L, true, null, new InterfaceC21233l() { // from class: Ua.f
                                    @Override // p803oi.InterfaceC21233l
                                    public final Object invoke(Object obj3) {
                                        InterfaceC7570g colorBlob = (InterfaceC7570g) obj3;
                                        C19981l.m26525g(colorBlob, "$this$colorBlob");
                                        colorBlob.mo10030d(colorBlob.mo10034t(), ((Number) C6707d.f22714a.get(0)).floatValue() + ((Number) c2098c2.m3481d()).floatValue());
                                        colorBlob.mo10028b(0.7f, 0.26f, j11);
                                        Pair pair14 = pair13;
                                        colorBlob.mo10027a(((Number) pair14.getFirst()).floatValue(), ((Number) pair14.getSecond()).floatValue());
                                        return Unit.f64582a;
                                    }
                                }, null, 878);
                                long jM9469b = C7017y.m9469b(c6422m2.f21608h, 0.8f);
                                final Pair pair14 = pair3;
                                C6398a0.m8655b(onDrawWithContent, jM9469b, 0.0f, 0L, true, null, new InterfaceC21233l() { // from class: Ua.s
                                    @Override // p803oi.InterfaceC21233l
                                    public final Object invoke(Object obj3) {
                                        InterfaceC7570g colorBlob = (InterfaceC7570g) obj3;
                                        C19981l.m26525g(colorBlob, "$this$colorBlob");
                                        colorBlob.mo10030d(colorBlob.mo10034t(), ((Number) C6707d.f22714a.get(1)).floatValue() + ((Number) c2098c2.m3481d()).floatValue());
                                        colorBlob.mo10028b(0.35f, 0.15f, j11);
                                        Pair pair15 = pair14;
                                        colorBlob.mo10027a(((Number) pair15.getFirst()).floatValue(), ((Number) pair15.getSecond()).floatValue());
                                        return Unit.f64582a;
                                    }
                                }, null, 878);
                                long j12 = c6422m2.f21611k;
                                long jM9469b2 = C7017y.m9469b(j12, 0.8f);
                                C6676A c6676a3 = c6676a2;
                                C7573j c7573j = c6676a3.f22524a;
                                final Pair pair15 = pair4;
                                C6398a0.m8655b(onDrawWithContent, jM9469b2, 180.0f, 0L, false, c7573j, new InterfaceC21233l() { // from class: Ua.t
                                    @Override // p803oi.InterfaceC21233l
                                    public final Object invoke(Object obj3) {
                                        InterfaceC7570g colorBlob = (InterfaceC7570g) obj3;
                                        C19981l.m26525g(colorBlob, "$this$colorBlob");
                                        colorBlob.mo10030d(colorBlob.mo10034t(), ((Number) C6707d.f22714a.get(2)).floatValue() + ((Number) c2098c2.m3481d()).floatValue());
                                        colorBlob.mo10028b(3.0f, 3.0f, j11);
                                        Pair pair16 = pair15;
                                        colorBlob.mo10027a(((Number) pair16.getFirst()).floatValue(), ((Number) pair16.getSecond()).floatValue());
                                        return Unit.f64582a;
                                    }
                                }, null, 842);
                                long jM9469b3 = C7017y.m9469b(c6422m2.f21614n, 0.8f);
                                final Pair pair16 = pair5;
                                C6398a0.m8655b(onDrawWithContent, jM9469b3, 180.0f, 0L, false, c6676a3.f22525b, new InterfaceC21233l() { // from class: Ua.u
                                    @Override // p803oi.InterfaceC21233l
                                    public final Object invoke(Object obj3) {
                                        InterfaceC7570g colorBlob = (InterfaceC7570g) obj3;
                                        C19981l.m26525g(colorBlob, "$this$colorBlob");
                                        colorBlob.mo10030d(colorBlob.mo10034t(), ((Number) C6707d.f22714a.get(3)).floatValue() + ((Number) c2098c2.m3481d()).floatValue());
                                        colorBlob.mo10028b(3.0f, 3.0f, j11);
                                        Pair pair17 = pair16;
                                        colorBlob.mo10027a(((Number) pair17.getFirst()).floatValue(), ((Number) pair17.getSecond()).floatValue());
                                        return Unit.f64582a;
                                    }
                                }, null, 842);
                                long jM9469b4 = C7017y.m9469b(j12, 0.8f);
                                final Pair pair17 = pair6;
                                C6398a0.m8655b(onDrawWithContent, jM9469b4, 180.0f, 0L, false, c6676a3.f22526c, new InterfaceC21233l() { // from class: Ua.v
                                    @Override // p803oi.InterfaceC21233l
                                    public final Object invoke(Object obj3) {
                                        InterfaceC7570g colorBlob = (InterfaceC7570g) obj3;
                                        C19981l.m26525g(colorBlob, "$this$colorBlob");
                                        colorBlob.mo10030d(colorBlob.mo10034t(), ((Number) C6707d.f22714a.get(4)).floatValue() + ((Number) c2098c2.m3481d()).floatValue());
                                        colorBlob.mo10028b(3.0f, 3.0f, j11);
                                        Pair pair18 = pair17;
                                        colorBlob.mo10027a(((Number) pair18.getFirst()).floatValue(), ((Number) pair18.getSecond()).floatValue());
                                        return Unit.f64582a;
                                    }
                                }, null, 842);
                                long jM9469b5 = C7017y.m9469b(c6422m2.f21606f, 0.8f);
                                final Pair pair18 = pair7;
                                C6398a0.m8655b(onDrawWithContent, jM9469b5, 180.0f, 0L, false, c6676a3.f22527d, new InterfaceC21233l() { // from class: Ua.w
                                    @Override // p803oi.InterfaceC21233l
                                    public final Object invoke(Object obj3) {
                                        InterfaceC7570g colorBlob = (InterfaceC7570g) obj3;
                                        C19981l.m26525g(colorBlob, "$this$colorBlob");
                                        colorBlob.mo10030d(colorBlob.mo10034t(), ((Number) C6707d.f22714a.get(5)).floatValue() + ((Number) c2098c2.m3481d()).floatValue());
                                        colorBlob.mo10028b(3.0f, 3.0f, j11);
                                        Pair pair19 = pair18;
                                        colorBlob.mo10027a(((Number) pair19.getFirst()).floatValue(), ((Number) pair19.getSecond()).floatValue());
                                        colorBlob.mo10030d(colorBlob.mo10034t(), 3.0f);
                                        return Unit.f64582a;
                                    }
                                }, null, 842);
                                final Pair pair19 = pair8;
                                InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: Ua.x
                                    @Override // p803oi.InterfaceC21233l
                                    public final Object invoke(Object obj3) {
                                        InterfaceC7570g colorBlob = (InterfaceC7570g) obj3;
                                        C19981l.m26525g(colorBlob, "$this$colorBlob");
                                        colorBlob.mo10030d(colorBlob.mo10034t(), ((Number) C6707d.f22714a.get(6)).floatValue() + ((Number) c2098c2.m3481d()).floatValue());
                                        colorBlob.mo10028b(0.25f, 0.13f, j11);
                                        Pair pair20 = pair19;
                                        colorBlob.mo10027a(((Number) pair20.getFirst()).floatValue(), ((Number) pair20.getSecond()).floatValue());
                                        return Unit.f64582a;
                                    }
                                };
                                C6398a0.m8655b(onDrawWithContent, c6422m2.f21601a, 180.0f, 0L, false, c6676a3.f22528e, interfaceC21233l, null, 842);
                                final Pair pair20 = pair9;
                                C6398a0.m8655b(onDrawWithContent, c6422m2.f21612l, 0.0f, 0L, true, null, new InterfaceC21233l() { // from class: Ua.y
                                    @Override // p803oi.InterfaceC21233l
                                    public final Object invoke(Object obj3) {
                                        InterfaceC7570g colorBlob = (InterfaceC7570g) obj3;
                                        C19981l.m26525g(colorBlob, "$this$colorBlob");
                                        colorBlob.mo10030d(colorBlob.mo10034t(), ((Number) C6707d.f22714a.get(7)).floatValue() + ((Number) c2098c2.m3481d()).floatValue());
                                        colorBlob.mo10028b(0.25f, 0.13f, j11);
                                        Pair pair21 = pair20;
                                        colorBlob.mo10027a(((Number) pair21.getFirst()).floatValue(), ((Number) pair21.getSecond()).floatValue());
                                        return Unit.f64582a;
                                    }
                                }, null, 878);
                                final Pair pair21 = pair10;
                                C6398a0.m8655b(onDrawWithContent, c6422m2.f21602b, 0.0f, 0L, true, null, new InterfaceC21233l() { // from class: Ua.z
                                    @Override // p803oi.InterfaceC21233l
                                    public final Object invoke(Object obj3) {
                                        InterfaceC7570g colorBlob = (InterfaceC7570g) obj3;
                                        C19981l.m26525g(colorBlob, "$this$colorBlob");
                                        colorBlob.mo10030d(colorBlob.mo10034t(), ((Number) C6707d.f22714a.get(8)).floatValue() + ((Number) c2098c2.m3481d()).floatValue());
                                        colorBlob.mo10028b(0.9f, 0.6f, j11);
                                        Pair pair22 = pair21;
                                        colorBlob.mo10027a(((Number) pair22.getFirst()).floatValue(), ((Number) pair22.getSecond()).floatValue());
                                        return Unit.f64582a;
                                    }
                                }, null, 878);
                                final Pair pair22 = pair11;
                                C6398a0.m8655b(onDrawWithContent, c6422m2.f21601a, 0.0f, 0L, true, null, new InterfaceC21233l() { // from class: Ua.g
                                    @Override // p803oi.InterfaceC21233l
                                    public final Object invoke(Object obj3) {
                                        InterfaceC7570g colorBlob = (InterfaceC7570g) obj3;
                                        C19981l.m26525g(colorBlob, "$this$colorBlob");
                                        colorBlob.mo10030d(colorBlob.mo10034t(), ((Number) C6707d.f22714a.get(9)).floatValue() + ((Number) c2098c2.m3481d()).floatValue());
                                        colorBlob.mo10028b(0.8f, 0.6f, j11);
                                        Pair pair23 = pair22;
                                        colorBlob.mo10027a(((Number) pair23.getFirst()).floatValue(), ((Number) pair23.getSecond()).floatValue());
                                        return Unit.f64582a;
                                    }
                                }, null, 878);
                                final Pair pair23 = pair12;
                                C6398a0.m8655b(onDrawWithContent, c6422m2.f21612l, 0.0f, 0L, true, null, new InterfaceC21233l() { // from class: Ua.q
                                    @Override // p803oi.InterfaceC21233l
                                    public final Object invoke(Object obj3) {
                                        InterfaceC7570g colorBlob = (InterfaceC7570g) obj3;
                                        C19981l.m26525g(colorBlob, "$this$colorBlob");
                                        colorBlob.mo10030d(colorBlob.mo10034t(), ((Number) C6707d.f22714a.get(10)).floatValue() + ((Number) c2098c2.m3481d()).floatValue());
                                        colorBlob.mo10028b(0.6f, 0.3f, j11);
                                        Pair pair24 = pair23;
                                        colorBlob.mo10027a(((Number) pair24.getFirst()).floatValue(), ((Number) pair24.getSecond()).floatValue());
                                        return Unit.f64582a;
                                    }
                                }, null, 878);
                                return Unit.f64582a;
                            }
                        });
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            C5605l.m8222a(C5662l.m8257b(interfaceC4280iM9336a, (InterfaceC21233l) objMo31795A3), c25613qMo31819i, 0);
            f11 = 1.0f;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(c7006n, scale, rotation, f11, i10) { // from class: Ua.o

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C7006n f22755b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C2098c f22756c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C2098c f22757d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ float f22758e;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(4609);
                    Pair pair2 = this.f22754a;
                    C7006n c7006n2 = this.f22755b;
                    C2098c c2098c = this.f22757d;
                    float f13 = this.f22758e;
                    C6677B.m9040a(pair2, c7006n2, this.f22756c, c2098c, f13, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0388 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:104:0x038f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0366  */
    /* JADX WARN: Code duplicated, block: B:96:0x036f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0372  */
    /* JADX WARN: Failed to calculate best type for var: r1v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v3 ??, new type: z0.q
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v3 z0.q, new type: z0.q
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX INFO: renamed from: b */
    public static final void m9041b(final Pair pair, C7006n c7006n, final C2098c phaseShift, final C2098c amplitude, final float f10, int i10, final int i11, final float f11, float f12, final int i12, InterfaceC25604n interfaceC25604n, final int i13) {
        final float f13;
        C2098c c2098c;
        boolean z10;
        C2098c c2098c2;
        boolean z11;
        boolean zMo31809O;
        Object obj;
        final int i14;
        final float f14;
        final C7006n c7006n2 = c7006n;
        C19981l.m26525g(phaseShift, "phaseShift");
        C19981l.m26525g(amplitude, "amplitude");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-615166618);
        int i15 = i13 | (c25613qMo31819i.mo31809O(c7006n2) ? 32 : 16) | (c25613qMo31819i.mo31797C(phaseShift) ? 256 : 128) | (c25613qMo31819i.mo31797C(amplitude) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31814d(f10) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | 196608 | (c25613qMo31819i.mo31815e(i11) ? 1048576 : 524288) | (c25613qMo31819i.mo31814d(f11) ? 8388608 : 4194304) | 100663296 | (c25613qMo31819i.mo31815e(i12) ? 536870912 : 268435456);
        if ((306783377 & i15) == 306783376 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            i14 = i10;
            f14 = f12;
        } else {
            C6422m0 c6422m0 = (C6422m0) c25613qMo31819i.mo31835y(C6390T.f21501a);
            c25613qMo31819i.mo31810P(-854522723);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            Object obj2 = InterfaceC25604n.a.f87992a;
            if (objMo31795A == obj2) {
                objMo31795A = C7004m.m9449a();
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            final InterfaceC6977X interfaceC6977X = (InterfaceC6977X) objMo31795A;
            Object objM3855d = C2448C.m3855d(-854521205, c25613qMo31819i, false);
            if (objM3855d == obj2) {
                Pair pair2 = new Pair(Float.valueOf(0.0f), new C7017y(C7017y.f23605b));
                Pair pair3 = new Pair(Float.valueOf(0.45f), new C7017y(C7017y.m9469b(c6422m0.f21610j, 0.1f)));
                Pair pair4 = new Pair(Float.valueOf(0.725f), new C7017y(C7017y.m9469b(c6422m0.f21605e, 0.1f)));
                Float fValueOf = Float.valueOf(0.9f);
                long j10 = c6422m0.f21602b;
                objM3855d = AbstractC7014v.a.m9465h(new Pair[]{pair2, pair3, pair4, new Pair(fValueOf, new C7017y(C7017y.m9469b(j10, 0.1f))), new Pair(Float.valueOf(1.0f), new C7017y(C7017y.m9469b(j10, 0.3f)))}, 0.0f, 0.0f, 14);
                c25613qMo31819i.mo31830t(objM3855d);
            }
            final AbstractC7014v abstractC7014v = (AbstractC7014v) objM3855d;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-854511711);
            int i16 = 29360128 & i15;
            boolean zMo31809O2 = ((1879048192 & i15) == 536870912) | c25613qMo31819i.mo31809O(c6422m0) | (i16 == 8388608);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O2 || objMo31795A2 == obj2) {
                float f15 = i12 * 0.25f;
                float f16 = 0.5f * f15;
                float f17 = f15 * 0.2f;
                objMo31795A2 = AbstractC7014v.a.m9465h(new Pair[]{new Pair(Float.valueOf(f11 - f15), new C7017y(C7017y.f23605b)), new Pair(Float.valueOf(f11 - f16), new C7017y(c6422m0.f21601a)), new Pair(Float.valueOf(f11 - f17), new C7017y(C7017y.m9469b(c6422m0.f21610j, 0.4f))), new Pair(Float.valueOf(f11), new C7017y(C7017y.m9469b(c6422m0.f21615o, 0.3f))), new Pair(Float.valueOf(f11 + f17), new C7017y(C7017y.m9469b(c6422m0.f21612l, 0.45f))), new Pair(Float.valueOf(f11 + f16), new C7017y(C7017y.m9469b(c6422m0.f21604d, 0.3f))), new Pair(Float.valueOf(f11 + f15), new C7017y(C7017y.f23611h))}, 0.0f, 0.0f, 14);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            final AbstractC7014v abstractC7014v2 = (AbstractC7014v) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-854490182);
            boolean zMo31809O3 = c25613qMo31819i.mo31809O(c6422m0);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31809O3 || objMo31795A3 == obj2) {
                objMo31795A3 = AbstractC7014v.a.m9459b(new Pair[]{new Pair(Float.valueOf(0.1f), new C7017y(C7017y.m9469b(c6422m0.f21606f, 0.2f))), new Pair(Float.valueOf(0.33f), new C7017y(C7017y.m9469b(c6422m0.f21612l, 0.35f))), new Pair(Float.valueOf(0.625f), new C7017y(C7017y.m9469b(c6422m0.f21608h, 0.55f))), new Pair(Float.valueOf(0.85f), new C7017y(C7017y.m9469b(c6422m0.f21610j, 0.35f))), new Pair(Float.valueOf(1.0f), new C7017y(C7017y.m9469b(c6422m0.f21604d, 0.45f)))});
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            final AbstractC7014v abstractC7014v3 = (AbstractC7014v) objMo31795A3;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f);
            c25613qMo31819i.mo31810P(-854478186);
            boolean z12 = (i15 & 112) == 32;
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (z12 || objMo31795A4 == obj2) {
                c7006n2 = c7006n;
                f13 = 0.9f;
                objMo31795A4 = new InterfaceC21233l() { // from class: Ua.j
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj3) {
                        InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj3;
                        C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                        graphicsLayer.mo9342L(c7006n2);
                        graphicsLayer.mo9355r0(1.2f);
                        graphicsLayer.mo9354r(f13);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A4);
            } else {
                c7006n2 = c7006n;
                f13 = 0.9f;
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM8193d, (InterfaceC21233l) objMo31795A4);
            c25613qMo31819i.mo31810P(-854472123);
            boolean zMo31797C = ((57344 & i15) == 16384) | (i16 == 8388608) | c25613qMo31819i.mo31797C(interfaceC6977X) | ((3670016 & i15) == 1048576);
            if ((i15 & 7168) != 2048) {
                c2098c = amplitude;
                if (!c25613qMo31819i.mo31797C(c2098c)) {
                    z10 = false;
                }
                boolean z13 = zMo31797C | z10;
                if ((i15 & 896) != 256) {
                    c2098c2 = phaseShift;
                    if (c25613qMo31819i.mo31797C(c2098c2)) {
                        z11 = false;
                    }
                    zMo31809O = z13 | z11 | c25613qMo31819i.mo31809O(abstractC7014v2) | c25613qMo31819i.mo31809O(abstractC7014v3);
                    Object objMo31795A5 = c25613qMo31819i.mo31795A();
                    if (!zMo31809O || objMo31795A5 == obj2) {
                        final C2098c c2098c3 = c2098c2;
                        final C2098c c2098c4 = c2098c;
                        obj = new InterfaceC21233l() { // from class: Ua.k
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj3) {
                                C5656f drawWithCache = (C5656f) obj3;
                                C19981l.m26525g(drawWithCache, "$this$drawWithCache");
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (drawWithCache.f19163a.mo8250c() & 4294967295L));
                                final C7573j c7573j = new C7573j(0, 0, fIntBitsToFloat * f10, 0.0f, 30);
                                final float f18 = fIntBitsToFloat * f11;
                                final AbstractC7014v abstractC7014v4 = abstractC7014v2;
                                final AbstractC7014v abstractC7014v5 = abstractC7014v3;
                                final InterfaceC6977X interfaceC6977X2 = interfaceC6977X;
                                final int i17 = i11;
                                final C2098c c2098c5 = c2098c4;
                                final C2098c c2098c6 = c2098c3;
                                final AbstractC7014v abstractC7014v6 = abstractC7014v;
                                return drawWithCache.m8254d(new InterfaceC21233l() { // from class: Ua.p
                                    @Override // p803oi.InterfaceC21233l
                                    public final Object invoke(Object obj4) {
                                        InterfaceC7566c onDrawWithContent = (InterfaceC7566c) obj4;
                                        C19981l.m26525g(onDrawWithContent, "$this$onDrawWithContent");
                                        long jMo10050c = onDrawWithContent.mo10050c();
                                        float fFloatValue = ((Number) c2098c5.m3481d()).floatValue();
                                        float fFloatValue2 = ((Number) c2098c6.m3481d()).floatValue();
                                        InterfaceC6977X path = interfaceC6977X2;
                                        C19981l.m26525g(path, "path");
                                        float f19 = i17 * 3.1415927f;
                                        int i18 = (int) (jMo10050c >> 32);
                                        float fIntBitsToFloat2 = Float.intBitsToFloat(i18) / 30;
                                        path.reset();
                                        float fSin = ((float) Math.sin(fFloatValue2)) * fFloatValue;
                                        float f20 = f18;
                                        int i19 = (int) (jMo10050c & 4294967295L);
                                        path.mo9392J(0.0f, Math.max(0.0f, Math.min(fSin + f20, Float.intBitsToFloat(i19))));
                                        int i20 = 1;
                                        while (true) {
                                            float f21 = i20 * fIntBitsToFloat2;
                                            path.mo9395M(f21, Math.max(0.0f, Math.min((((float) Math.sin(((f21 / Float.intBitsToFloat(i18)) * f19) + fFloatValue2)) * fFloatValue) + f20, Float.intBitsToFloat(i19))));
                                            if (i20 == 30) {
                                                InterfaceC7568e.m10037J1(onDrawWithContent, abstractC7014v6, 0L, 0L, 0.0f, null, null, 0, 126);
                                                InterfaceC7568e.m10037J1(onDrawWithContent, abstractC7014v4, 0L, 0L, 0.8f, null, null, 3, 54);
                                                InterfaceC7568e.m10036A(onDrawWithContent, path, abstractC7014v5, 0.8f, c7573j, null, 14, 16);
                                                return Unit.f64582a;
                                            }
                                            i20++;
                                        }
                                    }
                                });
                            }
                        };
                        c25613qMo31819i.mo31830t(obj);
                    } else {
                        obj = objMo31795A5;
                    }
                    c25613qMo31819i.m31917Y(r8);
                    C5605l.m8222a(C5662l.m8257b(interfaceC4280iM9336a, (InterfaceC21233l) obj), c25613qMo31819i, 0);
                    i14 = 30;
                    f14 = f13;
                } else {
                    c2098c2 = phaseShift;
                }
                z11 = true;
                zMo31809O = z13 | z11 | c25613qMo31819i.mo31809O(abstractC7014v2) | c25613qMo31819i.mo31809O(abstractC7014v3);
                Object objMo31795A6 = c25613qMo31819i.mo31795A();
                if (zMo31809O) {
                    final C2098c c2098c5 = c2098c2;
                    final C2098c c2098c6 = c2098c;
                    obj = new InterfaceC21233l() { // from class: Ua.k
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj3) {
                            C5656f drawWithCache = (C5656f) obj3;
                            C19981l.m26525g(drawWithCache, "$this$drawWithCache");
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (drawWithCache.f19163a.mo8250c() & 4294967295L));
                            final C7573j c7573j = new C7573j(0, 0, fIntBitsToFloat * f10, 0.0f, 30);
                            final float f18 = fIntBitsToFloat * f11;
                            final AbstractC7014v abstractC7014v4 = abstractC7014v2;
                            final AbstractC7014v abstractC7014v5 = abstractC7014v3;
                            final InterfaceC6977X interfaceC6977X2 = interfaceC6977X;
                            final int i17 = i11;
                            final C2098c c2098c7 = c2098c6;
                            final C2098c c2098c8 = c2098c5;
                            final AbstractC7014v abstractC7014v6 = abstractC7014v;
                            return drawWithCache.m8254d(new InterfaceC21233l() { // from class: Ua.p
                                @Override // p803oi.InterfaceC21233l
                                public final Object invoke(Object obj4) {
                                    InterfaceC7566c onDrawWithContent = (InterfaceC7566c) obj4;
                                    C19981l.m26525g(onDrawWithContent, "$this$onDrawWithContent");
                                    long jMo10050c = onDrawWithContent.mo10050c();
                                    float fFloatValue = ((Number) c2098c7.m3481d()).floatValue();
                                    float fFloatValue2 = ((Number) c2098c8.m3481d()).floatValue();
                                    InterfaceC6977X path = interfaceC6977X2;
                                    C19981l.m26525g(path, "path");
                                    float f19 = i17 * 3.1415927f;
                                    int i18 = (int) (jMo10050c >> 32);
                                    float fIntBitsToFloat2 = Float.intBitsToFloat(i18) / 30;
                                    path.reset();
                                    float fSin = ((float) Math.sin(fFloatValue2)) * fFloatValue;
                                    float f20 = f18;
                                    int i19 = (int) (jMo10050c & 4294967295L);
                                    path.mo9392J(0.0f, Math.max(0.0f, Math.min(fSin + f20, Float.intBitsToFloat(i19))));
                                    int i20 = 1;
                                    while (true) {
                                        float f21 = i20 * fIntBitsToFloat2;
                                        path.mo9395M(f21, Math.max(0.0f, Math.min((((float) Math.sin(((f21 / Float.intBitsToFloat(i18)) * f19) + fFloatValue2)) * fFloatValue) + f20, Float.intBitsToFloat(i19))));
                                        if (i20 == 30) {
                                            InterfaceC7568e.m10037J1(onDrawWithContent, abstractC7014v6, 0L, 0L, 0.0f, null, null, 0, 126);
                                            InterfaceC7568e.m10037J1(onDrawWithContent, abstractC7014v4, 0L, 0L, 0.8f, null, null, 3, 54);
                                            InterfaceC7568e.m10036A(onDrawWithContent, path, abstractC7014v5, 0.8f, c7573j, null, 14, 16);
                                            return Unit.f64582a;
                                        }
                                        i20++;
                                    }
                                }
                            });
                        }
                    };
                    c25613qMo31819i.mo31830t(obj);
                } else {
                    final C2098c c2098c7 = c2098c2;
                    final C2098c c2098c8 = c2098c;
                    obj = new InterfaceC21233l() { // from class: Ua.k
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj3) {
                            C5656f drawWithCache = (C5656f) obj3;
                            C19981l.m26525g(drawWithCache, "$this$drawWithCache");
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (drawWithCache.f19163a.mo8250c() & 4294967295L));
                            final C7573j c7573j = new C7573j(0, 0, fIntBitsToFloat * f10, 0.0f, 30);
                            final float f18 = fIntBitsToFloat * f11;
                            final AbstractC7014v abstractC7014v4 = abstractC7014v2;
                            final AbstractC7014v abstractC7014v5 = abstractC7014v3;
                            final InterfaceC6977X interfaceC6977X2 = interfaceC6977X;
                            final int i17 = i11;
                            final C2098c c2098c9 = c2098c8;
                            final C2098c c2098c10 = c2098c7;
                            final AbstractC7014v abstractC7014v6 = abstractC7014v;
                            return drawWithCache.m8254d(new InterfaceC21233l() { // from class: Ua.p
                                @Override // p803oi.InterfaceC21233l
                                public final Object invoke(Object obj4) {
                                    InterfaceC7566c onDrawWithContent = (InterfaceC7566c) obj4;
                                    C19981l.m26525g(onDrawWithContent, "$this$onDrawWithContent");
                                    long jMo10050c = onDrawWithContent.mo10050c();
                                    float fFloatValue = ((Number) c2098c9.m3481d()).floatValue();
                                    float fFloatValue2 = ((Number) c2098c10.m3481d()).floatValue();
                                    InterfaceC6977X path = interfaceC6977X2;
                                    C19981l.m26525g(path, "path");
                                    float f19 = i17 * 3.1415927f;
                                    int i18 = (int) (jMo10050c >> 32);
                                    float fIntBitsToFloat2 = Float.intBitsToFloat(i18) / 30;
                                    path.reset();
                                    float fSin = ((float) Math.sin(fFloatValue2)) * fFloatValue;
                                    float f20 = f18;
                                    int i19 = (int) (jMo10050c & 4294967295L);
                                    path.mo9392J(0.0f, Math.max(0.0f, Math.min(fSin + f20, Float.intBitsToFloat(i19))));
                                    int i20 = 1;
                                    while (true) {
                                        float f21 = i20 * fIntBitsToFloat2;
                                        path.mo9395M(f21, Math.max(0.0f, Math.min((((float) Math.sin(((f21 / Float.intBitsToFloat(i18)) * f19) + fFloatValue2)) * fFloatValue) + f20, Float.intBitsToFloat(i19))));
                                        if (i20 == 30) {
                                            InterfaceC7568e.m10037J1(onDrawWithContent, abstractC7014v6, 0L, 0L, 0.0f, null, null, 0, 126);
                                            InterfaceC7568e.m10037J1(onDrawWithContent, abstractC7014v4, 0L, 0L, 0.8f, null, null, 3, 54);
                                            InterfaceC7568e.m10036A(onDrawWithContent, path, abstractC7014v5, 0.8f, c7573j, null, 14, 16);
                                            return Unit.f64582a;
                                        }
                                        i20++;
                                    }
                                }
                            });
                        }
                    };
                    c25613qMo31819i.mo31830t(obj);
                }
                c25613qMo31819i.m31917Y(r8);
                C5605l.m8222a(C5662l.m8257b(interfaceC4280iM9336a, (InterfaceC21233l) obj), c25613qMo31819i, 0);
                i14 = 30;
                f14 = f13;
            } else {
                c2098c = amplitude;
            }
            z10 = true;
            boolean z14 = zMo31797C | z10;
            if ((i15 & 896) != 256) {
                c2098c2 = phaseShift;
                if (c25613qMo31819i.mo31797C(c2098c2)) {
                    z11 = false;
                }
                zMo31809O = z14 | z11 | c25613qMo31819i.mo31809O(abstractC7014v2) | c25613qMo31819i.mo31809O(abstractC7014v3);
                Object objMo31795A7 = c25613qMo31819i.mo31795A();
                if (zMo31809O) {
                    final C2098c c2098c9 = c2098c2;
                    final C2098c c2098c10 = c2098c;
                    obj = new InterfaceC21233l() { // from class: Ua.k
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj3) {
                            C5656f drawWithCache = (C5656f) obj3;
                            C19981l.m26525g(drawWithCache, "$this$drawWithCache");
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (drawWithCache.f19163a.mo8250c() & 4294967295L));
                            final C7573j c7573j = new C7573j(0, 0, fIntBitsToFloat * f10, 0.0f, 30);
                            final float f18 = fIntBitsToFloat * f11;
                            final AbstractC7014v abstractC7014v4 = abstractC7014v2;
                            final AbstractC7014v abstractC7014v5 = abstractC7014v3;
                            final InterfaceC6977X interfaceC6977X2 = interfaceC6977X;
                            final int i17 = i11;
                            final C2098c c2098c11 = c2098c10;
                            final C2098c c2098c12 = c2098c9;
                            final AbstractC7014v abstractC7014v6 = abstractC7014v;
                            return drawWithCache.m8254d(new InterfaceC21233l() { // from class: Ua.p
                                @Override // p803oi.InterfaceC21233l
                                public final Object invoke(Object obj4) {
                                    InterfaceC7566c onDrawWithContent = (InterfaceC7566c) obj4;
                                    C19981l.m26525g(onDrawWithContent, "$this$onDrawWithContent");
                                    long jMo10050c = onDrawWithContent.mo10050c();
                                    float fFloatValue = ((Number) c2098c11.m3481d()).floatValue();
                                    float fFloatValue2 = ((Number) c2098c12.m3481d()).floatValue();
                                    InterfaceC6977X path = interfaceC6977X2;
                                    C19981l.m26525g(path, "path");
                                    float f19 = i17 * 3.1415927f;
                                    int i18 = (int) (jMo10050c >> 32);
                                    float fIntBitsToFloat2 = Float.intBitsToFloat(i18) / 30;
                                    path.reset();
                                    float fSin = ((float) Math.sin(fFloatValue2)) * fFloatValue;
                                    float f20 = f18;
                                    int i19 = (int) (jMo10050c & 4294967295L);
                                    path.mo9392J(0.0f, Math.max(0.0f, Math.min(fSin + f20, Float.intBitsToFloat(i19))));
                                    int i20 = 1;
                                    while (true) {
                                        float f21 = i20 * fIntBitsToFloat2;
                                        path.mo9395M(f21, Math.max(0.0f, Math.min((((float) Math.sin(((f21 / Float.intBitsToFloat(i18)) * f19) + fFloatValue2)) * fFloatValue) + f20, Float.intBitsToFloat(i19))));
                                        if (i20 == 30) {
                                            InterfaceC7568e.m10037J1(onDrawWithContent, abstractC7014v6, 0L, 0L, 0.0f, null, null, 0, 126);
                                            InterfaceC7568e.m10037J1(onDrawWithContent, abstractC7014v4, 0L, 0L, 0.8f, null, null, 3, 54);
                                            InterfaceC7568e.m10036A(onDrawWithContent, path, abstractC7014v5, 0.8f, c7573j, null, 14, 16);
                                            return Unit.f64582a;
                                        }
                                        i20++;
                                    }
                                }
                            });
                        }
                    };
                    c25613qMo31819i.mo31830t(obj);
                } else {
                    final C2098c c2098c11 = c2098c2;
                    final C2098c c2098c12 = c2098c;
                    obj = new InterfaceC21233l() { // from class: Ua.k
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj3) {
                            C5656f drawWithCache = (C5656f) obj3;
                            C19981l.m26525g(drawWithCache, "$this$drawWithCache");
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (drawWithCache.f19163a.mo8250c() & 4294967295L));
                            final C7573j c7573j = new C7573j(0, 0, fIntBitsToFloat * f10, 0.0f, 30);
                            final float f18 = fIntBitsToFloat * f11;
                            final AbstractC7014v abstractC7014v4 = abstractC7014v2;
                            final AbstractC7014v abstractC7014v5 = abstractC7014v3;
                            final InterfaceC6977X interfaceC6977X2 = interfaceC6977X;
                            final int i17 = i11;
                            final C2098c c2098c13 = c2098c12;
                            final C2098c c2098c14 = c2098c11;
                            final AbstractC7014v abstractC7014v6 = abstractC7014v;
                            return drawWithCache.m8254d(new InterfaceC21233l() { // from class: Ua.p
                                @Override // p803oi.InterfaceC21233l
                                public final Object invoke(Object obj4) {
                                    InterfaceC7566c onDrawWithContent = (InterfaceC7566c) obj4;
                                    C19981l.m26525g(onDrawWithContent, "$this$onDrawWithContent");
                                    long jMo10050c = onDrawWithContent.mo10050c();
                                    float fFloatValue = ((Number) c2098c13.m3481d()).floatValue();
                                    float fFloatValue2 = ((Number) c2098c14.m3481d()).floatValue();
                                    InterfaceC6977X path = interfaceC6977X2;
                                    C19981l.m26525g(path, "path");
                                    float f19 = i17 * 3.1415927f;
                                    int i18 = (int) (jMo10050c >> 32);
                                    float fIntBitsToFloat2 = Float.intBitsToFloat(i18) / 30;
                                    path.reset();
                                    float fSin = ((float) Math.sin(fFloatValue2)) * fFloatValue;
                                    float f20 = f18;
                                    int i19 = (int) (jMo10050c & 4294967295L);
                                    path.mo9392J(0.0f, Math.max(0.0f, Math.min(fSin + f20, Float.intBitsToFloat(i19))));
                                    int i20 = 1;
                                    while (true) {
                                        float f21 = i20 * fIntBitsToFloat2;
                                        path.mo9395M(f21, Math.max(0.0f, Math.min((((float) Math.sin(((f21 / Float.intBitsToFloat(i18)) * f19) + fFloatValue2)) * fFloatValue) + f20, Float.intBitsToFloat(i19))));
                                        if (i20 == 30) {
                                            InterfaceC7568e.m10037J1(onDrawWithContent, abstractC7014v6, 0L, 0L, 0.0f, null, null, 0, 126);
                                            InterfaceC7568e.m10037J1(onDrawWithContent, abstractC7014v4, 0L, 0L, 0.8f, null, null, 3, 54);
                                            InterfaceC7568e.m10036A(onDrawWithContent, path, abstractC7014v5, 0.8f, c7573j, null, 14, 16);
                                            return Unit.f64582a;
                                        }
                                        i20++;
                                    }
                                }
                            });
                        }
                    };
                    c25613qMo31819i.mo31830t(obj);
                }
                c25613qMo31819i.m31917Y(r8);
                C5605l.m8222a(C5662l.m8257b(interfaceC4280iM9336a, (InterfaceC21233l) obj), c25613qMo31819i, 0);
                i14 = 30;
                f14 = f13;
            } else {
                c2098c2 = phaseShift;
            }
            z11 = true;
            zMo31809O = z14 | z11 | c25613qMo31819i.mo31809O(abstractC7014v2) | c25613qMo31819i.mo31809O(abstractC7014v3);
            Object objMo31795A8 = c25613qMo31819i.mo31795A();
            if (zMo31809O) {
                final C2098c c2098c13 = c2098c2;
                final C2098c c2098c14 = c2098c;
                obj = new InterfaceC21233l() { // from class: Ua.k
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj3) {
                        C5656f drawWithCache = (C5656f) obj3;
                        C19981l.m26525g(drawWithCache, "$this$drawWithCache");
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawWithCache.f19163a.mo8250c() & 4294967295L));
                        final C7573j c7573j = new C7573j(0, 0, fIntBitsToFloat * f10, 0.0f, 30);
                        final float f18 = fIntBitsToFloat * f11;
                        final AbstractC7014v abstractC7014v4 = abstractC7014v2;
                        final AbstractC7014v abstractC7014v5 = abstractC7014v3;
                        final InterfaceC6977X interfaceC6977X2 = interfaceC6977X;
                        final int i17 = i11;
                        final C2098c c2098c15 = c2098c14;
                        final C2098c c2098c16 = c2098c13;
                        final AbstractC7014v abstractC7014v6 = abstractC7014v;
                        return drawWithCache.m8254d(new InterfaceC21233l() { // from class: Ua.p
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj4) {
                                InterfaceC7566c onDrawWithContent = (InterfaceC7566c) obj4;
                                C19981l.m26525g(onDrawWithContent, "$this$onDrawWithContent");
                                long jMo10050c = onDrawWithContent.mo10050c();
                                float fFloatValue = ((Number) c2098c15.m3481d()).floatValue();
                                float fFloatValue2 = ((Number) c2098c16.m3481d()).floatValue();
                                InterfaceC6977X path = interfaceC6977X2;
                                C19981l.m26525g(path, "path");
                                float f19 = i17 * 3.1415927f;
                                int i18 = (int) (jMo10050c >> 32);
                                float fIntBitsToFloat2 = Float.intBitsToFloat(i18) / 30;
                                path.reset();
                                float fSin = ((float) Math.sin(fFloatValue2)) * fFloatValue;
                                float f20 = f18;
                                int i19 = (int) (jMo10050c & 4294967295L);
                                path.mo9392J(0.0f, Math.max(0.0f, Math.min(fSin + f20, Float.intBitsToFloat(i19))));
                                int i20 = 1;
                                while (true) {
                                    float f21 = i20 * fIntBitsToFloat2;
                                    path.mo9395M(f21, Math.max(0.0f, Math.min((((float) Math.sin(((f21 / Float.intBitsToFloat(i18)) * f19) + fFloatValue2)) * fFloatValue) + f20, Float.intBitsToFloat(i19))));
                                    if (i20 == 30) {
                                        InterfaceC7568e.m10037J1(onDrawWithContent, abstractC7014v6, 0L, 0L, 0.0f, null, null, 0, 126);
                                        InterfaceC7568e.m10037J1(onDrawWithContent, abstractC7014v4, 0L, 0L, 0.8f, null, null, 3, 54);
                                        InterfaceC7568e.m10036A(onDrawWithContent, path, abstractC7014v5, 0.8f, c7573j, null, 14, 16);
                                        return Unit.f64582a;
                                    }
                                    i20++;
                                }
                            }
                        });
                    }
                };
                c25613qMo31819i.mo31830t(obj);
            } else {
                final C2098c c2098c15 = c2098c2;
                final C2098c c2098c16 = c2098c;
                obj = new InterfaceC21233l() { // from class: Ua.k
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj3) {
                        C5656f drawWithCache = (C5656f) obj3;
                        C19981l.m26525g(drawWithCache, "$this$drawWithCache");
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawWithCache.f19163a.mo8250c() & 4294967295L));
                        final C7573j c7573j = new C7573j(0, 0, fIntBitsToFloat * f10, 0.0f, 30);
                        final float f18 = fIntBitsToFloat * f11;
                        final AbstractC7014v abstractC7014v4 = abstractC7014v2;
                        final AbstractC7014v abstractC7014v5 = abstractC7014v3;
                        final InterfaceC6977X interfaceC6977X2 = interfaceC6977X;
                        final int i17 = i11;
                        final C2098c c2098c17 = c2098c16;
                        final C2098c c2098c18 = c2098c15;
                        final AbstractC7014v abstractC7014v6 = abstractC7014v;
                        return drawWithCache.m8254d(new InterfaceC21233l() { // from class: Ua.p
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj4) {
                                InterfaceC7566c onDrawWithContent = (InterfaceC7566c) obj4;
                                C19981l.m26525g(onDrawWithContent, "$this$onDrawWithContent");
                                long jMo10050c = onDrawWithContent.mo10050c();
                                float fFloatValue = ((Number) c2098c17.m3481d()).floatValue();
                                float fFloatValue2 = ((Number) c2098c18.m3481d()).floatValue();
                                InterfaceC6977X path = interfaceC6977X2;
                                C19981l.m26525g(path, "path");
                                float f19 = i17 * 3.1415927f;
                                int i18 = (int) (jMo10050c >> 32);
                                float fIntBitsToFloat2 = Float.intBitsToFloat(i18) / 30;
                                path.reset();
                                float fSin = ((float) Math.sin(fFloatValue2)) * fFloatValue;
                                float f20 = f18;
                                int i19 = (int) (jMo10050c & 4294967295L);
                                path.mo9392J(0.0f, Math.max(0.0f, Math.min(fSin + f20, Float.intBitsToFloat(i19))));
                                int i20 = 1;
                                while (true) {
                                    float f21 = i20 * fIntBitsToFloat2;
                                    path.mo9395M(f21, Math.max(0.0f, Math.min((((float) Math.sin(((f21 / Float.intBitsToFloat(i18)) * f19) + fFloatValue2)) * fFloatValue) + f20, Float.intBitsToFloat(i19))));
                                    if (i20 == 30) {
                                        InterfaceC7568e.m10037J1(onDrawWithContent, abstractC7014v6, 0L, 0L, 0.0f, null, null, 0, 126);
                                        InterfaceC7568e.m10037J1(onDrawWithContent, abstractC7014v4, 0L, 0L, 0.8f, null, null, 3, 54);
                                        InterfaceC7568e.m10036A(onDrawWithContent, path, abstractC7014v5, 0.8f, c7573j, null, 14, 16);
                                        return Unit.f64582a;
                                    }
                                    i20++;
                                }
                            }
                        });
                    }
                };
                c25613qMo31819i.mo31830t(obj);
            }
            c25613qMo31819i.m31917Y(r8);
            C5605l.m8222a(C5662l.m8257b(interfaceC4280iM9336a, (InterfaceC21233l) obj), c25613qMo31819i, 0);
            i14 = 30;
            f14 = f13;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(c7006n2, phaseShift, amplitude, f10, i14, i11, f11, f14, i12, i13) { // from class: Ua.l

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C7006n f22739b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C2098c f22740c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C2098c f22741d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ float f22742e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ int f22743f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ int f22744g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ float f22745h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ float f22746j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ int f22747k;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iM16738m = C13017o.m16738m(4609);
                    Pair pair5 = this.f22738a;
                    C7006n c7006n3 = this.f22739b;
                    float f18 = this.f22746j;
                    int i17 = this.f22747k;
                    C6677B.m9041b(pair5, c7006n3, this.f22740c, this.f22741d, this.f22742e, this.f22743f, this.f22744g, this.f22745h, f18, i17, (InterfaceC25604n) obj3, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static final void m9042c(Pair<C4292f, C4292f> pair, C6421m params, InterfaceC25604n interfaceC25604n, int i10) {
        Pair<C4292f, C4292f> pair2;
        C19981l.m26525g(params, "params");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1963643105);
        int i11 = (c25613qMo31819i.mo31809O(pair) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(params) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            pair2 = pair;
        } else {
            c25613qMo31819i.mo31810P(553880638);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C2104e.m3484a(1.0f);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C2098c c2098c = (C2098c) objMo31795A;
            Object objM3855d = C2448C.m3855d(553882142, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = C2104e.m3484a(0.0f);
                c25613qMo31819i.mo31830t(objM3855d);
            }
            C2098c c2098c2 = (C2098c) objM3855d;
            c25613qMo31819i.m31917Y(false);
            C6429s.f21652a.getClass();
            InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(C6429s.f21659h, c25613qMo31819i);
            boolean z10 = C10075n.m14383q0(new EnumC6405e[]{EnumC6405e.PRE_INPUT_INPUT, EnumC6405e.GENERATION}).contains(((C6397a) interfaceC25623t0M1089c.getValue()).f21521a) && ((C6397a) interfaceC25623t0M1089c.getValue()).f21522b == EnumC6401c.RUNNING;
            Boolean boolValueOf = Boolean.valueOf(z10);
            c25613qMo31819i.mo31810P(553895327);
            boolean zMo31813c = c25613qMo31819i.mo31813c(z10) | c25613qMo31819i.mo31797C(c2098c) | c25613qMo31819i.mo31797C(c2098c2);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31813c || objMo31795A2 == c26305a) {
                objMo31795A2 = new a(z10, c2098c, c2098c2, null);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(boolValueOf, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            pair2 = pair;
            m9040a(pair2, params.f21600a, c2098c, c2098c2, 0.0f, c25613qMo31819i, (i11 & 14) | 4608);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6712i(i10, 0, pair2, params);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static final void m9043d(Pair<C4292f, C4292f> pair, C6427q c6427q, InterfaceC25604n interfaceC25604n, int i10) {
        C2098c c2098c;
        C6427q params = c6427q;
        C19981l.m26525g(params, "params");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1089635479);
        int i11 = (c25613qMo31819i.mo31809O(pair) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(params) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            params = params;
        } else {
            c25613qMo31819i.mo31810P(718416435);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C2104e.m3484a(Float.valueOf(params.f21635a.f78730a).floatValue());
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C2098c c2098c2 = (C2098c) objMo31795A;
            Object objM3855d = C2448C.m3855d(718418778, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = C2104e.m3484a(0.0f);
                c25613qMo31819i.mo31830t(objM3855d);
            }
            C2098c c2098c3 = (C2098c) objM3855d;
            c25613qMo31819i.m31917Y(false);
            C6429s.f21652a.getClass();
            InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(C6429s.f21659h, c25613qMo31819i);
            boolean z10 = ((C6397a) interfaceC25623t0M1089c.getValue()).f21521a == EnumC6405e.IDLE && ((C6397a) interfaceC25623t0M1089c.getValue()).f21522b == EnumC6401c.RUNNING;
            Boolean boolValueOf = Boolean.valueOf(z10);
            c25613qMo31819i.mo31810P(718430248);
            boolean zMo31813c = c25613qMo31819i.mo31813c(z10) | c25613qMo31819i.mo31797C(c2098c2) | ((i11 & 112) == 32) | c25613qMo31819i.mo31797C(c2098c3);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31813c || objMo31795A2 == c26305a) {
                c2098c = c2098c2;
                b bVar = new b(z10, c2098c, params, c2098c3, null);
                c25613qMo31819i.mo31830t(bVar);
                objMo31795A2 = bVar;
            } else {
                c2098c = c2098c2;
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(boolValueOf, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            m9041b(pair, params.f21640f, c2098c3, c2098c, params.f21637c, 0, params.f21636b, params.f21638d, 0.0f, (int) params.f21639e, c25613qMo31819i, (i11 & 14) | 4608);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6711h(i10, 0, pair, params);
        }
    }
}
