package Va;

import I.C1231c;
import I.C1235e;
import I.C1251m;
import I.C1255o;
import I.D;
import I.R0;
import I.i1;
import J3.C;
import Nj.G;
import S.C2062f1;
import S.C2076l;
import S.D0;
import Sa.C2141o;
import Ta.C2376a;
import Ta.C2393s;
import Ta.EnumC2378c;
import Ta.EnumC2382g;
import Ta.a0;
import Ta.l0;
import V0.C2558y;
import V0.L;
import V0.b0;
import android.graphics.Shader;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p252m1.C5460n0;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p312p1.C5675o0;
import p506z0.C6994q;
import p506z0.C7012z0;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6995q0;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class B {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderRefinementBubbleKt$MetalShaderRefinementBubble$1$1", f = "MetalShaderRefinementBubble.kt", l = {122, 124}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f23533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f23534b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f23535c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C1231c<Float, C1255o> f23536d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ C1231c<Float, C1255o> f23537e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ C1231c<O1.f, C1255o> f23538f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ List<O1.f> f23539g;

        /* JADX INFO: renamed from: Va.B$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderRefinementBubbleKt$MetalShaderRefinementBubble$1$1$1", f = "MetalShaderRefinementBubble.kt", l = {93}, m = "invokeSuspend")
        public static final class C0245a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f23540a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1231c<O1.f, C1255o> f23541b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ List<O1.f> f23542c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0245a(C1231c<O1.f, C1255o> c1231c, List<O1.f> list, Continuation<? super C0245a> continuation) {
                super(2, continuation);
                this.f23541b = c1231c;
                this.f23542c = list;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0245a(this.f23541b, this.f23542c, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((C0245a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to Va.B$a$a for r3v4 'this'  kotlin.coroutines.Continuation
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                /*
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f23540a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    goto L29
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    java.util.List<O1.f> r4 = r3.f23542c
                    java.lang.Object r4 = p042bi.v.b0(r4)
                    r3.f23540a = r2
                    I.c<O1.f, I.o> r1 = r3.f23541b
                    java.lang.Object r3 = r1.e(r4, r3)
                    if (r3 != r0) goto L29
                    return r0
                L29:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: Va.B.a.C0245a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderRefinementBubbleKt$MetalShaderRefinementBubble$1$1$2", f = "MetalShaderRefinementBubble.kt", l = {129}, m = "invokeSuspend")
        public static final class b extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f23543a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1231c<O1.f, C1255o> f23544b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ List<O1.f> f23545c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C1231c<O1.f, C1255o> c1231c, List<O1.f> list, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f23544b = c1231c;
                this.f23545c = list;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f23544b, this.f23545c, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to Va.B$a$b for r3v4 'this'  kotlin.coroutines.Continuation
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                /*
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f23543a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    goto L29
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    java.util.List<O1.f> r4 = r3.f23545c
                    java.lang.Object r4 = p042bi.v.b0(r4)
                    r3.f23543a = r2
                    I.c<O1.f, I.o> r1 = r3.f23544b
                    java.lang.Object r3 = r1.e(r4, r3)
                    if (r3 != r0) goto L29
                    return r0
                L29:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: Va.B.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderRefinementBubbleKt$MetalShaderRefinementBubble$1$1$jobs$1", f = "MetalShaderRefinementBubble.kt", l = {115}, m = "invokeSuspend")
        public static final class c extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f23546a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1231c<O1.f, C1255o> f23547b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ List<O1.f> f23548c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C1231c<O1.f, C1255o> c1231c, List<O1.f> list, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f23547b = c1231c;
                this.f23548c = list;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f23547b, this.f23548c, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f23546a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    Object objL0 = p042bi.v.l0(this.f23548c);
                    R0 r0F = C1251m.f(2400, 0, D.f6597d, 2);
                    this.f23546a = 1;
                    if (C1231c.c(this.f23547b, objL0, r0F, null, this, 12) == aVar) {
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
        public a(boolean z10, C1231c<Float, C1255o> c1231c, C1231c<Float, C1255o> c1231c2, C1231c<O1.f, C1255o> c1231c3, List<O1.f> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f23535c = z10;
            this.f23536d = c1231c;
            this.f23537e = c1231c2;
            this.f23538f = c1231c3;
            this.f23539g = list;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f23535c, this.f23536d, this.f23537e, this.f23538f, this.f23539g, continuation);
            aVar.f23534b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x00c7, code lost:
        
            if (r1.c(r18) == r5) goto L17;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 232
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: Va.B.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final p308oi.a<Float> mainSheetContainerWidth, final p308oi.a<Float> mainSheetContainerHeight, final float f10, final p308oi.a<Float> lazyColumnTopY, InterfaceC6988n interfaceC6988n, final int i10) {
        Object aVar;
        boolean z10;
        kotlin.jvm.internal.l.g(mainSheetContainerWidth, "mainSheetContainerWidth");
        kotlin.jvm.internal.l.g(mainSheetContainerHeight, "mainSheetContainerHeight");
        kotlin.jvm.internal.l.g(lazyColumnTopY, "lazyColumnTopY");
        C6994q c6994qI = interfaceC6988n.i(-75235683);
        int i11 = i10 | (c6994qI.d(f10) ? 256 : 128);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            List listT = p042bi.o.t(new O1.f(l0.f21333c), new O1.f(l0.f21334d));
            c6994qI.P(-1091797999);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new C1231c(p042bi.v.b0(listT), i1.f6770c, null, 12);
                c6994qI.t(objA);
            }
            C1231c c1231c = (C1231c) objA;
            Object objD = C.d(-1091795136, c6994qI, false);
            if (objD == c0912a) {
                objD = C1235e.a(((Number) p042bi.v.b0(l0.f21331a)).floatValue());
                c6994qI.t(objD);
            }
            C1231c c1231c2 = (C1231c) objD;
            Object objD2 = C.d(-1091792842, c6994qI, false);
            if (objD2 == c0912a) {
                objD2 = C1235e.a(0.0f);
                c6994qI.t(objD2);
            }
            C1231c c1231c3 = (C1231c) objD2;
            c6994qI.Y(false);
            C2393s.f21386a.getClass();
            InterfaceC7000t0 interfaceC7000t0C = C4.f.c(C2393s.f21389d, c6994qI);
            boolean z11 = true;
            if (((C2376a) interfaceC7000t0C.getValue()).f21256a != EnumC2382g.REFINEMENT || ((C2376a) interfaceC7000t0C.getValue()).f21257b != EnumC2378c.RUNNING) {
                z11 = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z11);
            c6994qI.P(-1091780150);
            boolean zC = c6994qI.c(z11) | c6994qI.C(c1231c3) | c6994qI.C(c1231c2) | c6994qI.C(c1231c) | c6994qI.O(listT);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                z10 = true;
                aVar = new a(z11, c1231c3, c1231c2, c1231c, listT, null);
                c6994qI.t(aVar);
            } else {
                aVar = objA2;
                z10 = true;
            }
            c6994qI.Y(false);
            V.g(boolValueOf, (p308oi.p) aVar, c6994qI);
            O0.i iVarG = Kf.f.g(C2062f1.c(C2062f1.s(O0.i.a.f14365a, mainSheetContainerWidth.invoke().floatValue()), 1.0f));
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14340b, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarG, c6994qI);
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
            b(c1231c, c1231c3, c1231c2, l0.f21332b, mainSheetContainerWidth, mainSheetContainerHeight, mainSheetContainerWidth.invoke().floatValue(), f10, lazyColumnTopY, c6994qI, ((i11 << 15) & 29360128) | 100885064);
            c6994qI.Y(z10);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(mainSheetContainerHeight, f10, lazyColumnTopY, i10) { // from class: Va.w

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f23692b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f23693c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f23694d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(3127);
                    float f11 = this.f23693c;
                    p308oi.a aVar3 = this.f23694d;
                    B.a(this.f23691a, this.f23692b, f11, aVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final C1231c<O1.f, C1255o> c1231c, final C1231c<Float, C1255o> c1231c2, final C1231c<Float, C1255o> c1231c3, final List<Float> list, final p308oi.a<Float> aVar, final p308oi.a<Float> aVar2, final float f10, final float f11, final p308oi.a<Float> aVar3, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(-1353385085);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c6994qI.O(c1231c) : c6994qI.C(c1231c) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c6994qI.O(c1231c2) : c6994qI.C(c1231c2) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= (i10 & 512) == 0 ? c6994qI.O(c1231c3) : c6994qI.C(c1231c3) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(list) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(aVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c6994qI.d(f11) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= c6994qI.C(aVar3) ? 67108864 : 33554432;
        }
        if ((37758099 & i11) == 37758098 && c6994qI.j()) {
            c6994qI.I();
        } else {
            final O1.c cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
            final float fFloatValue = aVar.invoke().floatValue() * 1.5f;
            final float fFloatValue2 = aVar.invoke().floatValue() * 1.5f;
            final Pair pair = new Pair(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2));
            List listT = p042bi.o.t(Float.valueOf(1.0f), Float.valueOf((fFloatValue + f11) / fFloatValue));
            c6994qI.P(2107791484);
            boolean z10 = (i11 & 14) == 4 || ((i11 & 8) != 0 && c6994qI.C(c1231c));
            Object objA = c6994qI.A();
            boolean z11 = z10;
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z11 || objA == c0912a) {
                objA = new C2141o(c1231c, 1);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            b0 b0VarF = a0.f((p308oi.a) objA, cVar, c6994qI);
            c6994qI.P(2107797804);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = new C7012z0(0.0f);
                c6994qI.t(objA2);
            }
            final InterfaceC6995q0 interfaceC6995q0 = (InterfaceC6995q0) objA2;
            c6994qI.Y(false);
            O0.i iVarP = C2062f1.p(C2062f1.w(O0.i.a.f14365a, null, 1), fFloatValue, fFloatValue2);
            c6994qI.P(2107804574);
            Object objA3 = c6994qI.A();
            if (objA3 == c0912a) {
                objA3 = new x(interfaceC6995q0, 0);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            O0.i iVarA = C5460n0.a(iVarP, (p308oi.l) objA3);
            c6994qI.P(2107811235);
            boolean zO = c6994qI.O(cVar) | ((234881024 & i11) == 67108864) | c6994qI.d(fFloatValue2);
            Object objA4 = c6994qI.A();
            if (zO || objA4 == c0912a) {
                objA4 = new p308oi.l() { // from class: Va.y
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        O1.c offset = (O1.c) obj;
                        kotlin.jvm.internal.l.g(offset, "$this$offset");
                        return new O1.j((((long) ((int) ((((Number) aVar3.invoke()).floatValue() - (fFloatValue2 * 0.85f)) - interfaceC6995q0.a()))) & 4294967295L) | (((long) 0) << 32));
                    }
                };
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            O0.i iVarA2 = D0.a(iVarA, (p308oi.l) objA4);
            c6994qI.P(2107823506);
            int i12 = i11 & 112;
            boolean zO2 = c6994qI.O(b0VarF) | (i12 == 32 || ((i11 & 64) != 0 && c6994qI.C(c1231c2))) | c6994qI.C(listT);
            Object objA5 = c6994qI.A();
            if (zO2 || objA5 == c0912a) {
                objA5 = new I0.a(b0VarF, c1231c2, listT, 1);
                c6994qI.t(objA5);
            }
            c6994qI.Y(false);
            O0.i iVarA3 = L.a(iVarA2, (p308oi.l) objA5);
            c6994qI.P(2107844632);
            boolean zD = c6994qI.d(fFloatValue) | c6994qI.d(fFloatValue2) | ((i11 & 896) == 256 || ((i11 & 512) != 0 && c6994qI.C(c1231c3))) | (i12 == 32 || ((i11 & 64) != 0 && c6994qI.C(c1231c2))) | c6994qI.C(list) | c6994qI.O(pair);
            Object objA6 = c6994qI.A();
            if (zD || objA6 == c0912a) {
                p308oi.l lVar = new p308oi.l() { // from class: Va.z
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        C1231c c1231c4 = c1231c3;
                        C1231c c1231c5 = c1231c2;
                        List list2 = list;
                        Pair pair2 = pair;
                        X0.c drawWithContent = (X0.c) obj;
                        kotlin.jvm.internal.l.g(drawWithContent, "$this$drawWithContent");
                        float f12 = 2;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (drawWithContent.c() >> 32)) / f12) - (fFloatValue / f12))) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
                        float f13 = fFloatValue2 * 0.05f;
                        drawWithContent.E1().f25374a.a(0.0f, f13);
                        try {
                            B.c(drawWithContent, C2558y.b(C2558y.f23304b, ((Number) c1231c4.d()).floatValue() / 2.0f), c1231c5, list2, pair2, jFloatToRawIntBits);
                            drawWithContent.E1().f25374a.a(-0.0f, -f13);
                            B.c(drawWithContent, C2558y.b(C2558y.f23307e, ((Number) c1231c4.d()).floatValue()), c1231c5, list2, pair2, jFloatToRawIntBits);
                            return Unit.f62964a;
                        } catch (Throwable th2) {
                            drawWithContent.E1().f25374a.a(-0.0f, -f13);
                            throw th2;
                        }
                    }
                };
                c6994qI.t(lVar);
                objA6 = lVar;
            }
            c6994qI.Y(false);
            C2076l.a(S0.l.c(iVarA3, (p308oi.l) objA6), c6994qI, 0);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Va.A
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    B.b(c1231c, c1231c2, c1231c3, list, aVar, aVar2, f10, f11, aVar3, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(X0.c cVar, long j10, C1231c c1231c, List list, Pair pair, long j11) {
        float fFloatValue = ((Number) pair.getFirst()).floatValue();
        float fFloatValue2 = ((Number) pair.getSecond()).floatValue();
        X0.e.w1(cVar, j10, 0.0f, 180.0f, false, j11, (((long) Float.floatToRawIntBits(fFloatValue)) << 32) | (((long) Float.floatToRawIntBits(fFloatValue2)) & 4294967295L), 0.0f, new X0.j(0, 0, L0.a.m(((Number) c1231c.d()).floatValue(), list, 1.0f), 0.0f, 30), 15, 320);
    }
}
