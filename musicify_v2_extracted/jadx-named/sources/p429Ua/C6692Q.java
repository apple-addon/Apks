package p429Ua;

import com.apple.android.music.R;
import com.apple.android.music.listennow.ListenNowViewModel;
import com.apple.android.music.profiles.GenericProfileViewModel;
import p295O1.C4296j;
import p803oi.InterfaceC21222a;
import p984z0.C25551T;

/* JADX INFO: renamed from: Ua.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6692Q implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22659a;

    public /* synthetic */ C6692Q(int i10) {
        this.f22659a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f22659a) {
            case 0:
                C25551T c25551t = C6698X.f22675a;
                return "";
            case 1:
                return new C4296j(0L);
            case 2:
                return ListenNowViewModel.mCompDisposableDelegate$lambda$6();
            case 3:
                return GenericProfileViewModel.mGenericProfileResult_delegate$lambda$0();
            default:
                return Integer.valueOf(R.drawable.placeholder_movie);
        }
    }
}
