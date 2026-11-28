package Ta;

import H.C1174l0;
import I.C1239g;
import I.C1251m;
import I.g1;
import K.V0;
import S.C2062f1;
import S.O0;
import Ua.C2452c;
import V0.AbstractC2555v;
import V0.C2558y;
import android.annotation.SuppressLint;
import android.content.res.Configuration;
import android.os.Build;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC2919q;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<H.U, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<String> f21311a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f21312b;

        public a(p308oi.a<String> aVar, boolean z10) {
            this.f21311a = aVar;
            this.f21312b = z10;
        }

        @Override // p308oi.q
        public final Unit invoke(H.U u9, InterfaceC6988n interfaceC6988n, Integer num) {
            H.U AnimatedVisibility = u9;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            num.intValue();
            kotlin.jvm.internal.l.g(AnimatedVisibility, "$this$AnimatedVisibility");
            C1174l0.b(this.f21311a.invoke(), null, C1251m.f(2000, 0, null, 6), null, H0.i.c(-1937204623, true, new i0(this.f21312b), interfaceC6988n2), interfaceC6988n2, 24960, 10);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<EnumC2380e, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Pair<O1.f, O1.f> f21313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C2392q f21314b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C2388m f21315c;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f21316a;

            static {
                int[] iArr = new int[EnumC2380e.values().length];
                try {
                    iArr[EnumC2380e.IDLE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC2380e.PRE_INPUT_INPUT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC2380e.GENERATION.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC2380e.TRACK.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f21316a = iArr;
            }
        }

        public b(Pair<O1.f, O1.f> pair, C2392q c2392q, C2388m c2388m) {
            this.f21313a = pair;
            this.f21314b = c2392q;
            this.f21315c = c2388m;
        }

        @Override // p308oi.q
        public final Unit invoke(EnumC2380e enumC2380e, InterfaceC6988n interfaceC6988n, Integer num) {
            EnumC2380e state = enumC2380e;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(state, "state");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC6988n2.O(state) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                int i10 = a.f21316a[state.ordinal()];
                Pair<O1.f, O1.f> pair = this.f21313a;
                if (i10 == 1) {
                    interfaceC6988n2.P(1438685317);
                    Ua.B.d(pair, this.f21314b, interfaceC6988n2, 0);
                    interfaceC6988n2.J();
                } else if (i10 == 2 || i10 == 3) {
                    interfaceC6988n2.P(1438956505);
                    Ua.B.c(pair, this.f21315c, interfaceC6988n2, 0);
                    interfaceC6988n2.J();
                } else {
                    if (i10 != 4) {
                        interfaceC6988n2.P(1431881099);
                        interfaceC6988n2.J();
                        throw new p020ai.n();
                    }
                    interfaceC6988n2.P(1439178000);
                    interfaceC6988n2.J();
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.PlaylistMetalShaderKt$PlaylistMetalShader$1$1", f = "PlaylistMetalShader.kt", l = {}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f21317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f21318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<String> f21319c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, InterfaceC7000t0 interfaceC7000t2, Continuation continuation) {
            super(2, continuation);
            this.f21317a = interfaceC7000t0;
            this.f21318b = interfaceC7000t1;
            this.f21319c = interfaceC7000t2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f21317a, this.f21318b, this.f21319c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            if (((com.apple.android.music.collection.mediaapi.viewmodel.j) this.f21317a.getValue()) != com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATED_TRACKS_LOADED) {
                this.f21319c.setValue((String) this.f21318b.getValue());
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.q<EnumC2380e, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C2392q f21320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C2388m f21321b;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f21322a;

            static {
                int[] iArr = new int[EnumC2380e.values().length];
                try {
                    iArr[EnumC2380e.TRACK.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f21322a = iArr;
            }
        }

        public d(C2392q c2392q, C2388m c2388m) {
            this.f21320a = c2392q;
            this.f21321b = c2388m;
        }

        @Override // p308oi.q
        public final Unit invoke(EnumC2380e enumC2380e, InterfaceC6988n interfaceC6988n, Integer num) {
            EnumC2380e backgroundType = enumC2380e;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(backgroundType, "backgroundType");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC6988n2.O(backgroundType) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else if (a.f21322a[backgroundType.ordinal()] == 1) {
                interfaceC6988n2.P(-1795890466);
                p506z0.T t9 = Ua.X.f22387a;
                Ua.X.c(((C2452c) interfaceC6988n2.y(t9)).f22420b, ((C2452c) interfaceC6988n2.y(t9)).f22421c, false, interfaceC6988n2, 0, 4);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-1795617790);
                j0.f(this.f21320a, this.f21321b, interfaceC6988n2, 0);
                interfaceC6988n2.J();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.q<H.U, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<EnumC2380e> f21323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Boolean> f21324b;

        /* JADX WARN: Multi-variable type inference failed */
        public e(p308oi.a<? extends EnumC2380e> aVar, p308oi.a<Boolean> aVar2) {
            this.f21323a = aVar;
            this.f21324b = aVar2;
        }

        @Override // p308oi.q
        public final Unit invoke(H.U u9, InterfaceC6988n interfaceC6988n, Integer num) {
            H.U AnimatedVisibility = u9;
            num.intValue();
            kotlin.jvm.internal.l.g(AnimatedVisibility, "$this$AnimatedVisibility");
            p308oi.a<Boolean> aVar = this.f21324b;
            j0.d(this.f21323a, aVar, interfaceC6988n, 0);
            return Unit.f62964a;
        }
    }

    public static final void a(final float f10, final p308oi.a<String> aVar, final p308oi.a<? extends com.apple.android.music.collection.mediaapi.viewmodel.j> aVar2, final boolean z10, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(804437851);
        if ((((c6994qI.d(f10) ? 4 : 2) | i10 | (c6994qI.C(aVar) ? 32 : 16) | (c6994qI.C(aVar2) ? 256 : 128) | (c6994qI.c(z10) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024)) & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i iVarE = C2062f1.e(O0.i.a.f14365a, 1.0f);
            float f11 = com.apple.android.music.ui.modal.L.f50721j;
            H.S.d(aVar2.invoke() == com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATING && aVar.invoke().length() > 0, O0.g(iVarE, f11, f10 + f11), C2384i.f21306a, C2384i.f21307b, null, H0.i.c(-59775949, true, new a(aVar, z10), c6994qI), c6994qI, 200064, 16);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(f10, aVar, aVar2, z10, i10) { // from class: Ta.g0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ float f21298a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f21299b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f21300c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f21301d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    p308oi.a aVar3 = this.f21300c;
                    boolean z11 = this.f21301d;
                    j0.a(this.f21298a, this.f21299b, aVar3, z11, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ConfigurationScreenWidthHeight"})
    public static final void b(C2392q idleParams, C2388m generationParams, InterfaceC6988n interfaceC6988n, int i10) {
        kotlin.jvm.internal.l.g(idleParams, "idleParams");
        kotlin.jvm.internal.l.g(generationParams, "generationParams");
        C6994q c6994qI = interfaceC6988n.i(1271022381);
        if ((((c6994qI.O(idleParams) ? 4 : 2) | i10 | (c6994qI.O(generationParams) ? 32 : 16)) & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Configuration configuration = (Configuration) c6994qI.y(AndroidCompositionLocals_androidKt.f29971a);
            float f10 = configuration.screenWidthDp;
            float f11 = configuration.screenHeightDp;
            I.C c10 = I.D.f6597d;
            Pair pair = new Pair(new O1.f(((O1.f) C1239g.a(f10, C1251m.f(BR.isSeeAllInvisible, 0, c10, 2), "screenWidth", c6994qI, BR.showDescription, 8).getValue()).f14397a), new O1.f(((O1.f) C1239g.a(f11, C1251m.f(BR.isSeeAllInvisible, 0, c10, 2), "screenHeight", c6994qI, BR.showDescription, 8).getValue()).f14397a));
            C2393s.f21386a.getClass();
            InterfaceC7000t0 interfaceC7000t0C = C4.f.c(C2393s.f21393h, c6994qI);
            O0.i.a aVar = O0.i.a.f14365a;
            c6994qI.P(554084043);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new g1(4);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            C1174l0.b((EnumC2380e) ((C2376a) interfaceC7000t0C.getValue()).f21256a, S0.l.b(aVar, (p308oi.l) objA), C1251m.f(500, 0, c10, 2), null, H0.i.c(-43077800, true, new b(pair, idleParams, generationParams), c6994qI), c6994qI, 24576, 8);
            c6994qI = c6994qI;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new c0(idleParams, generationParams, i10);
        }
    }

    @SuppressLint({"ConfigurationScreenWidthHeight"})
    public static final void c(final p308oi.a<Integer> typingSpeed, final C2389n generationParams, final r inputParams, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        kotlin.jvm.internal.l.g(typingSpeed, "typingSpeed");
        kotlin.jvm.internal.l.g(generationParams, "generationParams");
        kotlin.jvm.internal.l.g(inputParams, "inputParams");
        C6994q c6994qI = interfaceC6988n.i(1273014261);
        if ((i10 & 48) == 0) {
            i11 = (c6994qI.O(generationParams) ? 32 : 16) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(inputParams) ? 256 : 128;
        }
        if ((i11 & BR.footerAction) == 144 && c6994qI.j()) {
            c6994qI.I();
        } else {
            p506z0.T t9 = AndroidCompositionLocals_androidKt.f29971a;
            Pair pair = new Pair(new O1.f(((Configuration) c6994qI.y(t9)).screenWidthDp), new O1.f(((Configuration) c6994qI.y(t9)).screenHeightDp));
            Va.u.d(pair, inputParams, c6994qI, (i11 >> 3) & 112);
            Va.k.e(pair, generationParams, c6994qI, i11 & 112);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Ta.f0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    j0.c(typingSpeed, generationParams, inputParams, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    public static final void d(p308oi.a<? extends EnumC2380e> aVar, p308oi.a<Boolean> aVar2, InterfaceC6988n interfaceC6988n, int i10) {
        float f10;
        Pair pair;
        C6994q c6994qI = interfaceC6988n.i(-1864960489);
        if ((((c6994qI.C(aVar) ? 4 : 2) | i10 | (c6994qI.C(aVar2) ? 32 : 16)) & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            EnumC2380e state = aVar.invoke();
            boolean zBooleanValue = aVar2.invoke().booleanValue();
            kotlin.jvm.internal.l.g(state, "state");
            int[] iArr = S.f21235a;
            int i11 = iArr[state.ordinal()];
            if (i11 == 1) {
                f10 = 1.0f;
            } else if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new p020ai.n();
                    }
                    if (zBooleanValue) {
                        f10 = 1.0f;
                    }
                }
                f10 = 0.0f;
            } else {
                f10 = 0.8f;
            }
            D1 d1B = C1239g.b(f10, C1251m.f(500, 0, I.D.f6597d, 2), "gradientAlpha", c6994qI, 3072, 20);
            EnumC2380e state2 = aVar.invoke();
            kotlin.jvm.internal.l.g(state2, "state");
            int i12 = iArr[state2.ordinal()];
            if (i12 == 1) {
                pair = new Pair(Float.valueOf(0.3f), Float.valueOf(0.7f));
            } else if (i12 == 2) {
                pair = new Pair(Float.valueOf(0.0f), Float.valueOf(0.3f));
            } else if (i12 == 3) {
                pair = new Pair(Float.valueOf(0.3f), Float.valueOf(0.7f));
            } else {
                if (i12 != 4) {
                    throw new p020ai.n();
                }
                pair = new Pair(Float.valueOf(0.0f), Float.valueOf(0.7f));
            }
            float fFloatValue = ((Number) pair.component1()).floatValue();
            float fFloatValue2 = ((Number) pair.component2()).floatValue();
            float fFloatValue3 = ((Number) d1B.getValue()).floatValue();
            EnumC2380e enumC2380eInvoke = aVar.invoke();
            c6994qI.P(100042274);
            boolean zD = c6994qI.d(fFloatValue3) | c6994qI.O(enumC2380eInvoke);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zD || objA == c0912a) {
                float fFloatValue4 = ((Number) d1B.getValue()).floatValue();
                p425ui.f fVar = new p425ui.f(0, 12, 1);
                ArrayList arrayList = new ArrayList(p042bi.p.A(fVar, 10));
                Iterator<Integer> it = fVar.iterator();
                while (((p425ui.e) it).f76981c) {
                    float fA = ((p042bi.D) it).a();
                    float f11 = 12;
                    float f12 = (((fFloatValue2 - fFloatValue) * fA) / f11) + fFloatValue;
                    float f13 = 1.0f - (fA / f11);
                    float f14 = (3.0f - (f13 * 2.0f)) * f13 * f13 * fFloatValue4;
                    Float fValueOf = Float.valueOf(f12);
                    long j10 = C2558y.f23304b;
                    if (f14 < 0.0f) {
                        f14 = 0.0f;
                    }
                    arrayList.add(new Pair(fValueOf, new C2558y(C2558y.b(j10, f14))));
                }
                Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                objA = AbstractC2555v.a.h((Pair[]) Arrays.copyOf(pairArr, pairArr.length), 0.0f, 0.0f, 14);
                c6994qI.t(objA);
            }
            AbstractC2555v abstractC2555v = (AbstractC2555v) objA;
            Object objD = J3.C.d(100049945, c6994qI, false);
            if (objD == c0912a) {
                objD = new V0(8);
                c6994qI.t(objD);
            }
            c6994qI.Y(false);
            a0.a((p308oi.a) objD, new AbstractC2383h.a(abstractC2555v), 24, c6994qI, 6);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new b0(i10, 0, aVar, aVar2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:132:0x0415  */
    /* JADX WARN: Code duplicated, block: B:136:0x0435  */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x029e, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(final float r26, final p308oi.a<java.lang.Boolean> r27, final Ta.C2392q r28, Ta.r r29, final Ta.C2389n r30, final Ta.C2388m r31, p506z0.InterfaceC6988n r32, final int r33) {
        /*
            Method dump skipped, instruction units count: 1132
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ta.j0.e(float, oi.a, Ta.q, Ta.r, Ta.n, Ta.m, z0.n, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void f(final C2392q c2392q, final C2388m c2388m, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(-107621217);
        int i11 = (c6994qI.O(c2392q) ? 4 : 2) | i10 | (c6994qI.O(c2388m) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            androidx.lifecycle.g0 g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            n0 n0Var = (n0) C4.f.c(((PlaylistEditViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(PlaylistEditViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI)).getShaderState(), c6994qI).getValue();
            if (kotlin.jvm.internal.l.c(n0Var, n0.b.f21362a)) {
                c6994qI.P(-454882536);
                if (Build.VERSION.SDK_INT >= 31 && c2392q != null && c2388m != null) {
                    b(c2392q, c2388m, c6994qI, i11 & 126);
                }
                c6994qI.Y(false);
            } else if (kotlin.jvm.internal.l.c(n0Var, n0.a.f21361a)) {
                c6994qI.P(-454554928);
                Ua.F.a(c6994qI, 0);
                c6994qI.Y(false);
            } else {
                if (!kotlin.jvm.internal.l.c(n0Var, n0.c.f21363a)) {
                    throw J3.A.a(262419429, c6994qI, false);
                }
                c6994qI.P(-454473119);
                c6994qI.Y(false);
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(c2388m, i10) { // from class: Ta.h0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C2388m f21305b;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    j0.f(this.f21304a, this.f21305b, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
