package com.apple.android.music.utils;

import ai.C8537n;
import ai.C8541r;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.TypedValue;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.MutableLiveData;
import bi.C10075n;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.navigation.NavigationIntentFragmentRequestCode;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.UserProfileImage;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0300X;
import p067D1.C0767v;
import p112F3.C1255m;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p150H.C1787a;
import p151H0.C1852h;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;
import p170I.C2081U0;
import p170I.C2097b1;
import p228Kf.C3300f;
import p293O.EnumC4150D0;
import p294O0.C4279h;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p295O1.C4299m;
import p295O1.C4303q;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p347Qb.C4777a;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.InterfaceC5555R0;
import p378S0.C5654d;
import p378S0.C5656f;
import p378S0.C5657g;
import p378S0.C5662l;
import p389Sb.C6118p2;
import p438V0.AbstractC6974U;
import p438V0.C6968N;
import p438V0.C6975V;
import p438V0.C7000k;
import p438V0.C7004m;
import p438V0.C7017y;
import p438V0.InterfaceC6963I;
import p438V0.InterfaceC6991f0;
import p478X0.C7564a;
import p478X0.InterfaceC7568e;
import p483X5.C7662a;
import p483X5.InterfaceC7668g;
import p498Y0.C7880e;
import p498Y0.C7882g;
import p498Y0.C7883h;
import p568bc.C9927l;
import p688i6.AbstractC19103h;
import p688i6.C19102g;
import p722k.AbstractC19611f;
import p746l6.C20128a;
import p746l6.InterfaceC20130c;
import p757m1.C20535o;
import p775n6.C20753b;
import p786o1.C20962H;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21390G0;
import p808p1.C21436c1;
import p808p1.C21471o0;
import p837qi.C22829a;
import p921w1.C24281v;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ExtensionsKt {

    /* JADX INFO: renamed from: a */
    public static final C20535o f52459a = new C20535o(C15490a.f52460a);

    /* JADX INFO: renamed from: com.apple.android.music.utils.ExtensionsKt$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C15490a extends C19980k implements InterfaceC21237p<Integer, Integer, Integer> {

        /* JADX INFO: renamed from: a */
        public static final C15490a f52460a = new C15490a(2, C22829a.class, "min", "min(II)I", 1);

        @Override // p803oi.InterfaceC21237p
        public final Integer invoke(Integer num, Integer num2) {
            return Integer.valueOf(Math.min(num.intValue(), num2.intValue()));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.ExtensionsKt$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C15491b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f52461a;

        static {
            int[] iArr = new int[EnumC15594w0.values().length];
            try {
                iArr[EnumC15594w0.NEW_PLAYLIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC15594w0.NEW_PLAYLIST_WITH_TRACKS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC15594w0.EXISTING_PLAYLIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC15594w0.COVER_ONLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f52461a = iArr;
            int[] iArr2 = new int[EnumC4150D0.values().length];
            try {
                iArr2[EnumC4150D0.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC4150D0.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.ExtensionsKt$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15492c implements InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, InterfaceC4280i> {

        /* JADX INFO: renamed from: a */
        public static final C15492c f52462a = new C15492c();

        @Override // p803oi.InterfaceC21238q
        public final InterfaceC4280i invoke(InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC4280i composed = interfaceC4280i;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            num.intValue();
            C19981l.m26525g(composed, "$this$composed");
            interfaceC25604n2.mo31810P(881161613);
            float f10 = ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36390v;
            C5550O0.m8152j(composed, f10, 0.0f, f10, 0.0f, 10);
            interfaceC25604n2.mo31804J();
            return composed;
        }
    }

    /* JADX INFO: renamed from: A */
    public static String m19293A(long j10) {
        return String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(C1255m.m2187L(j10))}, 1));
    }

    /* JADX INFO: renamed from: B */
    public static final float m19294B(float f10, InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(214297861);
        float fMo6312A1 = ((InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h)).mo6312A1(f10);
        interfaceC25604n.mo31804J();
        return fMo6312A1;
    }

    /* JADX INFO: renamed from: a */
    public static final void m19295a(Bundle bundle) {
        C19981l.m26525g(bundle, "<this>");
        bundle.putInt("key_enter_anim", R.anim.activity_slide_up);
        bundle.putInt("key_pop_exit_anim", R.anim.activity_slide_down);
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC4280i m19296b(InterfaceC4280i interfaceC4280i, String tag, InterfaceC25604n interfaceC25604n) {
        C19981l.m26525g(interfaceC4280i, "<this>");
        C19981l.m26525g(tag, "tag");
        interfaceC25604n.mo31810P(1497894978);
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        interfaceC25604n.mo31810P(-1580141924);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new C2097b1(5);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        InterfaceC4280i interfaceC4280iMo6436d1 = interfaceC4280i.mo6436d1(C21436c1.m28181a(C24281v.m30493b(aVar, false, (InterfaceC21233l) objMo31795A), tag));
        interfaceC25604n.mo31804J();
        return interfaceC4280iMo6436d1;
    }

    /* JADX INFO: renamed from: c */
    public static final String m19297c(String str) {
        C19981l.m26525g(str, "<this>");
        Pattern patternCompile = Pattern.compile("<[^>]*>");
        C19981l.m26524f(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(str).replaceAll("");
        C19981l.m26524f(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC4280i m19298d(InterfaceC4280i clippedShadow, final float f10, InterfaceC6991f0 shape) {
        final InterfaceC6991f0 interfaceC6991f0;
        boolean z10 = C4292f.m6471a(f10, (float) 0) > 0;
        final long j10 = C6968N.f23497a;
        C19981l.m26525g(clippedShadow, "$this$clippedShadow");
        C19981l.m26525g(shape, "shape");
        if (C4292f.m6471a(f10, 0) > 0) {
            interfaceC6991f0 = shape;
            clippedShadow = C5662l.m8257b(clippedShadow, new InterfaceC21233l() { // from class: com.apple.android.music.utils.e0
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj) {
                    C5656f drawWithCache = (C5656f) obj;
                    C19981l.m26525g(drawWithCache, "$this$drawWithCache");
                    C5654d.a aVar = drawWithCache.f19166d;
                    C19981l.m26522d(aVar);
                    final C7880e c7880eMo8266c = ((InterfaceC6963I) aVar.invoke()).mo8266c();
                    final C7000k c7000kM9449a = C7004m.m9449a();
                    AbstractC6974U abstractC6974UMo4869a = interfaceC6991f0.mo4869a(drawWithCache.f19163a.mo8250c(), drawWithCache.f19163a.getLayoutDirection(), drawWithCache);
                    C7882g.m10333b(c7880eMo8266c, abstractC6974UMo4869a);
                    C2081U0 c2081u0 = new C2081U0(4);
                    EnumC4300n layoutDirection = drawWithCache.f19163a.getLayoutDirection();
                    long jM6494b = C4299m.m6494b(drawWithCache.f19163a.mo8250c());
                    C20962H c20962h = drawWithCache.f19165c;
                    C19981l.m26522d(c20962h);
                    C7564a c7564a = c20962h.f68192a;
                    c20962h.mo10051h1(jM6494b, c7880eMo8266c, new C5657g(c2081u0, c20962h, drawWithCache, layoutDirection, c7564a.f25710b.m10020b(), c7564a.f25710b.m10021c()));
                    c7000kM9449a.mo9396t();
                    C6975V.m9370a(c7000kM9449a, abstractC6974UMo4869a);
                    final long j11 = j10;
                    final long j12 = j10;
                    final float f11 = f10;
                    return drawWithCache.m8253b(new InterfaceC21233l() { // from class: com.apple.android.music.utils.a0
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj2) {
                            C7000k c7000k = c7000kM9449a;
                            InterfaceC7568e onDrawBehind = (InterfaceC7568e) obj2;
                            C19981l.m26525g(onDrawBehind, "$this$onDrawBehind");
                            float fMo6312A1 = onDrawBehind.mo6312A1(f11);
                            C7880e c7880e = c7880eMo8266c;
                            C7883h c7883h = c7880e.f26896a;
                            if (c7883h.f26935n != fMo6312A1) {
                                c7883h.f26935n = fMo6312A1;
                                c7883h.f26924c.setElevation(fMo6312A1);
                                c7880e.f26902g = true;
                                c7880e.m10320a();
                            }
                            long j13 = c7883h.f26936o;
                            long j14 = j11;
                            if (!C7017y.m9470c(j14, j13)) {
                                c7883h.f26936o = j14;
                                c7883h.f26924c.setAmbientShadowColor(C1255m.m2187L(j14));
                            }
                            long j15 = c7883h.f26937p;
                            long j16 = j12;
                            if (!C7017y.m9470c(j16, j15)) {
                                c7883h.f26937p = j16;
                                c7883h.f26924c.setSpotShadowColor(C1255m.m2187L(j16));
                            }
                            C7564a.b bVarMo10004E1 = onDrawBehind.mo10004E1();
                            long jM10022d = bVarMo10004E1.m10022d();
                            bVarMo10004E1.m10019a().save();
                            try {
                                bVarMo10004E1.f25717a.m10031f(c7000k, 0);
                                C7882g.m10332a(onDrawBehind, c7880e);
                                return Unit.f64582a;
                            } finally {
                                C1787a.m3023i(bVarMo10004E1, jM10022d);
                            }
                        }
                    });
                }
            });
        } else {
            interfaceC6991f0 = shape;
        }
        return z10 ? C3300f.m5179f(clippedShadow, interfaceC6991f0) : clippedShadow;
    }

    /* JADX INFO: renamed from: e */
    public static final C5559T0 m19299e(InterfaceC5555R0 copy, float f10, float f11, float f12, float f13, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(copy, "$this$copy");
        interfaceC25604n.mo31810P(381572701);
        if ((i10 & 1) != 0) {
            f10 = C5550O0.m8146d(copy, (EnumC4300n) interfaceC25604n.mo31835y(C21471o0.f69657n));
        }
        if ((i10 & 2) != 0) {
            f11 = copy.mo8156d();
        }
        if ((i10 & 4) != 0) {
            f12 = C5550O0.m8145c(copy, (EnumC4300n) interfaceC25604n.mo31835y(C21471o0.f69657n));
        }
        if ((i10 & 8) != 0) {
            f13 = copy.mo8153a();
        }
        C5559T0 c5559t0 = new C5559T0(f10, f11, f12, f13);
        interfaceC25604n.mo31804J();
        return c5559t0;
    }

    /* JADX INFO: renamed from: f */
    public static final int m19300f(float f10, InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(-2021705218);
        int iMo6312A1 = (int) ((InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h)).mo6312A1(f10);
        interfaceC25604n.mo31804J();
        return iMo6312A1;
    }

    /* JADX INFO: renamed from: g */
    public static final long m19301g(InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(1669846182);
        long jMo6313B = ((InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h)).mo6313B(8);
        interfaceC25604n.mo31804J();
        return jMo6313B;
    }

    /* JADX INFO: renamed from: h */
    public static final float m19302h(float f10, InterfaceC25604n interfaceC25604n) {
        float fMo6325y1;
        interfaceC25604n.mo31810P(62161919);
        if (Build.VERSION.SDK_INT >= 34) {
            interfaceC25604n.mo31810P(879067443);
            fMo6325y1 = ((InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h)).mo6323r1(TypedValue.applyDimension(2, f10, ((Resources) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30410c)).getDisplayMetrics()));
            interfaceC25604n.mo31804J();
        } else {
            interfaceC25604n.mo31810P(879321457);
            fMo6325y1 = f10 * ((InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h)).mo6325y1();
            interfaceC25604n.mo31804J();
        }
        interfaceC25604n.mo31804J();
        return fMo6325y1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: i */
    public static final Object m19303i(UserProfile userProfile, MainActivity mainActivity, int i10, int i11, AbstractC18775c abstractC18775c) {
        C15562h0 c15562h0;
        String url;
        if (abstractC18775c instanceof C15562h0) {
            c15562h0 = (C15562h0) abstractC18775c;
            int i12 = c15562h0.f52663b;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c15562h0.f52663b = i12 - Integer.MIN_VALUE;
            } else {
                c15562h0 = new C15562h0(abstractC18775c);
            }
        } else {
            c15562h0 = new C15562h0(abstractC18775c);
        }
        Object objMo10205b = c15562h0.f52662a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i13 = c15562h0.f52663b;
        if (i13 == 0) {
            C8541r.m11034b(objMo10205b);
            UserProfileImage profileImage = userProfile.getProfileImage();
            if (profileImage == null || (url = profileImage.getUrl()) == null) {
                return null;
            }
            C19102g.a aVar = new C19102g.a(mainActivity);
            aVar.f61181c = url;
            aVar.m25314e(i10, i11);
            aVar.m25312b(false);
            aVar.f61185g = C20753b.m27344a(C10075n.m14379m0(new InterfaceC20130c[]{new C20128a()}));
            aVar.f61196r = null;
            aVar.f61195q = 0;
            C19102g c19102gM25311a = aVar.m25311a();
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            InterfaceC7668g interfaceC7668gM10200a = C7662a.m10200a(AppleMusicApplication.C10541a.m15195c());
            c15562h0.f52663b = 1;
            objMo10205b = interfaceC7668gM10200a.mo10205b(c19102gM25311a, c15562h0);
            if (objMo10205b == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objMo10205b);
        }
        return ((AbstractC19103h) objMo10205b).mo25307a();
    }

    /* JADX INFO: renamed from: j */
    public static final <T extends Parcelable> T m19304j(Bundle bundle, String str, Class<T> cls) {
        C19981l.m26525g(bundle, "<this>");
        if (Build.VERSION.SDK_INT >= 33) {
            return (T) bundle.getParcelable(str, cls);
        }
        T t9 = (T) bundle.getParcelable(str);
        if (t9 != null) {
            return t9;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0092  */
    /* JADX INFO: renamed from: k */
    public static final void m19305k(Bundle bundle, EnumC15594w0 launchMode) {
        C19981l.m26525g(bundle, "<this>");
        C19981l.m26525g(launchMode, "launchMode");
        BagConfig bagConfigLastBagConfig = C0767v.m1394e().m26792d().lastBagConfig();
        if (bagConfigLastBagConfig != null ? bagConfigLastBagConfig.getIsAnthemEnabled() : false) {
            C4777a.f15977a.getClass();
            if (C4777a.m7054h()) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                if (C15564i.m19442y(AppleMusicApplication.C10541a.m15193a())) {
                    bundle.putInt("intent_destination_id", R.id.action_playlist_edit);
                    DialogHostFragmentKt.m15259b(bundle);
                    m19295a(bundle);
                } else {
                    int i10 = C15491b.f52461a[launchMode.ordinal()];
                    if (i10 == 1) {
                        bundle.putInt("intent_destination_id", R.id.action_new_playlist);
                        m19295a(bundle);
                    } else if (i10 == 2 || i10 == 3) {
                        bundle.putInt("intent_destination_id", R.id.action_playlist_edit);
                        DialogHostFragmentKt.m15259b(bundle);
                        m19295a(bundle);
                    } else {
                        if (i10 != 4) {
                            throw new C8537n();
                        }
                        bundle.putInt("intent_destination_id", R.id.action_edit_pl_cover);
                        bundle.putInt("key_enter_anim", R.anim.activity_slide_from_right);
                        bundle.putInt("key_exit_anim", R.anim.activity_slide_to_left);
                        bundle.putInt("key_pop_enter_anim", R.anim.activity_slide_from_left);
                        bundle.putInt("key_pop_exit_anim", R.anim.activity_slide_to_right);
                    }
                }
            } else {
                bundle.putInt("intent_destination_id", R.id.action_playlist_edit);
                DialogHostFragmentKt.m15259b(bundle);
                m19295a(bundle);
            }
        } else {
            bundle.putInt("intent_destination_id", R.id.action_playlist_edit);
            DialogHostFragmentKt.m15259b(bundle);
            m19295a(bundle);
        }
        bundle.putSerializable("pl_edit_launchMode", launchMode);
    }

    /* JADX INFO: renamed from: l */
    public static final <T extends Serializable> T m19306l(Bundle bundle, String name, Class<T> cls) {
        C19981l.m26525g(bundle, "<this>");
        C19981l.m26525g(name, "name");
        bundle.setClassLoader(cls.getClassLoader());
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                return (T) bundle.getSerializable(name, cls);
            }
            T t9 = (T) bundle.getSerializable(name);
            if (t9 != null) {
                return t9;
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public static final Serializable m19307m(String str, Intent intent) {
        intent.setExtrasClassLoader(NavigationIntentFragmentRequestCode.class.getClassLoader());
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                return intent.getSerializableExtra(str, NavigationIntentFragmentRequestCode.class);
            }
            Serializable serializableExtra = intent.getSerializableExtra(str);
            if (serializableExtra != null) {
                return serializableExtra;
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m19308n(InterfaceC25604n interfaceC25604n) {
        return ((InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h)).mo6325y1() >= 1.5f;
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m19309o() {
        int i10 = AbstractC19611f.f63150b;
        if (i10 != 1) {
            return i10 == 2 || (Resources.getSystem().getConfiguration().uiMode & 48) == 32;
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m19310p(Resources resources) {
        int i10 = resources.getConfiguration().uiMode & 48;
        return (i10 == 0 || i10 == 16 || i10 != 32) ? false : true;
    }

    @SuppressLint({"ComposableNaming"})
    /* JADX INFO: renamed from: q */
    public static final void m19311q(final String str, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1486050025);
        int i11 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10;
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else if (str.length() != 0) {
            c1852h.invoke(str, c25613qMo31819i, Integer.valueOf(i11 & 126));
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, c1852h, i10) { // from class: com.apple.android.music.utils.c0

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f52618a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C1852h f52619b;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(49);
                    ExtensionsKt.m19311q(this.f52618a, this.f52619b, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: r */
    public static final boolean m19312r(MediaPlayerTrackInfo mediaPlayerTrackInfo) {
        C19981l.m26525g(mediaPlayerTrackInfo, "<this>");
        return ((mediaPlayerTrackInfo.getRoleFlags() & 4096) == 4096) && ((mediaPlayerTrackInfo.getRoleFlags() & 1024) == 1024);
    }

    /* JADX INFO: renamed from: s */
    public static final void m19313s(ArrayList arrayList, int i10, int i11) {
        if (i10 != i11 && i10 >= 0 && i10 < arrayList.size() && i11 >= 0 && i11 < arrayList.size()) {
            if (i10 <= i11) {
                Collections.rotate(arrayList.subList(i10, i11 + 1), -1);
            } else {
                Collections.rotate(arrayList.subList(i11, i10 + 1), 1);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public static final void m19314t(MutableLiveData mutableLiveData, InterfaceC9131C interfaceC9131C, C0300X c0300x) {
        C19981l.m26525g(mutableLiveData, "<this>");
        mutableLiveData.observe(interfaceC9131C, new ExtensionsKt$sam$androidx_lifecycle_Observer$0(new C6118p2(new C19960B(), mutableLiveData.getValue(), c0300x, 1)));
    }

    /* JADX INFO: renamed from: u */
    public static final InterfaceC4280i m19315u(InterfaceC4280i interfaceC4280i) {
        C19981l.m26525g(interfaceC4280i, "<this>");
        return C4279h.m6433a(interfaceC4280i, C21390G0.f69483a, C15492c.f52462a);
    }

    /* JADX INFO: renamed from: v */
    public static final float m19316v(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(1103070848);
        float fMo6322q1 = ((InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h)).mo6322q1(i10);
        interfaceC25604n.mo31804J();
        return fMo6322q1;
    }

    /* JADX INFO: renamed from: w */
    public static final void m19317w(DialogFragment dialogFragment) {
        C19981l.m26525g(dialogFragment, "<this>");
        try {
            AbstractC8989G parentFragmentManager = dialogFragment.getParentFragmentManager();
            C19981l.m26524f(parentFragmentManager, "getParentFragmentManager(...)");
            if (parentFragmentManager.m12166Q()) {
                return;
            }
            dialogFragment.dismiss();
        } catch (IllegalStateException unused) {
        }
    }

    /* JADX INFO: renamed from: x */
    public static final <T> void m19318x(MutableLiveData<T> mutableLiveData, T t9) {
        C19981l.m26525g(mutableLiveData, "<this>");
        if (C19981l.m26521c(Looper.myLooper(), Looper.getMainLooper())) {
            mutableLiveData.setValue(t9);
        } else {
            mutableLiveData.postValue(t9);
        }
    }

    /* JADX INFO: renamed from: y */
    public static final long m19319y(String str) {
        C19981l.m26525g(str, "<this>");
        if (!C1732w.m2973E(str, "#", false)) {
            str = "#".concat(str);
        }
        return C1255m.m2189c(Color.parseColor(str));
    }

    /* JADX INFO: renamed from: z */
    public static final String m19320z(long j10, C15529U0 c15529u0, InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(163182860);
        int i10 = C2035a.f6615d;
        long jM3379t = C2035a.m3379t(j10, EnumC2037c.HOURS);
        int iM3374o = C2035a.m3374o(j10);
        int iM3376q = C2035a.m3376q(j10);
        C2035a.m3375p(j10);
        String strM6520s = C4303q.m6520s(interfaceC25604n, R.string.video_player_time_separator);
        Object[] objArr = (jM3379t > 0 || C1708A.m2870a0(c15529u0.f52570a, new String[]{"%s"}, 6).size() > 2) ? new Object[]{Long.valueOf(jM3379t), strM6520s, Integer.valueOf(iM3374o), strM6520s, Integer.valueOf(iM3376q)} : new Object[]{Integer.valueOf(iM3374o), strM6520s, Integer.valueOf(iM3376q)};
        Locale locale = Locale.getDefault();
        String str = c15529u0.f52570a;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        String str2 = String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        interfaceC25604n.mo31804J();
        return str2;
    }
}
