package p437V;

import com.apple.mediaservices.amskit.idms.IdMSBagService;
import com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt;
import kotlin.Unit;
import p048C4.C0558f;
import p487Xa.C7768q;
import p803oi.InterfaceC21222a;
import p831qc.C22779c;

/* JADX INFO: renamed from: V.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6928b0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23411a;

    public /* synthetic */ C6928b0(int i10) {
        this.f23411a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f23411a) {
            case 0:
                return new C6924Z(0, 0);
            case 1:
                C7768q c7768q = C7768q.f26510a;
                return "refresh(): could not republish the profile";
            case 2:
                return C0558f.m1093h(Boolean.FALSE);
            case 3:
                return IdMSBagService.Environment.Production;
            case 4:
                return NavigableModalBottomSheetKt.makeSheetState$lambda$9$lambda$8();
            default:
                C22779c.f75874c.getClass();
                C22779c.m29115h(16L);
                return Unit.f64582a;
        }
    }
}
