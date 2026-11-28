package Ua;

import V0.i0;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationPasswordFragment;
import com.apple.android.music.listennow.ListenNowViewModel;
import com.apple.android.music.profiles.GenericProfileViewModel;
import p311p0.B0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class S implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22372a;

    public /* synthetic */ S(int i10) {
        this.f22372a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f22372a) {
            case 0:
                p506z0.T t9 = X.f22387a;
                return Float.valueOf(0.6f);
            case 1:
                return new i0(F3.m.c(1308617531));
            case 2:
                return new O1.j(0L);
            case 3:
                int i10 = ChildAccountCreationPasswordFragment.f43342f;
                return C4.f.h("");
            case 4:
                return ListenNowViewModel.mEpoxyBundle_delegate$lambda$7();
            case 5:
                return GenericProfileViewModel.mEpoxyBundle_delegate$lambda$1();
            case 6:
                return B0.f67496b;
            default:
                return 0;
        }
    }
}
