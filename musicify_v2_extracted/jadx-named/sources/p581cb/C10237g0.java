package p581cb;

import com.apple.android.music.R;
import com.apple.android.music.common.views.MenuItemC12124b0;
import com.apple.android.music.lyrics.StaticLyricsFragment;
import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: cb.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C10237g0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37573a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f37574b;

    public /* synthetic */ C10237g0(InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f37573a = i10;
        this.f37574b = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f37573a) {
            case 0:
                this.f37574b.setValue(Boolean.FALSE);
                break;
            default:
                ((StaticLyricsFragment) this.f37574b.getValue()).onOptionsItemSelected(new MenuItemC12124b0(R.id.translations_menu_item));
                break;
        }
        return Unit.f64582a;
    }
}
