package I3;

import C3.C0984b;
import C3.C1004w;
import J4.C1373a3;
import J4.C1391e1;
import J4.C1452q2;
import Ve.InterfaceC2603f;
import android.os.RemoteException;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.player.mediarouter.cast.CastRemoteClient;
import org.json.JSONObject;
import p202ja.C5105b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B implements C1004w.a, C1391e1.c, C1373a3.g, com.airbnb.epoxy.i0, InterfaceC2603f, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f6969a;

    public /* synthetic */ B(X8.m0 m0Var, MediaEntity mediaEntity) {
        this.f6969a = m0Var;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        ((CastRemoteClient) this.f6969a).lambda$renewCastToken$1((JSONObject) obj);
    }

    @Override // J4.C1391e1.c
    public void e(J4.r rVar, int i10) throws RemoteException {
        rVar.d1(((C1391e1) this.f6969a).f8499c, i10);
    }

    @Override // J4.C1373a3.g
    public void f(C1452q2.e eVar) {
        ((C1373a3) this.f6969a).f8389f.f8095t.stop();
    }

    @Override // com.airbnb.epoxy.i0
    public void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
        X8.m0 m0Var = (X8.m0) this.f6969a;
        if (i10 == 4) {
            m0Var.getClass();
        } else {
            m0Var.getClass();
        }
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((z3.F.c) obj).onAvailableCommandsChanged(((androidx.media3.exoplayer.c) this.f6969a).f31700Q);
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(Exception exc) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        C0984b.j((AppleMusicApplication) this.f6969a, new O.H(3));
        C5105b.f60694a.getClass();
        C5105b.a().h(C5105b.f60699f, 0);
    }

    public /* synthetic */ B(Object obj) {
        this.f6969a = obj;
    }
}
