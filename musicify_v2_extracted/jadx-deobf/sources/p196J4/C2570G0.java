package p196J4;

import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteException;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.C10656c0;
import com.apple.android.music.C12565k1;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;
import com.apple.android.music.room.MultiRoomEpoxyController;
import com.apple.android.music.settings.fragment.C14798e;
import com.apple.android.music.shows.ShowsViewModel;
import p047C3.C0549w;
import p047C3.C0550x;
import p047C3.InterfaceC0540o;
import p083Dh.InterfaceC0873e;
import p434Uf.AbstractC6765E;
import p434Uf.AbstractC6767G;
import p434Uf.C6809l0;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.G0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2570G0 implements C0549w.a, BinderC2820z1.a, C2572G2.e, BinderC2721i4.b, InterfaceC10427i0, InterfaceC0873e, InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8157a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8158b;

    public /* synthetic */ C2570G0(Object obj, int i10) {
        this.f8157a = i10;
        this.f8158b = obj;
    }

    @Override // p196J4.BinderC2721i4.b
    /* JADX INFO: renamed from: a */
    public void mo4206a(C2751n4 c2751n4, C2767q2.e eVar) {
        ((InterfaceC0540o) this.f8158b).accept(c2751n4);
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        switch (this.f8157a) {
            case 5:
                C14798e c14798e = (C14798e) this.f8158b;
                c14798e.f50552g.m5112t((AbstractC10525l) obj, 1);
                c14798e.m18973u1();
                break;
            default:
                ((ShowsViewModel) this.f8158b).lambda$loadDataFromServer$0((Throwable) obj);
                break;
        }
    }

    @Override // p196J4.C2572G2.e
    /* JADX INFO: renamed from: c */
    public void mo2433c(C2767q2.d dVar, int i10) throws RemoteException {
        dVar.mo4298f(i10, (Bundle) this.f8158b);
    }

    @Override // p196J4.BinderC2820z1.a
    /* JADX INFO: renamed from: f */
    public void mo3987f(C2694e1 c2694e1) {
        C2740m c2740m = (C2740m) this.f8158b;
        if (c2694e1.f8586D != null) {
            C0550x.m1059d("Cannot be notified about the connection result many times. Probably a bug or malicious app.");
            c2694e1.mo4350t0().release();
            return;
        }
        InterfaceC2770r interfaceC2770r = c2740m.f8832c;
        c2694e1.f8586D = interfaceC2770r;
        c2694e1.f8608q = c2740m.f8839j;
        c2694e1.f8609r = c2740m.f8833d;
        c2694e1.f8614w = c2740m.f8834e;
        InterfaceC25705F.a aVar = c2740m.f8835f;
        c2694e1.f8615x = aVar;
        InterfaceC25705F.a aVar2 = c2740m.f8836g;
        c2694e1.f8616y = aVar2;
        InterfaceC25705F.a aVarM4345e = c2694e1.m4345e(aVar, aVar2);
        c2694e1.f8617z = aVarM4345e;
        AbstractC6765E<C2698f> abstractC6765E = c2740m.f8840k;
        c2694e1.f8610s = abstractC6765E;
        AbstractC6765E<C2698f> abstractC6765E2 = c2740m.f8841l;
        c2694e1.f8611t = abstractC6765E2;
        C2781s4 c2781s4 = c2694e1.f8614w;
        Bundle bundle = c2740m.f8838i;
        C6809l0 c6809l0M4327L0 = C2694e1.m4327L0(abstractC6765E2, abstractC6765E, c2781s4, aVarM4345e, bundle);
        c2694e1.f8612u = c6809l0M4327L0;
        c2694e1.f8613v = C2694e1.m4326K0(c6809l0M4327L0, c2694e1.f8610s, c2740m.f8838i, c2694e1.f8614w, c2694e1.f8617z, c2740m.f8831b);
        AbstractC6767G.a aVar3 = new AbstractC6767G.a(4);
        int i10 = 0;
        while (true) {
            C6809l0 c6809l0 = c2740m.f8843n;
            if (i10 >= c6809l0.f23114d) {
                break;
            }
            C2698f c2698f = (C2698f) c6809l0.get(i10);
            C2775r4 c2775r4 = c2698f.f8641a;
            if (c2775r4 != null && c2775r4.f9097a == 0) {
                aVar3.mo9098d(c2775r4.f9098b, c2698f);
            }
            i10++;
        }
        aVar3.m9136a(true);
        C2805w4 c2805w4 = c2694e1.f8596e;
        MediaSession.Token tokenMo4660C = c2740m.f8842m;
        if (tokenMo4660C == null) {
            tokenMo4660C = c2805w4.f9207a.mo4660C();
        }
        MediaSession.Token token = tokenMo4660C;
        if (token != null) {
            c2694e1.f8587E = new MediaController(c2694e1.f8595d, token);
        }
        try {
            interfaceC2770r.asBinder().linkToDeath(c2694e1.f8598g, 0);
            c2694e1.f8605n = new C2805w4(c2805w4.f9207a.getUid(), c2740m.f8830a, c2740m.f8831b, c2805w4.f9207a.mo4662v(), c2740m.f8832c, c2740m.f8837h, token);
            c2694e1.f8591I = bundle;
            c2694e1.mo4350t0().m4121m0();
        } catch (RemoteException unused) {
            c2694e1.mo4350t0().release();
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
        MultiRoomEpoxyController.buildModels$lambda$1$lambda$0((MultiRoomEpoxyController) this.f8158b, (C10656c0) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onIsPlayingChanged(((C2745m4) this.f8158b).f8922x);
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        NewPlaylistPageController.buildModelsNewPlaylist$lambda$14$lambda$13((NewPlaylistPageController) this.f8158b, (C12565k1) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
