package com.apple.android.music.lyrics;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.databinding.C8878g;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9141K;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.mediaservices.javanative.common.StringVector;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11507I0;
import com.apple.android.music.common.actionsheet.C11663e;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11934a;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.metrics.C13330a;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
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
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p025B3.C0230b;
import p086Dk.EnumC0910a;
import p151H0.C1852h;
import p195J3.C2446B;
import p282N8.C3933e;
import p282N8.InterfaceC3945q;
import p669h8.C18884a;
import p712ja.C19388L0;
import p712ja.C19441i0;
import p808p1.InterfaceC21454i1;
import p829q8.AbstractC21892B5;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class StaticLyricsFragment extends BaseActivityFragment {

    /* JADX INFO: renamed from: H */
    public static final String f46524H = StaticLyricsFragment.class.getName().concat(".BUNDLE_KEY_LYRICS_METRIC_PAGE_ID");

    /* JADX INFO: renamed from: L */
    public static final String f46525L = StaticLyricsFragment.class.getName().concat(".BUNDLE_KEY_SERIALIZABLE_METRICS_PROVIDER");

    /* JADX INFO: renamed from: M */
    public static final String f46526M = StaticLyricsFragment.class.getName().concat(".BUNDLE_KEY_LAUNCH_FROM_CREDITS");

    /* JADX INFO: renamed from: a */
    public PlaybackItem f46527a;

    /* JADX INFO: renamed from: b */
    public String f46528b;

    /* JADX INFO: renamed from: c */
    public InterfaceC3945q f46529c;

    /* JADX INFO: renamed from: d */
    public AbstractC21892B5 f46530d;

    /* JADX INFO: renamed from: e */
    public C13207a f46531e;

    /* JADX INFO: renamed from: f */
    public long f46532f;

    /* JADX INFO: renamed from: g */
    public StaticLyricsViewModel f46533g;

    /* JADX INFO: renamed from: h */
    public PlayerLyricsViewModel f46534h;

    /* JADX INFO: renamed from: j */
    public SongInfo.SongInfoPtr f46535j;

    /* JADX INFO: renamed from: k */
    public LyricsController.LyricsControllerPtr f46536k;

    /* JADX INFO: renamed from: x */
    public String f46538x;

    /* JADX INFO: renamed from: l */
    public Boolean f46537l = Boolean.FALSE;

    /* JADX INFO: renamed from: y */
    public final ArrayList f46539y = new ArrayList();

    /* JADX WARN: Code duplicated, block: B:25:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00eb  */
    /* JADX INFO: renamed from: r1 */
    public static void m16860r1(StaticLyricsFragment staticLyricsFragment, SongInfo.SongInfoPtr songInfoPtr) {
        PlaybackItem playbackItem;
        Boolean boolValueOf;
        String[] strArr;
        StringVector.StringVectorNative stringVectorNativeGenerateLegacyLyricsLinesTranslations;
        if (songInfoPtr != null) {
            staticLyricsFragment.getClass();
            if (songInfoPtr.get() != null) {
                staticLyricsFragment.f46535j = songInfoPtr;
                boolValueOf = Boolean.valueOf(songInfoPtr.get().getAvailableTiming() == EnumC0910a.None);
                StringVector.StringVectorNative stringVectorNativeGenerateLegacyLyricsLines = songInfoPtr.get().generateLegacyLyricsLines("");
                int size = (int) stringVectorNativeGenerateLegacyLyricsLines.size();
                String[] strArr2 = new String[size];
                for (int i10 = 0; i10 < size; i10++) {
                    strArr2[i10] = stringVectorNativeGenerateLegacyLyricsLines.get(i10);
                }
                if (!songInfoPtr.get().setTranslation(staticLyricsFragment.f46534h.getCurrentSystemLyricsLanguage()) || (stringVectorNativeGenerateLegacyLyricsLinesTranslations = songInfoPtr.get().generateLegacyLyricsLinesTranslations(staticLyricsFragment.f46534h.getCurrentSystemLyricsLanguage(), "")) == null || stringVectorNativeGenerateLegacyLyricsLinesTranslations.size() == 0) {
                    strArr = null;
                } else {
                    int size2 = (int) stringVectorNativeGenerateLegacyLyricsLinesTranslations.size();
                    strArr = new String[size2];
                    for (int i11 = 0; i11 < size2; i11++) {
                        strArr[i11] = stringVectorNativeGenerateLegacyLyricsLinesTranslations.get(i11);
                    }
                }
                staticLyricsFragment.f46533g.setLyrics(strArr2, strArr);
                staticLyricsFragment.f46533g.setLyricsId(songInfoPtr.get().getLyricsId());
                C13207a c13207a = staticLyricsFragment.f46531e;
                c13207a.f46542f = EnumC13208b.SUCCESS;
                c13207a.f46543g = strArr2;
                c13207a.f46544h = strArr;
                c13207a.m13533g();
                staticLyricsFragment.f46532f = new Date().getTime();
                staticLyricsFragment.f46536k.get().getVisualState().m19233b(staticLyricsFragment.f46535j, 0L);
            } else {
                playbackItem = staticLyricsFragment.f46527a;
                if (playbackItem == null && playbackItem.hasCustomLyrics()) {
                    boolValueOf = Boolean.TRUE;
                    String[] strArrSplit = staticLyricsFragment.f46527a.customLyrics().split("\\R");
                    staticLyricsFragment.f46533g.setLyrics(strArrSplit, null);
                    C13207a c13207a2 = staticLyricsFragment.f46531e;
                    c13207a2.f46542f = EnumC13208b.SUCCESS;
                    c13207a2.f46543g = strArrSplit;
                    c13207a2.f46544h = null;
                    c13207a2.m13533g();
                } else {
                    staticLyricsFragment.f46535j = null;
                    if (!staticLyricsFragment.canLoadContent()) {
                        C11378b.c cVar = new C11378b.c();
                        cVar.f41406a = staticLyricsFragment.getString(R.string.connect_to_wifi_lyrics_title);
                        cVar.f41407b = staticLyricsFragment.getString(R.string.connect_to_wifi_lyrics_description);
                        staticLyricsFragment.showCommonDialog(cVar);
                    }
                    C13207a c13207a3 = staticLyricsFragment.f46531e;
                    c13207a3.f46542f = EnumC13208b.ERROR;
                    c13207a3.m13533g();
                    boolValueOf = null;
                }
            }
        } else {
            playbackItem = staticLyricsFragment.f46527a;
            if (playbackItem == null) {
                staticLyricsFragment.f46535j = null;
                if (!staticLyricsFragment.canLoadContent()) {
                    C11378b.c cVar2 = new C11378b.c();
                    cVar2.f41406a = staticLyricsFragment.getString(R.string.connect_to_wifi_lyrics_title);
                    cVar2.f41407b = staticLyricsFragment.getString(R.string.connect_to_wifi_lyrics_description);
                    staticLyricsFragment.showCommonDialog(cVar2);
                }
                C13207a c13207a4 = staticLyricsFragment.f46531e;
                c13207a4.f46542f = EnumC13208b.ERROR;
                c13207a4.m13533g();
                boolValueOf = null;
            } else {
                staticLyricsFragment.f46535j = null;
                if (!staticLyricsFragment.canLoadContent()) {
                    C11378b.c cVar3 = new C11378b.c();
                    cVar3.f41406a = staticLyricsFragment.getString(R.string.connect_to_wifi_lyrics_title);
                    cVar3.f41407b = staticLyricsFragment.getString(R.string.connect_to_wifi_lyrics_description);
                    staticLyricsFragment.showCommonDialog(cVar3);
                }
                C13207a c13207a5 = staticLyricsFragment.f46531e;
                c13207a5.f46542f = EnumC13208b.ERROR;
                c13207a5.m13533g();
                boolValueOf = null;
            }
        }
        staticLyricsFragment.invalidateOptionsMenu();
        String str = (boolValueOf != null && boolValueOf.booleanValue()) ? "LyricsStatic" : staticLyricsFragment.f46528b;
        SongInfo.SongInfoPtr songInfoPtr2 = staticLyricsFragment.f46535j;
        String language = songInfoPtr2 != null ? songInfoPtr2.get().getLanguage() : LocaleUtil.getSystemLyricsLanguage();
        InterfaceC3945q interfaceC3945q = staticLyricsFragment.f46529c;
        InterfaceC3945q interfaceC3945q2 = interfaceC3945q;
        if (interfaceC3945q == null) {
            interfaceC3945q2 = staticLyricsFragment;
        }
        C3933e c3933e = new C3933e(str, language, boolValueOf, interfaceC3945q2);
        EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
        C13332c.m16935f(c3933e, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "showLyrics", null, null, C2446B.m3848b("lyricsType", "static"), null, null);
        if (staticLyricsFragment.f46537l.booleanValue()) {
            String str2 = staticLyricsFragment.f46528b;
            C13330a c13330a = new C13330a("Lyrics", str2, staticLyricsFragment);
            HashMap mapM6041a = C3933e.m6041a("Lyrics", str2);
            mapM6041a.put(Event.PAGE_DISPLAY_TYPE, "cardView");
            C13332c.m16938i(c13330a, mapM6041a);
            return;
        }
        InterfaceC3945q interfaceC3945q3 = staticLyricsFragment.f46529c;
        InterfaceC3945q interfaceC3945q4 = staticLyricsFragment;
        if (interfaceC3945q3 != null) {
            interfaceC3945q4 = interfaceC3945q3;
        }
        C13332c.m16938i(new C13330a("LyricsStatic", "LyricsStatic", interfaceC3945q4), null);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return this.f46538x;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        PlaybackItem playbackItem = this.f46527a;
        if (playbackItem == null || !playbackItem.hasTimeSyncedLyrics()) {
            return 0;
        }
        return R.menu.activity_lyrics;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final RecyclerView getRecyclerView() {
        return this.f46530d.f71317X;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final List<C18884a> getTitleScrollListenerViewBundles() {
        return this.f46539y;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f46539y.add(new C18884a(R.id.header_container, R.id.header_container, R.id.app_bar_layout));
        this.f46536k = LyricsController.LyricsControllerNative.instance();
        C9167f0 store = getViewModelStore();
        C9165e0.c factory = getDefaultViewModelProviderFactory();
        AbstractC23015a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        C19981l.m26525g(store, "store");
        C19981l.m26525g(factory, "factory");
        C23411d c23411dM480b = C0230b.m480b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(StaticLyricsViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f46533g = (StaticLyricsViewModel) c23411dM480b.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        C9167f0 store2 = getViewModelStore();
        C9165e0.c factory2 = getDefaultViewModelProviderFactory();
        AbstractC23015a defaultViewModelCreationExtras2 = getDefaultViewModelCreationExtras();
        C19981l.m26525g(store2, "store");
        C19981l.m26525g(factory2, "factory");
        C23411d c23411dM480b2 = C0230b.m480b(defaultViewModelCreationExtras2, "defaultCreationExtras", store2, factory2, defaultViewModelCreationExtras2);
        InterfaceC23815d interfaceC23815dM27454k2 = C20883a.m27454k(PlayerLyricsViewModel.class);
        String strMo26514h2 = interfaceC23815dM27454k2.mo26514h();
        if (strMo26514h2 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f46534h = (PlayerLyricsViewModel) c23411dM480b2.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h2), interfaceC23815dM27454k2);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f46527a = (PlaybackItem) arguments.getSerializable("lyrics_contentitem");
            this.f46528b = arguments.getString(f46524H);
            Serializable serializable = arguments.getSerializable(f46525L);
            if (serializable instanceof InterfaceC3945q) {
                this.f46529c = (InterfaceC3945q) serializable;
            }
            this.f46537l = Boolean.valueOf(arguments.getBoolean(f46526M));
            this.f46538x = arguments.getString(Event.PAGE_CONTEXT);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f46530d = (AbstractC21892B5) C8878g.m11715d(layoutInflater, R.layout.fragment_static_lyrics, viewGroup, false, C8878g.f31039b);
        Context context = getContext();
        PlaybackItem playbackItem = this.f46527a;
        C13207a c13207a = new C13207a();
        c13207a.f46540d = LayoutInflater.from(context);
        c13207a.f46541e = playbackItem;
        c13207a.f46543g = new String[0];
        c13207a.f46542f = EnumC13208b.LOADING;
        this.f46531e = c13207a;
        this.f46530d.f71317X.setAdapter(c13207a);
        RecyclerView recyclerView = this.f46530d.f71317X;
        getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        return this.f46530d.f31017d;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroy() {
        super.onDestroy();
        this.f46539y.clear();
        LyricsController.LyricsControllerPtr lyricsControllerPtr = this.f46536k;
        if (lyricsControllerPtr != null) {
            lyricsControllerPtr.deallocate();
            this.f46536k = null;
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.share_lyrics_menu_item) {
            C11663e c11663e = new C11663e(getContext(), this.f46527a);
            Bundle bundle = new Bundle();
            bundle.putBoolean("BUNDLE_LYRICS_LOAD_REQUESTED", true);
            c11663e.m15926B0(bundle);
            return true;
        }
        if (itemId != R.id.translations_menu_item) {
            return super.onOptionsItemSelected(menuItem);
        }
        boolean zM25795g = C19441i0.m25795g();
        C19441i0.m25802n(!zM25795g);
        if (!C19441i0.m25794f()) {
            C19441i0.m25800l();
        }
        if (zM25795g) {
            menuItem.setIcon(R.drawable.ic_navbar_translate_24x24);
            menuItem.setTitle(R.string.lyrics_show_translation);
        } else {
            menuItem.setIcon(R.drawable.ic_navbar_translate_on_30x30);
            menuItem.setTitle(R.string.lyrics_hide_translation);
        }
        this.f46531e.m13533g();
        return true;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPause() {
        super.onPause();
        if (this.f46535j != null) {
            this.f46536k.get().getVisualState().m19232a(new Date().getTime() - this.f46532f, true);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPrepareOptionsMenu(Menu menu) {
        MenuItem menuItemFindItem = menu.findItem(R.id.translations_menu_item);
        if (menuItemFindItem != null) {
            SongInfo.SongInfoPtr songInfoPtr = this.f46535j;
            if (songInfoPtr == null || songInfoPtr.get() == null) {
                menuItemFindItem.setVisible(false);
                return;
            }
            if (!this.f46535j.get().setTranslation(this.f46534h.getCurrentSystemLyricsLanguage())) {
                menuItemFindItem.setVisible(false);
            } else if (C19441i0.m25795g()) {
                menuItemFindItem.setIcon(R.drawable.ic_navbar_translate_on_30x30);
                menuItemFindItem.setTitle(R.string.lyrics_hide_translation);
            } else {
                menuItemFindItem.setIcon(R.drawable.ic_navbar_translate_24x24);
                menuItemFindItem.setTitle(R.string.lyrics_show_translation);
            }
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        super.onResume();
        if (this.f46535j != null) {
            this.f46532f = new Date().getTime();
            this.f46536k.get().getVisualState().m19233b(this.f46535j, 0L);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.C11507I0.b
    public final void onTitleViewScrolled(int i10, float f10) {
        C11507I0.b bVar = this.titleScrollCallback;
        if (bVar != null) {
            bVar.onTitleViewScrolled(i10, f10);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        ComposeView composeView;
        super.onViewCreated(view, bundle);
        if (!C19388L0.m25697d() && this.f46527a.isExplicit()) {
            C11378b.c cVar = new C11378b.c();
            cVar.f41406a = getString(R.string.explicit_lyrics_dialog_title);
            cVar.f41407b = getString(R.string.explicit_lyrics_dialog_message);
            showCommonDialog(cVar);
            C13207a c13207a = this.f46531e;
            c13207a.f46542f = EnumC13208b.ERROR;
            c13207a.m13533g();
            return;
        }
        this.f46534h.getLyricsResult().observe(getViewLifecycleOwner(), new InterfaceC9141K<Pair<SongInfo.SongInfoPtr, Exception>>() { // from class: com.apple.android.music.lyrics.StaticLyricsFragment.1
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Pair<SongInfo.SongInfoPtr, Exception> pair) {
                String str = StaticLyricsFragment.f46524H;
                Objects.toString(pair);
                if (pair.getSecond() == null) {
                    StaticLyricsFragment.m16860r1(StaticLyricsFragment.this, pair.getFirst());
                } else {
                    StaticLyricsFragment.m16860r1(StaticLyricsFragment.this, null);
                }
            }
        });
        if (this.f46533g.getLyrics() != null) {
            String[] lyrics = this.f46533g.getLyrics();
            String[] translations = this.f46533g.getTranslations();
            C13207a c13207a2 = this.f46531e;
            c13207a2.f46542f = EnumC13208b.SUCCESS;
            c13207a2.f46543g = lyrics;
            c13207a2.f46544h = translations;
            c13207a2.m13533g();
        } else {
            C13207a c13207a3 = this.f46531e;
            c13207a3.f46542f = EnumC13208b.LOADING;
            c13207a3.m13533g();
            this.f46534h.loadLyrics(this.f46527a);
        }
        AbstractC9138H<Pair<SongInfo.SongInfoPtr, Exception>> liveLyricsResult = this.f46534h.getLyricsResult();
        String currentSystemLyricsLanguage = this.f46534h.getCurrentSystemLyricsLanguage();
        C19981l.m26525g(liveLyricsResult, "liveLyricsResult");
        C19981l.m26525g(currentSystemLyricsLanguage, "currentSystemLyricsLanguage");
        View view2 = getView();
        BlurTarget blurTarget = view2 != null ? (BlurTarget) view2.findViewById(R.id.blur_target) : null;
        View view3 = getView();
        if (view3 != null && (composeView = (ComposeView) view3.findViewById(R.id.floating_app_bar_container)) != null) {
            composeView.setViewCompositionStrategy(InterfaceC21454i1.c.f69620a);
            composeView.setContent(new C1852h(1791706877, new C13211e(liveLyricsResult, blurTarget, this, currentSystemLyricsLanguage), true));
        }
        C11934a.m16097d(this.f46530d.f71317X, getViewLifecycleOwner(), getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), true);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final C11507I0.b getCallback() {
        return this;
    }
}
