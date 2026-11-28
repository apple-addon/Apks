package com.apple.android.music.player2;

import ai.C8541r;
import android.graphics.Typeface;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p238L4.C3460b;
import p292Nj.InterfaceC4052G;
import p355Qj.C4863f0;
import p355Qj.InterfaceC4864g;
import p568bc.C9922g;
import p568bc.C9924i;
import p568bc.C9939x;
import p757m1.C20535o;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p829q8.AbstractC21971G;

/* JADX INFO: renamed from: com.apple.android.music.player2.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player2.FullScreenVideoActivity$setupListeners$5", m24904f = "FullScreenVideoActivity.kt", m24905l = {C13449BR.sideImage}, m24906m = "invokeSuspend")
public final class C13963f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f48683a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FullScreenVideoActivity f48684b;

    /* JADX INFO: renamed from: com.apple.android.music.player2.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player2.FullScreenVideoActivity$setupListeners$5$1", m24904f = "FullScreenVideoActivity.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21238q<C13953a, Locale, Continuation<? super Pair<? extends C13953a, ? extends Locale>>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ C13953a f48685a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Locale f48686b;

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(C13953a c13953a, Locale locale, Continuation<? super Pair<? extends C13953a, ? extends Locale>> continuation) {
            a aVar = new a(3, continuation);
            aVar.f48685a = c13953a;
            aVar.f48686b = locale;
            return aVar.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            return new Pair(this.f48685a, this.f48686b);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.f$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player2.FullScreenVideoActivity$setupListeners$5$2", m24904f = "FullScreenVideoActivity.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<Pair<? extends C13953a, ? extends Locale>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f48687a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ FullScreenVideoActivity f48688b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(FullScreenVideoActivity fullScreenVideoActivity, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f48688b = fullScreenVideoActivity;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f48688b, continuation);
            bVar.f48687a = obj;
            return bVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(Pair<? extends C13953a, ? extends Locale> pair, Continuation<? super Unit> continuation) {
            return ((b) create(pair, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0068  */
        /* JADX WARN: Code duplicated, block: B:33:0x0073 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:34:0x0075  */
        /* JADX WARN: Code duplicated, block: B:35:0x007a  */
        /* JADX WARN: Code duplicated, block: B:38:0x0087  */
        /* JADX WARN: Code duplicated, block: B:39:0x0089  */
        /* JADX WARN: Code duplicated, block: B:45:0x0094 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:46:0x0096  */
        /* JADX WARN: Code duplicated, block: B:47:0x009b  */
        /* JADX WARN: Code duplicated, block: B:50:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:56:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:59:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:60:0x00da  */
        /* JADX WARN: Code duplicated, block: B:63:0x00e0  */
        /* JADX WARN: Code duplicated, block: B:65:0x00ec  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            int iM2187L;
            int i10;
            int i11;
            String language;
            int i12;
            String language2;
            Typeface typefaceM24821b;
            float f10;
            AbstractC21971G abstractC21971G;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            Pair pair = (Pair) this.f48687a;
            C13953a c13953a = (C13953a) pair.component1();
            Locale locale = (Locale) pair.component2();
            FullScreenVideoActivity fullScreenVideoActivity = this.f48688b;
            AbstractC21971G abstractC21971G2 = fullScreenVideoActivity.f48501j0;
            if (abstractC21971G2 == null) {
                C19981l.m26531m("binding");
                throw null;
            }
            C20535o c20535o = ExtensionsKt.f52459a;
            int iM2187L2 = (c13953a == null || !c13953a.f48643b) ? C1255m.m2187L(C9924i.f36358a.f36216z) : c13953a.f48642a;
            int i13 = 0;
            if (c13953a == null || !c13953a.f48645d) {
                if (C19981l.m26521c(locale != null ? locale.getLanguage() : null, Locale.JAPANESE.getLanguage())) {
                    i10 = 0;
                } else {
                    iM2187L = C1255m.m2187L(C9924i.f36358a.f36177Q);
                }
                if (c13953a == null && c13953a.f48651j) {
                    i11 = c13953a.f48650i;
                } else {
                    i11 = 0;
                }
                if (c13953a == null && c13953a.f48647f) {
                    i12 = c13953a.f48646e;
                } else {
                    if (locale != null) {
                        language = locale.getLanguage();
                    } else {
                        language = null;
                    }
                    if (C19981l.m26521c(language, Locale.JAPANESE.getLanguage())) {
                        i12 = 1;
                    } else {
                        i12 = 0;
                    }
                }
                if (c13953a == null && c13953a.f48649h) {
                    i13 = c13953a.f48648g;
                } else {
                    if (locale != null) {
                        language2 = locale.getLanguage();
                    } else {
                        language2 = null;
                    }
                    if (C19981l.m26521c(language2, Locale.JAPANESE.getLanguage())) {
                        i13 = -16777216;
                    }
                }
                int i14 = i13;
                if (c13953a != null || (typefaceM24821b = c13953a.f48652k) == null) {
                    C9922g c9922g = (C9922g) C9939x.f36419a.invoke(Boolean.FALSE);
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    typefaceM24821b = c9922g.f36258l.m24821b(AppleMusicApplication.C10541a.m15193a());
                }
                abstractC21971G2.f71673Z.setStyle(new C3460b(iM2187L2, i10, i11, i12, i14, typefaceM24821b));
                if (c13953a != null) {
                    f10 = c13953a.f48653l;
                } else {
                    f10 = 1.0f;
                }
                abstractC21971G = fullScreenVideoActivity.f48501j0;
                if (abstractC21971G != null) {
                    abstractC21971G.f71673Z.setFractionalTextSize(f10 * 0.0533f);
                    return Unit.f64582a;
                }
                C19981l.m26531m("binding");
                throw null;
            }
            iM2187L = c13953a.f48644c;
            i10 = iM2187L;
            if (c13953a == null) {
                i11 = 0;
            } else {
                i11 = 0;
            }
            if (c13953a == null) {
                if (locale != null) {
                    language = locale.getLanguage();
                } else {
                    language = null;
                }
                if (C19981l.m26521c(language, Locale.JAPANESE.getLanguage())) {
                    i12 = 1;
                } else {
                    i12 = 0;
                }
            } else {
                if (locale != null) {
                    language = locale.getLanguage();
                } else {
                    language = null;
                }
                if (C19981l.m26521c(language, Locale.JAPANESE.getLanguage())) {
                    i12 = 1;
                } else {
                    i12 = 0;
                }
            }
            if (c13953a == null) {
                if (locale != null) {
                    language2 = locale.getLanguage();
                } else {
                    language2 = null;
                }
                if (C19981l.m26521c(language2, Locale.JAPANESE.getLanguage())) {
                    i13 = -16777216;
                }
            } else {
                if (locale != null) {
                    language2 = locale.getLanguage();
                } else {
                    language2 = null;
                }
                if (C19981l.m26521c(language2, Locale.JAPANESE.getLanguage())) {
                    i13 = -16777216;
                }
            }
            int i15 = i13;
            if (c13953a != null) {
                C9922g c9922g2 = (C9922g) C9939x.f36419a.invoke(Boolean.FALSE);
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                typefaceM24821b = c9922g2.f36258l.m24821b(AppleMusicApplication.C10541a.m15193a());
            } else {
                C9922g c9922g3 = (C9922g) C9939x.f36419a.invoke(Boolean.FALSE);
                AppleMusicApplication appleMusicApplication3 = AppleMusicApplication.f38470Q;
                typefaceM24821b = c9922g3.f36258l.m24821b(AppleMusicApplication.C10541a.m15193a());
            }
            abstractC21971G2.f71673Z.setStyle(new C3460b(iM2187L2, i10, i11, i12, i15, typefaceM24821b));
            if (c13953a != null) {
                f10 = c13953a.f48653l;
            } else {
                f10 = 1.0f;
            }
            abstractC21971G = fullScreenVideoActivity.f48501j0;
            if (abstractC21971G != null) {
                abstractC21971G.f71673Z.setFractionalTextSize(f10 * 0.0533f);
                return Unit.f64582a;
            }
            C19981l.m26531m("binding");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13963f(FullScreenVideoActivity fullScreenVideoActivity, Continuation<? super C13963f> continuation) {
        super(2, continuation);
        this.f48684b = fullScreenVideoActivity;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13963f(this.f48684b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13963f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f48683a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            int i11 = FullScreenVideoActivity.f48494n0;
            FullScreenVideoActivity fullScreenVideoActivity = this.f48684b;
            C4863f0 c4863f0 = new C4863f0(fullScreenVideoActivity.m17534U().getSelectedSubtitleStyle(), (InterfaceC4864g) fullScreenVideoActivity.f48503l0.getValue(), new a(3, null));
            b bVar = new b(fullScreenVideoActivity, null);
            this.f48683a = 1;
            if (C12947Q0.m16681k(c4863f0, bVar, this) == enumC18475a) {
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
