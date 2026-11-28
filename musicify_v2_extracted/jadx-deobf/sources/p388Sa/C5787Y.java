package p388Sa;

import ai.InterfaceC8529f;
import com.apple.android.music.settings2.model.SettingsViewModel;
import kotlin.Unit;
import p550ab.AbstractC8467a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Sa.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5787Y implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19492a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC8529f f19493b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19494c;

    public /* synthetic */ C5787Y(InterfaceC8529f interfaceC8529f, Object obj, int i10) {
        this.f19492a = i10;
        this.f19493b = interfaceC8529f;
        this.f19494c = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f19492a) {
            case 0:
                return SettingsViewModel.getAboutCategory$lambda$18((InterfaceC21238q) this.f19493b, (SettingsViewModel) this.f19494c);
            default:
                ((InterfaceC21233l) this.f19493b).invoke((AbstractC8467a.a) this.f19494c);
                return Unit.f64582a;
        }
    }
}
