package com.apple.android.music.common;

import android.view.Menu;
import android.view.MenuItem;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.R;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl;
import com.apple.android.music.data.emoji.db.entities.Emoji;
import com.apple.android.music.radio2.RadioViewModel;
import com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.common.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3457e0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f41425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f41426c;

    public /* synthetic */ C3457e0(Object obj, int i10, Object obj2) {
        this.f41424a = i10;
        this.f41425b = obj;
        this.f41426c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b8  */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        BottomNavigationView bottomNavigationView;
        MenuItem menuItemFindItem;
        Menu menu;
        Menu menu2;
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM;
        switch (this.f41424a) {
            case 0:
                List list = (List) obj;
                kotlin.jvm.internal.l.d(list);
                List list2 = list;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    bottomNavigationView = (BottomNavigationView) this.f41425b;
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
                        Objects.equals(((MainContentActivity) this.f41426c).f40552r1.f12339a, M9.h.f12338e.get(Integer.valueOf(R.id.action_browse_deprecated)));
                    }
                } else {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (EnumC3570z.NEW == ((C3569y) it.next()).f42696a) {
                        }
                    }
                    bottomNavigationView = (BottomNavigationView) this.f41425b;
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
                        Objects.equals(((MainContentActivity) this.f41426c).f40552r1.f12339a, M9.h.f12338e.get(Integer.valueOf(R.id.action_browse_deprecated)));
                    }
                }
                return Unit.f62964a;
            case 1:
                return Long.valueOf(EmojiDao_Impl.insert$lambda$0((EmojiDao_Impl) this.f41425b, (Emoji) this.f41426c, (p295o5.a) obj));
            case 2:
                return RadioViewModel.refreshForBanner$lambda$26((RadioViewModel) this.f41425b, (androidx.lifecycle.C) this.f41426c, (String) obj);
            case 3:
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) this.f41425b;
                String str = accountSettingsSubscriptionFragment.f49126b;
                if (kotlin.jvm.internal.l.c((Boolean) obj, Boolean.TRUE) && (manageSubscriptionsBaseVM = accountSettingsSubscriptionFragment.f49131g) != null) {
                    ActivityC2871t activityC2871tRequireActivity = accountSettingsSubscriptionFragment.requireActivity();
                    kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
                    manageSubscriptionsBaseVM.onOfferClicked(activityC2871tRequireActivity, (String) this.f41426c);
                }
                return Unit.f62964a;
            default:
                Gj.j jVar = (Gj.j) obj;
                kotlin.jvm.internal.D d10 = (kotlin.jvm.internal.D) this.f41425b;
                if (d10.f62967a == -1) {
                    d10.f62967a = jVar.a().f76976a;
                }
                ((kotlin.jvm.internal.D) this.f41426c).f62967a = jVar.a().f76977b + 1;
                return "";
        }
    }
}
