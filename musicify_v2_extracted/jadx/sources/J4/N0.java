package J4;

import C3.C1004w;
import android.graphics.Bitmap;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.library.LibraryBaseViewModel;
import com.apple.android.music.playback.player.PlayerTrackSelector;
import com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Predicate;
import java.util.Set;
import p468x2.C6761e;
import p468x2.InterfaceC6773q;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N0 implements C1004w.a, Zf.g, i4.f, W0.i, Dh.e, Dh.g, InterfaceC6773q, Predicate, p152h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8195b;

    public /* synthetic */ N0(Object obj, int i10) {
        this.f8194a = i10;
        this.f8195b = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        AppleMusicApplication appleMusicApplication = (AppleMusicApplication) this.f8195b;
        Throwable th2 = (Throwable) obj;
        AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
        kotlin.jvm.internal.l.d(th2);
        th2.getMessage();
        appleMusicApplication.f37880b = false;
        appleMusicApplication.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Zf.g
    public Zf.q apply(Object obj) {
        V v9;
        C1468u c1468u = (C1468u) obj;
        R1 r10 = (R1) this.f8195b;
        r10.getClass();
        F3.m.u(c1468u, "LibraryResult must not be null");
        Zf.v vVar = new Zf.v();
        if (c1468u.f9023a != 0 || (v9 = c1468u.f9025c) == 0) {
            vVar.l(null);
            return vVar;
        }
        C7059w c7059w = (C7059w) v9;
        byte[] bArr = c7059w.f86992d.f87179k;
        if (bArr == null) {
            vVar.l(C1463t.a(c7059w, null));
            return vVar;
        }
        Zf.q<Bitmap> qVarC = r10.f8243x.f8088m.c(bArr);
        E1 e10 = new E1(vVar, 0, qVarC);
        Zf.h hVar = Zf.h.INSTANCE;
        vVar.o(e10, hVar);
        qVarC.o(new F1(qVarC, vVar, c7059w, 0), hVar);
        return vVar;
    }

    @Override // p152h.b
    public void c(Object obj) {
        ((Boolean) obj).booleanValue();
        ((NotificationsUpsellFragment) this.f8195b).finish();
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(Object obj) {
        return PlayerTrackSelector.lambda$getForcedVariantSelections$6((Set) this.f8195b, (Format) obj);
    }

    @Override // p468x2.InterfaceC6773q
    public p468x2.V f(View view, p468x2.V v9) {
        PlayerActivity playerActivity = (PlayerActivity) this.f8195b;
        playerActivity.getClass();
        x2.V.k kVar = v9.f82818a;
        p272n2.b bVarG = kVar.g(519);
        int i10 = bVarG.f65671b;
        playerActivity.f41238U0 = i10;
        playerActivity.f41239V0 = bVarG.f65673d;
        MutableLiveData<Integer> mutableLiveData = playerActivity.f41240W0;
        mutableLiveData.setValue(Integer.valueOf(i10));
        playerActivity.f41241X0.setValue(Integer.valueOf(playerActivity.f41239V0));
        C6761e c6761eF = kVar.f();
        if (c6761eF != null) {
            mutableLiveData.setValue(Integer.valueOf(c6761eF.f82863a.getSafeInsetTop()));
        }
        playerActivity.toString();
        p468x2.E.g(view, v9);
        return v9;
    }

    @Override // J4.i4.f
    public Object g(G2 g10, C1452q2.e eVar, int i10) {
        switch (this.f8194a) {
            case 2:
                return g10.r(eVar, Uf.E.E((C7059w) this.f8195b));
            default:
                p509z3.G g11 = (p509z3.G) this.f8195b;
                return g10.f8081e.e(g10.f8087k, g10.z(eVar), g11);
        }
    }

    @Override // W0.i
    public double h(double d10) {
        W0.p pVar = (W0.p) this.f8195b;
        double d11 = pVar.f24724e;
        double d12 = pVar.f24723d;
        return d10 >= d11 * d12 ? (Math.pow(d10, 1.0d / pVar.f24720a) - pVar.f24722c) / pVar.f24721b : d10 / d12;
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((z3.F.c) obj).onMaxSeekToPreviousPositionChanged(((m4) this.f8195b).f8794E);
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply, reason: collision with other method in class */
    public Object mo3apply(Object obj) {
        switch (this.f8194a) {
            case 6:
                com.apple.android.music.common.O o10 = (com.apple.android.music.common.O) obj;
                ((com.apple.android.music.common.N) this.f8195b).getClass();
                o10.h();
                if (o10.h()) {
                    o10.f40600d.setImageUrl("error url", o10.f40599c);
                    o10.dispose();
                }
                return o10;
            default:
                return ((LibraryBaseViewModel) this.f8195b).lambda$getRefreshInstanceSingle$6((SVMediaError) obj);
        }
    }
}
