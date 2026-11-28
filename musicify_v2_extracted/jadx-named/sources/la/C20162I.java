package la;

import ai.C8541r;
import ai.C8544u;
import android.content.res.Configuration;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10055G;
import bi.C10075n;
import bi.C10083v;
import bi.C10085x;
import bi.C10086y;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.common.fragment.C11906x;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Display;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.model.FcKind;
import com.apple.android.music.model.ForYouModuleType;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13647c;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import com.apple.android.music.profiles2.ArtistViewModel;
import com.apple.android.music.profiles2.C14151a;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p000A.C0001b;
import p032Ba.C0308c0;
import p032Ba.C0322j0;
import p034Bc.C0348a;
import p048C4.C0558f;
import p089E1.C0953M;
import p112F3.C1255m;
import p114F5.C1288j;
import p118F9.C1357c;
import p129G.C1477b;
import p135G5.C1555k;
import p149Gj.C1708A;
import p149Gj.C1715f;
import p151H0.C1852h;
import p151H0.C1853i;
import p169Hj.C2038d;
import p170I.C2098c;
import p170I.C2104e;
import p177I6.C2282P;
import p195J3.C2533x;
import p212K.C2964L0;
import p228Kf.C3300f;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.InterfaceC4289c;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p368Rb.C5046A;
import p368Rb.C5054I;
import p368Rb.C5055a;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p378S0.C5662l;
import p389Sb.C5944R3;
import p389Sb.C6157v;
import p418U.C6509L;
import p418U.C6512O;
import p418U.C6517c;
import p418U.InterfaceC6502E;
import p418U.InterfaceC6518d;
import p438V0.C6966L;
import p438V0.C7009q;
import p438V0.C7013u;
import p438V0.C7017y;
import p438V0.InterfaceC6967M;
import p466W8.EnumC7426c;
import p469Wb.C7448k;
import p478X0.InterfaceC7568e;
import p568bc.C9927l;
import p581cb.C10181H;
import p663h1.C18866f;
import p712ja.C19408W;
import p731k8.C19825o0;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21471o0;
import p824q3.C21844b;
import p824q3.C21845c;
import p865s3.AbstractC23015a;
import p876t3.C23264a;
import p876t3.C23265b;
import p902ui.C23539j;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25546Q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: la.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20162I {

    /* JADX INFO: renamed from: a */
    public static final float f65191a = 24;

    /* JADX INFO: renamed from: b */
    public static final float f65192b = 20;

    /* JADX INFO: renamed from: c */
    public static final float f65193c = 12;

    /* JADX INFO: renamed from: d */
    public static final Set<String> f65194d = C10075n.m14383q0(new String[]{"MORE_TO_HEAR", "ALL_UPCOMING_CONCERTS", BaseProfileEpoxyController.NEARBY_UPCOMING_CONCERTS});

    /* JADX INFO: renamed from: e */
    public static final ConcurrentHashMap<Integer, C7013u> f65195e = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: la.I$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistContentKt$ArtistScrollableContent$1$1", m24904f = "ArtistContent.kt", m24905l = {FcKind.MULTIPLY_RADIO_LIVE_SHOW}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f65196a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25516D1<Float> f65197b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ FloatingElementsViewModel f65198c;

        /* JADX INFO: renamed from: la.I$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26243a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ FloatingElementsViewModel f65199a;

            public C26243a(FloatingElementsViewModel floatingElementsViewModel) {
                this.f65199a = floatingElementsViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                int iIntValue = ((Number) obj).intValue();
                FloatingElementsViewModel floatingElementsViewModel = this.f65199a;
                floatingElementsViewModel.setContainerTopGradientOverlayColor(iIntValue);
                floatingElementsViewModel.setContainerBottomGradientOverlayColor(iIntValue);
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: la.I$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC4864g<Integer> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C4877m0 f65200a;

            /* JADX INFO: renamed from: la.I$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C26244a<T> implements InterfaceC4866h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC4866h f65201a;

                /* JADX INFO: renamed from: la.I$a$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistContentKt$ArtistScrollableContent$1$1$invokeSuspend$$inlined$map$1$2", m24904f = "ArtistContent.kt", m24905l = {50}, m24906m = "emit")
                public static final class C26245a extends AbstractC18775c {

                    /* JADX INFO: renamed from: a */
                    public /* synthetic */ Object f65202a;

                    /* JADX INFO: renamed from: b */
                    public int f65203b;

                    public C26245a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // gi.AbstractC18773a
                    public final Object invokeSuspend(Object obj) {
                        this.f65202a = obj;
                        this.f65203b |= Integer.MIN_VALUE;
                        return C26244a.this.emit(null, this);
                    }
                }

                public C26244a(InterfaceC4866h interfaceC4866h) {
                    this.f65201a = interfaceC4866h;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p355Qj.InterfaceC4866h
                public final Object emit(Object obj, Continuation continuation) {
                    C26245a c26245a;
                    if (continuation instanceof C26245a) {
                        c26245a = (C26245a) continuation;
                        int i10 = c26245a.f65203b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c26245a.f65203b = i10 - Integer.MIN_VALUE;
                        } else {
                            c26245a = new C26245a(continuation);
                        }
                    } else {
                        c26245a = new C26245a(continuation);
                    }
                    Object obj2 = c26245a.f65202a;
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i11 = c26245a.f65203b;
                    if (i11 == 0) {
                        C8541r.m11034b(obj2);
                        float fFloatValue = ((Number) obj).floatValue();
                        Integer num = new Integer(fFloatValue > 0.0f ? C1255m.m2187L(C7017y.m9469b(C7017y.f23605b, fFloatValue)) : 0);
                        c26245a.f65203b = 1;
                        if (this.f65201a.emit(num, c26245a) == enumC18475a) {
                            return enumC18475a;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj2);
                    }
                    return Unit.f64582a;
                }
            }

            public b(C4877m0 c4877m0) {
                this.f65200a = c4877m0;
            }

            @Override // p355Qj.InterfaceC4864g
            public final Object collect(InterfaceC4866h<? super Integer> interfaceC4866h, Continuation continuation) throws Throwable {
                Object objCollect = this.f65200a.collect(new C26244a(interfaceC4866h), continuation);
                return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC25516D1<Float> interfaceC25516D1, FloatingElementsViewModel floatingElementsViewModel, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f65197b = interfaceC25516D1;
            this.f65198c = floatingElementsViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f65197b, this.f65198c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f65196a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4864g interfaceC4864gM16685o = C12947Q0.m16685o(new b(C0558f.m1097l(new C2964L0(this.f65197b, 6))));
                C26243a c26243a = new C26243a(this.f65198c);
                this.f65196a = 1;
                if (interfaceC4864gM16685o.collect(c26243a, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: la.I$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f65205a;

        public b(boolean z10) {
            this.f65205a = z10;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C0953M.m1662c(C5589f1.m8195f(InterfaceC4280i.a.f14547a, this.f65205a ? C20162I.f65192b : C20162I.f65193c), interfaceC25604n2);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: la.I$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC25546Q {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ FloatingElementsViewModel f65206a;

        public c(FloatingElementsViewModel floatingElementsViewModel) {
            this.f65206a = floatingElementsViewModel;
        }

        @Override // p984z0.InterfaceC25546Q
        public final void dispose() {
            FloatingElementsViewModel floatingElementsViewModel = this.f65206a;
            floatingElementsViewModel.setContainerTopGradientOverlayColor(0);
            floatingElementsViewModel.setContainerBottomGradientOverlayColor(0);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m26682a(final ArtistViewModel vm, final C10746b detailPresenter, final C20287t1 lockupFactory, final C20227d callbacks, InterfaceC4280i.a aVar, InterfaceC25604n interfaceC25604n, final int i10) {
        C19981l.m26525g(vm, "vm");
        C19981l.m26525g(detailPresenter, "detailPresenter");
        C19981l.m26525g(lockupFactory, "lockupFactory");
        C19981l.m26525g(callbacks, "callbacks");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1132045652);
        if (((i10 | (c25613qMo31819i.mo31797C(vm) ? 4 : 2) | (c25613qMo31819i.mo31797C(detailPresenter) ? 32 : 16) | (c25613qMo31819i.mo31809O(lockupFactory) ? 256 : 128) | 24576) & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            aVar = InterfaceC4280i.a.f14547a;
            C25520F.m31681a(C5068n.f17229h.mo31680b(lockupFactory), C1853i.m3073c(-744993300, true, new C14151a(vm, callbacks, detailPresenter), c25613qMo31819i), c25613qMo31819i, 56);
        }
        final InterfaceC4280i.a aVar2 = aVar;
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(detailPresenter, lockupFactory, callbacks, aVar2, i10) { // from class: la.e

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C10746b f65555b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C20287t1 f65556c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C20227d f65557d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC4280i.a f65558e;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(3073);
                    C20227d c20227d = this.f65557d;
                    InterfaceC4280i.a aVar3 = this.f65558e;
                    C20162I.m26682a(this.f65554a, this.f65555b, this.f65556c, c20227d, aVar3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m26683b(final MediaEntity mediaEntity, final C20266m2 c20266m2, final String str, final InterfaceC25516D1 interfaceC25516D1, final C2098c c2098c, final boolean z10, final boolean z11, final boolean z12, final boolean z13, final C20704w c20704w, final InterfaceC25516D1 interfaceC25516D2, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        final C20266m2 c20266m3;
        final String str2;
        final InterfaceC25516D1 interfaceC25516D3;
        final C2098c c2098c2;
        boolean z14;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-432625818);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(mediaEntity) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            c20266m3 = c20266m2;
            i11 |= c25613qMo31819i.mo31809O(c20266m3) ? 32 : 16;
        } else {
            c20266m3 = c20266m2;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            str2 = str;
            i11 |= c25613qMo31819i.mo31809O(str2) ? 256 : 128;
        } else {
            str2 = str;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC25516D1) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= (i10 & 32768) == 0 ? c25613qMo31819i.mo31809O(c2098c) : c25613qMo31819i.mo31797C(c2098c) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z11) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z12) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z13) ? 67108864 : 33554432;
        }
        if ((805306368 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c20704w) ? 536870912 : 268435456;
        }
        if ((306783379 & i11) == 306783378 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC25516D3 = interfaceC25516D1;
            c2098c2 = c2098c;
        } else {
            if (z12) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: la.g
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            C20266m2 c20266m4 = c20266m3;
                            InterfaceC25516D1 interfaceC25516D4 = interfaceC25516D1;
                            C2098c c2098c3 = c2098c;
                            C20704w c20704w2 = c20704w;
                            InterfaceC25516D1 interfaceC25516D5 = interfaceC25516D2;
                            C20162I.m26683b(mediaEntity, c20266m4, str2, interfaceC25516D4, c2098c3, z10, z11, z12, z13, c20704w2, interfaceC25516D5, (InterfaceC25604n) obj, iM16738m);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            interfaceC25516D3 = interfaceC25516D1;
            c2098c2 = c2098c;
            final long jM7350a = C5055a.m7350a(0L, c25613qMo31819i, 1);
            final float density = ((InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h)).getDensity();
            final boolean zM7349e = C5054I.m7349e(c25613qMo31819i);
            c25613qMo31819i.mo31810P(929330447);
            int i12 = i11 & 7168;
            boolean zMo31814d = c25613qMo31819i.mo31814d(density) | (i12 == 2048);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31814d || objMo31795A == c26305a) {
                objMo31795A = C0558f.m1091f(new InterfaceC21222a() { // from class: la.h
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        float fFloatValue = ((Number) interfaceC25516D3.getValue()).floatValue();
                        float fM6150b = 1.0f;
                        if (fFloatValue != Float.MAX_VALUE) {
                            fM6150b = fFloatValue <= 0.0f ? 0.0f : 1.0f - C4060K.m6150b(fFloatValue / density, 180.0f);
                        }
                        return Float.valueOf(fM6150b);
                    }
                });
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            final InterfaceC25516D1 interfaceC25516D4 = (InterfaceC25516D1) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(929351746);
            boolean zMo31814d2 = c25613qMo31819i.mo31814d(density) | (i12 == 2048);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31814d2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21222a() { // from class: la.i
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        float fFloatValue = ((Number) interfaceC25516D3.getValue()).floatValue();
                        return Boolean.valueOf((((Boolean) interfaceC25516D2.getValue()).booleanValue() || fFloatValue == Float.MAX_VALUE || C4060K.m6150b(fFloatValue / density, 180.0f) <= 0.0f) ? false : true);
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            int i13 = i11;
            InterfaceC4280i interfaceC4280iM2925k = C1715f.m2925k(C5589f1.m8194e(aVar, 1.0f), c20704w, 0.0f, 6);
            C4276e c4276e = InterfaceC4274c.a.f14520a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM2925k, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
            c25613qMo31819i.mo31810P(966824372);
            boolean zMo31814d3 = ((i13 & 57344) == 16384 || ((i13 & 32768) != 0 && c25613qMo31819i.mo31797C(c2098c2))) | (i12 == 2048) | c25613qMo31819i.mo31814d(density) | c25613qMo31819i.mo31813c(zM7349e);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31814d3 || objMo31795A3 == c26305a) {
                objMo31795A3 = new InterfaceC21233l() { // from class: la.j
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        C7013u c7013u;
                        InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                        C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                        float fFloatValue = ((Number) c2098c2.m3481d()).floatValue();
                        float fFloatValue2 = ((Number) interfaceC25516D3.getValue()).floatValue();
                        boolean z15 = fFloatValue2 == Float.MAX_VALUE;
                        float f10 = z15 ? Float.MAX_VALUE : fFloatValue2 / density;
                        float fM29859g = 0.0f;
                        graphicsLayer.mo9357y0(C7009q.m9456a(0.5f, 0.0f));
                        float fM6150b = C4060K.m6150b(f10, 180.0f);
                        graphicsLayer.mo9354r(fM6150b);
                        graphicsLayer.mo9340F((z15 || fFloatValue2 <= 0.0f) ? 0.0f : (-fFloatValue2) * 0.4f);
                        if (fFloatValue <= 0.0f && !z15) {
                            float fM3637a = 1.0f;
                            if (f10 >= 180.0f) {
                                fM3637a = C2282P.m3637a(f10, 180.0f, 2.5E-4f, 1.0f);
                                if (fM3637a > 1.05f) {
                                    fM3637a = 1.05f;
                                }
                            }
                            graphicsLayer.mo9355r0(fM3637a);
                            graphicsLayer.mo9351f1(fM3637a);
                        }
                        if (zM7349e) {
                            if (fM6150b > 0.0f && f10 >= 180.0f) {
                                fM29859g = C23539j.m29859g((f10 - 180.0f) * 100.0f * 0.0016666667f, 0.0f, 100.0f);
                            }
                            int iMo6312A1 = (int) graphicsLayer.mo6312A1(fM29859g);
                            if (iMo6312A1 > 0) {
                                C7013u c7013uComputeIfAbsent = C20162I.f65195e.computeIfAbsent(Integer.valueOf(iMo6312A1), new C19408W(new C0348a(8), 1));
                                C19981l.m26524f(c7013uComputeIfAbsent, "computeIfAbsent(...)");
                                c7013u = c7013uComputeIfAbsent;
                            } else {
                                c7013u = null;
                            }
                            graphicsLayer.mo9342L(c7013u);
                        }
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM8194e, (InterfaceC21233l) objMo31795A3);
            InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(c4276e, false);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM9336a, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            float fFloatValue = ((Number) c2098c2.m3481d()).floatValue() / density;
            C25520F.m31681a(C5068n.f17235n.mo31680b(interfaceC21222a), C1853i.m3073c(2133630130, true, new C20159H(z11, mediaEntity, c20266m2, str, ((fFloatValue < 0.0f ? 0.0f : fFloatValue) * 0.002f) + 1.0f, z10), c25613qMo31819i), c25613qMo31819i, 56);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.mo31810P(966999377);
            if (z13) {
                z14 = false;
            } else {
                float f10 = 3.0f;
                if (!z11 && !z10) {
                    f10 = 2.0f;
                }
                InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(C5589f1.m8194e(aVar, 1.0f), (f10 + 1.0f) * ((Configuration) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).screenWidthDp * (z10 ? 0.5f : 1.0f));
                c25613qMo31819i.mo31810P(967037545);
                boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC25516D4) | c25613qMo31819i.mo31816f(jM7350a);
                Object objMo31795A4 = c25613qMo31819i.mo31795A();
                if (zMo31809O || objMo31795A4 == c26305a) {
                    objMo31795A4 = new InterfaceC21233l() { // from class: la.k
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            InterfaceC7568e drawBehind = (InterfaceC7568e) obj;
                            C19981l.m26525g(drawBehind, "$this$drawBehind");
                            float fFloatValue2 = ((Number) interfaceC25516D4.getValue()).floatValue();
                            if (fFloatValue2 > 0.0f) {
                                InterfaceC7568e.m10047u1(drawBehind, jM7350a, 0L, 0L, fFloatValue2, 0, C13449BR.drawableResId);
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A4);
                }
                z14 = false;
                c25613qMo31819i.m31917Y(false);
                C5605l.m8222a(C5662l.m8256a(interfaceC4280iM8195f, (InterfaceC21233l) objMo31795A4), c25613qMo31819i, 0);
            }
            c25613qMo31819i.m31917Y(z14);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            final InterfaceC25516D1 interfaceC25516D5 = interfaceC25516D3;
            final C2098c c2098c3 = c2098c2;
            c25550s0M31919a1.f87827d = new InterfaceC21237p() { // from class: la.l
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C20266m2 c20266m4 = c20266m2;
                    InterfaceC25516D1 interfaceC25516D6 = interfaceC25516D5;
                    C2098c c2098c4 = c2098c3;
                    C20704w c20704w2 = c20704w;
                    InterfaceC25516D1 interfaceC25516D7 = interfaceC25516D2;
                    C20162I.m26683b(mediaEntity, c20266m4, str, interfaceC25516D6, c2098c4, z10, z11, z12, z13, c20704w2, interfaceC25516D7, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m26684c(final ArtistViewModel artistViewModel, final C10746b c10746b, final MediaEntity mediaEntity, final C20266m2 c20266m2, final boolean z10, final String str, final String str2, final String str3, final C20704w c20704w, final C20227d c20227d, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        int i12;
        C6509L c6509l;
        Map mapM14318o;
        boolean z11;
        C5559T0 c5559t0M8445e;
        C25613q c25613q;
        Relationship relationship;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1920872557);
        int i13 = i10 | (c25613qMo31819i.mo31797C(artistViewModel) ? 4 : 2) | (c25613qMo31819i.mo31797C(c10746b) ? 32 : 16) | (c25613qMo31819i.mo31797C(mediaEntity) ? 256 : 128) | (c25613qMo31819i.mo31809O(c20266m2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31813c(z10) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31809O(str) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31809O(str2) ? 1048576 : 524288) | (c25613qMo31819i.mo31809O(str3) ? 8388608 : 4194304) | (c25613qMo31819i.mo31809O(c20704w) ? 67108864 : 33554432) | (c25613qMo31819i.mo31809O(c20227d) ? 536870912 : 268435456);
        if ((i13 & 306783379) == 306783378 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            final boolean zM7345a = C5054I.m7345a(c25613qMo31819i);
            boolean z12 = zM7345a && (((Configuration) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).orientation == 2);
            String str4 = c20266m2.f65714a;
            boolean z13 = str4 == null || C1708A.m2860Q(str4);
            boolean z14 = zM7345a && (!z10 || str4 == null || C1708A.m2860Q(str4));
            boolean z15 = !zM7345a && (str4 == null || C1708A.m2860Q(str4)) && (str2 == null || C1708A.m2860Q(str2));
            C6509L c6509lM8762a = C6512O.m8762a(0, c25613qMo31819i, 3);
            InterfaceC25516D1 interfaceC25516D1M6156h = C4060K.m6156h(c6509lM8762a, c25613qMo31819i);
            c25613qMo31819i.mo31810P(353151223);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C2104e.m3484a(0.0f);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C2098c c2098c = (C2098c) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            C20299x1 c20299x1M6157i = C4060K.m6157i(c6509lM8762a, c2098c, c25613qMo31819i);
            final boolean z16 = z12;
            boolean z17 = false;
            InterfaceC25516D1 interfaceC25516D1M6158j = C4060K.m6158j(interfaceC25516D1M6156h, C5055a.m7350a(0L, c25613qMo31819i, 1), c25613qMo31819i, 0, 4);
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            FloatingElementsViewModel floatingElementsViewModel = (FloatingElementsViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(FloatingElementsViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            c25613qMo31819i.mo31810P(353193275);
            boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC25516D1M6158j) | c25613qMo31819i.mo31797C(floatingElementsViewModel);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A2 == c26305a) {
                objMo31795A2 = new a(interfaceC25516D1M6158j, floatingElementsViewModel, null);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31753f(floatingElementsViewModel, interfaceC25516D1M6158j, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            c25613qMo31819i.mo31810P(353225646);
            boolean zMo31797C = c25613qMo31819i.mo31797C(floatingElementsViewModel);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A3 == c26305a) {
                objMo31795A3 = new C0308c0(floatingElementsViewModel, 10);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31750c(floatingElementsViewModel, (InterfaceC21233l) objMo31795A3, c25613qMo31819i);
            C25519E1 c25519e1 = C5068n.f17224c;
            final float f10 = ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b;
            c25613qMo31819i.mo31810P(353239729);
            if (zM7345a) {
                i11 = 6;
                i12 = (int) ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36369a.invoke(EnumC7426c.f25134a, c25613qMo31819i, 6).f25133c;
                z17 = false;
            } else {
                i11 = 6;
                i12 = 1;
            }
            c25613qMo31819i.m31917Y(z17);
            final int i14 = ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36365D.f36424b;
            c25613qMo31819i.mo31810P(353254769);
            int i15 = zM7345a ? (int) ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36369a.invoke(EnumC7426c.f25140d, c25613qMo31819i, Integer.valueOf(i11)).f25133c : 1;
            c25613qMo31819i.m31917Y(false);
            Integer numValueOf = (!zM7345a || z16) ? null : Integer.valueOf(i11);
            final float f11 = ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36376h;
            Map<String, Relationship> views = mediaEntity.getViews();
            MediaEntity[] entities = (views == null || (relationship = views.get(Relationship.CANVAS_RELATIONSHIP_KEY)) == null) ? null : relationship.getEntities();
            c25613qMo31819i.mo31810P(353308011);
            int i16 = i13 & 29360128;
            MediaEntity[] mediaEntityArr = entities;
            int i17 = i13 & 1879048192;
            boolean z18 = (i16 == 8388608) | (i17 == 536870912);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (z18 || objMo31795A4 == c26305a) {
                objMo31795A4 = str3 == null ? null : c20227d.f65535j;
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            final InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A4;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(353311940);
            if (z13) {
                c6509l = c6509lM8762a;
            } else {
                c6509l = c6509lM8762a;
                C0322j0.f1125a.m550g(c6509l, c25613qMo31819i, C13449BR.textColorOverride);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C6509L c6509l2 = c6509l;
            InterfaceC4280i interfaceC4280iM25102a = C18866f.m25102a(C3300f.m5180g(C5589f1.m8194e(aVar, 1.0f)), c20299x1M6157i, null);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            final int i18 = i15;
            final Integer num = numValueOf;
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM25102a, c25613qMo31819i);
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
            C5620q c5620q = C5620q.f19077a;
            InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(((InterfaceC9131C) c25613qMo31819i.mo31835y(C21845c.f71070a)).getLifecycle().mo12771c(), c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(artistViewModel.isHostHiddenFlow(), c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M28510c2 = C21844b.m28510c(artistViewModel.isPlayerExpandedFlow(), c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1220509642);
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (objMo31795A5 == c26305a) {
                objMo31795A5 = C0558f.m1091f(new C13647c(interfaceC25623t0M28510c, interfaceC25623t0M28510c2, interfaceC25623t0M1089c));
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            c25613qMo31819i.m31917Y(false);
            final int i19 = i12;
            final boolean z19 = z15;
            final boolean z20 = z14;
            m26683b(mediaEntity, c20266m2, str2, interfaceC25516D1M6156h, c2098c, zM7345a, z16, z20, z19, c20704w, (InterfaceC25516D1) objMo31795A5, c25613qMo31819i, ((i13 >> 6) & 126) | ((i13 >> 12) & 896) | 32768 | ((i13 << 3) & 1879048192));
            InterfaceC4280i interfaceC4280iM8229b = c5620q.m8229b();
            c25613qMo31819i.mo31810P(-1220464464);
            boolean zMo31809O2 = c25613qMo31819i.mo31809O(interfaceC25516D1M6158j);
            Object objMo31795A6 = c25613qMo31819i.mo31795A();
            if (zMo31809O2 || objMo31795A6 == c26305a) {
                objMo31795A6 = new C20294w(interfaceC25516D1M6158j, 0);
                c25613qMo31819i.mo31830t(objMo31795A6);
            }
            c25613qMo31819i.m31917Y(false);
            C0953M.m1662c(C5662l.m8256a(interfaceC4280iM8229b, (InterfaceC21233l) objMo31795A6), c25613qMo31819i);
            final C3932d f27290a = ((InterfaceC3945q) c25613qMo31819i.mo31835y(C5068n.f17230i)).getF27290a();
            c25613qMo31819i.mo31810P(-1220455346);
            boolean zMo31809O3 = c25613qMo31819i.mo31809O(mediaEntityArr);
            Object objMo31795A7 = c25613qMo31819i.mo31795A();
            if (zMo31809O3 || objMo31795A7 == c26305a) {
                c10746b.getClass();
                C10746b.b bVarM15416t = C10746b.m15416t(mediaEntity);
                if (bVarM15416t == null) {
                    mapM14318o = null;
                } else {
                    mapM14318o = C10055G.m14318o(new Pair(bVarM15416t.f39748a > 0 ? "Nearby Shows" : "On Tour", Boolean.TRUE));
                }
                c25613qMo31819i.mo31830t(mapM14318o);
                objMo31795A7 = mapM14318o;
            }
            final Map map = (Map) objMo31795A7;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
            c25613qMo31819i.mo31810P(-1220448988);
            boolean zMo31797C2 = c25613qMo31819i.mo31797C(c2098c);
            Object objMo31795A8 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A8 == c26305a) {
                objMo31795A8 = new C20297x(c2098c, 0);
                c25613qMo31819i.mo31830t(objMo31795A8);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM8194e, (InterfaceC21233l) objMo31795A8);
            float f12 = f65191a;
            if (z13 || z20) {
                c25613qMo31819i.mo31810P(821050786);
                C6157v.f20766a.getClass();
                z11 = true;
                c5559t0M8445e = C6157v.m8445e(false, f12, c25613qMo31819i, C13449BR.textColorOverride, 1);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(820935032);
                C6157v.f20766a.getClass();
                c5559t0M8445e = C6157v.m8444d(f12, c25613qMo31819i, 54, 0);
                c25613qMo31819i.m31917Y(false);
                z11 = true;
            }
            C5559T0 c5559t0 = c5559t0M8445e;
            c25613qMo31819i.mo31810P(-1220435383);
            boolean zMo31797C3 = c25613qMo31819i.mo31797C(artistViewModel) | c25613qMo31819i.mo31797C(mediaEntity) | ((i13 & 458752) == 131072 ? z11 : false) | ((i13 & 7168) == 2048 ? z11 : false) | c25613qMo31819i.mo31813c(zM7345a) | c25613qMo31819i.mo31813c(z16) | c25613qMo31819i.mo31813c(z20) | c25613qMo31819i.mo31813c(z19) | (i16 == 8388608 ? z11 : false) | c25613qMo31819i.mo31797C(map) | ((i13 & 234881024) == 67108864 ? z11 : false) | c25613qMo31819i.mo31809O(interfaceC21222a) | c25613qMo31819i.mo31797C(f27290a) | (i17 == 536870912 ? z11 : false) | c25613qMo31819i.mo31814d(f10) | c25613qMo31819i.mo31815e(i19) | c25613qMo31819i.mo31815e(i14) | c25613qMo31819i.mo31815e(i18) | c25613qMo31819i.mo31809O(num) | c25613qMo31819i.mo31814d(f11);
            Object objMo31795A9 = c25613qMo31819i.mo31795A();
            if (zMo31797C3 || objMo31795A9 == c26305a) {
                InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: la.y
                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Code duplicated, block: B:229:0x04d1  */
                    /* JADX WARN: Code duplicated, block: B:244:0x04fd  */
                    /* JADX WARN: Code duplicated, block: B:247:0x0508  */
                    /* JADX WARN: Code duplicated, block: B:249:0x0510  */
                    /* JADX WARN: Code duplicated, block: B:252:0x051b  */
                    /* JADX WARN: Failed to find 'out' block for switch in B:196:0x046b. Please report as an issue. */
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        C20227d c20227d2;
                        C3932d c3932d;
                        boolean z21;
                        C20704w c20704w2;
                        boolean z22;
                        int i20;
                        String kind;
                        char c10;
                        C8544u c8544u;
                        EnumC7426c enumC7426c;
                        EnumC7426c enumC7426c2;
                        Map<String, List<String>> map2;
                        final String str5;
                        final C20227d c20227d3;
                        InterfaceC21222a interfaceC21222a2;
                        boolean z23;
                        float f13;
                        Display display;
                        boolean z24;
                        Display display2;
                        Display display3;
                        Display display4;
                        Relationship relationship2;
                        Title title;
                        C3932d c3932d2;
                        Attributes attributes;
                        Display display5;
                        Attributes attributes2;
                        Attributes attributes3;
                        Title title2;
                        final C20227d c20227d4;
                        InterfaceC21222a interfaceC21222a3;
                        String str6;
                        Attributes attributes4;
                        Display display6;
                        Map<String, Relationship> relationships;
                        Attributes attributes5;
                        Title title3;
                        Attributes attributes6;
                        Display display7;
                        Map<String, Relationship> relationships2;
                        Attributes attributes7;
                        Title title4;
                        Attributes attributes8;
                        Title title5;
                        MediaEntity[] entities2;
                        Map<String, Relationship> relationships3;
                        Map<String, Relationship> relationships4;
                        Display display8;
                        Relationship relationship3;
                        C20300y c20300y = this;
                        InterfaceC6502E LazyColumn = (InterfaceC6502E) obj;
                        C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                        C20266m2 c20266m3 = c20266m2;
                        C20704w c20704w3 = c20704w;
                        ArtistViewModel artistViewModel2 = artistViewModel;
                        MediaEntity mediaEntity2 = mediaEntity;
                        String str7 = str;
                        boolean z25 = zM7345a;
                        boolean z26 = z20;
                        String str8 = str3;
                        Map map3 = map;
                        InterfaceC21222a interfaceC21222a4 = interfaceC21222a;
                        C3932d c3932d3 = f27290a;
                        C20227d c20227d5 = c20227d;
                        if (z26) {
                            c3932d = c3932d3;
                            c20227d2 = c20227d5;
                            InterfaceC6502E.m8744f(LazyColumn, "artist-identity", new C1852h(673233980, new C20174M(c3932d, mediaEntity2, map3, artistViewModel2, c20266m3.f65714a, str7, str8, interfaceC21222a4, c20227d5), true), 2);
                            i20 = 2;
                            z21 = true;
                            c20704w2 = c20704w3;
                            z22 = z25;
                        } else {
                            c20227d2 = c20227d5;
                            c3932d = c3932d3;
                            if (z19) {
                                z22 = z25;
                                C20177N c20177n = new C20177N(c3932d, mediaEntity2, map3, artistViewModel2, str7, c20227d2, str8, interfaceC21222a4, c20704w3);
                                c20704w2 = c20704w3;
                                InterfaceC6502E.m8744f(LazyColumn, "artist-identity", new C1852h(219232741, c20177n, true), 2);
                                i20 = 2;
                                z21 = true;
                            } else {
                                z21 = true;
                                C20180O c20180o = new C20180O(c3932d, mediaEntity2, map3, artistViewModel2, str7, c20227d2, str8, interfaceC21222a4, z25, z16, c20704w3);
                                c20704w2 = c20704w3;
                                z22 = z25;
                                C1852h c1852h = new C1852h(-1745705993, c20180o, true);
                                i20 = 2;
                                InterfaceC6502E.m8744f(LazyColumn, "artist-identity", c1852h, 2);
                            }
                        }
                        InterfaceC6502E.m8744f(LazyColumn, "artist-identity-spacer", new C1852h(534459928, new C20162I.b(z22), z21), i20);
                        int i21 = i19;
                        Integer numValueOf2 = z22 ? Integer.valueOf(i21 * 3) : null;
                        Map<String, Relationship> views2 = mediaEntity2.getViews();
                        MediaEntity[] entities3 = (views2 == null || (relationship3 = views2.get(Relationship.CANVAS_RELATIONSHIP_KEY)) == null) ? null : relationship3.getEntities();
                        if (entities3 != null) {
                            int length = entities3.length;
                            int i22 = 0;
                            int i23 = 0;
                            while (i22 < length) {
                                MediaEntity mediaEntity3 = entities3[i22];
                                int i24 = i23 + 1;
                                Attributes attributes9 = mediaEntity3.getAttributes();
                                if (attributes9 == null || (kind = attributes9.getKind()) == null) {
                                    kind = "";
                                }
                                String id2 = mediaEntity3.getId();
                                if (id2 == null) {
                                    id2 = kind.length() == 0 ? C1357c.m2282a(i23, "idx-") : kind;
                                }
                                String strM2282a = C1708A.m2860Q(kind) ? C1357c.m2282a(i23, "idx-") : kind + "#" + i23;
                                Attributes attributes10 = mediaEntity3.getAttributes();
                                boolean zM26521c = C19981l.m26521c((attributes10 == null || (display8 = attributes10.getDisplay()) == null) ? null : display8.getStyle(), "artist-featured-content-and-tracks");
                                Map<String, List<String>> map4 = C10086y.f36820a;
                                InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
                                float f14 = f10;
                                float f15 = f11;
                                int i25 = i22;
                                if (zM26521c) {
                                    MediaEntity mediaEntityM26738t = C20236f0.m26738t(mediaEntity3);
                                    MediaEntity mediaEntityM26739u = C20236f0.m26739u(mediaEntity3);
                                    Relationship relationship4 = (mediaEntityM26738t == null || (relationships4 = mediaEntityM26738t.getRelationships()) == null) ? null : relationships4.get("contents");
                                    Relationship relationship5 = (mediaEntityM26739u == null || (relationships3 = mediaEntityM26739u.getRelationships()) == null) ? null : relationships3.get("contents");
                                    int i26 = C20162I.m26690i(relationship4) ? 1 : -1;
                                    int i27 = C20162I.m26690i(relationship5) ? 1 : -1;
                                    boolean zM3384c = C2038d.m3384c((relationship4 == null || (entities2 = relationship4.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities2));
                                    if (z22) {
                                        String stringForDisplay = (mediaEntityM26738t == null || (attributes8 = mediaEntityM26738t.getAttributes()) == null || (title5 = attributes8.getTitle()) == null) ? null : title5.getStringForDisplay();
                                        String stringForDisplay2 = (mediaEntityM26739u == null || (attributes7 = mediaEntityM26739u.getAttributes()) == null || (title4 = attributes7.getTitle()) == null) ? null : title4.getStringForDisplay();
                                        Relationship relationship6 = (mediaEntityM26739u == null || (relationships2 = mediaEntityM26739u.getRelationships()) == null) ? null : relationships2.get(Relationship.SEE_ALL_RELATIONSHIP_KEY);
                                        String strM26711B = C20236f0.m26711B(mediaEntityM26739u);
                                        Map<String, List<String>> variants = (mediaEntityM26739u == null || (attributes6 = mediaEntityM26739u.getAttributes()) == null || (display7 = attributes6.getDisplay()) == null) ? null : display7.getVariants();
                                        Relationship relationship7 = relationship5;
                                        C3932d c3932d4 = c3932d;
                                        c3932d = c3932d4;
                                        InterfaceC6502E.m8744f(LazyColumn, "featured-content-tablet", new C1852h(101564576, new C20171L(zM3384c, c3932d4, i26, stringForDisplay, relationship7, i27, stringForDisplay2, mediaEntityM26738t, mediaEntityM26739u, relationship4, relationship6, strM26711B, variants == null ? map4 : variants, c20227d2), true), 2);
                                        c20704w2 = c20704w2;
                                        str6 = "shelf-spacer-";
                                    } else {
                                        if (zM3384c) {
                                            String stringForDisplay3 = (mediaEntityM26738t == null || (attributes3 = mediaEntityM26738t.getAttributes()) == null || (title2 = attributes3.getTitle()) == null) ? null : title2.getStringForDisplay();
                                            String kind2 = (mediaEntityM26738t == null || (attributes2 = mediaEntityM26738t.getAttributes()) == null) ? null : attributes2.getKind();
                                            Map<String, List<String>> variants2 = (mediaEntityM26738t == null || (attributes = mediaEntityM26738t.getAttributes()) == null || (display5 = attributes.getDisplay()) == null) ? null : display5.getVariants();
                                            if (variants2 == null) {
                                                variants2 = map4;
                                            }
                                            C5046A c5046a = new C5046A(kind2, variants2);
                                            C3932d c3932d5 = c3932d;
                                            C20227d c20227d6 = c20227d2;
                                            c3932d2 = c3932d5;
                                            c20227d2 = c20227d6;
                                            InterfaceC6502E.m8744f(LazyColumn, "spotlight-shelf", new C1852h(194500482, new C20194T(c3932d5, i26, stringForDisplay3, relationship4, c5046a, c20704w2, c20227d6), true), 2);
                                        } else {
                                            c3932d2 = c3932d;
                                        }
                                        final List<MediaEntity> listM26692k = C20162I.m26692k(relationship5);
                                        if (listM26692k.isEmpty()) {
                                            c3932d = c3932d2;
                                            id2 = id2;
                                            str6 = "shelf-spacer-";
                                        } else {
                                            final String stringForDisplay4 = (mediaEntityM26739u == null || (attributes5 = mediaEntityM26739u.getAttributes()) == null || (title3 = attributes5.getTitle()) == null) ? null : title3.getStringForDisplay();
                                            final Relationship relationship8 = (mediaEntityM26739u == null || (relationships = mediaEntityM26739u.getRelationships()) == null) ? null : relationships.get(Relationship.SEE_ALL_RELATIONSHIP_KEY);
                                            String strM26695n = C20162I.m26695n(i27);
                                            final String strM26711B2 = C20236f0.m26711B(mediaEntityM26739u);
                                            Map<String, List<String>> variants3 = (mediaEntityM26739u == null || (attributes4 = mediaEntityM26739u.getAttributes()) == null || (display6 = attributes4.getDisplay()) == null) ? null : display6.getVariants();
                                            final Map<String, List<String>> map5 = variants3 == null ? map4 : variants3;
                                            final Relationship relationship9 = relationship5;
                                            if (C20162I.m26693l(relationship9, strM26711B2, 5, listM26692k.size())) {
                                                final C20227d c20227d7 = c20227d2;
                                                InterfaceC21222a interfaceC21222a5 = new InterfaceC21222a() { // from class: la.p
                                                    @Override // p803oi.InterfaceC21222a
                                                    public final Object invoke() {
                                                        c20227d7.f65532g.m26709a("TOP_SONGS", relationship9, relationship8, stringForDisplay4, strM26711B2, map5);
                                                        return Unit.f64582a;
                                                    }
                                                };
                                                c20227d4 = c20227d7;
                                                interfaceC21222a3 = interfaceC21222a5;
                                            } else {
                                                c20227d4 = c20227d2;
                                                interfaceC21222a3 = null;
                                            }
                                            final String str9 = stringForDisplay4;
                                            final int i28 = i27;
                                            c3932d = c3932d2;
                                            InterfaceC6502E.m8744f(LazyColumn, "top-songs-impression", new C1852h(-719432172, new C20212Z(i28, c3932d2, strM26695n, str9), true), 2);
                                            c20227d2 = c20227d4;
                                            str6 = "shelf-spacer-";
                                            C5944R3.m8358a(LazyColumn, C5550O0.m8150h(aVar3, f14, 0.0f, 2), C5550O0.m8152j(aVar3, 0.0f, 0.0f, f14 / 2, 0.0f, 11), str9, C10083v.m14420G0(listM26692k, 5), strM26695n, null, 0, 0.0f, interfaceC21222a3, new InterfaceC21238q() { // from class: la.q
                                                @Override // p803oi.InterfaceC21238q
                                                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                                    Integer num2 = (Integer) obj2;
                                                    num2.getClass();
                                                    C19981l.m26525g((List) obj3, "<unused var>");
                                                    C19981l.m26525g((ClickEvent.ClickTargetType) obj4, "<unused var>");
                                                    C20220b0 c20220b0 = c20227d4.f65533h;
                                                    Integer numValueOf3 = Integer.valueOf(i28);
                                                    c20220b0.mo3070k("TOP_SONGS", str9, listM26692k, numValueOf3, num2);
                                                    return Unit.f64582a;
                                                }
                                            }, new C20279r(c20227d4, i28, relationship9), C13449BR.useBigFont);
                                            id2 = id2;
                                        }
                                    }
                                    c10 = 2;
                                    InterfaceC6502E.m8744f(LazyColumn, C0001b.m5e(str6, id2), new C1852h(1328277220, new C20183P(f15), true), 2);
                                } else {
                                    c20704w2 = c20704w2;
                                    length = length;
                                    z22 = z22;
                                    i21 = i21;
                                    c10 = 2;
                                    entities3 = entities3;
                                    Map<String, Relationship> relationships5 = mediaEntity3.getRelationships();
                                    if (relationships5 == null || (relationship2 = relationships5.get("contents")) == null) {
                                        c8544u = null;
                                    } else {
                                        Map<String, Relationship> relationships6 = mediaEntity3.getRelationships();
                                        Relationship relationship10 = relationships6 != null ? relationships6.get(Relationship.SEE_ALL_RELATIONSHIP_KEY) : null;
                                        Attributes attributes11 = mediaEntity3.getAttributes();
                                        c8544u = new C8544u(relationship2, relationship10, (attributes11 == null || (title = attributes11.getTitle()) == null) ? null : title.getStringForDisplay());
                                    }
                                    if (c8544u != null) {
                                        final Relationship relationship11 = (Relationship) c8544u.f29533a;
                                        final Relationship relationship12 = (Relationship) c8544u.f29534b;
                                        String str10 = (String) c8544u.f29535c;
                                        if (C20162I.m26690i(relationship11)) {
                                            Attributes attributes12 = mediaEntity3.getAttributes();
                                            String layoutDirection = (attributes12 == null || (display4 = attributes12.getDisplay()) == null) ? null : display4.getLayoutDirection();
                                            Attributes attributes13 = mediaEntity3.getAttributes();
                                            String style = (attributes13 == null || (display3 = attributes13.getDisplay()) == null) ? null : display3.getStyle();
                                            switch (kind.hashCode()) {
                                                case -1814238446:
                                                    if (!kind.equals("ALL_UPCOMING_CONCERTS")) {
                                                        if ((!C19981l.m26521c(layoutDirection, "horizontal") && C19981l.m26521c(style, "square-lockup")) || kind.length() == 0) {
                                                            enumC7426c = EnumC7426c.f25137b;
                                                            enumC7426c2 = enumC7426c;
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                case -1544186158:
                                                    if (!kind.equals("MUSIC_VIDEOS")) {
                                                        enumC7426c2 = !C19981l.m26521c(layoutDirection, "horizontal") ? null : null;
                                                    } else {
                                                        enumC7426c = EnumC7426c.f25134a;
                                                    }
                                                    enumC7426c2 = enumC7426c;
                                                    break;
                                                case -1289323630:
                                                    if (kind.equals("RADIO_SHOWS")) {
                                                        enumC7426c = EnumC7426c.f25134a;
                                                    } else if (!C19981l.m26521c(layoutDirection, "horizontal")) {
                                                    }
                                                    enumC7426c2 = enumC7426c;
                                                    break;
                                                case -1252115376:
                                                    if (!kind.equals(BaseProfileEpoxyController.NEARBY_UPCOMING_CONCERTS)) {
                                                        if (!C19981l.m26521c(layoutDirection, "horizontal")) {
                                                        }
                                                        enumC7426c2 = enumC7426c;
                                                    }
                                                    break;
                                                case -1113742472:
                                                    if (kind.equals("SIMILAR_ARTISTS")) {
                                                        enumC7426c = EnumC7426c.f25139c;
                                                    } else if (!C19981l.m26521c(layoutDirection, "horizontal")) {
                                                    }
                                                    enumC7426c2 = enumC7426c;
                                                    break;
                                                case -1070729577:
                                                    if (kind.equals("LIVE_ALBUMS")) {
                                                        enumC7426c = EnumC7426c.f25137b;
                                                    } else if (!C19981l.m26521c(layoutDirection, "horizontal")) {
                                                    }
                                                    enumC7426c2 = enumC7426c;
                                                    break;
                                                case -564325223:
                                                    if (kind.equals("MORE_TO_SEE")) {
                                                        enumC7426c = EnumC7426c.f25137b;
                                                    } else if (!C19981l.m26521c(layoutDirection, "horizontal")) {
                                                    }
                                                    enumC7426c2 = enumC7426c;
                                                    break;
                                                case 308521336:
                                                    if (kind.equals(BaseProfileEpoxyController.TOP_MUSIC_VIDEOS)) {
                                                        enumC7426c = EnumC7426c.f25134a;
                                                    } else if (!C19981l.m26521c(layoutDirection, "horizontal")) {
                                                    }
                                                    enumC7426c2 = enumC7426c;
                                                    break;
                                                case 352733998:
                                                    if (kind.equals(BaseProfileEpoxyController.COMPILATION_ALBUMS)) {
                                                        enumC7426c = EnumC7426c.f25137b;
                                                    } else if (!C19981l.m26521c(layoutDirection, "horizontal")) {
                                                    }
                                                    enumC7426c2 = enumC7426c;
                                                    break;
                                                case 832546307:
                                                    if (kind.equals(BaseProfileEpoxyController.APPEARS_ON_ALBUMS)) {
                                                        enumC7426c = EnumC7426c.f25137b;
                                                    } else if (!C19981l.m26521c(layoutDirection, "horizontal")) {
                                                    }
                                                    enumC7426c2 = enumC7426c;
                                                    break;
                                                case 1353476322:
                                                    if (kind.equals(BaseProfileEpoxyController.FULL_ALBUMS)) {
                                                        enumC7426c = EnumC7426c.f25137b;
                                                    } else if (!C19981l.m26521c(layoutDirection, "horizontal")) {
                                                    }
                                                    enumC7426c2 = enumC7426c;
                                                    break;
                                                case 1676075749:
                                                    if (!kind.equals("ESSENTIALS")) {
                                                        if (!C19981l.m26521c(layoutDirection, "horizontal")) {
                                                        }
                                                        enumC7426c2 = enumC7426c;
                                                    }
                                                    break;
                                                case 1715104201:
                                                    if (kind.equals(ForYouModuleType.ARTIST_PLAYLISTS)) {
                                                        enumC7426c = EnumC7426c.f25137b;
                                                    } else if (!C19981l.m26521c(layoutDirection, "horizontal")) {
                                                    }
                                                    enumC7426c2 = enumC7426c;
                                                    break;
                                                case 1933132772:
                                                    if (kind.equals("ALBUMS")) {
                                                        enumC7426c = EnumC7426c.f25137b;
                                                    } else if (!C19981l.m26521c(layoutDirection, "horizontal")) {
                                                    }
                                                    enumC7426c2 = enumC7426c;
                                                    break;
                                                case 2094531883:
                                                    if (kind.equals(BaseProfileEpoxyController.SINGLES)) {
                                                        enumC7426c = EnumC7426c.f25137b;
                                                    } else if (!C19981l.m26521c(layoutDirection, "horizontal")) {
                                                    }
                                                    enumC7426c2 = enumC7426c;
                                                    break;
                                                default:
                                                    if (!C19981l.m26521c(layoutDirection, "horizontal")) {
                                                    }
                                                    enumC7426c2 = enumC7426c;
                                                    break;
                                            }
                                            Objects.toString(enumC7426c2);
                                            int i29 = i14;
                                            int i30 = i18;
                                            if (enumC7426c2 != null) {
                                                int iM26691j = C20162I.m26691j(i21, i29, kind, i30);
                                                String strM26711B3 = C20236f0.m26711B(mediaEntity3);
                                                Attributes attributes14 = mediaEntity3.getAttributes();
                                                Map<String, List<String>> variants4 = (attributes14 == null || (display2 = attributes14.getDisplay()) == null) ? null : display2.getVariants();
                                                Map<String, List<String>> map6 = variants4 == null ? map4 : variants4;
                                                List<MediaEntity> listM26692k2 = C20162I.m26692k(relationship11);
                                                if (!listM26692k2.isEmpty()) {
                                                    InterfaceC6502E.m8744f(LazyColumn, C0001b.m5e("swiping-shelf-", id2), new C1852h(801303819, new C20209Y(c3932d, strM2282a, i23, str10, kind, relationship11, relationship12, strM26711B3, map6, listM26692k2, enumC7426c2, iM26691j, listM26692k2, c20227d2), true), 2);
                                                }
                                                c3932d = c3932d;
                                                i21 = i21;
                                            } else {
                                                final int i31 = i23;
                                                final String str11 = kind;
                                                C3932d c3932d6 = c3932d;
                                                int iM26691j2 = C20162I.m26691j(i21, i29, str11, i30);
                                                float f16 = str11.equals("ESSENTIALS") ? f15 : 0;
                                                Integer num2 = str11.equals("ESSENTIALS") ? num : str11.equals("MORE_TO_HEAR") ? numValueOf2 : null;
                                                final String strM26711B4 = C20236f0.m26711B(mediaEntity3);
                                                Attributes attributes15 = mediaEntity3.getAttributes();
                                                Map<String, List<String>> variants5 = (attributes15 == null || (display = attributes15.getDisplay()) == null) ? null : display.getVariants();
                                                if (variants5 != null) {
                                                    map4 = variants5;
                                                }
                                                List<MediaEntity> listM26692k3 = C20162I.m26692k(relationship11);
                                                List<MediaEntity> listM14420G0 = num2 != null ? C10083v.m14420G0(listM26692k3, num2.intValue()) : listM26692k3;
                                                if (listM14420G0.isEmpty()) {
                                                    c3932d = c3932d6;
                                                    i21 = i21;
                                                } else {
                                                    List<MediaEntity> list = listM14420G0;
                                                    String str12 = strM2282a;
                                                    InterfaceC6502E.m8744f(LazyColumn, "shelf-impression-" + str11 + "#" + i31, new C1852h(1216612993, new C20197U(i31, c3932d6, strM2282a, str10), true), 2);
                                                    if (C20162I.m26693l(relationship11, strM26711B4, list.size(), listM26692k3.size())) {
                                                        str5 = str10;
                                                        final Map<String, List<String>> map7 = map4;
                                                        final C20227d c20227d8 = c20227d2;
                                                        InterfaceC21222a interfaceC21222a6 = new InterfaceC21222a() { // from class: la.n
                                                            @Override // p803oi.InterfaceC21222a
                                                            public final Object invoke() {
                                                                c20227d8.f65532g.m26709a(str11, relationship11, relationship12, str5, strM26711B4, map7);
                                                                return Unit.f64582a;
                                                            }
                                                        };
                                                        c20227d3 = c20227d8;
                                                        map2 = map7;
                                                        interfaceC21222a2 = interfaceC21222a6;
                                                    } else {
                                                        map2 = map4;
                                                        str5 = str10;
                                                        c20227d3 = c20227d2;
                                                        interfaceC21222a2 = null;
                                                    }
                                                    boolean z27 = iM26691j2 > 1;
                                                    InterfaceC6502E interfaceC6502E = LazyColumn;
                                                    InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(aVar3, f14, 0.0f, 2);
                                                    if (z27 || C20162I.f65194d.contains(str11)) {
                                                        z23 = false;
                                                        f13 = f14;
                                                    } else {
                                                        z23 = false;
                                                        f13 = 0;
                                                    }
                                                    InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar3, f13, 0.0f, z27 ? f14 : f14 / 2, 0.0f, 10);
                                                    if (str12 == null) {
                                                        str12 = str11;
                                                    }
                                                    i21 = i21;
                                                    float f17 = f16;
                                                    C5046A c5046a2 = new C5046A(str11, map2);
                                                    InterfaceC21238q interfaceC21238q = new InterfaceC21238q() { // from class: la.o
                                                        @Override // p803oi.InterfaceC21238q
                                                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                                            Integer num3 = (Integer) obj2;
                                                            num3.getClass();
                                                            List list2 = (List) obj3;
                                                            C19981l.m26525g(list2, "list");
                                                            C19981l.m26525g((ClickEvent.ClickTargetType) obj4, "<unused var>");
                                                            c20227d3.f65533h.mo3070k(str11, str5, list2, Integer.valueOf(i31), num3);
                                                            return Unit.f64582a;
                                                        }
                                                    };
                                                    C10181H c10181h = new C10181H(c20227d3, i31, relationship11);
                                                    c20227d2 = c20227d3;
                                                    LazyColumn = interfaceC6502E;
                                                    c3932d = c3932d6;
                                                    id2 = id2;
                                                    C5944R3.m8358a(LazyColumn, interfaceC4280iM8150h, interfaceC4280iM8152j, str5, list, str12, c5046a2, iM26691j2, f17, interfaceC21222a2, interfaceC21238q, c10181h, 8);
                                                }
                                                z24 = true;
                                                InterfaceC6502E.m8744f(LazyColumn, C0001b.m5e("shelf-spacer-", id2), new C1852h(-2013515319, new C20186Q(f15), true), 2);
                                            }
                                            z24 = true;
                                            InterfaceC6502E.m8744f(LazyColumn, C0001b.m5e("shelf-spacer-", id2), new C1852h(-2013515319, new C20186Q(f15), true), 2);
                                        }
                                    }
                                    i22 = i25 + 1;
                                    c20300y = this;
                                    i23 = i24;
                                    i21 = i21;
                                    entities3 = entities3;
                                    z22 = z22;
                                    c20704w2 = c20704w2;
                                    length = length;
                                }
                                z24 = true;
                                i22 = i25 + 1;
                                c20300y = this;
                                i23 = i24;
                                i21 = i21;
                                entities3 = entities3;
                                z22 = z22;
                                c20704w2 = c20704w2;
                                length = length;
                            }
                        }
                        return Unit.f64582a;
                    }
                };
                c25613q = c25613qMo31819i;
                c25613q.mo31830t(interfaceC21233l);
                objMo31795A9 = interfaceC21233l;
            } else {
                c25613q = c25613qMo31819i;
            }
            c25613q.m31917Y(false);
            C25613q c25613q2 = c25613q;
            C6517c.m8768a(interfaceC4280iM9336a, c6509l2, c5559t0, null, null, null, false, null, (InterfaceC21233l) objMo31795A9, c25613q2, 0, 504);
            c25613qMo31819i = c25613q2;
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(c10746b, mediaEntity, c20266m2, z10, str, str2, str3, c20704w, c20227d, i10) { // from class: la.z

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C10746b f65914b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ MediaEntity f65915c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C20266m2 f65916d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ boolean f65917e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ String f65918f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ String f65919g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ String f65920h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ C20704w f65921j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ C20227d f65922k;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C20266m2 c20266m3 = this.f65916d;
                    C20704w c20704w2 = this.f65921j;
                    C20227d c20227d2 = this.f65922k;
                    C20162I.m26684c(this.f65913a, this.f65914b, this.f65915c, c20266m3, this.f65917e, this.f65918f, this.f65919g, this.f65920h, c20704w2, c20227d2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m26685d(C3932d c3932d, MediaEntity mediaEntity, Map<String, Boolean> map, InterfaceC25604n interfaceC25604n, final int i10) {
        C3932d c3932d2;
        final MediaEntity mediaEntity2;
        final Map<String, Boolean> map2;
        final C3932d c3932d3;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1680496628);
        int i11 = (c25613qMo31819i.mo31797C(c3932d) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(mediaEntity) ? 32 : 16) | (c25613qMo31819i.mo31797C(map) ? 256 : 128);
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c3932d3 = c3932d;
            mediaEntity2 = mediaEntity;
            map2 = map;
        } else {
            String id2 = mediaEntity.getId();
            if (id2 == null) {
                id2 = "";
            }
            String str = id2;
            c25613qMo31819i.mo31810P(-730646147);
            boolean zMo31797C = c25613qMo31819i.mo31797C(mediaEntity);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new C1288j(mediaEntity, 9);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-730643659);
            boolean zMo31809O = c25613qMo31819i.mo31809O(str) | c25613qMo31819i.mo31797C(mediaEntity) | c25613qMo31819i.mo31797C(map) | c25613qMo31819i.mo31797C(c3932d);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A2 == c26305a) {
                c3932d2 = c3932d;
                C19825o0 c19825o0 = new C19825o0(str, mediaEntity, map, c3932d2, 1);
                mediaEntity2 = mediaEntity;
                map2 = map;
                c25613qMo31819i.mo31830t(c19825o0);
                objMo31795A2 = c19825o0;
            } else {
                c3932d2 = c3932d;
                mediaEntity2 = mediaEntity;
                map2 = map;
            }
            c25613qMo31819i.m31917Y(false);
            C3932d c3932d4 = c3932d2;
            C1477b.m2528b(c3932d4, str, map2, interfaceC21222a, (InterfaceC21222a) objMo31795A2, null, c25613qMo31819i, i11 & 910, 32);
            c3932d3 = c3932d4;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(mediaEntity2, map2, i10) { // from class: la.A

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ MediaEntity f65082b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ Map f65083c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    MediaEntity mediaEntity3 = this.f65082b;
                    Map map3 = this.f65083c;
                    C20162I.m26685d(this.f65081a, mediaEntity3, map3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m26686e(MediaEntity mediaEntity, String str, String str2, float f10, InterfaceC25604n interfaceC25604n, final int i10) {
        final MediaEntity mediaEntity2;
        final String str3;
        final String str4;
        final float f11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-789087148);
        int i11 = (c25613qMo31819i.mo31797C(mediaEntity) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(str) ? 32 : 16) | (c25613qMo31819i.mo31809O(str2) ? 256 : 128) | (c25613qMo31819i.mo31814d(f10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            f11 = f10;
            str4 = str2;
            str3 = str;
            mediaEntity2 = mediaEntity;
        } else {
            C20145C0.m26680e(mediaEntity, str, str2, f10, c25613qMo31819i, i11 & 8190);
            mediaEntity2 = mediaEntity;
            str3 = str;
            str4 = str2;
            f11 = f10;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str3, str4, f11, i10) { // from class: la.m

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f65701b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f65702c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ float f65703d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    String str5 = this.f65702c;
                    float f12 = this.f65703d;
                    C20162I.m26686e(this.f65700a, this.f65701b, str5, f12, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m26687f(final C3932d c3932d, final String str, final int i10, final String str2, InterfaceC25604n interfaceC25604n, final int i11) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(411036443);
        int i12 = i11 | (c25613qMo31819i.mo31797C(c3932d) ? 4 : 2) | (c25613qMo31819i.mo31809O(str) ? 32 : 16) | (c25613qMo31819i.mo31815e(i10) ? 256 : 128) | (c25613qMo31819i.mo31809O(str2) ? 2048 : 1024);
        if ((i12 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Integer numValueOf = Integer.valueOf(i10);
            c25613qMo31819i.mo31810P(556491177);
            int i13 = i12 & 896;
            int i14 = i12 & 7168;
            boolean z10 = (i13 == 256) | (i14 == 2048);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z10 || objMo31795A == c26305a) {
                objMo31795A = new InterfaceC21222a() { // from class: la.t
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return "shelf index=" + i10 + " title=" + str2;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(556493901);
            boolean zMo31797C = ((i12 & 112) == 32) | (i13 == 256) | (i14 == 2048) | c25613qMo31819i.mo31797C(c3932d);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21222a() { // from class: la.u
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        C5054I.m7347c(str, i10, "shelf", 0, null, str2, null, null, false, null, c3932d, null, null, 7128);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C1477b.m2528b(c3932d, str, numValueOf, interfaceC21222a, (InterfaceC21222a) objMo31795A2, null, c25613qMo31819i, i12 & 1022, 32);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, i10, str2, i11) { // from class: la.v

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f65827b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ int f65828c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ String f65829d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    int i15 = this.f65828c;
                    String str3 = this.f65829d;
                    C20162I.m26687f(this.f65826a, this.f65827b, i15, str3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m26688g(float f10, final int i10, MediaEntity mediaEntity, String str, EnumC20250i2 enumC20250i2, C20266m2 c20266m2, InterfaceC25604n interfaceC25604n) {
        float f11;
        final MediaEntity mediaEntity2;
        final String str2;
        final EnumC20250i2 enumC20250i3;
        final C20266m2 c20266m3;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(167280492);
        int i11 = (c25613qMo31819i.mo31797C(mediaEntity) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(c20266m2) ? 32 : 16) | (c25613qMo31819i.mo31809O(str) ? 256 : 128) | (c25613qMo31819i.mo31814d(f10) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ);
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            f11 = f10;
            c20266m3 = c20266m2;
            enumC20250i3 = enumC20250i2;
            str2 = str;
            mediaEntity2 = mediaEntity;
        } else {
            f11 = f10;
            C20195T0.m26703g(f11, (i11 & 126) | C13449BR.showDescription | ((i11 << 3) & 7168) | (i11 & 57344), mediaEntity, str, enumC20250i2, c20266m2, c25613qMo31819i);
            mediaEntity2 = mediaEntity;
            str2 = str;
            enumC20250i3 = enumC20250i2;
            c20266m3 = c20266m2;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final float f12 = f11;
            c25550s0M31919a0.f87827d = new InterfaceC21237p(f12, i10, mediaEntity2, str2, enumC20250i3, c20266m3) { // from class: la.s

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ MediaEntity f65794a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C20266m2 f65795b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f65796c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ EnumC20250i2 f65797d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ float f65798e;

                {
                    this.f65794a = mediaEntity2;
                    this.f65795b = c20266m3;
                    this.f65796c = str2;
                    this.f65797d = enumC20250i3;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(3073);
                    C20266m2 c20266m4 = this.f65795b;
                    EnumC20250i2 enumC20250i4 = this.f65797d;
                    C20162I.m26688g(this.f65798e, iM16738m, this.f65794a, this.f65796c, enumC20250i4, c20266m4, (InterfaceC25604n) obj);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static final void m26689h(final ArtistViewModel artistViewModel, final MediaEntity mediaEntity, final String str, final String str2, final String str3, final InterfaceC21222a<Unit> interfaceC21222a, final C20227d c20227d, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2090157755);
        int i11 = i10 | (c25613qMo31819i.mo31797C(artistViewModel) ? 4 : 2) | (c25613qMo31819i.mo31797C(mediaEntity) ? 32 : 16) | (c25613qMo31819i.mo31809O(str) ? 256 : 128) | (c25613qMo31819i.mo31809O(str2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31809O(str3) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31809O(c20227d) ? 1048576 : 524288);
        if ((599187 & i11) == 599186 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC25623t0 interfaceC25623t0M26694m = m26694m(artistViewModel, c25613qMo31819i);
            boolean zM7348d = C5054I.m7348d(c25613qMo31819i);
            boolean zBooleanValue = ((Boolean) interfaceC25623t0M26694m.getValue()).booleanValue();
            c25613qMo31819i.mo31810P(-352120749);
            int i12 = 3670016 & i11;
            boolean zMo31797C = (i12 == 1048576) | c25613qMo31819i.mo31797C(mediaEntity);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new C7448k(c20227d, 1, mediaEntity);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-352118797);
            boolean zMo31797C2 = (i12 == 1048576) | c25613qMo31819i.mo31797C(mediaEntity);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C11906x(c20227d, 1, mediaEntity);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-352116713);
            boolean zMo31797C3 = (i12 == 1048576) | c25613qMo31819i.mo31797C(mediaEntity);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C3 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C1555k(c20227d, 7, mediaEntity);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            C20195T0.m26701e(mediaEntity, str, str2, zBooleanValue, zM7348d, str3, interfaceC21222a2, interfaceC21222a3, (InterfaceC21222a) objMo31795A3, interfaceC21222a, c25613qMo31819i, ((i11 << 12) & 1879048192) | ((i11 >> 3) & 1022) | ((i11 << 3) & 458752));
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(mediaEntity, str, str2, str3, interfaceC21222a, c20227d, i10) { // from class: la.f

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ MediaEntity f65570b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f65571c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ String f65572d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ String f65573e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ InterfaceC21222a f65574f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C20227d f65575g;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21222a interfaceC21222a4 = this.f65574f;
                    C20227d c20227d2 = this.f65575g;
                    C20162I.m26689h(this.f65569a, this.f65570b, this.f65571c, this.f65572d, this.f65573e, interfaceC21222a4, c20227d2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m26690i(Relationship relationship) {
        MediaEntity[] entities;
        if (relationship != null && (entities = relationship.getEntities()) != null) {
            for (MediaEntity mediaEntity : entities) {
                if (mediaEntity.getAttributes() != null) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002f A[RETURN] */
    /* JADX INFO: renamed from: j */
    public static final int m26691j(int i10, int i11, String str, int i12) {
        switch (str) {
            case "ALL_UPCOMING_CONCERTS":
            case "nearby-upcoming-concerts":
                return i11;
            case "MORE_TO_HEAR":
                return i10;
            case "ESSENTIALS":
                return i12;
            default:
                return 1;
        }
    }

    /* JADX INFO: renamed from: k */
    public static final List<MediaEntity> m26692k(Relationship relationship) {
        MediaEntity[] entities;
        if (relationship == null || (entities = relationship.getEntities()) == null) {
            return C10085x.f36819a;
        }
        ArrayList arrayList = new ArrayList();
        for (MediaEntity mediaEntity : entities) {
            if (mediaEntity.getAttributes() != null) {
                arrayList.add(mediaEntity);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m26693l(Relationship relationship, String str, int i10, int i11) {
        return C20236f0.m26710A(relationship) || str != null || i11 > i10;
    }

    /* JADX INFO: renamed from: m */
    public static final InterfaceC25623t0 m26694m(ArtistViewModel vm, InterfaceC25604n interfaceC25604n) {
        C19981l.m26525g(vm, "vm");
        interfaceC25604n.mo31810P(1379397734);
        InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(vm.isArtistFavoriteFlow(), interfaceC25604n);
        interfaceC25604n.mo31804J();
        return interfaceC25623t0M28510c;
    }

    /* JADX INFO: renamed from: n */
    public static final String m26695n(int i10) {
        return C1357c.m2282a(i10, "featured/TOP_SONGS#");
    }
}
