package Ua;

import I.C1231c;
import I.C1235e;
import I.C1255o;
import Nj.C1699g;
import S.C2062f1;
import S.C2076l;
import Ta.C2376a;
import Ta.C2388m;
import Ta.C2392q;
import Ta.C2393s;
import Ta.EnumC2378c;
import Ta.EnumC2380e;
import Ta.m0;
import V0.AbstractC2555v;
import V0.C2547m;
import V0.C2548n;
import V0.C2558y;
import com.apple.android.music.playback.BR;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class B {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderGenerationBackground$1$1", f = "MetalShaderBackground.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f22243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f22244b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C1231c<Float, C1255o> f22245c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C1231c<Float, C1255o> f22246d;

        /* JADX INFO: renamed from: Ua.B$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderGenerationBackground$1$1$1", f = "MetalShaderBackground.kt", l = {BR.extendGradientColor, 140, 141}, m = "invokeSuspend")
        public static final class C0233a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f22247a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1231c<Float, C1255o> f22248b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0233a(C1231c<Float, C1255o> c1231c, Continuation<? super C0233a> continuation) {
                super(2, continuation);
                this.f22248b = c1231c;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0233a(this.f22248b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((C0233a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x0065, code lost:
            
                if (I.C1231c.c(r10.f22248b, r5, r6, null, r10, 12) == r0) goto L20;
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
                    int r1 = r10.f22247a
                    I.c<java.lang.Float, I.o> r2 = r10.f22248b
                    r3 = 3
                    r4 = 2
                    r5 = 1
                    if (r1 == 0) goto L25
                    if (r1 == r5) goto L21
                    if (r1 == r4) goto L1d
                    if (r1 != r3) goto L15
                    p020ai.r.b(r11)
                    goto L68
                L15:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L1d:
                    p020ai.r.b(r11)
                    goto L41
                L21:
                    p020ai.r.b(r11)
                    goto L31
                L25:
                    p020ai.r.b(r11)
                    r10.f22247a = r5
                    java.lang.Object r11 = r2.f(r10)
                    if (r11 != r0) goto L31
                    goto L67
                L31:
                    java.lang.Float r11 = new java.lang.Float
                    r1 = 1065353216(0x3f800000, float:1.0)
                    r11.<init>(r1)
                    r10.f22247a = r4
                    java.lang.Object r11 = r2.e(r11, r10)
                    if (r11 != r0) goto L41
                    goto L67
                L41:
                    java.lang.Float r5 = new java.lang.Float
                    r11 = 1065772646(0x3f866666, float:1.05)
                    r5.<init>(r11)
                    r11 = 3000(0xbb8, float:4.204E-42)
                    r1 = 0
                    r2 = 0
                    r4 = 6
                    I.R0 r11 = I.C1251m.f(r11, r2, r1, r4)
                    I.h0 r1 = I.EnumC1242h0.Reverse
                    r2 = 4
                    I.M r6 = I.C1251m.a(r11, r1, r2)
                    r10.f22247a = r3
                    r7 = 0
                    r9 = 12
                    I.c<java.lang.Float, I.o> r4 = r10.f22248b
                    r8 = r10
                    java.lang.Object r10 = I.C1231c.c(r4, r5, r6, r7, r8, r9)
                    if (r10 != r0) goto L68
                L67:
                    return r0
                L68:
                    kotlin.Unit r10 = kotlin.Unit.f62964a
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: Ua.B.a.C0233a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderGenerationBackground$1$1$2", f = "MetalShaderBackground.kt", l = {BR.fullName, BR.genre, BR.gradientColorOverride}, m = "invokeSuspend")
        public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f22249a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1231c<Float, C1255o> f22250b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C1231c<Float, C1255o> c1231c, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f22250b = c1231c;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f22250b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
            
                if (I.C1231c.c(r10.f22250b, r5, r6, null, r10, 12) == r0) goto L20;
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
                    int r1 = r10.f22249a
                    I.c<java.lang.Float, I.o> r2 = r10.f22250b
                    r3 = 3
                    r4 = 2
                    r5 = 1
                    if (r1 == 0) goto L25
                    if (r1 == r5) goto L21
                    if (r1 == r4) goto L1d
                    if (r1 != r3) goto L15
                    p020ai.r.b(r11)
                    goto L67
                L15:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L1d:
                    p020ai.r.b(r11)
                    goto L40
                L21:
                    p020ai.r.b(r11)
                    goto L31
                L25:
                    p020ai.r.b(r11)
                    r10.f22249a = r5
                    java.lang.Object r11 = r2.f(r10)
                    if (r11 != r0) goto L31
                    goto L66
                L31:
                    java.lang.Float r11 = new java.lang.Float
                    r1 = 0
                    r11.<init>(r1)
                    r10.f22249a = r4
                    java.lang.Object r11 = r2.e(r11, r10)
                    if (r11 != r0) goto L40
                    goto L66
                L40:
                    java.util.ArrayList r11 = Ua.C2453d.f22426a
                    r11 = 6
                    float r1 = (float) r11
                    java.lang.Float r5 = new java.lang.Float
                    r5.<init>(r1)
                    r1 = 0
                    r2 = 0
                    r4 = 3000(0xbb8, float:4.204E-42)
                    I.R0 r11 = I.C1251m.f(r4, r1, r2, r11)
                    I.h0 r1 = I.EnumC1242h0.Reverse
                    r2 = 4
                    I.M r6 = I.C1251m.a(r11, r1, r2)
                    r10.f22249a = r3
                    r7 = 0
                    r9 = 12
                    I.c<java.lang.Float, I.o> r4 = r10.f22250b
                    r8 = r10
                    java.lang.Object r10 = I.C1231c.c(r4, r5, r6, r7, r8, r9)
                    if (r10 != r0) goto L67
                L66:
                    return r0
                L67:
                    kotlin.Unit r10 = kotlin.Unit.f62964a
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: Ua.B.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderGenerationBackground$1$1$3", f = "MetalShaderBackground.kt", l = {BR.heroBGColor}, m = "invokeSuspend")
        public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f22251a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1231c<Float, C1255o> f22252b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C1231c<Float, C1255o> c1231c, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f22252b = c1231c;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f22252b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f22251a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    C1231c<Float, C1255o> c1231c = this.f22252b;
                    Float fD = c1231c.d();
                    this.f22251a = 1;
                    if (c1231c.e(fD, this) == aVar) {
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
        @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderGenerationBackground$1$1$4", f = "MetalShaderBackground.kt", l = {BR.heroImageUrl}, m = "invokeSuspend")
        public static final class d extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f22253a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1231c<Float, C1255o> f22254b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C1231c<Float, C1255o> c1231c, Continuation<? super d> continuation) {
                super(2, continuation);
                this.f22254b = c1231c;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new d(this.f22254b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f22253a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    C1231c<Float, C1255o> c1231c = this.f22254b;
                    Float fD = c1231c.d();
                    this.f22253a = 1;
                    if (c1231c.e(fD, this) == aVar) {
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
        public a(boolean z10, C1231c<Float, C1255o> c1231c, C1231c<Float, C1255o> c1231c2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f22244b = z10;
            this.f22245c = c1231c;
            this.f22246d = c1231c2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f22244b, this.f22245c, this.f22246d, continuation);
            aVar.f22243a = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            Nj.G g10 = (Nj.G) this.f22243a;
            boolean z10 = this.f22244b;
            C1231c<Float, C1255o> c1231c = this.f22246d;
            C1231c<Float, C1255o> c1231c2 = this.f22245c;
            if (z10) {
                C1699g.c(g10, null, null, new C0233a(c1231c2, null), 3);
                C1699g.c(g10, null, null, new b(c1231c, null), 3);
            } else {
                C1699g.c(g10, null, null, new c(c1231c2, null), 3);
                C1699g.c(g10, null, null, new d(c1231c, null), 3);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderIdleBackground$1$1", f = "MetalShaderBackground.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f22255a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f22256b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C1231c<Float, C1255o> f22257c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C2392q f22258d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ C1231c<Float, C1255o> f22259e;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderIdleBackground$1$1$1", f = "MetalShaderBackground.kt", l = {71, 72, 73}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f22260a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1231c<Float, C1255o> f22261b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ C2392q f22262c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C1231c<Float, C1255o> c1231c, C2392q c2392q, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f22261b = c1231c;
                this.f22262c = c2392q;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f22261b, this.f22262c, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x0068, code lost:
            
                if (I.C1231c.c(r13.f22261b, r8, r9, null, r13, 12) == r0) goto L20;
             */
            @Override // p150gi.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                /*
                    r13 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r13.f22260a
                    Ta.q r2 = r13.f22262c
                    I.c<java.lang.Float, I.o> r3 = r13.f22261b
                    r4 = 3
                    r5 = 1
                    r6 = 2
                    if (r1 == 0) goto L27
                    if (r1 == r5) goto L23
                    if (r1 == r6) goto L1f
                    if (r1 != r4) goto L17
                    p020ai.r.b(r14)
                    goto L6b
                L17:
                    java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                    java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                    r13.<init>(r14)
                    throw r13
                L1f:
                    p020ai.r.b(r14)
                    goto L44
                L23:
                    p020ai.r.b(r14)
                    goto L33
                L27:
                    p020ai.r.b(r14)
                    r13.f22260a = r5
                    java.lang.Object r14 = r3.f(r13)
                    if (r14 != r0) goto L33
                    goto L6a
                L33:
                    ui.a r14 = r2.f21369a
                    float r14 = r14.f76974a
                    java.lang.Float r14 = java.lang.Float.valueOf(r14)
                    r13.f22260a = r6
                    java.lang.Object r14 = r3.e(r14, r13)
                    if (r14 != r0) goto L44
                    goto L6a
                L44:
                    ui.a r14 = r2.f21369a
                    float r14 = r14.f76975b
                    java.lang.Float r8 = java.lang.Float.valueOf(r14)
                    I.C r14 = I.D.f6597d
                    r1 = 5500(0x157c, float:7.707E-42)
                    r2 = 0
                    I.R0 r14 = I.C1251m.f(r1, r2, r14, r6)
                    I.h0 r1 = I.EnumC1242h0.Reverse
                    r2 = 4
                    I.M r9 = I.C1251m.a(r14, r1, r2)
                    r13.f22260a = r4
                    r10 = 0
                    r12 = 12
                    I.c<java.lang.Float, I.o> r7 = r13.f22261b
                    r11 = r13
                    java.lang.Object r13 = I.C1231c.c(r7, r8, r9, r10, r11, r12)
                    if (r13 != r0) goto L6b
                L6a:
                    return r0
                L6b:
                    kotlin.Unit r13 = kotlin.Unit.f62964a
                    return r13
                */
                throw new UnsupportedOperationException("Method not decompiled: Ua.B.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: renamed from: Ua.B$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderIdleBackground$1$1$2", f = "MetalShaderBackground.kt", l = {84, 85, 86}, m = "invokeSuspend")
        public static final class C0234b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f22263a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1231c<Float, C1255o> f22264b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0234b(C1231c<Float, C1255o> c1231c, Continuation<? super C0234b> continuation) {
                super(2, continuation);
                this.f22264b = c1231c;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0234b(this.f22264b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((C0234b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
            
                if (I.C1231c.c(r12.f22264b, r7, r8, null, r12, 12) == r0) goto L20;
             */
            @Override // p150gi.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                /*
                    r12 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r12.f22263a
                    I.c<java.lang.Float, I.o> r2 = r12.f22264b
                    r3 = 3
                    r4 = 1
                    r5 = 2
                    if (r1 == 0) goto L25
                    if (r1 == r4) goto L21
                    if (r1 == r5) goto L1d
                    if (r1 != r3) goto L15
                    p020ai.r.b(r13)
                    goto L67
                L15:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r13)
                    throw r12
                L1d:
                    p020ai.r.b(r13)
                    goto L40
                L21:
                    p020ai.r.b(r13)
                    goto L31
                L25:
                    p020ai.r.b(r13)
                    r12.f22263a = r4
                    java.lang.Object r13 = r2.f(r12)
                    if (r13 != r0) goto L31
                    goto L66
                L31:
                    java.lang.Float r13 = new java.lang.Float
                    r1 = 0
                    r13.<init>(r1)
                    r12.f22263a = r5
                    java.lang.Object r13 = r2.e(r13, r12)
                    if (r13 != r0) goto L40
                    goto L66
                L40:
                    java.lang.Float r7 = new java.lang.Float
                    r13 = 1086918619(0x40c90fdb, float:6.2831855)
                    r7.<init>(r13)
                    I.C r13 = I.D.f6597d
                    r1 = 5500(0x157c, float:7.707E-42)
                    r2 = 0
                    I.R0 r13 = I.C1251m.f(r1, r2, r13, r5)
                    I.h0 r1 = I.EnumC1242h0.Restart
                    r2 = 4
                    I.M r8 = I.C1251m.a(r13, r1, r2)
                    r12.f22263a = r3
                    r9 = 0
                    r11 = 12
                    I.c<java.lang.Float, I.o> r6 = r12.f22264b
                    r10 = r12
                    java.lang.Object r12 = I.C1231c.c(r6, r7, r8, r9, r10, r11)
                    if (r12 != r0) goto L67
                L66:
                    return r0
                L67:
                    kotlin.Unit r12 = kotlin.Unit.f62964a
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: Ua.B.b.C0234b.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderIdleBackground$1$1$3", f = "MetalShaderBackground.kt", l = {96}, m = "invokeSuspend")
        public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f22265a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1231c<Float, C1255o> f22266b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ C2392q f22267c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C1231c<Float, C1255o> c1231c, C2392q c2392q, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f22266b = c1231c;
                this.f22267c = c2392q;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f22266b, this.f22267c, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f22265a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    Float fValueOf = Float.valueOf(this.f22267c.f21369a.f76974a);
                    this.f22265a = 1;
                    if (this.f22266b.e(fValueOf, this) == aVar) {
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
        @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderIdleBackground$1$1$4", f = "MetalShaderBackground.kt", l = {97}, m = "invokeSuspend")
        public static final class d extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f22268a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1231c<Float, C1255o> f22269b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C1231c<Float, C1255o> c1231c, Continuation<? super d> continuation) {
                super(2, continuation);
                this.f22269b = c1231c;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new d(this.f22269b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f22268a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    Float f10 = new Float(0.0f);
                    this.f22268a = 1;
                    if (this.f22269b.e(f10, this) == aVar) {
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
        public b(boolean z10, C1231c<Float, C1255o> c1231c, C2392q c2392q, C1231c<Float, C1255o> c1231c2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f22256b = z10;
            this.f22257c = c1231c;
            this.f22258d = c2392q;
            this.f22259e = c1231c2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f22256b, this.f22257c, this.f22258d, this.f22259e, continuation);
            bVar.f22255a = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            Nj.G g10 = (Nj.G) this.f22255a;
            boolean z10 = this.f22256b;
            C1231c<Float, C1255o> c1231c = this.f22259e;
            C2392q c2392q = this.f22258d;
            C1231c<Float, C1255o> c1231c2 = this.f22257c;
            if (z10) {
                C1699g.c(g10, null, null, new a(c1231c2, c2392q, null), 3);
                C1699g.c(g10, null, null, new C0234b(c1231c, null), 3);
            } else {
                C1699g.c(g10, null, null, new c(c1231c2, c2392q, null), 3);
                C1699g.c(g10, null, null, new d(c1231c, null), 3);
            }
            return Unit.f62964a;
        }
    }

    public static final void a(final Pair pair, final C2548n c2548n, final C1231c scale, final C1231c rotation, float f10, InterfaceC6988n interfaceC6988n, final int i10) {
        final float f11;
        kotlin.jvm.internal.l.g(scale, "scale");
        kotlin.jvm.internal.l.g(rotation, "rotation");
        C6994q c6994qI = interfaceC6988n.i(-1485463149);
        int i11 = i10 | (c6994qI.O(pair) ? 4 : 2) | (c6994qI.O(c2548n) ? 32 : 16) | (c6994qI.C(scale) ? 256 : 128) | (c6994qI.C(rotation) ? 2048 : 1024) | 24576;
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            f11 = f10;
        } else {
            final m0 m0Var = (m0) c6994qI.y(Ta.T.f21236a);
            c6994qI.P(-942138145);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new A(pair);
                c6994qI.t(objA);
            }
            final A a10 = (A) objA;
            c6994qI.Y(false);
            final float f12 = 1.0f;
            O0.i iVarD = C2062f1.d(O0.i.a.f14365a, 1.0f);
            c6994qI.P(-942116816);
            boolean z10 = true;
            boolean z11 = ((i11 & 112) == 32) | ((i11 & 896) == 256 || c6994qI.C(scale));
            Object objA2 = c6994qI.A();
            if (z11 || objA2 == c0912a) {
                objA2 = new p308oi.l() { // from class: Ua.m
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        V0.M graphicsLayer = (V0.M) obj;
                        kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                        graphicsLayer.B1(V0.a0.f23213a);
                        graphicsLayer.L(c2548n);
                        C1231c c1231c = scale;
                        graphicsLayer.r0(((Number) c1231c.d()).floatValue() * 1.2f);
                        graphicsLayer.f1(((Number) c1231c.d()).floatValue() * 1.2f);
                        graphicsLayer.r(f12);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            O0.i iVarA = V0.L.a(iVarD, (p308oi.l) objA2);
            c6994qI.P(-942101371);
            boolean zO = c6994qI.O(m0Var);
            if ((i11 & 7168) != 2048 && !c6994qI.C(rotation)) {
                z10 = false;
            }
            boolean zC = zO | z10 | c6994qI.C(a10);
            Object objA3 = c6994qI.A();
            if (zC || objA3 == c0912a) {
                objA3 = new p308oi.l() { // from class: Ua.n
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        S0.f drawWithCache = (S0.f) obj;
                        kotlin.jvm.internal.l.g(drawWithCache, "$this$drawWithCache");
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawWithCache.f18920a.c() & 4294967295L));
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (drawWithCache.f18920a.c() >> 32));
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
                        final A a11 = a10;
                        final C1231c c1231c = rotation;
                        final m0 m0Var2 = m0Var;
                        return drawWithCache.d(new p308oi.l() { // from class: Ua.r
                            @Override // p308oi.l
                            public final Object invoke(Object obj2) throws Throwable {
                                X0.c onDrawWithContent = (X0.c) obj2;
                                kotlin.jvm.internal.l.g(onDrawWithContent, "$this$onDrawWithContent");
                                m0 m0Var3 = m0Var2;
                                long j10 = m0Var3.f21342g;
                                final Pair pair13 = pair2;
                                final C1231c c1231c2 = c1231c;
                                final long j11 = jFloatToRawIntBits;
                                Ta.a0.b(onDrawWithContent, j10, 0.0f, 0L, true, null, new p308oi.l() { // from class: Ua.f
                                    @Override // p308oi.l
                                    public final Object invoke(Object obj3) {
                                        X0.g colorBlob = (X0.g) obj3;
                                        kotlin.jvm.internal.l.g(colorBlob, "$this$colorBlob");
                                        colorBlob.d(colorBlob.t(), ((Number) C2453d.f22426a.get(0)).floatValue() + ((Number) c1231c2.d()).floatValue());
                                        colorBlob.b(0.7f, 0.26f, j11);
                                        Pair pair14 = pair13;
                                        colorBlob.a(((Number) pair14.getFirst()).floatValue(), ((Number) pair14.getSecond()).floatValue());
                                        return Unit.f62964a;
                                    }
                                }, null, 878);
                                long jB = C2558y.b(m0Var3.f21343h, 0.8f);
                                final Pair pair14 = pair3;
                                Ta.a0.b(onDrawWithContent, jB, 0.0f, 0L, true, null, new p308oi.l() { // from class: Ua.s
                                    @Override // p308oi.l
                                    public final Object invoke(Object obj3) {
                                        X0.g colorBlob = (X0.g) obj3;
                                        kotlin.jvm.internal.l.g(colorBlob, "$this$colorBlob");
                                        colorBlob.d(colorBlob.t(), ((Number) C2453d.f22426a.get(1)).floatValue() + ((Number) c1231c2.d()).floatValue());
                                        colorBlob.b(0.35f, 0.15f, j11);
                                        Pair pair15 = pair14;
                                        colorBlob.a(((Number) pair15.getFirst()).floatValue(), ((Number) pair15.getSecond()).floatValue());
                                        return Unit.f62964a;
                                    }
                                }, null, 878);
                                long j12 = m0Var3.f21346k;
                                long jB2 = C2558y.b(j12, 0.8f);
                                A a12 = a11;
                                X0.j jVar = a12.f22238a;
                                final Pair pair15 = pair4;
                                Ta.a0.b(onDrawWithContent, jB2, 180.0f, 0L, false, jVar, new p308oi.l() { // from class: Ua.t
                                    @Override // p308oi.l
                                    public final Object invoke(Object obj3) {
                                        X0.g colorBlob = (X0.g) obj3;
                                        kotlin.jvm.internal.l.g(colorBlob, "$this$colorBlob");
                                        colorBlob.d(colorBlob.t(), ((Number) C2453d.f22426a.get(2)).floatValue() + ((Number) c1231c2.d()).floatValue());
                                        colorBlob.b(3.0f, 3.0f, j11);
                                        Pair pair16 = pair15;
                                        colorBlob.a(((Number) pair16.getFirst()).floatValue(), ((Number) pair16.getSecond()).floatValue());
                                        return Unit.f62964a;
                                    }
                                }, null, 842);
                                long jB3 = C2558y.b(m0Var3.f21348n, 0.8f);
                                final Pair pair16 = pair5;
                                Ta.a0.b(onDrawWithContent, jB3, 180.0f, 0L, false, a12.f22239b, new p308oi.l() { // from class: Ua.u
                                    @Override // p308oi.l
                                    public final Object invoke(Object obj3) {
                                        X0.g colorBlob = (X0.g) obj3;
                                        kotlin.jvm.internal.l.g(colorBlob, "$this$colorBlob");
                                        colorBlob.d(colorBlob.t(), ((Number) C2453d.f22426a.get(3)).floatValue() + ((Number) c1231c2.d()).floatValue());
                                        colorBlob.b(3.0f, 3.0f, j11);
                                        Pair pair17 = pair16;
                                        colorBlob.a(((Number) pair17.getFirst()).floatValue(), ((Number) pair17.getSecond()).floatValue());
                                        return Unit.f62964a;
                                    }
                                }, null, 842);
                                long jB4 = C2558y.b(j12, 0.8f);
                                final Pair pair17 = pair6;
                                Ta.a0.b(onDrawWithContent, jB4, 180.0f, 0L, false, a12.f22240c, new p308oi.l() { // from class: Ua.v
                                    @Override // p308oi.l
                                    public final Object invoke(Object obj3) {
                                        X0.g colorBlob = (X0.g) obj3;
                                        kotlin.jvm.internal.l.g(colorBlob, "$this$colorBlob");
                                        colorBlob.d(colorBlob.t(), ((Number) C2453d.f22426a.get(4)).floatValue() + ((Number) c1231c2.d()).floatValue());
                                        colorBlob.b(3.0f, 3.0f, j11);
                                        Pair pair18 = pair17;
                                        colorBlob.a(((Number) pair18.getFirst()).floatValue(), ((Number) pair18.getSecond()).floatValue());
                                        return Unit.f62964a;
                                    }
                                }, null, 842);
                                long jB5 = C2558y.b(m0Var3.f21341f, 0.8f);
                                final Pair pair18 = pair7;
                                Ta.a0.b(onDrawWithContent, jB5, 180.0f, 0L, false, a12.f22241d, new p308oi.l() { // from class: Ua.w
                                    @Override // p308oi.l
                                    public final Object invoke(Object obj3) {
                                        X0.g colorBlob = (X0.g) obj3;
                                        kotlin.jvm.internal.l.g(colorBlob, "$this$colorBlob");
                                        colorBlob.d(colorBlob.t(), ((Number) C2453d.f22426a.get(5)).floatValue() + ((Number) c1231c2.d()).floatValue());
                                        colorBlob.b(3.0f, 3.0f, j11);
                                        Pair pair19 = pair18;
                                        colorBlob.a(((Number) pair19.getFirst()).floatValue(), ((Number) pair19.getSecond()).floatValue());
                                        colorBlob.d(colorBlob.t(), 3.0f);
                                        return Unit.f62964a;
                                    }
                                }, null, 842);
                                final Pair pair19 = pair8;
                                p308oi.l lVar = new p308oi.l() { // from class: Ua.x
                                    @Override // p308oi.l
                                    public final Object invoke(Object obj3) {
                                        X0.g colorBlob = (X0.g) obj3;
                                        kotlin.jvm.internal.l.g(colorBlob, "$this$colorBlob");
                                        colorBlob.d(colorBlob.t(), ((Number) C2453d.f22426a.get(6)).floatValue() + ((Number) c1231c2.d()).floatValue());
                                        colorBlob.b(0.25f, 0.13f, j11);
                                        Pair pair20 = pair19;
                                        colorBlob.a(((Number) pair20.getFirst()).floatValue(), ((Number) pair20.getSecond()).floatValue());
                                        return Unit.f62964a;
                                    }
                                };
                                Ta.a0.b(onDrawWithContent, m0Var3.f21336a, 180.0f, 0L, false, a12.f22242e, lVar, null, 842);
                                final Pair pair20 = pair9;
                                Ta.a0.b(onDrawWithContent, m0Var3.l, 0.0f, 0L, true, null, new p308oi.l() { // from class: Ua.y
                                    @Override // p308oi.l
                                    public final Object invoke(Object obj3) {
                                        X0.g colorBlob = (X0.g) obj3;
                                        kotlin.jvm.internal.l.g(colorBlob, "$this$colorBlob");
                                        colorBlob.d(colorBlob.t(), ((Number) C2453d.f22426a.get(7)).floatValue() + ((Number) c1231c2.d()).floatValue());
                                        colorBlob.b(0.25f, 0.13f, j11);
                                        Pair pair21 = pair20;
                                        colorBlob.a(((Number) pair21.getFirst()).floatValue(), ((Number) pair21.getSecond()).floatValue());
                                        return Unit.f62964a;
                                    }
                                }, null, 878);
                                final Pair pair21 = pair10;
                                Ta.a0.b(onDrawWithContent, m0Var3.f21337b, 0.0f, 0L, true, null, new p308oi.l() { // from class: Ua.z
                                    @Override // p308oi.l
                                    public final Object invoke(Object obj3) {
                                        X0.g colorBlob = (X0.g) obj3;
                                        kotlin.jvm.internal.l.g(colorBlob, "$this$colorBlob");
                                        colorBlob.d(colorBlob.t(), ((Number) C2453d.f22426a.get(8)).floatValue() + ((Number) c1231c2.d()).floatValue());
                                        colorBlob.b(0.9f, 0.6f, j11);
                                        Pair pair22 = pair21;
                                        colorBlob.a(((Number) pair22.getFirst()).floatValue(), ((Number) pair22.getSecond()).floatValue());
                                        return Unit.f62964a;
                                    }
                                }, null, 878);
                                final Pair pair22 = pair11;
                                Ta.a0.b(onDrawWithContent, m0Var3.f21336a, 0.0f, 0L, true, null, new p308oi.l() { // from class: Ua.g
                                    @Override // p308oi.l
                                    public final Object invoke(Object obj3) {
                                        X0.g colorBlob = (X0.g) obj3;
                                        kotlin.jvm.internal.l.g(colorBlob, "$this$colorBlob");
                                        colorBlob.d(colorBlob.t(), ((Number) C2453d.f22426a.get(9)).floatValue() + ((Number) c1231c2.d()).floatValue());
                                        colorBlob.b(0.8f, 0.6f, j11);
                                        Pair pair23 = pair22;
                                        colorBlob.a(((Number) pair23.getFirst()).floatValue(), ((Number) pair23.getSecond()).floatValue());
                                        return Unit.f62964a;
                                    }
                                }, null, 878);
                                final Pair pair23 = pair12;
                                Ta.a0.b(onDrawWithContent, m0Var3.l, 0.0f, 0L, true, null, new p308oi.l() { // from class: Ua.q
                                    @Override // p308oi.l
                                    public final Object invoke(Object obj3) {
                                        X0.g colorBlob = (X0.g) obj3;
                                        kotlin.jvm.internal.l.g(colorBlob, "$this$colorBlob");
                                        colorBlob.d(colorBlob.t(), ((Number) C2453d.f22426a.get(10)).floatValue() + ((Number) c1231c2.d()).floatValue());
                                        colorBlob.b(0.6f, 0.3f, j11);
                                        Pair pair24 = pair23;
                                        colorBlob.a(((Number) pair24.getFirst()).floatValue(), ((Number) pair24.getSecond()).floatValue());
                                        return Unit.f62964a;
                                    }
                                }, null, 878);
                                return Unit.f62964a;
                            }
                        });
                    }
                };
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            C2076l.a(S0.l.b(iVarA, (p308oi.l) objA3), c6994qI, 0);
            f11 = 1.0f;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(c2548n, scale, rotation, f11, i10) { // from class: Ua.o

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C2548n f22467b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ C1231c f22468c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ C1231c f22469d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ float f22470e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(4609);
                    Pair pair2 = this.f22466a;
                    C2548n c2548n2 = this.f22467b;
                    C1231c c1231c = this.f22469d;
                    float f13 = this.f22470e;
                    B.a(pair2, c2548n2, this.f22468c, c1231c, f13, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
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
    public static final void b(final Pair pair, C2548n c2548n, final C1231c phaseShift, final C1231c amplitude, final float f10, int i10, final int i11, final float f11, float f12, final int i12, InterfaceC6988n interfaceC6988n, final int i13) {
        final float f13;
        C1231c c1231c;
        boolean z10;
        C1231c c1231c2;
        boolean z11;
        boolean zO;
        Object obj;
        final int i14;
        final float f14;
        final C2548n c2548n2 = c2548n;
        kotlin.jvm.internal.l.g(phaseShift, "phaseShift");
        kotlin.jvm.internal.l.g(amplitude, "amplitude");
        C6994q c6994qI = interfaceC6988n.i(-615166618);
        int i15 = i13 | (c6994qI.O(c2548n2) ? 32 : 16) | (c6994qI.C(phaseShift) ? 256 : 128) | (c6994qI.C(amplitude) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.d(f10) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) | 196608 | (c6994qI.e(i11) ? 1048576 : 524288) | (c6994qI.d(f11) ? 8388608 : 4194304) | 100663296 | (c6994qI.e(i12) ? 536870912 : 268435456);
        if ((306783377 & i15) == 306783376 && c6994qI.j()) {
            c6994qI.I();
            i14 = i10;
            f14 = f12;
        } else {
            m0 m0Var = (m0) c6994qI.y(Ta.T.f21236a);
            c6994qI.P(-854522723);
            Object objA = c6994qI.A();
            Object obj2 = InterfaceC6988n.a.f86081a;
            if (objA == obj2) {
                objA = C2547m.a();
                c6994qI.t(objA);
            }
            final V0.X x10 = (V0.X) objA;
            Object objD = J3.C.d(-854521205, c6994qI, false);
            if (objD == obj2) {
                Pair pair2 = new Pair(Float.valueOf(0.0f), new C2558y(C2558y.f23304b));
                Pair pair3 = new Pair(Float.valueOf(0.45f), new C2558y(C2558y.b(m0Var.f21345j, 0.1f)));
                Pair pair4 = new Pair(Float.valueOf(0.725f), new C2558y(C2558y.b(m0Var.f21340e, 0.1f)));
                Float fValueOf = Float.valueOf(0.9f);
                long j10 = m0Var.f21337b;
                objD = AbstractC2555v.a.h(new Pair[]{pair2, pair3, pair4, new Pair(fValueOf, new C2558y(C2558y.b(j10, 0.1f))), new Pair(Float.valueOf(1.0f), new C2558y(C2558y.b(j10, 0.3f)))}, 0.0f, 0.0f, 14);
                c6994qI.t(objD);
            }
            final AbstractC2555v abstractC2555v = (AbstractC2555v) objD;
            c6994qI.Y(false);
            c6994qI.P(-854511711);
            int i16 = 29360128 & i15;
            boolean zO2 = ((1879048192 & i15) == 536870912) | c6994qI.O(m0Var) | (i16 == 8388608);
            Object objA2 = c6994qI.A();
            if (zO2 || objA2 == obj2) {
                float f15 = i12 * 0.25f;
                float f16 = 0.5f * f15;
                float f17 = f15 * 0.2f;
                objA2 = AbstractC2555v.a.h(new Pair[]{new Pair(Float.valueOf(f11 - f15), new C2558y(C2558y.f23304b)), new Pair(Float.valueOf(f11 - f16), new C2558y(m0Var.f21336a)), new Pair(Float.valueOf(f11 - f17), new C2558y(C2558y.b(m0Var.f21345j, 0.4f))), new Pair(Float.valueOf(f11), new C2558y(C2558y.b(m0Var.f21349o, 0.3f))), new Pair(Float.valueOf(f11 + f17), new C2558y(C2558y.b(m0Var.l, 0.45f))), new Pair(Float.valueOf(f11 + f16), new C2558y(C2558y.b(m0Var.f21339d, 0.3f))), new Pair(Float.valueOf(f11 + f15), new C2558y(C2558y.f23310h))}, 0.0f, 0.0f, 14);
                c6994qI.t(objA2);
            }
            final AbstractC2555v abstractC2555v2 = (AbstractC2555v) objA2;
            c6994qI.Y(false);
            c6994qI.P(-854490182);
            boolean zO3 = c6994qI.O(m0Var);
            Object objA3 = c6994qI.A();
            if (zO3 || objA3 == obj2) {
                objA3 = AbstractC2555v.a.b(new Pair[]{new Pair(Float.valueOf(0.1f), new C2558y(C2558y.b(m0Var.f21341f, 0.2f))), new Pair(Float.valueOf(0.33f), new C2558y(C2558y.b(m0Var.l, 0.35f))), new Pair(Float.valueOf(0.625f), new C2558y(C2558y.b(m0Var.f21343h, 0.55f))), new Pair(Float.valueOf(0.85f), new C2558y(C2558y.b(m0Var.f21345j, 0.35f))), new Pair(Float.valueOf(1.0f), new C2558y(C2558y.b(m0Var.f21339d, 0.45f)))});
                c6994qI.t(objA3);
            }
            final AbstractC2555v abstractC2555v3 = (AbstractC2555v) objA3;
            c6994qI.Y(false);
            O0.i iVarD = C2062f1.d(O0.i.a.f14365a, 1.0f);
            c6994qI.P(-854478186);
            boolean z12 = (i15 & 112) == 32;
            Object objA4 = c6994qI.A();
            if (z12 || objA4 == obj2) {
                c2548n2 = c2548n;
                f13 = 0.9f;
                objA4 = new p308oi.l() { // from class: Ua.j
                    @Override // p308oi.l
                    public final Object invoke(Object obj3) {
                        V0.M graphicsLayer = (V0.M) obj3;
                        kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                        graphicsLayer.L(c2548n2);
                        graphicsLayer.r0(1.2f);
                        graphicsLayer.r(f13);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA4);
            } else {
                c2548n2 = c2548n;
                f13 = 0.9f;
            }
            c6994qI.Y(false);
            O0.i iVarA = V0.L.a(iVarD, (p308oi.l) objA4);
            c6994qI.P(-854472123);
            boolean zC = ((57344 & i15) == 16384) | (i16 == 8388608) | c6994qI.C(x10) | ((3670016 & i15) == 1048576);
            if ((i15 & 7168) != 2048) {
                c1231c = amplitude;
                if (!c6994qI.C(c1231c)) {
                    z10 = false;
                }
                boolean z13 = zC | z10;
                if ((i15 & 896) != 256) {
                    c1231c2 = phaseShift;
                    if (c6994qI.C(c1231c2)) {
                        z11 = false;
                    }
                    zO = z13 | z11 | c6994qI.O(abstractC2555v2) | c6994qI.O(abstractC2555v3);
                    Object objA5 = c6994qI.A();
                    if (!zO || objA5 == obj2) {
                        final C1231c c1231c3 = c1231c2;
                        final C1231c c1231c4 = c1231c;
                        obj = new p308oi.l() { // from class: Ua.k
                            @Override // p308oi.l
                            public final Object invoke(Object obj3) {
                                S0.f drawWithCache = (S0.f) obj3;
                                kotlin.jvm.internal.l.g(drawWithCache, "$this$drawWithCache");
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (drawWithCache.f18920a.c() & 4294967295L));
                                final X0.j jVar = new X0.j(0, 0, fIntBitsToFloat * f10, 0.0f, 30);
                                final float f18 = fIntBitsToFloat * f11;
                                final AbstractC2555v abstractC2555v4 = abstractC2555v2;
                                final AbstractC2555v abstractC2555v5 = abstractC2555v3;
                                final V0.X x11 = x10;
                                final int i17 = i11;
                                final C1231c c1231c5 = c1231c4;
                                final C1231c c1231c6 = c1231c3;
                                final AbstractC2555v abstractC2555v6 = abstractC2555v;
                                return drawWithCache.d(new p308oi.l() { // from class: Ua.p
                                    @Override // p308oi.l
                                    public final Object invoke(Object obj4) {
                                        X0.c onDrawWithContent = (X0.c) obj4;
                                        kotlin.jvm.internal.l.g(onDrawWithContent, "$this$onDrawWithContent");
                                        long jC = onDrawWithContent.c();
                                        float fFloatValue = ((Number) c1231c5.d()).floatValue();
                                        float fFloatValue2 = ((Number) c1231c6.d()).floatValue();
                                        V0.X path = x11;
                                        kotlin.jvm.internal.l.g(path, "path");
                                        float f19 = i17 * 3.1415927f;
                                        int i18 = (int) (jC >> 32);
                                        float fIntBitsToFloat2 = Float.intBitsToFloat(i18) / 30;
                                        path.reset();
                                        float fSin = ((float) Math.sin(fFloatValue2)) * fFloatValue;
                                        float f20 = f18;
                                        int i19 = (int) (jC & 4294967295L);
                                        path.J(0.0f, Math.max(0.0f, Math.min(fSin + f20, Float.intBitsToFloat(i19))));
                                        int i20 = 1;
                                        while (true) {
                                            float f21 = i20 * fIntBitsToFloat2;
                                            path.M(f21, Math.max(0.0f, Math.min((((float) Math.sin(((f21 / Float.intBitsToFloat(i18)) * f19) + fFloatValue2)) * fFloatValue) + f20, Float.intBitsToFloat(i19))));
                                            if (i20 == 30) {
                                                X0.e.J1(onDrawWithContent, abstractC2555v6, 0L, 0L, 0.0f, null, null, 0, 126);
                                                X0.e.J1(onDrawWithContent, abstractC2555v4, 0L, 0L, 0.8f, null, null, 3, 54);
                                                X0.e.A(onDrawWithContent, path, abstractC2555v5, 0.8f, jVar, null, 14, 16);
                                                return Unit.f62964a;
                                            }
                                            i20++;
                                        }
                                    }
                                });
                            }
                        };
                        c6994qI.t(obj);
                    } else {
                        obj = objA5;
                    }
                    c6994qI.Y(r8);
                    C2076l.a(S0.l.b(iVarA, (p308oi.l) obj), c6994qI, 0);
                    i14 = 30;
                    f14 = f13;
                } else {
                    c1231c2 = phaseShift;
                }
                z11 = true;
                zO = z13 | z11 | c6994qI.O(abstractC2555v2) | c6994qI.O(abstractC2555v3);
                Object objA6 = c6994qI.A();
                if (zO) {
                    final C1231c c1231c5 = c1231c2;
                    final C1231c c1231c6 = c1231c;
                    obj = new p308oi.l() { // from class: Ua.k
                        @Override // p308oi.l
                        public final Object invoke(Object obj3) {
                            S0.f drawWithCache = (S0.f) obj3;
                            kotlin.jvm.internal.l.g(drawWithCache, "$this$drawWithCache");
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (drawWithCache.f18920a.c() & 4294967295L));
                            final X0.j jVar = new X0.j(0, 0, fIntBitsToFloat * f10, 0.0f, 30);
                            final float f18 = fIntBitsToFloat * f11;
                            final AbstractC2555v abstractC2555v4 = abstractC2555v2;
                            final AbstractC2555v abstractC2555v5 = abstractC2555v3;
                            final V0.X x11 = x10;
                            final int i17 = i11;
                            final C1231c c1231c7 = c1231c6;
                            final C1231c c1231c8 = c1231c5;
                            final AbstractC2555v abstractC2555v6 = abstractC2555v;
                            return drawWithCache.d(new p308oi.l() { // from class: Ua.p
                                @Override // p308oi.l
                                public final Object invoke(Object obj4) {
                                    X0.c onDrawWithContent = (X0.c) obj4;
                                    kotlin.jvm.internal.l.g(onDrawWithContent, "$this$onDrawWithContent");
                                    long jC = onDrawWithContent.c();
                                    float fFloatValue = ((Number) c1231c7.d()).floatValue();
                                    float fFloatValue2 = ((Number) c1231c8.d()).floatValue();
                                    V0.X path = x11;
                                    kotlin.jvm.internal.l.g(path, "path");
                                    float f19 = i17 * 3.1415927f;
                                    int i18 = (int) (jC >> 32);
                                    float fIntBitsToFloat2 = Float.intBitsToFloat(i18) / 30;
                                    path.reset();
                                    float fSin = ((float) Math.sin(fFloatValue2)) * fFloatValue;
                                    float f20 = f18;
                                    int i19 = (int) (jC & 4294967295L);
                                    path.J(0.0f, Math.max(0.0f, Math.min(fSin + f20, Float.intBitsToFloat(i19))));
                                    int i20 = 1;
                                    while (true) {
                                        float f21 = i20 * fIntBitsToFloat2;
                                        path.M(f21, Math.max(0.0f, Math.min((((float) Math.sin(((f21 / Float.intBitsToFloat(i18)) * f19) + fFloatValue2)) * fFloatValue) + f20, Float.intBitsToFloat(i19))));
                                        if (i20 == 30) {
                                            X0.e.J1(onDrawWithContent, abstractC2555v6, 0L, 0L, 0.0f, null, null, 0, 126);
                                            X0.e.J1(onDrawWithContent, abstractC2555v4, 0L, 0L, 0.8f, null, null, 3, 54);
                                            X0.e.A(onDrawWithContent, path, abstractC2555v5, 0.8f, jVar, null, 14, 16);
                                            return Unit.f62964a;
                                        }
                                        i20++;
                                    }
                                }
                            });
                        }
                    };
                    c6994qI.t(obj);
                } else {
                    final C1231c c1231c7 = c1231c2;
                    final C1231c c1231c8 = c1231c;
                    obj = new p308oi.l() { // from class: Ua.k
                        @Override // p308oi.l
                        public final Object invoke(Object obj3) {
                            S0.f drawWithCache = (S0.f) obj3;
                            kotlin.jvm.internal.l.g(drawWithCache, "$this$drawWithCache");
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (drawWithCache.f18920a.c() & 4294967295L));
                            final X0.j jVar = new X0.j(0, 0, fIntBitsToFloat * f10, 0.0f, 30);
                            final float f18 = fIntBitsToFloat * f11;
                            final AbstractC2555v abstractC2555v4 = abstractC2555v2;
                            final AbstractC2555v abstractC2555v5 = abstractC2555v3;
                            final V0.X x11 = x10;
                            final int i17 = i11;
                            final C1231c c1231c9 = c1231c8;
                            final C1231c c1231c10 = c1231c7;
                            final AbstractC2555v abstractC2555v6 = abstractC2555v;
                            return drawWithCache.d(new p308oi.l() { // from class: Ua.p
                                @Override // p308oi.l
                                public final Object invoke(Object obj4) {
                                    X0.c onDrawWithContent = (X0.c) obj4;
                                    kotlin.jvm.internal.l.g(onDrawWithContent, "$this$onDrawWithContent");
                                    long jC = onDrawWithContent.c();
                                    float fFloatValue = ((Number) c1231c9.d()).floatValue();
                                    float fFloatValue2 = ((Number) c1231c10.d()).floatValue();
                                    V0.X path = x11;
                                    kotlin.jvm.internal.l.g(path, "path");
                                    float f19 = i17 * 3.1415927f;
                                    int i18 = (int) (jC >> 32);
                                    float fIntBitsToFloat2 = Float.intBitsToFloat(i18) / 30;
                                    path.reset();
                                    float fSin = ((float) Math.sin(fFloatValue2)) * fFloatValue;
                                    float f20 = f18;
                                    int i19 = (int) (jC & 4294967295L);
                                    path.J(0.0f, Math.max(0.0f, Math.min(fSin + f20, Float.intBitsToFloat(i19))));
                                    int i20 = 1;
                                    while (true) {
                                        float f21 = i20 * fIntBitsToFloat2;
                                        path.M(f21, Math.max(0.0f, Math.min((((float) Math.sin(((f21 / Float.intBitsToFloat(i18)) * f19) + fFloatValue2)) * fFloatValue) + f20, Float.intBitsToFloat(i19))));
                                        if (i20 == 30) {
                                            X0.e.J1(onDrawWithContent, abstractC2555v6, 0L, 0L, 0.0f, null, null, 0, 126);
                                            X0.e.J1(onDrawWithContent, abstractC2555v4, 0L, 0L, 0.8f, null, null, 3, 54);
                                            X0.e.A(onDrawWithContent, path, abstractC2555v5, 0.8f, jVar, null, 14, 16);
                                            return Unit.f62964a;
                                        }
                                        i20++;
                                    }
                                }
                            });
                        }
                    };
                    c6994qI.t(obj);
                }
                c6994qI.Y(r8);
                C2076l.a(S0.l.b(iVarA, (p308oi.l) obj), c6994qI, 0);
                i14 = 30;
                f14 = f13;
            } else {
                c1231c = amplitude;
            }
            z10 = true;
            boolean z14 = zC | z10;
            if ((i15 & 896) != 256) {
                c1231c2 = phaseShift;
                if (c6994qI.C(c1231c2)) {
                    z11 = false;
                }
                zO = z14 | z11 | c6994qI.O(abstractC2555v2) | c6994qI.O(abstractC2555v3);
                Object objA7 = c6994qI.A();
                if (zO) {
                    final C1231c c1231c9 = c1231c2;
                    final C1231c c1231c10 = c1231c;
                    obj = new p308oi.l() { // from class: Ua.k
                        @Override // p308oi.l
                        public final Object invoke(Object obj3) {
                            S0.f drawWithCache = (S0.f) obj3;
                            kotlin.jvm.internal.l.g(drawWithCache, "$this$drawWithCache");
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (drawWithCache.f18920a.c() & 4294967295L));
                            final X0.j jVar = new X0.j(0, 0, fIntBitsToFloat * f10, 0.0f, 30);
                            final float f18 = fIntBitsToFloat * f11;
                            final AbstractC2555v abstractC2555v4 = abstractC2555v2;
                            final AbstractC2555v abstractC2555v5 = abstractC2555v3;
                            final V0.X x11 = x10;
                            final int i17 = i11;
                            final C1231c c1231c11 = c1231c10;
                            final C1231c c1231c12 = c1231c9;
                            final AbstractC2555v abstractC2555v6 = abstractC2555v;
                            return drawWithCache.d(new p308oi.l() { // from class: Ua.p
                                @Override // p308oi.l
                                public final Object invoke(Object obj4) {
                                    X0.c onDrawWithContent = (X0.c) obj4;
                                    kotlin.jvm.internal.l.g(onDrawWithContent, "$this$onDrawWithContent");
                                    long jC = onDrawWithContent.c();
                                    float fFloatValue = ((Number) c1231c11.d()).floatValue();
                                    float fFloatValue2 = ((Number) c1231c12.d()).floatValue();
                                    V0.X path = x11;
                                    kotlin.jvm.internal.l.g(path, "path");
                                    float f19 = i17 * 3.1415927f;
                                    int i18 = (int) (jC >> 32);
                                    float fIntBitsToFloat2 = Float.intBitsToFloat(i18) / 30;
                                    path.reset();
                                    float fSin = ((float) Math.sin(fFloatValue2)) * fFloatValue;
                                    float f20 = f18;
                                    int i19 = (int) (jC & 4294967295L);
                                    path.J(0.0f, Math.max(0.0f, Math.min(fSin + f20, Float.intBitsToFloat(i19))));
                                    int i20 = 1;
                                    while (true) {
                                        float f21 = i20 * fIntBitsToFloat2;
                                        path.M(f21, Math.max(0.0f, Math.min((((float) Math.sin(((f21 / Float.intBitsToFloat(i18)) * f19) + fFloatValue2)) * fFloatValue) + f20, Float.intBitsToFloat(i19))));
                                        if (i20 == 30) {
                                            X0.e.J1(onDrawWithContent, abstractC2555v6, 0L, 0L, 0.0f, null, null, 0, 126);
                                            X0.e.J1(onDrawWithContent, abstractC2555v4, 0L, 0L, 0.8f, null, null, 3, 54);
                                            X0.e.A(onDrawWithContent, path, abstractC2555v5, 0.8f, jVar, null, 14, 16);
                                            return Unit.f62964a;
                                        }
                                        i20++;
                                    }
                                }
                            });
                        }
                    };
                    c6994qI.t(obj);
                } else {
                    final C1231c c1231c11 = c1231c2;
                    final C1231c c1231c12 = c1231c;
                    obj = new p308oi.l() { // from class: Ua.k
                        @Override // p308oi.l
                        public final Object invoke(Object obj3) {
                            S0.f drawWithCache = (S0.f) obj3;
                            kotlin.jvm.internal.l.g(drawWithCache, "$this$drawWithCache");
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (drawWithCache.f18920a.c() & 4294967295L));
                            final X0.j jVar = new X0.j(0, 0, fIntBitsToFloat * f10, 0.0f, 30);
                            final float f18 = fIntBitsToFloat * f11;
                            final AbstractC2555v abstractC2555v4 = abstractC2555v2;
                            final AbstractC2555v abstractC2555v5 = abstractC2555v3;
                            final V0.X x11 = x10;
                            final int i17 = i11;
                            final C1231c c1231c13 = c1231c12;
                            final C1231c c1231c14 = c1231c11;
                            final AbstractC2555v abstractC2555v6 = abstractC2555v;
                            return drawWithCache.d(new p308oi.l() { // from class: Ua.p
                                @Override // p308oi.l
                                public final Object invoke(Object obj4) {
                                    X0.c onDrawWithContent = (X0.c) obj4;
                                    kotlin.jvm.internal.l.g(onDrawWithContent, "$this$onDrawWithContent");
                                    long jC = onDrawWithContent.c();
                                    float fFloatValue = ((Number) c1231c13.d()).floatValue();
                                    float fFloatValue2 = ((Number) c1231c14.d()).floatValue();
                                    V0.X path = x11;
                                    kotlin.jvm.internal.l.g(path, "path");
                                    float f19 = i17 * 3.1415927f;
                                    int i18 = (int) (jC >> 32);
                                    float fIntBitsToFloat2 = Float.intBitsToFloat(i18) / 30;
                                    path.reset();
                                    float fSin = ((float) Math.sin(fFloatValue2)) * fFloatValue;
                                    float f20 = f18;
                                    int i19 = (int) (jC & 4294967295L);
                                    path.J(0.0f, Math.max(0.0f, Math.min(fSin + f20, Float.intBitsToFloat(i19))));
                                    int i20 = 1;
                                    while (true) {
                                        float f21 = i20 * fIntBitsToFloat2;
                                        path.M(f21, Math.max(0.0f, Math.min((((float) Math.sin(((f21 / Float.intBitsToFloat(i18)) * f19) + fFloatValue2)) * fFloatValue) + f20, Float.intBitsToFloat(i19))));
                                        if (i20 == 30) {
                                            X0.e.J1(onDrawWithContent, abstractC2555v6, 0L, 0L, 0.0f, null, null, 0, 126);
                                            X0.e.J1(onDrawWithContent, abstractC2555v4, 0L, 0L, 0.8f, null, null, 3, 54);
                                            X0.e.A(onDrawWithContent, path, abstractC2555v5, 0.8f, jVar, null, 14, 16);
                                            return Unit.f62964a;
                                        }
                                        i20++;
                                    }
                                }
                            });
                        }
                    };
                    c6994qI.t(obj);
                }
                c6994qI.Y(r8);
                C2076l.a(S0.l.b(iVarA, (p308oi.l) obj), c6994qI, 0);
                i14 = 30;
                f14 = f13;
            } else {
                c1231c2 = phaseShift;
            }
            z11 = true;
            zO = z14 | z11 | c6994qI.O(abstractC2555v2) | c6994qI.O(abstractC2555v3);
            Object objA8 = c6994qI.A();
            if (zO) {
                final C1231c c1231c13 = c1231c2;
                final C1231c c1231c14 = c1231c;
                obj = new p308oi.l() { // from class: Ua.k
                    @Override // p308oi.l
                    public final Object invoke(Object obj3) {
                        S0.f drawWithCache = (S0.f) obj3;
                        kotlin.jvm.internal.l.g(drawWithCache, "$this$drawWithCache");
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawWithCache.f18920a.c() & 4294967295L));
                        final X0.j jVar = new X0.j(0, 0, fIntBitsToFloat * f10, 0.0f, 30);
                        final float f18 = fIntBitsToFloat * f11;
                        final AbstractC2555v abstractC2555v4 = abstractC2555v2;
                        final AbstractC2555v abstractC2555v5 = abstractC2555v3;
                        final V0.X x11 = x10;
                        final int i17 = i11;
                        final C1231c c1231c15 = c1231c14;
                        final C1231c c1231c16 = c1231c13;
                        final AbstractC2555v abstractC2555v6 = abstractC2555v;
                        return drawWithCache.d(new p308oi.l() { // from class: Ua.p
                            @Override // p308oi.l
                            public final Object invoke(Object obj4) {
                                X0.c onDrawWithContent = (X0.c) obj4;
                                kotlin.jvm.internal.l.g(onDrawWithContent, "$this$onDrawWithContent");
                                long jC = onDrawWithContent.c();
                                float fFloatValue = ((Number) c1231c15.d()).floatValue();
                                float fFloatValue2 = ((Number) c1231c16.d()).floatValue();
                                V0.X path = x11;
                                kotlin.jvm.internal.l.g(path, "path");
                                float f19 = i17 * 3.1415927f;
                                int i18 = (int) (jC >> 32);
                                float fIntBitsToFloat2 = Float.intBitsToFloat(i18) / 30;
                                path.reset();
                                float fSin = ((float) Math.sin(fFloatValue2)) * fFloatValue;
                                float f20 = f18;
                                int i19 = (int) (jC & 4294967295L);
                                path.J(0.0f, Math.max(0.0f, Math.min(fSin + f20, Float.intBitsToFloat(i19))));
                                int i20 = 1;
                                while (true) {
                                    float f21 = i20 * fIntBitsToFloat2;
                                    path.M(f21, Math.max(0.0f, Math.min((((float) Math.sin(((f21 / Float.intBitsToFloat(i18)) * f19) + fFloatValue2)) * fFloatValue) + f20, Float.intBitsToFloat(i19))));
                                    if (i20 == 30) {
                                        X0.e.J1(onDrawWithContent, abstractC2555v6, 0L, 0L, 0.0f, null, null, 0, 126);
                                        X0.e.J1(onDrawWithContent, abstractC2555v4, 0L, 0L, 0.8f, null, null, 3, 54);
                                        X0.e.A(onDrawWithContent, path, abstractC2555v5, 0.8f, jVar, null, 14, 16);
                                        return Unit.f62964a;
                                    }
                                    i20++;
                                }
                            }
                        });
                    }
                };
                c6994qI.t(obj);
            } else {
                final C1231c c1231c15 = c1231c2;
                final C1231c c1231c16 = c1231c;
                obj = new p308oi.l() { // from class: Ua.k
                    @Override // p308oi.l
                    public final Object invoke(Object obj3) {
                        S0.f drawWithCache = (S0.f) obj3;
                        kotlin.jvm.internal.l.g(drawWithCache, "$this$drawWithCache");
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawWithCache.f18920a.c() & 4294967295L));
                        final X0.j jVar = new X0.j(0, 0, fIntBitsToFloat * f10, 0.0f, 30);
                        final float f18 = fIntBitsToFloat * f11;
                        final AbstractC2555v abstractC2555v4 = abstractC2555v2;
                        final AbstractC2555v abstractC2555v5 = abstractC2555v3;
                        final V0.X x11 = x10;
                        final int i17 = i11;
                        final C1231c c1231c17 = c1231c16;
                        final C1231c c1231c18 = c1231c15;
                        final AbstractC2555v abstractC2555v6 = abstractC2555v;
                        return drawWithCache.d(new p308oi.l() { // from class: Ua.p
                            @Override // p308oi.l
                            public final Object invoke(Object obj4) {
                                X0.c onDrawWithContent = (X0.c) obj4;
                                kotlin.jvm.internal.l.g(onDrawWithContent, "$this$onDrawWithContent");
                                long jC = onDrawWithContent.c();
                                float fFloatValue = ((Number) c1231c17.d()).floatValue();
                                float fFloatValue2 = ((Number) c1231c18.d()).floatValue();
                                V0.X path = x11;
                                kotlin.jvm.internal.l.g(path, "path");
                                float f19 = i17 * 3.1415927f;
                                int i18 = (int) (jC >> 32);
                                float fIntBitsToFloat2 = Float.intBitsToFloat(i18) / 30;
                                path.reset();
                                float fSin = ((float) Math.sin(fFloatValue2)) * fFloatValue;
                                float f20 = f18;
                                int i19 = (int) (jC & 4294967295L);
                                path.J(0.0f, Math.max(0.0f, Math.min(fSin + f20, Float.intBitsToFloat(i19))));
                                int i20 = 1;
                                while (true) {
                                    float f21 = i20 * fIntBitsToFloat2;
                                    path.M(f21, Math.max(0.0f, Math.min((((float) Math.sin(((f21 / Float.intBitsToFloat(i18)) * f19) + fFloatValue2)) * fFloatValue) + f20, Float.intBitsToFloat(i19))));
                                    if (i20 == 30) {
                                        X0.e.J1(onDrawWithContent, abstractC2555v6, 0L, 0L, 0.0f, null, null, 0, 126);
                                        X0.e.J1(onDrawWithContent, abstractC2555v4, 0L, 0L, 0.8f, null, null, 3, 54);
                                        X0.e.A(onDrawWithContent, path, abstractC2555v5, 0.8f, jVar, null, 14, 16);
                                        return Unit.f62964a;
                                    }
                                    i20++;
                                }
                            }
                        });
                    }
                };
                c6994qI.t(obj);
            }
            c6994qI.Y(r8);
            C2076l.a(S0.l.b(iVarA, (p308oi.l) obj), c6994qI, 0);
            i14 = 30;
            f14 = f13;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(c2548n2, phaseShift, amplitude, f10, i14, i11, f11, f14, i12, i13) { // from class: Ua.l

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C2548n f22451b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ C1231c f22452c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ C1231c f22453d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ float f22454e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ int f22455f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ int f22456g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ float f22457h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ float f22458j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ int f22459k;

                @Override // p308oi.p
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(4609);
                    Pair pair5 = this.f22450a;
                    C2548n c2548n3 = this.f22451b;
                    float f18 = this.f22458j;
                    int i17 = this.f22459k;
                    B.b(pair5, c2548n3, this.f22452c, this.f22453d, this.f22454e, this.f22455f, this.f22456g, this.f22457h, f18, i17, (InterfaceC6988n) obj3, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(Pair<O1.f, O1.f> pair, C2388m params, InterfaceC6988n interfaceC6988n, int i10) {
        Pair<O1.f, O1.f> pair2;
        kotlin.jvm.internal.l.g(params, "params");
        C6994q c6994qI = interfaceC6988n.i(1963643105);
        int i11 = (c6994qI.O(pair) ? 4 : 2) | i10 | (c6994qI.O(params) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            pair2 = pair;
        } else {
            c6994qI.P(553880638);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C1235e.a(1.0f);
                c6994qI.t(objA);
            }
            C1231c c1231c = (C1231c) objA;
            Object objD = J3.C.d(553882142, c6994qI, false);
            if (objD == c0912a) {
                objD = C1235e.a(0.0f);
                c6994qI.t(objD);
            }
            C1231c c1231c2 = (C1231c) objD;
            c6994qI.Y(false);
            C2393s.f21386a.getClass();
            InterfaceC7000t0 interfaceC7000t0C = C4.f.c(C2393s.f21393h, c6994qI);
            boolean z10 = p042bi.n.q0(new EnumC2380e[]{EnumC2380e.PRE_INPUT_INPUT, EnumC2380e.GENERATION}).contains(((C2376a) interfaceC7000t0C.getValue()).f21256a) && ((C2376a) interfaceC7000t0C.getValue()).f21257b == EnumC2378c.RUNNING;
            Boolean boolValueOf = Boolean.valueOf(z10);
            c6994qI.P(553895327);
            boolean zC = c6994qI.c(z10) | c6994qI.C(c1231c) | c6994qI.C(c1231c2);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                objA2 = new a(z10, c1231c, c1231c2, null);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            p506z0.V.g(boolValueOf, (p308oi.p) objA2, c6994qI);
            pair2 = pair;
            a(pair2, params.f21335a, c1231c, c1231c2, 0.0f, c6994qI, (i11 & 14) | 4608);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2458i(i10, 0, pair2, params);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(Pair<O1.f, O1.f> pair, C2392q c2392q, InterfaceC6988n interfaceC6988n, int i10) {
        C1231c c1231c;
        C2392q params = c2392q;
        kotlin.jvm.internal.l.g(params, "params");
        C6994q c6994qI = interfaceC6988n.i(-1089635479);
        int i11 = (c6994qI.O(pair) ? 4 : 2) | i10 | (c6994qI.O(params) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            params = params;
        } else {
            c6994qI.P(718416435);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C1235e.a(Float.valueOf(params.f21369a.f76974a).floatValue());
                c6994qI.t(objA);
            }
            C1231c c1231c2 = (C1231c) objA;
            Object objD = J3.C.d(718418778, c6994qI, false);
            if (objD == c0912a) {
                objD = C1235e.a(0.0f);
                c6994qI.t(objD);
            }
            C1231c c1231c3 = (C1231c) objD;
            c6994qI.Y(false);
            C2393s.f21386a.getClass();
            InterfaceC7000t0 interfaceC7000t0C = C4.f.c(C2393s.f21393h, c6994qI);
            boolean z10 = ((C2376a) interfaceC7000t0C.getValue()).f21256a == EnumC2380e.IDLE && ((C2376a) interfaceC7000t0C.getValue()).f21257b == EnumC2378c.RUNNING;
            Boolean boolValueOf = Boolean.valueOf(z10);
            c6994qI.P(718430248);
            boolean zC = c6994qI.c(z10) | c6994qI.C(c1231c2) | ((i11 & 112) == 32) | c6994qI.C(c1231c3);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                c1231c = c1231c2;
                b bVar = new b(z10, c1231c, params, c1231c3, null);
                c6994qI.t(bVar);
                objA2 = bVar;
            } else {
                c1231c = c1231c2;
            }
            c6994qI.Y(false);
            p506z0.V.g(boolValueOf, (p308oi.p) objA2, c6994qI);
            b(pair, params.f21374f, c1231c3, c1231c, params.f21371c, 0, params.f21370b, params.f21372d, 0.0f, (int) params.f21373e, c6994qI, (i11 & 14) | 4608);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2457h(i10, 0, pair, params);
        }
    }
}
