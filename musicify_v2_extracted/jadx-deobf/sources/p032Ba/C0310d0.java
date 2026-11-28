package p032Ba;

import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.view.View;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.InterfaceC9131C;
import bi.C10076o;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import com.apple.android.music.concerts.ConcertHubViewModel;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.model.MediaPlayerException;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.apple.android.music.player2.C13987r;
import com.apple.android.music.player2.C13997w;
import com.apple.android.music.player2.C14001y;
import com.apple.android.music.player2.EnumC13977m;
import com.apple.android.music.player2.EnumC13983p;
import com.apple.android.music.player2.FullScreenVideoViewModel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0674W;
import p089E1.C0953M;
import p149Gj.C1721l;
import p151H0.C1852h;
import p212K.C2951F;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p329Pe.C4617a;
import p398T0.InterfaceC6225G;
import p418U.InterfaceC6502E;
import p507Y9.C7955f;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C24116i6;
import p941x0.C24780I;
import p984z0.C25549S;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ba.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0310d0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1077a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1078b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1079c;

    public /* synthetic */ C0310d0(ConcertHubLocationPickerFragment.C12211c c12211c, InterfaceC25623t0 interfaceC25623t0) {
        this.f1077a = 5;
        this.f1079c = c12211c;
        this.f1078b = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        View view;
        int i10 = 3;
        Object obj2 = this.f1078b;
        Object obj3 = this.f1079c;
        switch (this.f1077a) {
            case 0:
                C25549S DisposableEffect = (C25549S) obj;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) ((InterfaceC25623t0) obj2).getValue();
                Boolean bool = (Boolean) ((InterfaceC25623t0) obj3).getValue();
                bool.booleanValue();
                interfaceC21233l.invoke(bool);
                return new C0322j0.b();
            case 1:
                MediaPlayerController.Listener it = (MediaPlayerController.Listener) obj;
                C19981l.m26525g(it, "it");
                it.onPlaybackError((C7955f) obj3, new MediaPlayerException(12, (Exception) obj2));
                return Unit.f64582a;
            case 2:
                InterfaceC9131C interfaceC9131C = (InterfaceC9131C) obj;
                String str = DialogHostFragment.f39579d;
                if (interfaceC9131C != null && (view = ((ComponentCallbacksC9028o) obj2).getView()) != null) {
                    view.setTag(R.id.nav_controller_view_tag, new WeakReference(C0953M.m1666g((DialogHostFragment) obj3)));
                }
                return Unit.f64582a;
            case 3:
                InterfaceC6502E LazyColumnBottomSheet = (InterfaceC6502E) obj;
                C19981l.m26525g(LazyColumnBottomSheet, "$this$LazyColumnBottomSheet");
                FullScreenVideoViewModel fullScreenVideoViewModel = (FullScreenVideoViewModel) obj2;
                int bottomSheetMenuId = fullScreenVideoViewModel.getBottomSheetMenuId();
                List<MediaPlayerTrackInfo> languageTracks = fullScreenVideoViewModel.getLanguageTracks();
                List<MediaPlayerTrackInfo> subtitleTracks = fullScreenVideoViewModel.getSubtitleTracks();
                InterfaceC21237p onItemSelected = (InterfaceC21237p) obj3;
                switch (bottomSheetMenuId) {
                    case R.id.player_languages_menu /* 2131364032 */:
                        if (languageTracks != null) {
                            InterfaceC6502E.m8743d(LazyColumnBottomSheet, languageTracks.size(), new C2951F(languageTracks, i10), new C1852h(-1677905150, new C14001y(languageTracks, onItemSelected, EnumC13977m.LANGUAGES), true), 4);
                        }
                        break;
                    case R.id.player_options_menu /* 2131364034 */:
                        EnumC13977m[] enumC13977mArr = {EnumC13977m.LANGUAGES, EnumC13977m.SUBTITLES};
                        InterfaceC6502E.m8743d(LazyColumnBottomSheet, 2, new C0674W(enumC13977mArr, 3), new C1852h(933975307, new C13997w(enumC13977mArr, onItemSelected), true), 4);
                        break;
                    case R.id.player_subtitles_menu_language /* 2131364040 */:
                        if (subtitleTracks != null) {
                            InterfaceC6502E.m8743d(LazyColumnBottomSheet, subtitleTracks.size(), new C2951F(subtitleTracks, i10), new C1852h(-1677905150, new C14001y(subtitleTracks, onItemSelected, EnumC13977m.SUBTITLES), true), 4);
                        }
                        break;
                    case R.id.player_subtitles_menu_main /* 2131364041 */:
                        C19981l.m26525g(onItemSelected, "onItemSelected");
                        EnumC13983p.a aVar = EnumC13983p.Companion;
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                        aVar.getClass();
                        ArrayList arrayListM14392v = C10076o.m14392v(EnumC13983p.ON, EnumC13983p.OFF, EnumC13983p.LANGUAGE);
                        if (new Intent("android.settings.CAPTIONING_SETTINGS").resolveActivity(contextM15193a.getPackageManager()) != null) {
                            arrayListM14392v.add(EnumC13983p.STYLE);
                        }
                        InterfaceC6502E.m8743d(LazyColumnBottomSheet, arrayListM14392v.size(), new C1721l(arrayListM14392v, 8), new C1852h(-259363338, new C13987r(arrayListM14392v, onItemSelected), true), 4);
                        break;
                }
                return Unit.f64582a;
            case 4:
                return ConcertHubViewModel.initShowTooltip$lambda$1((ConcertHubViewModel) obj2, (C4617a) obj3, (Location) obj);
            case 5:
                if (((Boolean) obj).booleanValue()) {
                    ((ConcertHubLocationPickerFragment.C12211c) obj3).invoke();
                } else {
                    ((InterfaceC25623t0) obj2).setValue(Boolean.TRUE);
                }
                return Unit.f64582a;
            default:
                C4101g.m6221c((InterfaceC4052G) obj2, null, null, new C24780I((InterfaceC6225G) obj, (C24116i6) obj3, null), 3);
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C0310d0(Object obj, int i10, Object obj2) {
        this.f1077a = i10;
        this.f1078b = obj;
        this.f1079c = obj2;
    }
}
