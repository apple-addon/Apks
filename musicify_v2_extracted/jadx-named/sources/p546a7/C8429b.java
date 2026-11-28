package p546a7;

import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.p586ui.modal.C15367D;
import com.apple.android.music.p586ui.modal.C15406X;
import com.apple.android.music.profiles.CuratorLabelFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p295O1.C4297k;
import p438V0.C7003l0;
import p438V0.C7009q;
import p803oi.InterfaceC21237p;
import p920w0.C24120j2;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: a7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8429b implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29235a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f29236b;

    public /* synthetic */ C8429b(C15406X c15406x, int i10) {
        this.f29235a = 2;
        this.f29236b = c15406x;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:6:0x0016  */
    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        float fMin;
        Object obj3 = this.f29236b;
        switch (this.f29235a) {
            case 0:
                Throwable cause = (Throwable) obj;
                InterfaceC4052G lifecycleScope = (InterfaceC4052G) obj2;
                int i10 = AmplifyRedeemCodeFragment.f39475k;
                C19981l.m26525g(cause, "cause");
                C19981l.m26525g(lifecycleScope, "lifecycleScope");
                if (C4054H.m6148g(lifecycleScope)) {
                    ((AmplifyRedeemCodeFragment) obj3).m15223t1();
                }
                break;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                List<? extends MediaEntity> entities = (List) obj2;
                C19981l.m26525g(entities, "entities");
                int i11 = CuratorLabelFragment.f48844c;
                ((CuratorLabelFragment) obj3).onLockupLongClicked(iIntValue, entities, null);
                break;
            case 2:
                ((Integer) obj2).getClass();
                C15367D.m19249c((C15406X) obj3, (InterfaceC25604n) obj, C13017o.m16738m(1));
                break;
            default:
                C4297k c4297k = (C4297k) obj;
                C4297k c4297k2 = (C4297k) obj2;
                float f10 = C24120j2.f81081a;
                float fMin2 = 1.0f;
                if (c4297k2.f14585a < c4297k.f14587c) {
                    int i12 = c4297k2.f14587c;
                    int i13 = c4297k.f14585a;
                    if (i12 <= i13) {
                        fMin = 1.0f;
                    } else if (c4297k2.m6489d() == 0) {
                        fMin = 0.0f;
                    } else {
                        int i14 = c4297k2.f14585a;
                        fMin = (((Math.min(c4297k.f14587c, i12) + Math.max(i13, i14)) / 2) - i14) / c4297k2.m6489d();
                    }
                } else {
                    fMin = 0.0f;
                }
                int i15 = c4297k2.f14586b;
                int i16 = c4297k.f14588d;
                if (i15 < i16) {
                    int i17 = c4297k2.f14588d;
                    int i18 = c4297k.f14586b;
                    if (i17 > i18) {
                        if (c4297k2.m6487b() == 0) {
                            fMin2 = 0.0f;
                        } else {
                            fMin2 = (((Math.min(i16, i17) + Math.max(i18, i15)) / 2) - i15) / c4297k2.m6487b();
                        }
                    }
                } else {
                    fMin2 = 0.0f;
                }
                ((InterfaceC25623t0) obj3).setValue(new C7003l0(C7009q.m9456a(fMin, fMin2)));
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C8429b(Object obj, int i10) {
        this.f29235a = i10;
        this.f29236b = obj;
    }
}
