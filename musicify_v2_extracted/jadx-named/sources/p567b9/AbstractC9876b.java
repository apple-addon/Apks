package p567b9;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import com.apple.android.music.utils.C15495G;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p212K.C2996b0;
import p234L0.C3408a;

/* JADX INFO: renamed from: b9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lb9/b;", "Lb9/Z;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class AbstractC9876b extends AbstractC9873Z {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f36023d = 0;

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (m14175t1().getChildAccountToCreate() == null) {
            FamilyViewModel familyViewModelM14175t1 = m14175t1();
            ChildAccount childAccount = new ChildAccount();
            Bundle arguments = getArguments();
            childAccount.securityToken = arguments != null ? arguments.getString(C15495G.f52484c) : null;
            familyViewModelM14175t1.setChildAccountToCreate(childAccount);
        }
    }

    @Override // p567b9.AbstractC9873Z, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        C3408a.m5301f(requireActivity().mo12349m0(), getViewLifecycleOwner(), new C2996b0(this, 4));
    }

    /* JADX INFO: renamed from: x1 */
    public final void m14180x1() {
        m14175t1().refreshFamilyMemberDetails();
        C0953M.m1666g(this).m6722g(R.id.family_info_fragment, false);
    }

    /* JADX INFO: renamed from: y1 */
    public final ChildAccount m14181y1() {
        return m14175t1().getChildAccountToCreate();
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    /* JADX INFO: renamed from: e1 */
    public void mo14179e1() {
    }
}
