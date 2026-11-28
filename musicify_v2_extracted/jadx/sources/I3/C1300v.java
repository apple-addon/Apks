package I3;

import C3.C0984b;
import I.C1275y0;
import J4.C1391e1;
import J4.C1468u;
import J4.R1;
import Nj.C1699g;
import Ve.InterfaceC2603f;
import android.os.RemoteException;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.common.fragment.MusicContentFragment.D;
import com.apple.android.music.library.LibraryPrimaryViewModel;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import com.apple.android.music.player2.FullScreenVideoActivity;

/* JADX INFO: renamed from: I3.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1300v implements C1391e1.c, Zf.g, Dh.e, InterfaceC2603f, p522zh.e, p152h.b, PlayerTransitionImageView.a, Ve.g, com.airbnb.epoxy.i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7167b;

    public /* synthetic */ C1300v(Object obj, int i10) {
        this.f7166a = i10;
        this.f7167b = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        switch (this.f7166a) {
            case 3:
                ((Z7.d) this.f7167b).c();
                break;
            default:
                ((LibraryPrimaryViewModel) this.f7167b).lambda$refreshRecentlyAddedOnly$11((com.apple.android.medialibrary.results.l) obj);
                break;
        }
    }

    @Override // Zf.g
    public Zf.q apply(Object obj) {
        return R1.m((R1) this.f7167b, (C1468u) obj);
    }

    @Override // p152h.b
    public void c(Object obj) {
        p152h.a result = (p152h.a) obj;
        kotlin.jvm.internal.l.g(result, "result");
        int i10 = FullScreenVideoActivity.f47214n0;
        if (result.f58945a == R.id.full_screen_video_activity_fuse_slot_eviction) {
            MusicContentFragment musicContentFragment = (MusicContentFragment) this.f7167b;
            C1699g.c(E.a.g(musicContentFragment), null, null, musicContentFragment.new D(null), 3);
        }
    }

    @Override // p522zh.e
    public void d(Ih.e.b bVar) {
        com.apple.android.music.common.N.e((com.apple.android.music.common.N) this.f7167b, bVar);
    }

    @Override // J4.C1391e1.c
    public void e(J4.r rVar, int i10) throws RemoteException {
        rVar.L3(((C1391e1) this.f7167b).f8499c, i10);
    }

    @Override // com.airbnb.epoxy.i0
    public void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
        PlaylistPageController.addHeaderModel$lambda$28$lambda$27((PlaylistPageController) this.f7167b, (com.apple.android.music.L) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(Exception exc) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        C0984b.j((AppleMusicApplication) this.f7167b, new N0.l(1));
    }

    @Override // Ve.g
    public void onSuccess(Object obj) {
        ((C1275y0) this.f7167b).invoke(obj);
    }

    @Override // com.apple.android.music.player.PlayerTransitionImageView.a
    public void run() {
        String str = NewPlayerQueueViewFragment.f46482J0;
        ((NewPlayerQueueViewFragment) this.f7167b).g1();
    }
}
