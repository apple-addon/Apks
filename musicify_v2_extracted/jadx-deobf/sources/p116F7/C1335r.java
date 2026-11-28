package p116F7;

import ai.C8544u;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.account.DialogConnectorViewModel;
import com.apple.android.music.collection.mediaapi.fragment.CollaboratorDetailsFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel;
import com.apple.android.music.common.views.EmojiKeyboard;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.settings.fragment.C14795b;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.settings2.model.NotificationsSettingsViewModel;
import com.apple.android.music.utils.C15508M;
import com.apple.android.music.utils.C15532W;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p089E1.C0953M;
import p262M9.C3671p;
import p292Nj.C4101g;
import p292Nj.C4125s;
import p334Pj.C4677c;
import p457W.C7349r0;
import p457W.InterfaceC7298L;
import p712ja.C19422c;
import p731k8.C19754V;
import p756m0.C20448q;
import p756m0.EnumC20431L;
import p803oi.InterfaceC21233l;
import p843r2.C22902c;
import p850r9.C22938h;
import p926w6.C24318a;
import p926w6.C24320c;
import p974yb.C25370b;

/* JADX INFO: renamed from: F7.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1335r implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4028a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4029b;

    public /* synthetic */ C1335r(Object obj, int i10) {
        this.f4028a = i10;
        this.f4029b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        int i10 = -1;
        Object obj2 = this.f4029b;
        switch (this.f4028a) {
            case 0:
                LibraryAttributes libraryAttributes = (LibraryAttributes) obj;
                MediaEntity mediaEntityCurrentContainer = ((C1341x) obj2).f4040b.currentContainer();
                if (mediaEntityCurrentContainer != null) {
                    mediaEntityCurrentContainer.setLibraryAttributes(libraryAttributes);
                }
                return Unit.f64582a;
            case 1:
                return NotificationsSettingsViewModel.getPreferenceItems$lambda$8$lambda$7((NotificationsSettingsViewModel) obj2, ((Boolean) obj).booleanValue());
            case 2:
                C25370b currentButton = (C25370b) obj;
                C19981l.m26525g(currentButton, "currentButton");
                ((DialogConnectorViewModel) obj2).continueStandardDialog(currentButton);
                C4677c c4677c = C15532W.f52575a;
                C15532W.m19381a(C15508M.f52532a);
                return Unit.f64582a;
            case 3:
                InterfaceC7298L interfaceC7298L = (InterfaceC7298L) ((C7349r0) obj2).f24889L.invoke();
                int itemCount = interfaceC7298L.getItemCount();
                for (int i11 = 0; i11 < itemCount; i11++) {
                    if (interfaceC7298L.mo8790f(i11).equals(obj)) {
                        i10 = i11;
                        return Integer.valueOf(i10);
                    }
                }
                return Integer.valueOf(i10);
            case 4:
                Objects.toString((C22938h) obj);
                ExtensionsKt.m19317w((CollaboratorDetailsFragment) obj2);
                return Unit.f64582a;
            case 5:
                String newVal = (String) obj;
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                C19981l.m26525g(newVal, "newVal");
                ((InterfaceC21233l) obj2).invoke(newVal);
                return Unit.f64582a;
            case 6:
                return BaseActivityFragment.onViewCreated$lambda$1((BaseActivityFragment) obj2, (Boolean) obj);
            case 7:
                String str = (String) obj;
                EmojiKeyboard emojiKeyboard = (EmojiKeyboard) obj2;
                EmojiKeyboardViewModel emojiKeyboardViewModelM16126d1 = emojiKeyboard.m16126d1();
                C19981l.m26522d(str);
                emojiKeyboardViewModelM16126d1.saveEmojiAsRecentlyUsed(str);
                Bundle bundle = new Bundle();
                bundle.putString(EmojiClass.TABLE_NAME, str);
                Unit unit = Unit.f64582a;
                C19754V.m26291d(bundle, emojiKeyboard, "result_emojikeyboard");
                ExtensionsKt.m19317w(emojiKeyboard);
                return Unit.f64582a;
            case 8:
                C24320c c24320c = (C24320c) obj;
                int i12 = LibraryComposeContentFragment.f45610U;
                if ((c24320c != null ? c24320c.f82168a : null) == C24320c.a.REVISION_NUMBER_UPDATE && (c24320c instanceof C24318a)) {
                    C24318a c24318a = (C24318a) c24320c;
                    if (c24318a.f82165c > c24318a.f82164b) {
                        ((LibraryComposeContentFragment) obj2).m16583l(false);
                    }
                }
                return Unit.f64582a;
            case 9:
                return ListenNowEpoxyController.countDownToLiveEvent_delegate$lambda$2$lambda$1((ListenNowEpoxyController) obj2, (C8544u) obj);
            case 10:
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) obj2;
                System.identityHashCode(accountSettingsSubscriptionFragment.f50498g);
                System.identityHashCode(accountSettingsSubscriptionFragment);
                C4101g.m6221c(C0911a.m1575g(accountSettingsSubscriptionFragment), null, null, new C14795b(accountSettingsSubscriptionFragment, null), 3);
                return Unit.f64582a;
            case 11:
                Integer num = (Integer) obj;
                num.getClass();
                int i13 = SettingsFragment.f50859Y;
                C19422c.f62311a.getClass();
                C19422c.m25780f().m25683h(C19422c.f62340v, num);
                SettingsFragment settingsFragment = (SettingsFragment) obj2;
                C3671p.m5699p(C0953M.m1666g(settingsFragment), R.id.settings_list_preference, C22902c.m29230a(new Pair("title", Integer.valueOf(R.string.settings_appearance_theme)), new Pair("default_value", -1), new Pair("selected_value", num), new Pair("preference_key", "key_light_dark_theme"), new Pair("entries", settingsFragment.m19006t1().getThemeOptions()), new Pair("preference_description", settingsFragment.getString(R.string.settings_appearance_theme_description))), settingsFragment.f50872d, null, 8);
                return Unit.f64582a;
            case 12:
                return LoudAuthenticationKt.showLoudAuthPageView$lambda$1((C4125s) obj2, (PageViewResult) obj);
            default:
                C20448q c20448q = (C20448q) obj2;
                EnumC20431L enumC20431L = (EnumC20431L) c20448q.f66407t.getValue();
                EnumC20431L enumC20431L2 = EnumC20431L.Cursor;
                if (enumC20431L == enumC20431L2) {
                    enumC20431L2 = EnumC20431L.None;
                }
                c20448q.m26981w(enumC20431L2);
                return Unit.f64582a;
        }
    }
}
