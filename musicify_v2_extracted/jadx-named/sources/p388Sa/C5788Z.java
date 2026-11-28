package p388Sa;

import ai.InterfaceC8529f;
import com.apple.android.music.settings2.model.SettingsViewModel;
import kotlin.Unit;
import p032Ba.C0314f0;
import p051C7.C0564a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Sa.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5788Z implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19495a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC8529f f19496b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19497c;

    public /* synthetic */ C5788Z(InterfaceC8529f interfaceC8529f, Object obj, int i10) {
        this.f19495a = i10;
        this.f19496b = interfaceC8529f;
        this.f19497c = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f19495a) {
            case 0:
                return SettingsViewModel.getAboutCategory$lambda$19((InterfaceC21238q) this.f19496b, (SettingsViewModel) this.f19497c);
            default:
                ((C0314f0) this.f19496b).invoke(((C0564a) this.f19497c).f1911a);
                return Unit.f64582a;
        }
    }
}
