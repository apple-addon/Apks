package Ba;

import com.apple.android.music.R;
import com.apple.android.music.common.views.MenuItemC3531b0;
import com.apple.android.music.lyrics.StaticLyricsFragment;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Ba.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0982z implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f1216b;

    public /* synthetic */ C0982z(InterfaceC7000t0 interfaceC7000t0, int i10) {
        this.f1215a = i10;
        this.f1216b = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f1215a) {
            case 0:
                InterfaceC7000t0 interfaceC7000t0 = this.f1216b;
                interfaceC7000t0.setValue(Boolean.valueOf(!((Boolean) interfaceC7000t0.getValue()).booleanValue()));
                break;
            default:
                ((StaticLyricsFragment) this.f1216b.getValue()).onOptionsItemSelected(new MenuItemC3531b0(R.id.translations_menu_item));
                break;
        }
        return Unit.f62964a;
    }
}
