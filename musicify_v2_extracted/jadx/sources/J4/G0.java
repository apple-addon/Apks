package J4;

import C3.C1004w;
import C3.C1005x;
import C3.InterfaceC0997o;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteException;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.C3256c0;
import com.apple.android.music.C3614k1;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;
import com.apple.android.music.room.MultiRoomEpoxyController;
import com.apple.android.music.shows.ShowsViewModel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G0 implements C1004w.a, BinderC1495z1.a, G2.e, i4.b, com.airbnb.epoxy.i0, Dh.e, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8067b;

    public /* synthetic */ G0(Object obj, int i10) {
        this.f8066a = i10;
        this.f8067b = obj;
    }

    @Override // J4.i4.b
    public void a(n4 n4Var, C1452q2.e eVar) {
        ((InterfaceC0997o) this.f8067b).accept(n4Var);
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        switch (this.f8066a) {
            case 5:
                com.apple.android.music.settings.fragment.e eVar = (com.apple.android.music.settings.fragment.e) this.f8067b;
                eVar.f49185g.t((com.apple.android.medialibrary.results.l) obj, 1);
                eVar.u1();
                break;
            default:
                ((ShowsViewModel) this.f8067b).lambda$loadDataFromServer$0((Throwable) obj);
                break;
        }
    }

    @Override // J4.G2.e
    public void c(C1452q2.d dVar, int i10) throws RemoteException {
        dVar.f(i10, (Bundle) this.f8067b);
    }

    @Override // J4.BinderC1495z1.a
    public void f(C1391e1 c1391e1) {
        C1429m c1429m = (C1429m) this.f8067b;
        if (c1391e1.f8491D != null) {
            C1005x.d("Cannot be notified about the connection result many times. Probably a bug or malicious app.");
            c1391e1.t0().release();
            return;
        }
        r rVar = c1429m.f8731c;
        c1391e1.f8491D = rVar;
        c1391e1.f8512q = c1429m.f8738j;
        c1391e1.f8513r = c1429m.f8732d;
        c1391e1.w = c1429m.f8733e;
        z3.F.a aVar = c1429m.f8734f;
        c1391e1.f8518x = aVar;
        z3.F.a aVar2 = c1429m.f8735g;
        c1391e1.f8519y = aVar2;
        z3.F.a aVarE = c1391e1.e(aVar, aVar2);
        c1391e1.f8520z = aVarE;
        Uf.E<C1394f> e10 = c1429m.f8739k;
        c1391e1.f8514s = e10;
        Uf.E<C1394f> e11 = c1429m.l;
        c1391e1.f8515t = e11;
        s4 s4Var = c1391e1.w;
        Bundle bundle = c1429m.f8737i;
        Uf.l0 l0VarL0 = C1391e1.L0(e11, e10, s4Var, aVarE, bundle);
        c1391e1.f8516u = l0VarL0;
        c1391e1.f8517v = C1391e1.K0(l0VarL0, c1391e1.f8514s, c1429m.f8737i, c1391e1.w, c1391e1.f8520z, c1429m.f8730b);
        Uf.G.a aVar3 = new Uf.G.a(4);
        int i10 = 0;
        while (true) {
            Uf.l0 l0Var = c1429m.f8741n;
            if (i10 >= l0Var.f22822d) {
                break;
            }
            C1394f c1394f = (C1394f) l0Var.get(i10);
            r4 r4Var = c1394f.f8543a;
            if (r4Var != null && r4Var.f8989a == 0) {
                aVar3.d(r4Var.f8990b, c1394f);
            }
            i10++;
        }
        aVar3.a(true);
        w4 w4Var = c1391e1.f8501e;
        MediaSession.Token tokenC = c1429m.f8740m;
        if (tokenC == null) {
            tokenC = w4Var.f9097a.C();
        }
        MediaSession.Token token = tokenC;
        if (token != null) {
            c1391e1.f8492E = new MediaController(c1391e1.f8500d, token);
        }
        try {
            rVar.asBinder().linkToDeath(c1391e1.f8503g, 0);
            c1391e1.f8509n = new w4(w4Var.f9097a.getUid(), c1429m.f8729a, c1429m.f8730b, w4Var.f9097a.v(), c1429m.f8731c, c1429m.f8736h, token);
            c1391e1.f8496I = bundle;
            c1391e1.t0().m0();
        } catch (RemoteException unused) {
            c1391e1.t0().release();
        }
    }

    @Override // com.airbnb.epoxy.i0
    public void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
        MultiRoomEpoxyController.buildModels$lambda$1$lambda$0((MultiRoomEpoxyController) this.f8067b, (C3256c0) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((z3.F.c) obj).onIsPlayingChanged(((m4) this.f8067b).f8818x);
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        NewPlaylistPageController.buildModelsNewPlaylist$lambda$14$lambda$13((NewPlaylistPageController) this.f8067b, (C3614k1) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
