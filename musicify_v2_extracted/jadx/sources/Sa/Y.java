package Sa;

import com.apple.android.music.settings2.model.SettingsViewModel;
import kotlin.Unit;
import p020ai.InterfaceC2826f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class Y implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2826f f19246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19247c;

    public /* synthetic */ Y(InterfaceC2826f interfaceC2826f, Object obj, int i10) {
        this.f19245a = i10;
        this.f19246b = interfaceC2826f;
        this.f19247c = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f19245a) {
            case 0:
                return SettingsViewModel.getAboutCategory$lambda$18((p308oi.q) this.f19246b, (SettingsViewModel) this.f19247c);
            default:
                ((p308oi.l) this.f19246b).invoke((p013ab.a.C0333a) this.f19247c);
                return Unit.f62964a;
        }
    }
}
