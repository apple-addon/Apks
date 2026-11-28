package Ba;

import Nj.C1699g;
import Pe.C1817a;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.view.View;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import com.apple.android.music.concerts.ConcertHubViewModel;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.model.MediaPlayerException;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.apple.android.music.player2.C4005w;
import com.apple.android.music.player2.C4007y;
import com.apple.android.music.player2.EnumC3996m;
import com.apple.android.music.player2.EnumC3999p;
import com.apple.android.music.player2.FullScreenVideoViewModel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p446w0.i6;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1097c;

    public /* synthetic */ d0(ConcertHubLocationPickerFragment.c cVar, InterfaceC7000t0 interfaceC7000t0) {
        this.f1095a = 5;
        this.f1097c = cVar;
        this.f1096b = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        View view;
        int i10 = 3;
        Object obj2 = this.f1096b;
        Object obj3 = this.f1097c;
        switch (this.f1095a) {
            case 0:
                p506z0.S DisposableEffect = (p506z0.S) obj;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                p308oi.l lVar = (p308oi.l) ((InterfaceC7000t0) obj2).getValue();
                Boolean bool = (Boolean) ((InterfaceC7000t0) obj3).getValue();
                bool.booleanValue();
                lVar.invoke(bool);
                return new j0.b();
            case 1:
                MediaPlayerController.Listener it = (MediaPlayerController.Listener) obj;
                kotlin.jvm.internal.l.g(it, "it");
                it.onPlaybackError((Y9.f) obj3, new MediaPlayerException(12, (Exception) obj2));
                return Unit.f62964a;
            case 2:
                androidx.lifecycle.C c10 = (androidx.lifecycle.C) obj;
                String str = DialogHostFragment.f38410d;
                if (c10 != null && (view = ((ComponentCallbacksC2867o) obj2).getView()) != null) {
                    view.setTag(R.id.nav_controller_view_tag, new WeakReference(E1.M.g((DialogHostFragment) obj3)));
                }
                return Unit.f62964a;
            case 3:
                U.E LazyColumnBottomSheet = (U.E) obj;
                kotlin.jvm.internal.l.g(LazyColumnBottomSheet, "$this$LazyColumnBottomSheet");
                FullScreenVideoViewModel fullScreenVideoViewModel = (FullScreenVideoViewModel) obj2;
                int bottomSheetMenuId = fullScreenVideoViewModel.getBottomSheetMenuId();
                List<MediaPlayerTrackInfo> languageTracks = fullScreenVideoViewModel.getLanguageTracks();
                List<MediaPlayerTrackInfo> subtitleTracks = fullScreenVideoViewModel.getSubtitleTracks();
                p308oi.p onItemSelected = (p308oi.p) obj3;
                switch (bottomSheetMenuId) {
                    case R.id.player_languages_menu /* 2131364032 */:
                        if (languageTracks != null) {
                            U.E.d(LazyColumnBottomSheet, languageTracks.size(), new K.F(languageTracks, i10), new H0.h(-1677905150, new C4007y(languageTracks, onItemSelected, EnumC3996m.LANGUAGES), true), 4);
                        }
                        break;
                    case R.id.player_options_menu /* 2131364034 */:
                        EnumC3996m[] enumC3996mArr = {EnumC3996m.LANGUAGES, EnumC3996m.SUBTITLES};
                        U.E.d(LazyColumnBottomSheet, 2, new Ck.W(enumC3996mArr, 3), new H0.h(933975307, new C4005w(enumC3996mArr, onItemSelected), true), 4);
                        break;
                    case R.id.player_subtitles_menu_language /* 2131364040 */:
                        if (subtitleTracks != null) {
                            U.E.d(LazyColumnBottomSheet, subtitleTracks.size(), new K.F(subtitleTracks, i10), new H0.h(-1677905150, new C4007y(subtitleTracks, onItemSelected, EnumC3996m.SUBTITLES), true), 4);
                        }
                        break;
                    case R.id.player_subtitles_menu_main /* 2131364041 */:
                        kotlin.jvm.internal.l.g(onItemSelected, "onItemSelected");
                        EnumC3999p.a aVar = EnumC3999p.Companion;
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                        Context contextA = AppleMusicApplication.a.a();
                        aVar.getClass();
                        ArrayList arrayListV = p042bi.o.v(EnumC3999p.ON, EnumC3999p.OFF, EnumC3999p.LANGUAGE);
                        if (new Intent("android.settings.CAPTIONING_SETTINGS").resolveActivity(contextA.getPackageManager()) != null) {
                            arrayListV.add(EnumC3999p.STYLE);
                        }
                        U.E.d(LazyColumnBottomSheet, arrayListV.size(), new Gj.l(arrayListV, 8), new H0.h(-259363338, new com.apple.android.music.player2.r(arrayListV, onItemSelected), true), 4);
                        break;
                }
                return Unit.f62964a;
            case 4:
                return ConcertHubViewModel.initShowTooltip$lambda$1((ConcertHubViewModel) obj2, (C1817a) obj3, (Location) obj);
            case 5:
                if (((Boolean) obj).booleanValue()) {
                    ((ConcertHubLocationPickerFragment.c) obj3).invoke();
                } else {
                    ((InterfaceC7000t0) obj2).setValue(Boolean.TRUE);
                }
                return Unit.f62964a;
            default:
                C1699g.c((Nj.G) obj2, null, null, new p466x0.I((T0.G) obj, (i6) obj3, null), 3);
                return Unit.f62964a;
        }
    }

    public /* synthetic */ d0(Object obj, int i10, Object obj2) {
        this.f1095a = i10;
        this.f1096b = obj;
        this.f1097c = obj2;
    }
}
