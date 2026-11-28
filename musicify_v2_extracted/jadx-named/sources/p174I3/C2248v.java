package p174I3;

import android.os.RemoteException;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C10577L;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.common.fragment.MusicContentFragment.C11850D;
import com.apple.android.music.library.LibraryPrimaryViewModel;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import com.apple.android.music.player2.FullScreenVideoActivity;
import kotlin.jvm.internal.C19981l;
import p047C3.C0514b;
import p083Dh.InterfaceC0873e;
import p087E.C0911a;
import p1000zh.InterfaceC25919e;
import p170I.C2165y0;
import p188Ih.C2407e;
import p196J4.C2694e1;
import p196J4.C2788u;
import p196J4.InterfaceC2770r;
import p196J4.ServiceC2625R1;
import p274N0.C3796l;
import p292Nj.C4101g;
import p452Ve.InterfaceC7196f;
import p452Ve.InterfaceC7197g;
import p525Z7.AbstractC8245d;
import p533Zf.InterfaceC8287g;
import p533Zf.InterfaceFutureC8297q;
import p661h.C18832a;
import p661h.InterfaceC18833b;

/* JADX INFO: renamed from: I3.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2248v implements C2694e1.c, InterfaceC8287g, InterfaceC0873e, InterfaceC7196f, InterfaceC25919e, InterfaceC18833b, PlayerTransitionImageView.InterfaceC13619a, InterfaceC7197g, InterfaceC10427i0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7239a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7240b;

    public /* synthetic */ C2248v(Object obj, int i10) {
        this.f7239a = i10;
        this.f7240b = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        switch (this.f7239a) {
            case 3:
                ((AbstractC8245d) this.f7240b).mo13204c();
                break;
            default:
                ((LibraryPrimaryViewModel) this.f7240b).lambda$refreshRecentlyAddedOnly$11((AbstractC10525l) obj);
                break;
        }
    }

    @Override // p533Zf.InterfaceC8287g
    public InterfaceFutureC8297q apply(Object obj) {
        return ServiceC2625R1.m4240m((ServiceC2625R1) this.f7240b, (C2788u) obj);
    }

    @Override // p661h.InterfaceC18833b
    /* JADX INFO: renamed from: c */
    public void mo1509c(Object obj) {
        C18832a result = (C18832a) obj;
        C19981l.m26525g(result, "result");
        int i10 = FullScreenVideoActivity.f48494n0;
        if (result.f60505a == R.id.full_screen_video_activity_fuse_slot_eviction) {
            MusicContentFragment musicContentFragment = (MusicContentFragment) this.f7240b;
            C4101g.m6221c(C0911a.m1575g(musicContentFragment), null, null, musicContentFragment.new C11850D(null), 3);
        }
    }

    @Override // p1000zh.InterfaceC25919e
    /* JADX INFO: renamed from: d */
    public void mo217d(C2407e.b bVar) {
        EnumC11551N.m15818e((EnumC11551N) this.f7240b, bVar);
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        interfaceC2770r.mo4403L3(((C2694e1) this.f7240b).f8594c, i10);
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
        PlaylistPageController.addHeaderModel$lambda$28$lambda$27((PlaylistPageController) this.f7240b, (C10577L) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }

    @Override // p452Ve.InterfaceC7196f
    public void onFailure(Exception exc) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        C0514b.m951j((AppleMusicApplication) this.f7240b, new C3796l(1));
    }

    @Override // p452Ve.InterfaceC7197g
    public void onSuccess(Object obj) {
        ((C2165y0) this.f7240b).invoke(obj);
    }

    @Override // com.apple.android.music.player.PlayerTransitionImageView.InterfaceC13619a
    public void run() {
        String str = NewPlayerQueueViewFragment.f47753J0;
        ((NewPlayerQueueViewFragment) this.f7240b).m17445g1();
    }
}
