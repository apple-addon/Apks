package Ua;

import com.apple.android.music.R;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationNameFragment;
import com.apple.android.music.radio3.RadioViewModel;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class N implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22351a;

    public /* synthetic */ N(int i10) {
        this.f22351a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f22351a) {
            case 0:
                return new C2452c(new Q(0), 4);
            case 1:
                int i10 = ChildAccountCreationNameFragment.f43335e;
                return C4.f.h("");
            case 2:
                return JoinSocialSessionModel.mediaApi_delegate$lambda$0();
            case 3:
                return new p184ic.b(null);
            case 4:
                return RadioViewModel.mediaApi_delegate$lambda$0();
            default:
                return Integer.valueOf(R.drawable.placeholder_folder);
        }
    }
}
