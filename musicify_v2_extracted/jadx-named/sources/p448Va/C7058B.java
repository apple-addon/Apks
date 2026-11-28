package p448Va;

import ai.C8541r;
import android.graphics.Shader;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p170I.C2047D;
import p170I.C2075R0;
import p170I.C2086X;
import p170I.C2098c;
import p170I.C2104e;
import p170I.C2118i1;
import p170I.C2128m;
import p170I.C2134o;
import p171I0.C2168a;
import p195J3.C2448C;
import p228Kf.C3300f;
import p234L0.C3408a;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p295O1.C4296j;
import p295O1.InterfaceC4289c;
import p377S.C5522D0;
import p377S.C5589f1;
import p377S.C5605l;
import p378S0.C5662l;
import p388Sa.C5810o;
import p408Ta.C6397a;
import p408Ta.C6398a0;
import p408Ta.C6420l0;
import p408Ta.C6429s;
import p408Ta.EnumC6401c;
import p408Ta.EnumC6409g;
import p438V0.AbstractC6983b0;
import p438V0.C6966L;
import p438V0.C7017y;
import p478X0.C7573j;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p757m1.C20534n0;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.C25641z0;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25614q0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Va.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7058B {

    /* JADX INFO: renamed from: Va.B$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.bubble.MetalShaderRefinementBubbleKt$MetalShaderRefinementBubble$1$1", m24904f = "MetalShaderRefinementBubble.kt", m24905l = {122, 124}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f23837a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f23838b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f23839c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C2098c<Float, C2134o> f23840d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C2098c<Float, C2134o> f23841e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C2098c<C4292f, C2134o> f23842f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ List<C4292f> f23843g;

        /* JADX INFO: renamed from: Va.B$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.bubble.MetalShaderRefinementBubbleKt$MetalShaderRefinementBubble$1$1$1", m24904f = "MetalShaderRefinementBubble.kt", m24905l = {93}, m24906m = "invokeSuspend")
        public static final class C26047a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f23844a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C2098c<C4292f, C2134o> f23845b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ List<C4292f> f23846c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26047a(C2098c<C4292f, C2134o> c2098c, List<C4292f> list, Continuation<? super C26047a> continuation) {
                super(2, continuation);
                this.f23845b = c2098c;
                this.f23846c = list;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C26047a(this.f23845b, this.f23846c, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((C26047a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to Va.B$a$a for r3v4 'this'  kotlin.coroutines.Continuation
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // gi.AbstractC18773a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                /*
                    r3 = this;
                    fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
                    int r1 = r3.f23844a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    ai.C8541r.m11034b(r4)
                    goto L29
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    ai.C8541r.m11034b(r4)
                    java.util.List<O1.f> r4 = r3.f23846c
                    java.lang.Object r4 = bi.C10083v.m14446b0(r4)
                    r3.f23844a = r2
                    I.c<O1.f, I.o> r1 = r3.f23845b
                    java.lang.Object r3 = r1.m3482e(r4, r3)
                    if (r3 != r0) goto L29
                    return r0
                L29:
                    kotlin.Unit r3 = kotlin.Unit.f64582a
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: p448Va.C7058B.a.C26047a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: renamed from: Va.B$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.bubble.MetalShaderRefinementBubbleKt$MetalShaderRefinementBubble$1$1$2", m24904f = "MetalShaderRefinementBubble.kt", m24905l = {129}, m24906m = "invokeSuspend")
        public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f23847a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C2098c<C4292f, C2134o> f23848b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ List<C4292f> f23849c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C2098c<C4292f, C2134o> c2098c, List<C4292f> list, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f23848b = c2098c;
                this.f23849c = list;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f23848b, this.f23849c, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to Va.B$a$b for r3v4 'this'  kotlin.coroutines.Continuation
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // gi.AbstractC18773a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                /*
                    r3 = this;
                    fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
                    int r1 = r3.f23847a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    ai.C8541r.m11034b(r4)
                    goto L29
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    ai.C8541r.m11034b(r4)
                    java.util.List<O1.f> r4 = r3.f23849c
                    java.lang.Object r4 = bi.C10083v.m14446b0(r4)
                    r3.f23847a = r2
                    I.c<O1.f, I.o> r1 = r3.f23848b
                    java.lang.Object r3 = r1.m3482e(r4, r3)
                    if (r3 != r0) goto L29
                    return r0
                L29:
                    kotlin.Unit r3 = kotlin.Unit.f64582a
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: p448Va.C7058B.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: renamed from: Va.B$a$c */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.bubble.MetalShaderRefinementBubbleKt$MetalShaderRefinementBubble$1$1$jobs$1", m24904f = "MetalShaderRefinementBubble.kt", m24905l = {115}, m24906m = "invokeSuspend")
        public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f23850a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C2098c<C4292f, C2134o> f23851b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ List<C4292f> f23852c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C2098c<C4292f, C2134o> c2098c, List<C4292f> list, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f23851b = c2098c;
                this.f23852c = list;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f23851b, this.f23852c, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f23850a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    Object objM14456l0 = C10083v.m14456l0(this.f23852c);
                    C2075R0 c2075r0M3509f = C2128m.m3509f(2400, 0, C2047D.f6662d, 2);
                    this.f23850a = 1;
                    if (C2098c.m3480c(this.f23851b, objM14456l0, c2075r0M3509f, null, this, 12) == enumC18475a) {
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
        public a(boolean z10, C2098c<Float, C2134o> c2098c, C2098c<Float, C2134o> c2098c2, C2098c<C4292f, C2134o> c2098c3, List<C4292f> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f23839c = z10;
            this.f23840d = c2098c;
            this.f23841e = c2098c2;
            this.f23842f = c2098c3;
            this.f23843g = list;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f23839c, this.f23840d, this.f23841e, this.f23842f, this.f23843g, continuation);
            aVar.f23838b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x00c7, code lost:
        
            if (r1.m8676c(r18) == r5) goto L17;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            int i10;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = this.f23837a;
            if (i11 != 0) {
                if (i11 == 1) {
                    C8541r.m11034b(obj);
                    i10 = 2;
                    C6429s c6429s = C6429s.f21652a;
                    this.f23837a = i10;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f23838b;
            List<C4292f> list = this.f23843g;
            boolean z10 = this.f23839c;
            C2098c<C4292f, C2134o> c2098c = this.f23842f;
            C2098c<Float, C2134o> c2098c2 = this.f23841e;
            C2098c<Float, C2134o> c2098c3 = this.f23840d;
            if (z10) {
                C3408a.m5311p(c2098c3, 0.0f, interfaceC4052G);
                List<Float> list2 = C6420l0.f21596a;
                C3408a.m5311p(c2098c2, ((Number) C10083v.m14446b0(list2)).floatValue(), interfaceC4052G);
                C4101g.m6221c(interfaceC4052G, null, null, new C26047a(c2098c, list, null), 3);
                C4059J0 c4059j0M5310o = C3408a.m5310o(c2098c3, 1.0f, C2128m.m3509f(2400, 0, C2047D.f6659a, 2), interfaceC4052G);
                float fFloatValue = ((Number) C10083v.m14456l0(list2)).floatValue();
                Object objM14446b0 = C10083v.m14446b0(list2);
                i10 = 2;
                Float f10 = list2.get(1);
                Object objM14456l0 = C10083v.m14456l0(list2);
                C2086X.b bVar = new C2086X.b();
                bVar.f6754a = 2400;
                bVar.m3473b(0, objM14446b0);
                bVar.m3473b(800, f10);
                bVar.m3473b(2400, objM14456l0);
                Unit unit = Unit.f64582a;
                List listM14390t = C10076o.m14390t(c4059j0M5310o, C3408a.m5310o(c2098c2, fFloatValue, new C2086X(bVar), interfaceC4052G), C4101g.m6221c(interfaceC4052G, null, null, new c(c2098c, list, null), 3));
                C6429s c6429s2 = C6429s.f21652a;
                EnumC6409g enumC6409g = EnumC6409g.REFINEMENT;
                this.f23837a = 1;
                if (c6429s2.m8675b(enumC6409g, listM14390t, this) != enumC18475a) {
                    C6429s c6429s3 = C6429s.f21652a;
                    this.f23837a = i10;
                }
                return enumC18475a;
            }
            C3408a.m5311p(c2098c3, 0.0f, interfaceC4052G);
            C3408a.m5311p(c2098c2, ((Number) C10083v.m14446b0(C6420l0.f21596a)).floatValue(), interfaceC4052G);
            C4101g.m6221c(interfaceC4052G, null, null, new b(c2098c, list, null), 3);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m9599a(final InterfaceC21222a<Float> mainSheetContainerWidth, final InterfaceC21222a<Float> mainSheetContainerHeight, final float f10, final InterfaceC21222a<Float> lazyColumnTopY, InterfaceC25604n interfaceC25604n, final int i10) {
        Object aVar;
        boolean z10;
        C19981l.m26525g(mainSheetContainerWidth, "mainSheetContainerWidth");
        C19981l.m26525g(mainSheetContainerHeight, "mainSheetContainerHeight");
        C19981l.m26525g(lazyColumnTopY, "lazyColumnTopY");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-75235683);
        int i11 = i10 | (c25613qMo31819i.mo31814d(f10) ? 256 : 128);
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            List listM14390t = C10076o.m14390t(new C4292f(C6420l0.f21598c), new C4292f(C6420l0.f21599d));
            c25613qMo31819i.mo31810P(-1091797999);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C2098c(C10083v.m14446b0(listM14390t), C2118i1.f6835c, null, 12);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C2098c c2098c = (C2098c) objMo31795A;
            Object objM3855d = C2448C.m3855d(-1091795136, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = C2104e.m3484a(((Number) C10083v.m14446b0(C6420l0.f21596a)).floatValue());
                c25613qMo31819i.mo31830t(objM3855d);
            }
            C2098c c2098c2 = (C2098c) objM3855d;
            Object objM3855d2 = C2448C.m3855d(-1091792842, c25613qMo31819i, false);
            if (objM3855d2 == c26305a) {
                objM3855d2 = C2104e.m3484a(0.0f);
                c25613qMo31819i.mo31830t(objM3855d2);
            }
            C2098c c2098c3 = (C2098c) objM3855d2;
            c25613qMo31819i.m31917Y(false);
            C6429s.f21652a.getClass();
            InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(C6429s.f21655d, c25613qMo31819i);
            boolean z11 = true;
            if (((C6397a) interfaceC25623t0M1089c.getValue()).f21521a != EnumC6409g.REFINEMENT || ((C6397a) interfaceC25623t0M1089c.getValue()).f21522b != EnumC6401c.RUNNING) {
                z11 = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z11);
            c25613qMo31819i.mo31810P(-1091780150);
            boolean zMo31813c = c25613qMo31819i.mo31813c(z11) | c25613qMo31819i.mo31797C(c2098c3) | c25613qMo31819i.mo31797C(c2098c2) | c25613qMo31819i.mo31797C(c2098c) | c25613qMo31819i.mo31809O(listM14390t);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31813c || objMo31795A2 == c26305a) {
                z10 = true;
                aVar = new a(z11, c2098c3, c2098c2, c2098c, listM14390t, null);
                c25613qMo31819i.mo31830t(aVar);
            } else {
                aVar = objMo31795A2;
                z10 = true;
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(boolValueOf, (InterfaceC21237p) aVar, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM5180g = C3300f.m5180g(C5589f1.m8192c(C5589f1.m8208s(InterfaceC4280i.a.f14547a, mainSheetContainerWidth.invoke().floatValue()), 1.0f));
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14521b, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM5180g, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            m9600b(c2098c, c2098c3, c2098c2, C6420l0.f21597b, mainSheetContainerWidth, mainSheetContainerHeight, mainSheetContainerWidth.invoke().floatValue(), f10, lazyColumnTopY, c25613qMo31819i, ((i11 << 15) & 29360128) | 100885064);
            c25613qMo31819i.m31917Y(z10);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(mainSheetContainerHeight, f10, lazyColumnTopY, i10) { // from class: Va.w

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21222a f23998b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ float f23999c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21222a f24000d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(3127);
                    float f11 = this.f23999c;
                    InterfaceC21222a interfaceC21222a = this.f24000d;
                    C7058B.m9599a(this.f23997a, this.f23998b, f11, interfaceC21222a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m9600b(final C2098c<C4292f, C2134o> c2098c, final C2098c<Float, C2134o> c2098c2, final C2098c<Float, C2134o> c2098c3, final List<Float> list, final InterfaceC21222a<Float> interfaceC21222a, final InterfaceC21222a<Float> interfaceC21222a2, final float f10, final float f11, final InterfaceC21222a<Float> interfaceC21222a3, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1353385085);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c25613qMo31819i.mo31809O(c2098c) : c25613qMo31819i.mo31797C(c2098c) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c25613qMo31819i.mo31809O(c2098c2) : c25613qMo31819i.mo31797C(c2098c2) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= (i10 & 512) == 0 ? c25613qMo31819i.mo31809O(c2098c3) : c25613qMo31819i.mo31797C(c2098c3) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(list) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f11) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a3) ? 67108864 : 33554432;
        }
        if ((37758099 & i11) == 37758098 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            final InterfaceC4289c interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
            final float fFloatValue = interfaceC21222a.invoke().floatValue() * 1.5f;
            final float fFloatValue2 = interfaceC21222a.invoke().floatValue() * 1.5f;
            final Pair pair = new Pair(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2));
            List listM14390t = C10076o.m14390t(Float.valueOf(1.0f), Float.valueOf((fFloatValue + f11) / fFloatValue));
            c25613qMo31819i.mo31810P(2107791484);
            boolean z10 = (i11 & 14) == 4 || ((i11 & 8) != 0 && c25613qMo31819i.mo31797C(c2098c));
            Object objMo31795A = c25613qMo31819i.mo31795A();
            boolean z11 = z10;
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z11 || objMo31795A == c26305a) {
                objMo31795A = new C5810o(c2098c, 1);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            AbstractC6983b0 abstractC6983b0M8659f = C6398a0.m8659f((InterfaceC21222a) objMo31795A, interfaceC4289c, c25613qMo31819i);
            c25613qMo31819i.mo31810P(2107797804);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C25641z0(0.0f);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            final InterfaceC25614q0 interfaceC25614q0 = (InterfaceC25614q0) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8205p = C5589f1.m8205p(C5589f1.m8212w(InterfaceC4280i.a.f14547a, null, 1), fFloatValue, fFloatValue2);
            c25613qMo31819i.mo31810P(2107804574);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (objMo31795A3 == c26305a) {
                objMo31795A3 = new C7082x(interfaceC25614q0, 0);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM27074a = C20534n0.m27074a(interfaceC4280iM8205p, (InterfaceC21233l) objMo31795A3);
            c25613qMo31819i.mo31810P(2107811235);
            boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC4289c) | ((234881024 & i11) == 67108864) | c25613qMo31819i.mo31814d(fFloatValue2);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A4 == c26305a) {
                objMo31795A4 = new InterfaceC21233l() { // from class: Va.y
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC4289c offset = (InterfaceC4289c) obj;
                        C19981l.m26525g(offset, "$this$offset");
                        return new C4296j((((long) ((int) ((((Number) interfaceC21222a3.invoke()).floatValue() - (fFloatValue2 * 0.85f)) - interfaceC25614q0.mo31756a()))) & 4294967295L) | (((long) 0) << 32));
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8127a = C5522D0.m8127a(interfaceC4280iM27074a, (InterfaceC21233l) objMo31795A4);
            c25613qMo31819i.mo31810P(2107823506);
            int i12 = i11 & 112;
            boolean zMo31809O2 = c25613qMo31819i.mo31809O(abstractC6983b0M8659f) | (i12 == 32 || ((i11 & 64) != 0 && c25613qMo31819i.mo31797C(c2098c2))) | c25613qMo31819i.mo31797C(listM14390t);
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (zMo31809O2 || objMo31795A5 == c26305a) {
                objMo31795A5 = new C2168a(abstractC6983b0M8659f, c2098c2, listM14390t, 1);
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM8127a, (InterfaceC21233l) objMo31795A5);
            c25613qMo31819i.mo31810P(2107844632);
            boolean zMo31814d = c25613qMo31819i.mo31814d(fFloatValue) | c25613qMo31819i.mo31814d(fFloatValue2) | ((i11 & 896) == 256 || ((i11 & 512) != 0 && c25613qMo31819i.mo31797C(c2098c3))) | (i12 == 32 || ((i11 & 64) != 0 && c25613qMo31819i.mo31797C(c2098c2))) | c25613qMo31819i.mo31797C(list) | c25613qMo31819i.mo31809O(pair);
            Object objMo31795A6 = c25613qMo31819i.mo31795A();
            if (zMo31814d || objMo31795A6 == c26305a) {
                InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: Va.z
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        C2098c c2098c4 = c2098c3;
                        C2098c c2098c5 = c2098c2;
                        List list2 = list;
                        Pair pair2 = pair;
                        InterfaceC7566c drawWithContent = (InterfaceC7566c) obj;
                        C19981l.m26525g(drawWithContent, "$this$drawWithContent");
                        float f12 = 2;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (drawWithContent.mo10050c() >> 32)) / f12) - (fFloatValue / f12))) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
                        float f13 = fFloatValue2 * 0.05f;
                        drawWithContent.mo10004E1().f25717a.mo10027a(0.0f, f13);
                        try {
                            C7058B.m9601c(drawWithContent, C7017y.m9469b(C7017y.f23605b, ((Number) c2098c4.m3481d()).floatValue() / 2.0f), c2098c5, list2, pair2, jFloatToRawIntBits);
                            drawWithContent.mo10004E1().f25717a.mo10027a(-0.0f, -f13);
                            C7058B.m9601c(drawWithContent, C7017y.m9469b(C7017y.f23608e, ((Number) c2098c4.m3481d()).floatValue()), c2098c5, list2, pair2, jFloatToRawIntBits);
                            return Unit.f64582a;
                        } catch (Throwable th2) {
                            drawWithContent.mo10004E1().f25717a.mo10027a(-0.0f, -f13);
                            throw th2;
                        }
                    }
                };
                c25613qMo31819i.mo31830t(interfaceC21233l);
                objMo31795A6 = interfaceC21233l;
            }
            c25613qMo31819i.m31917Y(false);
            C5605l.m8222a(C5662l.m8258c(interfaceC4280iM9336a, (InterfaceC21233l) objMo31795A6), c25613qMo31819i, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Va.A
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    C7058B.m9600b(c2098c, c2098c2, c2098c3, list, interfaceC21222a, interfaceC21222a2, f10, f11, interfaceC21222a3, (InterfaceC25604n) obj, C13017o.m16738m(i10 | 1));
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m9601c(InterfaceC7566c interfaceC7566c, long j10, C2098c c2098c, List list, Pair pair, long j11) {
        float fFloatValue = ((Number) pair.getFirst()).floatValue();
        float fFloatValue2 = ((Number) pair.getSecond()).floatValue();
        InterfaceC7568e.m10049w1(interfaceC7566c, j10, 0.0f, 180.0f, false, j11, (((long) Float.floatToRawIntBits(fFloatValue)) << 32) | (((long) Float.floatToRawIntBits(fFloatValue2)) & 4294967295L), 0.0f, new C7573j(0, 0, C3408a.m5308m(((Number) c2098c.m3481d()).floatValue(), list, 1.0f), 0.0f, 30), 15, 320);
    }
}
