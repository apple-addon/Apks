package p196J4;

import android.graphics.Bitmap;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.C11557O;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.library.LibraryBaseViewModel;
import com.apple.android.music.playback.player.PlayerTrackSelector;
import com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Predicate;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p112F3.C1255m;
import p434Uf.AbstractC6765E;
import p458W0.C7381p;
import p458W0.InterfaceC7374i;
import p533Zf.C8302v;
import p533Zf.EnumC8288h;
import p533Zf.InterfaceC8287g;
import p533Zf.InterfaceFutureC8297q;
import p661h.InterfaceC18833b;
import p771n2.C20728b;
import p943x2.C24861E;
import p943x2.C24877V;
import p943x2.C24883e;
import p943x2.InterfaceC24895q;
import p987z3.AbstractC25706G;
import p987z3.C25744w;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.N0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2605N0 implements C0549w.a, InterfaceC8287g, BinderC2721i4.f, InterfaceC7374i, InterfaceC0873e, InterfaceC0875g, InterfaceC24895q, Predicate, InterfaceC18833b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8287a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8288b;

    public /* synthetic */ C2605N0(Object obj, int i10) {
        this.f8287a = i10;
        this.f8288b = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        AppleMusicApplication appleMusicApplication = (AppleMusicApplication) this.f8288b;
        Throwable th2 = (Throwable) obj;
        AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
        C19981l.m26522d(th2);
        th2.getMessage();
        appleMusicApplication.f38477b = false;
        appleMusicApplication.m15186d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p533Zf.InterfaceC8287g
    public InterfaceFutureC8297q apply(Object obj) {
        V v9;
        C2788u c2788u = (C2788u) obj;
        ServiceC2625R1 serviceC2625R1 = (ServiceC2625R1) this.f8288b;
        serviceC2625R1.getClass();
        C1255m.m2207u(c2788u, "LibraryResult must not be null");
        C8302v c8302v = new C8302v();
        if (c2788u.f9132a != 0 || (v9 = c2788u.f9134c) == 0) {
            c8302v.m10833l(null);
            return c8302v;
        }
        C25744w c25744w = (C25744w) v9;
        byte[] bArr = c25744w.f88928d.f89120k;
        if (bArr == null) {
            c8302v.m10833l(C2782t.m4618a(c25744w, null));
            return c8302v;
        }
        InterfaceFutureC8297q<Bitmap> interfaceFutureC8297qMo1018c = serviceC2625R1.f8336x.f8180m.mo1018c(bArr);
        RunnableC2561E1 runnableC2561E1 = new RunnableC2561E1(c8302v, 0, interfaceFutureC8297qMo1018c);
        EnumC8288h enumC8288h = EnumC8288h.INSTANCE;
        c8302v.mo8594o(runnableC2561E1, enumC8288h);
        interfaceFutureC8297qMo1018c.mo8594o(new RunnableC2566F1(interfaceFutureC8297qMo1018c, c8302v, c25744w, 0), enumC8288h);
        return c8302v;
    }

    @Override // p661h.InterfaceC18833b
    /* JADX INFO: renamed from: c */
    public void mo1509c(Object obj) {
        ((Boolean) obj).booleanValue();
        ((NotificationsUpsellFragment) this.f8288b).finish();
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(Object obj) {
        return PlayerTrackSelector.lambda$getForcedVariantSelections$6((Set) this.f8288b, (Format) obj);
    }

    @Override // p943x2.InterfaceC24895q
    /* JADX INFO: renamed from: f */
    public C24877V mo223f(View view, C24877V c24877v) {
        PlayerActivity playerActivity = (PlayerActivity) this.f8288b;
        playerActivity.getClass();
        C24877V.k kVar = c24877v.f84666a;
        C20728b c20728bMo30999g = kVar.mo30999g(519);
        int i10 = c20728bMo30999g.f67327b;
        playerActivity.f42430U0 = i10;
        playerActivity.f42431V0 = c20728bMo30999g.f67329d;
        MutableLiveData<Integer> mutableLiveData = playerActivity.f42432W0;
        mutableLiveData.setValue(Integer.valueOf(i10));
        playerActivity.f42433X0.setValue(Integer.valueOf(playerActivity.f42431V0));
        C24883e c24883eMo31016f = kVar.mo31016f();
        if (c24883eMo31016f != null) {
            mutableLiveData.setValue(Integer.valueOf(c24883eMo31016f.f84712a.getSafeInsetTop()));
        }
        playerActivity.toString();
        C24861E.m30922g(view, c24877v);
        return c24877v;
    }

    @Override // p196J4.BinderC2721i4.f
    /* JADX INFO: renamed from: g */
    public Object mo1488g(C2572G2 c2572g2, C2767q2.e eVar, int i10) {
        switch (this.f8287a) {
            case 2:
                return c2572g2.m4227r(eVar, AbstractC6765E.m9119E((C25744w) this.f8288b));
            default:
                AbstractC25706G abstractC25706G = (AbstractC25706G) this.f8288b;
                return c2572g2.f8172e.mo4599e(c2572g2.f8178k, c2572g2.m4235z(eVar), abstractC25706G);
        }
    }

    @Override // p458W0.InterfaceC7374i
    /* JADX INFO: renamed from: h */
    public double mo8h(double d10) {
        C7381p c7381p = (C7381p) this.f8288b;
        double d11 = c7381p.f25049e;
        double d12 = c7381p.f25048d;
        return d10 >= d11 * d12 ? (Math.pow(d10, 1.0d / c7381p.f25045a) - c7381p.f25047c) / c7381p.f25046b : d10 / d12;
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onMaxSeekToPreviousPositionChanged(((C2745m4) this.f8288b).f8896E);
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply, reason: collision with other method in class */
    public Object mo32311apply(Object obj) {
        switch (this.f8287a) {
            case 6:
                C11557O c11557o = (C11557O) obj;
                ((EnumC11551N) this.f8288b).getClass();
                c11557o.m15834h();
                if (c11557o.m15834h()) {
                    c11557o.f41786d.setImageUrl("error url", c11557o.f41785c);
                    c11557o.dispose();
                }
                return c11557o;
            default:
                return ((LibraryBaseViewModel) this.f8288b).lambda$getRefreshInstanceSingle$6((SVMediaError) obj);
        }
    }
}
