package com.apple.android.music.lyrics;

import H0.h;
import J3.B;
import N8.q;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.g;
import androidx.lifecycle.H;
import androidx.lifecycle.K;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.mediaservices.javanative.common.StringVector;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.I0;
import com.apple.android.music.common.actionsheet.C3413e;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.util.LocaleUtil;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import com.apple.android.music.ttml.javanative.LyricsController;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import eightbitlab.com.blurview.BlurTarget;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p202ja.C5120i0;
import p202ja.L0;
import p312p1.i1;
import p338q8.B5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class StaticLyricsFragment extends BaseActivityFragment {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final String f45290H = StaticLyricsFragment.class.getName().concat(".BUNDLE_KEY_LYRICS_METRIC_PAGE_ID");

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final String f45291L = StaticLyricsFragment.class.getName().concat(".BUNDLE_KEY_SERIALIZABLE_METRICS_PROVIDER");

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final String f45292M = StaticLyricsFragment.class.getName().concat(".BUNDLE_KEY_LAUNCH_FROM_CREDITS");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PlaybackItem f45293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f45294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q f45295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public B5 f45296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f45297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f45298f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public StaticLyricsViewModel f45299g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PlayerLyricsViewModel f45300h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public SongInfo.SongInfoPtr f45301j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LyricsController.LyricsControllerPtr f45302k;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f45303x;
    public Boolean l = Boolean.FALSE;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ArrayList f45304y = new ArrayList();

    /* JADX WARN: Code duplicated, block: B:25:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00eb  */
    public static void r1(StaticLyricsFragment staticLyricsFragment, SongInfo.SongInfoPtr songInfoPtr) {
        PlaybackItem playbackItem;
        Boolean boolValueOf;
        String[] strArr;
        StringVector.StringVectorNative stringVectorNativeGenerateLegacyLyricsLinesTranslations;
        if (songInfoPtr != null) {
            staticLyricsFragment.getClass();
            if (songInfoPtr.get() != null) {
                staticLyricsFragment.f45301j = songInfoPtr;
                boolValueOf = Boolean.valueOf(songInfoPtr.get().getAvailableTiming() == Dk.a.None);
                StringVector.StringVectorNative stringVectorNativeGenerateLegacyLyricsLines = songInfoPtr.get().generateLegacyLyricsLines("");
                int size = (int) stringVectorNativeGenerateLegacyLyricsLines.size();
                String[] strArr2 = new String[size];
                for (int i10 = 0; i10 < size; i10++) {
                    strArr2[i10] = stringVectorNativeGenerateLegacyLyricsLines.get(i10);
                }
                if (!songInfoPtr.get().setTranslation(staticLyricsFragment.f45300h.getCurrentSystemLyricsLanguage()) || (stringVectorNativeGenerateLegacyLyricsLinesTranslations = songInfoPtr.get().generateLegacyLyricsLinesTranslations(staticLyricsFragment.f45300h.getCurrentSystemLyricsLanguage(), "")) == null || stringVectorNativeGenerateLegacyLyricsLinesTranslations.size() == 0) {
                    strArr = null;
                } else {
                    int size2 = (int) stringVectorNativeGenerateLegacyLyricsLinesTranslations.size();
                    strArr = new String[size2];
                    for (int i11 = 0; i11 < size2; i11++) {
                        strArr[i11] = stringVectorNativeGenerateLegacyLyricsLinesTranslations.get(i11);
                    }
                }
                staticLyricsFragment.f45299g.setLyrics(strArr2, strArr);
                staticLyricsFragment.f45299g.setLyricsId(songInfoPtr.get().getLyricsId());
                a aVar = staticLyricsFragment.f45297e;
                aVar.f45307f = b.SUCCESS;
                aVar.f45308g = strArr2;
                aVar.f45309h = strArr;
                aVar.g();
                staticLyricsFragment.f45298f = new Date().getTime();
                staticLyricsFragment.f45302k.get().getVisualState().b(staticLyricsFragment.f45301j, 0L);
            } else {
                playbackItem = staticLyricsFragment.f45293a;
                if (playbackItem == null && playbackItem.hasCustomLyrics()) {
                    boolValueOf = Boolean.TRUE;
                    String[] strArrSplit = staticLyricsFragment.f45293a.customLyrics().split("\\R");
                    staticLyricsFragment.f45299g.setLyrics(strArrSplit, null);
                    a aVar2 = staticLyricsFragment.f45297e;
                    aVar2.f45307f = b.SUCCESS;
                    aVar2.f45308g = strArrSplit;
                    aVar2.f45309h = null;
                    aVar2.g();
                } else {
                    staticLyricsFragment.f45301j = null;
                    if (!staticLyricsFragment.canLoadContent()) {
                        C3368b.c cVar = new C3368b.c();
                        cVar.f40223a = staticLyricsFragment.getString(R.string.connect_to_wifi_lyrics_title);
                        cVar.f40224b = staticLyricsFragment.getString(R.string.connect_to_wifi_lyrics_description);
                        staticLyricsFragment.showCommonDialog(cVar);
                    }
                    a aVar3 = staticLyricsFragment.f45297e;
                    aVar3.f45307f = b.ERROR;
                    aVar3.g();
                    boolValueOf = null;
                }
            }
        } else {
            playbackItem = staticLyricsFragment.f45293a;
            if (playbackItem == null) {
                staticLyricsFragment.f45301j = null;
                if (!staticLyricsFragment.canLoadContent()) {
                    C3368b.c cVar2 = new C3368b.c();
                    cVar2.f40223a = staticLyricsFragment.getString(R.string.connect_to_wifi_lyrics_title);
                    cVar2.f40224b = staticLyricsFragment.getString(R.string.connect_to_wifi_lyrics_description);
                    staticLyricsFragment.showCommonDialog(cVar2);
                }
                a aVar4 = staticLyricsFragment.f45297e;
                aVar4.f45307f = b.ERROR;
                aVar4.g();
                boolValueOf = null;
            } else {
                staticLyricsFragment.f45301j = null;
                if (!staticLyricsFragment.canLoadContent()) {
                    C3368b.c cVar3 = new C3368b.c();
                    cVar3.f40223a = staticLyricsFragment.getString(R.string.connect_to_wifi_lyrics_title);
                    cVar3.f40224b = staticLyricsFragment.getString(R.string.connect_to_wifi_lyrics_description);
                    staticLyricsFragment.showCommonDialog(cVar3);
                }
                a aVar5 = staticLyricsFragment.f45297e;
                aVar5.f45307f = b.ERROR;
                aVar5.g();
                boolValueOf = null;
            }
        }
        staticLyricsFragment.invalidateOptionsMenu();
        String str = (boolValueOf != null && boolValueOf.booleanValue()) ? "LyricsStatic" : staticLyricsFragment.f45294b;
        SongInfo.SongInfoPtr songInfoPtr2 = staticLyricsFragment.f45301j;
        String language = songInfoPtr2 != null ? songInfoPtr2.get().getLanguage() : LocaleUtil.getSystemLyricsLanguage();
        q qVar = staticLyricsFragment.f45295c;
        q qVar2 = qVar;
        if (qVar == null) {
            qVar2 = staticLyricsFragment;
        }
        N8.e eVar = new N8.e(str, language, boolValueOf, qVar2);
        com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
        com.apple.android.music.metrics.c.f(eVar, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "showLyrics", null, null, B.b("lyricsType", "static"), null, null);
        if (staticLyricsFragment.l.booleanValue()) {
            String str2 = staticLyricsFragment.f45294b;
            com.apple.android.music.metrics.a aVar6 = new com.apple.android.music.metrics.a("Lyrics", str2, staticLyricsFragment);
            HashMap mapA = N8.e.a("Lyrics", str2);
            mapA.put(Event.PAGE_DISPLAY_TYPE, "cardView");
            com.apple.android.music.metrics.c.i(aVar6, mapA);
            return;
        }
        q qVar3 = staticLyricsFragment.f45295c;
        q qVar4 = staticLyricsFragment;
        if (qVar3 != null) {
            qVar4 = qVar3;
        }
        com.apple.android.music.metrics.c.i(new com.apple.android.music.metrics.a("LyricsStatic", "LyricsStatic", qVar4), null);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageContext() {
        return this.f45303x;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        PlaybackItem playbackItem = this.f45293a;
        if (playbackItem == null || !playbackItem.hasTimeSyncedLyrics()) {
            return 0;
        }
        return R.menu.activity_lyrics;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final RecyclerView getRecyclerView() {
        return this.f45296d.f69609X;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final List<p160h8.a> getTitleScrollListenerViewBundles() {
        return this.f45304y;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f45304y.add(new p160h8.a(R.id.header_container, R.id.header_container, R.id.app_bar_layout));
        this.f45302k = LyricsController.LyricsControllerNative.instance();
        f0 store = getViewModelStore();
        e0.c factory = getDefaultViewModelProviderFactory();
        p374s3.a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        l.g(store, "store");
        l.g(factory, "factory");
        p413u3.d dVarB = B3.b.b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        p445vi.d dVarK = p287ni.a.k(StaticLyricsViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f45299g = (StaticLyricsViewModel) dVarB.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        f0 store2 = getViewModelStore();
        e0.c factory2 = getDefaultViewModelProviderFactory();
        p374s3.a defaultViewModelCreationExtras2 = getDefaultViewModelCreationExtras();
        l.g(store2, "store");
        l.g(factory2, "factory");
        p413u3.d dVarB2 = B3.b.b(defaultViewModelCreationExtras2, "defaultCreationExtras", store2, factory2, defaultViewModelCreationExtras2);
        p445vi.d dVarK2 = p287ni.a.k(PlayerLyricsViewModel.class);
        String strH2 = dVarK2.h();
        if (strH2 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f45300h = (PlayerLyricsViewModel) dVarB2.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH2), dVarK2);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f45293a = (PlaybackItem) arguments.getSerializable("lyrics_contentitem");
            this.f45294b = arguments.getString(f45290H);
            Serializable serializable = arguments.getSerializable(f45291L);
            if (serializable instanceof q) {
                this.f45295c = (q) serializable;
            }
            this.l = Boolean.valueOf(arguments.getBoolean(f45292M));
            this.f45303x = arguments.getString(Event.PAGE_CONTEXT);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f45296d = (B5) g.d(layoutInflater, R.layout.fragment_static_lyrics, viewGroup, false, g.f30585b);
        Context context = getContext();
        PlaybackItem playbackItem = this.f45293a;
        a aVar = new a();
        aVar.f45305d = LayoutInflater.from(context);
        aVar.f45306e = playbackItem;
        aVar.f45308g = new String[0];
        aVar.f45307f = b.LOADING;
        this.f45297e = aVar;
        this.f45296d.f69609X.setAdapter(aVar);
        RecyclerView recyclerView = this.f45296d.f69609X;
        getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        return this.f45296d.f30564d;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
        super.onDestroy();
        this.f45304y.clear();
        LyricsController.LyricsControllerPtr lyricsControllerPtr = this.f45302k;
        if (lyricsControllerPtr != null) {
            lyricsControllerPtr.deallocate();
            this.f45302k = null;
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.share_lyrics_menu_item) {
            C3413e c3413e = new C3413e(getContext(), this.f45293a);
            Bundle bundle = new Bundle();
            bundle.putBoolean("BUNDLE_LYRICS_LOAD_REQUESTED", true);
            c3413e.B0(bundle);
            return true;
        }
        if (itemId != R.id.translations_menu_item) {
            return super.onOptionsItemSelected(menuItem);
        }
        boolean zG = C5120i0.g();
        C5120i0.n(!zG);
        if (!C5120i0.f()) {
            C5120i0.l();
        }
        if (zG) {
            menuItem.setIcon(R.drawable.ic_navbar_translate_24x24);
            menuItem.setTitle(R.string.lyrics_show_translation);
        } else {
            menuItem.setIcon(R.drawable.ic_navbar_translate_on_30x30);
            menuItem.setTitle(R.string.lyrics_hide_translation);
        }
        this.f45297e.g();
        return true;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
        super.onPause();
        if (this.f45301j != null) {
            this.f45302k.get().getVisualState().a(new Date().getTime() - this.f45298f, true);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPrepareOptionsMenu(Menu menu) {
        MenuItem menuItemFindItem = menu.findItem(R.id.translations_menu_item);
        if (menuItemFindItem != null) {
            SongInfo.SongInfoPtr songInfoPtr = this.f45301j;
            if (songInfoPtr == null || songInfoPtr.get() == null) {
                menuItemFindItem.setVisible(false);
                return;
            }
            if (!this.f45301j.get().setTranslation(this.f45300h.getCurrentSystemLyricsLanguage())) {
                menuItemFindItem.setVisible(false);
            } else if (C5120i0.g()) {
                menuItemFindItem.setIcon(R.drawable.ic_navbar_translate_on_30x30);
                menuItemFindItem.setTitle(R.string.lyrics_hide_translation);
            } else {
                menuItemFindItem.setIcon(R.drawable.ic_navbar_translate_24x24);
                menuItemFindItem.setTitle(R.string.lyrics_show_translation);
            }
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        super.onResume();
        if (this.f45301j != null) {
            this.f45298f = new Date().getTime();
            this.f45302k.get().getVisualState().b(this.f45301j, 0L);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.I0.b
    public final void onTitleViewScrolled(int i10, float f10) {
        I0.b bVar = this.titleScrollCallback;
        if (bVar != null) {
            bVar.onTitleViewScrolled(i10, f10);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        ComposeView composeView;
        super.onViewCreated(view, bundle);
        if (!L0.d() && this.f45293a.isExplicit()) {
            C3368b.c cVar = new C3368b.c();
            cVar.f40223a = getString(R.string.explicit_lyrics_dialog_title);
            cVar.f40224b = getString(R.string.explicit_lyrics_dialog_message);
            showCommonDialog(cVar);
            a aVar = this.f45297e;
            aVar.f45307f = b.ERROR;
            aVar.g();
            return;
        }
        this.f45300h.getLyricsResult().observe(getViewLifecycleOwner(), new K<Pair<SongInfo.SongInfoPtr, Exception>>() { // from class: com.apple.android.music.lyrics.StaticLyricsFragment.1
            @Override // androidx.lifecycle.K
            public void onChanged(Pair<SongInfo.SongInfoPtr, Exception> pair) {
                String str = StaticLyricsFragment.f45290H;
                Objects.toString(pair);
                if (pair.getSecond() == null) {
                    StaticLyricsFragment.r1(StaticLyricsFragment.this, pair.getFirst());
                } else {
                    StaticLyricsFragment.r1(StaticLyricsFragment.this, null);
                }
            }
        });
        if (this.f45299g.getLyrics() != null) {
            String[] lyrics = this.f45299g.getLyrics();
            String[] translations = this.f45299g.getTranslations();
            a aVar2 = this.f45297e;
            aVar2.f45307f = b.SUCCESS;
            aVar2.f45308g = lyrics;
            aVar2.f45309h = translations;
            aVar2.g();
        } else {
            a aVar3 = this.f45297e;
            aVar3.f45307f = b.LOADING;
            aVar3.g();
            this.f45300h.loadLyrics(this.f45293a);
        }
        H<Pair<SongInfo.SongInfoPtr, Exception>> liveLyricsResult = this.f45300h.getLyricsResult();
        String currentSystemLyricsLanguage = this.f45300h.getCurrentSystemLyricsLanguage();
        l.g(liveLyricsResult, "liveLyricsResult");
        l.g(currentSystemLyricsLanguage, "currentSystemLyricsLanguage");
        View view2 = getView();
        BlurTarget blurTarget = view2 != null ? (BlurTarget) view2.findViewById(R.id.blur_target) : null;
        View view3 = getView();
        if (view3 != null && (composeView = (ComposeView) view3.findViewById(R.id.floating_app_bar_container)) != null) {
            composeView.setViewCompositionStrategy(i1.c.f67935a);
            composeView.setContent(new h(1791706877, new e(liveLyricsResult, blurTarget, this, currentSystemLyricsLanguage), true));
        }
        com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.d(this.f45296d.f69609X, getViewLifecycleOwner(), getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), true);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final I0.b getCallback() {
        return this;
    }
}
