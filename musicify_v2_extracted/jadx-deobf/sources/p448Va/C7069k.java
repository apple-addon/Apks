package p448Va;

import ai.C8541r;
import android.graphics.Shader;
import bi.C10075n;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0099e;
import p048C4.C0558f;
import p064Ck.C0708p;
import p133G3.C1491f;
import p150H.C1787a;
import p170I.C2086X;
import p170I.C2098c;
import p170I.C2104e;
import p170I.C2118i1;
import p170I.C2128m;
import p170I.C2134o;
import p170I.InterfaceC2041A;
import p195J3.C2448C;
import p234L0.C3408a;
import p292Nj.C4076S0;
import p292Nj.C4101g;
import p292Nj.C4125s;
import p292Nj.InterfaceC4052G;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p295O1.InterfaceC4289c;
import p355Qj.C4875l0;
import p355Qj.C4877m0;
import p377S.C5546M0;
import p377S.C5589f1;
import p377S.C5605l;
import p378S0.C5656f;
import p378S0.C5662l;
import p388Sa.C5799f;
import p408Ta.AbstractC6399b;
import p408Ta.C6378G;
import p408Ta.C6390T;
import p408Ta.C6397a;
import p408Ta.C6398a0;
import p408Ta.C6407f;
import p408Ta.C6422m0;
import p408Ta.C6423n;
import p408Ta.C6429s;
import p408Ta.EnumC6401c;
import p408Ta.EnumC6409g;
import p424U5.C6624H;
import p437V.C6945q;
import p438V0.AbstractC6983b0;
import p438V0.AbstractC7014v;
import p438V0.C6966L;
import p438V0.C6979Z;
import p438V0.C6999j0;
import p438V0.C7006n;
import p438V0.C7017y;
import p438V0.InterfaceC6967M;
import p478X0.C7564a;
import p478X0.C7565b;
import p478X0.C7573j;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p478X0.InterfaceC7570g;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p984z0.C25506A0;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25617r0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Va.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7069k {

    /* JADX INFO: renamed from: Va.k$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.bubble.MetalShaderGenerationBubbleKt$MetalShaderGenerationBubble$1$1", m24904f = "MetalShaderGenerationBubble.kt", m24905l = {135, C13449BR.footnote, C13449BR.hasVariation, 172, C13449BR.hometown, C13449BR.imageHeight}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public EnumC6409g f23900a;

        /* JADX INFO: renamed from: b */
        public int f23901b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f23902c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f23903d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<C6407f> f23904e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ List<C2098c<C4292f, C2134o>> f23905f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC25623t0 f23906g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ InterfaceC25617r0 f23907h;

        /* JADX INFO: renamed from: Va.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C26048a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f23908a;

            static {
                int[] iArr = new int[EnumC6409g.values().length];
                try {
                    iArr[EnumC6409g.ENTRY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC6409g.WAIT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC6409g.EXIT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC6409g.CANCEL.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f23908a = iArr;
            }
        }

        /* JADX INFO: renamed from: Va.k$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.bubble.MetalShaderGenerationBubbleKt$MetalShaderGenerationBubble$1$1$interrupted$1", m24904f = "MetalShaderGenerationBubble.kt", m24905l = {C13449BR.foregroundDrawable}, m24906m = "invokeSuspend")
        public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super EnumC6409g>, Object> {

            /* JADX INFO: renamed from: a */
            public int f23909a;

            /* JADX INFO: renamed from: Va.k$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.bubble.MetalShaderGenerationBubbleKt$MetalShaderGenerationBubble$1$1$interrupted$1$2", m24904f = "MetalShaderGenerationBubble.kt", m24905l = {}, m24906m = "invokeSuspend")
            public static final class C26049a extends AbstractC18781i implements InterfaceC21237p<EnumC6409g, Continuation<? super Boolean>, Object> {

                /* JADX INFO: renamed from: a */
                public /* synthetic */ Object f23910a;

                public C26049a() {
                    throw null;
                }

                @Override // gi.AbstractC18773a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C26049a c26049a = new C26049a(2, continuation);
                    c26049a.f23910a = obj;
                    return c26049a;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(EnumC6409g enumC6409g, Continuation<? super Boolean> continuation) {
                    return ((C26049a) create(enumC6409g, continuation)).invokeSuspend(Unit.f64582a);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    C8541r.m11034b(obj);
                    EnumC6409g enumC6409g = (EnumC6409g) this.f23910a;
                    return Boolean.valueOf(enumC6409g == EnumC6409g.EXIT || enumC6409g == EnumC6409g.CANCEL);
                }
            }

            public b() {
                throw null;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(2, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super EnumC6409g> continuation) {
                return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f23909a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    return obj;
                }
                C8541r.m11034b(obj);
                C4877m0 c4877m0M1097l = C0558f.m1097l(new C5799f(1));
                C26049a c26049a = new C26049a(2, null);
                this.f23909a = 1;
                Object objM16693w = C12947Q0.m16693w(c4877m0M1097l, c26049a, this);
                return objM16693w == enumC18475a ? enumC18475a : objM16693w;
            }
        }

        /* JADX INFO: renamed from: Va.k$a$c */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.bubble.MetalShaderGenerationBubbleKt$MetalShaderGenerationBubble$1$1$interrupted$2", m24904f = "MetalShaderGenerationBubble.kt", m24905l = {C13449BR.heroArtwork}, m24906m = "invokeSuspend")
        public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super EnumC6409g>, Object> {

            /* JADX INFO: renamed from: a */
            public int f23911a;

            /* JADX INFO: renamed from: Va.k$a$c$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.bubble.MetalShaderGenerationBubbleKt$MetalShaderGenerationBubble$1$1$interrupted$2$2", m24904f = "MetalShaderGenerationBubble.kt", m24905l = {}, m24906m = "invokeSuspend")
            public static final class C26050a extends AbstractC18781i implements InterfaceC21237p<EnumC6409g, Continuation<? super Boolean>, Object> {

                /* JADX INFO: renamed from: a */
                public /* synthetic */ Object f23912a;

                public C26050a() {
                    throw null;
                }

                @Override // gi.AbstractC18773a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C26050a c26050a = new C26050a(2, continuation);
                    c26050a.f23912a = obj;
                    return c26050a;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(EnumC6409g enumC6409g, Continuation<? super Boolean> continuation) {
                    return ((C26050a) create(enumC6409g, continuation)).invokeSuspend(Unit.f64582a);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    C8541r.m11034b(obj);
                    EnumC6409g enumC6409g = (EnumC6409g) this.f23912a;
                    return Boolean.valueOf(enumC6409g == EnumC6409g.EXIT || enumC6409g == EnumC6409g.CANCEL);
                }
            }

            public c() {
                throw null;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(2, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super EnumC6409g> continuation) {
                return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f23911a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    return obj;
                }
                C8541r.m11034b(obj);
                C4877m0 c4877m0M1097l = C0558f.m1097l(new C0708p(3));
                C26050a c26050a = new C26050a(2, null);
                this.f23911a = 1;
                Object objM16693w = C12947Q0.m16693w(c4877m0M1097l, c26050a, this);
                return objM16693w == enumC18475a ? enumC18475a : objM16693w;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z10, List list, List list2, InterfaceC25623t0 interfaceC25623t0, InterfaceC25617r0 interfaceC25617r0, Continuation continuation) {
            super(2, continuation);
            this.f23903d = z10;
            this.f23904e = list;
            this.f23905f = list2;
            this.f23906g = interfaceC25623t0;
            this.f23907h = interfaceC25617r0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            InterfaceC25623t0 interfaceC25623t0 = this.f23906g;
            a aVar = new a(this.f23903d, this.f23904e, this.f23905f, interfaceC25623t0, this.f23907h, continuation);
            aVar.f23902c = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:45:0x0196  */
        /* JADX WARN: Code duplicated, block: B:47:0x019f  */
        /* JADX WARN: Code duplicated, block: B:50:0x01b0  */
        /* JADX WARN: Code duplicated, block: B:52:0x01b3  */
        /* JADX WARN: Code duplicated, block: B:54:0x01b6 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:56:0x01ba  */
        /* JADX WARN: Code duplicated, block: B:60:0x01d7  */
        /* JADX WARN: Code duplicated, block: B:64:0x01f5  */
        /* JADX WARN: Code duplicated, block: B:70:0x0215  */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x01c5, code lost:
        
            if (p292Nj.C4075S.m6178b(500, r20) == r1) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x01e3, code lost:
        
            if (p292Nj.C4075S.m6178b(5000, r20) == r1) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x0207, code lost:
        
            if (r3 == r1) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x0225, code lost:
        
            if (r2 == r1) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:79:0x024d, code lost:
        
            if (r3.m8676c(r20) == r1) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:83:0x026d, code lost:
        
            if (((p408Ta.C6397a) p408Ta.C6429s.f21655d.f16334a.getValue()).f21522b != p408Ta.EnumC6401c.RUNNING) goto L90;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x020e -> B:82:0x025a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x022c -> B:76:0x022f). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x024d -> B:81:0x0250). Please report as a decompilation issue!!! */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC6409g enumC6409g;
            InterfaceC4052G interfaceC4052G;
            EnumC6409g enumC6409g2;
            InterfaceC4052G interfaceC4052G2;
            Object objM6185d;
            Object objM6185d2;
            int i10;
            C4125s c4125s;
            int i11;
            ArrayList arrayList;
            float f10;
            InterfaceC4052G interfaceC4052G3;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i12 = this.f23901b;
            List<C6407f> list = this.f23904e;
            InterfaceC25617r0 interfaceC25617r0 = this.f23907h;
            switch (i12) {
                case 0:
                    C8541r.m11034b(obj);
                    InterfaceC4052G interfaceC4052G4 = (InterfaceC4052G) this.f23902c;
                    InterfaceC25623t0 interfaceC25623t0 = this.f23906g;
                    Enum r11 = ((C6397a) interfaceC25623t0.getValue()).f21521a;
                    EnumC6401c enumC6401c = ((C6397a) interfaceC25623t0.getValue()).f21522b;
                    Objects.toString(r11);
                    Objects.toString(enumC6401c);
                    if (this.f23903d) {
                        C6429s.f21652a.getClass();
                        enumC6409g = (EnumC6409g) ((C6397a) C6429s.f21655d.f16334a.getValue()).f21521a;
                        interfaceC4052G = interfaceC4052G4;
                        C6429s c6429s = C6429s.f21652a;
                        c6429s.getClass();
                        C4875l0 c4875l0 = C6429s.f21655d;
                        EnumC6409g enumC6409g3 = (EnumC6409g) ((C6397a) c4875l0.f16334a.getValue()).f21521a;
                        if (enumC6409g3 != enumC6409g && (enumC6409g3 == EnumC6409g.EXIT || enumC6409g3 == EnumC6409g.CANCEL)) {
                            Objects.toString(enumC6409g);
                            Objects.toString(enumC6409g3);
                            enumC6409g = enumC6409g3;
                        }
                        EnumC6401c enumC6401c2 = ((C6397a) c4875l0.f16334a.getValue()).f21522b;
                        interfaceC25617r0.mo31950p();
                        Objects.toString(enumC6409g);
                        Objects.toString(enumC6401c2);
                        int iMo31950p = interfaceC25617r0.mo31950p();
                        Objects.toString(enumC6409g);
                        ArrayList arrayList2 = new ArrayList();
                        if (enumC6409g == EnumC6409g.ENTRY || enumC6409g == EnumC6409g.WAIT || enumC6409g == EnumC6409g.EXIT || enumC6409g == EnumC6409g.CANCEL) {
                            AbstractC6399b abstractC6399b = list.get(iMo31950p).f21554b;
                            Float fValueOf = Float.valueOf(C7069k.m9611j(enumC6409g));
                            InterfaceC2041A interfaceC2041AM9608g = C7069k.m9608g(enumC6409g);
                            i11 = iMo31950p;
                            arrayList = arrayList2;
                            f10 = 0.0f;
                            arrayList.addAll(C3408a.m5303h(abstractC6399b, fValueOf, fValueOf, interfaceC2041AM9608g, interfaceC2041AM9608g, interfaceC4052G));
                            AbstractC6399b abstractC6399b2 = list.get(i11).f21556d;
                            Float fValueOf2 = Float.valueOf(C7069k.m9610i(enumC6409g));
                            InterfaceC2041A interfaceC2041AM9607f = C7069k.m9607f(enumC6409g);
                            ArrayList arrayListM5303h = C3408a.m5303h(abstractC6399b2, fValueOf2, fValueOf2, interfaceC2041AM9607f, interfaceC2041AM9607f, interfaceC4052G);
                            interfaceC4052G3 = interfaceC4052G;
                            arrayList.addAll(arrayListM5303h);
                            arrayList.add(C4101g.m6221c(interfaceC4052G3, null, null, new C7070l(this.f23905f, i11, enumC6409g, null), 3));
                        } else {
                            i11 = iMo31950p;
                            arrayList = arrayList2;
                            interfaceC4052G3 = interfaceC4052G;
                            f10 = 0.0f;
                        }
                        if (enumC6409g == EnumC6409g.CANCEL) {
                            C3408a.m5317v(list.get((i11 + 1) % 3).f21556d, Float.valueOf(f10), interfaceC4052G3);
                            C3408a.m5317v(list.get((i11 + 2) % 3).f21556d, Float.valueOf(f10), interfaceC4052G3);
                        } else if (enumC6409g == EnumC6409g.EXIT) {
                            C3408a.m5317v(list.get((i11 + 1) % 3).f21556d, Float.valueOf(f10), interfaceC4052G3);
                        }
                        this.f23902c = interfaceC4052G3;
                        this.f23900a = enumC6409g;
                        this.f23901b = 1;
                        if (c6429s.m8675b(enumC6409g, arrayList, this) != enumC18475a) {
                            enumC6409g2 = enumC6409g;
                            interfaceC4052G2 = interfaceC4052G3;
                            if (enumC6409g2 == EnumC6409g.CANCEL) {
                                C6429s.f21652a.getClass();
                                c4125s = C6429s.f21661j;
                                if (c4125s != null) {
                                    c4125s.m6292m0(Unit.f64582a);
                                }
                            }
                            i10 = C26048a.f23908a[enumC6409g2.ordinal()];
                            if (i10 != 1) {
                                b bVar = new b(2, null);
                                this.f23902c = interfaceC4052G2;
                                this.f23900a = null;
                                this.f23901b = 2;
                                objM6185d = C4076S0.m6185d(500L, bVar, this);
                            } else if (i10 != 2) {
                                c cVar = new c(2, null);
                                this.f23902c = interfaceC4052G2;
                                this.f23900a = enumC6409g2;
                                this.f23901b = 3;
                                objM6185d2 = C4076S0.m6185d(2250L, cVar, this);
                            } else if (i10 == 3) {
                                this.f23902c = null;
                                this.f23900a = null;
                                this.f23901b = 4;
                            } else if (i10 == 4) {
                                this.f23902c = null;
                                this.f23900a = null;
                                this.f23901b = 5;
                            }
                            break;
                        }
                        return enumC18475a;
                    }
                    float f11 = 0.0f;
                    for (C6407f c6407f : list) {
                        C3408a.m5317v(c6407f.f21554b, new Float(0.8f), interfaceC4052G4);
                        float f12 = f11;
                        C3408a.m5317v(c6407f.f21556d, new Float(f12), interfaceC4052G4);
                        f11 = f12;
                    }
                    interfaceC25617r0.mo31949f(2);
                    return Unit.f64582a;
                case 1:
                    enumC6409g2 = this.f23900a;
                    interfaceC4052G2 = (InterfaceC4052G) this.f23902c;
                    C8541r.m11034b(obj);
                    if (enumC6409g2 == EnumC6409g.CANCEL) {
                        C6429s.f21652a.getClass();
                        c4125s = C6429s.f21661j;
                        if (c4125s != null) {
                            c4125s.m6292m0(Unit.f64582a);
                        }
                    }
                    i10 = C26048a.f23908a[enumC6409g2.ordinal()];
                    if (i10 != 1) {
                        if (i10 != 2) {
                            c cVar2 = new c(2, null);
                            this.f23902c = interfaceC4052G2;
                            this.f23900a = enumC6409g2;
                            this.f23901b = 3;
                            objM6185d2 = C4076S0.m6185d(2250L, cVar2, this);
                        } else {
                            if (i10 == 3) {
                                if (i10 == 4) {
                                    this.f23902c = null;
                                    this.f23900a = null;
                                    this.f23901b = 5;
                                    break;
                                }
                                return Unit.f64582a;
                            }
                            this.f23902c = null;
                            this.f23900a = null;
                            this.f23901b = 4;
                        }
                        break;
                    } else {
                        b bVar2 = new b(2, null);
                        this.f23902c = interfaceC4052G2;
                        this.f23900a = null;
                        this.f23901b = 2;
                        objM6185d = C4076S0.m6185d(500L, bVar2, this);
                        break;
                    }
                    return enumC18475a;
                case 2:
                    InterfaceC4052G interfaceC4052G5 = (InterfaceC4052G) this.f23902c;
                    C8541r.m11034b(obj);
                    interfaceC4052G2 = interfaceC4052G5;
                    objM6185d = obj;
                    enumC6409g2 = (EnumC6409g) objM6185d;
                    if (enumC6409g2 == null) {
                        C6429s c6429s2 = C6429s.f21652a;
                        EnumC6409g enumC6409g4 = EnumC6409g.WAIT;
                        EnumC6401c enumC6401c3 = EnumC6401c.RUNNING;
                        c6429s2.getClass();
                        C6429s.m8672i(enumC6409g4, enumC6401c3);
                        enumC6409g2 = enumC6409g4;
                        C6429s c6429s3 = C6429s.f21652a;
                        this.f23902c = interfaceC4052G2;
                        this.f23900a = enumC6409g2;
                        this.f23901b = 6;
                    } else {
                        enumC6409g2.toString();
                    }
                    interfaceC4052G = interfaceC4052G2;
                    enumC6409g = enumC6409g2;
                    C6429s.f21652a.getClass();
                    break;
                case 3:
                    enumC6409g2 = this.f23900a;
                    interfaceC4052G2 = (InterfaceC4052G) this.f23902c;
                    C8541r.m11034b(obj);
                    objM6185d2 = obj;
                    EnumC6409g enumC6409g5 = (EnumC6409g) objM6185d2;
                    if (enumC6409g5 == null) {
                        C6429s c6429s4 = C6429s.f21652a;
                        this.f23902c = interfaceC4052G2;
                        this.f23900a = enumC6409g2;
                        this.f23901b = 6;
                        break;
                    } else {
                        enumC6409g5.toString();
                        interfaceC4052G = interfaceC4052G2;
                        enumC6409g = enumC6409g5;
                        C6429s.f21652a.getClass();
                        break;
                    }
                    return enumC18475a;
                case 4:
                    C8541r.m11034b(obj);
                    C6429s c6429s5 = C6429s.f21652a;
                    EnumC6409g enumC6409g6 = EnumC6409g.NONE;
                    EnumC6401c enumC6401c4 = EnumC6401c.STOPPED;
                    c6429s5.getClass();
                    C6429s.m8672i(enumC6409g6, enumC6401c4);
                    return Unit.f64582a;
                case 5:
                    C8541r.m11034b(obj);
                    C6429s c6429s6 = C6429s.f21652a;
                    EnumC6409g enumC6409g7 = EnumC6409g.NONE;
                    EnumC6401c enumC6401c5 = EnumC6401c.STOPPED;
                    c6429s6.getClass();
                    C6429s.m8672i(enumC6409g7, enumC6401c5);
                    return Unit.f64582a;
                case 6:
                    enumC6409g2 = this.f23900a;
                    interfaceC4052G2 = (InterfaceC4052G) this.f23902c;
                    C8541r.m11034b(obj);
                    interfaceC25617r0.mo31949f((interfaceC25617r0.mo31950p() + 1) % 3);
                    interfaceC4052G = interfaceC4052G2;
                    enumC6409g = enumC6409g2;
                    C6429s.f21652a.getClass();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: Va.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f23913a;

        static {
            int[] iArr = new int[EnumC6409g.values().length];
            try {
                iArr[EnumC6409g.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6409g.ENTRY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6409g.WAIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC6409g.EXIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC6409g.CANCEL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f23913a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m9602a(final float f10, Pair pair, final long j10, final C2098c blur, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        Pair pair2;
        C19981l.m26525g(blur, "blur");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(297310984);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31814d(f10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            pair2 = pair;
            i11 |= c25613qMo31819i.mo31809O(pair2) ? 32 : 16;
        } else {
            pair2 = pair;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? c25613qMo31819i.mo31809O(blur) : c25613qMo31819i.mo31797C(blur) ? 2048 : 1024;
        }
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4289c interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
            c25613qMo31819i.mo31810P(52879051);
            boolean z10 = (i11 & 7168) == 2048 || ((i11 & 4096) != 0 && c25613qMo31819i.mo31797C(blur));
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z10 || objMo31795A == c26305a) {
                objMo31795A = new C0099e(blur, 3);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            AbstractC6983b0 abstractC6983b0M8659f = C6398a0.m8659f((InterfaceC21222a) objMo31795A, interfaceC4289c, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8205p = C5589f1.m8205p(C5589f1.m8212w(InterfaceC4280i.a.f14547a, null, 1), ((C4292f) pair2.getFirst()).f14580a, ((C4292f) pair2.getSecond()).f14580a);
            c25613qMo31819i.mo31810P(52887338);
            boolean zMo31809O = c25613qMo31819i.mo31809O(abstractC6983b0M8659f);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A2 == c26305a) {
                objMo31795A2 = new C6624H(abstractC6983b0M8659f, 1);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM8205p, (InterfaceC21233l) objMo31795A2);
            c25613qMo31819i.mo31810P(52894819);
            boolean z11 = ((i11 & 14) == 4) | ((i11 & 896) == 256);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (z11 || objMo31795A3 == c26305a) {
                objMo31795A3 = new InterfaceC21233l() { // from class: Va.c
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        C5656f drawWithCache = (C5656f) obj;
                        C19981l.m26525g(drawWithCache, "$this$drawWithCache");
                        final float f11 = f10 / 2;
                        Float fValueOf = Float.valueOf(0.4f);
                        long j11 = C7017y.f23611h;
                        Pair pair3 = new Pair(fValueOf, new C7017y(j11));
                        Float fValueOf2 = Float.valueOf(0.6f);
                        long j12 = j10;
                        final C6979Z c6979zM9463f = AbstractC7014v.a.m9463f(new Pair[]{pair3, new Pair(fValueOf2, new C7017y(C7017y.m9469b(j12, 0.0175f))), new Pair(Float.valueOf(0.70000005f), new C7017y(C7017y.m9469b(j12, 0.035f))), new Pair(Float.valueOf(0.74f), new C7017y(C7017y.m9469b(j12, 0.07f))), new Pair(Float.valueOf(0.8f), new C7017y(C7017y.m9469b(j12, 0.23333333f))), new Pair(Float.valueOf(0.82f), new C7017y(C7017y.m9469b(j12, 0.05f))), new Pair(Float.valueOf(1.0f), new C7017y(j11))}, 0L, f11, 10);
                        return drawWithCache.m8254d(new InterfaceC21233l() { // from class: Va.e
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj2) {
                                InterfaceC7566c onDrawWithContent = (InterfaceC7566c) obj2;
                                C19981l.m26525g(onDrawWithContent, "$this$onDrawWithContent");
                                InterfaceC7568e.m10038M1(onDrawWithContent, c6979zM9463f, f11, onDrawWithContent.mo10052t(), null, 14, 56);
                                return Unit.f64582a;
                            }
                        });
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            C5605l.m8222a(C5662l.m8257b(interfaceC4280iM9336a, (InterfaceC21233l) objMo31795A3), c25613qMo31819i, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final Pair pair3 = pair2;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Va.d
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    Pair pair4 = pair3;
                    long j11 = j10;
                    C2098c c2098c = blur;
                    C7069k.m9602a(f10, pair4, j11, c2098c, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m9603b(final float f10, final C6407f bubbleProperties, final Pair pair, final long j10, final float f11, final C6999j0 c6999j0, final C7006n c7006n, final C2098c bubbleBlur, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C6999j0 c6999j1;
        C19981l.m26525g(bubbleProperties, "bubbleProperties");
        C19981l.m26525g(bubbleBlur, "bubbleBlur");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1641906783);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31814d(f10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(bubbleProperties) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(pair) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f11) ? 16384 : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            c6999j1 = c6999j0;
            i11 |= c25613qMo31819i.mo31809O(c6999j1) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            c6999j1 = c6999j0;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c7006n) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= (16777216 & i10) == 0 ? c25613qMo31819i.mo31809O(bubbleBlur) : c25613qMo31819i.mo31797C(bubbleBlur) ? 8388608 : 4194304;
        }
        if ((4793491 & i11) == 4793490 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            final float fFloatValue = bubbleProperties.f21556d.m8661b().getFirst().floatValue();
            if (fFloatValue > 0.0f) {
                InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f);
                c25613qMo31819i.mo31810P(864163054);
                boolean zMo31797C = ((57344 & i11) == 16384) | c25613qMo31819i.mo31797C(bubbleProperties) | c25613qMo31819i.mo31814d(fFloatValue);
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new InterfaceC21233l() { // from class: Va.g
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                            C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                            graphicsLayer.mo9340F(f11);
                            C6407f c6407f = bubbleProperties;
                            graphicsLayer.mo9355r0(c6407f.f21554b.m8661b().getFirst().floatValue());
                            graphicsLayer.mo9351f1(c6407f.f21554b.m8661b().getSecond().floatValue());
                            graphicsLayer.mo9354r(fFloatValue);
                            graphicsLayer.mo9356v0(false);
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM8193d, (InterfaceC21233l) objMo31795A);
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                int i12 = i11;
                int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM9336a, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                int i13 = i12 >> 3;
                int i14 = (i12 & 14) | (i13 & 112);
                int i15 = i12 >> 12;
                m9602a(f10, pair, j10, bubbleBlur, c25613qMo31819i, (i13 & 896) | i14 | 4096 | (i15 & 7168));
                c25613qMo31819i = c25613qMo31819i;
                m9604c(f10, pair, c7006n, c6999j1, c25613qMo31819i, i14 | (i15 & 896) | ((i12 >> 6) & 7168));
                c25613qMo31819i.m31917Y(true);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Va.h
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    Pair pair2 = pair;
                    C6999j0 c6999j2 = c6999j0;
                    C7006n c7006n2 = c7006n;
                    C2098c c2098c = bubbleBlur;
                    C7069k.m9603b(f10, bubbleProperties, pair2, j10, f11, c6999j2, c7006n2, c2098c, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m9604c(final float f10, final Pair pair, final C7006n c7006n, final C6999j0 c6999j0, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1125227989);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31814d(f10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(pair) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c7006n) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c6999j0) ? 2048 : 1024;
        }
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            final C6422m0 c6422m0 = (C6422m0) c25613qMo31819i.mo31835y(C6390T.f21501a);
            InterfaceC4280i interfaceC4280iM8205p = C5589f1.m8205p(C5589f1.m8212w(InterfaceC4280i.a.f14547a, null, 1), ((C4292f) pair.getFirst()).f14580a, ((C4292f) pair.getSecond()).f14580a);
            c25613qMo31819i.mo31810P(711790374);
            boolean z10 = (i11 & 896) == 256;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z10 || objMo31795A == c26305a) {
                objMo31795A = new C5546M0(c7006n, 4);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM8205p, (InterfaceC21233l) objMo31795A);
            c25613qMo31819i.mo31810P(711794755);
            boolean zMo31809O = ((i11 & 14) == 4) | c25613qMo31819i.mo31809O(c6422m0) | ((i11 & 7168) == 2048);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21233l() { // from class: Va.i
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        C5656f drawWithCache = (C5656f) obj;
                        C19981l.m26525g(drawWithCache, "$this$drawWithCache");
                        float f11 = f10;
                        final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L);
                        final C7573j c7573j = new C7573j(1, 0, f11 * 0.3f, 0.0f, 26);
                        float f12 = 2;
                        float f13 = f11 / f12;
                        final long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (drawWithCache.f19163a.mo8250c() >> 32)) / f12) - f13)) << 32) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (drawWithCache.f19163a.mo8250c() & 4294967295L)) / f12) - f13)) & 4294967295L);
                        final C6999j0 c6999j1 = c6999j0;
                        final C6422m0 c6422m1 = c6422m0;
                        return drawWithCache.m8254d(new InterfaceC21233l() { // from class: Va.b
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj2) throws Throwable {
                                long j10;
                                long j11 = jFloatToRawIntBits2;
                                long j12 = jFloatToRawIntBits;
                                C6422m0 c6422m2 = c6422m1;
                                InterfaceC7566c onDrawWithContent = (InterfaceC7566c) obj2;
                                C19981l.m26525g(onDrawWithContent, "$this$onDrawWithContent");
                                C7564a.b bVarMo10004E1 = onDrawWithContent.mo10004E1();
                                long jM10022d = bVarMo10004E1.m10022d();
                                bVarMo10004E1.m10019a().save();
                                try {
                                    C7565b c7565b = bVarMo10004E1.f25717a;
                                    c7565b.mo10030d(c7565b.mo10034t(), 45.0f);
                                    c7565b.mo10028b(0.3f, 0.25f, c7565b.mo10034t());
                                    InterfaceC7570g.m10053e(c7565b, -100.0f, 0.0f, 2);
                                    try {
                                        InterfaceC7568e.m10049w1(onDrawWithContent, C7017y.m9469b(c6422m2.f21614n, 0.3f), 200.0f, 360.0f, false, j11, j12, 0.0f, null, 0, 960);
                                        C1787a.m3023i(bVarMo10004E1, jM10022d);
                                        C6999j0 c6999j2 = c6999j1;
                                        C7573j c7573j2 = c7573j;
                                        C7564a.b bVarMo10004E2 = onDrawWithContent.mo10004E1();
                                        long jM10022d2 = bVarMo10004E2.m10022d();
                                        bVarMo10004E2.m10019a().save();
                                        try {
                                            Unit unit = Unit.f64582a;
                                            onDrawWithContent.mo10003E0(c6999j2, j11, j12, c7573j2);
                                            return Unit.f64582a;
                                        } finally {
                                            C1787a.m3023i(bVarMo10004E2, jM10022d2);
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        j10 = jM10022d;
                                        C1787a.m3023i(bVarMo10004E1, j10);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    j10 = jM10022d;
                                }
                            }
                        });
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C5605l.m8222a(C5662l.m8257b(interfaceC4280iM9336a, (InterfaceC21233l) objMo31795A2), c25613qMo31819i, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Va.j
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    Pair pair2 = pair;
                    C7006n c7006n2 = c7006n;
                    C6999j0 c6999j1 = c6999j0;
                    C7069k.m9604c(f10, pair2, c7006n2, c6999j1, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m9605d(final float f10, final List list, final Pair pair, final float f11, final C6999j0 c6999j0, final C7006n c7006n, final List list2, final int i10, final List list3, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1473156531);
        float f12 = f10;
        if ((i11 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31814d(f12) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(list) ? 32 : 16;
        }
        Pair pair2 = pair;
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(pair2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31814d(f11) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        C6999j0 c6999j1 = c6999j0;
        if ((i11 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c6999j1) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        C7006n c7006n2 = c7006n;
        if ((196608 & i11) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c7006n2) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i11) == 0) {
            i12 |= c25613qMo31819i.mo31797C(list2) ? 1048576 : 524288;
        }
        if ((100663296 & i11) == 0) {
            i12 |= c25613qMo31819i.mo31797C(list3) ? 67108864 : 33554432;
        }
        if ((34153619 & i12) == 34153618 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-54202939);
            int i13 = 0;
            while (i13 < 3) {
                int i14 = i12 << 3;
                C25613q c25613q2 = c25613qMo31819i;
                m9603b(f12, (C6407f) list.get(i13), pair2, ((C7017y) list3.get(i13)).f23614a, f11, c6999j1, c7006n2, (C2098c) list2.get(i13), c25613q2, (i14 & 3670016) | (i12 & 910) | (i14 & 57344) | (i14 & 458752) | 16777216);
                i13++;
                f12 = f10;
                pair2 = pair;
                c6999j1 = c6999j0;
                c7006n2 = c7006n;
                c25613qMo31819i = c25613q2;
            }
            c25613q = c25613qMo31819i;
            c25613q.m31917Y(false);
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Va.f
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    Pair pair3 = pair;
                    C6999j0 c6999j2 = c6999j0;
                    C7006n c7006n3 = c7006n;
                    int i15 = i10;
                    List list4 = list3;
                    C7069k.m9605d(f10, list, pair3, f11, c6999j2, c7006n3, list2, i15, list4, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static final void m9606e(Pair<C4292f, C4292f> pair, C6423n params, InterfaceC25604n interfaceC25604n, int i10) {
        Object obj;
        InterfaceC25623t0 interfaceC25623t0;
        List list;
        C19981l.m26525g(params, "params");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-247558611);
        int i11 = (i10 & 6) == 0 ? (c25613qMo31819i.mo31809O(pair) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(params) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C6429s.f21652a.getClass();
            InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(C6429s.f21655d, c25613qMo31819i);
            boolean z10 = C10075n.m14383q0(new EnumC6409g[]{EnumC6409g.ENTRY, EnumC6409g.WAIT, EnumC6409g.EXIT, EnumC6409g.CANCEL}).contains(((C6397a) interfaceC25623t0M1089c.getValue()).f21521a) && ((C6397a) interfaceC25623t0M1089c.getValue()).f21522b == EnumC6401c.RUNNING;
            c25613qMo31819i.mo31810P(-1018041248);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C25506A0(2);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25617r0 interfaceC25617r0 = (InterfaceC25617r0) objMo31795A;
            Object objM3855d = C2448C.m3855d(-1018039282, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                ArrayList arrayList = new ArrayList(3);
                int i12 = 0;
                for (int i13 = 3; i12 < i13; i13 = 3) {
                    String strValueOf = String.valueOf(i12);
                    C2098c c2098cM3484a = C2104e.m3484a(0.8f);
                    EnumC6409g enumC6409g = EnumC6409g.NONE;
                    arrayList.add(new C6407f(strValueOf, new AbstractC6399b.d(1.0f, c2098cM3484a, m9611j(enumC6409g), m9608g(enumC6409g)), null, new AbstractC6399b.d(0.0f, C2104e.m3484a(0.0f), m9610i(enumC6409g), m9607f(enumC6409g)), null, null, 52));
                    i12++;
                }
                c25613qMo31819i.mo31830t(arrayList);
                obj = arrayList;
            } else {
                obj = objM3855d;
            }
            List list2 = (List) obj;
            int i14 = 0;
            Object objM3855d2 = C2448C.m3855d(-1018037036, c25613qMo31819i, false);
            Object obj2 = objM3855d2;
            if (objM3855d2 == c26305a) {
                ArrayList arrayList2 = new ArrayList(3);
                int i15 = 0;
                for (int i16 = 3; i15 < i16; i16 = 3) {
                    arrayList2.add(new C2098c(new C4292f(i14), C2118i1.f6835c, null, 12));
                    i15++;
                    i14 = 0;
                }
                c25613qMo31819i.mo31830t(arrayList2);
                obj2 = arrayList2;
            }
            List list3 = (List) obj2;
            c25613qMo31819i.m31917Y(false);
            Boolean boolValueOf = Boolean.valueOf(z10);
            c25613qMo31819i.mo31810P(-1018027337);
            boolean zMo31813c = c25613qMo31819i.mo31813c(z10) | c25613qMo31819i.mo31809O(interfaceC25623t0M1089c) | c25613qMo31819i.mo31797C(list2) | c25613qMo31819i.mo31797C(list3);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31813c || objMo31795A2 == c26305a) {
                interfaceC25623t0 = interfaceC25623t0M1089c;
                list = list3;
                a aVar = new a(z10, list2, list, interfaceC25623t0, interfaceC25617r0, null);
                c25613qMo31819i.mo31830t(aVar);
                objMo31795A2 = aVar;
            } else {
                interfaceC25623t0 = interfaceC25623t0M1089c;
                list = list3;
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(boolValueOf, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            int iMo31950p = interfaceC25617r0.mo31950p();
            float f10 = C6423n.f21616g;
            EnumC6409g bubbleState = (EnumC6409g) ((C6397a) interfaceC25623t0.getValue()).f21521a;
            C19981l.m26525g(bubbleState, "bubbleState");
            m9605d(params.f21623c, list2, pair, params.f21624d, params.f21626f, params.f21625e, list, iMo31950p, C6423n.f21620k, c25613qMo31819i, (i11 << 6) & 896);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6945q(pair, params, i10);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC2041A m9607f(EnumC6409g enumC6409g) {
        EnumC6409g enumC6409g2 = EnumC6409g.WAIT;
        int i10 = 2250;
        int i11 = (enumC6409g == enumC6409g2 || enumC6409g == EnumC6409g.EXIT) ? 2250 : 500;
        int i12 = i11 + 500;
        if (enumC6409g != enumC6409g2 && enumC6409g != EnumC6409g.EXIT) {
            i10 = 500;
        }
        int i13 = i12 + i10;
        int i14 = b.f23913a[enumC6409g.ordinal()];
        if (i14 == 1 || i14 == 2 || i14 == 3) {
            return C6378G.m8652a(0, i11, i12, i13, Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(0.6f), Float.valueOf(m9610i(enumC6409g)));
        }
        if (i14 == 4) {
            return C6378G.m8652a(0, i11, i12, C1491f.m2560a(i13, i12, 4, i12), Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(0.6f), Float.valueOf(m9610i(enumC6409g)));
        }
        if (i14 != 5) {
            return C2128m.m3509f(0, 0, null, 6);
        }
        C2086X.b bVar = new C2086X.b();
        bVar.f6754a = 500;
        bVar.m3473b(0, Float.valueOf(0.0f)).f472b = C6423n.f21619j;
        bVar.m3473b(bVar.f6754a, Float.valueOf(1.0f));
        Unit unit = Unit.f64582a;
        return new C2086X(bVar);
    }

    /* JADX INFO: renamed from: g */
    public static final InterfaceC2041A m9608g(EnumC6409g enumC6409g) {
        EnumC6409g enumC6409g2 = EnumC6409g.WAIT;
        int i10 = (enumC6409g == enumC6409g2 || enumC6409g == EnumC6409g.EXIT) ? 2250 : 500;
        int i11 = i10 + 500;
        int i12 = i10 + 2750;
        int i13 = b.f23913a[enumC6409g.ordinal()];
        if (i13 == 1 || i13 == 2 || i13 == 3) {
            return C6378G.m8652a(0, i10, i11, i12, Float.valueOf(enumC6409g == enumC6409g2 ? 1.5f : 0.8f), Float.valueOf(1.7f), Float.valueOf(1.8f), Float.valueOf(m9611j(enumC6409g)));
        }
        if (i13 == 4) {
            return C6378G.m8652a(0, i10, i11, C1491f.m2560a(i12, i11, 4, i11), Float.valueOf(1.5f), Float.valueOf(1.7f), Float.valueOf(1.8f), Float.valueOf(m9611j(enumC6409g)));
        }
        if (i13 != 5) {
            return C2128m.m3509f(0, 0, null, 6);
        }
        C2086X.b bVar = new C2086X.b();
        bVar.f6754a = 500;
        bVar.m3473b(0, Float.valueOf(3.0f)).f472b = C6423n.f21619j;
        bVar.m3473b(bVar.f6754a, Float.valueOf(1.5f));
        Unit unit = Unit.f64582a;
        return new C2086X(bVar);
    }

    /* JADX INFO: renamed from: h */
    public static final float m9609h(EnumC6409g enumC6409g) {
        int i10 = b.f23913a[enumC6409g.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
            return C6423n.f21617h.get(3).f14580a;
        }
        return i10 != 5 ? C6423n.f21617h.get(0).f14580a : C6423n.f21617h.get(0).f14580a;
    }

    /* JADX INFO: renamed from: i */
    public static final float m9610i(EnumC6409g enumC6409g) {
        int i10 = b.f23913a[enumC6409g.ordinal()];
        return (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? 0.0f : 1.0f;
    }

    /* JADX INFO: renamed from: j */
    public static final float m9611j(EnumC6409g enumC6409g) {
        int i10 = b.f23913a[enumC6409g.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
            return 3.0f;
        }
        return i10 != 5 ? 1.0f : 1.5f;
    }
}
