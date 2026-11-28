package F7;

import Nj.C1699g;
import Nj.C1722s;
import W.L;
import W.r0;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.account.DialogConnectorViewModel;
import com.apple.android.music.collection.mediaapi.fragment.CollaboratorDetailsFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel;
import com.apple.android.music.common.views.EmojiKeyboard;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.settings2.model.NotificationsSettingsViewModel;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.M;
import com.apple.android.music.utils.W;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import p202ja.C5107c;
import p221k8.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4016b;

    public /* synthetic */ r(Object obj, int i10) {
        this.f4015a = i10;
        this.f4016b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        int i10 = -1;
        Object obj2 = this.f4016b;
        switch (this.f4015a) {
            case 0:
                LibraryAttributes libraryAttributes = (LibraryAttributes) obj;
                MediaEntity mediaEntityCurrentContainer = ((x) obj2).f4027b.currentContainer();
                if (mediaEntityCurrentContainer != null) {
                    mediaEntityCurrentContainer.setLibraryAttributes(libraryAttributes);
                }
                return Unit.f62964a;
            case 1:
                return NotificationsSettingsViewModel.getPreferenceItems$lambda$8$lambda$7((NotificationsSettingsViewModel) obj2, ((Boolean) obj).booleanValue());
            case 2:
                p496yb.b currentButton = (p496yb.b) obj;
                kotlin.jvm.internal.l.g(currentButton, "currentButton");
                ((DialogConnectorViewModel) obj2).continueStandardDialog(currentButton);
                Pj.c cVar = W.f51194a;
                W.a(M.f51152a);
                return Unit.f62964a;
            case 3:
                L l = (L) ((r0) obj2).f24568L.invoke();
                int itemCount = l.getItemCount();
                for (int i11 = 0; i11 < itemCount; i11++) {
                    if (l.f(i11).equals(obj)) {
                        i10 = i11;
                        return Integer.valueOf(i10);
                    }
                }
                return Integer.valueOf(i10);
            case 4:
                Objects.toString((p359r9.h) obj);
                ExtensionsKt.w((CollaboratorDetailsFragment) obj2);
                return Unit.f62964a;
            case 5:
                String newVal = (String) obj;
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                kotlin.jvm.internal.l.g(newVal, "newVal");
                ((p308oi.l) obj2).invoke(newVal);
                return Unit.f62964a;
            case 6:
                return BaseActivityFragment.onViewCreated$lambda$1((BaseActivityFragment) obj2, (Boolean) obj);
            case 7:
                String str = (String) obj;
                EmojiKeyboard emojiKeyboard = (EmojiKeyboard) obj2;
                EmojiKeyboardViewModel emojiKeyboardViewModelD1 = emojiKeyboard.d1();
                kotlin.jvm.internal.l.d(str);
                emojiKeyboardViewModelD1.saveEmojiAsRecentlyUsed(str);
                Bundle bundle = new Bundle();
                bundle.putString(EmojiClass.TABLE_NAME, str);
                Unit unit = Unit.f62964a;
                V.d(bundle, emojiKeyboard, "result_emojikeyboard");
                ExtensionsKt.w(emojiKeyboard);
                return Unit.f62964a;
            case 8:
                p452w6.c cVar2 = (p452w6.c) obj;
                int i12 = LibraryComposeContentFragment.f44381U;
                if ((cVar2 != null ? cVar2.f80338a : null) == w6.c.a.REVISION_NUMBER_UPDATE && (cVar2 instanceof p452w6.a)) {
                    p452w6.a aVar = (p452w6.a) cVar2;
                    if (aVar.f80335c > aVar.f80334b) {
                        ((LibraryComposeContentFragment) obj2).l(false);
                    }
                }
                return Unit.f62964a;
            case 9:
                return ListenNowEpoxyController.countDownToLiveEvent_delegate$lambda$2$lambda$1((ListenNowEpoxyController) obj2, (p020ai.u) obj);
            case 10:
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) obj2;
                System.identityHashCode(accountSettingsSubscriptionFragment.f49131g);
                System.identityHashCode(accountSettingsSubscriptionFragment);
                C1699g.c(E.a.g(accountSettingsSubscriptionFragment), null, null, new com.apple.android.music.settings.fragment.b(accountSettingsSubscriptionFragment, null), 3);
                return Unit.f62964a;
            case 11:
                Integer num = (Integer) obj;
                num.getClass();
                int i13 = SettingsFragment.f49489Y;
                C5107c.f60731a.getClass();
                C5107c.f().h(C5107c.f60759v, num);
                SettingsFragment settingsFragment = (SettingsFragment) obj2;
                M9.p.p(E1.M.g(settingsFragment), R.id.settings_list_preference, p352r2.c.a(new Pair("title", Integer.valueOf(R.string.settings_appearance_theme)), new Pair("default_value", -1), new Pair("selected_value", num), new Pair("preference_key", "key_light_dark_theme"), new Pair("entries", settingsFragment.t1().getThemeOptions()), new Pair("preference_description", settingsFragment.getString(R.string.settings_appearance_theme_description))), settingsFragment.f49502d, null, 8);
                return Unit.f62964a;
            case 12:
                return LoudAuthenticationKt.showLoudAuthPageView$lambda$1((C1722s) obj2, (PageViewResult) obj);
            default:
                p251m0.q qVar = (p251m0.q) obj2;
                p251m0.L l10 = (p251m0.L) qVar.f64758t.getValue();
                p251m0.L l11 = p251m0.L.Cursor;
                if (l10 == l11) {
                    l11 = p251m0.L.None;
                }
                qVar.w(l11);
                return Unit.f62964a;
        }
    }
}
