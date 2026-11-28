package p033b9;

import C4.f;
import com.apple.android.music.R;
import com.apple.android.music.concerts.ConcertHubFragment;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationPasswordFragment;
import com.apple.android.music.profiles.GenericProfileViewModel;
import java.util.ArrayList;
import p308oi.a;

/* JADX INFO: renamed from: b9.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3101o implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35547a;

    public /* synthetic */ C3101o(int i10) {
        this.f35547a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f35547a) {
            case 0:
                int i10 = ChildAccountCreationPasswordFragment.f43342f;
                return f.h("");
            case 1:
                return GenericProfileViewModel.invalidateMenuOptions_delegate$lambda$2();
            case 2:
                int i11 = ConcertHubFragment.f42745d;
                return new ArrayList();
            case 3:
                return f.h(100);
            default:
                return Integer.valueOf(R.drawable.placeholder_music_default_artwork);
        }
    }
}
