package p429Ua;

import com.apple.android.music.R;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationNameFragment;
import com.apple.android.music.radio3.RadioViewModel;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;
import p048C4.C0558f;
import p694ic.C19138b;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Ua.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6689N implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22638a;

    public /* synthetic */ C6689N(int i10) {
        this.f22638a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f22638a) {
            case 0:
                return new C6705c(new C6692Q(0), 4);
            case 1:
                int i10 = ChildAccountCreationNameFragment.f44553e;
                return C0558f.m1093h("");
            case 2:
                return JoinSocialSessionModel.mediaApi_delegate$lambda$0();
            case 3:
                return new C19138b(null);
            case 4:
                return RadioViewModel.mediaApi_delegate$lambda$0();
            default:
                return Integer.valueOf(R.drawable.placeholder_folder);
        }
    }
}
