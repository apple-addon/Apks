package p567b9;

import com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: b9.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9870W implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36000a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f36001b;

    public /* synthetic */ C9870W(InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f36000a = i10;
        this.f36001b = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        InterfaceC25623t0 interfaceC25623t0 = this.f36001b;
        switch (this.f36000a) {
            case 0:
                String it = (String) obj;
                C19981l.m26525g(it, "it");
                int i10 = ICloudCVVVerificationFragment.f44629f;
                interfaceC25623t0.setValue(it);
                break;
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                interfaceC25623t0.setValue(bool);
                break;
        }
        return Unit.f64582a;
    }
}
