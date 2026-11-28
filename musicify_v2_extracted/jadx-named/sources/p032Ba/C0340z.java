package p032Ba;

import com.apple.android.music.R;
import com.apple.android.music.common.views.MenuItemC12124b0;
import com.apple.android.music.lyrics.StaticLyricsFragment;
import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ba.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0340z implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1197a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f1198b;

    public /* synthetic */ C0340z(InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f1197a = i10;
        this.f1198b = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f1197a) {
            case 0:
                InterfaceC25623t0 interfaceC25623t0 = this.f1198b;
                interfaceC25623t0.setValue(Boolean.valueOf(!((Boolean) interfaceC25623t0.getValue()).booleanValue()));
                break;
            default:
                ((StaticLyricsFragment) this.f1198b.getValue()).onOptionsItemSelected(new MenuItemC12124b0(R.id.translations_menu_item));
                break;
        }
        return Unit.f64582a;
    }
}
