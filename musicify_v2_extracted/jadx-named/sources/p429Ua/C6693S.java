package p429Ua;

import com.apple.android.music.icloud2.fragment.ChildAccountCreationPasswordFragment;
import com.apple.android.music.listennow.ListenNowViewModel;
import com.apple.android.music.profiles.GenericProfileViewModel;
import p048C4.C0558f;
import p112F3.C1255m;
import p295O1.C4296j;
import p438V0.C6997i0;
import p803oi.InterfaceC21222a;
import p807p0.C21298B0;
import p984z0.C25551T;

/* JADX INFO: renamed from: Ua.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6693S implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22660a;

    public /* synthetic */ C6693S(int i10) {
        this.f22660a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f22660a) {
            case 0:
                C25551T c25551t = C6698X.f22675a;
                return Float.valueOf(0.6f);
            case 1:
                return new C6997i0(C1255m.m2189c(1308617531));
            case 2:
                return new C4296j(0L);
            case 3:
                int i10 = ChildAccountCreationPasswordFragment.f44560f;
                return C0558f.m1093h("");
            case 4:
                return ListenNowViewModel.mEpoxyBundle_delegate$lambda$7();
            case 5:
                return GenericProfileViewModel.mEpoxyBundle_delegate$lambda$1();
            case 6:
                return C21298B0.f69176b;
            default:
                return 0;
        }
    }
}
