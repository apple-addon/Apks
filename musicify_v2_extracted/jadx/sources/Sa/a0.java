package Sa;

import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mli.MLIViewModel;
import com.apple.android.music.settings2.model.SettingsViewModel;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19257c;

    public /* synthetic */ a0(Object obj, int i10, Object obj2) {
        this.f19255a = i10;
        this.f19256b = obj;
        this.f19257c = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f19255a) {
            case 0:
                return SettingsViewModel.getAboutCategory$lambda$20((p308oi.q) this.f19256b, (SettingsViewModel) this.f19257c);
            case 1:
                return MLIViewModel.postInitialTransferBanner$lambda$11((WeakReference) this.f19256b, (MLIViewModel) this.f19257c);
            default:
                ((InterfaceC7000t0) this.f19256b).setValue(Boolean.TRUE);
                com.apple.android.music.metrics.c.h((N8.q) this.f19257c, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "DatesFilter", null, null, null, null, null, null, 1008);
                return Unit.f62964a;
        }
    }
}
