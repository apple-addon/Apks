package J4;

import C3.C1004w;
import android.content.Intent;
import android.graphics.Bitmap;
import com.apple.android.music.mli.MLIFragment;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import com.apple.android.music.settings.fragment.NotificationsSettingsFragment;
import com.google.android.exoplayer2.offline.DownloadManager;
import com.google.android.exoplayer2.scheduler.RequirementsWatcher;
import java.util.Iterator;
import java.util.LinkedList;
import p338q8.AbstractC5995la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L implements C1004w.a, Pd.b.a, Dh.f, p152h.b, PlayerTransitionImageView.b, Dh.e, RequirementsWatcher.Listener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8168a;

    public /* synthetic */ L(Object obj) {
        this.f8168a = obj;
    }

    @Override // Dh.f
    public Object a(Object obj, Object obj2, Object obj3, Object obj4) {
        p434v6.a aVar = (p434v6.a) obj;
        p434v6.a aVar2 = (p434v6.a) obj2;
        p434v6.a aVar3 = (p434v6.a) obj3;
        p434v6.a aVar4 = (p434v6.a) obj4;
        ((O7.g) this.f8168a).getClass();
        aVar.f77394a.keySet().size();
        aVar.f77394a.size();
        aVar2.f77394a.keySet().size();
        aVar2.f77394a.size();
        aVar3.f77394a.keySet().size();
        aVar3.f77394a.size();
        aVar4.f77394a.keySet().size();
        aVar4.f77394a.size();
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(O7.g.a(aVar));
        linkedList.addAll(O7.g.a(aVar2));
        linkedList.addAll(O7.g.a(aVar3));
        linkedList.addAll(O7.g.a(aVar4));
        return linkedList;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        Throwable th2 = (Throwable) obj;
        if (th2 != null) {
            th2.getMessage();
        }
        NotificationsSettingsFragment notificationsSettingsFragment = (NotificationsSettingsFragment) this.f8168a;
        notificationsSettingsFragment.f1(true, null, null, null);
        notificationsSettingsFragment.onResponseError(th2);
    }

    @Override // p152h.b
    public void c(Object obj) {
        p152h.a result = (p152h.a) obj;
        kotlin.jvm.internal.l.g(result, "result");
        int i10 = result.f58945a;
        if (i10 != 0 && i10 == -1) {
            Intent intent = result.f58946b;
            ((MLIFragment) this.f8168a).d1().setServiceAuthParams(intent != null ? intent.getStringExtra("auth_params") : null);
        }
    }

    @Override // Pd.b.a
    public Object d() {
        Nd.o oVar = (Nd.o) this.f8168a;
        Iterator<Hd.u> it = oVar.f13426b.I().iterator();
        while (it.hasNext()) {
            oVar.f13427c.b(it.next(), 1);
        }
        return null;
    }

    @Override // com.apple.android.music.player.PlayerTransitionImageView.b
    public void f(Bitmap bitmap) {
        String str = PlayerSongViewFragment.f46687t0;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        final PlayerSongViewFragment playerSongViewFragment = (PlayerSongViewFragment) this.f8168a;
        BaseContentItem baseContentItem = playerSongViewFragment.f46818c;
        if (baseContentItem != null && com.apple.android.music.utils.F.o(baseContentItem.getArtworkBGColor()) == -1) {
            final int pixel = bitmap.getPixel(0, 0);
            AbstractC5995la abstractC5995la = playerSongViewFragment.f46690b0;
            if (abstractC5995la == null) {
                kotlin.jvm.internal.l.m("songViewBinding");
                throw null;
            }
            abstractC5995la.f72886g0.post(new Runnable() { // from class: com.apple.android.music.player.fragment.u0
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC5995la abstractC5995la2 = playerSongViewFragment.f46690b0;
                    if (abstractC5995la2 != null) {
                        abstractC5995la2.f72886g0.setCardBackgroundColor(pixel);
                    } else {
                        kotlin.jvm.internal.l.m("songViewBinding");
                        throw null;
                    }
                }
            });
        }
        playerSongViewFragment.g1();
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((z3.F.c) obj).onAvailableCommandsChanged(((C1391e1) this.f8168a).f8520z);
    }

    @Override // com.google.android.exoplayer2.scheduler.RequirementsWatcher.Listener
    public void onRequirementsStateChanged(RequirementsWatcher requirementsWatcher, int i10) {
        ((DownloadManager) this.f8168a).onRequirementsStateChanged(requirementsWatcher, i10);
    }
}
