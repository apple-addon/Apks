package G8;

import C3.C1004w;
import J4.m4;
import android.os.Bundle;
import androidx.fragment.app.M;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel;
import com.apple.android.music.common.N;
import com.apple.android.music.common.O;
import com.apple.android.music.playback.player.PlayerTrackSelector;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Predicate;
import p509z3.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements Dh.e, C1004w.a, W0.i, M, Dh.g, Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f5106a;

    public /* synthetic */ k(Object obj) {
        this.f5106a = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        Throwable it = (Throwable) obj;
        kotlin.jvm.internal.l.g(it, "it");
        ((x) this.f5106a).k("addDownloadableAlbum query operation resulted in ERROR ");
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        return N.o((N) this.f5106a, (O) obj);
    }

    @Override // androidx.fragment.app.M
    public void b(String reqKey, Bundle bundle) {
        kotlin.jvm.internal.l.g(reqKey, "reqKey");
        bundle.getBoolean("leaveCollab");
        if (bundle.containsKey("leaveCollab") && bundle.getBoolean("leaveCollab")) {
            ManageCollaboratorsFragment manageCollaboratorsFragment = (ManageCollaboratorsFragment) this.f5106a;
            ManageCollabViewModel manageCollabViewModelD1 = manageCollaboratorsFragment.d1();
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("leaveCollab", true);
            manageCollabViewModelD1.setResultBundle(bundle2);
            ExtensionsKt.w(manageCollaboratorsFragment);
        }
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(Object obj) {
        return ((PlayerTrackSelector) this.f5106a).lambda$getDolbyAudioPredicate$2((Format) obj);
    }

    @Override // W0.i
    public double h(double d10) {
        float[] fArr = W0.e.f24662a;
        return W0.e.b((W0.p) this.f5106a, d10);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((F.c) obj).onSeekForwardIncrementChanged(((m4) this.f5106a).f8793D);
    }
}
