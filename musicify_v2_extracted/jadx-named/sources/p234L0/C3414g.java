package p234L0;

import ai.C8540q;
import ai.C8541r;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1;
import com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl;
import com.apple.android.music.player.EnumC13614O;
import com.apple.android.music.profiles2.ArtistViewModel;
import com.apple.android.music.settings.fragment.GiftCardRedeemDialog;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.settings2.model.AbstractC15100b;
import com.apple.android.music.widget.charts.C15643a;
import com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel;
import com.apple.mediaservices.amsuikit.pageview.controls.C16020j;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import nc.C20795n;
import p089E1.C0953M;
import p118F9.C1357c;
import p151H0.C1852h;
import p262M9.C3671p;
import p418U.InterfaceC6502E;
import p712ja.C19441i0;
import p803oi.InterfaceC21233l;
import p843r2.C22902c;
import p984z0.InterfaceC25623t0;
import p985z1.C25659Q;

/* JADX INFO: renamed from: L0.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3414g implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11450a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f11451b;

    public /* synthetic */ C3414g(Object obj, int i10) {
        this.f11450a = i10;
        this.f11451b = obj;
    }

    /* JADX WARN: Type inference failed for: r9v4, types: [kotlin.jvm.internal.k, oi.l] */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object objM11033a;
        Object obj2 = this.f11451b;
        switch (this.f11450a) {
            case 0:
                InterfaceC3421n interfaceC3421n = ((C3419l) obj2).f11467c;
                return Boolean.valueOf(interfaceC3421n != null ? interfaceC3421n.mo5327a(obj) : true);
            case 1:
                Integer num = (Integer) obj;
                num.getClass();
                ((AbstractC15100b.b.d) ((AbstractC15100b.b) obj2)).f51343g.invoke(num);
                return Unit.f64582a;
            case 2:
                C25659Q it = (C25659Q) obj;
                C19981l.m26525g(it, "it");
                ((InterfaceC25623t0) obj2).setValue(it);
                return Unit.f64582a;
            case 3:
                Integer num2 = (Integer) obj;
                int i10 = CollaboratorsFragment.f39869c;
                CollaboratorsFragment collaboratorsFragment = (CollaboratorsFragment) obj2;
                collaboratorsFragment.getClass();
                if (num2 != null && num2.intValue() == 1) {
                    collaboratorsFragment.showLoader(true);
                } else if (num2 != null && num2.intValue() == 8) {
                    collaboratorsFragment.m15474r1().getCollaboratorsListReadOnly();
                }
                return Unit.f64582a;
            case 4:
                return MusicContentFragment$initializePlayerUI$1.onChanged$lambda$1((MusicContentFragment) obj2, (Integer) obj);
            case 5:
                return MediaApiPlaylistSearchSessionImpl.searchPlaylistItemsInLibrary$lambda$2((MediaApiPlaylistSearchSessionImpl) obj2, (Throwable) obj);
            case 6:
                if (((Boolean) obj).booleanValue()) {
                    ((GiftCardRedeemDialog) obj2).dismiss();
                }
                return Unit.f64582a;
            case 7:
                Integer num3 = (Integer) obj;
                int iIntValue = num3.intValue();
                int i11 = SettingsFragment.f50859Y;
                try {
                    objM11033a = (EnumC13614O) EnumC13614O.m17257a().get(iIntValue);
                    break;
                } catch (Throwable th2) {
                    objM11033a = C8541r.m11033a(th2);
                }
                Object obj3 = EnumC13614O.LYRICS;
                if (objM11033a instanceof C8540q.a) {
                    objM11033a = obj3;
                }
                C19441i0.m25799k((EnumC13614O) objM11033a);
                SettingsFragment settingsFragment = (SettingsFragment) obj2;
                C3671p.m5699p(C0953M.m1666g(settingsFragment), R.id.settings_list_preference, C22902c.m29230a(new Pair("title", Integer.valueOf(R.string.settings_lyrics_larger_text_dialog_title)), new Pair("default_value", Integer.valueOf(C19441i0.f62426j)), new Pair("selected_value", num3), new Pair("preference_key", "key_player_lyrics_larger_text_option_int"), new Pair("entries", settingsFragment.m19006t1().getLyricsOptions()), new Pair("preference_description", settingsFragment.getString(R.string.settings_lyrics_larger_text_preference_summary))), settingsFragment.f50872d, null, 8);
                return Unit.f64582a;
            case 8:
                return ArtistViewModel.getPageResponse$lambda$8((ArtistViewModel) obj2, (Throwable) obj);
            default:
                InterfaceC6502E LazyColumn = (InterfaceC6502E) obj;
                C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                C15643a c15643a = (C15643a) obj2;
                int i12 = 0;
                for (Object obj4 : c15643a.m19508g1().getChartSections()) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        C10076o.m14396z();
                        throw null;
                    }
                    ChartsWidgetConfigViewModel.C15629a c15629a = (ChartsWidgetConfigViewModel.C15629a) obj4;
                    if (i12 > 0) {
                        InterfaceC6502E.m8744f(LazyColumn, C1357c.m2282a(i12, "spacer_"), C20795n.f67508a, 2);
                    }
                    LazyColumn.mo8746e(C1357c.m2282a(i12, "header_"), new C1852h(-1028548841, new C15643a.b(c15629a, c15643a), true));
                    ArrayList arrayList = c15629a.f52979c;
                    LazyColumn.mo8745b(arrayList.size(), new C15643a.d(new C16020j(i12, 1), arrayList), new C15643a.e(arrayList), new C1852h(2039820996, new C15643a.f(arrayList, c15629a, c15643a), true));
                    i12 = i13;
                }
                return Unit.f64582a;
        }
    }
}
