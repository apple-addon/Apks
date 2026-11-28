package p361R4;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import bi.C10076o;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.common.QRCodeFragment;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.library2.InterfaceC12784J;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.utils.C15557f1;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.pagecontents.ChannelLinkPageContentsKt;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p118F9.C1369o;
import p195J3.C2460I;
import p196J4.C2775r4;
import p196J4.C2806x;
import p292Nj.InterfaceC4124r0;
import p298O4.C4348E;
import p398T0.InterfaceC6225G;
import p457W.C7301M0;
import p457W.C7325f0;
import p692ia.C19132a;
import p712ja.C19465u0;
import p786o1.EnumC20969K0;
import p786o1.InterfaceC20971L0;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22406f5;

/* JADX INFO: renamed from: R4.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5017n implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17129a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f17130b;

    public /* synthetic */ C5017n(Object obj, int i10) {
        this.f17129a = i10;
        this.f17130b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        T tM14392v;
        InterfaceC4124r0 f45375b;
        switch (this.f17129a) {
            case 0:
                String key = (String) obj;
                C19981l.m26525g(key, "key");
                return Boolean.valueOf(!((C4348E) this.f17130b).m6656b().contains(key));
            case 1:
                InterfaceC20971L0 interfaceC20971L0 = (InterfaceC20971L0) obj;
                C19981l.m26523e(interfaceC20971L0, "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode");
                C7325f0 c7325f0 = ((C7301M0) interfaceC20971L0).f24747L;
                C19964F c19964f = (C19964F) this.f17130b;
                List list = (List) c19964f.f64587a;
                if (list != null) {
                    list.add(c7325f0);
                    tM14392v = list;
                } else {
                    tM14392v = C10076o.m14392v(c7325f0);
                }
                c19964f.f64587a = tM14392v;
                return EnumC20969K0.SkipSubtreeAndContinueTraversal;
            case 2:
                Pair it = (Pair) obj;
                C19981l.m26525g(it, "it");
                return Boolean.valueOf(C19981l.m26521c(it.getFirst(), (String) this.f17130b));
            case 3:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                ((PlaylistEditFragment) this.f17130b).m15517A1().onEditTextFocusChanged(zBooleanValue);
                return Unit.f64582a;
            case 4:
                Bitmap bitmap = (Bitmap) obj;
                QRCodeFragment qRCodeFragment = (QRCodeFragment) this.f17130b;
                AbstractC22406f5 abstractC22406f5 = qRCodeFragment.f41802a;
                if (abstractC22406f5 == null) {
                    C19981l.m26531m("binding");
                    throw null;
                }
                abstractC22406f5.f74018X.setVisibility(8);
                AbstractC22406f5 abstractC22406f6 = qRCodeFragment.f41802a;
                if (abstractC22406f6 == null) {
                    C19981l.m26531m("binding");
                    throw null;
                }
                abstractC22406f6.f74020Z.setImageBitmap(bitmap);
                if (C15557f1.m19406j(qRCodeFragment.getContext())) {
                    int i10 = C15557f1.m19403g().heightPixels / 2;
                    AbstractC22406f5 abstractC22406f7 = qRCodeFragment.f41802a;
                    if (abstractC22406f7 == null) {
                        C19981l.m26531m("binding");
                        throw null;
                    }
                    ViewGroup.LayoutParams layoutParams = abstractC22406f7.f74020Z.getLayoutParams();
                    layoutParams.width = i10;
                    layoutParams.height = i10;
                    AbstractC22406f5 abstractC22406f8 = qRCodeFragment.f41802a;
                    if (abstractC22406f8 == null) {
                        C19981l.m26531m("binding");
                        throw null;
                    }
                    abstractC22406f8.f74020Z.setLayoutParams(layoutParams);
                }
                return Unit.f64582a;
            case 5:
                VocalAttenuationControl vocalAttenuationControl = (VocalAttenuationControl) this.f17130b;
                Float f10 = (Float) obj;
                float fFloatValue = f10.floatValue();
                if (vocalAttenuationControl.onSliderChangedListener != null) {
                    String str = PlayerLyricsViewFragment.f47798o1;
                    C19465u0.f62544C = f10;
                    C19465u0.f62547a.getClass();
                    C19465u0.m25828j().m25683h(C19465u0.f62565s, f10);
                    C13606L0 c13606l0 = C13606L0.f47246a;
                    Bundle bundle = new Bundle();
                    bundle.putFloat(MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION_ARG_LEVEL, fFloatValue);
                    C2775r4 c2775r4 = new C2775r4(MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION_LEVEL, bundle);
                    C2806x c2806x = C19132a.f61314f;
                    if (c2806x != null) {
                        C19981l.m26522d(c2806x.m4128q0(c2775r4, bundle));
                    }
                }
                return Unit.f64582a;
            case 6:
                MediaLibrary.MediaLibraryState state = (MediaLibrary.MediaLibraryState) obj;
                InterfaceC12784J.a aVar = InterfaceC12784J.f45292t;
                C19981l.m26525g(state, "state");
                InterfaceC12784J interfaceC12784J = (InterfaceC12784J) this.f17130b;
                interfaceC12784J.getClass();
                state.toString();
                if (!interfaceC12784J.m16547I0(state) || state == MediaLibrary.MediaLibraryState.ERROR) {
                    interfaceC12784J.mo16579g0();
                    if (state != MediaLibrary.MediaLibraryState.ERROR && (f45375b = interfaceC12784J.getF45375b()) != null) {
                        C2460I.m3873a(f45375b, "MediaLibrary is no longer in initial import. No longer need to observe state.");
                    }
                    if (interfaceC12784J.canLoadContent() || !C1369o.m2323t()) {
                        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                        SVMediaError sVMediaError = mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).f38375k : null;
                        if (sVMediaError != null && mediaLibraryM15114d0 != null && !((C10503a) mediaLibraryM15114d0).mo2670E()) {
                            sVMediaError.code().name();
                            SVMediaError.EnumC10513a enumC10513aCode = sVMediaError.code();
                            SVMediaError.EnumC10513a enumC10513a = SVMediaError.EnumC10513a.DeviceOutOfMemory;
                            if (enumC10513aCode == enumC10513a) {
                                interfaceC12784J.m16571a1(enumC10513a);
                            } else {
                                SVMediaError.EnumC10513a enumC10513aCode2 = sVMediaError.code();
                                C19981l.m26524f(enumC10513aCode2, "code(...)");
                                interfaceC12784J.m16571a1(enumC10513aCode2);
                            }
                        }
                    } else {
                        interfaceC12784J.mo16542F();
                    }
                } else {
                    interfaceC12784J.removeErrorPage();
                    interfaceC12784J.mo16549K0(0, interfaceC12784J.m16559S0(state), true);
                }
                return Unit.f64582a;
            case 7:
                return MediaApiRepositoryImpl.adjustRecommendationModuleIfNeeded$lambda$32$lambda$28((MediaApiRepositoryImpl) this.f17130b, (Throwable) obj);
            case 8:
                SettingsFragment settingsFragment = (SettingsFragment) this.f17130b;
                String url = (String) obj;
                int i11 = SettingsFragment.f50859Y;
                C19981l.m26525g(url, "url");
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(url));
                try {
                    settingsFragment.startActivity(intent);
                    break;
                } catch (ActivityNotFoundException unused) {
                }
                return Unit.f64582a;
            case 9:
                InterfaceC6225G focusState = (InterfaceC6225G) obj;
                C19981l.m26525g(focusState, "focusState");
                ((InterfaceC21233l) this.f17130b).invoke(Boolean.valueOf(focusState.mo8506e()));
                return Unit.f64582a;
            default:
                return ChannelLinkPageContentsKt.handleChannelLinkStyle$lambda$0((PageViewContents) this.f17130b, (PageViewContents.DisplayPage) obj);
        }
    }
}
