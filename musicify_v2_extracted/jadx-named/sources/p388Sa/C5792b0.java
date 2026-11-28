package p388Sa;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.apple.android.music.settings2.model.SettingsViewModel;
import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Sa.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5792b0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19509a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19510b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19511c;

    public /* synthetic */ C5792b0(Object obj, int i10, Object obj2) {
        this.f19509a = i10;
        this.f19510b = obj;
        this.f19511c = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f19509a) {
            case 0:
                return SettingsViewModel.getAboutCategory$lambda$21((InterfaceC21238q) this.f19510b, (SettingsViewModel) this.f19511c);
            default:
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                Context context = (Context) this.f19510b;
                intent.setData(Uri.fromParts("package", context.getPackageName(), null));
                intent.addFlags(268435456);
                context.startActivity(intent);
                ((InterfaceC21222a) this.f19511c).invoke();
                return Unit.f64582a;
        }
    }
}
