package p388Sa;

import android.content.Context;
import android.view.MenuItem;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.CollaboratorDetailsFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationPasswordFragment;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.settings2.model.NotificationsSettingsViewModel;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p118F9.C1361g;
import p262M9.C3671p;
import p295O1.C4303q;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p902ui.C23539j;
import p902ui.InterfaceC23531b;
import p920w0.C23953M4;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import p984z0.C25641z0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Sa.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5775L implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19463a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19464b;

    public /* synthetic */ C5775L(Object obj, int i10) {
        this.f19463a = i10;
        this.f19464b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM;
        int i10;
        boolean z10 = true;
        Object obj2 = this.f19464b;
        switch (this.f19463a) {
            case 0:
                return NotificationsSettingsViewModel.getPreferenceItems$lambda$5((NotificationsSettingsViewModel) obj2, ((Boolean) obj).booleanValue());
            case 1:
                String it = (String) obj;
                C19981l.m26525g(it, "it");
                int i11 = ChildAccountCreationPasswordFragment.f44560f;
                ((InterfaceC25623t0) obj2).setValue(it);
                return Unit.f64582a;
            case 2:
                Integer num = (Integer) obj;
                CollaboratorDetailsFragment collaboratorDetailsFragment = (CollaboratorDetailsFragment) obj2;
                if (num != null && num.intValue() == 1) {
                    Loader loader = collaboratorDetailsFragment.f39861c;
                    if (loader != null) {
                        loader.m16163e(true);
                    }
                } else if (num != null && num.intValue() == 5) {
                    ManageCollabViewModel manageCollabViewModelM15464d1 = collaboratorDetailsFragment.m15464d1();
                    Context contextRequireContext = collaboratorDetailsFragment.requireContext();
                    C19981l.m26524f(contextRequireContext, "requireContext(...)");
                    ManageCollabViewModel.getRemoveCollabDialogBuilder$default(manageCollabViewModelM15464d1, contextRequireContext, null, null, 6, null).mo15725a().show(collaboratorDetailsFragment.getChildFragmentManager(), "b");
                } else if (num != null && num.intValue() == 4) {
                    ManageCollabViewModel manageCollabViewModelM15464d2 = collaboratorDetailsFragment.m15464d1();
                    Context contextRequireContext2 = collaboratorDetailsFragment.requireContext();
                    C19981l.m26524f(contextRequireContext2, "requireContext(...)");
                    MediaEntity collaboratorItem = collaboratorDetailsFragment.m15464d1().getCollaboratorItem();
                    manageCollabViewModelM15464d2.getLeaveCollabDialogBuilder(contextRequireContext2, collaboratorItem != null ? collaboratorItem.getId() : null, null).mo15725a().show(collaboratorDetailsFragment.getChildFragmentManager(), "b");
                } else if (num != null && num.intValue() == 8) {
                    collaboratorDetailsFragment.m15464d1().getCollaboratorsListReadOnly();
                }
                return Unit.f64582a;
            case 3:
                InterfaceC24253L clearAndSetSemantics = (InterfaceC24253L) obj;
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                C19981l.m26525g(clearAndSetSemantics, "$this$clearAndSetSemantics");
                String str = (String) obj2;
                if (str != null) {
                    C24249H.m30468h(str, clearAndSetSemantics);
                }
                return Unit.f64582a;
            case 4:
                return BaseActivityFragment.onViewCreated$lambda$3((BaseActivityFragment) obj2, (Integer) obj);
            case 5:
                return Boolean.valueOf(LibraryComposeContentFragment.m16644t1((LibraryComposeContentFragment) obj2, (MenuItem) obj));
            case 6:
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) obj2;
                String str2 = accountSettingsSubscriptionFragment.f50493b;
                if (C19981l.m26521c((Boolean) obj, Boolean.TRUE) && (manageSubscriptionsBaseVM = accountSettingsSubscriptionFragment.f50498g) != null) {
                    manageSubscriptionsBaseVM.loadSubscriptionData();
                }
                return Unit.f64582a;
            case 7:
                String id2 = (String) obj;
                C19981l.m26525g(id2, "id");
                int i12 = SocialProfileFragment.f51437g;
                C3671p.m5699p(C0953M.m1666g((SocialProfileFragment) obj2), R.id.action_social_profile, C1361g.m2291d("key_profile_id", id2), null, null, 12);
                return Unit.f64582a;
            case 8:
                InterfaceC7568e record = (InterfaceC7568e) obj;
                C19981l.m26525g(record, "$this$record");
                ((InterfaceC7566c) obj2).mo10035Z1();
                return Unit.f64582a;
            default:
                float fFloatValue = ((Float) obj).floatValue();
                C23953M4 c23953m4 = (C23953M4) obj2;
                InterfaceC23531b<Float> interfaceC23531b = c23953m4.f80163c;
                float fM29859g = C23539j.m29859g(fFloatValue, interfaceC23531b.mo29855e().floatValue(), interfaceC23531b.mo29856f().floatValue());
                int i13 = c23953m4.f80161a;
                if (i13 > 0 && (i10 = i13 + 1) >= 0) {
                    float fAbs = fM29859g;
                    float f10 = fAbs;
                    int i14 = 0;
                    while (true) {
                        float fM6514m = C4303q.m6514m(interfaceC23531b.mo29855e().floatValue(), interfaceC23531b.mo29856f().floatValue(), i14 / i10);
                        float f11 = fM6514m - fM29859g;
                        if (Math.abs(f11) <= fAbs) {
                            fAbs = Math.abs(f11);
                            f10 = fM6514m;
                        }
                        if (i14 != i10) {
                            i14++;
                        } else {
                            fM29859g = f10;
                        }
                    }
                }
                C25641z0 c25641z0 = c23953m4.f80164d;
                if (fM29859g == c25641z0.mo31756a()) {
                    z10 = false;
                } else {
                    if (fM29859g != c25641z0.mo31756a()) {
                        InterfaceC21233l<? super Float, Unit> interfaceC21233l = c23953m4.f80165e;
                        if (interfaceC21233l != null) {
                            interfaceC21233l.invoke(Float.valueOf(fM29859g));
                        } else {
                            c23953m4.m30298d(fM29859g);
                        }
                    }
                    InterfaceC21222a<Unit> interfaceC21222a = c23953m4.f80162b;
                    if (interfaceC21222a != null) {
                        interfaceC21222a.invoke();
                    }
                }
                return Boolean.valueOf(z10);
        }
    }
}
