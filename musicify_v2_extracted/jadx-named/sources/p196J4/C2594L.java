package p196J4;

import android.content.Intent;
import android.graphics.Bitmap;
import com.apple.android.music.mli.MLIFragment;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import com.apple.android.music.settings.fragment.NotificationsSettingsFragment;
import com.apple.android.music.utils.C15493F;
import com.google.android.exoplayer2.offline.DownloadManager;
import com.google.android.exoplayer2.scheduler.RequirementsWatcher;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0874f;
import p163Hd.AbstractC1958u;
import p286Nd.C3985o;
import p301O7.C4406g;
import p328Pd.InterfaceC4612b;
import p661h.C18832a;
import p661h.InterfaceC18833b;
import p829q8.AbstractC22519la;
import p911v6.C23670a;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2594L implements C0549w.a, InterfaceC4612b.a, InterfaceC0874f, InterfaceC18833b, PlayerTransitionImageView.InterfaceC13620b, InterfaceC0873e, RequirementsWatcher.Listener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8261a;

    public /* synthetic */ C2594L(Object obj) {
        this.f8261a = obj;
    }

    @Override // p083Dh.InterfaceC0874f
    /* JADX INFO: renamed from: a */
    public Object mo1535a(Object obj, Object obj2, Object obj3, Object obj4) {
        C23670a c23670a = (C23670a) obj;
        C23670a c23670a2 = (C23670a) obj2;
        C23670a c23670a3 = (C23670a) obj3;
        C23670a c23670a4 = (C23670a) obj4;
        ((C4406g) this.f8261a).getClass();
        c23670a.f79151a.keySet().size();
        c23670a.f79151a.size();
        c23670a2.f79151a.keySet().size();
        c23670a2.f79151a.size();
        c23670a3.f79151a.keySet().size();
        c23670a3.f79151a.size();
        c23670a4.f79151a.keySet().size();
        c23670a4.f79151a.size();
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(C4406g.m6731a(c23670a));
        linkedList.addAll(C4406g.m6731a(c23670a2));
        linkedList.addAll(C4406g.m6731a(c23670a3));
        linkedList.addAll(C4406g.m6731a(c23670a4));
        return linkedList;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        Throwable th2 = (Throwable) obj;
        if (th2 != null) {
            th2.getMessage();
        }
        NotificationsSettingsFragment notificationsSettingsFragment = (NotificationsSettingsFragment) this.f8261a;
        notificationsSettingsFragment.m18965f1(true, null, null, null);
        notificationsSettingsFragment.onResponseError(th2);
    }

    @Override // p661h.InterfaceC18833b
    /* JADX INFO: renamed from: c */
    public void mo1509c(Object obj) {
        C18832a result = (C18832a) obj;
        C19981l.m26525g(result, "result");
        int i10 = result.f60505a;
        if (i10 != 0 && i10 == -1) {
            Intent intent = result.f60506b;
            ((MLIFragment) this.f8261a).m16948d1().setServiceAuthParams(intent != null ? intent.getStringExtra("auth_params") : null);
        }
    }

    @Override // p328Pd.InterfaceC4612b.a
    /* JADX INFO: renamed from: d */
    public Object mo4207d() {
        C3985o c3985o = (C3985o) this.f8261a;
        Iterator<AbstractC1958u> it = c3985o.f13596b.mo6810I().iterator();
        while (it.hasNext()) {
            c3985o.f13597c.mo6066b(it.next(), 1);
        }
        return null;
    }

    @Override // com.apple.android.music.player.PlayerTransitionImageView.InterfaceC13620b
    /* JADX INFO: renamed from: f */
    public void mo2618f(Bitmap bitmap) {
        String str = PlayerSongViewFragment.f47959t0;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        final PlayerSongViewFragment playerSongViewFragment = (PlayerSongViewFragment) this.f8261a;
        BaseContentItem baseContentItem = playerSongViewFragment.f48090c;
        if (baseContentItem != null && C15493F.m19335o(baseContentItem.getArtworkBGColor()) == -1) {
            final int pixel = bitmap.getPixel(0, 0);
            AbstractC22519la abstractC22519la = playerSongViewFragment.f47962b0;
            if (abstractC22519la == null) {
                C19981l.m26531m("songViewBinding");
                throw null;
            }
            abstractC22519la.f74594g0.post(new Runnable() { // from class: com.apple.android.music.player.fragment.u0
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC22519la abstractC22519la2 = playerSongViewFragment.f47962b0;
                    if (abstractC22519la2 != null) {
                        abstractC22519la2.f74594g0.setCardBackgroundColor(pixel);
                    } else {
                        C19981l.m26531m("songViewBinding");
                        throw null;
                    }
                }
            });
        }
        playerSongViewFragment.m17445g1();
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onAvailableCommandsChanged(((C2694e1) this.f8261a).f8617z);
    }

    @Override // com.google.android.exoplayer2.scheduler.RequirementsWatcher.Listener
    public void onRequirementsStateChanged(RequirementsWatcher requirementsWatcher, int i10) {
        ((DownloadManager) this.f8261a).onRequirementsStateChanged(requirementsWatcher, i10);
    }
}
