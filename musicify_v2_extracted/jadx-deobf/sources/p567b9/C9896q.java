package p567b9;

import com.apple.android.music.icloud2.fragment.ChildAccountCreationPasswordFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: b9.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9896q implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36098a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f36099b;

    public /* synthetic */ C9896q(InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f36098a = i10;
        this.f36099b = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        InterfaceC25623t0 interfaceC25623t0 = this.f36099b;
        switch (this.f36098a) {
            case 0:
                String it = (String) obj;
                C19981l.m26525g(it, "it");
                int i10 = ChildAccountCreationPasswordFragment.f44560f;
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
