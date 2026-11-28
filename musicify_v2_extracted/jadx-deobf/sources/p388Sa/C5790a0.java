package p388Sa;

import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.mli.MLIViewModel;
import com.apple.android.music.settings2.model.SettingsViewModel;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import p282N8.InterfaceC3945q;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Sa.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5790a0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19502a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19503b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19504c;

    public /* synthetic */ C5790a0(Object obj, int i10, Object obj2) {
        this.f19502a = i10;
        this.f19503b = obj;
        this.f19504c = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f19502a) {
            case 0:
                return SettingsViewModel.getAboutCategory$lambda$20((InterfaceC21238q) this.f19503b, (SettingsViewModel) this.f19504c);
            case 1:
                return MLIViewModel.postInitialTransferBanner$lambda$11((WeakReference) this.f19503b, (MLIViewModel) this.f19504c);
            default:
                ((InterfaceC25623t0) this.f19503b).setValue(Boolean.TRUE);
                C13332c.m16937h((InterfaceC3945q) this.f19504c, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "DatesFilter", null, null, null, null, null, null, 1008);
                return Unit.f64582a;
        }
    }
}
