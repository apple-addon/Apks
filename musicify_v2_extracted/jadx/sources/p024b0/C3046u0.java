package p024b0;

import com.apple.android.music.R;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.views.MenuItemC3531b0;
import com.apple.android.music.lyrics.StaticLyricsFragment;
import com.apple.android.music.mediaapi.models.Album;
import kotlin.Pair;
import kotlin.Unit;
import p308oi.a;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: b0.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3046u0 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f34694b;

    public /* synthetic */ C3046u0(InterfaceC7000t0 interfaceC7000t0, int i10) {
        this.f34693a = i10;
        this.f34694b = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        InterfaceC7000t0 interfaceC7000t0 = this.f34694b;
        switch (this.f34693a) {
            case 0:
                Boolean bool = (Boolean) interfaceC7000t0.getValue();
                bool.booleanValue();
                return bool;
            case 1:
                int i10 = AlbumPageFragment.f39671k;
                Pair pair = (Pair) interfaceC7000t0.getValue();
                if (pair != null) {
                    return (Album) pair.getFirst();
                }
                return null;
            default:
                ((StaticLyricsFragment) interfaceC7000t0.getValue()).onOptionsItemSelected(new MenuItemC3531b0(R.id.share_lyrics_menu_item));
                return Unit.f62964a;
        }
    }
}
