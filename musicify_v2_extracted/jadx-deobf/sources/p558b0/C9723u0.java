package p558b0;

import com.apple.android.music.R;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.views.MenuItemC12124b0;
import com.apple.android.music.lyrics.StaticLyricsFragment;
import com.apple.android.music.mediaapi.models.Album;
import kotlin.Pair;
import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: b0.u0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9723u0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f35227a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f35228b;

    public /* synthetic */ C9723u0(InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f35227a = i10;
        this.f35228b = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        InterfaceC25623t0 interfaceC25623t0 = this.f35228b;
        switch (this.f35227a) {
            case 0:
                Boolean bool = (Boolean) interfaceC25623t0.getValue();
                bool.booleanValue();
                return bool;
            case 1:
                int i10 = AlbumPageFragment.f40849k;
                Pair pair = (Pair) interfaceC25623t0.getValue();
                if (pair != null) {
                    return (Album) pair.getFirst();
                }
                return null;
            default:
                ((StaticLyricsFragment) interfaceC25623t0.getValue()).onOptionsItemSelected(new MenuItemC12124b0(R.id.share_lyrics_menu_item));
                return Unit.f64582a;
        }
    }
}
