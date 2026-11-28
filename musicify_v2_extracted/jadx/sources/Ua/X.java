package Ua;

import I.C1231c;
import I.C1235e;
import I.C1251m;
import I.C1255o;
import I.EnumC1242h0;
import I.R0;
import S.C2062f1;
import S.C2076l;
import S.M0;
import Ta.C2376a;
import Ta.C2393s;
import Ta.EnumC2378c;
import V0.C2558y;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.animation.LinearInterpolator;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.g0;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.EnumC3971v0;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p506z0.T f22387a = new p506z0.T(new N(0));

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.a<C2558y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f22388a = new a();

        @Override // p308oi.a
        public final C2558y invoke() {
            return new C2558y(C2558y.f23310h);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.background.PlaylistEditBackgroundKt$PlaylistEditBackground$1$1", f = "PlaylistEditBackground.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f22389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f22390b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f22391c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C1231c<Float, C1255o> f22392d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ C1231c<Float, C1255o> f22393e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ C1231c<Float, C1255o> f22394f;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f22395a;

            static {
                int[] iArr = new int[EnumC2378c.values().length];
                try {
                    iArr[EnumC2378c.RUNNING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC2378c.STOPPED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f22395a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC7000t0 interfaceC7000t0, boolean z10, C1231c c1231c, C1231c c1231c2, C1231c c1231c3, Continuation continuation) {
            super(2, continuation);
            this.f22390b = interfaceC7000t0;
            this.f22391c = z10;
            this.f22392d = c1231c;
            this.f22393e = c1231c2;
            this.f22394f = c1231c3;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f22390b, this.f22391c, this.f22392d, this.f22393e, this.f22394f, continuation);
            bVar.f22389a = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            Nj.G g10 = (Nj.G) this.f22389a;
            InterfaceC7000t0 interfaceC7000t0 = this.f22390b;
            Objects.toString(((C2376a) interfaceC7000t0.getValue()).f21257b);
            if (this.f22391c) {
                int i10 = a.f22395a[((C2376a) interfaceC7000t0.getValue()).f21257b.ordinal()];
                C1231c<Float, C1255o> translationYAnimatable = this.f22394f;
                C1231c<Float, C1255o> rotationAnimatable = this.f22393e;
                C1231c<Float, C1255o> scaleAnimatable = this.f22392d;
                if (i10 == 1) {
                    p506z0.T t9 = X.f22387a;
                    kotlin.jvm.internal.l.g(g10, "<this>");
                    kotlin.jvm.internal.l.g(scaleAnimatable, "scaleAnimatable");
                    kotlin.jvm.internal.l.g(rotationAnimatable, "rotationAnimatable");
                    kotlin.jvm.internal.l.g(translationYAnimatable, "translationYAnimatable");
                    I.C c10 = I.D.f6597d;
                    R0 r0F = C1251m.f(75000, 0, c10, 2);
                    EnumC1242h0 enumC1242h0 = EnumC1242h0.Reverse;
                    L0.a.o(scaleAnimatable, 1.2f, C1251m.a(r0F, enumC1242h0, 4), g10);
                    int i11 = (int) (75000 / 1.6f);
                    L0.a.o(translationYAnimatable, com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATING == null ? 1.0f : -1.0f, C1251m.a(C1251m.f(i11, 0, I.D.f6596c, 2), enumC1242h0, 4), g10);
                    L0.a.o(rotationAnimatable, 360.0f, C1251m.a(C1251m.f(i11, 0, c10, 2), enumC1242h0, 4), g10);
                } else {
                    if (i10 != 2) {
                        throw new p020ai.n();
                    }
                    p506z0.T t10 = X.f22387a;
                    kotlin.jvm.internal.l.g(g10, "<this>");
                    kotlin.jvm.internal.l.g(scaleAnimatable, "scaleAnimatable");
                    kotlin.jvm.internal.l.g(rotationAnimatable, "rotationAnimatable");
                    kotlin.jvm.internal.l.g(translationYAnimatable, "translationYAnimatable");
                    L0.a.p(scaleAnimatable, scaleAnimatable.d().floatValue(), g10);
                    L0.a.p(translationYAnimatable, translationYAnimatable.d().floatValue(), g10);
                    L0.a.p(rotationAnimatable, rotationAnimatable.d().floatValue(), g10);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.a<C2558y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<C2558y> f22396a;

        public c(p308oi.a<C2558y> aVar) {
            this.f22396a = aVar;
        }

        @Override // p308oi.a
        public final C2558y invoke() {
            p308oi.a<C2558y> aVar = this.f22396a;
            return new C2558y(C2558y.c(aVar.invoke().f23313a, C2558y.f23310h) ? C2558y.f23305c : aVar.invoke().f23313a);
        }
    }

    public static final void a(final p308oi.a<C2558y> color, final p308oi.a<Bitmap> artwork, final p308oi.a<Float> blackScrimAlpha, final p308oi.a<Float> rotation, final p308oi.a<Float> scale, final p308oi.a<Float> translationY, float f10, int i10, int i11, InterfaceC6988n interfaceC6988n, final int i12, final int i13) {
        int i14;
        float f11;
        final int i15;
        int i16;
        C6994q c6994q;
        final int i17;
        final float f12;
        final int i18;
        kotlin.jvm.internal.l.g(color, "color");
        kotlin.jvm.internal.l.g(artwork, "artwork");
        kotlin.jvm.internal.l.g(blackScrimAlpha, "blackScrimAlpha");
        kotlin.jvm.internal.l.g(rotation, "rotation");
        kotlin.jvm.internal.l.g(scale, "scale");
        kotlin.jvm.internal.l.g(translationY, "translationY");
        C6994q c6994qI = interfaceC6988n.i(-1627946706);
        if ((i12 & 6) == 0) {
            i14 = (c6994qI.C(color) ? 4 : 2) | i12;
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= c6994qI.C(artwork) ? 32 : 16;
        }
        if ((i12 & BR.showDescription) == 0) {
            i14 |= c6994qI.C(blackScrimAlpha) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i14 |= c6994qI.C(rotation) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i12 & 24576) == 0) {
            i14 |= c6994qI.C(scale) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i12) == 0) {
            i14 |= c6994qI.C(translationY) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i19 = i13 & 64;
        if (i19 != 0) {
            i14 |= 1572864;
            f11 = f10;
        } else {
            f11 = f10;
            if ((i12 & 1572864) == 0) {
                i14 |= c6994qI.d(f11) ? 1048576 : 524288;
            }
        }
        int i20 = i13 & 256;
        if (i20 != 0) {
            i14 |= 100663296;
            i15 = i11;
        } else {
            i15 = i11;
            if ((i12 & 100663296) == 0) {
                i14 |= c6994qI.e(i15) ? 67108864 : 33554432;
            }
        }
        if ((i14 & 34153619) == 34153618 && c6994qI.j()) {
            c6994qI.I();
            i18 = i10;
            i17 = i15;
            c6994q = c6994qI;
            f12 = f11;
        } else {
            final float f13 = i19 != 0 ? 2.5f : f11;
            if (i20 != 0) {
                i15 = 25;
            }
            g0 g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            final InterfaceC7000t0 interfaceC7000t0C = C4.f.c(((PlaylistEditViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(PlaylistEditViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI)).getCpuLoadState(), c6994qI);
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarD = C2062f1.d(aVar, 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarD, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
            O0.i iVarD2 = C2062f1.d(aVar, 1.0f);
            c6994qI.P(2024862585);
            int i21 = 3670016 & i14;
            int i22 = 234881024 & i14;
            boolean zO = (i21 == 1048576) | c6994qI.O(interfaceC7000t0C) | (i22 == 67108864);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new p308oi.l() { // from class: Ua.W
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        Context context = (Context) obj;
                        kotlin.jvm.internal.l.g(context, "context");
                        L l = new L(context);
                        l.setLayerType(2, null);
                        l.a(f13);
                        EnumC2454e enumC2454e = (EnumC2454e) interfaceC7000t0C.getValue();
                        kotlin.jvm.internal.l.g(enumC2454e, "<set-?>");
                        l.f22325T = enumC2454e;
                        int i23 = l.f22330a0;
                        int i24 = i15;
                        if (i23 != i24) {
                            l.f22330a0 = i24;
                            l.invalidate();
                        }
                        return l;
                    }
                };
                c6994qI.t(objA);
            }
            p308oi.l lVar = (p308oi.l) objA;
            c6994qI.Y(false);
            c6994qI.P(2024873564);
            boolean zO2 = (i21 == 1048576) | ((i14 & 14) == 4) | ((i14 & 112) == 32) | ((57344 & i14) == 16384) | ((i14 & 7168) == 2048) | ((458752 & i14) == 131072) | c6994qI.O(interfaceC7000t0C) | ((i14 & 896) == 256) | (i22 == 67108864);
            Object objA2 = c6994qI.A();
            if (zO2 || objA2 == c0912a) {
                final float f14 = f13;
                final int i23 = i15;
                p308oi.l lVar2 = new p308oi.l() { // from class: Ua.O
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        final L view = (L) obj;
                        kotlin.jvm.internal.l.g(view, "view");
                        int iL = F3.m.L(((C2558y) color.invoke()).f23313a);
                        int i24 = view.f22321H;
                        if (i24 != iL) {
                            view.f22322L = i24;
                            view.f22321H = iL;
                            ValueAnimator valueAnimator = view.f22324Q;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            view.f22323M = 0.0f;
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            valueAnimatorOfFloat.setDuration(250L);
                            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Ua.J
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator animation) {
                                    kotlin.jvm.internal.l.g(animation, "animation");
                                    Object animatedValue = animation.getAnimatedValue();
                                    kotlin.jvm.internal.l.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                    view.f22323M = ((Float) animatedValue).floatValue();
                                }
                            });
                            valueAnimatorOfFloat.start();
                            view.f22324Q = valueAnimatorOfFloat;
                            view.invalidate();
                        }
                        Bitmap bitmap = (Bitmap) artwork.invoke();
                        if (!kotlin.jvm.internal.l.c(view.f22329a, bitmap)) {
                            view.l = view.f22345j;
                            view.f22345j = null;
                            view.f22346k = view.f22343h;
                            view.f22329a = bitmap;
                            view.f22343h = null;
                            view.f22326U = 0;
                            view.f22325T = EnumC2454e.FULL;
                            view.f22327V = EnumC3971v0.a();
                            ValueAnimator valueAnimator2 = view.f22348y;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            if (view.f22346k == null || bitmap == null) {
                                view.f22347x = 1.0f;
                            } else {
                                view.f22347x = 0.0f;
                                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                valueAnimatorOfFloat2.setDuration(250L);
                                valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                                valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Ua.K
                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public final void onAnimationUpdate(ValueAnimator animation) {
                                        kotlin.jvm.internal.l.g(animation, "animation");
                                        Object animatedValue = animation.getAnimatedValue();
                                        kotlin.jvm.internal.l.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                        view.f22347x = ((Float) animatedValue).floatValue();
                                    }
                                });
                                valueAnimatorOfFloat2.addListener(new M(view));
                                valueAnimatorOfFloat2.start();
                                view.f22348y = valueAnimatorOfFloat2;
                            }
                        }
                        view.invalidate();
                        float fFloatValue = ((Number) scale.invoke()).floatValue();
                        if (view.f22333c != fFloatValue) {
                            view.f22333c = fFloatValue;
                        }
                        view.setRotation(((Number) rotation.invoke()).floatValue());
                        view.setTranslationY(((Number) translationY.invoke()).floatValue());
                        view.a(f14);
                        EnumC2454e enumC2454e = (EnumC2454e) interfaceC7000t0C.getValue();
                        kotlin.jvm.internal.l.g(enumC2454e, "<set-?>");
                        view.f22325T = enumC2454e;
                        float fFloatValue2 = ((Number) blackScrimAlpha.invoke()).floatValue();
                        if (view.f22328W != fFloatValue2) {
                            view.f22328W = fFloatValue2;
                            view.invalidate();
                        }
                        int i25 = view.f22330a0;
                        int i26 = i23;
                        if (i25 != i26) {
                            view.f22330a0 = i26;
                            view.invalidate();
                        }
                        return Unit.f62964a;
                    }
                };
                i16 = i23;
                f13 = f14;
                c6994qI.t(lVar2);
                objA2 = lVar2;
            } else {
                i16 = i15;
            }
            c6994qI.Y(false);
            c6994q = c6994qI;
            R1.e.b(lVar, iVarD2, (p308oi.l) objA2, c6994q, 48, 0);
            c6994q.Y(true);
            i17 = i16;
            f12 = f13;
            i18 = 24;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Ua.P
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i12 | 1);
                    int i24 = i17;
                    X.a(color, artwork, blackScrimAlpha, rotation, scale, translationY, f12, i18, i24, (InterfaceC6988n) obj, iM, i13);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(p308oi.a artworkUrl, p308oi.a firstColor, H0.h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        Object y10;
        InterfaceC7000t0 interfaceC7000t0;
        H0.h hVar2;
        kotlin.jvm.internal.l.g(artworkUrl, "artworkUrl");
        kotlin.jvm.internal.l.g(firstColor, "firstColor");
        C6994q c6994qI = interfaceC6988n.i(1764169487);
        int i11 = i10 | (c6994qI.C(artworkUrl) ? 4 : 2) | (c6994qI.C(firstColor) ? 32 : 16);
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            hVar2 = hVar;
        } else {
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            int iMax = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
            c6994qI.P(1255679266);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C4.f.h(p292o2.b.b(new ColorDrawable(F3.m.L(((C2558y) firstColor.invoke()).f23313a)), iMax, iMax, 4));
                c6994qI.t(objA);
            }
            InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objA;
            c6994qI.Y(false);
            Object objInvoke = artworkUrl.invoke();
            c6994qI.P(1255684255);
            boolean zC = ((i11 & 112) == 32) | ((i11 & 14) == 4) | c6994qI.C(context) | c6994qI.e(iMax);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                interfaceC7000t0 = interfaceC7000t1;
                y10 = new Y(context, artworkUrl, iMax, firstColor, interfaceC7000t0, null);
                c6994qI.t(y10);
            } else {
                y10 = objA2;
                interfaceC7000t0 = interfaceC7000t1;
            }
            c6994qI.Y(false);
            p506z0.V.g(objInvoke, (p308oi.p) y10, c6994qI);
            Unit unit = Unit.f62964a;
            c6994qI.P(1255716679);
            Object objA3 = c6994qI.A();
            if (objA3 == c0912a) {
                objA3 = new M0(interfaceC7000t0, 3);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            p506z0.V.c(unit, (p308oi.l) objA3, c6994qI);
            c6994qI.P(1255722862);
            Object objA4 = c6994qI.A();
            if (objA4 == c0912a) {
                objA4 = new U(interfaceC7000t0, 0);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            hVar2 = hVar;
            p506z0.F.a(f22387a.b(new C2452c(artworkUrl, firstColor, (p308oi.a) objA4)), H0.i.c(-950727729, true, new Z(hVar2), c6994qI), c6994qI, 56);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new V(artworkUrl, firstColor, hVar2, i10, 0);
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
    public static final void c(final p308oi.a<C2558y> firstColor, final p308oi.a<Bitmap> artwork, boolean z10, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        boolean z11;
        boolean z12;
        InterfaceC7000t0 interfaceC7000t0C;
        Object objA;
        InterfaceC6988n.a.C0912a c0912a;
        C1231c c1231c;
        Object objD;
        C1231c c1231c2;
        Object objD2;
        C1231c c1231c3;
        boolean z13;
        boolean zC;
        Object objA2;
        C1231c c1231c4;
        boolean z14;
        Object objA3;
        Object objD3;
        boolean zC2;
        Object objA4;
        boolean zC3;
        Object objA5;
        boolean zC4;
        Object objA6;
        final boolean z15;
        S0 s0A0;
        kotlin.jvm.internal.l.g(firstColor, "firstColor");
        kotlin.jvm.internal.l.g(artwork, "artwork");
        C6994q c6994qI = interfaceC6988n.i(1486136703);
        int i12 = (c6994qI.C(firstColor) ? 4 : 2) | i10 | (c6994qI.C(artwork) ? 32 : 16);
        int i13 = i11 & 4;
        if (i13 == 0) {
            if ((i10 & BR.showDescription) == 0) {
                z11 = z10;
                i12 |= c6994qI.c(z11) ? 256 : 128;
            }
            if ((i12 & BR.forceLyricsButtonEnabled) == 146 || !c6994qI.j()) {
                if (i13 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                C2393s.f21386a.getClass();
                interfaceC7000t0C = C4.f.c(C2393s.f21393h, c6994qI);
                c6994qI.P(-1403940844);
                objA = c6994qI.A();
                c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    objA = C1235e.a(1.0f);
                    c6994qI.t(objA);
                }
                c1231c = (C1231c) objA;
                objD = J3.C.d(-1403939340, c6994qI, false);
                if (objD == c0912a) {
                    objD = C1235e.a(0.0f);
                    c6994qI.t(objD);
                }
                c1231c2 = (C1231c) objD;
                objD2 = J3.C.d(-1403937708, c6994qI, false);
                if (objD2 == c0912a) {
                    objD2 = C1235e.a(0.0f);
                    c6994qI.t(objD2);
                }
                c1231c3 = (C1231c) objD2;
                c6994qI.Y(false);
                Boolean boolValueOf = Boolean.valueOf(z12);
                EnumC2378c enumC2378c = ((C2376a) interfaceC7000t0C.getValue()).f21257b;
                c6994qI.P(-1403933691);
                boolean zO = c6994qI.O(interfaceC7000t0C);
                if ((i12 & 896) == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zC = zO | z13 | c6994qI.C(c1231c) | c6994qI.C(c1231c2) | c6994qI.C(c1231c3);
                objA2 = c6994qI.A();
                if (!zC || objA2 == c0912a) {
                    b bVar = new b(interfaceC7000t0C, z12, c1231c, c1231c2, c1231c3, null);
                    c1231c4 = c1231c3;
                    c6994qI.t(bVar);
                    objA2 = bVar;
                } else {
                    c1231c4 = c1231c3;
                }
                c6994qI.Y(false);
                p506z0.V.f(boolValueOf, enumC2378c, (p308oi.p) objA2, c6994qI);
                c6994qI.P(-1403905184);
                if ((i12 & 14) == 4) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objA3 = c6994qI.A();
                if (z14 || objA3 == c0912a) {
                    objA3 = new c(firstColor);
                    c6994qI.t(objA3);
                }
                p308oi.a aVar = (p308oi.a) objA3;
                objD3 = J3.C.d(-1403897380, c6994qI, false);
                if (objD3 == c0912a) {
                    objD3 = new S(0);
                    c6994qI.t(objD3);
                }
                p308oi.a aVar2 = (p308oi.a) objD3;
                c6994qI.Y(false);
                c6994qI.P(-1403901429);
                zC2 = c6994qI.C(c1231c2);
                objA4 = c6994qI.A();
                if (zC2 || objA4 == c0912a) {
                    objA4 = new O4.z(c1231c2, 2);
                    c6994qI.t(objA4);
                }
                p308oi.a aVar3 = (p308oi.a) objA4;
                c6994qI.Y(false);
                c6994qI.P(-1403900280);
                zC3 = c6994qI.C(c1231c);
                objA5 = c6994qI.A();
                if (zC3 || objA5 == c0912a) {
                    objA5 = new O4.A(c1231c, 1);
                    c6994qI.t(objA5);
                }
                p308oi.a aVar4 = (p308oi.a) objA5;
                c6994qI.Y(false);
                c6994qI.P(-1403898993);
                zC4 = c6994qI.C(c1231c4);
                objA6 = c6994qI.A();
                if (zC4 || objA6 == c0912a) {
                    objA6 = new O4.B(c1231c4, 2);
                    c6994qI.t(objA6);
                }
                c6994qI.Y(false);
                a(aVar, artwork, aVar2, aVar3, aVar4, (p308oi.a) objA6, 0.0f, 0, 6, c6994qI, (i12 & 112) | 100663680, 192);
                z15 = z12;
            } else {
                c6994qI.I();
                z15 = z11;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Ua.T
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        boolean z16 = z15;
                        X.c(firstColor, artwork, z16, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= BR.showDescription;
        z11 = z10;
        if ((i12 & BR.forceLyricsButtonEnabled) == 146) {
            if (i13 != 0) {
                z12 = true;
            } else {
                z12 = z11;
            }
            C2393s.f21386a.getClass();
            interfaceC7000t0C = C4.f.c(C2393s.f21393h, c6994qI);
            c6994qI.P(-1403940844);
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C1235e.a(1.0f);
                c6994qI.t(objA);
            }
            c1231c = (C1231c) objA;
            objD = J3.C.d(-1403939340, c6994qI, false);
            if (objD == c0912a) {
                objD = C1235e.a(0.0f);
                c6994qI.t(objD);
            }
            c1231c2 = (C1231c) objD;
            objD2 = J3.C.d(-1403937708, c6994qI, false);
            if (objD2 == c0912a) {
                objD2 = C1235e.a(0.0f);
                c6994qI.t(objD2);
            }
            c1231c3 = (C1231c) objD2;
            c6994qI.Y(false);
            Boolean boolValueOf2 = Boolean.valueOf(z12);
            EnumC2378c enumC2378c2 = ((C2376a) interfaceC7000t0C.getValue()).f21257b;
            c6994qI.P(-1403933691);
            boolean zO2 = c6994qI.O(interfaceC7000t0C);
            if ((i12 & 896) == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            zC = zO2 | z13 | c6994qI.C(c1231c) | c6994qI.C(c1231c2) | c6994qI.C(c1231c3);
            objA2 = c6994qI.A();
            if (zC) {
                b bVar2 = new b(interfaceC7000t0C, z12, c1231c, c1231c2, c1231c3, null);
                c1231c4 = c1231c3;
                c6994qI.t(bVar2);
                objA2 = bVar2;
            } else {
                b bVar3 = new b(interfaceC7000t0C, z12, c1231c, c1231c2, c1231c3, null);
                c1231c4 = c1231c3;
                c6994qI.t(bVar3);
                objA2 = bVar3;
            }
            c6994qI.Y(false);
            p506z0.V.f(boolValueOf2, enumC2378c2, (p308oi.p) objA2, c6994qI);
            c6994qI.P(-1403905184);
            if ((i12 & 14) == 4) {
                z14 = true;
            } else {
                z14 = false;
            }
            objA3 = c6994qI.A();
            if (z14) {
                objA3 = new c(firstColor);
                c6994qI.t(objA3);
            } else {
                objA3 = new c(firstColor);
                c6994qI.t(objA3);
            }
            p308oi.a aVar5 = (p308oi.a) objA3;
            objD3 = J3.C.d(-1403897380, c6994qI, false);
            if (objD3 == c0912a) {
                objD3 = new S(0);
                c6994qI.t(objD3);
            }
            p308oi.a aVar6 = (p308oi.a) objD3;
            c6994qI.Y(false);
            c6994qI.P(-1403901429);
            zC2 = c6994qI.C(c1231c2);
            objA4 = c6994qI.A();
            if (zC2) {
                objA4 = new O4.z(c1231c2, 2);
                c6994qI.t(objA4);
            } else {
                objA4 = new O4.z(c1231c2, 2);
                c6994qI.t(objA4);
            }
            p308oi.a aVar7 = (p308oi.a) objA4;
            c6994qI.Y(false);
            c6994qI.P(-1403900280);
            zC3 = c6994qI.C(c1231c);
            objA5 = c6994qI.A();
            if (zC3) {
                objA5 = new O4.A(c1231c, 1);
                c6994qI.t(objA5);
            } else {
                objA5 = new O4.A(c1231c, 1);
                c6994qI.t(objA5);
            }
            p308oi.a aVar8 = (p308oi.a) objA5;
            c6994qI.Y(false);
            c6994qI.P(-1403898993);
            zC4 = c6994qI.C(c1231c4);
            objA6 = c6994qI.A();
            if (zC4) {
                objA6 = new O4.B(c1231c4, 2);
                c6994qI.t(objA6);
            } else {
                objA6 = new O4.B(c1231c4, 2);
                c6994qI.t(objA6);
            }
            c6994qI.Y(false);
            a(aVar5, artwork, aVar6, aVar7, aVar8, (p308oi.a) objA6, 0.0f, 0, 6, c6994qI, (i12 & 112) | 100663680, 192);
            z15 = z12;
        } else {
            if (i13 != 0) {
                z12 = true;
            } else {
                z12 = z11;
            }
            C2393s.f21386a.getClass();
            interfaceC7000t0C = C4.f.c(C2393s.f21393h, c6994qI);
            c6994qI.P(-1403940844);
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C1235e.a(1.0f);
                c6994qI.t(objA);
            }
            c1231c = (C1231c) objA;
            objD = J3.C.d(-1403939340, c6994qI, false);
            if (objD == c0912a) {
                objD = C1235e.a(0.0f);
                c6994qI.t(objD);
            }
            c1231c2 = (C1231c) objD;
            objD2 = J3.C.d(-1403937708, c6994qI, false);
            if (objD2 == c0912a) {
                objD2 = C1235e.a(0.0f);
                c6994qI.t(objD2);
            }
            c1231c3 = (C1231c) objD2;
            c6994qI.Y(false);
            Boolean boolValueOf3 = Boolean.valueOf(z12);
            EnumC2378c enumC2378c3 = ((C2376a) interfaceC7000t0C.getValue()).f21257b;
            c6994qI.P(-1403933691);
            boolean zO3 = c6994qI.O(interfaceC7000t0C);
            if ((i12 & 896) == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            zC = zO3 | z13 | c6994qI.C(c1231c) | c6994qI.C(c1231c2) | c6994qI.C(c1231c3);
            objA2 = c6994qI.A();
            if (zC) {
                b bVar4 = new b(interfaceC7000t0C, z12, c1231c, c1231c2, c1231c3, null);
                c1231c4 = c1231c3;
                c6994qI.t(bVar4);
                objA2 = bVar4;
            } else {
                b bVar5 = new b(interfaceC7000t0C, z12, c1231c, c1231c2, c1231c3, null);
                c1231c4 = c1231c3;
                c6994qI.t(bVar5);
                objA2 = bVar5;
            }
            c6994qI.Y(false);
            p506z0.V.f(boolValueOf3, enumC2378c3, (p308oi.p) objA2, c6994qI);
            c6994qI.P(-1403905184);
            if ((i12 & 14) == 4) {
                z14 = true;
            } else {
                z14 = false;
            }
            objA3 = c6994qI.A();
            if (z14) {
                objA3 = new c(firstColor);
                c6994qI.t(objA3);
            } else {
                objA3 = new c(firstColor);
                c6994qI.t(objA3);
            }
            p308oi.a aVar9 = (p308oi.a) objA3;
            objD3 = J3.C.d(-1403897380, c6994qI, false);
            if (objD3 == c0912a) {
                objD3 = new S(0);
                c6994qI.t(objD3);
            }
            p308oi.a aVar10 = (p308oi.a) objD3;
            c6994qI.Y(false);
            c6994qI.P(-1403901429);
            zC2 = c6994qI.C(c1231c2);
            objA4 = c6994qI.A();
            if (zC2) {
                objA4 = new O4.z(c1231c2, 2);
                c6994qI.t(objA4);
            } else {
                objA4 = new O4.z(c1231c2, 2);
                c6994qI.t(objA4);
            }
            p308oi.a aVar11 = (p308oi.a) objA4;
            c6994qI.Y(false);
            c6994qI.P(-1403900280);
            zC3 = c6994qI.C(c1231c);
            objA5 = c6994qI.A();
            if (zC3) {
                objA5 = new O4.A(c1231c, 1);
                c6994qI.t(objA5);
            } else {
                objA5 = new O4.A(c1231c, 1);
                c6994qI.t(objA5);
            }
            p308oi.a aVar12 = (p308oi.a) objA5;
            c6994qI.Y(false);
            c6994qI.P(-1403898993);
            zC4 = c6994qI.C(c1231c4);
            objA6 = c6994qI.A();
            if (zC4) {
                objA6 = new O4.B(c1231c4, 2);
                c6994qI.t(objA6);
            } else {
                objA6 = new O4.B(c1231c4, 2);
                c6994qI.t(objA6);
            }
            c6994qI.Y(false);
            a(aVar9, artwork, aVar10, aVar11, aVar12, (p308oi.a) objA6, 0.0f, 0, 6, c6994qI, (i12 & 112) | 100663680, 192);
            z15 = z12;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Ua.T
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    boolean z16 = z15;
                    X.c(firstColor, artwork, z16, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(p178i6.g gVar, int i10, Bitmap.Config config, int i11, long j10, p150gi.c cVar) {
        b0 b0Var;
        if (cVar instanceof b0) {
            b0Var = (b0) cVar;
            int i12 = b0Var.f22418f;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                b0Var.f22418f = i12 - Integer.MIN_VALUE;
            } else {
                b0Var = new b0(cVar);
            }
        } else {
            b0Var = new b0(cVar);
        }
        Object objB = b0Var.f22417e;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i13 = b0Var.f22418f;
        if (i13 == 0) {
            p020ai.r.b(objB);
            X5.g gVarA = com.apple.android.music.common.coil.f.a();
            b0Var.f22415c = config;
            b0Var.f22413a = i10;
            b0Var.f22414b = i11;
            b0Var.f22416d = j10;
            b0Var.f22418f = 1;
            objB = gVarA.b(gVar, b0Var);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = b0Var.f22416d;
            i11 = b0Var.f22414b;
            i10 = b0Var.f22413a;
            config = b0Var.f22415c;
            p020ai.r.b(objB);
        }
        Drawable drawableA = ((p178i6.h) objB).a();
        if (drawableA == null) {
            drawableA = new ColorDrawable(F3.m.L(j10));
        }
        int i14 = i10 / i11;
        return p292o2.b.a(drawableA, Math.max(1, i14), Math.max(1, i14), config);
    }
}
