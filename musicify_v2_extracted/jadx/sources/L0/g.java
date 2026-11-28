package L0;

import E1.M;
import U.E;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1;
import com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl;
import com.apple.android.music.player.O;
import com.apple.android.music.profiles2.ArtistViewModel;
import com.apple.android.music.settings.fragment.GiftCardRedeemDialog;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import p202ja.C5120i0;
import p506z0.InterfaceC7000t0;
import p507z1.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11325b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f11324a = i10;
        this.f11325b = obj;
    }

    /* JADX WARN: Type inference failed for: r9v4, types: [kotlin.jvm.internal.k, oi.l] */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object objA;
        Object obj2 = this.f11325b;
        switch (this.f11324a) {
            case 0:
                n nVar = ((l) obj2).f11341c;
                return Boolean.valueOf(nVar != null ? nVar.a(obj) : true);
            case 1:
                Integer num = (Integer) obj;
                num.getClass();
                ((com.apple.android.music.settings2.model.b.AbstractC0601b.d) ((com.apple.android.music.settings2.model.b.AbstractC0601b) obj2)).f49972g.invoke(num);
                return Unit.f62964a;
            case 2:
                Q it = (Q) obj;
                kotlin.jvm.internal.l.g(it, "it");
                ((InterfaceC7000t0) obj2).setValue(it);
                return Unit.f62964a;
            case 3:
                Integer num2 = (Integer) obj;
                int i10 = CollaboratorsFragment.f38698c;
                CollaboratorsFragment collaboratorsFragment = (CollaboratorsFragment) obj2;
                collaboratorsFragment.getClass();
                if (num2 != null && num2.intValue() == 1) {
                    collaboratorsFragment.showLoader(true);
                } else if (num2 != null && num2.intValue() == 8) {
                    collaboratorsFragment.r1().getCollaboratorsListReadOnly();
                }
                return Unit.f62964a;
            case 4:
                return MusicContentFragment$initializePlayerUI$1.onChanged$lambda$1((MusicContentFragment) obj2, (Integer) obj);
            case 5:
                return MediaApiPlaylistSearchSessionImpl.searchPlaylistItemsInLibrary$lambda$2((MediaApiPlaylistSearchSessionImpl) obj2, (Throwable) obj);
            case 6:
                if (((Boolean) obj).booleanValue()) {
                    ((GiftCardRedeemDialog) obj2).dismiss();
                }
                return Unit.f62964a;
            case 7:
                Integer num3 = (Integer) obj;
                int iIntValue = num3.intValue();
                int i11 = SettingsFragment.f49489Y;
                try {
                    objA = (O) O.a().get(iIntValue);
                    break;
                } catch (Throwable th2) {
                    objA = p020ai.r.a(th2);
                }
                Object obj3 = O.LYRICS;
                if (objA instanceof ai.q.a) {
                    objA = obj3;
                }
                C5120i0.k((O) objA);
                SettingsFragment settingsFragment = (SettingsFragment) obj2;
                M9.p.p(M.g(settingsFragment), R.id.settings_list_preference, p352r2.c.a(new Pair("title", Integer.valueOf(R.string.settings_lyrics_larger_text_dialog_title)), new Pair("default_value", Integer.valueOf(C5120i0.f60843j)), new Pair("selected_value", num3), new Pair("preference_key", "key_player_lyrics_larger_text_option_int"), new Pair("entries", settingsFragment.t1().getLyricsOptions()), new Pair("preference_description", settingsFragment.getString(R.string.settings_lyrics_larger_text_preference_summary))), settingsFragment.f49502d, null, 8);
                return Unit.f62964a;
            case 8:
                return ArtistViewModel.getPageResponse$lambda$8((ArtistViewModel) obj2, (Throwable) obj);
            default:
                E LazyColumn = (E) obj;
                kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                com.apple.android.music.widget.charts.a aVar = (com.apple.android.music.widget.charts.a) obj2;
                int i12 = 0;
                for (Object obj4 : aVar.g1().getChartSections()) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        p042bi.o.z();
                        throw null;
                    }
                    ChartsWidgetConfigViewModel.a aVar2 = (ChartsWidgetConfigViewModel.a) obj4;
                    if (i12 > 0) {
                        E.f(LazyColumn, F9.c.a(i12, "spacer_"), p281nc.n.f65852a, 2);
                    }
                    LazyColumn.e(F9.c.a(i12, "header_"), new H0.h(-1028548841, new com.apple.android.music.widget.charts.a.b(aVar2, aVar), true));
                    ArrayList arrayList = aVar2.f51591c;
                    LazyColumn.b(arrayList.size(), new com.apple.android.music.widget.charts.a.d(new com.apple.mediaservices.amsuikit.pageview.controls.j(i12, 1), arrayList), new com.apple.android.music.widget.charts.a.e(arrayList), new H0.h(2039820996, new com.apple.android.music.widget.charts.a.f(arrayList, aVar2, aVar), true));
                    i12 = i13;
                }
                return Unit.f62964a;
        }
    }
}
