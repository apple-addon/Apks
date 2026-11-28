package V;

import com.apple.mediaservices.amskit.idms.IdMSBagService;
import com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23114a;

    public /* synthetic */ b0(int i10) {
        this.f23114a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f23114a) {
            case 0:
                return new Z(0, 0);
            case 1:
                Xa.q qVar = Xa.q.f26161a;
                return "refresh(): could not republish the profile";
            case 2:
                return C4.f.h(Boolean.FALSE);
            case 3:
                return IdMSBagService.Environment.Production;
            case 4:
                return NavigableModalBottomSheetKt.makeSheetState$lambda$9$lambda$8();
            default:
                p341qc.c.f74166c.getClass();
                p341qc.c.h(16L);
                return Unit.f62964a;
        }
    }
}
