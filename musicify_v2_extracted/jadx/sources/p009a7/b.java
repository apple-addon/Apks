package p009a7;

import Nj.G;
import Nj.H;
import O1.k;
import V0.C2551q;
import V0.l0;
import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.profiles.CuratorLabelFragment;
import com.apple.android.music.ui.modal.D;
import com.apple.android.music.ui.modal.X;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;
import p446w0.C6431j2;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28826b;

    public /* synthetic */ b(X x10, int i10) {
        this.f28825a = 2;
        this.f28826b = x10;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:6:0x0016  */
    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        float fMin;
        Object obj3 = this.f28826b;
        switch (this.f28825a) {
            case 0:
                Throwable cause = (Throwable) obj;
                G lifecycleScope = (G) obj2;
                int i10 = AmplifyRedeemCodeFragment.f38311k;
                l.g(cause, "cause");
                l.g(lifecycleScope, "lifecycleScope");
                if (H.g(lifecycleScope)) {
                    ((AmplifyRedeemCodeFragment) obj3).t1();
                }
                break;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                List<? extends MediaEntity> entities = (List) obj2;
                l.g(entities, "entities");
                int i11 = CuratorLabelFragment.f47557c;
                ((CuratorLabelFragment) obj3).onLockupLongClicked(iIntValue, entities, null);
                break;
            case 2:
                ((Integer) obj2).getClass();
                D.c((X) obj3, (InterfaceC6988n) obj, o.m(1));
                break;
            default:
                k kVar = (k) obj;
                k kVar2 = (k) obj2;
                float f10 = C6431j2.f79280a;
                float fMin2 = 1.0f;
                if (kVar2.f14402a < kVar.f14404c) {
                    int i12 = kVar2.f14404c;
                    int i13 = kVar.f14402a;
                    if (i12 <= i13) {
                        fMin = 1.0f;
                    } else if (kVar2.d() == 0) {
                        fMin = 0.0f;
                    } else {
                        int i14 = kVar2.f14402a;
                        fMin = (((Math.min(kVar.f14404c, i12) + Math.max(i13, i14)) / 2) - i14) / kVar2.d();
                    }
                } else {
                    fMin = 0.0f;
                }
                int i15 = kVar2.f14403b;
                int i16 = kVar.f14405d;
                if (i15 < i16) {
                    int i17 = kVar2.f14405d;
                    int i18 = kVar.f14403b;
                    if (i17 > i18) {
                        if (kVar2.b() == 0) {
                            fMin2 = 0.0f;
                        } else {
                            fMin2 = (((Math.min(i16, i17) + Math.max(i18, i15)) / 2) - i15) / kVar2.b();
                        }
                    }
                } else {
                    fMin2 = 0.0f;
                }
                ((InterfaceC7000t0) obj3).setValue(new l0(C2551q.a(fMin, fMin2)));
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ b(Object obj, int i10) {
        this.f28825a = i10;
        this.f28826b = obj;
    }
}
