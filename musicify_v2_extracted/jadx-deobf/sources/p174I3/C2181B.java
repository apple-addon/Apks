package p174I3;

import android.os.RemoteException;
import androidx.media3.exoplayer.C9200c;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.player.mediarouter.cast.CastRemoteClient;
import org.json.JSONObject;
import p047C3.C0514b;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p196J4.C2672a3;
import p196J4.C2694e1;
import p196J4.C2767q2;
import p196J4.InterfaceC2770r;
import p293O.C4157H;
import p452Ve.InterfaceC7196f;
import p485X8.C7735m0;
import p712ja.C19419b;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: I3.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2181B implements C0549w.a, C2694e1.c, C2672a3.g, InterfaceC10427i0, InterfaceC7196f, InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f7037a;

    public /* synthetic */ C2181B(C7735m0 c7735m0, MediaEntity mediaEntity) {
        this.f7037a = c7735m0;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        ((CastRemoteClient) this.f7037a).lambda$renewCastToken$1((JSONObject) obj);
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        interfaceC2770r.mo4427d1(((C2694e1) this.f7037a).f8594c, i10);
    }

    @Override // p196J4.C2672a3.g
    /* JADX INFO: renamed from: f */
    public void mo219f(C2767q2.e eVar) {
        ((C2672a3) this.f7037a).f8482f.f8187t.stop();
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
        C7735m0 c7735m0 = (C7735m0) this.f7037a;
        if (i10 == 4) {
            c7735m0.getClass();
        } else {
            c7735m0.getClass();
        }
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onAvailableCommandsChanged(((C9200c) this.f7037a).f32169Q);
    }

    @Override // p452Ve.InterfaceC7196f
    public void onFailure(Exception exc) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        C0514b.m951j((AppleMusicApplication) this.f7037a, new C4157H(3));
        C19419b.f62274a.getClass();
        C19419b.m25773a().m25683h(C19419b.f62279f, 0);
    }

    public /* synthetic */ C2181B(Object obj) {
        this.f7037a = obj;
    }
}
