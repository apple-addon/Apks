package com.apple.android.music.utils;

import H.C1151a;
import Sb.C2260p2;
import V0.C2545k;
import V0.C2547m;
import V0.C2558y;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.TypedValue;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.navigation.NavigationIntentFragmentRequestCode;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.UserProfileImage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import p252m1.C5461o;
import p312p1.C5651c1;
import p312p1.C5675o0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ExtensionsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C5461o f51081a = new C5461o(a.f51082a);

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C5267k implements p308oi.p<Integer, Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f51082a = new a(2, p347qi.a.class, "min", "min(II)I", 1);

        @Override // p308oi.p
        public final Integer invoke(Integer num, Integer num2) {
            return Integer.valueOf(Math.min(num.intValue(), num2.intValue()));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51083a;

        static {
            int[] iArr = new int[EnumC4181w0.values().length];
            try {
                iArr[EnumC4181w0.NEW_PLAYLIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4181w0.NEW_PLAYLIST_WITH_TRACKS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC4181w0.EXISTING_PLAYLIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC4181w0.COVER_ONLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f51083a = iArr;
            int[] iArr2 = new int[O.D0.values().length];
            try {
                iArr2[O.D0.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[O.D0.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.q<O0.i, InterfaceC6988n, Integer, O0.i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f51084a = new c();

        @Override // p308oi.q
        public final O0.i invoke(O0.i iVar, InterfaceC6988n interfaceC6988n, Integer num) {
            O0.i composed = iVar;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            num.intValue();
            kotlin.jvm.internal.l.g(composed, "$this$composed");
            interfaceC6988n2.P(881161613);
            float f10 = ((p036bc.l) interfaceC6988n2.y(Rb.n.f17008c)).f35836v;
            S.O0.j(composed, f10, 0.0f, f10, 0.0f, 10);
            interfaceC6988n2.J();
            return composed;
        }
    }

    public static String A(long j10) {
        return String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(F3.m.L(j10))}, 1));
    }

    public static final float B(float f10, InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(214297861);
        float fA1 = ((O1.c) interfaceC6988n.y(C5675o0.f67966h)).A1(f10);
        interfaceC6988n.J();
        return fA1;
    }

    public static final void a(Bundle bundle) {
        kotlin.jvm.internal.l.g(bundle, "<this>");
        bundle.putInt("key_enter_anim", R.anim.activity_slide_up);
        bundle.putInt("key_pop_exit_anim", R.anim.activity_slide_down);
    }

    public static final O0.i b(O0.i iVar, String tag, InterfaceC6988n interfaceC6988n) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        kotlin.jvm.internal.l.g(tag, "tag");
        interfaceC6988n.P(1497894978);
        O0.i.a aVar = O0.i.a.f14365a;
        interfaceC6988n.P(-1580141924);
        Object objA = interfaceC6988n.A();
        if (objA == InterfaceC6988n.a.f86081a) {
            objA = new I.b1(5);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        O0.i iVarD1 = iVar.d1(C5651c1.a(p447w1.v.b(aVar, false, (p308oi.l) objA), tag));
        interfaceC6988n.J();
        return iVarD1;
    }

    public static final String c(String str) {
        kotlin.jvm.internal.l.g(str, "<this>");
        Pattern patternCompile = Pattern.compile("<[^>]*>");
        kotlin.jvm.internal.l.f(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(str).replaceAll("");
        kotlin.jvm.internal.l.f(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public static O0.i d(O0.i clippedShadow, final float f10, V0.f0 shape) {
        final V0.f0 f0Var;
        boolean z10 = O1.f.a(f10, (float) 0) > 0;
        final long j10 = V0.N.f23197a;
        kotlin.jvm.internal.l.g(clippedShadow, "$this$clippedShadow");
        kotlin.jvm.internal.l.g(shape, "shape");
        if (O1.f.a(f10, 0) > 0) {
            f0Var = shape;
            clippedShadow = S0.l.b(clippedShadow, new p308oi.l() { // from class: com.apple.android.music.utils.e0
                @Override // p308oi.l
                public final Object invoke(Object obj) {
                    S0.f drawWithCache = (S0.f) obj;
                    kotlin.jvm.internal.l.g(drawWithCache, "$this$drawWithCache");
                    S0.d.a aVar = drawWithCache.f18923d;
                    kotlin.jvm.internal.l.d(aVar);
                    final Y0.e eVarC = ((V0.I) aVar.invoke()).c();
                    final C2545k c2545kA = C2547m.a();
                    V0.U uA = f0Var.a(drawWithCache.f18920a.c(), drawWithCache.f18920a.getLayoutDirection(), drawWithCache);
                    Y0.g.b(eVarC, uA);
                    I.U0 u9 = new I.U0(4);
                    O1.n layoutDirection = drawWithCache.f18920a.getLayoutDirection();
                    long jB = O1.m.b(drawWithCache.f18920a.c());
                    p291o1.H h3 = drawWithCache.f18922c;
                    kotlin.jvm.internal.l.d(h3);
                    X0.a aVar2 = h3.f66522a;
                    h3.h1(jB, eVarC, new S0.g(u9, h3, drawWithCache, layoutDirection, aVar2.f25367b.b(), aVar2.f25367b.c()));
                    c2545kA.t();
                    V0.V.a(c2545kA, uA);
                    final long j11 = j10;
                    final long j12 = j10;
                    final float f11 = f10;
                    return drawWithCache.b(new p308oi.l() { // from class: com.apple.android.music.utils.a0
                        @Override // p308oi.l
                        public final Object invoke(Object obj2) {
                            C2545k c2545k = c2545kA;
                            X0.e onDrawBehind = (X0.e) obj2;
                            kotlin.jvm.internal.l.g(onDrawBehind, "$this$onDrawBehind");
                            float fA1 = onDrawBehind.A1(f11);
                            Y0.e eVar = eVarC;
                            Y0.h hVar = eVar.f26542a;
                            if (hVar.f26578n != fA1) {
                                hVar.f26578n = fA1;
                                hVar.f26568c.setElevation(fA1);
                                eVar.f26548g = true;
                                eVar.a();
                            }
                            long j13 = hVar.f26579o;
                            long j14 = j11;
                            if (!C2558y.c(j14, j13)) {
                                hVar.f26579o = j14;
                                hVar.f26568c.setAmbientShadowColor(F3.m.L(j14));
                            }
                            long j15 = hVar.f26580p;
                            long j16 = j12;
                            if (!C2558y.c(j16, j15)) {
                                hVar.f26580p = j16;
                                hVar.f26568c.setSpotShadowColor(F3.m.L(j16));
                            }
                            X0.a.b bVarE1 = onDrawBehind.E1();
                            long jD = bVarE1.d();
                            bVarE1.a().save();
                            try {
                                bVarE1.f25374a.f(c2545k, 0);
                                Y0.g.a(onDrawBehind, eVar);
                                return Unit.f62964a;
                            } finally {
                                C1151a.i(bVarE1, jD);
                            }
                        }
                    });
                }
            });
        } else {
            f0Var = shape;
        }
        return z10 ? Kf.f.f(clippedShadow, f0Var) : clippedShadow;
    }

    public static final S.T0 e(S.R0 copy, float f10, float f11, float f12, float f13, InterfaceC6988n interfaceC6988n, int i10) {
        kotlin.jvm.internal.l.g(copy, "$this$copy");
        interfaceC6988n.P(381572701);
        if ((i10 & 1) != 0) {
            f10 = S.O0.d(copy, (O1.n) interfaceC6988n.y(C5675o0.f67971n));
        }
        if ((i10 & 2) != 0) {
            f11 = copy.d();
        }
        if ((i10 & 4) != 0) {
            f12 = S.O0.c(copy, (O1.n) interfaceC6988n.y(C5675o0.f67971n));
        }
        if ((i10 & 8) != 0) {
            f13 = copy.a();
        }
        S.T0 t9 = new S.T0(f10, f11, f12, f13);
        interfaceC6988n.J();
        return t9;
    }

    public static final int f(float f10, InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(-2021705218);
        int iA1 = (int) ((O1.c) interfaceC6988n.y(C5675o0.f67966h)).A1(f10);
        interfaceC6988n.J();
        return iA1;
    }

    public static final long g(InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(1669846182);
        long jB = ((O1.c) interfaceC6988n.y(C5675o0.f67966h)).B(8);
        interfaceC6988n.J();
        return jB;
    }

    public static final float h(float f10, InterfaceC6988n interfaceC6988n) {
        float fY1;
        interfaceC6988n.P(62161919);
        if (Build.VERSION.SDK_INT >= 34) {
            interfaceC6988n.P(879067443);
            fY1 = ((O1.c) interfaceC6988n.y(C5675o0.f67966h)).r1(TypedValue.applyDimension(2, f10, ((Resources) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29973c)).getDisplayMetrics()));
            interfaceC6988n.J();
        } else {
            interfaceC6988n.P(879321457);
            fY1 = f10 * ((O1.c) interfaceC6988n.y(C5675o0.f67966h)).y1();
            interfaceC6988n.J();
        }
        interfaceC6988n.J();
        return fY1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object i(UserProfile userProfile, MainActivity mainActivity, int i10, int i11, p150gi.c cVar) {
        C4152h0 c4152h0;
        String url;
        if (cVar instanceof C4152h0) {
            c4152h0 = (C4152h0) cVar;
            int i12 = c4152h0.f51282b;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c4152h0.f51282b = i12 - Integer.MIN_VALUE;
            } else {
                c4152h0 = new C4152h0(cVar);
            }
        } else {
            c4152h0 = new C4152h0(cVar);
        }
        Object objB = c4152h0.f51281a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i13 = c4152h0.f51282b;
        if (i13 == 0) {
            p020ai.r.b(objB);
            UserProfileImage profileImage = userProfile.getProfileImage();
            if (profileImage == null || (url = profileImage.getUrl()) == null) {
                return null;
            }
            i6.g.a aVar2 = new i6.g.a(mainActivity);
            aVar2.f59616c = url;
            aVar2.e(i10, i11);
            aVar2.b(false);
            aVar2.f59620g = p276n6.b.a(p042bi.n.m0(new p238l6.c[]{new p238l6.a()}));
            aVar2.f59630r = null;
            aVar2.f59629q = 0;
            p178i6.g gVarA = aVar2.a();
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            X5.g gVarA2 = X5.a.a(AppleMusicApplication.a.c());
            c4152h0.f51282b = 1;
            objB = gVarA2.b(gVarA, c4152h0);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objB);
        }
        return ((p178i6.h) objB).a();
    }

    public static final <T extends Parcelable> T j(Bundle bundle, String str, Class<T> cls) {
        kotlin.jvm.internal.l.g(bundle, "<this>");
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
    public static final void k(Bundle bundle, EnumC4181w0 launchMode) {
        kotlin.jvm.internal.l.g(bundle, "<this>");
        kotlin.jvm.internal.l.g(launchMode, "launchMode");
        BagConfig bagConfigLastBagConfig = D1.v.e().d().lastBagConfig();
        if (bagConfigLastBagConfig != null ? bagConfigLastBagConfig.getIsAnthemEnabled() : false) {
            Qb.a.f15781a.getClass();
            if (Qb.a.h()) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                if (C4153i.y(AppleMusicApplication.a.a())) {
                    bundle.putInt("intent_destination_id", R.id.action_playlist_edit);
                    DialogHostFragmentKt.b(bundle);
                    a(bundle);
                } else {
                    int i10 = b.f51083a[launchMode.ordinal()];
                    if (i10 == 1) {
                        bundle.putInt("intent_destination_id", R.id.action_new_playlist);
                        a(bundle);
                    } else if (i10 == 2 || i10 == 3) {
                        bundle.putInt("intent_destination_id", R.id.action_playlist_edit);
                        DialogHostFragmentKt.b(bundle);
                        a(bundle);
                    } else {
                        if (i10 != 4) {
                            throw new p020ai.n();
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
                DialogHostFragmentKt.b(bundle);
                a(bundle);
            }
        } else {
            bundle.putInt("intent_destination_id", R.id.action_playlist_edit);
            DialogHostFragmentKt.b(bundle);
            a(bundle);
        }
        bundle.putSerializable("pl_edit_launchMode", launchMode);
    }

    public static final <T extends Serializable> T l(Bundle bundle, String name, Class<T> cls) {
        kotlin.jvm.internal.l.g(bundle, "<this>");
        kotlin.jvm.internal.l.g(name, "name");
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

    public static final Serializable m(String str, Intent intent) {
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

    public static final boolean n(InterfaceC6988n interfaceC6988n) {
        return ((O1.c) interfaceC6988n.y(C5675o0.f67966h)).y1() >= 1.5f;
    }

    public static final boolean o() {
        int i10 = p212k.f.f61552b;
        if (i10 != 1) {
            return i10 == 2 || (Resources.getSystem().getConfiguration().uiMode & 48) == 32;
        }
        return false;
    }

    public static final boolean p(Resources resources) {
        int i10 = resources.getConfiguration().uiMode & 48;
        return (i10 == 0 || i10 == 16 || i10 != 32) ? false : true;
    }

    @SuppressLint({"ComposableNaming"})
    public static final void q(final String str, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(1486050025);
        int i11 = (c6994qI.O(str) ? 4 : 2) | i10;
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else if (str.length() != 0) {
            hVar.invoke(str, c6994qI, Integer.valueOf(i11 & 126));
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(str, hVar, i10) { // from class: com.apple.android.music.utils.c0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f51237a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ H0.h f51238b;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(49);
                    ExtensionsKt.q(this.f51237a, this.f51238b, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final boolean r(MediaPlayerTrackInfo mediaPlayerTrackInfo) {
        kotlin.jvm.internal.l.g(mediaPlayerTrackInfo, "<this>");
        return ((mediaPlayerTrackInfo.getRoleFlags() & 4096) == 4096) && ((mediaPlayerTrackInfo.getRoleFlags() & 1024) == 1024);
    }

    public static final void s(ArrayList arrayList, int i10, int i11) {
        if (i10 != i11 && i10 >= 0 && i10 < arrayList.size() && i11 >= 0 && i11 < arrayList.size()) {
            if (i10 <= i11) {
                Collections.rotate(arrayList.subList(i10, i11 + 1), -1);
            } else {
                Collections.rotate(arrayList.subList(i11, i10 + 1), 1);
            }
        }
    }

    public static final void t(MutableLiveData mutableLiveData, androidx.lifecycle.C c10, Ba.X x10) {
        kotlin.jvm.internal.l.g(mutableLiveData, "<this>");
        mutableLiveData.observe(c10, new ExtensionsKt$sam$androidx_lifecycle_Observer$0(new C2260p2(new kotlin.jvm.internal.B(), mutableLiveData.getValue(), x10, 1)));
    }

    public static final O0.i u(O0.i iVar) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        return O0.h.a(iVar, p312p1.G0.f67799a, c.f51084a);
    }

    public static final float v(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(1103070848);
        float fQ1 = ((O1.c) interfaceC6988n.y(C5675o0.f67966h)).q1(i10);
        interfaceC6988n.J();
        return fQ1;
    }

    public static final void w(DialogFragment dialogFragment) {
        kotlin.jvm.internal.l.g(dialogFragment, "<this>");
        try {
            androidx.fragment.app.G parentFragmentManager = dialogFragment.getParentFragmentManager();
            kotlin.jvm.internal.l.f(parentFragmentManager, "getParentFragmentManager(...)");
            if (parentFragmentManager.Q()) {
                return;
            }
            dialogFragment.dismiss();
        } catch (IllegalStateException unused) {
        }
    }

    public static final <T> void x(MutableLiveData<T> mutableLiveData, T t9) {
        kotlin.jvm.internal.l.g(mutableLiveData, "<this>");
        if (kotlin.jvm.internal.l.c(Looper.myLooper(), Looper.getMainLooper())) {
            mutableLiveData.setValue(t9);
        } else {
            mutableLiveData.postValue(t9);
        }
    }

    public static final long y(String str) {
        kotlin.jvm.internal.l.g(str, "<this>");
        if (!Gj.w.E(str, "#", false)) {
            str = "#".concat(str);
        }
        return F3.m.c(Color.parseColor(str));
    }

    public static final String z(long j10, U0 u9, InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(163182860);
        int i10 = Hj.a.f6551d;
        long jT = Hj.a.t(j10, Hj.c.HOURS);
        int iO = Hj.a.o(j10);
        int iQ = Hj.a.q(j10);
        Hj.a.p(j10);
        String strS = O1.q.s(interfaceC6988n, R.string.video_player_time_separator);
        Object[] objArr = (jT > 0 || Gj.A.a0(u9.f51189a, new String[]{"%s"}, 6).size() > 2) ? new Object[]{Long.valueOf(jT), strS, Integer.valueOf(iO), strS, Integer.valueOf(iQ)} : new Object[]{Integer.valueOf(iO), strS, Integer.valueOf(iQ)};
        Locale locale = Locale.getDefault();
        String str = u9.f51189a;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        String str2 = String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        interfaceC6988n.J();
        return str2;
    }
}
