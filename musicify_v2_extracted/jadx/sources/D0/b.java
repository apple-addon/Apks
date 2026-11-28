package D0;

import K.Z;
import Nj.InterfaceC1721r0;
import android.view.View;
import androidx.lifecycle.d0;
import com.apple.android.music.commerce.WebViewModel;
import com.apple.android.music.commerce.fragments.StorePageFragment;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.radio2.RadioEpoxyController;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.social.fragments.onboarding.r;
import java.util.Collection;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import p233l0.b1;
import p252m1.A;
import p291o1.C5567i;
import p312p1.C5675o0;
import p506z0.InterfaceC6995q0;
import p506z0.U0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2462b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f2461a = i10;
        this.f2462b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f2461a) {
            case 0:
                return Boolean.valueOf(((Collection) this.f2462b).contains(obj));
            case 1:
                Z z10 = (Z) this.f2462b;
                p308oi.a<Unit> aVar = z10.f9566o0;
                if (aVar != null) {
                    aVar.invoke();
                }
                if (z10.f9567p0) {
                    ((p069d1.a) C5567i.a(z10, C5675o0.l)).a(0);
                }
                return Unit.f62964a;
            case 2:
                ((Integer) obj).intValue();
                return this.f2462b;
            case 3:
                ((Ah.b) this.f2462b).dispose();
                return Unit.f62964a;
            case 4:
                String str = (String) obj;
                boolean zC = kotlin.jvm.internal.l.c(str, "cip_code_engagementCheckInProgress");
                StorePageFragment storePageFragment = (StorePageFragment) this.f2462b;
                if (zC) {
                    Loader loader = storePageFragment.f40139e;
                    if (loader != null) {
                        loader.e(false);
                    }
                } else if (str == null) {
                    Loader loader2 = storePageFragment.f40139e;
                    if (loader2 != null) {
                        loader2.b();
                    }
                } else {
                    d0 d0Var = storePageFragment.f40144k;
                    if (kotlin.jvm.internal.l.c(((WebViewModel) d0Var.getValue()).getPageType(), "subscribe") || kotlin.jvm.internal.l.c(((WebViewModel) d0Var.getValue()).getPageType(), "contextualUpsell")) {
                        storePageFragment.n1(null, null, true);
                    }
                }
                return Unit.f62964a;
            case 5:
                return RadioEpoxyController.prepareVideoForStation$lambda$46((Y7.d) this.f2462b, (View) obj);
            case 6:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i10 = AccountSettingsFragment.f49250U;
                ((AccountSettingsFragment) this.f2462b).s1().setDiscoverableByContact(zBooleanValue);
                return Unit.f62964a;
            case 7:
                int iIntValue = ((Integer) obj).intValue();
                StringBuilder sb2 = new StringBuilder();
                p088dk.f fVar = (p088dk.f) this.f2462b;
                sb2.append(fVar.f56966f[iIntValue]);
                sb2.append(": ");
                sb2.append(fVar.f56967g[iIntValue].h());
                return sb2.toString();
            case 8:
                ((b1) this.f2462b).v2();
                return Unit.f62964a;
            case 9:
                A coordinates = (A) obj;
                kotlin.jvm.internal.l.g(coordinates, "coordinates");
                ((InterfaceC6995q0) this.f2462b).o(Float.intBitsToFloat((int) (coordinates.I(0L) & 4294967295L)));
                return Unit.f62964a;
            default:
                U0 u9 = (U0) this.f2462b;
                Throwable th2 = (Throwable) obj;
                CancellationException cancellationExceptionC = L0.a.c("Recomposer effect job completed", th2);
                synchronized (u9.f85932d) {
                    try {
                        InterfaceC1721r0 interfaceC1721r0 = u9.f85933e;
                        if (interfaceC1721r0 != null) {
                            u9.f85949v.setValue(U0.d.ShuttingDown);
                            interfaceC1721r0.a(cancellationExceptionC);
                            u9.f85946s = null;
                            interfaceC1721r0.G(new r(u9, 2, th2));
                        } else {
                            u9.f85934f = cancellationExceptionC;
                            u9.f85949v.setValue(U0.d.ShutDown);
                            Unit unit = Unit.f62964a;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return Unit.f62964a;
        }
    }
}
