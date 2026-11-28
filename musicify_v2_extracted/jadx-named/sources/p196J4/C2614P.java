package p196J4;

import android.os.Looper;
import android.os.RemoteException;
import android.view.Surface;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C15602v0;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.Objects;
import p047C3.C0549w;
import p112F3.C1255m;
import p434Uf.C6809l0;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2614P implements C2694e1.c, C0549w.a, BinderC2820z1.a, InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8311a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8312b;

    public /* synthetic */ C2614P(Object obj, Object obj2) {
        this.f8311a = obj;
        this.f8312b = obj2;
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        interfaceC2770r.mo4419V(((C2694e1) this.f8311a).f8594c, i10, (Surface) this.f8312b);
    }

    @Override // p196J4.BinderC2820z1.a
    /* JADX INFO: renamed from: f */
    public void mo3987f(C2694e1 c2694e1) {
        boolean z10;
        boolean z11;
        boolean z12;
        if (c2694e1.mo4184k()) {
            InterfaceC25705F.a aVar = c2694e1.f8615x;
            InterfaceC25705F.a aVar2 = (InterfaceC25705F.a) this.f8312b;
            boolean zEquals = Objects.equals(aVar, aVar2);
            C2781s4 c2781s4 = c2694e1.f8614w;
            C2781s4 c2781s5 = (C2781s4) this.f8311a;
            boolean zEquals2 = Objects.equals(c2781s4, c2781s5);
            if (zEquals && zEquals2) {
                return;
            }
            c2694e1.f8614w = c2781s5;
            if (zEquals) {
                z10 = false;
            } else {
                c2694e1.f8615x = aVar2;
                InterfaceC25705F.a aVar3 = c2694e1.f8617z;
                InterfaceC25705F.a aVarM4345e = c2694e1.m4345e(aVar2, c2694e1.f8616y);
                c2694e1.f8617z = aVarM4345e;
                z10 = !aVarM4345e.equals(aVar3);
            }
            if (!zEquals2 || z10) {
                C6809l0 c6809l0 = c2694e1.f8612u;
                C6809l0 c6809l1 = c2694e1.f8613v;
                C6809l0 c6809l0M4327L0 = C2694e1.m4327L0(c2694e1.f8611t, c2694e1.f8610s, c2781s5, c2694e1.f8617z, c2694e1.f8591I);
                c2694e1.f8612u = c6809l0M4327L0;
                c2694e1.f8613v = C2694e1.m4326K0(c6809l0M4327L0, c2694e1.f8610s, c2694e1.f8591I, c2781s5, c2694e1.f8617z, c2694e1.m4354x0());
                z11 = !c2694e1.f8612u.equals(c6809l0);
                z12 = !c2694e1.f8613v.equals(c6809l1);
            } else {
                z11 = false;
                z12 = false;
            }
            if (z10) {
                c2694e1.f8600i.m1055f(13, new C2589K(c2694e1, 0));
            }
            if (!zEquals2) {
                C2544B c2544bMo4350t0 = c2694e1.mo4350t0();
                c2544bMo4350t0.getClass();
                C1255m.m2211y(Looper.myLooper() == c2544bMo4350t0.f8089e.getLooper());
                c2544bMo4350t0.f8088d.mo4144y();
            }
            if (z12) {
                C2544B c2544bMo4350t1 = c2694e1.mo4350t0();
                c2544bMo4350t1.getClass();
                C1255m.m2211y(Looper.myLooper() == c2544bMo4350t1.f8089e.getLooper());
                c2544bMo4350t1.f8088d.getClass();
            }
            if (z11) {
                C2544B c2544bMo4350t2 = c2694e1.mo4350t0();
                c2544bMo4350t2.getClass();
                C1255m.m2211y(Looper.myLooper() == c2544bMo4350t2.f8089e.getLooper());
                c2544bMo4350t2.f8088d.mo4141j();
            }
        }
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        C2745m4 c2745m4 = (C2745m4) this.f8311a;
        ((InterfaceC25705F.c) obj).onPositionDiscontinuity(c2745m4.f8902d, c2745m4.f8903e, ((Integer) this.f8312b).intValue());
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        ManageCollabEpoxyController.buildModels$lambda$25$lambda$24$lambda$23((ManageCollabEpoxyController) this.f8311a, (MediaEntity) this.f8312b, (C15602v0) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
