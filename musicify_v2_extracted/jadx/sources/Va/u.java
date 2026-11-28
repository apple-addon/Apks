package Va;

import H.C1151a;
import I.C1231c;
import I.C1255o;
import Nj.G;
import Nj.H;
import S.C2062f1;
import S.C2076l;
import Sa.P;
import Ta.AbstractC2377b;
import Ta.C2376a;
import Ta.C2381f;
import Ta.C2390o;
import Ta.C2393s;
import Ta.EnumC2378c;
import Ta.EnumC2382g;
import Ta.T;
import Ta.Z;
import Ta.a0;
import Ta.k0;
import Ta.m0;
import V.F;
import V0.AbstractC2555v;
import V0.C2548n;
import V0.C2558y;
import V0.L;
import V0.M;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.g0;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class u {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderInputBubbleKt$MetalShaderInputBubble$1$1", f = "MetalShaderInputBubble.kt", l = {BR.footerAction, BR.foregroundDrawable}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f23668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f23669b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f23670c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f23671d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Ta.r f23672e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ M0.q<C2560a> f23673f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f23674g;

        /* JADX INFO: renamed from: Va.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderInputBubbleKt$MetalShaderInputBubble$1$1$1", f = "MetalShaderInputBubble.kt", l = {142}, m = "invokeSuspend")
        public static final class C0249a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f23675a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C2560a f23676b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0249a(C2560a c2560a, Continuation<? super C0249a> continuation) {
                super(2, continuation);
                this.f23676b = c2560a;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0249a(this.f23676b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((C0249a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f23675a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    this.f23675a = 1;
                    C2560a c2560a = this.f23676b;
                    List<C2381f> list = c2560a.f23551c;
                    int iN = p042bi.G.n(p042bi.p.A(list, 10));
                    if (iN < 16) {
                        iN = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
                    for (Object obj3 : list) {
                        linkedHashMap.put(((C2381f) obj3).f21288a, obj3);
                    }
                    Object objE = H.e(new v(linkedHashMap, c2560a, null), this);
                    if (objE != p129fi.a.COROUTINE_SUSPENDED) {
                        objE = Unit.f62964a;
                    }
                    if (objE == obj2) {
                        return obj2;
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
        public a(boolean z10, Ta.r rVar, M0.q qVar, InterfaceC7000t0 interfaceC7000t0, Continuation continuation) {
            super(2, continuation);
            this.f23671d = z10;
            this.f23672e = rVar;
            this.f23673f = qVar;
            this.f23674g = interfaceC7000t0;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f23671d, this.f23672e, this.f23673f, this.f23674g, continuation);
            aVar.f23670c = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0053  */
        /* JADX WARN: Code duplicated, block: B:17:0x005f  */
        /* JADX WARN: Code duplicated, block: B:18:0x0062  */
        /* JADX WARN: Code duplicated, block: B:23:0x07e6  */
        /* JADX WARN: Code duplicated, block: B:28:0x081b  */
        /* JADX WARN: Code duplicated, block: B:33:0x083a A[EDGE_INSN: B:33:0x083a->B:34:0x083b BREAK  A[LOOP:0: B:13:0x0045->B:42:0x0045]] */
        /* JADX WARN: Code duplicated, block: B:38:0x0804 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:39:0x0826 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:40:0x0073 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:41:0x0839 A[SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x083a -> B:34:0x083b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:15:0x0053
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r50) {
            /*
                Method dump skipped, instruction units count: 2126
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: Va.u.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final void a(Pair pair, LinkedHashMap linkedHashMap, C2390o c2390o, k0 k0Var, Pair pair2, float f10, C2548n c2548n, C2548n c2548n2, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(7280320);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(pair) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(linkedHashMap) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(c2390o) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(k0Var) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.O(pair2) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.d(f10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.O(c2548n) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c6994qI.O(c2548n2) ? 8388608 : 4194304;
        }
        if ((4793491 & i11) == 4793490 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i iVarD = C2062f1.d(O0.i.a.f14365a, 1.0f);
            c6994qI.P(1763861467);
            boolean zC = ((3670016 & i11) == 1048576) | c6994qI.C(k0Var);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new Aa.m(c2548n, 2, k0Var);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarA = L.a(iVarD, (p308oi.l) objA);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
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
            int i12 = (i11 & 14) | ((i11 >> 9) & 112);
            c(pair, pair2, (C2381f) p042bi.H.q("main", linkedHashMap), f10, c2390o, c6994qI, ((i11 >> 6) & 7168) | i12 | ((i11 << 6) & 57344));
            b(pair, pair2, c2548n2, (C2381f) p042bi.H.q("main", linkedHashMap), f10, (m0) c6994qI.y(T.f21236a), (C2381f) p042bi.H.q("red", linkedHashMap), (C2381f) p042bi.H.q("orange", linkedHashMap), (C2381f) p042bi.H.q("white", linkedHashMap), (C2381f) p042bi.H.q("blue", linkedHashMap), c6994qI, i12 | ((i11 >> 15) & 896) | ((i11 >> 3) & 57344));
            c6994qI = c6994qI;
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new m(pair, linkedHashMap, c2390o, k0Var, pair2, f10, c2548n, c2548n2, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v4 */
    public static final void b(final Pair pair, final Pair pair2, final C2548n c2548n, final C2381f c2381f, final float f10, final m0 m0Var, final C2381f c2381f2, final C2381f c2381f3, final C2381f c2381f4, final C2381f c2381f5, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        Pair pair3;
        Object obj;
        int i12;
        final float f11;
        final long j10;
        final float f12;
        O0.i iVar;
        ?? r13;
        final C2381f c2381f6 = c2381f;
        C6994q c6994qI = interfaceC6988n.i(-1373604150);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(pair) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            pair3 = pair2;
            i11 |= c6994qI.O(pair3) ? 32 : 16;
        } else {
            pair3 = pair2;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(c2548n) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(c2381f6) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.d(f10) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i10 & 196608) == 0) {
            i11 |= c6994qI.O(m0Var) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i10 & 1572864) == 0) {
            i11 |= c6994qI.C(c2381f2) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i11 |= c6994qI.C(c2381f3) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i11 |= c6994qI.C(c2381f4) ? 67108864 : 33554432;
        }
        if ((i10 & C.ENCODING_PCM_32BIT) == 0) {
            i11 |= c6994qI.C(c2381f5) ? 536870912 : 268435456;
        }
        if ((i11 & 306783379) == 306783378 && c6994qI.j()) {
            c6994qI.I();
        } else {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(((Number) pair3.getFirst()).floatValue())) << 32) | (((long) Float.floatToRawIntBits(((Number) pair3.getSecond()).floatValue())) & 4294967295L);
            float f13 = 2;
            final float fFloatValue = ((Number) pair2.getFirst()).floatValue() / f13;
            float fFloatValue2 = ((Number) pair2.getSecond()).floatValue() / f13;
            c6994qI.P(-457894100);
            Object objA = c6994qI.A();
            Object obj2 = InterfaceC6988n.a.f86081a;
            if (objA == obj2) {
                objA = AbstractC2555v.a.f(new Pair[]{new Pair(Float.valueOf(0.85f), new C2558y(C2558y.b(m0Var.f21339d, 0.7f))), new Pair(Float.valueOf(1.0f), new C2558y(C2558y.f23307e))}, 0L, 0.0f, 14);
                c6994qI.t(objA);
            }
            final AbstractC2555v abstractC2555v = (AbstractC2555v) objA;
            c6994qI.Y(false);
            O0.i iVarP = C2062f1.p(C2062f1.w(O0.i.a.f14365a, null, 1), ((O1.f) pair.getFirst()).f14397a, ((O1.f) pair.getSecond()).f14397a);
            c6994qI.P(-457884068);
            boolean zD = c6994qI.d(fFloatValue) | c6994qI.d(fFloatValue2) | c6994qI.f(jFloatToRawIntBits) | ((i11 & 896) == 256) | c6994qI.C(c2381f6) | ((57344 & i11) == 16384);
            Object objA2 = c6994qI.A();
            if (zD || objA2 == obj2) {
                i12 = i11;
                f11 = fFloatValue2;
                j10 = jFloatToRawIntBits;
                obj = new p308oi.l() { // from class: Va.n
                    @Override // p308oi.l
                    public final Object invoke(Object obj3) {
                        M graphicsLayer = (M) obj3;
                        kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                        graphicsLayer.v0(true);
                        graphicsLayer.B1(new p003a0.d(new t(fFloatValue, f11, j10)));
                        graphicsLayer.L(c2548n);
                        C2381f c2381f7 = c2381f6;
                        graphicsLayer.r0(c2381f7.f21289b.b().getFirst().floatValue());
                        graphicsLayer.f1(c2381f7.f21289b.b().getSecond().floatValue());
                        graphicsLayer.r(c2381f7.f21291d.b().getFirst().floatValue());
                        graphicsLayer.F(c2381f7.f21290c.b().getSecond().floatValue() + f10);
                        return Unit.f62964a;
                    }
                };
                f12 = fFloatValue;
                c2381f6 = c2381f6;
                c6994qI.t(obj);
            } else {
                i12 = i11;
                f11 = fFloatValue2;
                obj = objA2;
                j10 = jFloatToRawIntBits;
                f12 = fFloatValue;
            }
            c6994qI.Y(false);
            O0.i iVarA = L.a(iVarP, (p308oi.l) obj);
            c6994qI.P(-457853754);
            boolean zD2 = c6994qI.d(f12) | c6994qI.d(f11) | c6994qI.f(j10) | c6994qI.C(c2381f6) | ((i12 & 112) == 32) | c6994qI.C(c2381f2) | ((i12 & 458752) == 131072) | c6994qI.C(c2381f3) | c6994qI.C(c2381f4) | c6994qI.C(c2381f5);
            Object objA3 = c6994qI.A();
            if (zD2 || objA3 == obj2) {
                iVar = iVarA;
                final float f14 = f11;
                r13 = 0;
                final long j11 = j10;
                final C2381f c2381f7 = c2381f6;
                p308oi.l lVar = new p308oi.l() { // from class: Va.o
                    @Override // p308oi.l
                    public final Object invoke(Object obj3) throws Throwable {
                        long j12;
                        m0 m0Var2 = m0Var;
                        C2381f c2381f8 = c2381f3;
                        C2381f c2381f9 = c2381f4;
                        Pair pair4 = pair2;
                        C2381f c2381f10 = c2381f2;
                        C2381f c2381f11 = c2381f5;
                        X0.c drawWithContent = (X0.c) obj3;
                        kotlin.jvm.internal.l.g(drawWithContent, "$this$drawWithContent");
                        float f15 = 2;
                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (drawWithContent.c() >> 32)) / f15) - f12)) << 32) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (drawWithContent.c() & 4294967295L)) / f15) - f14)) & 4294967295L);
                        X0.i iVar2 = X0.i.f25382a;
                        AbstractC2555v abstractC2555v2 = abstractC2555v;
                        long j13 = j11;
                        drawWithContent.D0(abstractC2555v2, jFloatToRawIntBits2, j13, iVar2);
                        float f16 = 1;
                        C2381f c2381f12 = c2381f7;
                        float fFloatValue3 = f16 / c2381f12.f21289b.b().getFirst().floatValue();
                        float fFloatValue4 = f16 / c2381f12.f21289b.b().getSecond().floatValue();
                        long jT = drawWithContent.t();
                        X0.a.b bVarE1 = drawWithContent.E1();
                        long jD = bVarE1.d();
                        bVarE1.a().save();
                        try {
                            bVarE1.f25374a.b(fFloatValue3, fFloatValue4, jT);
                            try {
                                a0.b(drawWithContent, C2558y.b(C2558y.f23308f, 0.7f), 360.0f, jFloatToRawIntBits2, true, null, new Aa.i(pair4, 2, c2381f10), new U0.f(j13), 610);
                                a0.b(drawWithContent, C2558y.b(m0Var2.f21347m, c2381f8.f21291d.b().getFirst().floatValue()), 360.0f, jFloatToRawIntBits2, true, null, new F(pair4, 1, c2381f8), new U0.f(j13), 610);
                                a0.b(drawWithContent, C2558y.b(m0Var2.f21348n, c2381f9.f21291d.b().getFirst().floatValue()), 360.0f, jFloatToRawIntBits2, true, null, new P(pair4, 1, c2381f9), new U0.f(j13), 610);
                                a0.b(drawWithContent, m0Var2.f21342g, 360.0f, jFloatToRawIntBits2, true, null, new Aa.l(pair4, 1, c2381f11), new U0.f(j13), 610);
                                C1151a.i(bVarE1, jD);
                                return Unit.f62964a;
                            } catch (Throwable th2) {
                                th = th2;
                                j12 = jD;
                                C1151a.i(bVarE1, j12);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            j12 = jD;
                        }
                    }
                };
                c6994qI.t(lVar);
                objA3 = lVar;
            } else {
                iVar = iVarA;
                r13 = 0;
            }
            c6994qI.Y(r13);
            C2076l.a(S0.l.c(iVar, (p308oi.l) objA3), c6994qI, r13);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Va.p
                @Override // p308oi.p
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    Pair pair4 = pair;
                    Pair pair5 = pair2;
                    C2548n c2548n2 = c2548n;
                    C2381f c2381f8 = c2381f4;
                    C2381f c2381f9 = c2381f5;
                    u.b(pair4, pair5, c2548n2, c2381f, f10, m0Var, c2381f2, c2381f3, c2381f8, c2381f9, (InterfaceC6988n) obj3, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final Pair<O1.f, O1.f> pair, final Pair<Float, Float> pair2, C2381f c2381f, final float f10, final C2390o c2390o, InterfaceC6988n interfaceC6988n, final int i10) {
        Pair<O1.f, O1.f> pair3;
        int i11;
        boolean z10;
        boolean z11;
        final C2381f c2381f2 = c2381f;
        C6994q c6994qI = interfaceC6988n.i(-1919426321);
        if ((i10 & 6) == 0) {
            pair3 = pair;
            i11 = (c6994qI.O(pair3) ? 4 : 2) | i10;
        } else {
            pair3 = pair;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(pair2) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(c2381f2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.d(f10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(c2390o) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            m0 m0Var = (m0) c6994qI.y(T.f21236a);
            AbstractC2377b.d dVar = c2390o.f21365b;
            AbstractC2377b.d dVar2 = c2390o.f21364a;
            float fB = ExtensionsKt.B(pair3.getFirst().f14397a, c6994qI);
            float fB2 = ExtensionsKt.B(pair3.getSecond().f14397a, c6994qI);
            float f11 = 2;
            float fFloatValue = pair2.getFirst().floatValue() / f11;
            float fFloatValue2 = pair2.getSecond().floatValue() / f11;
            float f12 = fB / 2.0f;
            float f13 = fB2 / 2.0f;
            c6994qI.P(-789302784);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                Float fValueOf = Float.valueOf(0.5f);
                long j10 = C2558y.f23310h;
                objA = new Z(new Pair[]{new Pair(fValueOf, new C2558y(j10)), new Pair(Float.valueOf(0.7f), new C2558y(m0Var.f21338c)), new Pair(Float.valueOf(0.9f), new C2558y(j10))}, f12, f13, fFloatValue, fFloatValue2);
                c6994qI.t(objA);
            }
            AbstractC2555v abstractC2555v = (AbstractC2555v) objA;
            Object objD = J3.C.d(-789289088, c6994qI, false);
            if (objD == c0912a) {
                Float fValueOf2 = Float.valueOf((float) r15);
                long j11 = C2558y.f23310h;
                objD = new Z(new Pair[]{new Pair(fValueOf2, new C2558y(j11)), new Pair(Float.valueOf(0.7f), new C2558y(m0Var.f21338c)), new Pair(Float.valueOf(0.9f), new C2558y(j11))}, f12, f13, fFloatValue, fFloatValue2);
                c6994qI.t(objD);
            }
            AbstractC2555v abstractC2555v2 = (AbstractC2555v) objD;
            c6994qI.Y(false);
            C1231c<Float, C1255o> c1231c = dVar.f21269c;
            float fFloatValue3 = c1231c.d().floatValue();
            c6994qI.P(-789275443);
            boolean zD = c6994qI.d(fFloatValue3);
            Object objA2 = c6994qI.A();
            if (zD || objA2 == c0912a) {
                Float fValueOf3 = Float.valueOf(0.4f - c1231c.d().floatValue());
                long j12 = C2558y.f23310h;
                objA2 = new Z(new Pair[]{new Pair(fValueOf3, new C2558y(j12)), new Pair(Float.valueOf(0.7f), new C2558y(m0Var.f21348n)), new Pair(Float.valueOf((c1231c.d().floatValue() / 3) + 0.7f), new C2558y(C2558y.b(m0Var.f21348n, 0.5f))), new Pair(Float.valueOf(c1231c.d().floatValue() + 0.7f), new C2558y(j12))}, f12, f13, fFloatValue, fFloatValue2);
                c6994qI.t(objA2);
            }
            AbstractC2555v abstractC2555v3 = (AbstractC2555v) objA2;
            c6994qI.Y(false);
            float fFloatValue4 = c1231c.d().floatValue();
            c6994qI.P(-789256528);
            boolean zD2 = c6994qI.d(fFloatValue4);
            Object objA3 = c6994qI.A();
            if (zD2 || objA3 == c0912a) {
                Float fValueOf4 = Float.valueOf(0.4f);
                long j13 = C2558y.f23310h;
                objA3 = new Z(new Pair[]{new Pair(fValueOf4, new C2558y(j13)), new Pair(Float.valueOf(0.8f), new C2558y(m0Var.f21338c)), new Pair(Float.valueOf(c1231c.d().floatValue() + 0.8f), new C2558y(j13))}, f12, f13, fFloatValue, fFloatValue2);
                c6994qI.t(objA3);
            }
            AbstractC2555v abstractC2555v4 = (AbstractC2555v) objA3;
            c6994qI.Y(false);
            O0.i iVarP = C2062f1.p(C2062f1.w(O0.i.a.f14365a, null, 1), pair.getFirst().f14397a, pair.getSecond().f14397a);
            c6994qI.P(-789236306);
            if ((i11 & 7168) == 2048) {
                z11 = true;
                z10 = true;
            } else {
                z10 = true;
                z11 = false;
            }
            c2381f2 = c2381f;
            boolean zC = z11 | c6994qI.C(c2381f2);
            final C1231c<Float, C1255o> c1231c2 = dVar2.f21269c;
            boolean zC2 = zC | c6994qI.C(c1231c2);
            Object objA4 = c6994qI.A();
            if (zC2 || objA4 == c0912a) {
                objA4 = new p308oi.l() { // from class: Va.q
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        M graphicsLayer = (M) obj;
                        kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                        C2381f c2381f3 = c2381f2;
                        graphicsLayer.F(c2381f3.f21290c.b().getSecond().floatValue() + f10);
                        graphicsLayer.r(((Number) c1231c2.d()).floatValue());
                        graphicsLayer.P(2);
                        AbstractC2377b abstractC2377b = c2381f3.f21289b;
                        graphicsLayer.r0(abstractC2377b.b().getFirst().floatValue() * 1.428f);
                        graphicsLayer.f1(abstractC2377b.b().getSecond().floatValue() * 1.428f);
                        graphicsLayer.v0(false);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            O0.i iVarA = L.a(iVarP, (p308oi.l) objA4);
            c6994qI.P(-789220302);
            boolean zO = ((i11 & 112) == 32 ? z10 : false) | c6994qI.O(abstractC2555v4) | c6994qI.O(abstractC2555v3);
            Object objA5 = c6994qI.A();
            if (zO || objA5 == c0912a) {
                r rVar = new r(0, pair2, abstractC2555v4, abstractC2555v3, abstractC2555v, abstractC2555v2);
                c6994qI.t(rVar);
                objA5 = rVar;
            }
            c6994qI.Y(false);
            C2076l.a(S0.l.c(iVarA, (p308oi.l) objA5), c6994qI, 0);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Va.s
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    u.c(pair, pair2, c2381f2, f10, c2390o, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(Pair<O1.f, O1.f> pair, Ta.r inputParams, InterfaceC6988n interfaceC6988n, int i10) {
        M0.q qVar;
        Ta.r rVar;
        kotlin.jvm.internal.l.g(inputParams, "inputParams");
        C6994q c6994qI = interfaceC6988n.i(-740919957);
        int i11 = (i10 & 6) == 0 ? (c6994qI.O(pair) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(inputParams) ? 32 : 16;
        }
        int i12 = i11;
        if ((i12 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            rVar = inputParams;
        } else {
            g0 g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            InterfaceC7000t0 interfaceC7000t0C = C4.f.c(((PlaylistEditViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(PlaylistEditViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI)).getTypingSpeed(), c6994qI);
            C2393s.f21386a.getClass();
            InterfaceC7000t0 interfaceC7000t0C2 = C4.f.c(C2393s.f21389d, c6994qI);
            boolean z10 = p042bi.n.q0(new EnumC2382g[]{EnumC2382g.PRE_INPUT, EnumC2382g.INPUT}).contains(((C2376a) interfaceC7000t0C2.getValue()).f21256a) && ((C2376a) interfaceC7000t0C2.getValue()).f21257b == EnumC2378c.RUNNING;
            c6994qI.P(1980373235);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new M0.q();
                c6994qI.t(objA);
            }
            M0.q qVar2 = (M0.q) objA;
            c6994qI.Y(false);
            Boolean boolValueOf = Boolean.valueOf(z10);
            c6994qI.P(1980379247);
            boolean zC = ((i12 & 112) == 32) | c6994qI.c(z10) | c6994qI.O(interfaceC7000t0C);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                qVar = qVar2;
                a aVar = new a(z10, inputParams, qVar, interfaceC7000t0C, null);
                c6994qI.t(aVar);
                objA2 = aVar;
            } else {
                qVar = qVar2;
            }
            c6994qI.Y(false);
            V.g(boolValueOf, (p308oi.p) objA2, c6994qI);
            O0.i iVarD = C2062f1.d(O0.i.a.f14365a, 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarD, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(1311688569);
            ListIterator listIterator = qVar.listIterator();
            while (true) {
                M0.u uVar = (M0.u) listIterator;
                if (!uVar.hasNext()) {
                    break;
                }
                C2560a c2560a = (C2560a) uVar.next();
                List<C2381f> list = c2560a.f23551c;
                int iN = p042bi.G.n(p042bi.p.A(list, 10));
                if (iN < 16) {
                    iN = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
                for (Object obj : list) {
                    linkedHashMap.put(((C2381f) obj).f21288a, obj);
                }
                a(pair, linkedHashMap, c2560a.f23549a, c2560a.f23550b, rVar.f21379c, inputParams.f21380d, rVar.f21384h, rVar.f21385i, c6994qI, i12 & 14);
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new Ta.V(pair, rVar, i10, 1);
        }
    }
}
