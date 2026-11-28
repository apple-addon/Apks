package com.apple.android.music.common;

import android.view.Menu;
import android.view.MenuItem;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.data.emoji.p584db.dao.EmojiDao_Impl;
import com.apple.android.music.data.emoji.p584db.entities.Emoji;
import com.apple.android.music.radio2.RadioViewModel;
import com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19962D;
import kotlin.jvm.internal.C19981l;
import p149Gj.InterfaceC1719j;
import p262M9.C3663h;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.common.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11841e0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42616a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f42617b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f42618c;

    public /* synthetic */ C11841e0(Object obj, int i10, Object obj2) {
        this.f42616a = i10;
        this.f42617b = obj;
        this.f42618c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b8  */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        BottomNavigationView bottomNavigationView;
        MenuItem menuItemFindItem;
        Menu menu;
        Menu menu2;
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM;
        switch (this.f42616a) {
            case 0:
                List list = (List) obj;
                C19981l.m26522d(list);
                List list2 = list;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    bottomNavigationView = (BottomNavigationView) this.f42617b;
                    if (bottomNavigationView != null) {
                        menuItemFindItem = null;
                    } else {
                        menuItemFindItem = null;
                    }
                    Objects.toString(menuItemFindItem);
                    if (menuItemFindItem != null) {
                        if (bottomNavigationView != null) {
                            menu.removeItem(R.id.action_browse_deprecated);
                        }
                        Objects.equals(((MainContentActivity) this.f42618c).f41738r1.f12491a, C3663h.f12490e.get(Integer.valueOf(R.id.action_browse_deprecated)));
                    }
                } else {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (EnumC12179z.NEW == ((C12177y) it.next()).f43902a) {
                        }
                    }
                    bottomNavigationView = (BottomNavigationView) this.f42617b;
                    if (bottomNavigationView != null || (menu2 = bottomNavigationView.getMenu()) == null) {
                        menuItemFindItem = null;
                    } else {
                        menuItemFindItem = menu2.findItem(R.id.action_browse_deprecated);
                    }
                    Objects.toString(menuItemFindItem);
                    if (menuItemFindItem != null) {
                        if (bottomNavigationView != null && (menu = bottomNavigationView.getMenu()) != null) {
                            menu.removeItem(R.id.action_browse_deprecated);
                        }
                        Objects.equals(((MainContentActivity) this.f42618c).f41738r1.f12491a, C3663h.f12490e.get(Integer.valueOf(R.id.action_browse_deprecated)));
                    }
                }
                return Unit.f64582a;
            case 1:
                return Long.valueOf(EmojiDao_Impl.insert$lambda$0((EmojiDao_Impl) this.f42617b, (Emoji) this.f42618c, (InterfaceC21050a) obj));
            case 2:
                return RadioViewModel.refreshForBanner$lambda$26((RadioViewModel) this.f42617b, (InterfaceC9131C) this.f42618c, (String) obj);
            case 3:
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) this.f42617b;
                String str = accountSettingsSubscriptionFragment.f50493b;
                if (C19981l.m26521c((Boolean) obj, Boolean.TRUE) && (manageSubscriptionsBaseVM = accountSettingsSubscriptionFragment.f50498g) != null) {
                    ActivityC9033t activityC9033tRequireActivity = accountSettingsSubscriptionFragment.requireActivity();
                    C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
                    manageSubscriptionsBaseVM.onOfferClicked(activityC9033tRequireActivity, (String) this.f42618c);
                }
                return Unit.f64582a;
            default:
                InterfaceC1719j interfaceC1719j = (InterfaceC1719j) obj;
                C19962D c19962d = (C19962D) this.f42617b;
                if (c19962d.f64585a == -1) {
                    c19962d.f64585a = interfaceC1719j.mo2931a().f78732a;
                }
                ((C19962D) this.f42618c).f64585a = interfaceC1719j.mo2931a().f78733b + 1;
                return "";
        }
    }
}
