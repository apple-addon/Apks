package p429Ua;

import ai.C8537n;
import ai.C8541r;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.animation.LinearInterpolator;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11156j;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.common.coil.C11828f;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.EnumC13888v0;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p112F3.C1255m;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2045C;
import p170I.C2047D;
import p170I.C2075R0;
import p170I.C2098c;
import p170I.C2104e;
import p170I.C2128m;
import p170I.C2134o;
import p170I.EnumC2114h0;
import p195J3.C2448C;
import p234L0.C3408a;
import p292Nj.InterfaceC4052G;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p298O4.C4344A;
import p298O4.C4345B;
import p298O4.C4393z;
import p358R1.C4926e;
import p377S.C5546M0;
import p377S.C5589f1;
import p377S.C5605l;
import p408Ta.C6397a;
import p408Ta.C6429s;
import p408Ta.EnumC6401c;
import p438V0.C7017y;
import p483X5.InterfaceC7668g;
import p688i6.AbstractC19103h;
import p688i6.C19102g;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p787o2.C21041b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p865s3.AbstractC23015a;
import p876t3.C23264a;
import p876t3.C23265b;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25551T;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ua.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6698X {

    /* JADX INFO: renamed from: a */
    public static final C25551T f22675a = new C25551T(new C6689N(0));

    /* JADX INFO: renamed from: Ua.X$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21222a<C7017y> {

        /* JADX INFO: renamed from: a */
        public static final a f22676a = new a();

        @Override // p803oi.InterfaceC21222a
        public final C7017y invoke() {
            return new C7017y(C7017y.f23611h);
        }
    }

    /* JADX INFO: renamed from: Ua.X$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.background.PlaylistEditBackgroundKt$PlaylistEditBackground$1$1", m24904f = "PlaylistEditBackground.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f22677a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0 f22678b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f22679c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C2098c<Float, C2134o> f22680d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C2098c<Float, C2134o> f22681e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C2098c<Float, C2134o> f22682f;

        /* JADX INFO: renamed from: Ua.X$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f22683a;

            static {
                int[] iArr = new int[EnumC6401c.values().length];
                try {
                    iArr[EnumC6401c.RUNNING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC6401c.STOPPED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f22683a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC25623t0 interfaceC25623t0, boolean z10, C2098c c2098c, C2098c c2098c2, C2098c c2098c3, Continuation continuation) {
            super(2, continuation);
            this.f22678b = interfaceC25623t0;
            this.f22679c = z10;
            this.f22680d = c2098c;
            this.f22681e = c2098c2;
            this.f22682f = c2098c3;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f22678b, this.f22679c, this.f22680d, this.f22681e, this.f22682f, continuation);
            bVar.f22677a = obj;
            return bVar;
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
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f22677a;
            InterfaceC25623t0 interfaceC25623t0 = this.f22678b;
            Objects.toString(((C6397a) interfaceC25623t0.getValue()).f21522b);
            if (this.f22679c) {
                int i10 = a.f22683a[((C6397a) interfaceC25623t0.getValue()).f21522b.ordinal()];
                C2098c<Float, C2134o> translationYAnimatable = this.f22682f;
                C2098c<Float, C2134o> rotationAnimatable = this.f22681e;
                C2098c<Float, C2134o> scaleAnimatable = this.f22680d;
                if (i10 == 1) {
                    C25551T c25551t = C6698X.f22675a;
                    C19981l.m26525g(interfaceC4052G, "<this>");
                    C19981l.m26525g(scaleAnimatable, "scaleAnimatable");
                    C19981l.m26525g(rotationAnimatable, "rotationAnimatable");
                    C19981l.m26525g(translationYAnimatable, "translationYAnimatable");
                    C2045C c2045c = C2047D.f6662d;
                    C2075R0 c2075r0M3509f = C2128m.m3509f(75000, 0, c2045c, 2);
                    EnumC2114h0 enumC2114h0 = EnumC2114h0.Reverse;
                    C3408a.m5310o(scaleAnimatable, 1.2f, C2128m.m3504a(c2075r0M3509f, enumC2114h0, 4), interfaceC4052G);
                    int i11 = (int) (75000 / 1.6f);
                    C3408a.m5310o(translationYAnimatable, EnumC11156j.GENERATING == null ? 1.0f : -1.0f, C2128m.m3504a(C2128m.m3509f(i11, 0, C2047D.f6661c, 2), enumC2114h0, 4), interfaceC4052G);
                    C3408a.m5310o(rotationAnimatable, 360.0f, C2128m.m3504a(C2128m.m3509f(i11, 0, c2045c, 2), enumC2114h0, 4), interfaceC4052G);
                } else {
                    if (i10 != 2) {
                        throw new C8537n();
                    }
                    C25551T c25551t2 = C6698X.f22675a;
                    C19981l.m26525g(interfaceC4052G, "<this>");
                    C19981l.m26525g(scaleAnimatable, "scaleAnimatable");
                    C19981l.m26525g(rotationAnimatable, "rotationAnimatable");
                    C19981l.m26525g(translationYAnimatable, "translationYAnimatable");
                    C3408a.m5311p(scaleAnimatable, scaleAnimatable.m3481d().floatValue(), interfaceC4052G);
                    C3408a.m5311p(translationYAnimatable, translationYAnimatable.m3481d().floatValue(), interfaceC4052G);
                    C3408a.m5311p(rotationAnimatable, rotationAnimatable.m3481d().floatValue(), interfaceC4052G);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Ua.X$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21222a<C7017y> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21222a<C7017y> f22684a;

        public c(InterfaceC21222a<C7017y> interfaceC21222a) {
            this.f22684a = interfaceC21222a;
        }

        @Override // p803oi.InterfaceC21222a
        public final C7017y invoke() {
            InterfaceC21222a<C7017y> interfaceC21222a = this.f22684a;
            return new C7017y(C7017y.m9470c(interfaceC21222a.invoke().f23614a, C7017y.f23611h) ? C7017y.f23606c : interfaceC21222a.invoke().f23614a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m9046a(final InterfaceC21222a<C7017y> color, final InterfaceC21222a<Bitmap> artwork, final InterfaceC21222a<Float> blackScrimAlpha, final InterfaceC21222a<Float> rotation, final InterfaceC21222a<Float> scale, final InterfaceC21222a<Float> translationY, float f10, int i10, int i11, InterfaceC25604n interfaceC25604n, final int i12, final int i13) {
        int i14;
        float f11;
        final int i15;
        int i16;
        C25613q c25613q;
        final int i17;
        final float f12;
        final int i18;
        C19981l.m26525g(color, "color");
        C19981l.m26525g(artwork, "artwork");
        C19981l.m26525g(blackScrimAlpha, "blackScrimAlpha");
        C19981l.m26525g(rotation, "rotation");
        C19981l.m26525g(scale, "scale");
        C19981l.m26525g(translationY, "translationY");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1627946706);
        if ((i12 & 6) == 0) {
            i14 = (c25613qMo31819i.mo31797C(color) ? 4 : 2) | i12;
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= c25613qMo31819i.mo31797C(artwork) ? 32 : 16;
        }
        if ((i12 & C13449BR.showDescription) == 0) {
            i14 |= c25613qMo31819i.mo31797C(blackScrimAlpha) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i14 |= c25613qMo31819i.mo31797C(rotation) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i12 & 24576) == 0) {
            i14 |= c25613qMo31819i.mo31797C(scale) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i12) == 0) {
            i14 |= c25613qMo31819i.mo31797C(translationY) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i19 = i13 & 64;
        if (i19 != 0) {
            i14 |= 1572864;
            f11 = f10;
        } else {
            f11 = f10;
            if ((i12 & 1572864) == 0) {
                i14 |= c25613qMo31819i.mo31814d(f11) ? 1048576 : 524288;
            }
        }
        int i20 = i13 & 256;
        if (i20 != 0) {
            i14 |= 100663296;
            i15 = i11;
        } else {
            i15 = i11;
            if ((i12 & 100663296) == 0) {
                i14 |= c25613qMo31819i.mo31815e(i15) ? 67108864 : 33554432;
            }
        }
        if ((i14 & 34153619) == 34153618 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            i18 = i10;
            i17 = i15;
            c25613q = c25613qMo31819i;
            f12 = f11;
        } else {
            final float f13 = i19 != 0 ? 2.5f : f11;
            if (i20 != 0) {
                i15 = 25;
            }
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            final InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(((PlaylistEditViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(PlaylistEditViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i)).getCpuLoadState(), c25613qMo31819i);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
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
            InterfaceC4280i interfaceC4280iM8193d2 = C5589f1.m8193d(aVar, 1.0f);
            c25613qMo31819i.mo31810P(2024862585);
            int i21 = 3670016 & i14;
            int i22 = 234881024 & i14;
            boolean zMo31809O = (i21 == 1048576) | c25613qMo31819i.mo31809O(interfaceC25623t0M1089c) | (i22 == 67108864);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = new InterfaceC21233l() { // from class: Ua.W
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        Context context = (Context) obj;
                        C19981l.m26525g(context, "context");
                        C6687L c6687l = new C6687L(context);
                        c6687l.setLayerType(2, null);
                        c6687l.m9045a(f13);
                        EnumC6708e enumC6708e = (EnumC6708e) interfaceC25623t0M1089c.getValue();
                        C19981l.m26525g(enumC6708e, "<set-?>");
                        c6687l.f22611T = enumC6708e;
                        int i23 = c6687l.f22616a0;
                        int i24 = i15;
                        if (i23 != i24) {
                            c6687l.f22616a0 = i24;
                            c6687l.invalidate();
                        }
                        return c6687l;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(2024873564);
            boolean zMo31809O2 = (i21 == 1048576) | ((i14 & 14) == 4) | ((i14 & 112) == 32) | ((57344 & i14) == 16384) | ((i14 & 7168) == 2048) | ((458752 & i14) == 131072) | c25613qMo31819i.mo31809O(interfaceC25623t0M1089c) | ((i14 & 896) == 256) | (i22 == 67108864);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O2 || objMo31795A2 == c26305a) {
                final float f14 = f13;
                final int i23 = i15;
                InterfaceC21233l interfaceC21233l2 = new InterfaceC21233l() { // from class: Ua.O
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        final C6687L view = (C6687L) obj;
                        C19981l.m26525g(view, "view");
                        int iM2187L = C1255m.m2187L(((C7017y) color.invoke()).f23614a);
                        int i24 = view.f22607H;
                        if (i24 != iM2187L) {
                            view.f22608L = i24;
                            view.f22607H = iM2187L;
                            ValueAnimator valueAnimator = view.f22610Q;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            view.f22609M = 0.0f;
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            valueAnimatorOfFloat.setDuration(250L);
                            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Ua.J
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator animation) {
                                    C19981l.m26525g(animation, "animation");
                                    Object animatedValue = animation.getAnimatedValue();
                                    C19981l.m26523e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                    view.f22609M = ((Float) animatedValue).floatValue();
                                }
                            });
                            valueAnimatorOfFloat.start();
                            view.f22610Q = valueAnimatorOfFloat;
                            view.invalidate();
                        }
                        Bitmap bitmap = (Bitmap) artwork.invoke();
                        if (!C19981l.m26521c(view.f22615a, bitmap)) {
                            view.f22633l = view.f22631j;
                            view.f22631j = null;
                            view.f22632k = view.f22629h;
                            view.f22615a = bitmap;
                            view.f22629h = null;
                            view.f22612U = 0;
                            view.f22611T = EnumC6708e.FULL;
                            view.f22613V = EnumC13888v0.m17521a();
                            ValueAnimator valueAnimator2 = view.f22635y;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            if (view.f22632k == null || bitmap == null) {
                                view.f22634x = 1.0f;
                            } else {
                                view.f22634x = 0.0f;
                                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                valueAnimatorOfFloat2.setDuration(250L);
                                valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                                valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Ua.K
                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public final void onAnimationUpdate(ValueAnimator animation) {
                                        C19981l.m26525g(animation, "animation");
                                        Object animatedValue = animation.getAnimatedValue();
                                        C19981l.m26523e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                        view.f22634x = ((Float) animatedValue).floatValue();
                                    }
                                });
                                valueAnimatorOfFloat2.addListener(new C6688M(view));
                                valueAnimatorOfFloat2.start();
                                view.f22635y = valueAnimatorOfFloat2;
                            }
                        }
                        view.invalidate();
                        float fFloatValue = ((Number) scale.invoke()).floatValue();
                        if (view.f22619c != fFloatValue) {
                            view.f22619c = fFloatValue;
                        }
                        view.setRotation(((Number) rotation.invoke()).floatValue());
                        view.setTranslationY(((Number) translationY.invoke()).floatValue());
                        view.m9045a(f14);
                        EnumC6708e enumC6708e = (EnumC6708e) interfaceC25623t0M1089c.getValue();
                        C19981l.m26525g(enumC6708e, "<set-?>");
                        view.f22611T = enumC6708e;
                        float fFloatValue2 = ((Number) blackScrimAlpha.invoke()).floatValue();
                        if (view.f22614W != fFloatValue2) {
                            view.f22614W = fFloatValue2;
                            view.invalidate();
                        }
                        int i25 = view.f22616a0;
                        int i26 = i23;
                        if (i25 != i26) {
                            view.f22616a0 = i26;
                            view.invalidate();
                        }
                        return Unit.f64582a;
                    }
                };
                i16 = i23;
                f13 = f14;
                c25613qMo31819i.mo31830t(interfaceC21233l2);
                objMo31795A2 = interfaceC21233l2;
            } else {
                i16 = i15;
            }
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            C4926e.m7171b(interfaceC21233l, interfaceC4280iM8193d2, (InterfaceC21233l) objMo31795A2, c25613q, 48, 0);
            c25613q.m31917Y(true);
            i17 = i16;
            f12 = f13;
            i18 = 24;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ua.P
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i12 | 1);
                    int i24 = i17;
                    C6698X.m9046a(color, artwork, blackScrimAlpha, rotation, scale, translationY, f12, i18, i24, (InterfaceC25604n) obj, iM16738m, i13);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m9047b(InterfaceC21222a artworkUrl, InterfaceC21222a firstColor, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        Object c6699y;
        InterfaceC25623t0 interfaceC25623t0;
        C1852h c1852h2;
        C19981l.m26525g(artworkUrl, "artworkUrl");
        C19981l.m26525g(firstColor, "firstColor");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1764169487);
        int i11 = i10 | (c25613qMo31819i.mo31797C(artworkUrl) ? 4 : 2) | (c25613qMo31819i.mo31797C(firstColor) ? 32 : 16);
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c1852h2 = c1852h;
        } else {
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            int iMax = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
            c25613qMo31819i.mo31810P(1255679266);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(C21041b.m27806b(new ColorDrawable(C1255m.m2187L(((C7017y) firstColor.invoke()).f23614a)), iMax, iMax, 4));
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            Object objInvoke = artworkUrl.invoke();
            c25613qMo31819i.mo31810P(1255684255);
            boolean zMo31797C = ((i11 & 112) == 32) | ((i11 & 14) == 4) | c25613qMo31819i.mo31797C(context) | c25613qMo31819i.mo31815e(iMax);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                interfaceC25623t0 = interfaceC25623t1;
                c6699y = new C6699Y(context, artworkUrl, iMax, firstColor, interfaceC25623t0, null);
                c25613qMo31819i.mo31830t(c6699y);
            } else {
                c6699y = objMo31795A2;
                interfaceC25623t0 = interfaceC25623t1;
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(objInvoke, (InterfaceC21237p) c6699y, c25613qMo31819i);
            Unit unit = Unit.f64582a;
            c25613qMo31819i.mo31810P(1255716679);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (objMo31795A3 == c26305a) {
                objMo31795A3 = new C5546M0(interfaceC25623t0, 3);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31750c(unit, (InterfaceC21233l) objMo31795A3, c25613qMo31819i);
            c25613qMo31819i.mo31810P(1255722862);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (objMo31795A4 == c26305a) {
                objMo31795A4 = new C6695U(interfaceC25623t0, 0);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            c1852h2 = c1852h;
            C25520F.m31681a(f22675a.mo31680b(new C6705c(artworkUrl, firstColor, (InterfaceC21222a) objMo31795A4)), C1853i.m3073c(-950727729, true, new C6700Z(c1852h2), c25613qMo31819i), c25613qMo31819i, 56);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6696V(artworkUrl, firstColor, c1852h2, i10, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0060  */
    /* JADX WARN: Code duplicated, block: B:29:0x0062  */
    /* JADX WARN: Code duplicated, block: B:32:0x007c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0093  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:51:0x0110  */
    /* JADX WARN: Code duplicated, block: B:52:0x0112  */
    /* JADX WARN: Code duplicated, block: B:55:0x0119 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:56:0x011b  */
    /* JADX WARN: Code duplicated, block: B:59:0x012f  */
    /* JADX WARN: Code duplicated, block: B:62:0x014e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x0150  */
    /* JADX WARN: Code duplicated, block: B:66:0x016f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:67:0x0171  */
    /* JADX WARN: Code duplicated, block: B:70:0x0190 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:71:0x0192  */
    /* JADX WARN: Code duplicated, block: B:75:0x01be  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static final void m9048c(final InterfaceC21222a<C7017y> firstColor, final InterfaceC21222a<Bitmap> artwork, boolean z10, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        boolean z11;
        boolean z12;
        InterfaceC25623t0 interfaceC25623t0M1089c;
        Object objMo31795A;
        InterfaceC25604n.a.C26305a c26305a;
        C2098c c2098c;
        Object objM3855d;
        C2098c c2098c2;
        Object objM3855d2;
        C2098c c2098c3;
        boolean z13;
        boolean zMo31797C;
        Object objMo31795A2;
        C2098c c2098c4;
        boolean z14;
        Object objMo31795A3;
        Object objM3855d3;
        boolean zMo31797C2;
        Object objMo31795A4;
        boolean zMo31797C3;
        Object objMo31795A5;
        boolean zMo31797C4;
        Object objMo31795A6;
        final boolean z15;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(firstColor, "firstColor");
        C19981l.m26525g(artwork, "artwork");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1486136703);
        int i12 = (c25613qMo31819i.mo31797C(firstColor) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(artwork) ? 32 : 16);
        int i13 = i11 & 4;
        if (i13 == 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                z11 = z10;
                i12 |= c25613qMo31819i.mo31813c(z11) ? 256 : 128;
            }
            if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 || !c25613qMo31819i.mo31820j()) {
                if (i13 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                C6429s.f21652a.getClass();
                interfaceC25623t0M1089c = C0558f.m1089c(C6429s.f21659h, c25613qMo31819i);
                c25613qMo31819i.mo31810P(-1403940844);
                objMo31795A = c25613qMo31819i.mo31795A();
                c26305a = InterfaceC25604n.a.f87992a;
                if (objMo31795A == c26305a) {
                    objMo31795A = C2104e.m3484a(1.0f);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c2098c = (C2098c) objMo31795A;
                objM3855d = C2448C.m3855d(-1403939340, c25613qMo31819i, false);
                if (objM3855d == c26305a) {
                    objM3855d = C2104e.m3484a(0.0f);
                    c25613qMo31819i.mo31830t(objM3855d);
                }
                c2098c2 = (C2098c) objM3855d;
                objM3855d2 = C2448C.m3855d(-1403937708, c25613qMo31819i, false);
                if (objM3855d2 == c26305a) {
                    objM3855d2 = C2104e.m3484a(0.0f);
                    c25613qMo31819i.mo31830t(objM3855d2);
                }
                c2098c3 = (C2098c) objM3855d2;
                c25613qMo31819i.m31917Y(false);
                Boolean boolValueOf = Boolean.valueOf(z12);
                EnumC6401c enumC6401c = ((C6397a) interfaceC25623t0M1089c.getValue()).f21522b;
                c25613qMo31819i.mo31810P(-1403933691);
                boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC25623t0M1089c);
                if ((i12 & 896) == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zMo31797C = zMo31809O | z13 | c25613qMo31819i.mo31797C(c2098c) | c25613qMo31819i.mo31797C(c2098c2) | c25613qMo31819i.mo31797C(c2098c3);
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (!zMo31797C || objMo31795A2 == c26305a) {
                    b bVar = new b(interfaceC25623t0M1089c, z12, c2098c, c2098c2, c2098c3, null);
                    c2098c4 = c2098c3;
                    c25613qMo31819i.mo31830t(bVar);
                    objMo31795A2 = bVar;
                } else {
                    c2098c4 = c2098c3;
                }
                c25613qMo31819i.m31917Y(false);
                C25555V.m31753f(boolValueOf, enumC6401c, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
                c25613qMo31819i.mo31810P(-1403905184);
                if ((i12 & 14) == 4) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objMo31795A3 = c25613qMo31819i.mo31795A();
                if (z14 || objMo31795A3 == c26305a) {
                    objMo31795A3 = new c(firstColor);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A3;
                objM3855d3 = C2448C.m3855d(-1403897380, c25613qMo31819i, false);
                if (objM3855d3 == c26305a) {
                    objM3855d3 = new C6693S(0);
                    c25613qMo31819i.mo31830t(objM3855d3);
                }
                InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objM3855d3;
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(-1403901429);
                zMo31797C2 = c25613qMo31819i.mo31797C(c2098c2);
                objMo31795A4 = c25613qMo31819i.mo31795A();
                if (zMo31797C2 || objMo31795A4 == c26305a) {
                    objMo31795A4 = new C4393z(c2098c2, 2);
                    c25613qMo31819i.mo31830t(objMo31795A4);
                }
                InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objMo31795A4;
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(-1403900280);
                zMo31797C3 = c25613qMo31819i.mo31797C(c2098c);
                objMo31795A5 = c25613qMo31819i.mo31795A();
                if (zMo31797C3 || objMo31795A5 == c26305a) {
                    objMo31795A5 = new C4344A(c2098c, 1);
                    c25613qMo31819i.mo31830t(objMo31795A5);
                }
                InterfaceC21222a interfaceC21222a4 = (InterfaceC21222a) objMo31795A5;
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(-1403898993);
                zMo31797C4 = c25613qMo31819i.mo31797C(c2098c4);
                objMo31795A6 = c25613qMo31819i.mo31795A();
                if (zMo31797C4 || objMo31795A6 == c26305a) {
                    objMo31795A6 = new C4345B(c2098c4, 2);
                    c25613qMo31819i.mo31830t(objMo31795A6);
                }
                c25613qMo31819i.m31917Y(false);
                m9046a(interfaceC21222a, artwork, interfaceC21222a2, interfaceC21222a3, interfaceC21222a4, (InterfaceC21222a) objMo31795A6, 0.0f, 0, 6, c25613qMo31819i, (i12 & 112) | 100663680, 192);
                z15 = z12;
            } else {
                c25613qMo31819i.mo31803I();
                z15 = z11;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ua.T
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        boolean z16 = z15;
                        C6698X.m9048c(firstColor, artwork, z16, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= C13449BR.showDescription;
        z11 = z10;
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146) {
            if (i13 != 0) {
                z12 = true;
            } else {
                z12 = z11;
            }
            C6429s.f21652a.getClass();
            interfaceC25623t0M1089c = C0558f.m1089c(C6429s.f21659h, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1403940844);
            objMo31795A = c25613qMo31819i.mo31795A();
            c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C2104e.m3484a(1.0f);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c2098c = (C2098c) objMo31795A;
            objM3855d = C2448C.m3855d(-1403939340, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = C2104e.m3484a(0.0f);
                c25613qMo31819i.mo31830t(objM3855d);
            }
            c2098c2 = (C2098c) objM3855d;
            objM3855d2 = C2448C.m3855d(-1403937708, c25613qMo31819i, false);
            if (objM3855d2 == c26305a) {
                objM3855d2 = C2104e.m3484a(0.0f);
                c25613qMo31819i.mo31830t(objM3855d2);
            }
            c2098c3 = (C2098c) objM3855d2;
            c25613qMo31819i.m31917Y(false);
            Boolean boolValueOf2 = Boolean.valueOf(z12);
            EnumC6401c enumC6401c2 = ((C6397a) interfaceC25623t0M1089c.getValue()).f21522b;
            c25613qMo31819i.mo31810P(-1403933691);
            boolean zMo31809O2 = c25613qMo31819i.mo31809O(interfaceC25623t0M1089c);
            if ((i12 & 896) == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            zMo31797C = zMo31809O2 | z13 | c25613qMo31819i.mo31797C(c2098c) | c25613qMo31819i.mo31797C(c2098c2) | c25613qMo31819i.mo31797C(c2098c3);
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C) {
                b bVar2 = new b(interfaceC25623t0M1089c, z12, c2098c, c2098c2, c2098c3, null);
                c2098c4 = c2098c3;
                c25613qMo31819i.mo31830t(bVar2);
                objMo31795A2 = bVar2;
            } else {
                b bVar3 = new b(interfaceC25623t0M1089c, z12, c2098c, c2098c2, c2098c3, null);
                c2098c4 = c2098c3;
                c25613qMo31819i.mo31830t(bVar3);
                objMo31795A2 = bVar3;
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31753f(boolValueOf2, enumC6401c2, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1403905184);
            if ((i12 & 14) == 4) {
                z14 = true;
            } else {
                z14 = false;
            }
            objMo31795A3 = c25613qMo31819i.mo31795A();
            if (z14) {
                objMo31795A3 = new c(firstColor);
                c25613qMo31819i.mo31830t(objMo31795A3);
            } else {
                objMo31795A3 = new c(firstColor);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            InterfaceC21222a interfaceC21222a5 = (InterfaceC21222a) objMo31795A3;
            objM3855d3 = C2448C.m3855d(-1403897380, c25613qMo31819i, false);
            if (objM3855d3 == c26305a) {
                objM3855d3 = new C6693S(0);
                c25613qMo31819i.mo31830t(objM3855d3);
            }
            InterfaceC21222a interfaceC21222a6 = (InterfaceC21222a) objM3855d3;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1403901429);
            zMo31797C2 = c25613qMo31819i.mo31797C(c2098c2);
            objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31797C2) {
                objMo31795A4 = new C4393z(c2098c2, 2);
                c25613qMo31819i.mo31830t(objMo31795A4);
            } else {
                objMo31795A4 = new C4393z(c2098c2, 2);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            InterfaceC21222a interfaceC21222a7 = (InterfaceC21222a) objMo31795A4;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1403900280);
            zMo31797C3 = c25613qMo31819i.mo31797C(c2098c);
            objMo31795A5 = c25613qMo31819i.mo31795A();
            if (zMo31797C3) {
                objMo31795A5 = new C4344A(c2098c, 1);
                c25613qMo31819i.mo31830t(objMo31795A5);
            } else {
                objMo31795A5 = new C4344A(c2098c, 1);
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            InterfaceC21222a interfaceC21222a8 = (InterfaceC21222a) objMo31795A5;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1403898993);
            zMo31797C4 = c25613qMo31819i.mo31797C(c2098c4);
            objMo31795A6 = c25613qMo31819i.mo31795A();
            if (zMo31797C4) {
                objMo31795A6 = new C4345B(c2098c4, 2);
                c25613qMo31819i.mo31830t(objMo31795A6);
            } else {
                objMo31795A6 = new C4345B(c2098c4, 2);
                c25613qMo31819i.mo31830t(objMo31795A6);
            }
            c25613qMo31819i.m31917Y(false);
            m9046a(interfaceC21222a5, artwork, interfaceC21222a6, interfaceC21222a7, interfaceC21222a8, (InterfaceC21222a) objMo31795A6, 0.0f, 0, 6, c25613qMo31819i, (i12 & 112) | 100663680, 192);
            z15 = z12;
        } else {
            if (i13 != 0) {
                z12 = true;
            } else {
                z12 = z11;
            }
            C6429s.f21652a.getClass();
            interfaceC25623t0M1089c = C0558f.m1089c(C6429s.f21659h, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1403940844);
            objMo31795A = c25613qMo31819i.mo31795A();
            c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C2104e.m3484a(1.0f);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c2098c = (C2098c) objMo31795A;
            objM3855d = C2448C.m3855d(-1403939340, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = C2104e.m3484a(0.0f);
                c25613qMo31819i.mo31830t(objM3855d);
            }
            c2098c2 = (C2098c) objM3855d;
            objM3855d2 = C2448C.m3855d(-1403937708, c25613qMo31819i, false);
            if (objM3855d2 == c26305a) {
                objM3855d2 = C2104e.m3484a(0.0f);
                c25613qMo31819i.mo31830t(objM3855d2);
            }
            c2098c3 = (C2098c) objM3855d2;
            c25613qMo31819i.m31917Y(false);
            Boolean boolValueOf3 = Boolean.valueOf(z12);
            EnumC6401c enumC6401c3 = ((C6397a) interfaceC25623t0M1089c.getValue()).f21522b;
            c25613qMo31819i.mo31810P(-1403933691);
            boolean zMo31809O3 = c25613qMo31819i.mo31809O(interfaceC25623t0M1089c);
            if ((i12 & 896) == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            zMo31797C = zMo31809O3 | z13 | c25613qMo31819i.mo31797C(c2098c) | c25613qMo31819i.mo31797C(c2098c2) | c25613qMo31819i.mo31797C(c2098c3);
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C) {
                b bVar4 = new b(interfaceC25623t0M1089c, z12, c2098c, c2098c2, c2098c3, null);
                c2098c4 = c2098c3;
                c25613qMo31819i.mo31830t(bVar4);
                objMo31795A2 = bVar4;
            } else {
                b bVar5 = new b(interfaceC25623t0M1089c, z12, c2098c, c2098c2, c2098c3, null);
                c2098c4 = c2098c3;
                c25613qMo31819i.mo31830t(bVar5);
                objMo31795A2 = bVar5;
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31753f(boolValueOf3, enumC6401c3, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1403905184);
            if ((i12 & 14) == 4) {
                z14 = true;
            } else {
                z14 = false;
            }
            objMo31795A3 = c25613qMo31819i.mo31795A();
            if (z14) {
                objMo31795A3 = new c(firstColor);
                c25613qMo31819i.mo31830t(objMo31795A3);
            } else {
                objMo31795A3 = new c(firstColor);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            InterfaceC21222a interfaceC21222a9 = (InterfaceC21222a) objMo31795A3;
            objM3855d3 = C2448C.m3855d(-1403897380, c25613qMo31819i, false);
            if (objM3855d3 == c26305a) {
                objM3855d3 = new C6693S(0);
                c25613qMo31819i.mo31830t(objM3855d3);
            }
            InterfaceC21222a interfaceC21222a10 = (InterfaceC21222a) objM3855d3;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1403901429);
            zMo31797C2 = c25613qMo31819i.mo31797C(c2098c2);
            objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31797C2) {
                objMo31795A4 = new C4393z(c2098c2, 2);
                c25613qMo31819i.mo31830t(objMo31795A4);
            } else {
                objMo31795A4 = new C4393z(c2098c2, 2);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            InterfaceC21222a interfaceC21222a11 = (InterfaceC21222a) objMo31795A4;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1403900280);
            zMo31797C3 = c25613qMo31819i.mo31797C(c2098c);
            objMo31795A5 = c25613qMo31819i.mo31795A();
            if (zMo31797C3) {
                objMo31795A5 = new C4344A(c2098c, 1);
                c25613qMo31819i.mo31830t(objMo31795A5);
            } else {
                objMo31795A5 = new C4344A(c2098c, 1);
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            InterfaceC21222a interfaceC21222a12 = (InterfaceC21222a) objMo31795A5;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1403898993);
            zMo31797C4 = c25613qMo31819i.mo31797C(c2098c4);
            objMo31795A6 = c25613qMo31819i.mo31795A();
            if (zMo31797C4) {
                objMo31795A6 = new C4345B(c2098c4, 2);
                c25613qMo31819i.mo31830t(objMo31795A6);
            } else {
                objMo31795A6 = new C4345B(c2098c4, 2);
                c25613qMo31819i.mo31830t(objMo31795A6);
            }
            c25613qMo31819i.m31917Y(false);
            m9046a(interfaceC21222a9, artwork, interfaceC21222a10, interfaceC21222a11, interfaceC21222a12, (InterfaceC21222a) objMo31795A6, 0.0f, 0, 6, c25613qMo31819i, (i12 & 112) | 100663680, 192);
            z15 = z12;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ua.T
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    boolean z16 = z15;
                    C6698X.m9048c(firstColor, artwork, z16, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m9049d(C19102g c19102g, int i10, Bitmap.Config config, int i11, long j10, AbstractC18775c abstractC18775c) {
        C6704b0 c6704b0;
        if (abstractC18775c instanceof C6704b0) {
            c6704b0 = (C6704b0) abstractC18775c;
            int i12 = c6704b0.f22706f;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c6704b0.f22706f = i12 - Integer.MIN_VALUE;
            } else {
                c6704b0 = new C6704b0(abstractC18775c);
            }
        } else {
            c6704b0 = new C6704b0(abstractC18775c);
        }
        Object objMo10205b = c6704b0.f22705e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i13 = c6704b0.f22706f;
        if (i13 == 0) {
            C8541r.m11034b(objMo10205b);
            InterfaceC7668g interfaceC7668gM16014a = C11828f.m16014a();
            c6704b0.f22703c = config;
            c6704b0.f22701a = i10;
            c6704b0.f22702b = i11;
            c6704b0.f22704d = j10;
            c6704b0.f22706f = 1;
            objMo10205b = interfaceC7668gM16014a.mo10205b(c19102g, c6704b0);
            if (objMo10205b == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = c6704b0.f22704d;
            i11 = c6704b0.f22702b;
            i10 = c6704b0.f22701a;
            config = c6704b0.f22703c;
            C8541r.m11034b(objMo10205b);
        }
        Drawable drawableMo25307a = ((AbstractC19103h) objMo10205b).mo25307a();
        if (drawableMo25307a == null) {
            drawableMo25307a = new ColorDrawable(C1255m.m2187L(j10));
        }
        int i14 = i10 / i11;
        return C21041b.m27805a(drawableMo25307a, Math.max(1, i14), Math.max(1, i14), config);
    }
}
