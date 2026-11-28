package p408Ta;

import ai.C8537n;
import ai.C8541r;
import android.annotation.SuppressLint;
import android.content.res.Configuration;
import android.os.Build;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.AbstractC10052D;
import bi.C10077p;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11156j;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.p586ui.modal.C15383L;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p064Ck.C0658F;
import p064Ck.C0659G;
import p064Ck.C0722w;
import p093E5.C0999a;
import p150H.C1771S;
import p150H.C1816l0;
import p150H.InterfaceC1775U;
import p151H0.C1853i;
import p170I.C2045C;
import p170I.C2047D;
import p170I.C2110g;
import p170I.C2112g1;
import p170I.C2128m;
import p195J3.C2444A;
import p195J3.C2448C;
import p212K.C2983V0;
import p234L0.C3411d;
import p292Nj.InterfaceC4052G;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p377S.C5550O0;
import p377S.C5589f1;
import p377S.C5605l;
import p378S0.C5662l;
import p388Sa.C5806k;
import p429Ua.C6677B;
import p429Ua.C6681F;
import p429Ua.C6698X;
import p429Ua.C6705c;
import p438V0.AbstractC7014v;
import p438V0.C7017y;
import p448Va.C7069k;
import p448Va.C7079u;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p865s3.AbstractC23015a;
import p876t3.C23264a;
import p876t3.C23265b;
import p902ui.C23534e;
import p902ui.C23535f;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25551T;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ta.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6416j0 {

    /* JADX INFO: renamed from: Ta.j0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC1775U, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21222a<String> f21576a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f21577b;

        public a(InterfaceC21222a<String> interfaceC21222a, boolean z10) {
            this.f21576a = interfaceC21222a;
            this.f21577b = z10;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC1775U interfaceC1775U, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC1775U AnimatedVisibility = interfaceC1775U;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            num.intValue();
            C19981l.m26525g(AnimatedVisibility, "$this$AnimatedVisibility");
            C1816l0.m3037b(this.f21576a.invoke(), null, C2128m.m3509f(2000, 0, null, 6), null, C1853i.m3073c(-1937204623, true, new C6414i0(this.f21577b), interfaceC25604n2), interfaceC25604n2, 24960, 10);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Ta.j0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21238q<EnumC6405e, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Pair<C4292f, C4292f> f21578a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6427q f21579b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C6421m f21580c;

        /* JADX INFO: renamed from: Ta.j0$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f21581a;

            static {
                int[] iArr = new int[EnumC6405e.values().length];
                try {
                    iArr[EnumC6405e.IDLE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC6405e.PRE_INPUT_INPUT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC6405e.GENERATION.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC6405e.TRACK.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f21581a = iArr;
            }
        }

        public b(Pair<C4292f, C4292f> pair, C6427q c6427q, C6421m c6421m) {
            this.f21578a = pair;
            this.f21579b = c6427q;
            this.f21580c = c6421m;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(EnumC6405e enumC6405e, InterfaceC25604n interfaceC25604n, Integer num) {
            EnumC6405e state = enumC6405e;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(state, "state");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC25604n2.mo31809O(state) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                int i10 = a.f21581a[state.ordinal()];
                Pair<C4292f, C4292f> pair = this.f21578a;
                if (i10 == 1) {
                    interfaceC25604n2.mo31810P(1438685317);
                    C6677B.m9043d(pair, this.f21579b, interfaceC25604n2, 0);
                    interfaceC25604n2.mo31804J();
                } else if (i10 == 2 || i10 == 3) {
                    interfaceC25604n2.mo31810P(1438956505);
                    C6677B.m9042c(pair, this.f21580c, interfaceC25604n2, 0);
                    interfaceC25604n2.mo31804J();
                } else {
                    if (i10 != 4) {
                        interfaceC25604n2.mo31810P(1431881099);
                        interfaceC25604n2.mo31804J();
                        throw new C8537n();
                    }
                    interfaceC25604n2.mo31810P(1439178000);
                    interfaceC25604n2.mo31804J();
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Ta.j0$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.PlaylistMetalShaderKt$PlaylistMetalShader$1$1", m24904f = "PlaylistMetalShader.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC25623t0 f21582a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0 f21583b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC25623t0<String> f21584c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, InterfaceC25623t0 interfaceC25623t2, Continuation continuation) {
            super(2, continuation);
            this.f21582a = interfaceC25623t0;
            this.f21583b = interfaceC25623t1;
            this.f21584c = interfaceC25623t2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f21582a, this.f21583b, this.f21584c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            if (((EnumC11156j) this.f21582a.getValue()) != EnumC11156j.GENERATED_TRACKS_LOADED) {
                this.f21584c.setValue((String) this.f21583b.getValue());
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Ta.j0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC21238q<EnumC6405e, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C6427q f21585a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6421m f21586b;

        /* JADX INFO: renamed from: Ta.j0$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f21587a;

            static {
                int[] iArr = new int[EnumC6405e.values().length];
                try {
                    iArr[EnumC6405e.TRACK.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f21587a = iArr;
            }
        }

        public d(C6427q c6427q, C6421m c6421m) {
            this.f21585a = c6427q;
            this.f21586b = c6421m;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(EnumC6405e enumC6405e, InterfaceC25604n interfaceC25604n, Integer num) {
            EnumC6405e backgroundType = enumC6405e;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(backgroundType, "backgroundType");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC25604n2.mo31809O(backgroundType) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else if (a.f21587a[backgroundType.ordinal()] == 1) {
                interfaceC25604n2.mo31810P(-1795890466);
                C25551T c25551t = C6698X.f22675a;
                C6698X.m9048c(((C6705c) interfaceC25604n2.mo31835y(c25551t)).f22708b, ((C6705c) interfaceC25604n2.mo31835y(c25551t)).f22709c, false, interfaceC25604n2, 0, 4);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(-1795617790);
                C6416j0.m8668f(this.f21585a, this.f21586b, interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Ta.j0$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC21238q<InterfaceC1775U, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21222a<EnumC6405e> f21588a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21222a<Boolean> f21589b;

        /* JADX WARN: Multi-variable type inference failed */
        public e(InterfaceC21222a<? extends EnumC6405e> interfaceC21222a, InterfaceC21222a<Boolean> interfaceC21222a2) {
            this.f21588a = interfaceC21222a;
            this.f21589b = interfaceC21222a2;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC1775U interfaceC1775U, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC1775U AnimatedVisibility = interfaceC1775U;
            num.intValue();
            C19981l.m26525g(AnimatedVisibility, "$this$AnimatedVisibility");
            InterfaceC21222a<Boolean> interfaceC21222a = this.f21589b;
            C6416j0.m8666d(this.f21588a, interfaceC21222a, interfaceC25604n, 0);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m8663a(final float f10, final InterfaceC21222a<String> interfaceC21222a, final InterfaceC21222a<? extends EnumC11156j> interfaceC21222a2, final boolean z10, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(804437851);
        if ((((c25613qMo31819i.mo31814d(f10) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16) | (c25613qMo31819i.mo31797C(interfaceC21222a2) ? 256 : 128) | (c25613qMo31819i.mo31813c(z10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024)) & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f);
            float f11 = C15383L.f52095j;
            C1771S.m2999d(interfaceC21222a2.invoke() == EnumC11156j.GENERATING && interfaceC21222a.invoke().length() > 0, C5550O0.m8149g(interfaceC4280iM8194e, f11, f10 + f11), C6413i.f21571a, C6413i.f21572b, null, C1853i.m3073c(-59775949, true, new a(interfaceC21222a, z10), c25613qMo31819i), c25613qMo31819i, 200064, 16);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(f10, interfaceC21222a, interfaceC21222a2, z10, i10) { // from class: Ta.g0

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ float f21563a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21222a f21564b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21222a f21565c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ boolean f21566d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21222a interfaceC21222a3 = this.f21565c;
                    boolean z11 = this.f21566d;
                    C6416j0.m8663a(this.f21563a, this.f21564b, interfaceC21222a3, z11, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ConfigurationScreenWidthHeight"})
    /* JADX INFO: renamed from: b */
    public static final void m8664b(C6427q idleParams, C6421m generationParams, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(idleParams, "idleParams");
        C19981l.m26525g(generationParams, "generationParams");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1271022381);
        if ((((c25613qMo31819i.mo31809O(idleParams) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(generationParams) ? 32 : 16)) & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Configuration configuration = (Configuration) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30408a);
            float f10 = configuration.screenWidthDp;
            float f11 = configuration.screenHeightDp;
            C2045C c2045c = C2047D.f6662d;
            Pair pair = new Pair(new C4292f(((C4292f) C2110g.m3486a(f10, C2128m.m3509f(C13449BR.isSeeAllInvisible, 0, c2045c, 2), "screenWidth", c25613qMo31819i, C13449BR.showDescription, 8).getValue()).f14580a), new C4292f(((C4292f) C2110g.m3486a(f11, C2128m.m3509f(C13449BR.isSeeAllInvisible, 0, c2045c, 2), "screenHeight", c25613qMo31819i, C13449BR.showDescription, 8).getValue()).f14580a));
            C6429s.f21652a.getClass();
            InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(C6429s.f21659h, c25613qMo31819i);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            c25613qMo31819i.mo31810P(554084043);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C2112g1(4);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C1816l0.m3037b((EnumC6405e) ((C6397a) interfaceC25623t0M1089c.getValue()).f21521a, C5662l.m8257b(aVar, (InterfaceC21233l) objMo31795A), C2128m.m3509f(500, 0, c2045c, 2), null, C1853i.m3073c(-43077800, true, new b(pair, idleParams, generationParams), c25613qMo31819i), c25613qMo31819i, 24576, 8);
            c25613qMo31819i = c25613qMo31819i;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6402c0(idleParams, generationParams, i10);
        }
    }

    @SuppressLint({"ConfigurationScreenWidthHeight"})
    /* JADX INFO: renamed from: c */
    public static final void m8665c(final InterfaceC21222a<Integer> typingSpeed, final C6423n generationParams, final C6428r inputParams, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C19981l.m26525g(typingSpeed, "typingSpeed");
        C19981l.m26525g(generationParams, "generationParams");
        C19981l.m26525g(inputParams, "inputParams");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1273014261);
        if ((i10 & 48) == 0) {
            i11 = (c25613qMo31819i.mo31809O(generationParams) ? 32 : 16) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(inputParams) ? 256 : 128;
        }
        if ((i11 & C13449BR.footerAction) == 144 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C25551T c25551t = AndroidCompositionLocals_androidKt.f30408a;
            Pair pair = new Pair(new C4292f(((Configuration) c25613qMo31819i.mo31835y(c25551t)).screenWidthDp), new C4292f(((Configuration) c25613qMo31819i.mo31835y(c25551t)).screenHeightDp));
            C7079u.m9615d(pair, inputParams, c25613qMo31819i, (i11 >> 3) & 112);
            C7069k.m9606e(pair, generationParams, c25613qMo31819i, i11 & 112);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ta.f0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C6416j0.m8665c(typingSpeed, generationParams, inputParams, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX INFO: renamed from: d */
    public static final void m8666d(InterfaceC21222a<? extends EnumC6405e> interfaceC21222a, InterfaceC21222a<Boolean> interfaceC21222a2, InterfaceC25604n interfaceC25604n, int i10) {
        float f10;
        Pair pair;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1864960489);
        if ((((c25613qMo31819i.mo31797C(interfaceC21222a) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(interfaceC21222a2) ? 32 : 16)) & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            EnumC6405e state = interfaceC21222a.invoke();
            boolean zBooleanValue = interfaceC21222a2.invoke().booleanValue();
            C19981l.m26525g(state, "state");
            int[] iArr = C6389S.f21500a;
            int i11 = iArr[state.ordinal()];
            if (i11 == 1) {
                f10 = 1.0f;
            } else if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new C8537n();
                    }
                    if (zBooleanValue) {
                        f10 = 1.0f;
                    }
                }
                f10 = 0.0f;
            } else {
                f10 = 0.8f;
            }
            InterfaceC25516D1 interfaceC25516D1M3487b = C2110g.m3487b(f10, C2128m.m3509f(500, 0, C2047D.f6662d, 2), "gradientAlpha", c25613qMo31819i, 3072, 20);
            EnumC6405e state2 = interfaceC21222a.invoke();
            C19981l.m26525g(state2, "state");
            int i12 = iArr[state2.ordinal()];
            if (i12 == 1) {
                pair = new Pair(Float.valueOf(0.3f), Float.valueOf(0.7f));
            } else if (i12 == 2) {
                pair = new Pair(Float.valueOf(0.0f), Float.valueOf(0.3f));
            } else if (i12 == 3) {
                pair = new Pair(Float.valueOf(0.3f), Float.valueOf(0.7f));
            } else {
                if (i12 != 4) {
                    throw new C8537n();
                }
                pair = new Pair(Float.valueOf(0.0f), Float.valueOf(0.7f));
            }
            float fFloatValue = ((Number) pair.component1()).floatValue();
            float fFloatValue2 = ((Number) pair.component2()).floatValue();
            float fFloatValue3 = ((Number) interfaceC25516D1M3487b.getValue()).floatValue();
            EnumC6405e enumC6405eInvoke = interfaceC21222a.invoke();
            c25613qMo31819i.mo31810P(100042274);
            boolean zMo31814d = c25613qMo31819i.mo31814d(fFloatValue3) | c25613qMo31819i.mo31809O(enumC6405eInvoke);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31814d || objMo31795A == c26305a) {
                float fFloatValue4 = ((Number) interfaceC25516D1M3487b.getValue()).floatValue();
                C23535f c23535f = new C23535f(0, 12, 1);
                ArrayList arrayList = new ArrayList(C10077p.m14397A(c23535f, 10));
                Iterator<Integer> it = c23535f.iterator();
                while (((C23534e) it).f78737c) {
                    float fMo2110a = ((AbstractC10052D) it).mo2110a();
                    float f11 = 12;
                    float f12 = (((fFloatValue2 - fFloatValue) * fMo2110a) / f11) + fFloatValue;
                    float f13 = 1.0f - (fMo2110a / f11);
                    float f14 = (3.0f - (f13 * 2.0f)) * f13 * f13 * fFloatValue4;
                    Float fValueOf = Float.valueOf(f12);
                    long j10 = C7017y.f23605b;
                    if (f14 < 0.0f) {
                        f14 = 0.0f;
                    }
                    arrayList.add(new Pair(fValueOf, new C7017y(C7017y.m9469b(j10, f14))));
                }
                Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                objMo31795A = AbstractC7014v.a.m9465h((Pair[]) Arrays.copyOf(pairArr, pairArr.length), 0.0f, 0.0f, 14);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            AbstractC7014v abstractC7014v = (AbstractC7014v) objMo31795A;
            Object objM3855d = C2448C.m3855d(100049945, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = new C2983V0(8);
                c25613qMo31819i.mo31830t(objM3855d);
            }
            c25613qMo31819i.m31917Y(false);
            C6398a0.m8654a((InterfaceC21222a) objM3855d, new AbstractC6411h.a(abstractC7014v), 24, c25613qMo31819i, 6);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6400b0(i10, 0, interfaceC21222a, interfaceC21222a2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:132:0x0415  */
    /* JADX WARN: Code duplicated, block: B:136:0x0435  */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x029e, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8667e(final float f10, final InterfaceC21222a<Boolean> isRationaleVisible, final C6427q c6427q, C6428r c6428r, final C6423n c6423n, final C6421m c6421m, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC25623t0 interfaceC25623t0;
        boolean z10;
        Object objValueOf;
        InterfaceC25604n.a.C26305a c26305a;
        InterfaceC25623t0 interfaceC25623t1;
        boolean z11;
        boolean z12;
        boolean zMo31809O;
        Object objMo31795A;
        boolean zMo31809O2;
        Object objMo31795A2;
        C19981l.m26525g(isRationaleVisible, "isRationaleVisible");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-865636017);
        int i11 = i10 | (c25613qMo31819i.mo31814d(f10) ? 4 : 2) | (c25613qMo31819i.mo31797C(isRationaleVisible) ? 32 : 16) | (c25613qMo31819i.mo31809O(c6427q) ? 256 : 128) | (c25613qMo31819i.mo31809O(c6428r) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31809O(c6423n) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31809O(c6421m) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if ((74899 & i11) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c6428r = c6428r;
        } else {
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            PlaylistEditViewModel playlistEditViewModel = (PlaylistEditViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(PlaylistEditViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(playlistEditViewModel.getShaderState(), c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M1089c2 = C0558f.m1089c(playlistEditViewModel.getMotionEnabled(), c25613qMo31819i);
            final InterfaceC25623t0 interfaceC25623t0M1089c3 = C0558f.m1089c(playlistEditViewModel.getEditState(), c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M1089c4 = C0558f.m1089c(playlistEditViewModel.getGenerationMessage(), c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M1089c5 = C0558f.m1089c(playlistEditViewModel.getTypingSpeed(), c25613qMo31819i);
            C6705c c6705c = (C6705c) c25613qMo31819i.mo31835y(C6698X.f22675a);
            C6429s.f21652a.getClass();
            final InterfaceC25623t0 interfaceC25623t0M1089c6 = C0558f.m1089c(C6429s.f21655d, c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M1089c7 = C0558f.m1089c(C6429s.f21659h, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-686910643);
            boolean zMo31809O3 = c25613qMo31819i.mo31809O(interfaceC25623t0M1089c7);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a2 = InterfaceC25604n.a.f87992a;
            if (zMo31809O3 || objMo31795A3 == c26305a2) {
                objMo31795A3 = new C0722w(interfaceC25623t0M1089c7, 2);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A3;
            c25613qMo31819i.m31917Y(false);
            EnumC11156j enumC11156j = (EnumC11156j) interfaceC25623t0M1089c3.getValue();
            c25613qMo31819i.mo31810P(-686908791);
            boolean zMo31809O4 = c25613qMo31819i.mo31809O(enumC11156j);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31809O4 || objMo31795A4 == c26305a2) {
                EnumC11156j enumC11156j2 = (EnumC11156j) interfaceC25623t0M1089c3.getValue();
                C19981l.m26525g(enumC11156j2, "<this>");
                objMo31795A4 = Boolean.valueOf(enumC11156j2 == EnumC11156j.LOADED || enumC11156j2 == EnumC11156j.REFINING || enumC11156j2 == EnumC11156j.ERROR);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            final boolean zBooleanValue = ((Boolean) objMo31795A4).booleanValue();
            c25613qMo31819i.m31917Y(false);
            Object[] objArr = new Object[0];
            c25613qMo31819i.mo31810P(-686904313);
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (objMo31795A5 == c26305a2) {
                objMo31795A5 = new C5806k(2);
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC25623t0 interfaceC25623t2 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A5, c25613qMo31819i, 48);
            String str = (String) interfaceC25623t0M1089c4.getValue();
            EnumC11156j enumC11156j3 = (EnumC11156j) interfaceC25623t0M1089c3.getValue();
            c25613qMo31819i.mo31810P(-686901568);
            boolean zMo31809O5 = c25613qMo31819i.mo31809O(interfaceC25623t0M1089c3) | c25613qMo31819i.mo31809O(interfaceC25623t2) | c25613qMo31819i.mo31809O(interfaceC25623t0M1089c4);
            Object objMo31795A6 = c25613qMo31819i.mo31795A();
            if (zMo31809O5 || objMo31795A6 == c26305a2) {
                objMo31795A6 = new c(interfaceC25623t0M1089c3, interfaceC25623t0M1089c4, interfaceC25623t2, null);
                c25613qMo31819i.mo31830t(objMo31795A6);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31753f(str, enumC11156j3, (InterfaceC21237p) objMo31795A6, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-686888365);
            boolean zMo31809O6 = c25613qMo31819i.mo31809O(c6705c);
            Object objMo31795A7 = c25613qMo31819i.mo31795A();
            if (zMo31809O6 || objMo31795A7 == c26305a2) {
                if (c6705c.f22709c.invoke() == null) {
                    interfaceC25623t0 = interfaceC25623t2;
                    if (C7017y.m9470c(c6705c.f22708b.invoke().f23614a, C7017y.f23611h)) {
                        z10 = false;
                    }
                    objValueOf = Boolean.valueOf(z10);
                    c25613qMo31819i.mo31830t(objValueOf);
                } else {
                    interfaceC25623t0 = interfaceC25623t2;
                }
                z10 = true;
                objValueOf = Boolean.valueOf(z10);
                c25613qMo31819i.mo31830t(objValueOf);
            } else {
                interfaceC25623t0 = interfaceC25623t2;
                objValueOf = objMo31795A7;
            }
            final boolean zBooleanValue2 = ((Boolean) objValueOf).booleanValue();
            c25613qMo31819i.m31917Y(false);
            EnumC6409g enumC6409g = (EnumC6409g) ((C6397a) interfaceC25623t0M1089c6.getValue()).f21521a;
            EnumC11156j enumC11156j4 = (EnumC11156j) interfaceC25623t0M1089c3.getValue();
            c25613qMo31819i.mo31810P(-686882410);
            boolean zMo31809O7 = c25613qMo31819i.mo31809O(enumC6409g) | c25613qMo31819i.mo31813c(zBooleanValue) | c25613qMo31819i.mo31809O(enumC11156j4) | c25613qMo31819i.mo31813c(zBooleanValue2);
            Object objMo31795A8 = c25613qMo31819i.mo31795A();
            if (zMo31809O7 || objMo31795A8 == c26305a2) {
                objMo31795A8 = C0558f.m1091f(new InterfaceC21222a() { // from class: Ta.d0
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        EnumC11156j enumC11156j5 = (EnumC11156j) interfaceC25623t0M1089c3.getValue();
                        EnumC11156j enumC11156j6 = EnumC11156j.GENERATED_TRACKS_LOADED;
                        boolean z13 = zBooleanValue;
                        boolean z14 = zBooleanValue2;
                        return Boolean.valueOf(enumC11156j5 != enumC11156j6 ? z13 && z14 : z13 && ((C6397a) interfaceC25623t0M1089c6.getValue()).f21521a == EnumC6409g.EXIT && z14);
                    }
                });
                c25613qMo31819i.mo31830t(objMo31795A8);
            }
            InterfaceC25516D1 interfaceC25516D1 = (InterfaceC25516D1) objMo31795A8;
            c25613qMo31819i.m31917Y(false);
            AbstractC6424n0 abstractC6424n0 = (AbstractC6424n0) interfaceC25623t0M1089c.getValue();
            EnumC6405e enumC6405e = (EnumC6405e) interfaceC21222a.invoke();
            boolean zBooleanValue3 = isRationaleVisible.invoke().booleanValue();
            c25613qMo31819i.mo31810P(-686860152);
            boolean zMo31809O8 = c25613qMo31819i.mo31809O(abstractC6424n0) | c25613qMo31819i.mo31809O(enumC6405e) | c25613qMo31819i.mo31813c(zBooleanValue3);
            Object objMo31795A9 = c25613qMo31819i.mo31795A();
            if (zMo31809O8 || objMo31795A9 == c26305a2) {
                boolean z13 = C19981l.m26521c((AbstractC6424n0) interfaceC25623t0M1089c.getValue(), AbstractC6424n0.b.f21628a) ? true : true;
                objMo31795A9 = Boolean.valueOf(z13);
                c25613qMo31819i.mo31830t(objMo31795A9);
            }
            boolean zBooleanValue4 = ((Boolean) objMo31795A9).booleanValue();
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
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
            c25613qMo31819i.mo31810P(-262520632);
            if (C19981l.m26521c((AbstractC6424n0) interfaceC25623t0M1089c.getValue(), AbstractC6424n0.c.f21629a)) {
                c26305a = c26305a2;
                interfaceC25623t1 = interfaceC25623t0M1089c3;
                z11 = true;
            } else {
                C1816l0.m3037b(((Boolean) interfaceC25516D1.getValue()).booleanValue() ? EnumC6405e.TRACK : EnumC6405e.GENERATION, null, C2128m.m3509f(500, 0, C2047D.f6662d, 2), "bgCrossFade", C1853i.m3073c(-568965767, true, new d(c6427q, c6421m), c25613qMo31819i), c25613qMo31819i, 27648, 2);
                interfaceC25623t1 = interfaceC25623t0M1089c3;
                z11 = true;
                C1771S.m2999d(zBooleanValue4, null, C6415j.f21574a, C6415j.f21575b, null, C1853i.m3073c(1712825334, true, new e(interfaceC21222a, isRationaleVisible), c25613qMo31819i), c25613qMo31819i, 200064, 18);
                c25613qMo31819i = c25613qMo31819i;
                if (!C19981l.m26521c((AbstractC6424n0) interfaceC25623t0M1089c.getValue(), AbstractC6424n0.b.f21628a) || Build.VERSION.SDK_INT < 31 || c6423n == null || c6428r == null) {
                    c26305a = c26305a2;
                } else {
                    c25613qMo31819i.mo31810P(-262464865);
                    boolean zMo31809O9 = c25613qMo31819i.mo31809O(interfaceC25623t0M1089c5);
                    Object objMo31795A10 = c25613qMo31819i.mo31795A();
                    c26305a = c26305a2;
                    if (zMo31809O9 || objMo31795A10 == c26305a) {
                        objMo31795A10 = new C0658F(interfaceC25623t0M1089c5, 1);
                        c25613qMo31819i.mo31830t(objMo31795A10);
                    }
                    z12 = false;
                    c25613qMo31819i.m31917Y(false);
                    c6428r = c6428r;
                    m8665c((InterfaceC21222a) objMo31795A10, c6423n, c6428r, c25613qMo31819i, ((i11 >> 9) & 112) | ((i11 >> 3) & 896));
                }
                c25613qMo31819i.m31917Y(z12);
                boolean zBooleanValue5 = ((Boolean) interfaceC25623t0M1089c2.getValue()).booleanValue();
                c25613qMo31819i.mo31810P(-262450421);
                zMo31809O = c25613qMo31819i.mo31809O(interfaceC25623t0);
                objMo31795A = c25613qMo31819i.mo31795A();
                if (zMo31809O || objMo31795A == c26305a) {
                    objMo31795A = new C0659G(interfaceC25623t0, 1);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A;
                c25613qMo31819i.m31917Y(z12);
                c25613qMo31819i.mo31810P(-262452091);
                zMo31809O2 = c25613qMo31819i.mo31809O(interfaceC25623t1);
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (zMo31809O2 || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C0999a(interfaceC25623t1, 2);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c25613qMo31819i.m31917Y(z12);
                m8663a(f10, interfaceC21222a2, (InterfaceC21222a) objMo31795A2, zBooleanValue5, c25613qMo31819i, i11 & 14);
                c25613qMo31819i.m31917Y(z11);
            }
            z12 = false;
            c25613qMo31819i.m31917Y(z12);
            boolean zBooleanValue6 = ((Boolean) interfaceC25623t0M1089c2.getValue()).booleanValue();
            c25613qMo31819i.mo31810P(-262450421);
            zMo31809O = c25613qMo31819i.mo31809O(interfaceC25623t0);
            objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31809O) {
                objMo31795A = new C0659G(interfaceC25623t0, 1);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C0659G(interfaceC25623t0, 1);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objMo31795A;
            c25613qMo31819i.m31917Y(z12);
            c25613qMo31819i.mo31810P(-262452091);
            zMo31809O2 = c25613qMo31819i.mo31809O(interfaceC25623t1);
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O2) {
                objMo31795A2 = new C0999a(interfaceC25623t1, 2);
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                objMo31795A2 = new C0999a(interfaceC25623t1, 2);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(z12);
            m8663a(f10, interfaceC21222a3, (InterfaceC21222a) objMo31795A2, zBooleanValue6, c25613qMo31819i, i11 & 14);
            c25613qMo31819i.m31917Y(z11);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final C6428r c6428r2 = c6428r;
            c25550s0M31919a0.f87827d = new InterfaceC21237p(f10, isRationaleVisible, c6427q, c6428r2, c6423n, c6421m, i10) { // from class: Ta.e0

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ float f21547a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21222a f21548b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C6427q f21549c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C6428r f21550d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C6423n f21551e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ C6421m f21552f;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C6423n c6423n2 = this.f21551e;
                    C6421m c6421m2 = this.f21552f;
                    C6416j0.m8667e(this.f21547a, this.f21548b, this.f21549c, this.f21550d, c6423n2, c6421m2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static final void m8668f(final C6427q c6427q, final C6421m c6421m, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-107621217);
        int i11 = (c25613qMo31819i.mo31809O(c6427q) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(c6421m) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC6424n0 abstractC6424n0 = (AbstractC6424n0) C0558f.m1089c(((PlaylistEditViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(PlaylistEditViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i)).getShaderState(), c25613qMo31819i).getValue();
            if (C19981l.m26521c(abstractC6424n0, AbstractC6424n0.b.f21628a)) {
                c25613qMo31819i.mo31810P(-454882536);
                if (Build.VERSION.SDK_INT >= 31 && c6427q != null && c6421m != null) {
                    m8664b(c6427q, c6421m, c25613qMo31819i, i11 & 126);
                }
                c25613qMo31819i.m31917Y(false);
            } else if (C19981l.m26521c(abstractC6424n0, AbstractC6424n0.a.f21627a)) {
                c25613qMo31819i.mo31810P(-454554928);
                C6681F.m9044a(c25613qMo31819i, 0);
                c25613qMo31819i.m31917Y(false);
            } else {
                if (!C19981l.m26521c(abstractC6424n0, AbstractC6424n0.c.f21629a)) {
                    throw C2444A.m3845a(262419429, c25613qMo31819i, false);
                }
                c25613qMo31819i.mo31810P(-454473119);
                c25613qMo31819i.m31917Y(false);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(c6421m, i10) { // from class: Ta.h0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C6421m f21570b;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C6416j0.m8668f(this.f21569a, this.f21570b, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
