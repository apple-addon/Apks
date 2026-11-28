package Ua;

import com.apple.android.music.R;
import com.apple.android.music.listennow.ListenNowViewModel;
import com.apple.android.music.profiles.GenericProfileViewModel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class Q implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22371a;

    public /* synthetic */ Q(int i10) {
        this.f22371a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f22371a) {
            case 0:
                p506z0.T t9 = X.f22387a;
                return "";
            case 1:
                return new O1.j(0L);
            case 2:
                return ListenNowViewModel.mCompDisposableDelegate$lambda$6();
            case 3:
                return GenericProfileViewModel.mGenericProfileResult_delegate$lambda$0();
            default:
                return Integer.valueOf(R.drawable.placeholder_movie);
        }
    }
}
