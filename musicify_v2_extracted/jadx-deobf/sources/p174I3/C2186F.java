package p174I3;

import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.commerce.activities.StoreBaseActivity;
import com.apple.android.music.library.LibraryPrimaryViewModel;
import com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.exoplayer2.util.EventDispatcher;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p196J4.AbstractServiceC2541A1;
import p196J4.BinderC2721i4;
import p196J4.C2572G2;
import p196J4.C2672a3;
import p196J4.C2677b2;
import p196J4.C2767q2;
import p413Tf.InterfaceC6463e;
import p434Uf.C6809l0;
import p987z3.C25727f;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: I3.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2186F implements C0549w.a, InterfaceC6463e, C2672a3.g, BinderC2721i4.f, InterfaceC0873e, EventDispatcher.Event {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7046a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7047b;

    public /* synthetic */ C2186F(Object obj, int i10) {
        this.f7046a = i10;
        this.f7047b = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        switch (this.f7046a) {
            case 4:
                AppleMusicApplication appleMusicApplication = (AppleMusicApplication) this.f7047b;
                SVMediaError sVMediaError = (SVMediaError) obj;
                appleMusicApplication.f38477b = false;
                C19981l.m26522d(sVMediaError);
                sVMediaError.code().name();
                appleMusicApplication.m15186d();
                break;
            case 5:
                int i10 = StoreBaseActivity.f41152n0;
                ((StoreBaseActivity) this.f7047b).m15649o0(false);
                break;
            default:
                ((LibraryPrimaryViewModel) this.f7047b).lambda$initializePage$5((Boolean) obj);
                break;
        }
    }

    @Override // p413Tf.InterfaceC6463e
    public Object apply(Object obj) {
        return C2677b2.m4311C((AbstractServiceC2541A1.a) this.f7047b, (C2767q2.f) obj);
    }

    @Override // p196J4.C2672a3.g
    /* JADX INFO: renamed from: f */
    public void mo219f(C2767q2.e eVar) {
        ((C2672a3) this.f7047b).f8482f.f8187t.mo4137y();
    }

    @Override // p196J4.BinderC2721i4.f
    /* JADX INFO: renamed from: g */
    public Object mo1488g(C2572G2 c2572g2, C2767q2.e eVar, int i10) {
        return c2572g2.m4227r(eVar, (C6809l0) this.f7047b);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onAudioAttributesChanged((C25727f) this.f7047b);
    }

    @Override // com.google.android.exoplayer2.util.EventDispatcher.Event
    public void sendTo(Object obj) {
        ((DefaultDrmSessionEventListener) obj).onDrmSessionManagerError((DefaultDrmSessionManager.MissingSchemeDataException) this.f7047b);
    }
}
