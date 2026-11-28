package Va;

import Ck.C1031p;
import H.C1151a;
import I.C1231c;
import I.C1235e;
import I.C1251m;
import I.C1255o;
import I.X;
import I.i1;
import Nj.G;
import Qj.m0;
import S.C2062f1;
import S.C2076l;
import S.M0;
import Sa.C2132f;
import Ta.AbstractC2377b;
import Ta.C2376a;
import Ta.C2381f;
import Ta.C2389n;
import Ta.C2393s;
import Ta.EnumC2378c;
import Ta.EnumC2382g;
import Ta.T;
import Ta.a0;
import U5.H;
import V.C2526q;
import V0.AbstractC2555v;
import V0.C2548n;
import V0.C2558y;
import V0.L;
import V0.M;
import V0.Z;
import V0.b0;
import V0.j0;
import android.graphics.Shader;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p312p1.C5675o0;
import p506z0.A0;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6996r0;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderGenerationBubbleKt$MetalShaderGenerationBubble$1$1", f = "MetalShaderGenerationBubble.kt", l = {135, BR.footnote, BR.hasVariation, 172, BR.hometown, BR.imageHeight}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public EnumC2382g f23596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f23597b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f23598c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f23599d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ List<C2381f> f23600e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ List<C1231c<O1.f, C1255o>> f23601f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f23602g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ InterfaceC6996r0 f23603h;

        /* JADX INFO: renamed from: Va.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0246a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f23604a;

            static {
                int[] iArr = new int[EnumC2382g.values().length];
                try {
                    iArr[EnumC2382g.ENTRY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC2382g.WAIT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC2382g.EXIT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC2382g.CANCEL.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f23604a = iArr;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderGenerationBubbleKt$MetalShaderGenerationBubble$1$1$interrupted$1", f = "MetalShaderGenerationBubble.kt", l = {BR.foregroundDrawable}, m = "invokeSuspend")
        public static final class b extends p150gi.i implements p308oi.p<G, Continuation<? super EnumC2382g>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f23605a;

            /* JADX INFO: renamed from: Va.k$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderGenerationBubbleKt$MetalShaderGenerationBubble$1$1$interrupted$1$2", f = "MetalShaderGenerationBubble.kt", l = {}, m = "invokeSuspend")
            public static final class C0247a extends p150gi.i implements p308oi.p<EnumC2382g, Continuation<? super Boolean>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f23606a;

                public C0247a() {
                    throw null;
                }

                @Override // p150gi.a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0247a c0247a = new C0247a(2, continuation);
                    c0247a.f23606a = obj;
                    return c0247a;
                }

                @Override // p308oi.p
                public final Object invoke(EnumC2382g enumC2382g, Continuation<? super Boolean> continuation) {
                    return ((C0247a) create(enumC2382g, continuation)).invokeSuspend(Unit.f62964a);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    p020ai.r.b(obj);
                    EnumC2382g enumC2382g = (EnumC2382g) this.f23606a;
                    return Boolean.valueOf(enumC2382g == EnumC2382g.EXIT || enumC2382g == EnumC2382g.CANCEL);
                }
            }

            public b() {
                throw null;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(2, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super EnumC2382g> continuation) {
                return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f23605a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                    return obj;
                }
                p020ai.r.b(obj);
                m0 m0VarL = C4.f.l(new C2132f(1));
                C0247a c0247a = new C0247a(2, null);
                this.f23605a = 1;
                Object objW = Q0.w(m0VarL, c0247a, this);
                return objW == aVar ? aVar : objW;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderGenerationBubbleKt$MetalShaderGenerationBubble$1$1$interrupted$2", f = "MetalShaderGenerationBubble.kt", l = {BR.heroArtwork}, m = "invokeSuspend")
        public static final class c extends p150gi.i implements p308oi.p<G, Continuation<? super EnumC2382g>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f23607a;

            /* JADX INFO: renamed from: Va.k$a$c$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderGenerationBubbleKt$MetalShaderGenerationBubble$1$1$interrupted$2$2", f = "MetalShaderGenerationBubble.kt", l = {}, m = "invokeSuspend")
            public static final class C0248a extends p150gi.i implements p308oi.p<EnumC2382g, Continuation<? super Boolean>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f23608a;

                public C0248a() {
                    throw null;
                }

                @Override // p150gi.a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0248a c0248a = new C0248a(2, continuation);
                    c0248a.f23608a = obj;
                    return c0248a;
                }

                @Override // p308oi.p
                public final Object invoke(EnumC2382g enumC2382g, Continuation<? super Boolean> continuation) {
                    return ((C0248a) create(enumC2382g, continuation)).invokeSuspend(Unit.f62964a);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    p020ai.r.b(obj);
                    EnumC2382g enumC2382g = (EnumC2382g) this.f23608a;
                    return Boolean.valueOf(enumC2382g == EnumC2382g.EXIT || enumC2382g == EnumC2382g.CANCEL);
                }
            }

            public c() {
                throw null;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(2, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super EnumC2382g> continuation) {
                return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f23607a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                    return obj;
                }
                p020ai.r.b(obj);
                m0 m0VarL = C4.f.l(new C1031p(3));
                C0248a c0248a = new C0248a(2, null);
                this.f23607a = 1;
                Object objW = Q0.w(m0VarL, c0248a, this);
                return objW == aVar ? aVar : objW;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z10, List list, List list2, InterfaceC7000t0 interfaceC7000t0, InterfaceC6996r0 interfaceC6996r0, Continuation continuation) {
            super(2, continuation);
            this.f23599d = z10;
            this.f23600e = list;
            this.f23601f = list2;
            this.f23602g = interfaceC7000t0;
            this.f23603h = interfaceC6996r0;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            InterfaceC7000t0 interfaceC7000t0 = this.f23602g;
            a aVar = new a(this.f23599d, this.f23600e, this.f23601f, interfaceC7000t0, this.f23603h, continuation);
            aVar.f23598c = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
        
            if (Nj.S.b(500, r20) == r1) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x01e3, code lost:
        
            if (Nj.S.b(5000, r20) == r1) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x0207, code lost:
        
            if (r3 == r1) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x0225, code lost:
        
            if (r2 == r1) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:79:0x024d, code lost:
        
            if (r3.c(r20) == r1) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:83:0x026d, code lost:
        
            if (((Ta.C2376a) Ta.C2393s.f21389d.f16135a.getValue()).f21257b != Ta.EnumC2378c.RUNNING) goto L90;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x020e -> B:82:0x025a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x022c -> B:76:0x022f). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x024d -> B:81:0x0250). Please report as a decompilation issue!!! */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 698
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: Va.k.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23609a;

        static {
            int[] iArr = new int[EnumC2382g.values().length];
            try {
                iArr[EnumC2382g.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2382g.ENTRY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2382g.WAIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC2382g.EXIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC2382g.CANCEL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f23609a = iArr;
        }
    }

    public static final void a(final float f10, Pair pair, final long j10, final C1231c blur, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        Pair pair2;
        kotlin.jvm.internal.l.g(blur, "blur");
        C6994q c6994qI = interfaceC6988n.i(297310984);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.d(f10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            pair2 = pair;
            i11 |= c6994qI.O(pair2) ? 32 : 16;
        } else {
            pair2 = pair;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.f(j10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? c6994qI.O(blur) : c6994qI.C(blur) ? 2048 : 1024;
        }
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O1.c cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
            c6994qI.P(52879051);
            boolean z10 = (i11 & 7168) == 2048 || ((i11 & 4096) != 0 && c6994qI.C(blur));
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z10 || objA == c0912a) {
                objA = new Aa.e(blur, 3);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            b0 b0VarF = a0.f((p308oi.a) objA, cVar, c6994qI);
            O0.i iVarP = C2062f1.p(C2062f1.w(O0.i.a.f14365a, null, 1), ((O1.f) pair2.getFirst()).f14397a, ((O1.f) pair2.getSecond()).f14397a);
            c6994qI.P(52887338);
            boolean zO = c6994qI.O(b0VarF);
            Object objA2 = c6994qI.A();
            if (zO || objA2 == c0912a) {
                objA2 = new H(b0VarF, 1);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            O0.i iVarA = L.a(iVarP, (p308oi.l) objA2);
            c6994qI.P(52894819);
            boolean z11 = ((i11 & 14) == 4) | ((i11 & 896) == 256);
            Object objA3 = c6994qI.A();
            if (z11 || objA3 == c0912a) {
                objA3 = new p308oi.l() { // from class: Va.c
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        S0.f drawWithCache = (S0.f) obj;
                        kotlin.jvm.internal.l.g(drawWithCache, "$this$drawWithCache");
                        final float f11 = f10 / 2;
                        Float fValueOf = Float.valueOf(0.4f);
                        long j11 = C2558y.f23310h;
                        Pair pair3 = new Pair(fValueOf, new C2558y(j11));
                        Float fValueOf2 = Float.valueOf(0.6f);
                        long j12 = j10;
                        final Z zF = AbstractC2555v.a.f(new Pair[]{pair3, new Pair(fValueOf2, new C2558y(C2558y.b(j12, 0.0175f))), new Pair(Float.valueOf(0.70000005f), new C2558y(C2558y.b(j12, 0.035f))), new Pair(Float.valueOf(0.74f), new C2558y(C2558y.b(j12, 0.07f))), new Pair(Float.valueOf(0.8f), new C2558y(C2558y.b(j12, 0.23333333f))), new Pair(Float.valueOf(0.82f), new C2558y(C2558y.b(j12, 0.05f))), new Pair(Float.valueOf(1.0f), new C2558y(j11))}, 0L, f11, 10);
                        return drawWithCache.d(new p308oi.l() { // from class: Va.e
                            @Override // p308oi.l
                            public final Object invoke(Object obj2) {
                                X0.c onDrawWithContent = (X0.c) obj2;
                                kotlin.jvm.internal.l.g(onDrawWithContent, "$this$onDrawWithContent");
                                X0.e.M1(onDrawWithContent, zF, f11, onDrawWithContent.t(), null, 14, 56);
                                return Unit.f62964a;
                            }
                        });
                    }
                };
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            C2076l.a(S0.l.b(iVarA, (p308oi.l) objA3), c6994qI, 0);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final Pair pair3 = pair2;
            s0A0.f85921d = new p308oi.p() { // from class: Va.d
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    Pair pair4 = pair3;
                    long j11 = j10;
                    C1231c c1231c = blur;
                    k.a(f10, pair4, j11, c1231c, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final float f10, final C2381f bubbleProperties, final Pair pair, final long j10, final float f11, final j0 j0Var, final C2548n c2548n, final C1231c bubbleBlur, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        j0 j0Var2;
        kotlin.jvm.internal.l.g(bubbleProperties, "bubbleProperties");
        kotlin.jvm.internal.l.g(bubbleBlur, "bubbleBlur");
        C6994q c6994qI = interfaceC6988n.i(-1641906783);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.d(f10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(bubbleProperties) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(pair) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.f(j10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.d(f11) ? 16384 : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            j0Var2 = j0Var;
            i11 |= c6994qI.O(j0Var2) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            j0Var2 = j0Var;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.O(c2548n) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= (16777216 & i10) == 0 ? c6994qI.O(bubbleBlur) : c6994qI.C(bubbleBlur) ? 8388608 : 4194304;
        }
        if ((4793491 & i11) == 4793490 && c6994qI.j()) {
            c6994qI.I();
        } else {
            final float fFloatValue = bubbleProperties.f21291d.b().getFirst().floatValue();
            if (fFloatValue > 0.0f) {
                O0.i iVarD = C2062f1.d(O0.i.a.f14365a, 1.0f);
                c6994qI.P(864163054);
                boolean zC = ((57344 & i11) == 16384) | c6994qI.C(bubbleProperties) | c6994qI.d(fFloatValue);
                Object objA = c6994qI.A();
                if (zC || objA == InterfaceC6988n.a.f86081a) {
                    objA = new p308oi.l() { // from class: Va.g
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            M graphicsLayer = (M) obj;
                            kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                            graphicsLayer.F(f11);
                            C2381f c2381f = bubbleProperties;
                            graphicsLayer.r0(c2381f.f21289b.b().getFirst().floatValue());
                            graphicsLayer.f1(c2381f.f21289b.b().getSecond().floatValue());
                            graphicsLayer.r(fFloatValue);
                            graphicsLayer.v0(false);
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                O0.i iVarA = L.a(iVarD, (p308oi.l) objA);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
                int i12 = i11;
                int iHashCode = Long.hashCode(c6994qI.f86140T);
                J0 j0T = c6994qI.T();
                O0.i iVarC = O0.h.c(iVarA, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
                int i13 = i12 >> 3;
                int i14 = (i12 & 14) | (i13 & 112);
                int i15 = i12 >> 12;
                a(f10, pair, j10, bubbleBlur, c6994qI, (i13 & 896) | i14 | 4096 | (i15 & 7168));
                c6994qI = c6994qI;
                c(f10, pair, c2548n, j0Var2, c6994qI, i14 | (i15 & 896) | ((i12 >> 6) & 7168));
                c6994qI.Y(true);
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Va.h
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    Pair pair2 = pair;
                    j0 j0Var3 = j0Var;
                    C2548n c2548n2 = c2548n;
                    C1231c c1231c = bubbleBlur;
                    k.b(f10, bubbleProperties, pair2, j10, f11, j0Var3, c2548n2, c1231c, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final float f10, final Pair pair, final C2548n c2548n, final j0 j0Var, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(1125227989);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.d(f10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(pair) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(c2548n) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(j0Var) ? 2048 : 1024;
        }
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            final Ta.m0 m0Var = (Ta.m0) c6994qI.y(T.f21236a);
            O0.i iVarP = C2062f1.p(C2062f1.w(O0.i.a.f14365a, null, 1), ((O1.f) pair.getFirst()).f14397a, ((O1.f) pair.getSecond()).f14397a);
            c6994qI.P(711790374);
            boolean z10 = (i11 & 896) == 256;
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z10 || objA == c0912a) {
                objA = new M0(c2548n, 4);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarA = L.a(iVarP, (p308oi.l) objA);
            c6994qI.P(711794755);
            boolean zO = ((i11 & 14) == 4) | c6994qI.O(m0Var) | ((i11 & 7168) == 2048);
            Object objA2 = c6994qI.A();
            if (zO || objA2 == c0912a) {
                objA2 = new p308oi.l() { // from class: Va.i
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        S0.f drawWithCache = (S0.f) obj;
                        kotlin.jvm.internal.l.g(drawWithCache, "$this$drawWithCache");
                        float f11 = f10;
                        final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L);
                        final X0.j jVar = new X0.j(1, 0, f11 * 0.3f, 0.0f, 26);
                        float f12 = 2;
                        float f13 = f11 / f12;
                        final long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (drawWithCache.f18920a.c() >> 32)) / f12) - f13)) << 32) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (drawWithCache.f18920a.c() & 4294967295L)) / f12) - f13)) & 4294967295L);
                        final j0 j0Var2 = j0Var;
                        final Ta.m0 m0Var2 = m0Var;
                        return drawWithCache.d(new p308oi.l() { // from class: Va.b
                            @Override // p308oi.l
                            public final Object invoke(Object obj2) throws Throwable {
                                long j10;
                                long j11 = jFloatToRawIntBits2;
                                long j12 = jFloatToRawIntBits;
                                Ta.m0 m0Var3 = m0Var2;
                                X0.c onDrawWithContent = (X0.c) obj2;
                                kotlin.jvm.internal.l.g(onDrawWithContent, "$this$onDrawWithContent");
                                X0.a.b bVarE1 = onDrawWithContent.E1();
                                long jD = bVarE1.d();
                                bVarE1.a().save();
                                try {
                                    X0.b bVar = bVarE1.f25374a;
                                    bVar.d(bVar.t(), 45.0f);
                                    bVar.b(0.3f, 0.25f, bVar.t());
                                    X0.g.e(bVar, -100.0f, 0.0f, 2);
                                    try {
                                        X0.e.w1(onDrawWithContent, C2558y.b(m0Var3.f21348n, 0.3f), 200.0f, 360.0f, false, j11, j12, 0.0f, null, 0, 960);
                                        C1151a.i(bVarE1, jD);
                                        j0 j0Var3 = j0Var2;
                                        X0.j jVar2 = jVar;
                                        X0.a.b bVarE2 = onDrawWithContent.E1();
                                        long jD2 = bVarE2.d();
                                        bVarE2.a().save();
                                        try {
                                            Unit unit = Unit.f62964a;
                                            onDrawWithContent.E0(j0Var3, j11, j12, jVar2);
                                            return Unit.f62964a;
                                        } finally {
                                            C1151a.i(bVarE2, jD2);
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        j10 = jD;
                                        C1151a.i(bVarE1, j10);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    j10 = jD;
                                }
                            }
                        });
                    }
                };
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            C2076l.a(S0.l.b(iVarA, (p308oi.l) objA2), c6994qI, 0);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Va.j
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    Pair pair2 = pair;
                    C2548n c2548n2 = c2548n;
                    j0 j0Var2 = j0Var;
                    k.c(f10, pair2, c2548n2, j0Var2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(final float f10, final List list, final Pair pair, final float f11, final j0 j0Var, final C2548n c2548n, final List list2, final int i10, final List list3, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(1473156531);
        float f12 = f10;
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.d(f12) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.C(list) ? 32 : 16;
        }
        Pair pair2 = pair;
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(pair2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c6994qI.d(f11) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        j0 j0Var2 = j0Var;
        if ((i11 & 24576) == 0) {
            i12 |= c6994qI.O(j0Var2) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        C2548n c2548n2 = c2548n;
        if ((196608 & i11) == 0) {
            i12 |= c6994qI.O(c2548n2) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i11) == 0) {
            i12 |= c6994qI.C(list2) ? 1048576 : 524288;
        }
        if ((100663296 & i11) == 0) {
            i12 |= c6994qI.C(list3) ? 67108864 : 33554432;
        }
        if ((34153619 & i12) == 34153618 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            O0.i iVarD = C2062f1.d(O0.i.a.f14365a, 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarD, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(-54202939);
            int i13 = 0;
            while (i13 < 3) {
                int i14 = i12 << 3;
                C6994q c6994q2 = c6994qI;
                b(f12, (C2381f) list.get(i13), pair2, ((C2558y) list3.get(i13)).f23313a, f11, j0Var2, c2548n2, (C1231c) list2.get(i13), c6994q2, (i14 & 3670016) | (i12 & 910) | (i14 & 57344) | (i14 & 458752) | 16777216);
                i13++;
                f12 = f10;
                pair2 = pair;
                j0Var2 = j0Var;
                c2548n2 = c2548n;
                c6994qI = c6994q2;
            }
            c6994q = c6994qI;
            c6994q.Y(false);
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Va.f
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    Pair pair3 = pair;
                    j0 j0Var3 = j0Var;
                    C2548n c2548n3 = c2548n;
                    int i15 = i10;
                    List list4 = list3;
                    k.d(f10, list, pair3, f11, j0Var3, c2548n3, list2, i15, list4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void e(Pair<O1.f, O1.f> pair, C2389n params, InterfaceC6988n interfaceC6988n, int i10) {
        Object obj;
        InterfaceC7000t0 interfaceC7000t0;
        List list;
        kotlin.jvm.internal.l.g(params, "params");
        C6994q c6994qI = interfaceC6988n.i(-247558611);
        int i11 = (i10 & 6) == 0 ? (c6994qI.O(pair) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(params) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            C2393s.f21386a.getClass();
            InterfaceC7000t0 interfaceC7000t0C = C4.f.c(C2393s.f21389d, c6994qI);
            boolean z10 = p042bi.n.q0(new EnumC2382g[]{EnumC2382g.ENTRY, EnumC2382g.WAIT, EnumC2382g.EXIT, EnumC2382g.CANCEL}).contains(((C2376a) interfaceC7000t0C.getValue()).f21256a) && ((C2376a) interfaceC7000t0C.getValue()).f21257b == EnumC2378c.RUNNING;
            c6994qI.P(-1018041248);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new A0(2);
                c6994qI.t(objA);
            }
            InterfaceC6996r0 interfaceC6996r0 = (InterfaceC6996r0) objA;
            Object objD = J3.C.d(-1018039282, c6994qI, false);
            if (objD == c0912a) {
                ArrayList arrayList = new ArrayList(3);
                int i12 = 0;
                for (int i13 = 3; i12 < i13; i13 = 3) {
                    String strValueOf = String.valueOf(i12);
                    C1231c c1231cA = C1235e.a(0.8f);
                    EnumC2382g enumC2382g = EnumC2382g.NONE;
                    arrayList.add(new C2381f(strValueOf, new AbstractC2377b.d(1.0f, c1231cA, j(enumC2382g), g(enumC2382g)), null, new AbstractC2377b.d(0.0f, C1235e.a(0.0f), i(enumC2382g), f(enumC2382g)), null, null, 52));
                    i12++;
                }
                c6994qI.t(arrayList);
                obj = arrayList;
            } else {
                obj = objD;
            }
            List list2 = (List) obj;
            int i14 = 0;
            Object objD2 = J3.C.d(-1018037036, c6994qI, false);
            Object obj2 = objD2;
            if (objD2 == c0912a) {
                ArrayList arrayList2 = new ArrayList(3);
                int i15 = 0;
                for (int i16 = 3; i15 < i16; i16 = 3) {
                    arrayList2.add(new C1231c(new O1.f(i14), i1.f6770c, null, 12));
                    i15++;
                    i14 = 0;
                }
                c6994qI.t(arrayList2);
                obj2 = arrayList2;
            }
            List list3 = (List) obj2;
            c6994qI.Y(false);
            Boolean boolValueOf = Boolean.valueOf(z10);
            c6994qI.P(-1018027337);
            boolean zC = c6994qI.c(z10) | c6994qI.O(interfaceC7000t0C) | c6994qI.C(list2) | c6994qI.C(list3);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                interfaceC7000t0 = interfaceC7000t0C;
                list = list3;
                a aVar = new a(z10, list2, list, interfaceC7000t0, interfaceC6996r0, null);
                c6994qI.t(aVar);
                objA2 = aVar;
            } else {
                interfaceC7000t0 = interfaceC7000t0C;
                list = list3;
            }
            c6994qI.Y(false);
            V.g(boolValueOf, (p308oi.p) objA2, c6994qI);
            int iP = interfaceC6996r0.p();
            float f10 = C2389n.f21350g;
            EnumC2382g bubbleState = (EnumC2382g) ((C2376a) interfaceC7000t0.getValue()).f21256a;
            kotlin.jvm.internal.l.g(bubbleState, "bubbleState");
            d(params.f21357c, list2, pair, params.f21358d, params.f21360f, params.f21359e, list, iP, C2389n.f21354k, c6994qI, (i11 << 6) & 896);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2526q(pair, params, i10);
        }
    }

    public static final I.A f(EnumC2382g enumC2382g) {
        EnumC2382g enumC2382g2 = EnumC2382g.WAIT;
        int i10 = 2250;
        int i11 = (enumC2382g == enumC2382g2 || enumC2382g == EnumC2382g.EXIT) ? 2250 : 500;
        int i12 = i11 + 500;
        if (enumC2382g != enumC2382g2 && enumC2382g != EnumC2382g.EXIT) {
            i10 = 500;
        }
        int i13 = i12 + i10;
        int i14 = b.f23609a[enumC2382g.ordinal()];
        if (i14 == 1 || i14 == 2 || i14 == 3) {
            return Ta.G.a(0, i11, i12, i13, Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(0.6f), Float.valueOf(i(enumC2382g)));
        }
        if (i14 == 4) {
            return Ta.G.a(0, i11, i12, G3.f.a(i13, i12, 4, i12), Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(0.6f), Float.valueOf(i(enumC2382g)));
        }
        if (i14 != 5) {
            return C1251m.f(0, 0, null, 6);
        }
        X.b bVar = new X.b();
        bVar.f6689a = 500;
        bVar.b(0, Float.valueOf(0.0f)).f500b = C2389n.f21353j;
        bVar.b(bVar.f6689a, Float.valueOf(1.0f));
        Unit unit = Unit.f62964a;
        return new X(bVar);
    }

    public static final I.A g(EnumC2382g enumC2382g) {
        EnumC2382g enumC2382g2 = EnumC2382g.WAIT;
        int i10 = (enumC2382g == enumC2382g2 || enumC2382g == EnumC2382g.EXIT) ? 2250 : 500;
        int i11 = i10 + 500;
        int i12 = i10 + 2750;
        int i13 = b.f23609a[enumC2382g.ordinal()];
        if (i13 == 1 || i13 == 2 || i13 == 3) {
            return Ta.G.a(0, i10, i11, i12, Float.valueOf(enumC2382g == enumC2382g2 ? 1.5f : 0.8f), Float.valueOf(1.7f), Float.valueOf(1.8f), Float.valueOf(j(enumC2382g)));
        }
        if (i13 == 4) {
            return Ta.G.a(0, i10, i11, G3.f.a(i12, i11, 4, i11), Float.valueOf(1.5f), Float.valueOf(1.7f), Float.valueOf(1.8f), Float.valueOf(j(enumC2382g)));
        }
        if (i13 != 5) {
            return C1251m.f(0, 0, null, 6);
        }
        X.b bVar = new X.b();
        bVar.f6689a = 500;
        bVar.b(0, Float.valueOf(3.0f)).f500b = C2389n.f21353j;
        bVar.b(bVar.f6689a, Float.valueOf(1.5f));
        Unit unit = Unit.f62964a;
        return new X(bVar);
    }

    public static final float h(EnumC2382g enumC2382g) {
        int i10 = b.f23609a[enumC2382g.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
            return C2389n.f21351h.get(3).f14397a;
        }
        return i10 != 5 ? C2389n.f21351h.get(0).f14397a : C2389n.f21351h.get(0).f14397a;
    }

    public static final float i(EnumC2382g enumC2382g) {
        int i10 = b.f23609a[enumC2382g.ordinal()];
        return (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? 0.0f : 1.0f;
    }

    public static final float j(EnumC2382g enumC2382g) {
        int i10 = b.f23609a[enumC2382g.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
            return 3.0f;
        }
        return i10 != 5 ? 1.0f : 1.5f;
    }
}
