package Ua;

import F7.C1124c;
import I.A0;
import I.C1231c;
import I.C1235e;
import I.C1255o;
import I.C1273x0;
import I.E0;
import Ta.C2376a;
import Ta.C2393s;
import Ta.EnumC2378c;
import Ta.EnumC2380e;
import Ta.m0;
import V0.C2558y;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.DisplayMetrics;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.g0;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.playback.BR;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.C6994q;
import p506z0.C7012z0;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6995q0;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class F {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderFallbackBackgroundKt$MetalShaderFallbackShader$1$1", f = "MetalShaderFallbackBackground.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f22278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC6995q0 f22279b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, InterfaceC6995q0 interfaceC6995q0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f22278a = i10;
            this.f22279b = interfaceC6995q0;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f22278a, this.f22279b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            int i10 = this.f22278a;
            this.f22279b.o(i10 / ((i10 * 2.0f) + i10));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderFallbackBackgroundKt$MetalShaderFallbackShader$2$1", f = "MetalShaderFallbackBackground.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC6995q0 f22280a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC6995q0 f22281b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f22282c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f22283d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC6995q0 interfaceC6995q0, InterfaceC6995q0 interfaceC6995q1, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, Continuation continuation) {
            super(2, continuation);
            this.f22280a = interfaceC6995q0;
            this.f22281b = interfaceC6995q1;
            this.f22282c = interfaceC7000t0;
            this.f22283d = interfaceC7000t1;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f22280a, this.f22281b, this.f22282c, this.f22283d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            InterfaceC7000t0 interfaceC7000t0 = this.f22282c;
            com.apple.android.music.collection.mediaapi.viewmodel.j jVar = (com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0.getValue();
            com.apple.android.music.collection.mediaapi.viewmodel.j jVar2 = com.apple.android.music.collection.mediaapi.viewmodel.j.INPUT;
            float f10 = 1.6f;
            float f11 = 2.35f;
            InterfaceC6995q0 interfaceC6995q0 = this.f22281b;
            InterfaceC6995q0 interfaceC6995q1 = this.f22280a;
            if (jVar == jVar2) {
                float fIntValue = ((Number) this.f22283d.getValue()).intValue();
                interfaceC6995q1.o((4.65f * fIntValue) + 2.35f);
                interfaceC6995q0.o((fIntValue * 0.39999998f) + 1.6f);
            } else {
                com.apple.android.music.collection.mediaapi.viewmodel.j jVar3 = (com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0.getValue();
                int[] iArr = g.f22307b;
                int i10 = iArr[jVar3.ordinal()];
                if (i10 == 1) {
                    f11 = 1.3f;
                } else if (i10 == 2) {
                    f11 = 2.0f;
                } else if (i10 != 3) {
                    f11 = 5.0f;
                }
                interfaceC6995q1.o(f11);
                int i11 = iArr[((com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0.getValue()).ordinal()];
                if (i11 == 1) {
                    f10 = 2.0f;
                } else if (i11 == 2) {
                    f10 = 1.4f;
                } else if (i11 != 3) {
                    f10 = 1.7f;
                }
                interfaceC6995q0.o(f10);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderFallbackBackgroundKt$MetalShaderFallbackShader$3$1", f = "MetalShaderFallbackBackground.kt", l = {98, 106}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f22285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C1231c<Float, C1255o> f22286c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C1231c c1231c, Continuation continuation, boolean z10) {
            super(2, continuation);
            this.f22285b = z10;
            this.f22286c = c1231c;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f22286c, continuation, this.f22285b);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0048, code lost:
        
            if (I.C1231c.c(r10.f22286c, r5, r6, null, r10, 12) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0054, code lost:
        
            if (r10.f22286c.f(r10) == r0) goto L17;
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
                int r1 = r10.f22284a
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L1c
                if (r1 == r2) goto L18
                if (r1 != r3) goto L10
                p020ai.r.b(r11)
                goto L57
            L10:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L18:
                p020ai.r.b(r11)
                goto L59
            L1c:
                p020ai.r.b(r11)
                boolean r11 = r10.f22285b
                if (r11 == 0) goto L4b
                java.lang.Float r5 = new java.lang.Float
                r11 = 1067030938(0x3f99999a, float:1.2)
                r5.<init>(r11)
                I.C r11 = I.D.f6597d
                r1 = 75000(0x124f8, float:1.05097E-40)
                r4 = 0
                I.R0 r11 = I.C1251m.f(r1, r4, r11, r3)
                I.h0 r1 = I.EnumC1242h0.Reverse
                r3 = 4
                I.M r6 = I.C1251m.a(r11, r1, r3)
                r10.f22284a = r2
                r7 = 0
                r9 = 12
                I.c<java.lang.Float, I.o> r4 = r10.f22286c
                r8 = r10
                java.lang.Object r10 = I.C1231c.c(r4, r5, r6, r7, r8, r9)
                if (r10 != r0) goto L59
                goto L56
            L4b:
                r8 = r10
                r8.f22284a = r3
                I.c<java.lang.Float, I.o> r10 = r8.f22286c
                java.lang.Object r10 = r10.f(r8)
                if (r10 != r0) goto L57
            L56:
                return r0
            L57:
                kotlin.Unit r10 = kotlin.Unit.f62964a
            L59:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: Ua.F.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderFallbackBackgroundKt$MetalShaderFallbackShader$4$1", f = "MetalShaderFallbackBackground.kt", l = {126, 144}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public kotlin.jvm.internal.E f22287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22288b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22289c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f22290d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f22291e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ InterfaceC6995q0 f22292f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ InterfaceC6995q0 f22293g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f22294h;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f22295a;

            static {
                int[] iArr = new int[EnumC2454e.values().length];
                try {
                    iArr[EnumC2454e.FULL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC2454e.REDUCED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC2454e.STATIC.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f22295a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z10, InterfaceC7000t0 interfaceC7000t0, InterfaceC6995q0 interfaceC6995q0, InterfaceC6995q0 interfaceC6995q1, InterfaceC7000t0 interfaceC7000t1, Continuation continuation) {
            super(2, continuation);
            this.f22290d = z10;
            this.f22291e = interfaceC7000t0;
            this.f22292f = interfaceC6995q0;
            this.f22293g = interfaceC6995q1;
            this.f22294h = interfaceC7000t1;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            InterfaceC7000t0 interfaceC7000t0 = this.f22294h;
            return new d(this.f22290d, this.f22291e, this.f22292f, this.f22293g, interfaceC7000t0, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0045  */
        /* JADX WARN: Code duplicated, block: B:25:0x0054  */
        /* JADX WARN: Code duplicated, block: B:28:0x0061  */
        /* JADX WARN: Code duplicated, block: B:31:0x0079  */
        /* JADX WARN: Code duplicated, block: B:33:0x007e  */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x008b, code lost:
        
            if (Nj.S.b(1000 / ((long) r6), r10) == r0) goto L36;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x008b -> B:7:0x0011). Please report as a decompilation issue!!! */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f22289c
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L23
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.jvm.internal.E r1 = r10.f22287a
                p020ai.r.b(r11)
            L11:
                r5 = r1
                goto L33
            L13:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1b:
                int r1 = r10.f22288b
                kotlin.jvm.internal.E r4 = r10.f22287a
                p020ai.r.b(r11)
                goto L7b
            L23:
                p020ai.r.b(r11)
                boolean r11 = r10.f22290d
                if (r11 != 0) goto L2d
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
            L2d:
                kotlin.jvm.internal.E r11 = new kotlin.jvm.internal.E
                r11.<init>()
                r5 = r11
            L33:
                z0.t0 r11 = r10.f22291e
                java.lang.Object r1 = r11.getValue()
                Ua.e r1 = (Ua.EnumC2454e) r1
                int[] r4 = Ua.F.d.a.f22295a
                int r1 = r1.ordinal()
                r1 = r4[r1]
                if (r1 == r3) goto L54
                r4 = 24
                if (r1 == r2) goto L4c
                r6 = 3
                if (r1 != r6) goto L4e
            L4c:
                r6 = r4
                goto L57
            L4e:
                ai.n r10 = new ai.n
                r10.<init>()
                throw r10
            L54:
                r4 = 60
                goto L4c
            L57:
                java.lang.Object r11 = r11.getValue()
                Ua.e r11 = (Ua.EnumC2454e) r11
                Ua.e r1 = Ua.EnumC2454e.STATIC
                if (r11 == r1) goto L7e
                Ua.G r4 = new Ua.G
                z0.t0 r9 = r10.f22294h
                z0.q0 r7 = r10.f22292f
                z0.q0 r8 = r10.f22293g
                r4.<init>()
                r10.f22287a = r5
                r10.f22288b = r6
                r10.f22289c = r3
                java.lang.Object r11 = p506z0.C6987m0.b(r4, r10)
                if (r11 != r0) goto L79
                goto L8d
            L79:
                r4 = r5
                r1 = r6
            L7b:
                r6 = r1
                r1 = r4
                goto L7f
            L7e:
                r1 = r5
            L7f:
                r4 = 1000(0x3e8, double:4.94E-321)
                long r6 = (long) r6
                long r4 = r4 / r6
                r10.f22287a = r1
                r10.f22289c = r2
                java.lang.Object r11 = Nj.S.b(r4, r10)
                if (r11 != r0) goto L11
            L8d:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: Ua.F.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderFallbackBackgroundKt$MetalShaderFallbackShader$5$1", f = "MetalShaderFallbackBackground.kt", l = {BR.heroImageUrl, 192}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public kotlin.jvm.internal.E f22296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22297b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22298c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f22299d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f22300e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ InterfaceC6995q0 f22301f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ InterfaceC6995q0 f22302g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f22303h;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f22304a;

            static {
                int[] iArr = new int[EnumC2454e.values().length];
                try {
                    iArr[EnumC2454e.FULL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC2454e.REDUCED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC2454e.STATIC.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f22304a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z10, InterfaceC7000t0 interfaceC7000t0, InterfaceC6995q0 interfaceC6995q0, InterfaceC6995q0 interfaceC6995q1, InterfaceC7000t0 interfaceC7000t1, Continuation continuation) {
            super(2, continuation);
            this.f22299d = z10;
            this.f22300e = interfaceC7000t0;
            this.f22301f = interfaceC6995q0;
            this.f22302g = interfaceC6995q1;
            this.f22303h = interfaceC7000t1;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            InterfaceC7000t0 interfaceC7000t0 = this.f22303h;
            return new e(this.f22299d, this.f22300e, this.f22301f, this.f22302g, interfaceC7000t0, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0045  */
        /* JADX WARN: Code duplicated, block: B:25:0x0054  */
        /* JADX WARN: Code duplicated, block: B:28:0x0061  */
        /* JADX WARN: Code duplicated, block: B:31:0x0079  */
        /* JADX WARN: Code duplicated, block: B:33:0x007e  */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x008b, code lost:
        
            if (Nj.S.b(1000 / ((long) r6), r10) == r0) goto L36;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x008b -> B:7:0x0011). Please report as a decompilation issue!!! */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f22298c
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L23
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.jvm.internal.E r1 = r10.f22296a
                p020ai.r.b(r11)
            L11:
                r5 = r1
                goto L33
            L13:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1b:
                int r1 = r10.f22297b
                kotlin.jvm.internal.E r4 = r10.f22296a
                p020ai.r.b(r11)
                goto L7b
            L23:
                p020ai.r.b(r11)
                boolean r11 = r10.f22299d
                if (r11 != 0) goto L2d
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
            L2d:
                kotlin.jvm.internal.E r11 = new kotlin.jvm.internal.E
                r11.<init>()
                r5 = r11
            L33:
                z0.t0 r11 = r10.f22300e
                java.lang.Object r1 = r11.getValue()
                Ua.e r1 = (Ua.EnumC2454e) r1
                int[] r4 = Ua.F.e.a.f22304a
                int r1 = r1.ordinal()
                r1 = r4[r1]
                if (r1 == r3) goto L54
                r4 = 24
                if (r1 == r2) goto L4c
                r6 = 3
                if (r1 != r6) goto L4e
            L4c:
                r6 = r4
                goto L57
            L4e:
                ai.n r10 = new ai.n
                r10.<init>()
                throw r10
            L54:
                r4 = 60
                goto L4c
            L57:
                java.lang.Object r11 = r11.getValue()
                Ua.e r11 = (Ua.EnumC2454e) r11
                Ua.e r1 = Ua.EnumC2454e.STATIC
                if (r11 == r1) goto L7e
                Ua.H r4 = new Ua.H
                z0.t0 r9 = r10.f22303h
                z0.q0 r7 = r10.f22301f
                z0.q0 r8 = r10.f22302g
                r4.<init>()
                r10.f22296a = r5
                r10.f22297b = r6
                r10.f22298c = r3
                java.lang.Object r11 = p506z0.C6987m0.b(r4, r10)
                if (r11 != r0) goto L79
                goto L8d
            L79:
                r4 = r5
                r1 = r6
            L7b:
                r6 = r1
                r1 = r4
                goto L7f
            L7e:
                r1 = r5
            L7f:
                r4 = 1000(0x3e8, double:4.94E-321)
                long r6 = (long) r6
                long r4 = r4 / r6
                r10.f22296a = r1
                r10.f22298c = r2
                java.lang.Object r11 = Nj.S.b(r4, r10)
                if (r11 != r0) goto L11
            L8d:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: Ua.F.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p308oi.a<C2558y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ m0 f22305a;

        public f(m0 m0Var) {
            this.f22305a = m0Var;
        }

        @Override // p308oi.a
        public final C2558y invoke() {
            return new C2558y(this.f22305a.f21336a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f22307b;

        static {
            int[] iArr = new int[EnumC2380e.values().length];
            try {
                iArr[EnumC2380e.GENERATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2380e.TRACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2380e.PRE_INPUT_INPUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC2380e.IDLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f22306a = iArr;
            int[] iArr2 = new int[com.apple.android.music.collection.mediaapi.viewmodel.j.values().length];
            try {
                iArr2[com.apple.android.music.collection.mediaapi.viewmodel.j.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[com.apple.android.music.collection.mediaapi.viewmodel.j.PRE_INPUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[com.apple.android.music.collection.mediaapi.viewmodel.j.INPUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            f22307b = iArr2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(InterfaceC6988n interfaceC6988n, int i10) {
        Object bVar;
        InterfaceC6995q0 interfaceC6995q0;
        InterfaceC6995q0 interfaceC6995q1;
        boolean z10;
        EnumC2454e enumC2454e;
        Object dVar;
        InterfaceC7000t0 interfaceC7000t0;
        boolean z11;
        InterfaceC6995q0 interfaceC6995q2;
        InterfaceC6995q0 interfaceC6995q3;
        Object eVar;
        float f10;
        float f11;
        C6994q c6994qI = interfaceC6988n.i(199180982);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            m0 m0Var = (m0) c6994qI.y(Ta.T.f21236a);
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            int iMax = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
            g0 g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            PlaylistEditViewModel playlistEditViewModel = (PlaylistEditViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(PlaylistEditViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            InterfaceC7000t0 interfaceC7000t0C = C4.f.c(playlistEditViewModel.getEditState(), c6994qI);
            InterfaceC7000t0 interfaceC7000t0C2 = C4.f.c(playlistEditViewModel.getTypingSpeed(), c6994qI);
            InterfaceC7000t0 interfaceC7000t0C3 = C4.f.c(playlistEditViewModel.getCpuLoadState(), c6994qI);
            C2393s.f21386a.getClass();
            InterfaceC7000t0 interfaceC7000t0C4 = C4.f.c(C2393s.f21393h, c6994qI);
            EnumC2380e enumC2380e = (EnumC2380e) ((C2376a) interfaceC7000t0C4.getValue()).f21256a;
            EnumC2378c enumC2378c = ((C2376a) interfaceC7000t0C4.getValue()).f21257b;
            c6994qI.P(-1394133633);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C1235e.a(1.0f);
                c6994qI.t(objA);
            }
            C1231c c1231c = (C1231c) objA;
            Object objD = J3.C.d(-1394132120, c6994qI, false);
            if (objD == c0912a) {
                objD = new C7012z0(0.0f);
                c6994qI.t(objD);
            }
            InterfaceC6995q0 interfaceC6995q4 = (InterfaceC6995q0) objD;
            Object objD2 = J3.C.d(-1394130200, c6994qI, false);
            if (objD2 == c0912a) {
                objD2 = new C7012z0(0.0f);
                c6994qI.t(objD2);
            }
            InterfaceC6995q0 interfaceC6995q5 = (InterfaceC6995q0) objD2;
            Object objD3 = J3.C.d(-1394128457, c6994qI, false);
            if (objD3 == c0912a) {
                int i11 = g.f22307b[((com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0C.getValue()).ordinal()];
                if (i11 == 1) {
                    f11 = 1.3f;
                } else if (i11 != 2) {
                    f11 = i11 != 3 ? 5.0f : 2.35f;
                } else {
                    f11 = 2.0f;
                }
                objD3 = new C7012z0(f11);
                c6994qI.t(objD3);
            }
            InterfaceC6995q0 interfaceC6995q6 = (InterfaceC6995q0) objD3;
            Object objD4 = J3.C.d(-1394125095, c6994qI, false);
            if (objD4 == c0912a) {
                int i12 = g.f22307b[((com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0C.getValue()).ordinal()];
                if (i12 == 1) {
                    f10 = 2.0f;
                } else if (i12 != 2) {
                    f10 = i12 != 3 ? 1.7f : 1.6f;
                } else {
                    f10 = 1.4f;
                }
                objD4 = new C7012z0(f10);
                c6994qI.t(objD4);
            }
            InterfaceC6995q0 interfaceC6995q7 = (InterfaceC6995q0) objD4;
            c6994qI.Y(false);
            Integer numValueOf = Integer.valueOf(iMax);
            c6994qI.P(-1394118764);
            boolean zE = c6994qI.e(iMax);
            Object objA2 = c6994qI.A();
            if (zE || objA2 == c0912a) {
                objA2 = new a(iMax, interfaceC6995q5, null);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            p506z0.V.g(numValueOf, (p308oi.p) objA2, c6994qI);
            c6994qI.P(-342986916);
            c6994qI.P(2051930453);
            Object objA3 = c6994qI.A();
            if (objA3 == c0912a) {
                objA3 = new LinkedHashMap();
                c6994qI.t(objA3);
            }
            Map map = (Map) objA3;
            c6994qI.Y(false);
            c6994qI.P(2051932830);
            boolean zO = c6994qI.O(enumC2380e) | c6994qI.e(iMax);
            Object objA4 = c6994qI.A();
            if (zO || objA4 == c0912a) {
                objA4 = C4.f.f(new E(enumC2380e, map, context, iMax));
                c6994qI.t(objA4);
            }
            D1 d10 = (D1) objA4;
            c6994qI.Y(false);
            Unit unit = Unit.f62964a;
            c6994qI.P(2051950280);
            boolean zC = c6994qI.C(map);
            Object objA5 = c6994qI.A();
            if (zC || objA5 == c0912a) {
                objA5 = new E0(map, 1);
                c6994qI.t(objA5);
            }
            c6994qI.Y(false);
            p506z0.V.c(unit, (p308oi.l) objA5, c6994qI);
            Bitmap bitmap = (Bitmap) d10.getValue();
            c6994qI.Y(false);
            com.apple.android.music.collection.mediaapi.viewmodel.j jVar = (com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0C.getValue();
            Integer numValueOf2 = Integer.valueOf(((Number) interfaceC7000t0C2.getValue()).intValue());
            c6994qI.P(-1394103515);
            boolean zO2 = c6994qI.O(interfaceC7000t0C) | c6994qI.O(interfaceC7000t0C2);
            Object objA6 = c6994qI.A();
            if (zO2 || objA6 == c0912a) {
                interfaceC6995q0 = interfaceC6995q5;
                interfaceC6995q1 = interfaceC6995q6;
                z10 = true;
                bVar = new b(interfaceC6995q1, interfaceC6995q7, interfaceC7000t0C, interfaceC7000t0C2, null);
                c6994qI.t(bVar);
            } else {
                interfaceC6995q0 = interfaceC6995q5;
                bVar = objA6;
                z10 = true;
                interfaceC6995q1 = interfaceC6995q6;
            }
            c6994qI.Y(false);
            p506z0.V.f(jVar, numValueOf2, (p308oi.p) bVar, c6994qI);
            boolean z12 = enumC2378c == EnumC2378c.RUNNING ? z10 : false;
            Boolean boolValueOf = Boolean.valueOf(z12);
            c6994qI.P(-1394073389);
            boolean zC2 = c6994qI.c(z12) | c6994qI.C(c1231c);
            Object objA7 = c6994qI.A();
            if (zC2 || objA7 == c0912a) {
                objA7 = new c(c1231c, null, z12);
                c6994qI.t(objA7);
            }
            c6994qI.Y(false);
            p506z0.V.g(boolValueOf, (p308oi.p) objA7, c6994qI);
            Boolean boolValueOf2 = Boolean.valueOf(z12);
            com.apple.android.music.collection.mediaapi.viewmodel.j jVar2 = (com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0C.getValue();
            EnumC2454e enumC2454e2 = (EnumC2454e) interfaceC7000t0C3.getValue();
            c6994qI.P(-1394056731);
            boolean zC3 = c6994qI.c(z12) | c6994qI.O(interfaceC7000t0C3) | c6994qI.O(interfaceC7000t0C);
            InterfaceC6995q0 interfaceC6995q8 = interfaceC6995q1;
            Object objA8 = c6994qI.A();
            if (zC3 || objA8 == c0912a) {
                enumC2454e = enumC2454e2;
                interfaceC7000t0 = interfaceC7000t0C3;
                dVar = new d(z12, interfaceC7000t0, interfaceC6995q8, interfaceC6995q4, interfaceC7000t0C, null);
                z11 = z12;
                interfaceC6995q2 = interfaceC6995q8;
                interfaceC6995q3 = interfaceC6995q4;
                interfaceC7000t0C = interfaceC7000t0C;
                c6994qI.t(dVar);
            } else {
                boolean z13 = z12;
                interfaceC6995q2 = interfaceC6995q8;
                z11 = z13;
                dVar = objA8;
                enumC2454e = enumC2454e2;
                interfaceC7000t0 = interfaceC7000t0C3;
                interfaceC6995q3 = interfaceC6995q4;
            }
            InterfaceC6995q0 interfaceC6995q9 = interfaceC6995q0;
            c6994qI.Y(false);
            p506z0.V.e(boolValueOf2, jVar2, enumC2454e, (p308oi.p) dVar, c6994qI);
            Boolean boolValueOf3 = Boolean.valueOf(z11);
            com.apple.android.music.collection.mediaapi.viewmodel.j jVar3 = (com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0C.getValue();
            EnumC2454e enumC2454e3 = (EnumC2454e) interfaceC7000t0.getValue();
            c6994qI.P(-1394009229);
            boolean zC4 = c6994qI.c(z11) | c6994qI.O(interfaceC7000t0) | c6994qI.O(interfaceC7000t0C);
            Object objA9 = c6994qI.A();
            if (zC4 || objA9 == c0912a) {
                eVar = new e(z11, interfaceC7000t0, interfaceC6995q2, interfaceC6995q9, interfaceC7000t0C, null);
                c6994qI.t(eVar);
            } else {
                eVar = objA9;
            }
            c6994qI.Y(false);
            p506z0.V.e(boolValueOf3, jVar3, enumC2454e3, (p308oi.p) eVar, c6994qI);
            float fA = interfaceC6995q7.a();
            c6994qI.P(-1393950791);
            boolean zO3 = c6994qI.O(m0Var);
            Object objA10 = c6994qI.A();
            if (zO3 || objA10 == c0912a) {
                objA10 = new f(m0Var);
                c6994qI.t(objA10);
            }
            p308oi.a aVar = (p308oi.a) objA10;
            c6994qI.Y(false);
            c6994qI.P(-1393949490);
            boolean zC5 = c6994qI.C(bitmap);
            Object objA11 = c6994qI.A();
            if (zC5 || objA11 == c0912a) {
                objA11 = new N5.Y(bitmap, 1);
                c6994qI.t(objA11);
            }
            p308oi.a aVar2 = (p308oi.a) objA11;
            c6994qI.Y(false);
            c6994qI.P(-1393952566);
            boolean zO4 = c6994qI.O(enumC2380e);
            Object objA12 = c6994qI.A();
            if (zO4 || objA12 == c0912a) {
                objA12 = new C1273x0(enumC2380e, 2);
                c6994qI.t(objA12);
            }
            p308oi.a aVar3 = (p308oi.a) objA12;
            Object objD5 = J3.C.d(-1393948485, c6994qI, false);
            if (objD5 == c0912a) {
                objD5 = new C(interfaceC6995q3, 0);
                c6994qI.t(objD5);
            }
            p308oi.a aVar4 = (p308oi.a) objD5;
            c6994qI.Y(false);
            c6994qI.P(-1393947181);
            boolean zC6 = c6994qI.C(c1231c);
            Object objA13 = c6994qI.A();
            if (zC6 || objA13 == c0912a) {
                objA13 = new C1124c(c1231c, 2);
                c6994qI.t(objA13);
            }
            p308oi.a aVar5 = (p308oi.a) objA13;
            Object objD6 = J3.C.d(-1393945889, c6994qI, false);
            if (objD6 == c0912a) {
                objD6 = new A0(interfaceC6995q9, 1);
                c6994qI.t(objD6);
            }
            c6994qI.Y(false);
            X.a(aVar, aVar2, aVar3, aVar4, aVar5, (p308oi.a) objD6, fA, 0, 0, c6994qI, 199680, BR.showDescription);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new D(i10);
        }
    }
}
