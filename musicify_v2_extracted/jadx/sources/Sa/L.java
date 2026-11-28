package Sa;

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
import p446w0.M4;
import p506z0.C7012z0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class L implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19217b;

    public /* synthetic */ L(Object obj, int i10) {
        this.f19216a = i10;
        this.f19217b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM;
        int i10;
        boolean z10 = true;
        Object obj2 = this.f19217b;
        switch (this.f19216a) {
            case 0:
                return NotificationsSettingsViewModel.getPreferenceItems$lambda$5((NotificationsSettingsViewModel) obj2, ((Boolean) obj).booleanValue());
            case 1:
                String it = (String) obj;
                kotlin.jvm.internal.l.g(it, "it");
                int i11 = ChildAccountCreationPasswordFragment.f43342f;
                ((InterfaceC7000t0) obj2).setValue(it);
                return Unit.f62964a;
            case 2:
                Integer num = (Integer) obj;
                CollaboratorDetailsFragment collaboratorDetailsFragment = (CollaboratorDetailsFragment) obj2;
                if (num != null && num.intValue() == 1) {
                    Loader loader = collaboratorDetailsFragment.f38690c;
                    if (loader != null) {
                        loader.e(true);
                    }
                } else if (num != null && num.intValue() == 5) {
                    ManageCollabViewModel manageCollabViewModelD1 = collaboratorDetailsFragment.d1();
                    Context contextRequireContext = collaboratorDetailsFragment.requireContext();
                    kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
                    ManageCollabViewModel.getRemoveCollabDialogBuilder$default(manageCollabViewModelD1, contextRequireContext, null, null, 6, null).a().show(collaboratorDetailsFragment.getChildFragmentManager(), "b");
                } else if (num != null && num.intValue() == 4) {
                    ManageCollabViewModel manageCollabViewModelD2 = collaboratorDetailsFragment.d1();
                    Context contextRequireContext2 = collaboratorDetailsFragment.requireContext();
                    kotlin.jvm.internal.l.f(contextRequireContext2, "requireContext(...)");
                    MediaEntity collaboratorItem = collaboratorDetailsFragment.d1().getCollaboratorItem();
                    manageCollabViewModelD2.getLeaveCollabDialogBuilder(contextRequireContext2, collaboratorItem != null ? collaboratorItem.getId() : null, null).a().show(collaboratorDetailsFragment.getChildFragmentManager(), "b");
                } else if (num != null && num.intValue() == 8) {
                    collaboratorDetailsFragment.d1().getCollaboratorsListReadOnly();
                }
                return Unit.f62964a;
            case 3:
                p447w1.L clearAndSetSemantics = (p447w1.L) obj;
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                kotlin.jvm.internal.l.g(clearAndSetSemantics, "$this$clearAndSetSemantics");
                String str = (String) obj2;
                if (str != null) {
                    p447w1.H.h(str, clearAndSetSemantics);
                }
                return Unit.f62964a;
            case 4:
                return BaseActivityFragment.onViewCreated$lambda$3((BaseActivityFragment) obj2, (Integer) obj);
            case 5:
                return Boolean.valueOf(LibraryComposeContentFragment.t1((LibraryComposeContentFragment) obj2, (MenuItem) obj));
            case 6:
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) obj2;
                String str2 = accountSettingsSubscriptionFragment.f49126b;
                if (kotlin.jvm.internal.l.c((Boolean) obj, Boolean.TRUE) && (manageSubscriptionsBaseVM = accountSettingsSubscriptionFragment.f49131g) != null) {
                    manageSubscriptionsBaseVM.loadSubscriptionData();
                }
                return Unit.f62964a;
            case 7:
                String id2 = (String) obj;
                kotlin.jvm.internal.l.g(id2, "id");
                int i12 = SocialProfileFragment.f50066g;
                M9.p.p(E1.M.g((SocialProfileFragment) obj2), R.id.action_social_profile, F9.g.d("key_profile_id", id2), null, null, 12);
                return Unit.f62964a;
            case 8:
                X0.e record = (X0.e) obj;
                kotlin.jvm.internal.l.g(record, "$this$record");
                ((X0.c) obj2).Z1();
                return Unit.f62964a;
            default:
                float fFloatValue = ((Float) obj).floatValue();
                M4 m10 = (M4) obj2;
                p425ui.b<Float> bVar = m10.f78386c;
                float fG = p425ui.j.g(fFloatValue, bVar.e().floatValue(), bVar.f().floatValue());
                int i13 = m10.f78384a;
                if (i13 > 0 && (i10 = i13 + 1) >= 0) {
                    float fAbs = fG;
                    float f10 = fAbs;
                    int i14 = 0;
                    while (true) {
                        float fM = O1.q.m(bVar.e().floatValue(), bVar.f().floatValue(), i14 / i10);
                        float f11 = fM - fG;
                        if (Math.abs(f11) <= fAbs) {
                            fAbs = Math.abs(f11);
                            f10 = fM;
                        }
                        if (i14 != i10) {
                            i14++;
                        } else {
                            fG = f10;
                        }
                    }
                }
                C7012z0 c7012z0 = m10.f78387d;
                if (fG == c7012z0.a()) {
                    z10 = false;
                } else {
                    if (fG != c7012z0.a()) {
                        p308oi.l<? super Float, Unit> lVar = m10.f78388e;
                        if (lVar != null) {
                            lVar.invoke(Float.valueOf(fG));
                        } else {
                            m10.d(fG);
                        }
                    }
                    p308oi.a<Unit> aVar = m10.f78385b;
                    if (aVar != null) {
                        aVar.invoke();
                    }
                }
                return Boolean.valueOf(z10);
        }
    }
}
