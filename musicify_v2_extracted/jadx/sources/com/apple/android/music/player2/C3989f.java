package com.apple.android.music.player2;

import Qj.InterfaceC1832g;
import android.graphics.Typeface;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p252m1.C5461o;

/* JADX INFO: renamed from: com.apple.android.music.player2.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player2.FullScreenVideoActivity$setupListeners$5", f = "FullScreenVideoActivity.kt", l = {BR.sideImage}, m = "invokeSuspend")
public final class C3989f extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FullScreenVideoActivity f47399b;

    /* JADX INFO: renamed from: com.apple.android.music.player2.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player2.FullScreenVideoActivity$setupListeners$5$1", f = "FullScreenVideoActivity.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.q<C3980a, Locale, Continuation<? super Pair<? extends C3980a, ? extends Locale>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ C3980a f47400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Locale f47401b;

        @Override // p308oi.q
        public final Object invoke(C3980a c3980a, Locale locale, Continuation<? super Pair<? extends C3980a, ? extends Locale>> continuation) {
            a aVar = new a(3, continuation);
            aVar.f47400a = c3980a;
            aVar.f47401b = locale;
            return aVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            return new Pair(this.f47400a, this.f47401b);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.f$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player2.FullScreenVideoActivity$setupListeners$5$2", f = "FullScreenVideoActivity.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Pair<? extends C3980a, ? extends Locale>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f47402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ FullScreenVideoActivity f47403b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(FullScreenVideoActivity fullScreenVideoActivity, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f47403b = fullScreenVideoActivity;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f47403b, continuation);
            bVar.f47402a = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(Pair<? extends C3980a, ? extends Locale> pair, Continuation<? super Unit> continuation) {
            return ((b) create(pair, continuation)).invokeSuspend(Unit.f62964a);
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
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            int iL;
            int i10;
            int i11;
            String language;
            int i12;
            String language2;
            Typeface typefaceB;
            float f10;
            p338q8.G g10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            Pair pair = (Pair) this.f47402a;
            C3980a c3980a = (C3980a) pair.component1();
            Locale locale = (Locale) pair.component2();
            FullScreenVideoActivity fullScreenVideoActivity = this.f47403b;
            p338q8.G g11 = fullScreenVideoActivity.f47221j0;
            if (g11 == null) {
                kotlin.jvm.internal.l.m("binding");
                throw null;
            }
            C5461o c5461o = ExtensionsKt.f51081a;
            int iL2 = (c3980a == null || !c3980a.f47359b) ? F3.m.L(p036bc.i.f35805a.f35667z) : c3980a.f47358a;
            int i13 = 0;
            if (c3980a == null || !c3980a.f47361d) {
                if (kotlin.jvm.internal.l.c(locale != null ? locale.getLanguage() : null, Locale.JAPANESE.getLanguage())) {
                    i10 = 0;
                } else {
                    iL = F3.m.L(p036bc.i.f35805a.f35630Q);
                }
                if (c3980a == null && c3980a.f47367j) {
                    i11 = c3980a.f47366i;
                } else {
                    i11 = 0;
                }
                if (c3980a == null && c3980a.f47363f) {
                    i12 = c3980a.f47362e;
                } else {
                    if (locale != null) {
                        language = locale.getLanguage();
                    } else {
                        language = null;
                    }
                    if (kotlin.jvm.internal.l.c(language, Locale.JAPANESE.getLanguage())) {
                        i12 = 1;
                    } else {
                        i12 = 0;
                    }
                }
                if (c3980a == null && c3980a.f47365h) {
                    i13 = c3980a.f47364g;
                } else {
                    if (locale != null) {
                        language2 = locale.getLanguage();
                    } else {
                        language2 = null;
                    }
                    if (kotlin.jvm.internal.l.c(language2, Locale.JAPANESE.getLanguage())) {
                        i13 = -16777216;
                    }
                }
                int i14 = i13;
                if (c3980a != null || (typefaceB = c3980a.f47368k) == null) {
                    p036bc.g gVar = (p036bc.g) p036bc.x.f35864a.invoke(Boolean.FALSE);
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    typefaceB = gVar.l.b(AppleMusicApplication.a.a());
                }
                g11.f69965Z.setStyle(new L4.b(iL2, i10, i11, i12, i14, typefaceB));
                if (c3980a != null) {
                    f10 = c3980a.l;
                } else {
                    f10 = 1.0f;
                }
                g10 = fullScreenVideoActivity.f47221j0;
                if (g10 != null) {
                    g10.f69965Z.setFractionalTextSize(f10 * 0.0533f);
                    return Unit.f62964a;
                }
                kotlin.jvm.internal.l.m("binding");
                throw null;
            }
            iL = c3980a.f47360c;
            i10 = iL;
            if (c3980a == null) {
                i11 = 0;
            } else {
                i11 = 0;
            }
            if (c3980a == null) {
                if (locale != null) {
                    language = locale.getLanguage();
                } else {
                    language = null;
                }
                if (kotlin.jvm.internal.l.c(language, Locale.JAPANESE.getLanguage())) {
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
                if (kotlin.jvm.internal.l.c(language, Locale.JAPANESE.getLanguage())) {
                    i12 = 1;
                } else {
                    i12 = 0;
                }
            }
            if (c3980a == null) {
                if (locale != null) {
                    language2 = locale.getLanguage();
                } else {
                    language2 = null;
                }
                if (kotlin.jvm.internal.l.c(language2, Locale.JAPANESE.getLanguage())) {
                    i13 = -16777216;
                }
            } else {
                if (locale != null) {
                    language2 = locale.getLanguage();
                } else {
                    language2 = null;
                }
                if (kotlin.jvm.internal.l.c(language2, Locale.JAPANESE.getLanguage())) {
                    i13 = -16777216;
                }
            }
            int i15 = i13;
            if (c3980a != null) {
                p036bc.g gVar2 = (p036bc.g) p036bc.x.f35864a.invoke(Boolean.FALSE);
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                typefaceB = gVar2.l.b(AppleMusicApplication.a.a());
            } else {
                p036bc.g gVar3 = (p036bc.g) p036bc.x.f35864a.invoke(Boolean.FALSE);
                AppleMusicApplication appleMusicApplication3 = AppleMusicApplication.f37873Q;
                typefaceB = gVar3.l.b(AppleMusicApplication.a.a());
            }
            g11.f69965Z.setStyle(new L4.b(iL2, i10, i11, i12, i15, typefaceB));
            if (c3980a != null) {
                f10 = c3980a.l;
            } else {
                f10 = 1.0f;
            }
            g10 = fullScreenVideoActivity.f47221j0;
            if (g10 != null) {
                g10.f69965Z.setFractionalTextSize(f10 * 0.0533f);
                return Unit.f62964a;
            }
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3989f(FullScreenVideoActivity fullScreenVideoActivity, Continuation<? super C3989f> continuation) {
        super(2, continuation);
        this.f47399b = fullScreenVideoActivity;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3989f(this.f47399b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3989f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f47398a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            int i11 = FullScreenVideoActivity.f47214n0;
            FullScreenVideoActivity fullScreenVideoActivity = this.f47399b;
            Qj.f0 f0Var = new Qj.f0(fullScreenVideoActivity.U().getSelectedSubtitleStyle(), (InterfaceC1832g) fullScreenVideoActivity.f47223l0.getValue(), new a(3, null));
            b bVar = new b(fullScreenVideoActivity, null);
            this.f47398a = 1;
            if (Q0.k(f0Var, bVar, this) == aVar) {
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
