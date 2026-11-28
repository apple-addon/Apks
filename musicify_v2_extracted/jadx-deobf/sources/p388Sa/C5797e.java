package p388Sa;

import com.apple.android.music.R;
import com.apple.android.music.applecurator.AppleCuratorViewModel;
import com.apple.android.music.library.fragments.C12751h;
import kotlin.Unit;
import p048C4.C0558f;
import p408Ta.C6422m0;
import p803oi.InterfaceC21222a;
import p985z1.C25655M;

/* JADX INFO: renamed from: Sa.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5797e implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19529a;

    public /* synthetic */ C5797e(int i10) {
        this.f19529a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f19529a) {
            case 0:
                return Unit.f64582a;
            case 1:
                return new C6422m0();
            case 2:
                return AppleCuratorViewModel._extrasLiveResult_delegate$lambda$2();
            case 3:
                C12751h c12751h = C12751h.f45237a;
                C12751h.f45238b.setValue(Integer.valueOf(R.id.action_filter));
                return Unit.f64582a;
            case 4:
                return C0558f.m1093h("");
            case 5:
                return Integer.valueOf(R.drawable.placeholder_playlist_genius);
            default:
                return C25655M.f88217d;
        }
    }
}
