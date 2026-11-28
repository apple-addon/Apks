package p648g0;

import ai.C8531h;
import com.apple.android.music.R;
import kotlin.Unit;
import p356R.C4907d;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: g0.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C18613s implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f59993a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f59994b;

    public /* synthetic */ C18613s(InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f59993a = i10;
        this.f59994b = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f59993a) {
            case 0:
                InterfaceC20458A interfaceC20458A = (InterfaceC20458A) this.f59994b.getValue();
                if (interfaceC20458A != null) {
                    return interfaceC20458A;
                }
                C4907d.m7142d("Required value was null.");
                throw new C8531h();
            case 1:
                return (InterfaceC20458A) this.f59994b.getValue();
            default:
                ((InterfaceC21233l) this.f59994b.getValue()).invoke(Integer.valueOf(R.id.share));
                return Unit.f64582a;
        }
    }
}
