package I3;

import C3.C1004w;
import J4.A1;
import J4.C1373a3;
import J4.C1377b2;
import J4.C1452q2;
import J4.G2;
import J4.i4;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.commerce.activities.StoreBaseActivity;
import com.apple.android.music.library.LibraryPrimaryViewModel;
import com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.exoplayer2.util.EventDispatcher;
import p509z3.C7043f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F implements C1004w.a, Tf.e, C1373a3.g, i4.f, Dh.e, EventDispatcher.Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6979b;

    public /* synthetic */ F(Object obj, int i10) {
        this.f6978a = i10;
        this.f6979b = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        switch (this.f6978a) {
            case 4:
                AppleMusicApplication appleMusicApplication = (AppleMusicApplication) this.f6979b;
                SVMediaError sVMediaError = (SVMediaError) obj;
                appleMusicApplication.f37880b = false;
                kotlin.jvm.internal.l.d(sVMediaError);
                sVMediaError.code().name();
                appleMusicApplication.d();
                break;
            case 5:
                int i10 = StoreBaseActivity.f39972n0;
                ((StoreBaseActivity) this.f6979b).o0(false);
                break;
            default:
                ((LibraryPrimaryViewModel) this.f6979b).lambda$initializePage$5((Boolean) obj);
                break;
        }
    }

    @Override // Tf.e
    public Object apply(Object obj) {
        return C1377b2.C((A1.a) this.f6979b, (C1452q2.f) obj);
    }

    @Override // J4.C1373a3.g
    public void f(C1452q2.e eVar) {
        ((C1373a3) this.f6979b).f8389f.f8095t.y();
    }

    @Override // J4.i4.f
    public Object g(G2 g10, C1452q2.e eVar, int i10) {
        return g10.r(eVar, (Uf.l0) this.f6979b);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((z3.F.c) obj).onAudioAttributesChanged((C7043f) this.f6979b);
    }

    @Override // com.google.android.exoplayer2.util.EventDispatcher.Event
    public void sendTo(Object obj) {
        ((DefaultDrmSessionEventListener) obj).onDrmSessionManagerError((DefaultDrmSessionManager.MissingSchemeDataException) this.f6979b);
    }
}
