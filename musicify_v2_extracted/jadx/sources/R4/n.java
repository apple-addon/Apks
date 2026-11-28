package R4;

import J3.I;
import J4.C1483x;
import J4.r4;
import Nj.InterfaceC1721r0;
import O4.E;
import T0.G;
import W.C2640f0;
import W.M0;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.common.QRCodeFragment;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.library2.J;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.utils.f1;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.pagecontents.ChannelLinkPageContentsKt;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.F;
import p202ja.C5143u0;
import p291o1.K0;
import p291o1.L0;
import p338q8.AbstractC5889f5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16914b;

    public /* synthetic */ n(Object obj, int i10) {
        this.f16913a = i10;
        this.f16914b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        T tV;
        InterfaceC1721r0 f44147b;
        switch (this.f16913a) {
            case 0:
                String key = (String) obj;
                kotlin.jvm.internal.l.g(key, "key");
                return Boolean.valueOf(!((E) this.f16914b).b().contains(key));
            case 1:
                L0 l10 = (L0) obj;
                kotlin.jvm.internal.l.e(l10, "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode");
                C2640f0 c2640f0 = ((M0) l10).f24427L;
                F f10 = (F) this.f16914b;
                List list = (List) f10.f62969a;
                if (list != null) {
                    list.add(c2640f0);
                    tV = list;
                } else {
                    tV = p042bi.o.v(c2640f0);
                }
                f10.f62969a = tV;
                return K0.SkipSubtreeAndContinueTraversal;
            case 2:
                Pair it = (Pair) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return Boolean.valueOf(kotlin.jvm.internal.l.c(it.getFirst(), (String) this.f16914b));
            case 3:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                ((PlaylistEditFragment) this.f16914b).A1().onEditTextFocusChanged(zBooleanValue);
                return Unit.f62964a;
            case 4:
                Bitmap bitmap = (Bitmap) obj;
                QRCodeFragment qRCodeFragment = (QRCodeFragment) this.f16914b;
                AbstractC5889f5 abstractC5889f5 = qRCodeFragment.f40615a;
                if (abstractC5889f5 == null) {
                    kotlin.jvm.internal.l.m("binding");
                    throw null;
                }
                abstractC5889f5.f72310X.setVisibility(8);
                AbstractC5889f5 abstractC5889f6 = qRCodeFragment.f40615a;
                if (abstractC5889f6 == null) {
                    kotlin.jvm.internal.l.m("binding");
                    throw null;
                }
                abstractC5889f6.f72312Z.setImageBitmap(bitmap);
                if (f1.j(qRCodeFragment.getContext())) {
                    int i10 = f1.g().heightPixels / 2;
                    AbstractC5889f5 abstractC5889f7 = qRCodeFragment.f40615a;
                    if (abstractC5889f7 == null) {
                        kotlin.jvm.internal.l.m("binding");
                        throw null;
                    }
                    ViewGroup.LayoutParams layoutParams = abstractC5889f7.f72312Z.getLayoutParams();
                    layoutParams.width = i10;
                    layoutParams.height = i10;
                    AbstractC5889f5 abstractC5889f8 = qRCodeFragment.f40615a;
                    if (abstractC5889f8 == null) {
                        kotlin.jvm.internal.l.m("binding");
                        throw null;
                    }
                    abstractC5889f8.f72312Z.setLayoutParams(layoutParams);
                }
                return Unit.f62964a;
            case 5:
                VocalAttenuationControl vocalAttenuationControl = (VocalAttenuationControl) this.f16914b;
                Float f11 = (Float) obj;
                float fFloatValue = f11.floatValue();
                if (vocalAttenuationControl.onSliderChangedListener != null) {
                    String str = PlayerLyricsViewFragment.f46527o1;
                    C5143u0.f60958C = f11;
                    C5143u0.f60961a.getClass();
                    C5143u0.j().h(C5143u0.f60978s, f11);
                    com.apple.android.music.player.L0 l11 = com.apple.android.music.player.L0.f45981a;
                    Bundle bundle = new Bundle();
                    bundle.putFloat(MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION_ARG_LEVEL, fFloatValue);
                    r4 r4Var = new r4(MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION_LEVEL, bundle);
                    C1483x c1483x = p182ia.a.f59746f;
                    if (c1483x != null) {
                        kotlin.jvm.internal.l.d(c1483x.q0(r4Var, bundle));
                    }
                }
                return Unit.f62964a;
            case 6:
                MediaLibrary.MediaLibraryState state = (MediaLibrary.MediaLibraryState) obj;
                J.a aVar = J.f44065t;
                kotlin.jvm.internal.l.g(state, "state");
                J j10 = (J) this.f16914b;
                j10.getClass();
                state.toString();
                if (!j10.I0(state) || state == MediaLibrary.MediaLibraryState.ERROR) {
                    j10.g0();
                    if (state != MediaLibrary.MediaLibraryState.ERROR && (f44147b = j10.getF44147b()) != null) {
                        I.a(f44147b, "MediaLibrary is no longer in initial import. No longer need to observe state.");
                    }
                    if (j10.canLoadContent() || !F9.o.t()) {
                        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                        SVMediaError sVMediaError = mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37782k : null;
                        if (sVMediaError != null && mediaLibraryD0 != null && !((com.apple.android.medialibrary.library.a) mediaLibraryD0).E()) {
                            sVMediaError.code().name();
                            SVMediaError.a aVarCode = sVMediaError.code();
                            SVMediaError.a aVar2 = SVMediaError.a.DeviceOutOfMemory;
                            if (aVarCode == aVar2) {
                                j10.a1(aVar2);
                            } else {
                                SVMediaError.a aVarCode2 = sVMediaError.code();
                                kotlin.jvm.internal.l.f(aVarCode2, "code(...)");
                                j10.a1(aVarCode2);
                            }
                        }
                    } else {
                        j10.F();
                    }
                } else {
                    j10.removeErrorPage();
                    j10.K0(0, j10.S0(state), true);
                }
                return Unit.f62964a;
            case 7:
                return MediaApiRepositoryImpl.adjustRecommendationModuleIfNeeded$lambda$32$lambda$28((MediaApiRepositoryImpl) this.f16914b, (Throwable) obj);
            case 8:
                SettingsFragment settingsFragment = (SettingsFragment) this.f16914b;
                String url = (String) obj;
                int i11 = SettingsFragment.f49489Y;
                kotlin.jvm.internal.l.g(url, "url");
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(url));
                try {
                    settingsFragment.startActivity(intent);
                    break;
                } catch (ActivityNotFoundException unused) {
                }
                return Unit.f62964a;
            case 9:
                G focusState = (G) obj;
                kotlin.jvm.internal.l.g(focusState, "focusState");
                ((p308oi.l) this.f16914b).invoke(Boolean.valueOf(focusState.e()));
                return Unit.f62964a;
            default:
                return ChannelLinkPageContentsKt.handleChannelLinkStyle$lambda$0((PageViewContents) this.f16914b, (PageViewContents.DisplayPage) obj);
        }
    }
}
