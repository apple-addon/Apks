package Sa;

import com.apple.android.music.settings2.model.SettingsViewModel;
import kotlin.Unit;
import p020ai.InterfaceC2826f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class Z implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2826f f19249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19250c;

    public /* synthetic */ Z(InterfaceC2826f interfaceC2826f, Object obj, int i10) {
        this.f19248a = i10;
        this.f19249b = interfaceC2826f;
        this.f19250c = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f19248a) {
            case 0:
                return SettingsViewModel.getAboutCategory$lambda$19((p308oi.q) this.f19249b, (SettingsViewModel) this.f19250c);
            default:
                ((Ba.f0) this.f19249b).invoke(((C7.a) this.f19250c).f1915a);
                return Unit.f62964a;
        }
    }
}
