package p170I;

import com.apple.android.music.settings2.model.AccountSettingsViewModel;
import com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder;
import com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask;
import kotlin.Unit;
import p419U0.C6544d;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: I.h1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2115h1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6832a;

    public /* synthetic */ C2115h1(int i10) {
        this.f6832a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f6832a) {
            case 0:
                C2143r c2143r = (C2143r) obj;
                return new C6544d(c2143r.f6905a, c2143r.f6906b, c2143r.f6907c, c2143r.f6908d);
            case 1:
                return AccountSettingsViewModel.getPreferenceItems$lambda$14(((Boolean) obj).booleanValue());
            case 2:
                ((Integer) obj).getClass();
                return 70;
            case 3:
                return Unit.f64582a;
            case 4:
                return EncodeHTTPRequestTask.OptionsBuilder.Companion.make$lambda$0((EncodeHTTPRequestTaskOptionsBuilder) obj);
            default:
                return Unit.f64582a;
        }
    }
}
