package p567b9;

import com.apple.android.music.icloud2.fragment.ChildAccountCreationNameFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: b9.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9893n implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36092a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f36093b;

    public /* synthetic */ C9893n(InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f36092a = i10;
        this.f36093b = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        InterfaceC25623t0 interfaceC25623t0 = this.f36093b;
        String it = (String) obj;
        switch (this.f36092a) {
            case 0:
                C19981l.m26525g(it, "it");
                int i10 = ChildAccountCreationNameFragment.f44553e;
                interfaceC25623t0.setValue(it);
                break;
            default:
                C19981l.m26525g(it, "it");
                interfaceC25623t0.setValue(it);
                break;
        }
        return Unit.f64582a;
    }
}
