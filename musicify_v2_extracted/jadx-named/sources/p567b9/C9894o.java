package p567b9;

import com.apple.android.music.R;
import com.apple.android.music.concerts.ConcertHubFragment;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationPasswordFragment;
import com.apple.android.music.profiles.GenericProfileViewModel;
import java.util.ArrayList;
import p048C4.C0558f;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: b9.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9894o implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36094a;

    public /* synthetic */ C9894o(int i10) {
        this.f36094a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f36094a) {
            case 0:
                int i10 = ChildAccountCreationPasswordFragment.f44560f;
                return C0558f.m1093h("");
            case 1:
                return GenericProfileViewModel.invalidateMenuOptions_delegate$lambda$2();
            case 2:
                int i11 = ConcertHubFragment.f43952d;
                return new ArrayList();
            case 3:
                return C0558f.m1093h(100);
            default:
                return Integer.valueOf(R.drawable.placeholder_music_default_artwork);
        }
    }
}
