package p066D0;

import android.view.View;
import androidx.lifecycle.C9163d0;
import com.apple.android.music.commerce.WebViewModel;
import com.apple.android.music.commerce.fragments.StorePageFragment;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.radio2.RadioEpoxyController;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.social.fragments.onboarding.C15203r;
import dk.C18178f;
import java.util.Collection;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p017Ah.InterfaceC0136b;
import p212K.C2990Z;
import p234L0.C3408a;
import p292Nj.InterfaceC4124r0;
import p505Y7.TextureViewSurfaceTextureListenerC7945d;
import p592d1.InterfaceC18030a;
import p740l0.C20052b1;
import p757m1.InterfaceC20458A;
import p786o1.C21004i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p808p1.C21471o0;
import p984z0.C25554U0;
import p984z0.InterfaceC25614q0;

/* JADX INFO: renamed from: D0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0732b implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2460a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2461b;

    public /* synthetic */ C0732b(Object obj, int i10) {
        this.f2460a = i10;
        this.f2461b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f2460a) {
            case 0:
                return Boolean.valueOf(((Collection) this.f2461b).contains(obj));
            case 1:
                C2990Z c2990z = (C2990Z) this.f2461b;
                InterfaceC21222a<Unit> interfaceC21222a = c2990z.f9678o0;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                if (c2990z.f9679p0) {
                    ((InterfaceC18030a) C21004i.m27763a(c2990z, C21471o0.f69655l)).mo24018a(0);
                }
                return Unit.f64582a;
            case 2:
                ((Integer) obj).intValue();
                return this.f2461b;
            case 3:
                ((InterfaceC0136b) this.f2461b).dispose();
                return Unit.f64582a;
            case 4:
                String str = (String) obj;
                boolean zM26521c = C19981l.m26521c(str, "cip_code_engagementCheckInProgress");
                StorePageFragment storePageFragment = (StorePageFragment) this.f2461b;
                if (zM26521c) {
                    Loader loader = storePageFragment.f41320e;
                    if (loader != null) {
                        loader.m16163e(false);
                    }
                } else if (str == null) {
                    Loader loader2 = storePageFragment.f41320e;
                    if (loader2 != null) {
                        loader2.m16160b();
                    }
                } else {
                    C9163d0 c9163d0 = storePageFragment.f41325k;
                    if (C19981l.m26521c(((WebViewModel) c9163d0.getValue()).getPageType(), "subscribe") || C19981l.m26521c(((WebViewModel) c9163d0.getValue()).getPageType(), "contextualUpsell")) {
                        storePageFragment.mo15671n1(null, null, true);
                    }
                }
                return Unit.f64582a;
            case 5:
                return RadioEpoxyController.prepareVideoForStation$lambda$46((TextureViewSurfaceTextureListenerC7945d) this.f2461b, (View) obj);
            case 6:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i10 = AccountSettingsFragment.f50618U;
                ((AccountSettingsFragment) this.f2461b).m18984s1().setDiscoverableByContact(zBooleanValue);
                return Unit.f64582a;
            case 7:
                int iIntValue = ((Integer) obj).intValue();
                StringBuilder sb2 = new StringBuilder();
                C18178f c18178f = (C18178f) this.f2461b;
                sb2.append(c18178f.f58477f[iIntValue]);
                sb2.append(": ");
                sb2.append(c18178f.f58478g[iIntValue].mo24201h());
                return sb2.toString();
            case 8:
                ((C20052b1) this.f2461b).m26577v2();
                return Unit.f64582a;
            case 9:
                InterfaceC20458A coordinates = (InterfaceC20458A) obj;
                C19981l.m26525g(coordinates, "coordinates");
                ((InterfaceC25614q0) this.f2461b).mo31896o(Float.intBitsToFloat((int) (coordinates.mo26995I(0L) & 4294967295L)));
                return Unit.f64582a;
            default:
                C25554U0 c25554u0 = (C25554U0) this.f2461b;
                Throwable th2 = (Throwable) obj;
                CancellationException cancellationExceptionM5298c = C3408a.m5298c("Recomposer effect job completed", th2);
                synchronized (c25554u0.f87838d) {
                    try {
                        InterfaceC4124r0 interfaceC4124r0 = c25554u0.f87839e;
                        if (interfaceC4124r0 != null) {
                            c25554u0.f87856v.setValue(C25554U0.d.ShuttingDown);
                            interfaceC4124r0.mo6132a(cancellationExceptionM5298c);
                            c25554u0.f87853s = null;
                            interfaceC4124r0.mo6129G(new C15203r(c25554u0, 2, th2));
                        } else {
                            c25554u0.f87840f = cancellationExceptionM5298c;
                            c25554u0.f87856v.setValue(C25554U0.d.ShutDown);
                            Unit unit = Unit.f64582a;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return Unit.f64582a;
        }
    }
}
