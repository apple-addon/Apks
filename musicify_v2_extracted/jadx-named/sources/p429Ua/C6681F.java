package p429Ua;

import ai.C8537n;
import ai.C8541r;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.DisplayMetrics;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11156j;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19963E;
import kotlin.jvm.internal.C19965G;
import p048C4.C0558f;
import p116F7.C1320c;
import p170I.C2042A0;
import p170I.C2047D;
import p170I.C2050E0;
import p170I.C2065M;
import p170I.C2098c;
import p170I.C2104e;
import p170I.C2128m;
import p170I.C2134o;
import p170I.C2162x0;
import p170I.EnumC2114h0;
import p195J3.C2448C;
import p279N5.C3869Y;
import p292Nj.InterfaceC4052G;
import p408Ta.C6390T;
import p408Ta.C6397a;
import p408Ta.C6422m0;
import p408Ta.C6429s;
import p408Ta.EnumC6401c;
import p408Ta.EnumC6405e;
import p438V0.C7017y;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p865s3.AbstractC23015a;
import p876t3.C23264a;
import p876t3.C23265b;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25602m0;
import p984z0.C25613q;
import p984z0.C25641z0;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25614q0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ua.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6681F {

    /* JADX INFO: renamed from: Ua.F$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.background.MetalShaderFallbackBackgroundKt$MetalShaderFallbackShader$1$1", m24904f = "MetalShaderFallbackBackground.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f22564a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25614q0 f22565b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, InterfaceC25614q0 interfaceC25614q0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f22564a = i10;
            this.f22565b = interfaceC25614q0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f22564a, this.f22565b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            int i10 = this.f22564a;
            this.f22565b.mo31896o(i10 / ((i10 * 2.0f) + i10));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Ua.F$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.background.MetalShaderFallbackBackgroundKt$MetalShaderFallbackShader$2$1", m24904f = "MetalShaderFallbackBackground.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC25614q0 f22566a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25614q0 f22567b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC25623t0 f22568c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC25623t0 f22569d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC25614q0 interfaceC25614q0, InterfaceC25614q0 interfaceC25614q1, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, Continuation continuation) {
            super(2, continuation);
            this.f22566a = interfaceC25614q0;
            this.f22567b = interfaceC25614q1;
            this.f22568c = interfaceC25623t0;
            this.f22569d = interfaceC25623t1;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f22566a, this.f22567b, this.f22568c, this.f22569d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            InterfaceC25623t0 interfaceC25623t0 = this.f22568c;
            EnumC11156j enumC11156j = (EnumC11156j) interfaceC25623t0.getValue();
            EnumC11156j enumC11156j2 = EnumC11156j.INPUT;
            float f10 = 1.6f;
            float f11 = 2.35f;
            InterfaceC25614q0 interfaceC25614q0 = this.f22567b;
            InterfaceC25614q0 interfaceC25614q1 = this.f22566a;
            if (enumC11156j == enumC11156j2) {
                float fIntValue = ((Number) this.f22569d.getValue()).intValue();
                interfaceC25614q1.mo31896o((4.65f * fIntValue) + 2.35f);
                interfaceC25614q0.mo31896o((fIntValue * 0.39999998f) + 1.6f);
            } else {
                EnumC11156j enumC11156j3 = (EnumC11156j) interfaceC25623t0.getValue();
                int[] iArr = g.f22593b;
                int i10 = iArr[enumC11156j3.ordinal()];
                if (i10 == 1) {
                    f11 = 1.3f;
                } else if (i10 == 2) {
                    f11 = 2.0f;
                } else if (i10 != 3) {
                    f11 = 5.0f;
                }
                interfaceC25614q1.mo31896o(f11);
                int i11 = iArr[((EnumC11156j) interfaceC25623t0.getValue()).ordinal()];
                if (i11 == 1) {
                    f10 = 2.0f;
                } else if (i11 == 2) {
                    f10 = 1.4f;
                } else if (i11 != 3) {
                    f10 = 1.7f;
                }
                interfaceC25614q0.mo31896o(f10);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Ua.F$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.background.MetalShaderFallbackBackgroundKt$MetalShaderFallbackShader$3$1", m24904f = "MetalShaderFallbackBackground.kt", m24905l = {98, 106}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f22570a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f22571b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C2098c<Float, C2134o> f22572c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2098c c2098c, Continuation continuation, boolean z10) {
            super(2, continuation);
            this.f22571b = z10;
            this.f22572c = c2098c;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f22572c, continuation, this.f22571b);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0048, code lost:
        
            if (p170I.C2098c.m3480c(r10.f22572c, r5, r6, null, r10, 12) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0054, code lost:
        
            if (r10.f22572c.m3483f(r10) == r0) goto L17;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f22570a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                if (this.f22571b) {
                    Float f10 = new Float(1.2f);
                    C2065M c2065mM3504a = C2128m.m3504a(C2128m.m3509f(75000, 0, C2047D.f6662d, 2), EnumC2114h0.Reverse, 4);
                    this.f22570a = 1;
                } else {
                    this.f22570a = 2;
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                Unit unit = Unit.f64582a;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Ua.F$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.background.MetalShaderFallbackBackgroundKt$MetalShaderFallbackShader$4$1", m24904f = "MetalShaderFallbackBackground.kt", m24905l = {126, 144}, m24906m = "invokeSuspend")
    public static final class d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public C19963E f22573a;

        /* JADX INFO: renamed from: b */
        public int f22574b;

        /* JADX INFO: renamed from: c */
        public int f22575c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f22576d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC25623t0 f22577e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC25614q0 f22578f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC25614q0 f22579g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ InterfaceC25623t0 f22580h;

        /* JADX INFO: renamed from: Ua.F$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f22581a;

            static {
                int[] iArr = new int[EnumC6708e.values().length];
                try {
                    iArr[EnumC6708e.FULL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC6708e.REDUCED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC6708e.STATIC.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f22581a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z10, InterfaceC25623t0 interfaceC25623t0, InterfaceC25614q0 interfaceC25614q0, InterfaceC25614q0 interfaceC25614q1, InterfaceC25623t0 interfaceC25623t1, Continuation continuation) {
            super(2, continuation);
            this.f22576d = z10;
            this.f22577e = interfaceC25623t0;
            this.f22578f = interfaceC25614q0;
            this.f22579g = interfaceC25614q1;
            this.f22580h = interfaceC25623t1;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            InterfaceC25623t0 interfaceC25623t0 = this.f22580h;
            return new d(this.f22576d, this.f22577e, this.f22578f, this.f22579g, interfaceC25623t0, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0045  */
        /* JADX WARN: Code duplicated, block: B:25:0x0054  */
        /* JADX WARN: Code duplicated, block: B:28:0x0061  */
        /* JADX WARN: Code duplicated, block: B:31:0x0079  */
        /* JADX WARN: Code duplicated, block: B:33:0x007e  */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x008b, code lost:
        
            if (p292Nj.C4075S.m6178b(1000 / ((long) r6), r10) == r0) goto L36;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x008b -> B:7:0x0011). Please report as a decompilation issue!!! */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            final C19963E c19963e;
            final int i10;
            C19963E c19963e2;
            C19963E c19963e3;
            int i11;
            InterfaceC25623t0 interfaceC25623t0;
            int i12;
            int i13;
            InterfaceC21233l interfaceC21233l;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i14 = this.f22575c;
            if (i14 == 0) {
                C8541r.m11034b(obj);
                if (!this.f22576d) {
                    return Unit.f64582a;
                }
                c19963e = new C19963E();
                interfaceC25623t0 = this.f22577e;
                i12 = a.f22581a[((EnumC6708e) interfaceC25623t0.getValue()).ordinal()];
                if (i12 != 1) {
                    i13 = 24;
                    if (i12 != 2 && i12 != 3) {
                        throw new C8537n();
                    }
                } else {
                    i13 = 60;
                }
                i10 = i13;
                if (((EnumC6708e) interfaceC25623t0.getValue()) != EnumC6708e.STATIC) {
                    final InterfaceC25623t0 interfaceC25623t1 = this.f22580h;
                    final InterfaceC25614q0 interfaceC25614q0 = this.f22578f;
                    final InterfaceC25614q0 interfaceC25614q1 = this.f22579g;
                    interfaceC21233l = new InterfaceC21233l() { // from class: Ua.G
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj2) {
                            long jLongValue = ((Long) obj2).longValue();
                            C19963E c19963e4 = c19963e;
                            long j10 = c19963e4.f64586a;
                            long j11 = j10 == 0 ? 1000 / ((long) i10) : jLongValue - j10;
                            c19963e4.f64586a = jLongValue;
                            InterfaceC25623t0 interfaceC25623t2 = interfaceC25623t1;
                            float f10 = (((EnumC11156j) interfaceC25623t2.getValue()) == EnumC11156j.GENERATING || ((EnumC11156j) interfaceC25623t2.getValue()) == EnumC11156j.GENERATED_TRACKS_LOADED || ((EnumC11156j) interfaceC25623t2.getValue()) == EnumC11156j.LOADED) ? 1.0f : -1.0f;
                            float fMo31756a = j11 * 0.0048f * interfaceC25614q0.mo31756a();
                            InterfaceC25614q0 interfaceC25614q2 = interfaceC25614q1;
                            interfaceC25614q2.mo31896o((fMo31756a * f10) + interfaceC25614q2.mo31756a());
                            return Unit.f64582a;
                        }
                    };
                    this.f22573a = c19963e;
                    this.f22574b = i10;
                    this.f22575c = 1;
                    if (C25602m0.m31794b(interfaceC21233l, this) != enumC18475a) {
                        c19963e3 = c19963e;
                        i11 = i10;
                        i10 = i11;
                        c19963e2 = c19963e3;
                        this.f22573a = c19963e2;
                        this.f22575c = 2;
                    }
                } else {
                    c19963e2 = c19963e;
                    this.f22573a = c19963e2;
                    this.f22575c = 2;
                }
                return enumC18475a;
            }
            if (i14 == 1) {
                i11 = this.f22574b;
                c19963e3 = this.f22573a;
                C8541r.m11034b(obj);
                i10 = i11;
                c19963e2 = c19963e3;
                this.f22573a = c19963e2;
                this.f22575c = 2;
            } else {
                if (i14 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c19963e2 = this.f22573a;
                C8541r.m11034b(obj);
            }
            c19963e = c19963e2;
            interfaceC25623t0 = this.f22577e;
            i12 = a.f22581a[((EnumC6708e) interfaceC25623t0.getValue()).ordinal()];
            if (i12 != 1) {
                i13 = 24;
                if (i12 != 2) {
                    throw new C8537n();
                }
            } else {
                i13 = 60;
            }
            i10 = i13;
            if (((EnumC6708e) interfaceC25623t0.getValue()) != EnumC6708e.STATIC) {
                final InterfaceC25623t0 interfaceC25623t2 = this.f22580h;
                final InterfaceC25614q0 interfaceC25614q2 = this.f22578f;
                final InterfaceC25614q0 interfaceC25614q3 = this.f22579g;
                interfaceC21233l = new InterfaceC21233l() { // from class: Ua.G
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj2) {
                        long jLongValue = ((Long) obj2).longValue();
                        C19963E c19963e4 = c19963e;
                        long j10 = c19963e4.f64586a;
                        long j11 = j10 == 0 ? 1000 / ((long) i10) : jLongValue - j10;
                        c19963e4.f64586a = jLongValue;
                        InterfaceC25623t0 interfaceC25623t3 = interfaceC25623t2;
                        float f10 = (((EnumC11156j) interfaceC25623t3.getValue()) == EnumC11156j.GENERATING || ((EnumC11156j) interfaceC25623t3.getValue()) == EnumC11156j.GENERATED_TRACKS_LOADED || ((EnumC11156j) interfaceC25623t3.getValue()) == EnumC11156j.LOADED) ? 1.0f : -1.0f;
                        float fMo31756a = j11 * 0.0048f * interfaceC25614q2.mo31756a();
                        InterfaceC25614q0 interfaceC25614q4 = interfaceC25614q3;
                        interfaceC25614q4.mo31896o((fMo31756a * f10) + interfaceC25614q4.mo31756a());
                        return Unit.f64582a;
                    }
                };
                this.f22573a = c19963e;
                this.f22574b = i10;
                this.f22575c = 1;
                if (C25602m0.m31794b(interfaceC21233l, this) != enumC18475a) {
                    c19963e3 = c19963e;
                    i11 = i10;
                    i10 = i11;
                    c19963e2 = c19963e3;
                    this.f22573a = c19963e2;
                    this.f22575c = 2;
                }
            } else {
                c19963e2 = c19963e;
                this.f22573a = c19963e2;
                this.f22575c = 2;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: Ua.F$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.background.MetalShaderFallbackBackgroundKt$MetalShaderFallbackShader$5$1", m24904f = "MetalShaderFallbackBackground.kt", m24905l = {C13449BR.heroImageUrl, 192}, m24906m = "invokeSuspend")
    public static final class e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public C19963E f22582a;

        /* JADX INFO: renamed from: b */
        public int f22583b;

        /* JADX INFO: renamed from: c */
        public int f22584c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f22585d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC25623t0 f22586e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC25614q0 f22587f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC25614q0 f22588g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ InterfaceC25623t0 f22589h;

        /* JADX INFO: renamed from: Ua.F$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f22590a;

            static {
                int[] iArr = new int[EnumC6708e.values().length];
                try {
                    iArr[EnumC6708e.FULL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC6708e.REDUCED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC6708e.STATIC.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f22590a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z10, InterfaceC25623t0 interfaceC25623t0, InterfaceC25614q0 interfaceC25614q0, InterfaceC25614q0 interfaceC25614q1, InterfaceC25623t0 interfaceC25623t1, Continuation continuation) {
            super(2, continuation);
            this.f22585d = z10;
            this.f22586e = interfaceC25623t0;
            this.f22587f = interfaceC25614q0;
            this.f22588g = interfaceC25614q1;
            this.f22589h = interfaceC25623t1;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            InterfaceC25623t0 interfaceC25623t0 = this.f22589h;
            return new e(this.f22585d, this.f22586e, this.f22587f, this.f22588g, interfaceC25623t0, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0045  */
        /* JADX WARN: Code duplicated, block: B:25:0x0054  */
        /* JADX WARN: Code duplicated, block: B:28:0x0061  */
        /* JADX WARN: Code duplicated, block: B:31:0x0079  */
        /* JADX WARN: Code duplicated, block: B:33:0x007e  */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x008b, code lost:
        
            if (p292Nj.C4075S.m6178b(1000 / ((long) r6), r10) == r0) goto L36;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x008b -> B:7:0x0011). Please report as a decompilation issue!!! */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            final C19963E c19963e;
            final int i10;
            C19963E c19963e2;
            C19963E c19963e3;
            int i11;
            InterfaceC25623t0 interfaceC25623t0;
            int i12;
            int i13;
            InterfaceC21233l interfaceC21233l;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i14 = this.f22584c;
            if (i14 == 0) {
                C8541r.m11034b(obj);
                if (!this.f22585d) {
                    return Unit.f64582a;
                }
                c19963e = new C19963E();
                interfaceC25623t0 = this.f22586e;
                i12 = a.f22590a[((EnumC6708e) interfaceC25623t0.getValue()).ordinal()];
                if (i12 != 1) {
                    i13 = 24;
                    if (i12 != 2 && i12 != 3) {
                        throw new C8537n();
                    }
                } else {
                    i13 = 60;
                }
                i10 = i13;
                if (((EnumC6708e) interfaceC25623t0.getValue()) != EnumC6708e.STATIC) {
                    final InterfaceC25623t0 interfaceC25623t1 = this.f22589h;
                    final InterfaceC25614q0 interfaceC25614q0 = this.f22587f;
                    final InterfaceC25614q0 interfaceC25614q1 = this.f22588g;
                    interfaceC21233l = new InterfaceC21233l() { // from class: Ua.H
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj2) {
                            long jLongValue = ((Long) obj2).longValue();
                            C19963E c19963e4 = c19963e;
                            long j10 = c19963e4.f64586a;
                            long j11 = j10 == 0 ? 1000 / ((long) i10) : jLongValue - j10;
                            c19963e4.f64586a = jLongValue;
                            InterfaceC25623t0 interfaceC25623t2 = interfaceC25623t1;
                            float f10 = (((EnumC11156j) interfaceC25623t2.getValue()) == EnumC11156j.GENERATING || ((EnumC11156j) interfaceC25623t2.getValue()) == EnumC11156j.GENERATED_TRACKS_LOADED || ((EnumC11156j) interfaceC25623t2.getValue()) == EnumC11156j.LOADED) ? 1.0f : -1.0f;
                            float fMo31756a = (((2.0f / 75000) * j11) * interfaceC25614q0.mo31756a()) / 2.0f;
                            InterfaceC25614q0 interfaceC25614q2 = interfaceC25614q1;
                            interfaceC25614q2.mo31896o((fMo31756a * f10) + interfaceC25614q2.mo31756a());
                            if (interfaceC25614q2.mo31756a() > 1.0f) {
                                interfaceC25614q2.mo31896o(interfaceC25614q2.mo31756a() - 1.0f);
                            } else if (interfaceC25614q2.mo31756a() < 0.0f) {
                                interfaceC25614q2.mo31896o(interfaceC25614q2.mo31756a() + 1.0f);
                            }
                            return Unit.f64582a;
                        }
                    };
                    this.f22582a = c19963e;
                    this.f22583b = i10;
                    this.f22584c = 1;
                    if (C25602m0.m31794b(interfaceC21233l, this) != enumC18475a) {
                        c19963e3 = c19963e;
                        i11 = i10;
                        i10 = i11;
                        c19963e2 = c19963e3;
                        this.f22582a = c19963e2;
                        this.f22584c = 2;
                    }
                } else {
                    c19963e2 = c19963e;
                    this.f22582a = c19963e2;
                    this.f22584c = 2;
                }
                return enumC18475a;
            }
            if (i14 == 1) {
                i11 = this.f22583b;
                c19963e3 = this.f22582a;
                C8541r.m11034b(obj);
                i10 = i11;
                c19963e2 = c19963e3;
                this.f22582a = c19963e2;
                this.f22584c = 2;
            } else {
                if (i14 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c19963e2 = this.f22582a;
                C8541r.m11034b(obj);
            }
            c19963e = c19963e2;
            interfaceC25623t0 = this.f22586e;
            i12 = a.f22590a[((EnumC6708e) interfaceC25623t0.getValue()).ordinal()];
            if (i12 != 1) {
                i13 = 24;
                if (i12 != 2) {
                    throw new C8537n();
                }
            } else {
                i13 = 60;
            }
            i10 = i13;
            if (((EnumC6708e) interfaceC25623t0.getValue()) != EnumC6708e.STATIC) {
                final InterfaceC25623t0 interfaceC25623t2 = this.f22589h;
                final InterfaceC25614q0 interfaceC25614q2 = this.f22587f;
                final InterfaceC25614q0 interfaceC25614q3 = this.f22588g;
                interfaceC21233l = new InterfaceC21233l() { // from class: Ua.H
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj2) {
                        long jLongValue = ((Long) obj2).longValue();
                        C19963E c19963e4 = c19963e;
                        long j10 = c19963e4.f64586a;
                        long j11 = j10 == 0 ? 1000 / ((long) i10) : jLongValue - j10;
                        c19963e4.f64586a = jLongValue;
                        InterfaceC25623t0 interfaceC25623t3 = interfaceC25623t2;
                        float f10 = (((EnumC11156j) interfaceC25623t3.getValue()) == EnumC11156j.GENERATING || ((EnumC11156j) interfaceC25623t3.getValue()) == EnumC11156j.GENERATED_TRACKS_LOADED || ((EnumC11156j) interfaceC25623t3.getValue()) == EnumC11156j.LOADED) ? 1.0f : -1.0f;
                        float fMo31756a = (((2.0f / 75000) * j11) * interfaceC25614q2.mo31756a()) / 2.0f;
                        InterfaceC25614q0 interfaceC25614q4 = interfaceC25614q3;
                        interfaceC25614q4.mo31896o((fMo31756a * f10) + interfaceC25614q4.mo31756a());
                        if (interfaceC25614q4.mo31756a() > 1.0f) {
                            interfaceC25614q4.mo31896o(interfaceC25614q4.mo31756a() - 1.0f);
                        } else if (interfaceC25614q4.mo31756a() < 0.0f) {
                            interfaceC25614q4.mo31896o(interfaceC25614q4.mo31756a() + 1.0f);
                        }
                        return Unit.f64582a;
                    }
                };
                this.f22582a = c19963e;
                this.f22583b = i10;
                this.f22584c = 1;
                if (C25602m0.m31794b(interfaceC21233l, this) != enumC18475a) {
                    c19963e3 = c19963e;
                    i11 = i10;
                    i10 = i11;
                    c19963e2 = c19963e3;
                    this.f22582a = c19963e2;
                    this.f22584c = 2;
                }
            } else {
                c19963e2 = c19963e;
                this.f22582a = c19963e2;
                this.f22584c = 2;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: Ua.F$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements InterfaceC21222a<C7017y> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C6422m0 f22591a;

        public f(C6422m0 c6422m0) {
            this.f22591a = c6422m0;
        }

        @Override // p803oi.InterfaceC21222a
        public final C7017y invoke() {
            return new C7017y(this.f22591a.f21601a);
        }
    }

    /* JADX INFO: renamed from: Ua.F$g */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class g {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f22592a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f22593b;

        static {
            int[] iArr = new int[EnumC6405e.values().length];
            try {
                iArr[EnumC6405e.GENERATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6405e.TRACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6405e.PRE_INPUT_INPUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC6405e.IDLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f22592a = iArr;
            int[] iArr2 = new int[EnumC11156j.values().length];
            try {
                iArr2[EnumC11156j.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC11156j.PRE_INPUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC11156j.INPUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            f22593b = iArr2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m9044a(InterfaceC25604n interfaceC25604n, int i10) {
        Object bVar;
        InterfaceC25614q0 interfaceC25614q0;
        InterfaceC25614q0 interfaceC25614q1;
        boolean z10;
        EnumC6708e enumC6708e;
        Object dVar;
        InterfaceC25623t0 interfaceC25623t0;
        boolean z11;
        InterfaceC25614q0 interfaceC25614q2;
        InterfaceC25614q0 interfaceC25614q3;
        Object eVar;
        float f10;
        float f11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(199180982);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            C6422m0 c6422m0 = (C6422m0) c25613qMo31819i.mo31835y(C6390T.f21501a);
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            int iMax = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            PlaylistEditViewModel playlistEditViewModel = (PlaylistEditViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(PlaylistEditViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(playlistEditViewModel.getEditState(), c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M1089c2 = C0558f.m1089c(playlistEditViewModel.getTypingSpeed(), c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M1089c3 = C0558f.m1089c(playlistEditViewModel.getCpuLoadState(), c25613qMo31819i);
            C6429s.f21652a.getClass();
            InterfaceC25623t0 interfaceC25623t0M1089c4 = C0558f.m1089c(C6429s.f21659h, c25613qMo31819i);
            EnumC6405e enumC6405e = (EnumC6405e) ((C6397a) interfaceC25623t0M1089c4.getValue()).f21521a;
            EnumC6401c enumC6401c = ((C6397a) interfaceC25623t0M1089c4.getValue()).f21522b;
            c25613qMo31819i.mo31810P(-1394133633);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C2104e.m3484a(1.0f);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C2098c c2098c = (C2098c) objMo31795A;
            Object objM3855d = C2448C.m3855d(-1394132120, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = new C25641z0(0.0f);
                c25613qMo31819i.mo31830t(objM3855d);
            }
            InterfaceC25614q0 interfaceC25614q4 = (InterfaceC25614q0) objM3855d;
            Object objM3855d2 = C2448C.m3855d(-1394130200, c25613qMo31819i, false);
            if (objM3855d2 == c26305a) {
                objM3855d2 = new C25641z0(0.0f);
                c25613qMo31819i.mo31830t(objM3855d2);
            }
            InterfaceC25614q0 interfaceC25614q5 = (InterfaceC25614q0) objM3855d2;
            Object objM3855d3 = C2448C.m3855d(-1394128457, c25613qMo31819i, false);
            if (objM3855d3 == c26305a) {
                int i11 = g.f22593b[((EnumC11156j) interfaceC25623t0M1089c.getValue()).ordinal()];
                if (i11 == 1) {
                    f11 = 1.3f;
                } else if (i11 != 2) {
                    f11 = i11 != 3 ? 5.0f : 2.35f;
                } else {
                    f11 = 2.0f;
                }
                objM3855d3 = new C25641z0(f11);
                c25613qMo31819i.mo31830t(objM3855d3);
            }
            InterfaceC25614q0 interfaceC25614q6 = (InterfaceC25614q0) objM3855d3;
            Object objM3855d4 = C2448C.m3855d(-1394125095, c25613qMo31819i, false);
            if (objM3855d4 == c26305a) {
                int i12 = g.f22593b[((EnumC11156j) interfaceC25623t0M1089c.getValue()).ordinal()];
                if (i12 == 1) {
                    f10 = 2.0f;
                } else if (i12 != 2) {
                    f10 = i12 != 3 ? 1.7f : 1.6f;
                } else {
                    f10 = 1.4f;
                }
                objM3855d4 = new C25641z0(f10);
                c25613qMo31819i.mo31830t(objM3855d4);
            }
            InterfaceC25614q0 interfaceC25614q7 = (InterfaceC25614q0) objM3855d4;
            c25613qMo31819i.m31917Y(false);
            Integer numValueOf = Integer.valueOf(iMax);
            c25613qMo31819i.mo31810P(-1394118764);
            boolean zMo31815e = c25613qMo31819i.mo31815e(iMax);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31815e || objMo31795A2 == c26305a) {
                objMo31795A2 = new a(iMax, interfaceC25614q5, null);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(numValueOf, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-342986916);
            c25613qMo31819i.mo31810P(2051930453);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (objMo31795A3 == c26305a) {
                objMo31795A3 = new LinkedHashMap();
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            Map map = (Map) objMo31795A3;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(2051932830);
            boolean zMo31809O = c25613qMo31819i.mo31809O(enumC6405e) | c25613qMo31819i.mo31815e(iMax);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A4 == c26305a) {
                objMo31795A4 = C0558f.m1091f(new C6680E(enumC6405e, map, context, iMax));
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            InterfaceC25516D1 interfaceC25516D1 = (InterfaceC25516D1) objMo31795A4;
            c25613qMo31819i.m31917Y(false);
            Unit unit = Unit.f64582a;
            c25613qMo31819i.mo31810P(2051950280);
            boolean zMo31797C = c25613qMo31819i.mo31797C(map);
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A5 == c26305a) {
                objMo31795A5 = new C2050E0(map, 1);
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31750c(unit, (InterfaceC21233l) objMo31795A5, c25613qMo31819i);
            Bitmap bitmap = (Bitmap) interfaceC25516D1.getValue();
            c25613qMo31819i.m31917Y(false);
            EnumC11156j enumC11156j = (EnumC11156j) interfaceC25623t0M1089c.getValue();
            Integer numValueOf2 = Integer.valueOf(((Number) interfaceC25623t0M1089c2.getValue()).intValue());
            c25613qMo31819i.mo31810P(-1394103515);
            boolean zMo31809O2 = c25613qMo31819i.mo31809O(interfaceC25623t0M1089c) | c25613qMo31819i.mo31809O(interfaceC25623t0M1089c2);
            Object objMo31795A6 = c25613qMo31819i.mo31795A();
            if (zMo31809O2 || objMo31795A6 == c26305a) {
                interfaceC25614q0 = interfaceC25614q5;
                interfaceC25614q1 = interfaceC25614q6;
                z10 = true;
                bVar = new b(interfaceC25614q1, interfaceC25614q7, interfaceC25623t0M1089c, interfaceC25623t0M1089c2, null);
                c25613qMo31819i.mo31830t(bVar);
            } else {
                interfaceC25614q0 = interfaceC25614q5;
                bVar = objMo31795A6;
                z10 = true;
                interfaceC25614q1 = interfaceC25614q6;
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31753f(enumC11156j, numValueOf2, (InterfaceC21237p) bVar, c25613qMo31819i);
            boolean z12 = enumC6401c == EnumC6401c.RUNNING ? z10 : false;
            Boolean boolValueOf = Boolean.valueOf(z12);
            c25613qMo31819i.mo31810P(-1394073389);
            boolean zMo31813c = c25613qMo31819i.mo31813c(z12) | c25613qMo31819i.mo31797C(c2098c);
            Object objMo31795A7 = c25613qMo31819i.mo31795A();
            if (zMo31813c || objMo31795A7 == c26305a) {
                objMo31795A7 = new c(c2098c, null, z12);
                c25613qMo31819i.mo31830t(objMo31795A7);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(boolValueOf, (InterfaceC21237p) objMo31795A7, c25613qMo31819i);
            Boolean boolValueOf2 = Boolean.valueOf(z12);
            EnumC11156j enumC11156j2 = (EnumC11156j) interfaceC25623t0M1089c.getValue();
            EnumC6708e enumC6708e2 = (EnumC6708e) interfaceC25623t0M1089c3.getValue();
            c25613qMo31819i.mo31810P(-1394056731);
            boolean zMo31813c2 = c25613qMo31819i.mo31813c(z12) | c25613qMo31819i.mo31809O(interfaceC25623t0M1089c3) | c25613qMo31819i.mo31809O(interfaceC25623t0M1089c);
            InterfaceC25614q0 interfaceC25614q8 = interfaceC25614q1;
            Object objMo31795A8 = c25613qMo31819i.mo31795A();
            if (zMo31813c2 || objMo31795A8 == c26305a) {
                enumC6708e = enumC6708e2;
                interfaceC25623t0 = interfaceC25623t0M1089c3;
                dVar = new d(z12, interfaceC25623t0, interfaceC25614q8, interfaceC25614q4, interfaceC25623t0M1089c, null);
                z11 = z12;
                interfaceC25614q2 = interfaceC25614q8;
                interfaceC25614q3 = interfaceC25614q4;
                interfaceC25623t0M1089c = interfaceC25623t0M1089c;
                c25613qMo31819i.mo31830t(dVar);
            } else {
                boolean z13 = z12;
                interfaceC25614q2 = interfaceC25614q8;
                z11 = z13;
                dVar = objMo31795A8;
                enumC6708e = enumC6708e2;
                interfaceC25623t0 = interfaceC25623t0M1089c3;
                interfaceC25614q3 = interfaceC25614q4;
            }
            InterfaceC25614q0 interfaceC25614q9 = interfaceC25614q0;
            c25613qMo31819i.m31917Y(false);
            C25555V.m31752e(boolValueOf2, enumC11156j2, enumC6708e, (InterfaceC21237p) dVar, c25613qMo31819i);
            Boolean boolValueOf3 = Boolean.valueOf(z11);
            EnumC11156j enumC11156j3 = (EnumC11156j) interfaceC25623t0M1089c.getValue();
            EnumC6708e enumC6708e3 = (EnumC6708e) interfaceC25623t0.getValue();
            c25613qMo31819i.mo31810P(-1394009229);
            boolean zMo31813c3 = c25613qMo31819i.mo31813c(z11) | c25613qMo31819i.mo31809O(interfaceC25623t0) | c25613qMo31819i.mo31809O(interfaceC25623t0M1089c);
            Object objMo31795A9 = c25613qMo31819i.mo31795A();
            if (zMo31813c3 || objMo31795A9 == c26305a) {
                eVar = new e(z11, interfaceC25623t0, interfaceC25614q2, interfaceC25614q9, interfaceC25623t0M1089c, null);
                c25613qMo31819i.mo31830t(eVar);
            } else {
                eVar = objMo31795A9;
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31752e(boolValueOf3, enumC11156j3, enumC6708e3, (InterfaceC21237p) eVar, c25613qMo31819i);
            float fMo31756a = interfaceC25614q7.mo31756a();
            c25613qMo31819i.mo31810P(-1393950791);
            boolean zMo31809O3 = c25613qMo31819i.mo31809O(c6422m0);
            Object objMo31795A10 = c25613qMo31819i.mo31795A();
            if (zMo31809O3 || objMo31795A10 == c26305a) {
                objMo31795A10 = new f(c6422m0);
                c25613qMo31819i.mo31830t(objMo31795A10);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A10;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1393949490);
            boolean zMo31797C2 = c25613qMo31819i.mo31797C(bitmap);
            Object objMo31795A11 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A11 == c26305a) {
                objMo31795A11 = new C3869Y(bitmap, 1);
                c25613qMo31819i.mo31830t(objMo31795A11);
            }
            InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A11;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1393952566);
            boolean zMo31809O4 = c25613qMo31819i.mo31809O(enumC6405e);
            Object objMo31795A12 = c25613qMo31819i.mo31795A();
            if (zMo31809O4 || objMo31795A12 == c26305a) {
                objMo31795A12 = new C2162x0(enumC6405e, 2);
                c25613qMo31819i.mo31830t(objMo31795A12);
            }
            InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objMo31795A12;
            Object objM3855d5 = C2448C.m3855d(-1393948485, c25613qMo31819i, false);
            if (objM3855d5 == c26305a) {
                objM3855d5 = new C6678C(interfaceC25614q3, 0);
                c25613qMo31819i.mo31830t(objM3855d5);
            }
            InterfaceC21222a interfaceC21222a4 = (InterfaceC21222a) objM3855d5;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1393947181);
            boolean zMo31797C3 = c25613qMo31819i.mo31797C(c2098c);
            Object objMo31795A13 = c25613qMo31819i.mo31795A();
            if (zMo31797C3 || objMo31795A13 == c26305a) {
                objMo31795A13 = new C1320c(c2098c, 2);
                c25613qMo31819i.mo31830t(objMo31795A13);
            }
            InterfaceC21222a interfaceC21222a5 = (InterfaceC21222a) objMo31795A13;
            Object objM3855d6 = C2448C.m3855d(-1393945889, c25613qMo31819i, false);
            if (objM3855d6 == c26305a) {
                objM3855d6 = new C2042A0(interfaceC25614q9, 1);
                c25613qMo31819i.mo31830t(objM3855d6);
            }
            c25613qMo31819i.m31917Y(false);
            C6698X.m9046a(interfaceC21222a, interfaceC21222a2, interfaceC21222a3, interfaceC21222a4, interfaceC21222a5, (InterfaceC21222a) objM3855d6, fMo31756a, 0, 0, c25613qMo31819i, 199680, C13449BR.showDescription);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6679D(i10);
        }
    }
}
