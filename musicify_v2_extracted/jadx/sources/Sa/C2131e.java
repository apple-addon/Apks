package Sa;

import Ta.m0;
import com.apple.android.music.R;
import com.apple.android.music.applecurator.AppleCuratorViewModel;
import com.apple.android.music.library.fragments.C3625h;
import kotlin.Unit;

/* JADX INFO: renamed from: Sa.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2131e implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19282a;

    public /* synthetic */ C2131e(int i10) {
        this.f19282a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f19282a) {
            case 0:
                return Unit.f62964a;
            case 1:
                return new m0();
            case 2:
                return AppleCuratorViewModel._extrasLiveResult_delegate$lambda$2();
            case 3:
                C3625h c3625h = C3625h.f44011a;
                C3625h.f44012b.setValue(Integer.valueOf(R.id.action_filter));
                return Unit.f62964a;
            case 4:
                return C4.f.h("");
            case 5:
                return Integer.valueOf(R.drawable.placeholder_playlist_genius);
            default:
                return p507z1.M.f86299d;
        }
    }
}
