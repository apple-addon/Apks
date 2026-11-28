package p448Va;

import ai.C8541r;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10055G;
import bi.C10056H;
import bi.C10075n;
import bi.C10077p;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0103i;
import p010Aa.C0106l;
import p010Aa.C0107m;
import p048C4.C0558f;
import p150H.C1787a;
import p170I.C2098c;
import p170I.C2134o;
import p195J3.C2448C;
import p253M0.C3584q;
import p253M0.C3588u;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p377S.C5589f1;
import p377S.C5605l;
import p378S0.C5662l;
import p388Sa.C5779P;
import p408Ta.AbstractC6399b;
import p408Ta.C6390T;
import p408Ta.C6392V;
import p408Ta.C6396Z;
import p408Ta.C6397a;
import p408Ta.C6398a0;
import p408Ta.C6407f;
import p408Ta.C6418k0;
import p408Ta.C6422m0;
import p408Ta.C6425o;
import p408Ta.C6428r;
import p408Ta.C6429s;
import p408Ta.EnumC6401c;
import p408Ta.EnumC6409g;
import p419U0.C6546f;
import p437V.C6905F;
import p438V0.AbstractC7014v;
import p438V0.C6966L;
import p438V0.C7006n;
import p438V0.C7017y;
import p438V0.InterfaceC6967M;
import p478X0.C7564a;
import p478X0.C7572i;
import p478X0.InterfaceC7566c;
import p539a0.C8361d;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p865s3.AbstractC23015a;
import p876t3.C23264a;
import p876t3.C23265b;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Va.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7079u {

    /* JADX INFO: renamed from: Va.u$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.bubble.MetalShaderInputBubbleKt$MetalShaderInputBubble$1$1", m24904f = "MetalShaderInputBubble.kt", m24905l = {C13449BR.footerAction, C13449BR.foregroundDrawable}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public long f23974a;

        /* JADX INFO: renamed from: b */
        public int f23975b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f23976c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f23977d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C6428r f23978e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C3584q<C7059a> f23979f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC25623t0 f23980g;

        /* JADX INFO: renamed from: Va.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.bubble.MetalShaderInputBubbleKt$MetalShaderInputBubble$1$1$1", m24904f = "MetalShaderInputBubble.kt", m24905l = {142}, m24906m = "invokeSuspend")
        public static final class C26051a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f23981a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C7059a f23982b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26051a(C7059a c7059a, Continuation<? super C26051a> continuation) {
                super(2, continuation);
                this.f23982b = c7059a;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C26051a(this.f23982b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((C26051a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f23981a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.f23981a = 1;
                    C7059a c7059a = this.f23982b;
                    List<C6407f> list = c7059a.f23855c;
                    int iM14317n = C10055G.m14317n(C10077p.m14397A(list, 10));
                    if (iM14317n < 16) {
                        iM14317n = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iM14317n);
                    for (Object obj3 : list) {
                        linkedHashMap.put(((C6407f) obj3).f21553a, obj3);
                    }
                    Object objM6146e = C4054H.m6146e(new C7080v(linkedHashMap, c7059a, null), this);
                    if (objM6146e != EnumC18475a.COROUTINE_SUSPENDED) {
                        objM6146e = Unit.f64582a;
                    }
                    if (objM6146e == obj2) {
                        return obj2;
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
        public a(boolean z10, C6428r c6428r, C3584q c3584q, InterfaceC25623t0 interfaceC25623t0, Continuation continuation) {
            super(2, continuation);
            this.f23977d = z10;
            this.f23978e = c6428r;
            this.f23979f = c3584q;
            this.f23980g = interfaceC25623t0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f23977d, this.f23978e, this.f23979f, this.f23980g, continuation);
            aVar.f23976c = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r50) {
            /*
                Method dump skipped, instruction units count: 2126
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p448Va.C7079u.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m9612a(Pair pair, LinkedHashMap linkedHashMap, C6425o c6425o, C6418k0 c6418k0, Pair pair2, float f10, C7006n c7006n, C7006n c7006n2, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(7280320);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(pair) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(linkedHashMap) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c6425o) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c6418k0) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31809O(pair2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c7006n) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c7006n2) ? 8388608 : 4194304;
        }
        if ((4793491 & i11) == 4793490 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f);
            c25613qMo31819i.mo31810P(1763861467);
            boolean zMo31797C = ((3670016 & i11) == 1048576) | c25613qMo31819i.mo31797C(c6418k0);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C0107m(c7006n, 2, c6418k0);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM8193d, (InterfaceC21233l) objMo31795A);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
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
            int i12 = (i11 & 14) | ((i11 >> 9) & 112);
            m9614c(pair, pair2, (C6407f) C10056H.m14322q("main", linkedHashMap), f10, c6425o, c25613qMo31819i, ((i11 >> 6) & 7168) | i12 | ((i11 << 6) & 57344));
            m9613b(pair, pair2, c7006n2, (C6407f) C10056H.m14322q("main", linkedHashMap), f10, (C6422m0) c25613qMo31819i.mo31835y(C6390T.f21501a), (C6407f) C10056H.m14322q("red", linkedHashMap), (C6407f) C10056H.m14322q("orange", linkedHashMap), (C6407f) C10056H.m14322q("white", linkedHashMap), (C6407f) C10056H.m14322q("blue", linkedHashMap), c25613qMo31819i, i12 | ((i11 >> 15) & 896) | ((i11 >> 3) & 57344));
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C7071m(pair, linkedHashMap, c6425o, c6418k0, pair2, f10, c7006n, c7006n2, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX INFO: renamed from: b */
    public static final void m9613b(final Pair pair, final Pair pair2, final C7006n c7006n, final C6407f c6407f, final float f10, final C6422m0 c6422m0, final C6407f c6407f2, final C6407f c6407f3, final C6407f c6407f4, final C6407f c6407f5, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        Pair pair3;
        Object obj;
        int i12;
        final float f11;
        final long j10;
        final float f12;
        InterfaceC4280i interfaceC4280i;
        ?? r13;
        final C6407f c6407f6 = c6407f;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1373604150);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(pair) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            pair3 = pair2;
            i11 |= c25613qMo31819i.mo31809O(pair3) ? 32 : 16;
        } else {
            pair3 = pair2;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c7006n) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c6407f6) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f10) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i10 & 196608) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c6422m0) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i10 & 1572864) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c6407f2) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c6407f3) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c6407f4) ? 67108864 : 33554432;
        }
        if ((i10 & C16311C.ENCODING_PCM_32BIT) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c6407f5) ? 536870912 : 268435456;
        }
        if ((i11 & 306783379) == 306783378 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(((Number) pair3.getFirst()).floatValue())) << 32) | (((long) Float.floatToRawIntBits(((Number) pair3.getSecond()).floatValue())) & 4294967295L);
            float f13 = 2;
            final float fFloatValue = ((Number) pair2.getFirst()).floatValue() / f13;
            float fFloatValue2 = ((Number) pair2.getSecond()).floatValue() / f13;
            c25613qMo31819i.mo31810P(-457894100);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            Object obj2 = InterfaceC25604n.a.f87992a;
            if (objMo31795A == obj2) {
                objMo31795A = AbstractC7014v.a.m9463f(new Pair[]{new Pair(Float.valueOf(0.85f), new C7017y(C7017y.m9469b(c6422m0.f21604d, 0.7f))), new Pair(Float.valueOf(1.0f), new C7017y(C7017y.f23608e))}, 0L, 0.0f, 14);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            final AbstractC7014v abstractC7014v = (AbstractC7014v) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8205p = C5589f1.m8205p(C5589f1.m8212w(InterfaceC4280i.a.f14547a, null, 1), ((C4292f) pair.getFirst()).f14580a, ((C4292f) pair.getSecond()).f14580a);
            c25613qMo31819i.mo31810P(-457884068);
            boolean zMo31814d = c25613qMo31819i.mo31814d(fFloatValue) | c25613qMo31819i.mo31814d(fFloatValue2) | c25613qMo31819i.mo31816f(jFloatToRawIntBits) | ((i11 & 896) == 256) | c25613qMo31819i.mo31797C(c6407f6) | ((57344 & i11) == 16384);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31814d || objMo31795A2 == obj2) {
                i12 = i11;
                f11 = fFloatValue2;
                j10 = jFloatToRawIntBits;
                obj = new InterfaceC21233l() { // from class: Va.n
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj3) {
                        InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj3;
                        C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                        graphicsLayer.mo9356v0(true);
                        graphicsLayer.mo9339B1(new C8361d(new C7078t(fFloatValue, f11, j10)));
                        graphicsLayer.mo9342L(c7006n);
                        C6407f c6407f7 = c6407f6;
                        graphicsLayer.mo9355r0(c6407f7.f21554b.m8661b().getFirst().floatValue());
                        graphicsLayer.mo9351f1(c6407f7.f21554b.m8661b().getSecond().floatValue());
                        graphicsLayer.mo9354r(c6407f7.f21556d.m8661b().getFirst().floatValue());
                        graphicsLayer.mo9340F(c6407f7.f21555c.m8661b().getSecond().floatValue() + f10);
                        return Unit.f64582a;
                    }
                };
                f12 = fFloatValue;
                c6407f6 = c6407f6;
                c25613qMo31819i.mo31830t(obj);
            } else {
                i12 = i11;
                f11 = fFloatValue2;
                obj = objMo31795A2;
                j10 = jFloatToRawIntBits;
                f12 = fFloatValue;
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM8205p, (InterfaceC21233l) obj);
            c25613qMo31819i.mo31810P(-457853754);
            boolean zMo31814d2 = c25613qMo31819i.mo31814d(f12) | c25613qMo31819i.mo31814d(f11) | c25613qMo31819i.mo31816f(j10) | c25613qMo31819i.mo31797C(c6407f6) | ((i12 & 112) == 32) | c25613qMo31819i.mo31797C(c6407f2) | ((i12 & 458752) == 131072) | c25613qMo31819i.mo31797C(c6407f3) | c25613qMo31819i.mo31797C(c6407f4) | c25613qMo31819i.mo31797C(c6407f5);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31814d2 || objMo31795A3 == obj2) {
                interfaceC4280i = interfaceC4280iM9336a;
                final float f14 = f11;
                r13 = 0;
                final long j11 = j10;
                final C6407f c6407f7 = c6407f6;
                InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: Va.o
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj3) throws Throwable {
                        long j12;
                        C6422m0 c6422m1 = c6422m0;
                        C6407f c6407f8 = c6407f3;
                        C6407f c6407f9 = c6407f4;
                        Pair pair4 = pair2;
                        C6407f c6407f10 = c6407f2;
                        C6407f c6407f11 = c6407f5;
                        InterfaceC7566c drawWithContent = (InterfaceC7566c) obj3;
                        C19981l.m26525g(drawWithContent, "$this$drawWithContent");
                        float f15 = 2;
                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (drawWithContent.mo10050c() >> 32)) / f15) - f12)) << 32) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (drawWithContent.mo10050c() & 4294967295L)) / f15) - f14)) & 4294967295L);
                        C7572i c7572i = C7572i.f25725a;
                        AbstractC7014v abstractC7014v2 = abstractC7014v;
                        long j13 = j11;
                        drawWithContent.mo10002D0(abstractC7014v2, jFloatToRawIntBits2, j13, c7572i);
                        float f16 = 1;
                        C6407f c6407f12 = c6407f7;
                        float fFloatValue3 = f16 / c6407f12.f21554b.m8661b().getFirst().floatValue();
                        float fFloatValue4 = f16 / c6407f12.f21554b.m8661b().getSecond().floatValue();
                        long jMo10052t = drawWithContent.mo10052t();
                        C7564a.b bVarMo10004E1 = drawWithContent.mo10004E1();
                        long jM10022d = bVarMo10004E1.m10022d();
                        bVarMo10004E1.m10019a().save();
                        try {
                            bVarMo10004E1.f25717a.mo10028b(fFloatValue3, fFloatValue4, jMo10052t);
                            try {
                                C6398a0.m8655b(drawWithContent, C7017y.m9469b(C7017y.f23609f, 0.7f), 360.0f, jFloatToRawIntBits2, true, null, new C0103i(pair4, 2, c6407f10), new C6546f(j13), 610);
                                C6398a0.m8655b(drawWithContent, C7017y.m9469b(c6422m1.f21613m, c6407f8.f21556d.m8661b().getFirst().floatValue()), 360.0f, jFloatToRawIntBits2, true, null, new C6905F(pair4, 1, c6407f8), new C6546f(j13), 610);
                                C6398a0.m8655b(drawWithContent, C7017y.m9469b(c6422m1.f21614n, c6407f9.f21556d.m8661b().getFirst().floatValue()), 360.0f, jFloatToRawIntBits2, true, null, new C5779P(pair4, 1, c6407f9), new C6546f(j13), 610);
                                C6398a0.m8655b(drawWithContent, c6422m1.f21607g, 360.0f, jFloatToRawIntBits2, true, null, new C0106l(pair4, 1, c6407f11), new C6546f(j13), 610);
                                C1787a.m3023i(bVarMo10004E1, jM10022d);
                                return Unit.f64582a;
                            } catch (Throwable th2) {
                                th = th2;
                                j12 = jM10022d;
                                C1787a.m3023i(bVarMo10004E1, j12);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            j12 = jM10022d;
                        }
                    }
                };
                c25613qMo31819i.mo31830t(interfaceC21233l);
                objMo31795A3 = interfaceC21233l;
            } else {
                interfaceC4280i = interfaceC4280iM9336a;
                r13 = 0;
            }
            c25613qMo31819i.m31917Y(r13);
            C5605l.m8222a(C5662l.m8258c(interfaceC4280i, (InterfaceC21233l) objMo31795A3), c25613qMo31819i, r13);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Va.p
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    Pair pair4 = pair;
                    Pair pair5 = pair2;
                    C7006n c7006n2 = c7006n;
                    C6407f c6407f8 = c6407f4;
                    C6407f c6407f9 = c6407f5;
                    C7079u.m9613b(pair4, pair5, c7006n2, c6407f, f10, c6422m0, c6407f2, c6407f3, c6407f8, c6407f9, (InterfaceC25604n) obj3, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m9614c(final Pair<C4292f, C4292f> pair, final Pair<Float, Float> pair2, C6407f c6407f, final float f10, final C6425o c6425o, InterfaceC25604n interfaceC25604n, final int i10) {
        Pair<C4292f, C4292f> pair3;
        int i11;
        boolean z10;
        boolean z11;
        final C6407f c6407f2 = c6407f;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1919426321);
        if ((i10 & 6) == 0) {
            pair3 = pair;
            i11 = (c25613qMo31819i.mo31809O(pair3) ? 4 : 2) | i10;
        } else {
            pair3 = pair;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(pair2) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c6407f2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c6425o) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C6422m0 c6422m0 = (C6422m0) c25613qMo31819i.mo31835y(C6390T.f21501a);
            AbstractC6399b.d dVar = c6425o.f21631b;
            AbstractC6399b.d dVar2 = c6425o.f21630a;
            float fM19294B = ExtensionsKt.m19294B(pair3.getFirst().f14580a, c25613qMo31819i);
            float fM19294B2 = ExtensionsKt.m19294B(pair3.getSecond().f14580a, c25613qMo31819i);
            float f11 = 2;
            float fFloatValue = pair2.getFirst().floatValue() / f11;
            float fFloatValue2 = pair2.getSecond().floatValue() / f11;
            float f12 = fM19294B / 2.0f;
            float f13 = fM19294B2 / 2.0f;
            c25613qMo31819i.mo31810P(-789302784);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                Float fValueOf = Float.valueOf(0.5f);
                long j10 = C7017y.f23611h;
                objMo31795A = new C6396Z(new Pair[]{new Pair(fValueOf, new C7017y(j10)), new Pair(Float.valueOf(0.7f), new C7017y(c6422m0.f21603c)), new Pair(Float.valueOf(0.9f), new C7017y(j10))}, f12, f13, fFloatValue, fFloatValue2);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            AbstractC7014v abstractC7014v = (AbstractC7014v) objMo31795A;
            Object objM3855d = C2448C.m3855d(-789289088, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                Float fValueOf2 = Float.valueOf((float) r15);
                long j11 = C7017y.f23611h;
                objM3855d = new C6396Z(new Pair[]{new Pair(fValueOf2, new C7017y(j11)), new Pair(Float.valueOf(0.7f), new C7017y(c6422m0.f21603c)), new Pair(Float.valueOf(0.9f), new C7017y(j11))}, f12, f13, fFloatValue, fFloatValue2);
                c25613qMo31819i.mo31830t(objM3855d);
            }
            AbstractC7014v abstractC7014v2 = (AbstractC7014v) objM3855d;
            c25613qMo31819i.m31917Y(false);
            C2098c<Float, C2134o> c2098c = dVar.f21534c;
            float fFloatValue3 = c2098c.m3481d().floatValue();
            c25613qMo31819i.mo31810P(-789275443);
            boolean zMo31814d = c25613qMo31819i.mo31814d(fFloatValue3);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31814d || objMo31795A2 == c26305a) {
                Float fValueOf3 = Float.valueOf(0.4f - c2098c.m3481d().floatValue());
                long j12 = C7017y.f23611h;
                objMo31795A2 = new C6396Z(new Pair[]{new Pair(fValueOf3, new C7017y(j12)), new Pair(Float.valueOf(0.7f), new C7017y(c6422m0.f21614n)), new Pair(Float.valueOf((c2098c.m3481d().floatValue() / 3) + 0.7f), new C7017y(C7017y.m9469b(c6422m0.f21614n, 0.5f))), new Pair(Float.valueOf(c2098c.m3481d().floatValue() + 0.7f), new C7017y(j12))}, f12, f13, fFloatValue, fFloatValue2);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            AbstractC7014v abstractC7014v3 = (AbstractC7014v) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            float fFloatValue4 = c2098c.m3481d().floatValue();
            c25613qMo31819i.mo31810P(-789256528);
            boolean zMo31814d2 = c25613qMo31819i.mo31814d(fFloatValue4);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31814d2 || objMo31795A3 == c26305a) {
                Float fValueOf4 = Float.valueOf(0.4f);
                long j13 = C7017y.f23611h;
                objMo31795A3 = new C6396Z(new Pair[]{new Pair(fValueOf4, new C7017y(j13)), new Pair(Float.valueOf(0.8f), new C7017y(c6422m0.f21603c)), new Pair(Float.valueOf(c2098c.m3481d().floatValue() + 0.8f), new C7017y(j13))}, f12, f13, fFloatValue, fFloatValue2);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            AbstractC7014v abstractC7014v4 = (AbstractC7014v) objMo31795A3;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8205p = C5589f1.m8205p(C5589f1.m8212w(InterfaceC4280i.a.f14547a, null, 1), pair.getFirst().f14580a, pair.getSecond().f14580a);
            c25613qMo31819i.mo31810P(-789236306);
            if ((i11 & 7168) == 2048) {
                z11 = true;
                z10 = true;
            } else {
                z10 = true;
                z11 = false;
            }
            c6407f2 = c6407f;
            boolean zMo31797C = z11 | c25613qMo31819i.mo31797C(c6407f2);
            final C2098c<Float, C2134o> c2098c2 = dVar2.f21534c;
            boolean zMo31797C2 = zMo31797C | c25613qMo31819i.mo31797C(c2098c2);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A4 == c26305a) {
                objMo31795A4 = new InterfaceC21233l() { // from class: Va.q
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                        C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                        C6407f c6407f3 = c6407f2;
                        graphicsLayer.mo9340F(c6407f3.f21555c.m8661b().getSecond().floatValue() + f10);
                        graphicsLayer.mo9354r(((Number) c2098c2.m3481d()).floatValue());
                        graphicsLayer.mo9346P(2);
                        AbstractC6399b abstractC6399b = c6407f3.f21554b;
                        graphicsLayer.mo9355r0(abstractC6399b.m8661b().getFirst().floatValue() * 1.428f);
                        graphicsLayer.mo9351f1(abstractC6399b.m8661b().getSecond().floatValue() * 1.428f);
                        graphicsLayer.mo9356v0(false);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM8205p, (InterfaceC21233l) objMo31795A4);
            c25613qMo31819i.mo31810P(-789220302);
            boolean zMo31809O = ((i11 & 112) == 32 ? z10 : false) | c25613qMo31819i.mo31809O(abstractC7014v4) | c25613qMo31819i.mo31809O(abstractC7014v3);
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A5 == c26305a) {
                C7076r c7076r = new C7076r(0, pair2, abstractC7014v4, abstractC7014v3, abstractC7014v, abstractC7014v2);
                c25613qMo31819i.mo31830t(c7076r);
                objMo31795A5 = c7076r;
            }
            c25613qMo31819i.m31917Y(false);
            C5605l.m8222a(C5662l.m8258c(interfaceC4280iM9336a, (InterfaceC21233l) objMo31795A5), c25613qMo31819i, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Va.s
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    C7079u.m9614c(pair, pair2, c6407f2, f10, c6425o, (InterfaceC25604n) obj, C13017o.m16738m(i10 | 1));
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static final void m9615d(Pair<C4292f, C4292f> pair, C6428r inputParams, InterfaceC25604n interfaceC25604n, int i10) {
        C3584q c3584q;
        C6428r c6428r;
        C19981l.m26525g(inputParams, "inputParams");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-740919957);
        int i11 = (i10 & 6) == 0 ? (c25613qMo31819i.mo31809O(pair) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(inputParams) ? 32 : 16;
        }
        int i12 = i11;
        if ((i12 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c6428r = inputParams;
        } else {
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(((PlaylistEditViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(PlaylistEditViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i)).getTypingSpeed(), c25613qMo31819i);
            C6429s.f21652a.getClass();
            InterfaceC25623t0 interfaceC25623t0M1089c2 = C0558f.m1089c(C6429s.f21655d, c25613qMo31819i);
            boolean z10 = C10075n.m14383q0(new EnumC6409g[]{EnumC6409g.PRE_INPUT, EnumC6409g.INPUT}).contains(((C6397a) interfaceC25623t0M1089c2.getValue()).f21521a) && ((C6397a) interfaceC25623t0M1089c2.getValue()).f21522b == EnumC6401c.RUNNING;
            c25613qMo31819i.mo31810P(1980373235);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C3584q();
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C3584q c3584q2 = (C3584q) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            Boolean boolValueOf = Boolean.valueOf(z10);
            c25613qMo31819i.mo31810P(1980379247);
            boolean zMo31813c = ((i12 & 112) == 32) | c25613qMo31819i.mo31813c(z10) | c25613qMo31819i.mo31809O(interfaceC25623t0M1089c);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31813c || objMo31795A2 == c26305a) {
                c3584q = c3584q2;
                a aVar = new a(z10, inputParams, c3584q, interfaceC25623t0M1089c, null);
                c25613qMo31819i.mo31830t(aVar);
                objMo31795A2 = aVar;
            } else {
                c3584q = c3584q2;
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(boolValueOf, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, c25613qMo31819i);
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
            c25613qMo31819i.mo31810P(1311688569);
            ListIterator listIterator = c3584q.listIterator();
            while (true) {
                C3588u c3588u = (C3588u) listIterator;
                if (!c3588u.hasNext()) {
                    break;
                }
                C7059a c7059a = (C7059a) c3588u.next();
                List<C6407f> list = c7059a.f23855c;
                int iM14317n = C10055G.m14317n(C10077p.m14397A(list, 10));
                if (iM14317n < 16) {
                    iM14317n = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iM14317n);
                for (Object obj : list) {
                    linkedHashMap.put(((C6407f) obj).f21553a, obj);
                }
                m9612a(pair, linkedHashMap, c7059a.f23853a, c7059a.f23854b, c6428r.f21645c, inputParams.f21646d, c6428r.f21650h, c6428r.f21651i, c25613qMo31819i, i12 & 14);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6392V(pair, c6428r, i10, 1);
        }
    }
}
