package p033b9;

import E1.M;
import K.C1525b0;
import L0.a;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import com.apple.android.music.utils.G;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: b9.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lb9/b;", "Lb9/Z;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC3088b extends Z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f35476d = 0;

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (t1().getChildAccountToCreate() == null) {
            FamilyViewModel familyViewModelT1 = t1();
            ChildAccount childAccount = new ChildAccount();
            Bundle arguments = getArguments();
            childAccount.securityToken = arguments != null ? arguments.getString(G.f51106c) : null;
            familyViewModelT1.setChildAccountToCreate(childAccount);
        }
    }

    @Override // p033b9.Z, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        l.g(view, "view");
        super.onViewCreated(view, bundle);
        a.f(requireActivity().m0(), getViewLifecycleOwner(), new C1525b0(this, 4));
    }

    public final void x1() {
        t1().refreshFamilyMemberDetails();
        M.g(this).g(R.id.family_info_fragment, false);
    }

    public final ChildAccount y1() {
        return t1().getChildAccountToCreate();
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public void e1() {
    }
}
