package p138G8;

import android.os.Bundle;
import androidx.fragment.app.InterfaceC8995M;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel;
import com.apple.android.music.common.C11557O;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.playback.player.PlayerTrackSelector;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Predicate;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p196J4.C2745m4;
import p458W0.C7370e;
import p458W0.C7381p;
import p458W0.InterfaceC7374i;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: G8.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1590k implements InterfaceC0873e, C0549w.a, InterfaceC7374i, InterfaceC8995M, InterfaceC0875g, Predicate {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f5144a;

    public /* synthetic */ C1590k(Object obj) {
        this.f5144a = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        Throwable it = (Throwable) obj;
        C19981l.m26525g(it, "it");
        ((C1603x) this.f5144a).m2688k("addDownloadableAlbum query operation resulted in ERROR ");
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        return EnumC11551N.m15821o((EnumC11551N) this.f5144a, (C11557O) obj);
    }

    @Override // androidx.fragment.app.InterfaceC8995M
    /* JADX INFO: renamed from: b */
    public void mo831b(String reqKey, Bundle bundle) {
        C19981l.m26525g(reqKey, "reqKey");
        bundle.getBoolean("leaveCollab");
        if (bundle.containsKey("leaveCollab") && bundle.getBoolean("leaveCollab")) {
            ManageCollaboratorsFragment manageCollaboratorsFragment = (ManageCollaboratorsFragment) this.f5144a;
            ManageCollabViewModel manageCollabViewModelM15497d1 = manageCollaboratorsFragment.m15497d1();
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("leaveCollab", true);
            manageCollabViewModelM15497d1.setResultBundle(bundle2);
            ExtensionsKt.m19317w(manageCollaboratorsFragment);
        }
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(Object obj) {
        return ((PlayerTrackSelector) this.f5144a).lambda$getDolbyAudioPredicate$2((Format) obj);
    }

    @Override // p458W0.InterfaceC7374i
    /* JADX INFO: renamed from: h */
    public double mo8h(double d10) {
        float[] fArr = C7370e.f24984a;
        return C7370e.m9826b((C7381p) this.f5144a, d10);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onSeekForwardIncrementChanged(((C2745m4) this.f5144a).f8895D);
    }
}
