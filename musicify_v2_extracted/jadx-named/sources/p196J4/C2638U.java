package p196J4;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C12564k0;
import com.apple.android.music.R;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.playback.player.PlayerTrackSelector;
import com.apple.android.music.settings.fragment.C14809p;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.utils.C15564i;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Predicate;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25917c;
import p112F3.C1255m;
import p188Ih.C2408f;
import p262M9.C3671p;
import p331Pg.InterfaceC4661a;
import p331Pg.InterfaceC4662b;
import p434Uf.C6809l0;
import p458W0.C7381p;
import p458W0.InterfaceC7374i;
import p712ja.C19388L0;
import p712ja.C19404U;
import p987z3.InterfaceC25705F;
import sg.C23199c;
import sg.InterfaceC23197a;

/* JADX INFO: renamed from: J4.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2638U implements C2694e1.c, C0549w.a, BinderC2820z1.a, InterfaceC7374i, InterfaceC0875g, InterfaceC10411b0, Predicate, C14809p.a, InterfaceC4661a.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8375a;

    public /* synthetic */ C2638U(Object obj) {
        this.f8375a = obj;
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        ((EnumC11551N) this.f8375a).getClass();
        int i10 = AbstractC25917c.f89470a;
        return C2408f.f7787b;
    }

    @Override // com.apple.android.music.settings.fragment.C14809p.a
    /* JADX INFO: renamed from: b */
    public void mo4034b(View view, boolean z10) {
        if (z10) {
            if (C19388L0.m25699f()) {
                Context context = view.getContext();
                C19981l.m26524f(context, "getContext(...)");
                C3671p.m5687d(context, R.id.action_settings, null, 6);
                return;
            }
            BagConfig bagConfig = (BagConfig) this.f8375a;
            if (bagConfig != null) {
                bagConfig.getIsExplicitOffCountryFlag();
            }
            if (bagConfig != null && bagConfig.getIsExplicitOffCountryFlag()) {
                C19404U.m25732d(true);
            }
            C19388L0.m25700g(true);
            C15564i.m19412A(view.getContext(), true);
        }
    }

    @Override // p331Pg.InterfaceC4661a.a
    /* JADX INFO: renamed from: d */
    public void mo2679d(InterfaceC4662b interfaceC4662b) {
        C23199c c23199c = (C23199c) this.f8375a;
        c23199c.getClass();
        Log.isLoggable("FirebaseCrashlytics", 3);
        c23199c.f77427b.set((InterfaceC23197a) interfaceC4662b.get());
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        interfaceC2770r.mo4431f0(((C2694e1) this.f8375a).f8594c, i10);
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(Object obj) {
        return ((PlayerTrackSelector) this.f8375a).isDolbyAudioStream((Format) obj);
    }

    @Override // p196J4.BinderC2820z1.a
    /* JADX INFO: renamed from: f */
    public void mo3987f(C2694e1 c2694e1) {
        if (c2694e1.mo4184k()) {
            C6809l0 c6809l0 = c2694e1.f8612u;
            C6809l0 c6809l1 = c2694e1.f8613v;
            Bundle bundle = (Bundle) this.f8375a;
            c2694e1.f8591I = bundle;
            C6809l0 c6809l0M4327L0 = C2694e1.m4327L0(c2694e1.f8611t, c2694e1.f8610s, c2694e1.f8614w, c2694e1.f8617z, bundle);
            c2694e1.f8612u = c6809l0M4327L0;
            c2694e1.f8613v = C2694e1.m4326K0(c6809l0M4327L0, c2694e1.f8610s, c2694e1.f8591I, c2694e1.f8614w, c2694e1.f8617z, c2694e1.m4354x0());
            boolean zEquals = c2694e1.f8612u.equals(c6809l0);
            c2694e1.f8613v.equals(c6809l1);
            C2544B c2544bMo4350t0 = c2694e1.mo4350t0();
            c2544bMo4350t0.getClass();
            C1255m.m2211y(Looper.myLooper() == c2544bMo4350t0.f8089e.getLooper());
            C2544B c2544bMo4350t1 = c2694e1.mo4350t0();
            C2544B.a aVar = c2544bMo4350t0.f8088d;
            aVar.mo4143u(c2544bMo4350t1, bundle);
            if (zEquals) {
                return;
            }
            aVar.mo4141j();
        }
    }

    @Override // p458W0.InterfaceC7374i
    /* JADX INFO: renamed from: h */
    public double mo8h(double d10) {
        C7381p c7381p = (C7381p) this.f8375a;
        return d10 >= c7381p.f25049e ? Math.pow((c7381p.f25046b * d10) + c7381p.f25047c, c7381p.f25045a) + c7381p.f25050f : (c7381p.f25048d * d10) + c7381p.f25051g;
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onSeekBackIncrementChanged(((C2745m4) this.f8375a).f8894C);
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        LibraryMainContentEpoxyController.buildModels$lambda$14$lambda$13$lambda$11((LibraryMainContentEpoxyController) this.f8375a, (C12564k0) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
